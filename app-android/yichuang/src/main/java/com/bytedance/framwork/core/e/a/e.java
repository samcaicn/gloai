package com.bytedance.framwork.core.e.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LogReporter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements com.bytedance.framwork.core.e.b.b {
    private volatile long a = 60000;
    private volatile long b = 1048576;
    private com.bytedance.a.a.a.a<b> c = new com.bytedance.a.a.a.a<>(10);
    private volatile j d;
    private boolean e;
    private long f;

    public static e a() {
        return a.a;
    }

    public synchronized void a(long j) {
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "setLoopInterval:" + j);
        }
        if (j > 0 && this.a != j) {
            this.a = Math.min(j, this.a);
        }
    }

    public synchronized void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        com.bytedance.framwork.core.e.b.a.a().a(this);
    }

    @Override // com.bytedance.framwork.core.e.b.b
    public void onTimeEvent(long j) {
        if (j - this.f >= this.a) {
            d();
            this.f = System.currentTimeMillis();
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "onTimeEvent");
            }
        }
    }

    public void a(j jVar) {
        this.d = jVar;
    }

    private void d() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            e();
            f();
            if (k.c()) {
                g();
            }
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "LogReporter One Loop Cost:" + (System.currentTimeMillis() - currentTimeMillis));
            }
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "report", th);
        }
    }

    private void e() {
        try {
            if (this.d != null) {
                this.d.a();
            }
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "flushBuffer", th);
        }
    }

    public synchronized void c() {
        try {
            g();
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "forceReport", th);
        }
    }

    private void f() {
        if (this.c.b()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (!this.c.b()) {
            arrayList.add(this.c.a());
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.c.a(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar != null) {
                int a2 = bVar.a();
                if (i == 0 || i + a2 < this.b) {
                    i += a2;
                    arrayList.add(bVar);
                } else {
                    f.a().a(arrayList);
                    arrayList.clear();
                    arrayList.add(bVar);
                    i = a2;
                }
            }
        }
        f.a().a(arrayList);
    }

    private void g() {
        ArrayList arrayList = new ArrayList();
        if (this.d != null) {
            List<File> b = this.d.b();
            if (!com.bytedance.a.a.e.a(b)) {
                arrayList.addAll(b);
            }
        }
        if (com.bytedance.a.a.e.a(arrayList)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            File file = (File) ZeusTransformUtils.preCheckCast(arrayList.get(i2), File.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (file.exists()) {
                b a2 = b.a(file);
                if (a2 == null) {
                    if (k.d()) {
                        com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "logFile invalid. delete now.");
                    }
                    file.delete();
                } else {
                    int a3 = a2.a();
                    if (i == 0 || i + a3 < this.b) {
                        i += a3;
                        arrayList2.add(a2);
                    } else {
                        f.a().a(arrayList2);
                        return;
                    }
                }
            } else {
                com.bytedance.framwork.core.e.a.c.d.c("APM-SDK", "reportFile file is not exist:" + file.getAbsolutePath());
            }
        }
        if (com.bytedance.a.a.e.a(arrayList2)) {
            return;
        }
        f.a().a(arrayList2);
    }

    public void a(b bVar) {
        if (bVar == null) {
            return;
        }
        this.c.a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LogReporter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private static final e a = new e();
    }
}
