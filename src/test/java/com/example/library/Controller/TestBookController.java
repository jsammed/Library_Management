package com.example.library.Controller;

import com.example.library.Service.BookService;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import org.json.JSONObject;

//testing validation
//call ur method like it is called from dispatcher servlet
@SpringBootTest
@ContextConfiguration(classes = {TestBookController.class})
public class TestBookController {

    @InjectMocks
    private BookController bookController;

    @Mock
    private BookService bookService;

    private MockMvc mockMvc;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.initMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(bookController).build();

    }
    @Test
    public void testAddBook() throws Exception {

        JSONObject object = new JSONObject();
        object.put("bookTitle" , "title");
        object.put("bookNumber"  , "1");
        object.put("securityAmount", 100);
        object.put("bookType", "EDUCATIONAL");
        object.put("authorName", "author");
        object.put("authorEmail", "email.com");
        RequestBuilder requestBuilder = post("/book/addBook").
                contentType(MediaType.APPLICATION_JSON).content(String.valueOf(object));
        mockMvc.perform(requestBuilder).andExpect(MockMvcResultMatchers.status().isOk());

    }
}
