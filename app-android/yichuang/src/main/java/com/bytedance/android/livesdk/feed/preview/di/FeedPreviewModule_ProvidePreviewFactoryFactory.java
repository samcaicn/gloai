package com.bytedance.android.livesdk.feed.preview.di;

import com.bytedance.android.livesdk.feed.preview.IPreviewFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FeedPreviewModule_ProvidePreviewFactoryFactory implements Factory<IPreviewFactory> {
    private final a module;

    public FeedPreviewModule_ProvidePreviewFactoryFactory(a aVar) {
        this.module = aVar;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IPreviewFactory m272get() {
        return provideInstance(this.module);
    }

    public static IPreviewFactory provideInstance(a aVar) {
        return proxyProvidePreviewFactory(aVar);
    }

    public static FeedPreviewModule_ProvidePreviewFactoryFactory create(a aVar) {
        return new FeedPreviewModule_ProvidePreviewFactoryFactory(aVar);
    }

    public static IPreviewFactory proxyProvidePreviewFactory(a aVar) {
        return (IPreviewFactory) ZeusTransformUtils.preCheckCast(d.a(aVar.a(), "Cannot return null from a non-@Nullable @Provides method"), IPreviewFactory.class, "com.byted.broadcast.lite");
    }
}
