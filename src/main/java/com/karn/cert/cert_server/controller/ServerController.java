package com.karn.cert.cert_server.controller;

import com.karn.cert.cert_server.model.LoginRequest;
import com.karn.cert.cert_server.model.ResponseDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/server/v1")
public class ServerController {
    private static final Logger log = LoggerFactory.getLogger(ServerController.class);

    @GetMapping("/health")
    public ResponseEntity<ResponseDTO<String>> health(){
        log.info("Health check requested");
        return ResponseEntity.ok(new ResponseDTO<>("Server is healthy"));
    }

    @PostMapping("/data")
    public ResponseEntity<ResponseDTO<String>> login(@RequestBody LoginRequest request){
        log.info("Received login request for user: {}", request.username());
        return ResponseEntity.ok(new ResponseDTO<>("loggedIn success" + request.username()));
    }

}
