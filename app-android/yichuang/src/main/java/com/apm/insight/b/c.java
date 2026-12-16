package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.runtime.q;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static long f535b;

    /* renamed from: a, reason: collision with root package name */
    private final b f536a;

    /* renamed from: c, reason: collision with root package name */
    private boolean f537c = false;
    private final Runnable d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        Runnable runnable = new Runnable() { // from class: com.apm.insight.b.c.1
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f537c) {
                    return;
                }
                c.this.f536a.d();
                long unused = c.f535b = SystemClock.uptimeMillis();
                f.a();
                q.b().a(c.this.d, 500L);
                com.apm.insight.runtime.b.a(c.f535b);
            }
        };
        this.d = runnable;
        this.f536a = bVar;
        q.b().a(runnable, PushUIConfigWrapper.dismissTime);
    }

    public static boolean c() {
        return SystemClock.uptimeMillis() - f535b <= 15000;
    }

    public void a() {
        if (this.f537c) {
            return;
        }
        q.b().a(this.d, PushUIConfigWrapper.dismissTime);
    }

    public void b() {
        this.f537c = true;
    }
}
