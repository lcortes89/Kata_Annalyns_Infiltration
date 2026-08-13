package org.factoriaf5.infiltration;

/**
 * Reglas de infiltración de Annalyn según el estado de los guardias.
 */
public final class AnnalynsInfiltration {

    private AnnalynsInfiltration() {
    }

    public static boolean canFastAttack(boolean knightIsAwake) {
        return !knightIsAwake;
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
        return knightIsAwake || archerIsAwake || prisonerIsAwake;
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
        return !archerIsAwake && prisonerIsAwake;
    }

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake,
            boolean petDogIsPresent) {
        return !archerIsAwake && (petDogIsPresent || !knightIsAwake && prisonerIsAwake);
    }

}
