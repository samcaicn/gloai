package com.ss.videoarch.strategy.b_;

import com.ss.videoarch.strategy.b_.d;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: LSNetworkManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static volatile c a;
    private final f b = new f();
    private d c;

    /* renamed from: d, reason: collision with root package name */
    private a f1337d;

    /* renamed from: e, reason: collision with root package name */
    private e f1338e;

    /* renamed from: f, reason: collision with root package name */
    private ThreadPoolExecutor f1339f;

    public c() {
        a(new d.a().a());
    }

    public static c a() {
        if (a == null) {
            synchronized (c.class) {
                if (a == null) {
                    a = new c();
                }
            }
        }
        return a;
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        this.c = dVar;
        a aVar = new a(dVar);
        this.f1337d = aVar;
        this.f1338e = new e(this.b, aVar);
        this.f1339f = dVar.f1340d;
    }

    public e b() {
        return this.f1338e;
    }

    public ThreadPoolExecutor c() {
        return this.f1339f;
    }
}
