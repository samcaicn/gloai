package com.baidu.tiny.yu.nz;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
class e {

    @SuppressLint({"StaticFieldLeak"})
    private static ab.yu.yu.yu.e d;

    @SuppressLint({"StaticFieldLeak"})
    private static Context e;
    static volatile boolean f;
    private static a g;
    private static AtomicInteger a = new AtomicInteger(0);
    private static StringBuilder b = new StringBuilder();
    private static Handler c = new Handler();
    private static Runnable h = new c();
    private static Runnable i = new d();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
    public interface a {
        void a(int i);

        void a(List<com.baidu.tiny.yu.P.c> list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e() {
        a(1);
        ab.yu.yu.P.b.instance.a(h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(List<com.baidu.tiny.yu.P.c> list) {
        Iterator<com.baidu.tiny.yu.P.c> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().c.compareTo("com.baidu.iothubplugin") == 0) {
                return;
            }
        }
        com.baidu.tiny.yu.nz.yu.b.INSTANCE.a(e);
        for (com.baidu.tiny.yu.P.c cVar : com.baidu.tiny.yu.nz.yu.a.a()) {
            if (cVar.c.compareTo("com.baidu.iothubplugin") == 0) {
                list.add(cVar);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(int i2) {
        a.set(i2);
        d.b("state", Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Context context, ab.yu.yu.yu.e eVar, a aVar, StringBuilder sb) {
        e = context;
        d = eVar;
        g = aVar;
        b = sb;
        c.postDelayed(i, 1800000L);
    }
}
