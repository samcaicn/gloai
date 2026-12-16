package com.baidu.tiny.yu.ZP;

import android.R;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.baidu.tiny.Tiny;
import com.baidu.tiny.yu.P.d;
import java.io.File;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class a {
    private final Context a;
    private final String b;
    public final String c;
    public final c d;
    private PackageInfo e;
    private Resources f;
    Context g;
    ClassLoader h;
    public com.baidu.tiny.yu.P.b i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, c cVar) {
        this.a = context;
        com.baidu.tiny.yu.P.c cVar2 = cVar.g;
        this.b = cVar2.c;
        this.c = com.baidu.tiny.yu.ab.a.d(context, this.b, new d(cVar2.b));
        this.d = cVar;
    }

    private boolean b() {
        return d() && this.h != null;
    }

    private boolean c() {
        return this.e != null;
    }

    private boolean d() {
        return c() && this.f != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        try {
            PackageManager packageManager = this.a.getPackageManager();
            if (this.e == null) {
                this.e = packageManager.getPackageArchiveInfo(this.c, 143);
                if (this.e != null && this.e.applicationInfo != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("getPackageArchiveInfo suc :  ");
                    sb.append(this.e);
                    ab.yu.yu.ab.a.a(Tiny.TAG, sb.toString());
                    this.e.applicationInfo.sourceDir = this.c;
                    this.e.applicationInfo.publicSourceDir = this.c;
                    if (TextUtils.isEmpty(this.e.applicationInfo.processName)) {
                        this.e.applicationInfo.processName = this.e.applicationInfo.packageName;
                    }
                    com.baidu.tiny.yu.P.c cVar = this.d.g;
                    File file = new File(com.baidu.tiny.yu.ab.a.c(this.a, cVar.c, new d(cVar.b)));
                    this.e.applicationInfo.nativeLibraryDir = file.getAbsolutePath();
                    synchronized (c.a) {
                        c.a.put(this.e.packageName, this.b);
                    }
                    synchronized (c.b) {
                        c.b.put(this.b, this.c);
                    }
                    synchronized (c.e) {
                        c.e.put(this.c, new WeakReference<>(this.e));
                    }
                } else {
                    ab.yu.yu.ab.a.b(Tiny.TAG, "get package archive info is null!");
                    this.e = null;
                    return false;
                }
            }
            this.i = c.b(this.c);
            if (this.i == null) {
                this.i = new com.baidu.tiny.yu.P.b(this.e, this.c, this.d.g);
                synchronized (c.f) {
                    c.f.put(this.c, new WeakReference<>(this.i));
                }
            }
            if (this.f == null) {
                try {
                    this.f = packageManager.getResourcesForApplication(this.e.applicationInfo);
                    if (this.f == null) {
                        ab.yu.yu.ab.a.a(Tiny.TAG, "get resources null");
                        return false;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("get resources suc : ");
                    sb2.append(this.f);
                    ab.yu.yu.ab.a.a(Tiny.TAG, sb2.toString());
                    synchronized (c.d) {
                        c.d.put(this.c, new WeakReference<>(this.f));
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    ab.yu.yu.ab.a.a(Tiny.TAG, e.toString());
                    return false;
                }
            }
            this.h = c.a(this.c);
            if (this.h == null) {
                String a = com.baidu.tiny.yu.ab.a.a(this.a, this.d.g.c, new d(this.d.g.b));
                StringBuilder sb3 = new StringBuilder();
                sb3.append("loading : ");
                sb3.append(this.c);
                ab.yu.yu.ab.a.c(Tiny.TAG, sb3.toString());
                ClassLoader parent = getClass().getClassLoader().getParent();
                this.h = new com.baidu.tiny.yu.Hx.a(this.d.g, this.c, a, this.e.applicationInfo.nativeLibraryDir, parent, this.a);
                StringBuilder sb4 = new StringBuilder();
                sb4.append("loaded ");
                sb4.append(this.c);
                sb4.append(" classloader is : ");
                sb4.append(this.h);
                ab.yu.yu.ab.a.c(Tiny.TAG, sb4.toString());
                if (this.h == null) {
                    ab.yu.yu.ab.a.a(Tiny.TAG, "classloader is null!!");
                    return false;
                }
                synchronized (c.c) {
                    c.c.put(this.c, new WeakReference<>(this.h));
                }
            }
            this.g = new com.baidu.tiny.yu.z.a(this.a, R.style.Theme, this.h, this.f, this);
            StringBuilder sb5 = new StringBuilder();
            sb5.append("pcontext is : ");
            sb5.append(this.g);
            ab.yu.yu.ab.a.a(Tiny.TAG, sb5.toString());
            return b();
        } catch (Throwable th) {
            ab.yu.yu.ab.a.b(Tiny.TAG, th.toString());
            return false;
        }
    }
}
