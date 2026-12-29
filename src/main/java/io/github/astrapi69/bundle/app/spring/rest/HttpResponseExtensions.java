package io.github.astrapi69.bundle.app.spring.rest;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.util.EntityUtils;

import com.fasterxml.jackson.core.JsonProcessingException;

import io.github.astrapi69.json.JsonStringToObjectExtensions;
import io.github.astrapi69.json.ObjectToJsonExtensions;

public final class HttpResponseExtensions
{
	private HttpResponseExtensions()
	{
	}

	public static <T> T readEntity(HttpResponse response, final Class<T> clazz) throws IOException
	{
		String json = readJson(response);
		T object = null;
		if (StringUtils.isNotEmpty(json))
		{
			object = JsonStringToObjectExtensions.toObject(json, clazz);
		}
		return object;
	}


	public static <T> List<T> readListEntity(HttpResponse response, final Class<T> clazz)
		throws IOException
	{
		String json = readJson(response);
		List<T> object = null;
		if (StringUtils.isNotEmpty(json))
		{
			object = JsonStringToObjectExtensions.toObjectList(json, clazz);
		}
		return object;
	}

	/**
	 * Reads the JSON of an answer. It is UTF-8 (RFC 8259, section 8.1) unless the answer names
	 * another charset, and never the charset of this computer
	 */
	private static String readJson(HttpResponse response) throws IOException
	{
		return EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
	}

	public static <T> StringEntity getStringEntity(T object) throws JsonProcessingException
	{
		String jsonString = ObjectToJsonExtensions.toJson(object);
		StringEntity input = new StringEntity(jsonString, StandardCharsets.UTF_8);
		input.setContentType("application/json");
		return input;
	}

	public static <T> HttpPost newHttpPost(String url, T stringEntityObject)
		throws JsonProcessingException
	{
		HttpPost post = new HttpPost(url);
		StringEntity input = HttpResponseExtensions.getStringEntity(stringEntityObject);
		post.setEntity(input);
		return post;
	}
}
