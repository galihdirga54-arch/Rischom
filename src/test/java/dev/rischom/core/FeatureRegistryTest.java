package dev.rischom.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FeatureRegistryTest {
    private FeatureModule module(String id, FeatureDomain domain) {
        return new FeatureModule() {
            @Override public String id() { return id; }
            @Override public String displayName() { return id; }
            @Override public FeatureDomain domain() { return domain; }
        };
    }

    @Test
    void registersAndFindsModules() {
        FeatureRegistry registry = new FeatureRegistry();
        FeatureModule animation = module("animation.core", FeatureDomain.ANIMATION);

        registry.register(animation);

        assertEquals(1, registry.size());
        assertSame(animation, registry.find("animation.core").orElseThrow());
    }

    @Test
    void rejectsDuplicateIds() {
        FeatureRegistry registry = new FeatureRegistry();
        registry.register(module("player.layers", FeatureDomain.PLAYER));

        assertThrows(IllegalStateException.class,
                () -> registry.register(module("player.layers", FeatureDomain.PLAYER)));
    }

    @Test
    void filtersModulesByDomainWithoutChangingRegistrationOrder() {
        FeatureRegistry registry = new FeatureRegistry();
        FeatureModule animation = module("animation.core", FeatureDomain.ANIMATION);
        FeatureModule player = module("player.layers", FeatureDomain.PLAYER);
        FeatureModule animationSounds = module("animation.sounds", FeatureDomain.ANIMATION);

        registry.register(animation);
        registry.register(player);
        registry.register(animationSounds);

        assertEquals(java.util.List.of(animation, animationSounds),
                java.util.List.copyOf(registry.inDomain(FeatureDomain.ANIMATION)));
        assertEquals(java.util.List.of(animation, player, animationSounds),
                java.util.List.copyOf(registry.all()));
    }

    @Test
    void rejectsBlankIds() {
        FeatureRegistry registry = new FeatureRegistry();
        assertThrows(IllegalArgumentException.class,
                () -> registry.register(module("  ", FeatureDomain.ADVANCED)));
    }
}
