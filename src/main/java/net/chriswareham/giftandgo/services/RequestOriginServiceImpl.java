package net.chriswareham.giftandgo.services;

import java.util.Objects;
import java.util.Set;

import net.chriswareham.giftandgo.model.RequestOrigin;
import net.chriswareham.giftandgo.model.RequestOriginStatus;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

/**
 * This class implements a service that determines the origin of requests.
 */
@Service
public class RequestOriginServiceImpl implements RequestOriginService {
    /**
     * The country codes of regions requests are not allowed from.
     */
    private static final Set<String> INVALID_COUNTRY_CODES = Set.of(
        "CN",
        "ES",
        "US"
    );

    /**
     * The hosting providers requests are not allowed from.
     */
    private static final Set<String> INVALID_ISPS = Set.of(
        "Amazon.com, Inc.",
        "Microsoft Corporation",
        "Google LLC"
    );

    /**
     * The web service endpoint URL format.
     */
    private static final String ENDPOINT_URL_FORMAT = "http://ip-api.com/json/%s?fields=countryCode,isp";

    /**
     * The Spring REST template for communicating with the web service.
     */
    private final RestTemplate restTemplate;

    /**
     * Construct an instance of a service that validates the origin of requests.
     */
    public RequestOriginServiceImpl() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public RequestOrigin validate(final String ipAddress) {
        try {
            Response response = restTemplate.getForObject(String.format(ENDPOINT_URL_FORMAT, ipAddress), Response.class);

            if (response == null) {
                return new RequestOrigin("", "", RequestOriginStatus.UNKNOWN);
            }

            String countryCode = Objects.requireNonNullElse(response.countryCode(), "");

            String isp = Objects.requireNonNullElse(response.isp(), "");

            if (INVALID_COUNTRY_CODES.contains(countryCode)) {
                return new RequestOrigin(countryCode, isp, RequestOriginStatus.INVALID_REGION);
            }


            if (INVALID_ISPS.contains(isp)) {
                return new RequestOrigin(countryCode, isp, RequestOriginStatus.INVALID_ISP);
            }

            return new RequestOrigin(countryCode, isp, RequestOriginStatus.UNKNOWN);
        } catch (RestClientException exception) {
            return new RequestOrigin("", "", RequestOriginStatus.UNKNOWN);
        }
    }

    /**
     * This record describes a web service response.
     *
     * @param countryCode the country code assigned to an IP address
     * @param isp the ISP assigned to an IP address
     */
    private record Response(
        String countryCode,
        String isp
    ) {

    }
}
