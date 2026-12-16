package com.bytedance.android.live.core.monitor;

import android.text.TextUtils;
import com.bytedance.android.live.core.a.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MonitorLogContainer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private static volatile h f3309a;

    /* renamed from: c, reason: collision with root package name */
    private int f3311c = 50;

    /* renamed from: b, reason: collision with root package name */
    private c<Object, String> f3310b = new c<>(50);

    private h() {
    }

    public static h a() {
        if (f3309a == null) {
            synchronized (h.class) {
                if (f3309a == null) {
                    f3309a = new h();
                }
            }
        }
        return f3309a;
    }

    public void b() {
        c<Object, String> cVar = this.f3310b;
        if (cVar != null) {
            cVar.a();
        }
    }

    public void a(Object obj, String str) {
        if (obj == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f3310b.a(obj, str);
    }

    public String a(Object obj) {
        String str = obj != null ? (String) ZeusTransformUtils.preCheckCast(this.f3310b.a((c<Object, String>) obj), String.class, "com.byted.broadcast.lite") : "";
        return TextUtils.isEmpty(str) ? "" : str;
    }
}
