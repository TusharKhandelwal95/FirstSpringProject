package com.example.FirstSpringProject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.IOException;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String getHello() {
        return "<b>Hello, World!</b>";
    }

    @GetMapping("/")
    public String gethome() {
        return "Welcome home...";
    }

    @GetMapping("/todo")
    public String getTodo() throws IOException {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        TodoService todoService = retrofit.create(TodoService.class);

        Todo t = todoService.getTodoById("1").execute().body();

        if (t != null) {
            return "Todo object downloaded is: " + t.toString();
        } else {
            return "Todo not found.";
        }
    }

    @GetMapping("/test")
    public String gettest() {
        return "testing...";
    }

}
