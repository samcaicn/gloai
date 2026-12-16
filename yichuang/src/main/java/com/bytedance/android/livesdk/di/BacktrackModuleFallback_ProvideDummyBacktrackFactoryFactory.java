package com.bytedance.android.livesdk.di;

import com.bytedance.android.livesdk.audiencerecord.BacktrackModuleFactory;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BacktrackModuleFallback_ProvideDummyBacktrackFactoryFactory implements Factory<BacktrackModuleFactory> {
    private final BacktrackModuleFallback module;

    public BacktrackModuleFallback_ProvideDummyBacktrackFactoryFactory(BacktrackModuleFallback backtrackModuleFallback) {
        this.module = backtrackModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public BacktrackModuleFactory m224get() {
        return provideInstance(this.module);
    }

    public static BacktrackModuleFactory provideInstance(BacktrackModuleFallback backtrackModuleFallback) {
        return proxyProvideDummyBacktrackFactory(backtrackModuleFallback);
    }

    public static BacktrackModuleFallback_ProvideDummyBacktrackFactoryFactory create(BacktrackModuleFallback backtrackModuleFallback) {
        return new BacktrackModuleFallback_ProvideDummyBacktrackFactoryFactory(backtrackModuleFallback);
    }

    public static BacktrackModuleFactory proxyProvideDummyBacktrackFactory(BacktrackModuleFallback backtrackModuleFallback) {
        return backtrackModuleFallback.a();
    }
}
