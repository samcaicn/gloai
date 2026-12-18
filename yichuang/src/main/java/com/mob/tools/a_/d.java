package com.mob.tools.a_;

import android.content.Context;
import android.os.Build;
import com.mob.MobSDK;
import com.mob.commons.C0244r;
import com.mob.commons.CSCenter;
import com.mob.tools.MobLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class d {
    private static d a;
    private a b;

    private d(Context context) {
        try {
            boolean a2 = a();
            boolean b = b();
            boolean c = c();
            boolean isDREnable = CSCenter.getInstance().isDREnable();
            int i = com.mob.tools.b_.c.a(context).d().ak().targetSdkVersion;
            int i2 = Build.VERSION.SDK_INT;
            b("3xu: " + b + ", 3xd: " + a2 + ", dre: " + isDREnable + ", obf: " + c + ", tar: " + i + ", api: " + i2);
            if (i >= 30 && i2 >= 30) {
                if (b && !c) {
                    c cVar = new c();
                    if (cVar.a(context)) {
                        b("3xu");
                        this.b = cVar;
                    }
                }
                if (this.b == null && isDREnable && a2) {
                    b bVar = new b();
                    if (bVar.a(context)) {
                        b("3xd");
                        this.b = bVar;
                        return;
                    }
                    return;
                }
                return;
            }
            b("2x");
            this.b = new e();
        } catch (Throwable unused) {
        }
    }

    public static synchronized d a(Context context) {
        d dVar;
        synchronized (d.class) {
            if (a == null && context != null) {
                a = new d(context);
            }
            dVar = a;
        }
        return dVar;
    }

    private boolean c() {
        return d();
    }

    private boolean d() {
        boolean z = true;
        try {
            if (C0244r.b("014bIcjceckcecjeeckgbcjeedkekhb").equals(MobSDK.class.getName())) {
                if (C0244r.b("024bBcjceckcecjeeck*bJcjcececj.d4ehckdcdkdcLedheDci").equals(CSCenter.class.getName())) {
                    z = false;
                }
            }
        } catch (Throwable th) {
            a(th);
        }
        b("ck-cn: " + z);
        return z;
    }

    public boolean b(Context context) {
        return b.b(context);
    }

    public static void b(String str) {
        MobLog.getInstance().d("[HH] " + str, new Object[0]);
    }

    private boolean b() {
        return ((Integer) com.mob.commons.b_.a(C0244r.b("0024cfeh"), 1)).intValue() == 1;
    }

    public <T> T a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, T t) {
        a aVar = this.b;
        return aVar != null ? (T) aVar.a(cls, obj, str, clsArr, objArr) : t;
    }

    public <T> T a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, T t) {
        a aVar = this.b;
        return aVar != null ? (T) aVar.a(str, obj, str2, clsArr, objArr) : t;
    }

    public <T> T a(String str) {
        a aVar = this.b;
        if (aVar != null) {
            return (T) aVar.a(str);
        }
        return null;
    }

    public <T> T a(String str, String str2, Object obj, T t) {
        a aVar = this.b;
        return aVar != null ? (T) aVar.a(str, str2, obj) : t;
    }

    public <T> T a(String str, Class[] clsArr, Object[] objArr) {
        a aVar = this.b;
        if (aVar != null) {
            return (T) aVar.a(str, clsArr, objArr);
        }
        return null;
    }

    public static void a(Throwable th) {
        MobLog.getInstance().d(th, "[HH] ", new Object[0]);
    }

    private boolean a() {
        return ((Integer) com.mob.commons.b_.a(C0244r.b("0024cbde"), 0)).intValue() == 1;
    }
}
