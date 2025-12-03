package net.chriswareham.giftandgo.controllers;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpServletRequest;

import net.chriswareham.giftandgo.model.RequestOrigin;
import net.chriswareham.giftandgo.model.RequestOriginStatus;
import net.chriswareham.giftandgo.model.TransportRequest;
import net.chriswareham.giftandgo.model.TransportRequestRecord;
import net.chriswareham.giftandgo.model.TransportResponseRecord;
import net.chriswareham.giftandgo.services.RequestOriginService;
import net.chriswareham.giftandgo.services.TransportParserException;
import net.chriswareham.giftandgo.services.TransportParserService;
import net.chriswareham.giftandgo.services.TransportRequestService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


/**
 * This controller provides a RESTful endpoint for processing files containing
 * transport records.
 */
@RestController
@RequestMapping(TransportController.REQUEST_PATH)
public class TransportController {
    /**
     * The request path.
     */
    public static final String REQUEST_PATH = "/transport";

    /**
     * The logger.
     */
    private static final Logger LOG = LoggerFactory.getLogger(TransportController.class);

    /**
     * The request origin validator service.
     */
    private final RequestOriginService requestOriginValidatorService;

    /**
     * The transport parser service.
     */
    private final TransportParserService transportParserService;

    /**
     * The transport request service.
     */
    private final TransportRequestService transportRequestService;

    /**
     * Construct an instance of a RESTful endpoint for processing files
     * containing transport records.
     *
     * @param requestOriginValidatorService the request origin validator service
     * @param transportParserService the transport parser service
     * @param transportRequestService the transport request service
     */
    @Autowired
    public TransportController(
        final RequestOriginService requestOriginValidatorService,
        final TransportParserService transportParserService,
        final TransportRequestService transportRequestService
    ) {
        this.requestOriginValidatorService = requestOriginValidatorService;
        this.transportParserService = transportParserService;
        this.transportRequestService = transportRequestService;
    }

    /**
     * This endpoint processes files container transport records.
     *
     * @param request the HTTP servlet request
     * @param transportFile the transport file in CSV format
     * @param lenient whether to ignore invalid transport records and invalid request origins
     * @return the transport records in JSON format for a successful request, the error code for a failed request
     */
    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<TransportResponseRecord>> handleTransportFile(
        final HttpServletRequest request,
        final @RequestBody String transportFile,
        final @RequestParam(defaultValue = "false") String lenient
    ) {
        LOG.debug("Processing transport file {}", transportFile);

        long requestStart = System.currentTimeMillis();

        HttpStatus status = HttpStatus.OK;

        RequestOrigin requestOrigin = requestOriginValidatorService.validate(request.getRemoteAddr());

        List<TransportRequestRecord> requestRecords = List.of();

        if (requestOrigin.status() == RequestOriginStatus.INVALID_REGION || requestOrigin.status() == RequestOriginStatus.INVALID_ISP) {
            status = HttpStatus.FORBIDDEN;
        } else {
            try {
                requestRecords = transportParserService.parse(transportFile, Boolean.parseBoolean(lenient));
                LOG.debug("Parsed {} transport records from file {}", requestRecords.size(), transportFile);
            } catch (TransportParserException exception) {
                LOG.error("Failed to parse transport records from file {}: {}", transportFile, exception.getMessage());
                status = HttpStatus.BAD_REQUEST;
            }
        }

        long requestDuration = System.currentTimeMillis() - requestStart;

        transportRequestService.save(buildTransportRequest(request, requestOrigin, requestDuration, status));

        if (status == HttpStatus.OK) {
            List<TransportResponseRecord> responseRecords = requestRecords.stream()
                .map(TransportResponseRecord::of)
                .collect(Collectors.toList());

            return ResponseEntity.ok(responseRecords);
        }

        return ResponseEntity.status(status).build();
    }

    /**
     * Build a transport request.
     *
     * @param request the HTTP servlet request
     * @param requestOrigin the request origin
     * @param requestDuration the duration of the request
     * @param status the HTTP code the request resulted in
     * @return a transport request
     */
    private TransportRequest buildTransportRequest(
        final HttpServletRequest request,
        final RequestOrigin requestOrigin,
        final long requestDuration,
        final HttpStatus status
    ) {
        return new TransportRequest(
            request.getRequestURI(),
            status.value(),
            request.getRemoteAddr(),
            requestOrigin.countryCode(),
            requestOrigin.isp(),
            requestDuration,
            LocalDateTime.now()
        );
    }
}
