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
package io.github.astrapi69.bundle.app.enumtype;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * The unit test class for the enum class {@link ActionRestPath}. The paths are the ones the
 * controllers of the server listen on
 */
class ActionRestPathTest
{

	/**
	 * Test method for {@link ActionRestPath#getValue()}
	 *
	 * @param action
	 *            the action
	 * @param path
	 *            the path the server listens on
	 */
	@ParameterizedTest(name = "{0} is {1}")
	@CsvSource({ "VALUE, /value", "VALUE_WITH_PARAMETERS, /value/with/parameters",
			"PROPERTIES, /properties", "RESOURCE_BUNDLES, /resourcebundles",
			"UPDATE_BUNDLENAME, /update/bundlename", "FIND_ALL_BUNDLE_NAMES, /find/all/bundlenames",
			"FIND_BY_CODE, /find/by/code", "FIND_BY_LOCALE, /find/by/locale",
			"FIND_BY_BUNDLE_NAME, /find/by/bundlename" })
	void getValue(ActionRestPath action, String path)
	{
		assertEquals(path, action.getValue());
	}

	/**
	 * Test method for the actions that every resource has
	 */
	@Test
	void actionsOfEveryResource()
	{
		assertEquals("/find", ActionRestPath.ACTION_FIND);
		assertEquals("/find/all", ActionRestPath.ACTION_FIND_ALL);
		assertEquals("/update", ActionRestPath.ACTION_UPDATE);
		assertEquals("/save/or/update", ActionRestPath.ACTION_SAVE_OR_UPDATE);
	}

}
