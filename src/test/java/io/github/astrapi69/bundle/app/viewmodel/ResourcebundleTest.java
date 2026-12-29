/**
 * The MIT License
 * <p>
 * Copyright (C) 2015 Asterios Raptis
 * <p>
 * Permission is hereby granted, free of charge, to any person obtaining
 * a copy of this software and associated documentation files (the
 * "Software"), to deal in the Software without restriction, including
 * without limitation the rights to use, copy, modify, merge, publish,
 * distribute, sublicense, and/or sell copies of the Software, and to
 * permit persons to whom the Software is furnished to do so, subject to
 * the following conditions:
 * <p>
 * The above copyright notice and this permission notice shall be
 * included in all copies or substantial portions of the Software.
 * <p>
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF
 * MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE
 * LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION
 * OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION
 * WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */
package io.github.astrapi69.bundle.app.viewmodel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import io.github.astrapi69.json.JsonStringToObjectExtensions;
import io.github.astrapi69.json.ObjectToJsonExtensions;

/**
 * The unit test class for the class {@link Resourcebundle} and the view models it holds, in the way
 * the rest clients write and read them
 */
class ResourcebundleTest
{

	private static Resourcebundle newResourcebundle()
	{
		LanguageLocale locale = LanguageLocale.builder().id(UUID.randomUUID()).version(1)
			.locale("de").build();
		BundleApplication owner = BundleApplication.builder().id(UUID.randomUUID()).version(2)
			.name("foo-dating.com").defaultLocale(locale).supportedLocales(Set.of(locale)).build();
		BundleName bundleName = BundleName.builder().id(UUID.randomUUID()).version(3)
			.baseName(BaseName.builder().name("messages").build()).filepath("src/main/resources")
			.locale(locale).owner(owner).build();
		return Resourcebundle.builder().id(UUID.randomUUID()).version(4).bundleName(bundleName)
			.key(PropertiesKey.builder().name("label.first.name").build())
			.value(PropertiesValue.builder().name("Vorname").build()).build();
	}

	/**
	 * A resource bundle comes back from its json with every view model it holds
	 *
	 * @throws IOException
	 *             is thrown if the json cannot be read
	 */
	@Test
	void comesBackFromItsJson() throws IOException
	{
		Resourcebundle expected = newResourcebundle();

		Resourcebundle actual = JsonStringToObjectExtensions
			.toObject(ObjectToJsonExtensions.toJson(expected), Resourcebundle.class);

		assertEquals(expected, actual);
	}

	/**
	 * A field the server adds is passed over
	 *
	 * @throws IOException
	 *             is thrown if the json cannot be read
	 */
	@Test
	void passesOverAFieldItDoesNotKnow() throws IOException
	{
		Resourcebundle expected = newResourcebundle();
		String json = ObjectToJsonExtensions.toJson(expected).replaceFirst("\\{",
			"{\"created\":\"2026-12-29\",");

		assertEquals(expected, JsonStringToObjectExtensions.toObject(json, Resourcebundle.class));
	}

}
