package io.github.astrapi69.bundle.app.spring.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.sun.net.httpserver.HttpServer;

import io.github.astrapi69.bundle.app.viewmodel.BundleApplication;

/**
 * Sends to a server on this computer and reads its answer, which is what was sent. JSON between
 * programs is UTF-8 (RFC 8259, section 8.1), whatever the computer's own charset is
 */
class GenericRestClientTest
{
	private HttpServer server;

	private String received;

	@BeforeEach
	void startTheServer() throws IOException
	{
		server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), 0), 0);
		server.createContext("/", exchange -> {
			byte[] body = exchange.getRequestBody().readAllBytes();
			received = new String(body, StandardCharsets.UTF_8);
			exchange.getResponseHeaders().add("Content-Type", "application/json");
			exchange.sendResponseHeaders(200, body.length);
			exchange.getResponseBody().write(body);
			exchange.close();
		});
		server.start();
	}

	@AfterEach
	void stopTheServer()
	{
		server.stop(0);
	}

	@ParameterizedTest(name = "{0}")
	@ValueSource(strings = { "plain", "Grüße", "Ελληνικά", "日本語" })
	@DisplayName("a name arrives at the server and comes back as it was typed")
	void save_keepsTheName(final String name) throws IOException
	{
		BundleApplication saved = clientOfTheServer()
			.save(BundleApplication.builder().name(name).build());

		assertTrue(received.contains("\"" + name + "\""), "the server received " + received);
		assertEquals(name, saved.getName());
	}

	private GenericRestClient<BundleApplication> clientOfTheServer()
	{
		String url = "http://" + server.getAddress().getHostString() + ":"
			+ server.getAddress().getPort() + "/";
		return new BundleApplicationsRestClient()
		{
			@Override
			protected String getBaseRestUrl()
			{
				return url;
			}
		};
	}
}
