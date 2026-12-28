package dev.rischom.core;

/** Contract for independently managed RISCHOM features. */
public interface FeatureModule {
    String id();
    String displayName();
    FeatureDomain domain();
    default String description() { return ""; }
    default boolean enabledByDefault() { return false; }
    default FeatureState state() { return FeatureState.PLANNED; }
    default void initialize() throws Exception { }
    default void shutdown() throws Exception { }
}
