package com.bytedance.android.livesdk.gift.guide.di;

import com.bytedance.android.livesdk.gift.platform.core.providers.GuideDialogFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GuideModule_ProvideGuideDialogFactory implements Factory<GuideDialogFactory> {
    private final GuideModule module;

    public GuideModule_ProvideGuideDialogFactory(GuideModule guideModule) {
        this.module = guideModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public GuideDialogFactory m315get() {
        return provideInstance(this.module);
    }

    public static GuideDialogFactory provideInstance(GuideModule guideModule) {
        return proxyProvideGuideDialog(guideModule);
    }

    public static GuideModule_ProvideGuideDialogFactory create(GuideModule guideModule) {
        return new GuideModule_ProvideGuideDialogFactory(guideModule);
    }

    public static GuideDialogFactory proxyProvideGuideDialog(GuideModule guideModule) {
        return (GuideDialogFactory) ZeusTransformUtils.preCheckCast(d.a(guideModule.a(), "Cannot return null from a non-@Nullable @Provides method"), GuideDialogFactory.class, "com.byted.broadcast.lite");
    }
}
