package com.bytedance.android.live.saas.middleware.di;

import com.bytedance.android.live.saas.middleware.IBDLiveSdkInit;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;
import dagger.internal.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BDLiveSdkModule2B_ProvideFunctionFactory implements Factory<IBDLiveSdkInit> {
    private final BDLiveSdkModule2B module;

    public BDLiveSdkModule2B_ProvideFunctionFactory(BDLiveSdkModule2B bDLiveSdkModule2B) {
        this.module = bDLiveSdkModule2B;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public IBDLiveSdkInit m32get() {
        return provideInstance(this.module);
    }

    public static IBDLiveSdkInit provideInstance(BDLiveSdkModule2B bDLiveSdkModule2B) {
        return proxyProvideFunction(bDLiveSdkModule2B);
    }

    public static BDLiveSdkModule2B_ProvideFunctionFactory create(BDLiveSdkModule2B bDLiveSdkModule2B) {
        return new BDLiveSdkModule2B_ProvideFunctionFactory(bDLiveSdkModule2B);
    }

    public static IBDLiveSdkInit proxyProvideFunction(BDLiveSdkModule2B bDLiveSdkModule2B) {
        return (IBDLiveSdkInit) ZeusTransformUtils.preCheckCast(d.a(bDLiveSdkModule2B.provideFunction(), "Cannot return null from a non-@Nullable @Provides method"), IBDLiveSdkInit.class, "com.byted.broadcast.lite");
    }
}
