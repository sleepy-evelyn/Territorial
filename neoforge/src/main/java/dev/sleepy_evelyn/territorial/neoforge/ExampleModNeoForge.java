package dev.sleepy_evelyn.territorial.neoforge;

import net.neoforged.fml.common.Mod;

import dev.sleepy_evelyn.territorial.ExampleMod;

@Mod(ExampleMod.MOD_ID)
public final class ExampleModNeoForge {
    public ExampleModNeoForge() {
        // Run our common setup.
        ExampleMod.init();
    }
}
