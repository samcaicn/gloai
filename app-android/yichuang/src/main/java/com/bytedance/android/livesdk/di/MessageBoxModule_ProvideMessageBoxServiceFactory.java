package com.bytedance.android.livesdk.di;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import dagger.internal.Factory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MessageBoxModule_ProvideMessageBoxServiceFactory implements Factory<com.bytedance.android.livesdk.w.a> {
    private final MessageBoxModule module;

    public MessageBoxModule_ProvideMessageBoxServiceFactory(MessageBoxModule messageBoxModule) {
        this.module = messageBoxModule;
    }

    /* renamed from: get, reason: merged with bridge method [inline-methods] */
    public com.bytedance.android.livesdk.w.a m225get() {
        return provideInstance(this.module);
    }

    public static com.bytedance.android.livesdk.w.a provideInstance(MessageBoxModule messageBoxModule) {
        return proxyProvideMessageBoxService(messageBoxModule);
    }

    public static MessageBoxModule_ProvideMessageBoxServiceFactory create(MessageBoxModule messageBoxModule) {
        return new MessageBoxModule_ProvideMessageBoxServiceFactory(messageBoxModule);
    }

    public static com.bytedance.android.livesdk.w.a proxyProvideMessageBoxService(MessageBoxModule messageBoxModule) {
        return (com.bytedance.android.livesdk.w.a) ZeusTransformUtils.preCheckCast(dagger.internal.d.a(messageBoxModule.a(), "Cannot return null from a non-@Nullable @Provides method"), com.bytedance.android.livesdk.w.a.class, "com.byted.broadcast.lite");
    }
}
