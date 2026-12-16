package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.H5Service;
import com.bytedance.android.live.browser.IH5Service;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class H5Module_ProvideH5ServiceFactory implements Factory<IH5Service> {
    private final javax.inject.a<H5Service> h5ServiceProvider;
    private final H5Module module;

    public H5Module_ProvideH5ServiceFactory(H5Module h5Module, javax.inject.a<H5Service> aVar) {
        javax.inject.a<H5Service> aVar2 = (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite");
        this.module = h5Module;
        this.h5ServiceProvider = aVar2;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IH5Service m51get() {
        return provideInstance(this.module, this.h5ServiceProvider);
    }

    public static IH5Service provideInstance(H5Module h5Module, javax.inject.a<H5Service> aVar) {
        return proxyProvideH5Service(h5Module, (H5Service) ZeusTransformUtils.preCheckCast(((javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite")).get(), H5Service.class, "com.byted.broadcast.lite"));
    }

    public static H5Module_ProvideH5ServiceFactory create(H5Module h5Module, javax.inject.a<H5Service> aVar) {
        return new H5Module_ProvideH5ServiceFactory(h5Module, (javax.inject.a) ZeusTransformUtils.wrapperContextForParams(aVar, javax.inject.a.class, "com.byted.broadcast.lite"));
    }

    public static IH5Service proxyProvideH5Service(H5Module h5Module, H5Service h5Service) {
        return (IH5Service) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(h5Module.a(h5Service), "Cannot return null from a non-@Nullable @Provides method"), IH5Service.class, "com.byted.broadcast.lite");
    }
}
