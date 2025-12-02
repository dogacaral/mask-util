package com.example.helloworld;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.helloworld.core.util.MaskCondition;
import com.example.helloworld.core.util.MaskUtil;
import com.example.helloworld.core.util.RegexRules;
import static com.example.helloworld.core.util.RegexRules.SHOW_FIRST_3;
import static com.example.helloworld.domain.util.DomainMaskConditions.SIGORTA_SIRKETI;
import static com.example.helloworld.domain.util.DomainRegexRules.MASK_TC_KIMLIK;

@RestController
public class HelloWorldController {

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("message", MaskUtil.mask("Hello World", RegexRules.SHOW_FIRST_3));
    }

    @GetMapping("/custom")
    public Map<String, String> custom() {
        String field = MaskUtil.mask("Hello World", SHOW_FIRST_3, SIGORTA_SIRKETI);
        return Map.of("message", field);
    }

    @GetMapping("/custom2")
    public Map<String, String> custom2() {
        String field = MaskUtil.mask("Hello World", SHOW_FIRST_3, MaskCondition.ifAnaKategoriKodMatches("ACNT", "SSRK"));
        return Map.of("message", field);
    }

    @GetMapping("/custom3")
    public Map<String, String> custom3() {
        String field = MaskUtil.mask("11111111110", MASK_TC_KIMLIK, SIGORTA_SIRKETI);
        return Map.of("message", field);
    }


}
