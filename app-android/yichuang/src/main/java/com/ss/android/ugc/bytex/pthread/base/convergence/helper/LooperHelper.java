package com.ss.android.ugc.bytex.pthread.base.convergence.helper;

import android.os.Looper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KProperty;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bR#\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/helper/LooperHelper;", "", "()V", "sLooperLocal", "Ljava/lang/ThreadLocal;", "Landroid/os/Looper;", "getSLooperLocal", "()Ljava/lang/ThreadLocal;", "sLooperLocal$delegate", "Lkotlin/Lazy;", "clearLooper", "", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class LooperHelper {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(LooperHelper.class), "sLooperLocal", "getSLooperLocal()Ljava/lang/ThreadLocal;")), KProperty.class, "com.byted.broadcast.lite")};
    public static final LooperHelper INSTANCE = new LooperHelper();
    private static final Lazy sLooperLocal$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(LooperHelper$sLooperLocal$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));

    private LooperHelper() {
    }

    private final ThreadLocal<Looper> getSLooperLocal() {
        Lazy lazy = sLooperLocal$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        return (ThreadLocal) ZeusTransformUtils.preCheckCast(lazy.a(), ThreadLocal.class, "com.byted.broadcast.lite");
    }

    public final void clearLooper() {
        ThreadLocal<Looper> sLooperLocal;
        try {
            if (Looper.myLooper() == null || (sLooperLocal = getSLooperLocal()) == null) {
                return;
            }
            sLooperLocal.set(null);
        } catch (Throwable unused) {
        }
    }
}
