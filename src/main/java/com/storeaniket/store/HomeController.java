package com.storeaniket.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value="/api")
public class HomeController {
    //USE OF REQUESTPARAM ANNOTATION

    @GetMapping(path="/fetchUser")
    public String fetchUser(@RequestParam(name="firstName") String firstName,
                            @RequestParam(name="lastName",required = false) String lastName)
    {
      String output="Fetched Data "+firstName+" "+lastName;
      return output;
    }

//USE OF PATH VARIABLE ANNOTATION
    @GetMapping(path="/fetchName/{firstName}")
    public String fetchName(@PathVariable(value="firstName") String firstName){
        return "fetchedData"+" "+firstName;
    }

}
