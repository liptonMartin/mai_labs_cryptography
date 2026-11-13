package configs;

import interfaces.SymmetricalAlgorithm;

public sealed interface Config permits RijndaelConfig {
    byte[] getKey();

    SymmetricalAlgorithm createAlgorithm();
}
