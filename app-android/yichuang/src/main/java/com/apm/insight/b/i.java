package com.apm.insight.b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f575a;

    /* renamed from: b, reason: collision with root package name */
    private static Printer f576b;
    private static e d;
    private static volatile a e;

    /* renamed from: c, reason: collision with root package name */
    private static final CopyOnWriteArrayList<e> f577c = new CopyOnWriteArrayList<>();
    private static volatile boolean f = false;
    private static long g = 0;
    private static int h = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(long j);
    }

    public static void a() {
        if (f575a) {
            return;
        }
        f575a = true;
        f576b = new Printer() { // from class: com.apm.insight.b.i.1
            @Override // android.util.Printer
            public void println(String str) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                boolean z = false;
                if (str.charAt(0) == '>') {
                    z = true;
                } else if (str.charAt(0) != '<') {
                    return;
                }
                i.a(z, str);
            }
        };
        j.a();
        j.a(f576b);
    }

    public static void a(e eVar) {
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f577c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(eVar);
        }
    }

    public static void a(boolean z, String str) {
        e eVar;
        e eVar2;
        long nanoTime = System.nanoTime();
        e.f544a = nanoTime / 1000000;
        e.f545b = SystemClock.currentThreadTimeMillis();
        if (z && (eVar2 = d) != null && eVar2.a()) {
            d.a(str);
        }
        CopyOnWriteArrayList<e> copyOnWriteArrayList = f577c;
        for (int i = 0; i < copyOnWriteArrayList.size(); i++) {
            e eVar3 = (e) ZeusTransformUtils.preCheckCast(copyOnWriteArrayList.get(i), e.class, "com.byted.broadcast.lite");
            if (eVar3 != null && eVar3.a()) {
                boolean z2 = eVar3.f546c;
                if (z) {
                    if (!z2) {
                        eVar3.a(str);
                    }
                } else if (z2) {
                    eVar3.b(str);
                }
            } else if (!z && eVar3.f546c) {
                eVar3.b("");
            }
        }
        if (!z && (eVar = d) != null && eVar.a()) {
            d.b("");
        }
        if (f) {
            g += System.nanoTime() - nanoTime;
            int i2 = h;
            h = i2 + 1;
            if (i2 >= 1000) {
                if (e != null) {
                    e.a(g);
                }
                h = 0;
                g = 0L;
                f = false;
            }
        }
    }
}
