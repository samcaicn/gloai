package com.bytedance.android.livesdk.gift.guide.di;

import com.bytedance.android.livesdk.gift.platform.core.providers.GuidePresenterFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GuideModule_ProvideGuidePresenterFactory implements Factory<GuidePresenterFactory> {
    private final GuideModule module;

    public GuideModule_ProvideGuidePresenterFactory(GuideModule guideModule) {
        this.module = guideModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuidePresenterFactory m316get() {
        return provideInstance(this.module);
    }

    public static GuidePresenterFactory provideInstance(GuideModule guideModule) {
        return proxyProvideGuidePresenter(guideModule);
    }

    public static GuideModule_ProvideGuidePresenterFactory create(GuideModule guideModule) {
        return new GuideModule_ProvideGuidePresenterFactory(guideModule);
    }

    public static GuidePresenterFactory proxyProvideGuidePresenter(GuideModule guideModule) {
        return (GuidePresenterFactory) ZeusTransformUtils.preCheckCast(d.a(guideModule.b(), "Cannot return null from a non-@Nullable @Provides method"), GuidePresenterFactory.class, "com.byted.broadcast.lite");
    }
}
