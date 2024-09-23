package com.walmart.mx.isd.scope.core.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/.well-known")
@Slf4j
public class ArchivoController {

	@GetMapping(value = "/assetlinks.json", produces = MediaType.APPLICATION_JSON_VALUE)
	public String estatusCombo() {
		return "{\n" +
				"  \"relation\": [\"delegate_permission/common.handle_all_urls\"],\n" +
				"  \"target\": {\n" +
				"    \"namespace\": \"android_app\",\n" +
				"    \"package_name\": \"com.walmart.kalos\",\n" +
				"    \"sha256_cert_fingerprints\":\n" +
				"    [\"5A:7B:C6:89:C1:2E:A9:69:FA:8A:62:C9:01:20:76:19:F7:1B:F1:0E:E4:88:FA:1D:DF:77:79:2F:4C:EA:A7:53\"]\n" +
				"  }\n" +
				"}]";
	}
}

