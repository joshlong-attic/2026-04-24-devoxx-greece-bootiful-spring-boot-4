package com.example.adoptions.vet;

import com.example.adoptions.dogs.DogAdoptedEvent;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

@Service
@Controller
class Dogtor {

    @ApplicationModuleListener // Spring Modulith
    void checkup(DogAdoptedEvent dogId) throws Exception {
        Thread.sleep(5000);
        IO.println("checking up on " + dogId);
    }
}
