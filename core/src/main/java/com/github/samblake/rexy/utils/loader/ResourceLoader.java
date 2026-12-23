package com.github.samblake.rexy.utils.loader;

import com.github.samblake.rexy.module.jmx.mock.MockEndpoint;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Collectors;

import static java.nio.charset.StandardCharsets.UTF_8;

public class ResourceLoader implements Loader {
	
	@Override
	public String load(String path) throws IOException {
		try (InputStream inputStream = MockEndpoint.class.getResourceAsStream('/' + path)) {
			if (inputStream != null) {
				try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, UTF_8))) {
					return reader.lines().collect(Collectors.joining("\n"));
				}
			}
		}
		return null;
	}
	
}