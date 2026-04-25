
package com.mdms;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin
public class ReadingController {

    @GetMapping("/readings")
    public List<Map<String, Object>> getReadings() {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String,Object> m = new HashMap<>();
        m.put("meterId","MTR1");
        m.put("value",Math.random()*10);
        m.put("timestamp",System.currentTimeMillis());
        list.add(m);
        return list;
    }
}
