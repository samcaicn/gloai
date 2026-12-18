package com.bytedance.android.livesdk.b_;

import android.text.TextUtils;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnyWhereDoorManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private static a a;
    private Interceptor b;
    private boolean c = false;

    private a() {
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public Interceptor b() {
        return this.b;
    }

    public boolean c() {
        return this.c && TextUtils.equals("local_test", ((IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).getChannel());
    }
}
