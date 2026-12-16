package com.ss.optimizer.live.sdk.a;

import com.ss.optimizer.live.sdk.a.c;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: LiveSDKManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d {
    private static volatile d a;
    private final f b = new f();
    private c c;

    /* renamed from: d, reason: collision with root package name */
    private a f1047d;

    /* renamed from: e, reason: collision with root package name */
    private e f1048e;

    /* renamed from: f, reason: collision with root package name */
    private ThreadPoolExecutor f1049f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1050g;

    public d() {
        a(new c.a().a());
    }

    public static d a() {
        if (a == null) {
            synchronized (d.class) {
                if (a == null) {
                    a = new d();
                }
            }
        }
        return a;
    }

    public void a(c cVar) {
        if (cVar == null) {
            return;
        }
        this.c = cVar;
        a aVar = new a(cVar);
        this.f1047d = aVar;
        this.f1048e = new e(this.b, aVar, cVar.h, cVar.i);
        this.f1049f = cVar.f1040e;
        this.f1050g = cVar.f1041f;
    }

    public a b() {
        return this.f1047d;
    }

    public e c() {
        return this.f1048e;
    }

    public ThreadPoolExecutor d() {
        return this.f1049f;
    }

    public boolean e() {
        return this.f1050g;
    }
}
