package com.bytedance.android.livesdk.feed.di;

import com.bytedance.android.livesdk.feed.preview.IPreviewFactory;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PreviewModuleFallback_ProvidePreviewFactoryFactory implements Factory<IPreviewFactory> {
    private final PreviewModuleFallback module;

    public PreviewModuleFallback_ProvidePreviewFactoryFactory(PreviewModuleFallback previewModuleFallback) {
        this.module = previewModuleFallback;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IPreviewFactory m241get() {
        return provideInstance(this.module);
    }

    public static IPreviewFactory provideInstance(PreviewModuleFallback previewModuleFallback) {
        return proxyProvidePreviewFactory(previewModuleFallback);
    }

    public static PreviewModuleFallback_ProvidePreviewFactoryFactory create(PreviewModuleFallback previewModuleFallback) {
        return new PreviewModuleFallback_ProvidePreviewFactoryFactory(previewModuleFallback);
    }

    public static IPreviewFactory proxyProvidePreviewFactory(PreviewModuleFallback previewModuleFallback) {
        return previewModuleFallback.a();
    }
}
