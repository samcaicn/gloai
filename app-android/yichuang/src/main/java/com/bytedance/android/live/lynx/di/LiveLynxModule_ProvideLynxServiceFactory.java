package com.bytedance.android.live.lynx.di;

import com.bytedance.android.live.browser.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveLynxModule_ProvideLynxServiceFactory implements Factory<r> {
    private final LiveLynxModule module;

    public LiveLynxModule_ProvideLynxServiceFactory(LiveLynxModule liveLynxModule) {
        this.module = liveLynxModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m23get() {
        return provideInstance(this.module);
    }

    public static r provideInstance(LiveLynxModule liveLynxModule) {
        return proxyProvideLynxService(liveLynxModule);
    }

    public static LiveLynxModule_ProvideLynxServiceFactory create(LiveLynxModule liveLynxModule) {
        return new LiveLynxModule_ProvideLynxServiceFactory(liveLynxModule);
    }

    public static r proxyProvideLynxService(LiveLynxModule liveLynxModule) {
        return (r) ZeusTransformUtils.preCheckCast(d.a(liveLynxModule.a(), "Cannot return null from a non-@Nullable @Provides method"), r.class, "com.byted.broadcast.lite");
    }
}
