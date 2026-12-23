package org.openmrs.module.idgen.validator;

import org.junit.jupiter.api.Test;
import org.openmrs.api.context.Context;
import org.openmrs.module.idgen.IdgenBaseTest;
import org.openmrs.patient.IdentifierValidator;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class IdentifierValidatorRegistrationTest extends IdgenBaseTest {
	
	@Test
	public void strictLuhnMod25IdentifierValidator_shouldBeAvailableFromPatientService() {
		IdentifierValidator validator = Context.getPatientService()
		        .getIdentifierValidator(StrictLuhnMod25IdentifierValidator.class.getName());
		assertEquals(StrictLuhnMod25IdentifierValidator.class, validator.getClass());
	}
}
