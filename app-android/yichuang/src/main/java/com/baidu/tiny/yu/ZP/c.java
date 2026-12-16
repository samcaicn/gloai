package com.baidu.tiny.yu.ZP;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.plugin.provider.ProviderDispatcher;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class c {
    static final HashMap<String, String> a = new HashMap<>();
    static final HashMap<String, String> b = new HashMap<>();
    static final HashMap<String, WeakReference<ClassLoader>> c = new HashMap<>();
    static final HashMap<String, WeakReference<Resources>> d = new HashMap<>();
    static final HashMap<String, WeakReference<PackageInfo>> e = new HashMap<>();
    static final HashMap<String, WeakReference<com.baidu.tiny.yu.P.b>> f = new HashMap<>();
    com.baidu.tiny.yu.P.c g;
    private Context h;
    private boolean i;
    private a j;
    private final Handler k = new Handler(Looper.getMainLooper());
    public com.baidu.tiny.yu.yu.a l;

    public c(com.baidu.tiny.yu.P.c cVar, Context context) {
        this.h = context;
        this.g = cVar;
    }

    private void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            d();
        } else {
            this.k.postAtFrontOfQueue(new b(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.l != null) {
            return;
        }
        this.l = com.baidu.tiny.yu.yu.a.a(this.h, this.g, this.j.h);
        com.baidu.tiny.yu.yu.a aVar = this.l;
        if (aVar != null) {
            try {
                aVar.a(this.j.g);
                a(this.j.h, this.j.g);
                ProviderDispatcher.installProvider(this.j.h, this.j.i);
            } catch (Exception e2) {
                ab.yu.yu.ab.a.b(Tiny.TAG, e2.toString());
            }
            try {
                this.l.a();
            } catch (Exception e3) {
                ab.yu.yu.ab.a.b(Tiny.TAG, e3.toString());
            }
        }
    }

    private boolean e() {
        if (this.i && this.j == null) {
            ab.yu.yu.ab.a.c(Tiny.TAG, "loadLocked mLoader is null!!");
            return false;
        }
        this.i = true;
        Context context = this.h;
        com.baidu.tiny.yu.UD.a aVar = new com.baidu.tiny.yu.UD.a(context, this.g.c + this.g.b);
        ab.yu.yu.ab.a.c(Tiny.TAG, "loadLocked pkgname = " + this.g.c);
        if (!aVar.a(5000, 10)) {
            ab.yu.yu.ab.a.d(Tiny.TAG, "try locked failed , timeout");
        }
        boolean a2 = a(context);
        aVar.a();
        if (!a2) {
            ab.yu.yu.ab.a.b(Tiny.TAG, "load failed");
        }
        if (a2) {
        }
        return true;
    }

    private void f() {
        Map<String, List<IntentFilter>> a2 = com.baidu.tiny.yu.UD.yu.a.INS.a(this.j.d.g.c);
        if (a2 == null || a2.size() == 0) {
            return;
        }
        a(a2);
    }

    public final boolean b() {
        boolean e2 = e();
        f();
        c();
        return e2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ClassLoader a(String str) {
        ClassLoader classLoader = null;
        if (!TextUtils.isEmpty(str)) {
            synchronized (c) {
                WeakReference<ClassLoader> weakReference = c.get(str);
                if (weakReference != null && (classLoader = weakReference.get()) == null) {
                    c.remove(str);
                }
            }
        }
        return classLoader;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.baidu.tiny.yu.P.b b(String str) {
        com.baidu.tiny.yu.P.b bVar = null;
        if (!TextUtils.isEmpty(str)) {
            synchronized (f) {
                WeakReference<com.baidu.tiny.yu.P.b> weakReference = f.get(str);
                if (weakReference != null && (bVar = weakReference.get()) == null) {
                    f.remove(str);
                }
            }
        }
        return bVar;
    }

    public final ClassLoader a() {
        a aVar = this.j;
        if (aVar == null) {
            return null;
        }
        return aVar.h;
    }

    private boolean a(Context context) {
        if (this.j != null) {
            return true;
        }
        this.j = new a(context, this);
        if (!this.j.a()) {
            return false;
        }
        this.h = this.j.g;
        return true;
    }

    private static void a(ClassLoader classLoader, Context context) {
        try {
            ab.yu.yu.ZP.a.a(ab.yu.yu.ZP.a.a(classLoader, "com.baidu.tinypluginlib.context.TinyContextHolder"), (Object) null, "pluginContext", context);
        } catch (Exception e2) {
            ab.yu.yu.ab.a.d(Tiny.TAG, e2.toString());
        }
    }

    private void a(Map map) {
        if (this.j.d.g == null || map == null) {
            return;
        }
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            try {
                BroadcastReceiver broadcastReceiver = (BroadcastReceiver) ab.yu.yu.ZP.a.a(ab.yu.yu.ZP.a.a(this.j.h, str), (Class[]) null, new Object[0]);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        this.h.registerReceiver(broadcastReceiver, (IntentFilter) it.next());
                    }
                }
            } catch (Exception e2) {
                ab.yu.yu.ab.a.b(Tiny.TAG, e2.toString());
            }
        }
    }
}
