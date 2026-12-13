package temp.td.back.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/td")
public class TrucksDistributionController {

    @GetMapping
    public String todo() {
        return "TODO: hello spring!";
    }
}
