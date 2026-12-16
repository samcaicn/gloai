package com.bytedance.android.live.core.rxutils.autodispose.a.a;

import android.os.Looper;
import io.reactivex.functions.BooleanSupplier;

/* compiled from: AutoDisposeAndroidUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final BooleanSupplier f3418a = new BooleanSupplier() { // from class: com.bytedance.android.live.core.rxutils.autodispose.a.a.-$$Lambda$a$WPIjo27-LBhCwVLgAreOvCk81jU
        public final boolean getAsBoolean() {
            boolean b2;
            b2 = a.b();
            return b2;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b() throws Exception {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean a() {
        return com.bytedance.android.live.core.rxutils.autodispose.a.a.a(f3418a);
    }
}
