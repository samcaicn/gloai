package com.bytedance.android.livesdk.gift.fastgift.di;

import com.bytedance.android.livesdk.gift.platform.core.providers.ViewFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FastGiftModule_ProvideFastGiftViewFactory implements Factory<ViewFactory> {
    private final FastGiftModule module;

    public FastGiftModule_ProvideFastGiftViewFactory(FastGiftModule fastGiftModule) {
        this.module = fastGiftModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public ViewFactory m311get() {
        return provideInstance(this.module);
    }

    public static ViewFactory provideInstance(FastGiftModule fastGiftModule) {
        return proxyProvideFastGiftView(fastGiftModule);
    }

    public static FastGiftModule_ProvideFastGiftViewFactory create(FastGiftModule fastGiftModule) {
        return new FastGiftModule_ProvideFastGiftViewFactory(fastGiftModule);
    }

    public static ViewFactory proxyProvideFastGiftView(FastGiftModule fastGiftModule) {
        return (ViewFactory) ZeusTransformUtils.preCheckCast(d.a(fastGiftModule.a(), "Cannot return null from a non-@Nullable @Provides method"), ViewFactory.class, "com.byted.broadcast.lite");
    }
}
