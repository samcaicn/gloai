package com.bytedance.android.live.browser.di;

import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridBaseModule_ProvideGsonFactory implements Factory<Gson> {
    private final HybridBaseModule module;

    public HybridBaseModule_ProvideGsonFactory(HybridBaseModule hybridBaseModule) {
        this.module = hybridBaseModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public Gson m54get() {
        return provideInstance(this.module);
    }

    public static Gson provideInstance(HybridBaseModule hybridBaseModule) {
        return proxyProvideGson(hybridBaseModule);
    }

    public static HybridBaseModule_ProvideGsonFactory create(HybridBaseModule hybridBaseModule) {
        return new HybridBaseModule_ProvideGsonFactory(hybridBaseModule);
    }

    public static Gson proxyProvideGson(HybridBaseModule hybridBaseModule) {
        return (Gson) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(hybridBaseModule.a(), "Cannot return null from a non-@Nullable @Provides method"), Gson.class, "com.byted.broadcast.lite");
    }
}
