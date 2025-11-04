package pe.ffernacu.cors_security.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;


@RestController
@RequestMapping("api/v1")
public class TestController {

    @GetMapping
    public ResponseEntity<String> getMapping(){
        return ResponseEntity.ok("test");
    }

    @PostMapping
    public ResponseEntity<?> postMapping(HttpServletRequest request){
        return ResponseEntity.created(URI.create(request.getRequestURI())).build();
    }

    @PutMapping
    public ResponseEntity<?> pustMapping(){
        return ResponseEntity.accepted().build();
    }
}
