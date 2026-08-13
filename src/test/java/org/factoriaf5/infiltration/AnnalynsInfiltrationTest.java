package org.factoriaf5.infiltration;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

/**
 * Tests para las reglas de infiltración de Annalyn.
 */
public class AnnalynsInfiltrationTest {

    @ParameterizedTest(name = "canFastAttack({0}) = {1}")
    @Tag("task:1")
    @CsvSource({
        "false, true",
        "true,  false"
    })
    void canFastAttack(boolean knightIsAwake, boolean expected) {
        assertThat(AnnalynsInfiltration.canFastAttack(knightIsAwake), is(expected));
    }

    @ParameterizedTest(name = "canSpy({0}, {1}, {2}) = {3}")
    @Tag("task:2")
    @CsvSource({
        "false, false, true,  true",
        "false, true,  true,  true",
        "true,  true,  true,  true",
        "true,  false, true,  true",
        "true,  true,  false, true",
        "false, false, false, false",
        "true,  false, false, true",
        "false, true,  false, true"
    })
    void canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean expected) {
        assertThat(AnnalynsInfiltration.canSpy(knightIsAwake, archerIsAwake, prisonerIsAwake), is(expected));
    }

    @ParameterizedTest(name = "canSignalPrisoner({0}, {1}) = {2}")
    @Tag("task:3")
    @CsvSource({
        "true,  false, false",
        "false, false, false",
        "false, true,  true",
        "true,  true,  false"
    })
    void canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake, boolean expected) {
        assertThat(AnnalynsInfiltration.canSignalPrisoner(archerIsAwake, prisonerIsAwake), is(expected));
    }

    @ParameterizedTest(name = "canFreePrisoner({0}, {1}, {2}, {3}) = {4}")
    @Tag("task:4")
    @CsvSource({
        "true,  false, true,  false, false",
        "true,  false, false, false, false",
        "false, false, false, false, false",
        "true,  true,  false, true,  false",
        "true,  true,  true,  false, false",
        "true,  false, true,  true,  true",
        "false, false, false, true,  true",
        "false, true,  false, false, false",
        "true,  false, false, true,  true",
        "false, true,  true,  false, false",
        "false, false, true,  true,  true",
        "false, false, true,  false, true",
        "false, true,  true,  true,  false",
        "false, true,  false, true,  false",
        "true,  true,  true,  true,  false",
        "true,  true,  false, false, false"
    })
    void canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake,
            boolean petDogIsPresent, boolean expected) {
        assertThat(
                AnnalynsInfiltration.canFreePrisoner(knightIsAwake, archerIsAwake, prisonerIsAwake, petDogIsPresent),
                is(expected));
    }

}
