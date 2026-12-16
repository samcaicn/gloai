package com.bytedance.android.livesdk.gift.middleware.di;

import com.bytedance.android.livesdk.gift.platform.business.config.IGiftConfigFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinConfigModule_ProvideConfigStoreFactory implements Factory<IGiftConfigFactory> {
    private final DouyinConfigModule module;

    public DouyinConfigModule_ProvideConfigStoreFactory(DouyinConfigModule douyinConfigModule) {
        this.module = douyinConfigModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IGiftConfigFactory m318get() {
        return provideInstance(this.module);
    }

    public static IGiftConfigFactory provideInstance(DouyinConfigModule douyinConfigModule) {
        return proxyProvideConfigStore(douyinConfigModule);
    }

    public static DouyinConfigModule_ProvideConfigStoreFactory create(DouyinConfigModule douyinConfigModule) {
        return new DouyinConfigModule_ProvideConfigStoreFactory(douyinConfigModule);
    }

    public static IGiftConfigFactory proxyProvideConfigStore(DouyinConfigModule douyinConfigModule) {
        return (IGiftConfigFactory) ZeusTransformUtils.preCheckCast(d.a(douyinConfigModule.a(), "Cannot return null from a non-@Nullable @Provides method"), IGiftConfigFactory.class, "com.byted.broadcast.lite");
    }
}
