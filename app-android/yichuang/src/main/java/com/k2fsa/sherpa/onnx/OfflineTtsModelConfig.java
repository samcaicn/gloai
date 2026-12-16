package com.k2fsa.sherpa.onnx;

import com.meicam.sdk.NvsMakeupEffectInfo;
import l.m.b.d;
import l.m.b.f;

/* compiled from: Tts.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class OfflineTtsModelConfig {
    private boolean debug;
    private OfflineTtsKittenModelConfig kitten;
    private OfflineTtsKokoroModelConfig kokoro;
    private OfflineTtsMatchaModelConfig matcha;
    private int numThreads;
    private String provider;
    private OfflineTtsVitsModelConfig vits;

    public OfflineTtsModelConfig() {
        this(null, null, null, null, 0, false, null, 127, null);
    }

    public OfflineTtsModelConfig(OfflineTtsVitsModelConfig offlineTtsVitsModelConfig, OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, int i, boolean z, String str) {
        f.e(offlineTtsVitsModelConfig, "vits");
        f.e(offlineTtsMatchaModelConfig, "matcha");
        f.e(offlineTtsKokoroModelConfig, "kokoro");
        f.e(offlineTtsKittenModelConfig, "kitten");
        f.e(str, "provider");
        this.vits = offlineTtsVitsModelConfig;
        this.matcha = offlineTtsMatchaModelConfig;
        this.kokoro = offlineTtsKokoroModelConfig;
        this.kitten = offlineTtsKittenModelConfig;
        this.numThreads = i;
        this.debug = z;
        this.provider = str;
    }

    public static /* synthetic */ OfflineTtsModelConfig copy$default(OfflineTtsModelConfig offlineTtsModelConfig, OfflineTtsVitsModelConfig offlineTtsVitsModelConfig, OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, int i, boolean z, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            offlineTtsVitsModelConfig = offlineTtsModelConfig.vits;
        }
        if ((i2 & 2) != 0) {
            offlineTtsMatchaModelConfig = offlineTtsModelConfig.matcha;
        }
        OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig2 = offlineTtsMatchaModelConfig;
        if ((i2 & 4) != 0) {
            offlineTtsKokoroModelConfig = offlineTtsModelConfig.kokoro;
        }
        OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig2 = offlineTtsKokoroModelConfig;
        if ((i2 & 8) != 0) {
            offlineTtsKittenModelConfig = offlineTtsModelConfig.kitten;
        }
        OfflineTtsKittenModelConfig offlineTtsKittenModelConfig2 = offlineTtsKittenModelConfig;
        if ((i2 & 16) != 0) {
            i = offlineTtsModelConfig.numThreads;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            z = offlineTtsModelConfig.debug;
        }
        boolean z2 = z;
        if ((i2 & 64) != 0) {
            str = offlineTtsModelConfig.provider;
        }
        return offlineTtsModelConfig.copy(offlineTtsVitsModelConfig, offlineTtsMatchaModelConfig2, offlineTtsKokoroModelConfig2, offlineTtsKittenModelConfig2, i3, z2, str);
    }

    public final OfflineTtsVitsModelConfig component1() {
        return this.vits;
    }

    public final OfflineTtsMatchaModelConfig component2() {
        return this.matcha;
    }

    public final OfflineTtsKokoroModelConfig component3() {
        return this.kokoro;
    }

    public final OfflineTtsKittenModelConfig component4() {
        return this.kitten;
    }

    public final int component5() {
        return this.numThreads;
    }

    public final boolean component6() {
        return this.debug;
    }

    public final String component7() {
        return this.provider;
    }

    public final OfflineTtsModelConfig copy(OfflineTtsVitsModelConfig offlineTtsVitsModelConfig, OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, int i, boolean z, String str) {
        f.e(offlineTtsVitsModelConfig, "vits");
        f.e(offlineTtsMatchaModelConfig, "matcha");
        f.e(offlineTtsKokoroModelConfig, "kokoro");
        f.e(offlineTtsKittenModelConfig, "kitten");
        f.e(str, "provider");
        return new OfflineTtsModelConfig(offlineTtsVitsModelConfig, offlineTtsMatchaModelConfig, offlineTtsKokoroModelConfig, offlineTtsKittenModelConfig, i, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OfflineTtsModelConfig)) {
            return false;
        }
        OfflineTtsModelConfig offlineTtsModelConfig = (OfflineTtsModelConfig) obj;
        return f.a(this.vits, offlineTtsModelConfig.vits) && f.a(this.matcha, offlineTtsModelConfig.matcha) && f.a(this.kokoro, offlineTtsModelConfig.kokoro) && f.a(this.kitten, offlineTtsModelConfig.kitten) && this.numThreads == offlineTtsModelConfig.numThreads && this.debug == offlineTtsModelConfig.debug && f.a(this.provider, offlineTtsModelConfig.provider);
    }

    public final boolean getDebug() {
        return this.debug;
    }

    public final OfflineTtsKittenModelConfig getKitten() {
        return this.kitten;
    }

    public final OfflineTtsKokoroModelConfig getKokoro() {
        return this.kokoro;
    }

    public final OfflineTtsMatchaModelConfig getMatcha() {
        return this.matcha;
    }

    public final int getNumThreads() {
        return this.numThreads;
    }

    public final String getProvider() {
        return this.provider;
    }

    public final OfflineTtsVitsModelConfig getVits() {
        return this.vits;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((((((this.vits.hashCode() * 31) + this.matcha.hashCode()) * 31) + this.kokoro.hashCode()) * 31) + this.kitten.hashCode()) * 31) + this.numThreads) * 31;
        boolean z = this.debug;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode + i) * 31) + this.provider.hashCode();
    }

    public final void setDebug(boolean z) {
        this.debug = z;
    }

    public final void setKitten(OfflineTtsKittenModelConfig offlineTtsKittenModelConfig) {
        f.e(offlineTtsKittenModelConfig, "<set-?>");
        this.kitten = offlineTtsKittenModelConfig;
    }

    public final void setKokoro(OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig) {
        f.e(offlineTtsKokoroModelConfig, "<set-?>");
        this.kokoro = offlineTtsKokoroModelConfig;
    }

    public final void setMatcha(OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig) {
        f.e(offlineTtsMatchaModelConfig, "<set-?>");
        this.matcha = offlineTtsMatchaModelConfig;
    }

    public final void setNumThreads(int i) {
        this.numThreads = i;
    }

    public final void setProvider(String str) {
        f.e(str, "<set-?>");
        this.provider = str;
    }

    public final void setVits(OfflineTtsVitsModelConfig offlineTtsVitsModelConfig) {
        f.e(offlineTtsVitsModelConfig, "<set-?>");
        this.vits = offlineTtsVitsModelConfig;
    }

    public String toString() {
        return "OfflineTtsModelConfig(vits=" + this.vits + ", matcha=" + this.matcha + ", kokoro=" + this.kokoro + ", kitten=" + this.kitten + ", numThreads=" + this.numThreads + ", debug=" + this.debug + ", provider=" + this.provider + ')';
    }

    public /* synthetic */ OfflineTtsModelConfig(OfflineTtsVitsModelConfig offlineTtsVitsModelConfig, OfflineTtsMatchaModelConfig offlineTtsMatchaModelConfig, OfflineTtsKokoroModelConfig offlineTtsKokoroModelConfig, OfflineTtsKittenModelConfig offlineTtsKittenModelConfig, int i, boolean z, String str, int i2, d dVar) {
        this((i2 & 1) != 0 ? new OfflineTtsVitsModelConfig(null, null, null, null, null, 0.0f, 0.0f, 0.0f, NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL, null) : offlineTtsVitsModelConfig, (i2 & 2) != 0 ? new OfflineTtsMatchaModelConfig(null, null, null, null, null, null, 0.0f, 0.0f, NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL, null) : offlineTtsMatchaModelConfig, (i2 & 4) != 0 ? new OfflineTtsKokoroModelConfig(null, null, null, null, null, null, null, 0.0f, NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL, null) : offlineTtsKokoroModelConfig, (i2 & 8) != 0 ? new OfflineTtsKittenModelConfig(null, null, null, null, 0.0f, 31, null) : offlineTtsKittenModelConfig, (i2 & 16) != 0 ? 1 : i, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? "cpu" : str);
    }
}
