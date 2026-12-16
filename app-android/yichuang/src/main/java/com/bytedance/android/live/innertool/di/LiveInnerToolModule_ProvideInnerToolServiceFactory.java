package com.bytedance.android.live.innertool.di;

import com.bytedance.android.live.browser.IInnerToolService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveInnerToolModule_ProvideInnerToolServiceFactory implements Factory<IInnerToolService> {
    private final LiveInnerToolModule module;

    public LiveInnerToolModule_ProvideInnerToolServiceFactory(LiveInnerToolModule liveInnerToolModule) {
        this.module = liveInnerToolModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IInnerToolService m126get() {
        return provideInstance(this.module);
    }

    public static IInnerToolService provideInstance(LiveInnerToolModule liveInnerToolModule) {
        return proxyProvideInnerToolService(liveInnerToolModule);
    }

    public static LiveInnerToolModule_ProvideInnerToolServiceFactory create(LiveInnerToolModule liveInnerToolModule) {
        return new LiveInnerToolModule_ProvideInnerToolServiceFactory(liveInnerToolModule);
    }

    public static IInnerToolService proxyProvideInnerToolService(LiveInnerToolModule liveInnerToolModule) {
        return (IInnerToolService) ZeusTransformUtils.preCheckCast(d.a(liveInnerToolModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IInnerToolService.class, "com.byted.broadcast.lite");
    }
}
