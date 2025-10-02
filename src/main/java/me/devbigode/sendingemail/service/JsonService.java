package me.devbigode.sendingemail.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import me.devbigode.sendingemail.model.User;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Service
public class JsonService {

    public List<User> readUsers(String jsonFile) throws IOException {
        return new ObjectMapper()
                .readValue(
                        new File(jsonFile),
                        new TypeReference<List<User>>() {}
                );
    }
}
