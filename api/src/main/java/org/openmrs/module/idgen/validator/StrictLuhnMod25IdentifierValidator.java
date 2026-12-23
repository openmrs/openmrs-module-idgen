/**
 * The contents of this file are subject to the OpenMRS Public License
 * Version 1.0 (the "License"); you may not use this file except in
 * compliance with the License. You may obtain a copy of the License at
 * http://license.openmrs.org
 *
 * Software distributed under the License is distributed on an "AS IS"
 * basis, WITHOUT WARRANTY OF ANY KIND, either express or implied. See the
 * License for the specific language governing rights and limitations
 * under the License.
 *
 * Copyright (C) OpenMRS, LLC.  All Rights Reserved.
 */
package org.openmrs.module.idgen.validator;

/**
 * A variant of {@link LuhnMod25IdentifierValidator} that catches every single-character error and every
 * swap of two neighbouring characters. It has the same base characters, but often gives a different check
 * digit, so the two are not interchangeable for identifiers that already exist.
 */
public class StrictLuhnMod25IdentifierValidator extends LuhnMod25IdentifierValidator {
	
	/**
	 * @see LuhnModNIdentifierValidator#getName()
	 */
	@Override
	public String getName() {
		return "Strict " + super.getName();
	}
	
	/**
	 * Keeps only the remainder. The number of base characters is odd, so doubling still gives every
	 * character its own value.
	 * 
	 * @see LuhnModNIdentifierValidator#reduceAddend(int, int)
	 */
	@Override
	protected int reduceAddend(int addend, int mod) {
		return addend % mod;
	}
}
