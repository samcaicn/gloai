package com.bytedance.android.live.browser.di;

import com.bytedance.android.live.browser.H5Service;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class H5Module_ProvideInternalServiceFactory implements Factory<H5Service> {
    private final H5Module module;

    public H5Module_ProvideInternalServiceFactory(H5Module h5Module) {
        this.module = h5Module;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public H5Service m52get() {
        return provideInstance(this.module);
    }

    public static H5Service provideInstance(H5Module h5Module) {
        return proxyProvideInternalService(h5Module);
    }

    public static H5Module_ProvideInternalServiceFactory create(H5Module h5Module) {
        return new H5Module_ProvideInternalServiceFactory(h5Module);
    }

    public static H5Service proxyProvideInternalService(H5Module h5Module) {
        return (H5Service) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(h5Module.a(), "Cannot return null from a non-@Nullable @Provides method"), H5Service.class, "com.byted.broadcast.lite");
    }
}
