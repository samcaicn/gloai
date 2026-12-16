package com.baidu.tiny.yu.nz;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.callback.DefaultResultService;
import com.baidu.tiny.yu.P.c;
import com.baidu.tiny.yu.nz.b;
import com.baidu.tiny.yu.nz.e;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class i {
    private static String a;
    private static String b;

    @SuppressLint({"StaticFieldLeak"})
    private static ab.yu.yu.yu.e c;

    @SuppressLint({"StaticFieldLeak"})
    private static Context d;
    private static List<com.baidu.tiny.yu.P.c> e = new CopyOnWriteArrayList();
    private static List<com.baidu.tiny.yu.P.c> f = new CopyOnWriteArrayList();
    private static StringBuilder g = new StringBuilder();
    private static StringBuilder h = new StringBuilder();
    private static e.a i = new g();
    private static volatile boolean j = false;
    private static b.InterfaceC0002b k = new h();

    public static boolean e() {
        return j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<com.baidu.tiny.yu.P.c> c(List<com.baidu.tiny.yu.P.c> list) {
        LinkedList linkedList = new LinkedList();
        List<com.baidu.tiny.yu.P.c> c2 = com.baidu.tiny.yu.ab.a.c(d);
        StringBuilder sb = new StringBuilder();
        for (com.baidu.tiny.yu.P.c cVar : c2) {
            com.baidu.tiny.yu.P.c cVar2 = null;
            for (com.baidu.tiny.yu.P.c cVar3 : list) {
                if (cVar.c.equals(cVar3.c)) {
                    cVar2 = cVar3;
                }
            }
            if (cVar2 == null) {
                sb.append("0");
                sb.append(cVar.c);
                sb.append("+");
                sb.append(cVar.b);
                sb.append(";");
            }
        }
        for (com.baidu.tiny.yu.P.c cVar4 : list) {
            if (ab.yu.Vb.a.a()) {
                ab.yu.Vb.a.e(cVar4.c + "+" + cVar4.b);
            }
            com.baidu.tiny.yu.P.d dVar = new com.baidu.tiny.yu.P.d(cVar4.b);
            boolean z = false;
            boolean z2 = true;
            for (com.baidu.tiny.yu.P.c cVar5 : c2) {
                int a2 = new com.baidu.tiny.yu.P.d(cVar5.b).a();
                if (cVar5.c.equals(cVar4.c)) {
                    ab.yu.yu.ab.a.c(Tiny.TAG, "plugin had been installed, compare the version old : " + a2 + " new : " + dVar);
                    if (a2 >= dVar.a()) {
                        ab.yu.yu.ab.a.c(Tiny.TAG, "local is up to date, need't download ");
                        for (c.b bVar : cVar4.d) {
                            if (bVar.d) {
                                ab.yu.yu.ab.a.c(Tiny.TAG, "local is up to date and the entity is auto, so start the entity");
                                b(cVar5, bVar);
                                try {
                                    Thread.sleep(500L);
                                } catch (InterruptedException e2) {
                                    ab.yu.yu.ab.a.d(Tiny.TAG, e2.toString());
                                }
                            }
                        }
                        z = true;
                        z2 = false;
                    } else {
                        ab.yu.yu.ab.a.c(Tiny.TAG, "local version is too old, mark this plugin, it would download later : " + cVar4.toString());
                        z = true;
                    }
                }
            }
            Iterator<c.b> it = cVar4.d.iterator();
            while (it.hasNext()) {
                if (it.next().d) {
                    sb.append(cVar4.a);
                    sb.append("+");
                    sb.append(cVar4.b);
                    sb.append(";");
                } else {
                    sb.append("-1");
                    sb.append(cVar4.a);
                    sb.append("+");
                    sb.append(cVar4.b);
                    sb.append(";");
                }
            }
            if (!z) {
                ab.yu.yu.ab.a.c(Tiny.TAG, "this plugin not been installed, mark this plugin, it would download later : " + cVar4.toString());
            }
            if (z2) {
                if (ab.yu.Vb.a.a(cVar4.c + "+" + cVar4.b)) {
                    linkedList.add(cVar4);
                }
            }
        }
        ab.yu.Hx.e.a().c(g.toString(), sb.toString());
        return linkedList;
    }

    private static void b(Context context) {
        ab.yu.yu.ab.a.c(Tiny.TAG, "init");
        d = context;
        g = new StringBuilder();
        for (com.baidu.tiny.yu.P.c cVar : com.baidu.tiny.yu.ab.a.c(d)) {
            StringBuilder sb = g;
            sb.append(cVar.a());
            sb.append("+");
            sb.append(cVar.b);
            sb.append("+");
        }
        c = ab.yu.yu.yu.e.a(context, "plugin");
        ab.yu.Vb.a.a(context);
        b.a(context, k, g);
        e.a(context, c, i, g);
    }

    public static void a(String str, String str2) {
        a = str;
        b = str2;
    }

    public static void a(boolean z) {
        j = true;
        ab.yu.yu.ab.a.c(Tiny.TAG, "notifyInitialized " + z);
        if (b != null && a != null) {
            Intent intent = new Intent();
            intent.setClassName(a, b);
            intent.putExtra(DefaultResultService.EXTRA_INIT, z);
            intent.setAction(DefaultResultService.ACTION_INIT);
            d.startService(intent);
            return;
        }
        ab.yu.yu.ab.a.d(Tiny.TAG, "notifyInitialized, but null callback");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.baidu.tiny.yu.P.c cVar, c.b bVar) {
        if (bVar == null) {
            ab.yu.yu.ab.a.d(Tiny.TAG, "entity is null");
            return;
        }
        ab.yu.yu.ab.a.c(Tiny.TAG, "start entity : " + bVar.toString());
        if (TextUtils.isEmpty(cVar.c)) {
            ab.yu.yu.ab.a.d(Tiny.TAG, "pkgName is null");
            return;
        }
        if ("service".equals(bVar.c)) {
            ab.yu.yu.ab.a.c(Tiny.TAG, "run server");
            Intent intent = new Intent();
            if (TextUtils.isEmpty(bVar.a)) {
                ab.yu.yu.ab.a.d(Tiny.TAG, "class name can not be null");
                return;
            }
            intent.setComponent(new ComponentName(cVar.c, bVar.a));
            intent.putExtra("version", cVar.b);
            if (ab.yu.Vb.a.a()) {
                intent.putExtra("reset", true);
            }
            com.baidu.tiny.yu.b.a(d, cVar, bVar, intent);
            return;
        }
        ab.yu.yu.ab.a.d(Tiny.TAG, "unsupported entity type, please check the cloud xml fileonly support service and activity this time");
    }

    public static void a(Context context) {
        b(context);
        c(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(List<com.baidu.tiny.yu.P.c> list, List<com.baidu.tiny.yu.P.c> list2) {
        ab.yu.yu.ab.a.c(Tiny.TAG, "try start the plugin which had been marked auto-start in cached plugins info");
        for (com.baidu.tiny.yu.P.c cVar : list2) {
            boolean z = false;
            Iterator<com.baidu.tiny.yu.P.c> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().c.equals(cVar.c)) {
                    z = true;
                    ab.yu.yu.ab.a.c(Tiny.TAG, "plugin had been installed, is there any entity auto?");
                    for (c.b bVar : cVar.d) {
                        if (bVar.d) {
                            ab.yu.yu.ab.a.c(Tiny.TAG, "auto start entity , just start it");
                            b(cVar, bVar);
                            try {
                                Thread.sleep(500L);
                            } catch (InterruptedException e2) {
                                ab.yu.yu.ab.a.d(Tiny.TAG, e2.toString());
                            }
                        }
                    }
                }
            }
            if (!z) {
                ab.yu.yu.ab.a.d(Tiny.TAG, "this plugin not been installed " + cVar.toString());
            }
        }
    }

    private static void c(Context context) {
        ab.yu.yu.ab.a.c(Tiny.TAG, "queryPluginAndDownload");
        c.b("appid", context.getPackageName());
        c.b("channel", ab.yu.yu.c.a(context));
        ab.yu.yu.yu.h.INSTANCE.a(context);
        e.e();
    }
}
