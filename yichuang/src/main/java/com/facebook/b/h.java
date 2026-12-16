package com.facebook.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SimpleDataSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h<T> extends a<T> {
    private h() {
    }

    public static <T> h<T> k() {
        return new h<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.b.a
    public boolean setResult(T t, boolean z) {
        return super.setResult(com.facebook.common.internal.h.a(t), z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setResult(T t) {
        return super.setResult(com.facebook.common.internal.h.a(t), true);
    }

    @Override // com.facebook.b.a
    public boolean a(Throwable th) {
        return super.a((Throwable) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(th), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.b.a
    public boolean a(float f) {
        return super.a(f);
    }
}
