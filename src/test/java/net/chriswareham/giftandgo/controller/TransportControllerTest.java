package net.chriswareham.giftandgo.controller;

import net.chriswareham.giftandgo.controllers.TransportController;
import net.chriswareham.giftandgo.util.TestUtils;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

@SpringBootTest
@AutoConfigureMockMvc
class TransportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void noRequestBody() throws Exception {
        this.mockMvc
            .perform(MockMvcRequestBuilders.post(TransportController.REQUEST_PATH))
            .andDo(MockMvcResultHandlers.print())
            .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    public void validRequestBody() throws Exception {
        String sampleRequest = TestUtils.readFile("/sample-request.txt");

        this.mockMvc
            .perform(MockMvcRequestBuilders.post(TransportController.REQUEST_PATH).contentType(MediaType.APPLICATION_JSON).content(sampleRequest))
            .andDo(MockMvcResultHandlers.print())
            .andExpect(MockMvcResultMatchers.status().isOk());
    }

    @Test
    public void invalidRequestBody() throws Exception {
        String sampleRequest = TestUtils.readFile("/sample-request-invalid.txt");

        this.mockMvc
            .perform(MockMvcRequestBuilders.post(TransportController.REQUEST_PATH).contentType(MediaType.APPLICATION_JSON).content(sampleRequest))
            .andDo(MockMvcResultHandlers.print())
            .andExpect(MockMvcResultMatchers.status().isBadRequest());
    }

    @Test
    public void invalidRequestBodyInLenientMode() throws Exception {
        String sampleRequest = TestUtils.readFile("/sample-request-invalid.txt");

        this.mockMvc
            .perform(MockMvcRequestBuilders.post(TransportController.REQUEST_PATH).contentType(MediaType.APPLICATION_JSON).content(sampleRequest).param("lenient", "true"))
            .andDo(MockMvcResultHandlers.print())
            .andExpect(MockMvcResultMatchers.status().isOk());
    }
}
