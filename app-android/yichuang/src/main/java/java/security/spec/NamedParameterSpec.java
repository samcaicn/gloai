package java.security.spec;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class NamedParameterSpec implements AlgorithmParameterSpec {
    private String name;
    public static final NamedParameterSpec X25519 = new NamedParameterSpec("X25519");
    public static final NamedParameterSpec X448 = new NamedParameterSpec("X448");
    public static final NamedParameterSpec ED25519 = new NamedParameterSpec("Ed25519");
    public static final NamedParameterSpec ED448 = new NamedParameterSpec("Ed448");

    public NamedParameterSpec(String stdName) {
        Objects.requireNonNull(stdName, "stdName must not be null");
        this.name = stdName;
    }

    public String getName() {
        return this.name;
    }
}
