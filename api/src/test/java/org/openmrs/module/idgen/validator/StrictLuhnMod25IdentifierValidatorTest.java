package org.openmrs.module.idgen.validator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class StrictLuhnMod25IdentifierValidatorTest {
	
	private final LuhnMod25IdentifierValidator existing = new LuhnMod25IdentifierValidator();
	
	private final StrictLuhnMod25IdentifierValidator strict = new StrictLuhnMod25IdentifierValidator();
	
	@Test
	public void isValid_shouldRejectEverySingleCharacterError() {
		assertEquals(0, countMissedSubstitutions(strict));
	}
	
	@Test
	public void isValid_shouldRejectEverySwapOfNeighbouringCharacters() {
		String base = strict.getBaseCharacters();
		for (char a : base.toCharArray()) {
			for (char b : base.toCharArray()) {
				String id = strict.getValidIdentifier("" + a + b);
				char check = id.charAt(2);
				if (a != b) {
					assertFalse(strict.isValid("" + b + a + check), id);
				}
				if (b != check) {
					assertFalse(strict.isValid("" + a + check + b), id);
				}
			}
		}
	}
	
	@Test
	public void validateCheckDigit_shouldAgreeWithIsValid() {
		String base = strict.getBaseCharacters();
		for (char a : base.toCharArray()) {
			for (char b : base.toCharArray()) {
				for (char check : base.toCharArray()) {
					String id = "" + a + b + check;
					assertEquals(strict.isValid(id), strict.validateCheckDigit(id), id);
				}
			}
		}
	}
	
	@Test
	public void luhnMod25IdentifierValidator_shouldKeepItsCheckDigits() {
		assertEquals("ACDEFT", existing.getValidIdentifier("ACDEF"));
		assertEquals(600, countMissedSubstitutions(existing));
	}
	
	@Test
	public void getName_shouldDifferFromTheExistingValidator() {
		assertEquals("Luhn Mod-25 Check-Digit Validator", existing.getName());
		assertEquals("Strict Luhn Mod-25 Check-Digit Validator", strict.getName());
	}
	
	/** Replaces each character of every valid three-character identifier and counts those still valid. */
	private int countMissedSubstitutions(LuhnModNIdentifierValidator validator) {
		String base = validator.getBaseCharacters();
		int missed = 0;
		for (char a : base.toCharArray()) {
			for (char b : base.toCharArray()) {
				String id = validator.getValidIdentifier("" + a + b);
				for (int i = 0; i < id.length(); i++) {
					for (char c : base.toCharArray()) {
						if (c != id.charAt(i) && validator.isValid(id.substring(0, i) + c + id.substring(i + 1))) {
							missed++;
						}
					}
				}
			}
		}
		return missed;
	}
}
