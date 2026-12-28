package dev.rischom.core;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/** Deterministic registry. Duplicate IDs are rejected rather than silently replaced. */
public final class FeatureRegistry {
    private final Map<String, FeatureModule> modules = new LinkedHashMap<>();

    public synchronized void register(FeatureModule module) {
        if (module == null) throw new IllegalArgumentException("module must not be null");
        String id = module.id();
        if (id == null || id.isBlank()) throw new IllegalArgumentException("module id must not be blank");
        if (modules.putIfAbsent(id, module) != null) {
            throw new IllegalStateException("Duplicate RISCHOM feature id: " + id);
        }
    }

    public synchronized Optional<FeatureModule> find(String id) {
        return Optional.ofNullable(modules.get(id));
    }

    public synchronized Collection<FeatureModule> all() {
        return Collections.unmodifiableList(java.util.List.copyOf(modules.values()));
    }

    public synchronized Collection<FeatureModule> inDomain(FeatureDomain domain) {
        return modules.values().stream().filter(module -> module.domain() == domain).toList();
    }

    public synchronized int size() { return modules.size(); }
}
