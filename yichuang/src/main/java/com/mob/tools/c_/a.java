package com.mob.tools.c_;

import android.content.Intent;
import android.os.Looper;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.CSCenter;
import com.mob.commons.ab;
import com.mob.commons.l;
import com.mob.tools.MobLog;
import com.mob.tools.b_.c;
import com.mob.tools.b_.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static ThreadLocal<Boolean> a = new ThreadLocal<>();
    public static ThreadLocal<Boolean> b = new ThreadLocal<>();
    public static ThreadLocal<Boolean> c = new ThreadLocal<>();
    private static volatile String e = null;
    private static final List<String> d = Arrays.asList("bgmdl", "gmnft", "gbrd", "govsit", "govsnm", "golgu", "gocnty", "galgu", "gtmne", "gsnmd", "gpgnm", "gpnmmt", "gpvsnm", "gpvsme", "cinmnps", "ckpmsi", "gaplcn", "gpgif", "gpgiffist", "gcrtpcnm", "gscpt", "cird", "cknavbl", "ipgist", "ckua", "ubenbl", "dvenbl", "vnmt", "iwpxy", "cx", "degb", "gdtlnktpfs", "gpgiffcin", "gpgifstrg", "gtaif", "gtaifprm", "rsaciy", "gsnmdfp", "gcrie", "gcriefce", "gdvk", "gdvkfc", "godhm", "godm", "gmpfis");

    @b
    public static Object a(String str, ArrayList<Object> arrayList) {
        try {
            return b(str, arrayList);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private static Object b(String str, ArrayList<Object> arrayList) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.mob.tools.b_.a a2 = a(str);
        if ("gmpfis".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return a2.b(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("cird".equals(str)) {
            return Boolean.valueOf(a2.a());
        }
        if ("cx".equals(str)) {
            return Boolean.valueOf(a2.b());
        }
        if ("ckpd".equals(str)) {
            return Boolean.valueOf(a2.c());
        }
        if ("degb".equals(str)) {
            return Boolean.valueOf(a2.d());
        }
        if ("vnmt".equals(str)) {
            return Boolean.valueOf(a2.e());
        }
        if ("ckua".equals(str)) {
            return Boolean.valueOf(a2.f());
        }
        if ("dvenbl".equals(str)) {
            return Boolean.valueOf(a2.g());
        }
        if ("ubenbl".equals(str)) {
            return Boolean.valueOf(a2.h());
        }
        if ("iwpxy".equals(str)) {
            return Boolean.valueOf(a2.i());
        }
        if ("gavti".equals(str)) {
            return a2.j();
        }
        if ("gsimt".equals(str)) {
            return a2.a(false);
        }
        if ("gsimtfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gbsi".equals(str)) {
            return a2.b(false);
        }
        if ("gbsifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.b(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrie".equals(str)) {
            return a2.c(false);
        }
        if ("gcriefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.c(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.d(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gcrnm".equals(str)) {
            return a2.d(false);
        }
        if ("gmivsn".equals(str)) {
            return a2.k();
        }
        if ("bgmdl".equals(str)) {
            return a2.l();
        }
        if ("gmnft".equals(str)) {
            return a2.m();
        }
        if ("gbrd".equals(str)) {
            return a2.n();
        }
        if ("gdvtp".equals(str)) {
            return a2.o();
        }
        if ("gtecloc".equals(str)) {
            return a2.p();
        }
        if ("gnbclin".equals(str)) {
            return a2.q();
        }
        if ("wmcwi".equals(str)) {
            return a2.e(false);
        }
        if ("wmcwifce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.e(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("govsit".equals(str)) {
            return Integer.valueOf(a2.s());
        }
        if ("govsnm".equals(str)) {
            return a2.t();
        }
        if ("golgu".equals(str)) {
            return a2.u();
        }
        if ("gocnty".equals(str)) {
            return a2.v();
        }
        if ("gcuin".equals(str)) {
            return a2.w();
        }
        if ("gtydvin".equals(str)) {
            return a2.x();
        }
        if ("gqmkn".equals(str)) {
            return a2.y();
        }
        if ("gszin".equals(str)) {
            return a2.z();
        }
        if ("gmrin".equals(str)) {
            return a2.A();
        }
        if ("galgu".equals(str)) {
            return a2.B();
        }
        if ("gscsz".equals(str)) {
            return a2.C();
        }
        if ("gneyp".equals(str)) {
            return a2.f(false);
        }
        if ("gneypnw".equals(str)) {
            return a2.D();
        }
        if ("gneypfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.f(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gnktpfs".equals(str)) {
            return a2.E();
        }
        if ("gdtlnktpfs".equals(str)) {
            return a2.F();
        }
        if ("cknavbl".equals(str)) {
            return Boolean.valueOf(a2.G());
        }
        if ("gdntp".equals(str)) {
            return Integer.valueOf(a2.H());
        }
        if ("gtmne".equals(str)) {
            return a2.I();
        }
        if ("gflv".equals(str)) {
            return a2.J();
        }
        if ("gbsbd".equals(str)) {
            return a2.K();
        }
        if ("gbfspy".equals(str)) {
            return a2.L();
        }
        if ("gbplfo".equals(str)) {
            return a2.M();
        }
        if ("giads".equals(str)) {
            return a2.N();
        }
        if ("gia".equals(str)) {
            if (com.mob.commons.b_.a(l.a("003fii")) && ab.a().h() != 42) {
                if (arrayList != null && arrayList.size() == 1) {
                    return a2.a(((Boolean) arrayList.get(0)).booleanValue(), false);
                }
                throw new Throwable("array illegal: " + arrayList);
            }
            return new ArrayList();
        }
        if ("giafce".equals(str)) {
            if (com.mob.commons.b_.a(l.a("003fii")) && ab.a().h() != 42) {
                if (arrayList != null && arrayList.size() == 2) {
                    return a2.a(((Boolean) arrayList.get(0)).booleanValue(), ((Boolean) arrayList.get(1)).booleanValue());
                }
                throw new Throwable("array illegal: " + arrayList);
            }
            return new ArrayList();
        }
        if ("gal".equals(str)) {
            if (com.mob.commons.b_.a(l.a("003fii")) && ab.a().h() != 42) {
                return a2.O();
            }
            return new ArrayList();
        }
        if ("gsl".equals(str)) {
            if (com.mob.commons.b_.a(l.a("003fii")) && ab.a().h() != 42) {
                return a2.P();
            }
            return new ArrayList();
        }
        if ("glctn".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return a2.a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gstmpts".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.a((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvk".equals(str)) {
            return a2.Q();
        }
        if ("gdvkfc".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.g(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("ipgist".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(a2.b((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gscpt".equals(str)) {
            return a2.R();
        }
        if ("gsnmd".equals(str)) {
            return a2.S();
        }
        if ("gsnmdfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.c((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgnm".equals(str)) {
            return a2.T();
        }
        if ("gpnmmt".equals(str)) {
            return a2.U();
        }
        if ("gpnmfp".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.d((String) arrayList.get(0));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpvsnm".equals(str)) {
            return Integer.valueOf(a2.V());
        }
        if ("gpvsme".equals(str)) {
            return a2.W();
        }
        if ("cinmnps".equals(str)) {
            return Boolean.valueOf(a2.X());
        }
        if ("gcrtpcnm".equals(str)) {
            return a2.Y();
        }
        if ("ciafgd".equals(str)) {
            return Boolean.valueOf(a2.Z());
        }
        if ("ckpmsi".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Boolean.valueOf(a2.e((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gaplcn".equals(str)) {
            return a2.aa();
        }
        if ("qritsvc".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return a2.a((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("rsaciy".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return a2.b((Intent) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgif".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return a2.a(false, 0, (String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffcin".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue(), 0, (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgifstrg".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return a2.a(false, ((Integer) arrayList.get(0)).intValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gpgiffist".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue(), ((Integer) arrayList.get(1)).intValue(), (String) arrayList.get(2), ((Integer) arrayList.get(3)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gdvda".equals(str)) {
            return a2.ab();
        }
        if ("gdvdtnas".equals(str)) {
            return a2.ac();
        }
        if ("galtut".equals(str)) {
            return Long.valueOf(a2.ad());
        }
        if ("gcrup".equals(str)) {
            return a2.af();
        }
        if ("gcifm".equals(str)) {
            return a2.ag();
        }
        if ("godm".equals(str)) {
            String ah = a2.ah();
            if (TextUtils.isEmpty(e)) {
                e = ab.a().b("key_ched_od", (String) null);
            }
            if (TextUtils.isEmpty(ah) || CSCenter.getInstance().invocationRecord().a()) {
                return TextUtils.isEmpty(e) ? ah : e;
            }
            if (TextUtils.equals(e, ah)) {
                return ah;
            }
            e = ah;
            ab.a().a("key_ched_od", ah);
            return ah;
        }
        if ("godhm".equals(str)) {
            return a2.ai();
        }
        if ("galdm".equals(str)) {
            return a2.aj();
        }
        if ("gtaif".equals(str)) {
            return a2.ak();
        }
        if ("gtaifok".equals(str)) {
            return a2.al();
        }
        if ("gtaifprm".equals(str)) {
            if (arrayList != null && arrayList.size() == 2) {
                return a2.a((String) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtaifprmfce".equals(str)) {
            if (arrayList != null && arrayList.size() == 3) {
                return a2.a(((Boolean) arrayList.get(0)).booleanValue(), (String) arrayList.get(1), ((Integer) arrayList.get(2)).intValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtbdt".equals(str)) {
            return Long.valueOf(a2.am());
        }
        if ("gtscnin".equals(str)) {
            return Double.valueOf(a2.an());
        }
        if ("gtscnppi".equals(str)) {
            return Integer.valueOf(a2.ao());
        }
        if ("ishmos".equals(str)) {
            return Boolean.valueOf(a2.ap());
        }
        if ("gthmosv".equals(str)) {
            return a2.aq();
        }
        if ("gthmosdtlv".equals(str)) {
            return a2.ar();
        }
        if ("gthmpmst".equals(str)) {
            return Integer.valueOf(a2.as());
        }
        if ("gthmepmst".equals(str)) {
            return Integer.valueOf(a2.at());
        }
        if ("gtinnerlangmt".equals(str)) {
            return a2.au();
        }
        if ("gtgramgendt".equals(str)) {
            return Integer.valueOf(a2.av());
        }
        if ("ctedebbing".equals(str)) {
            return Boolean.valueOf(a2.aw());
        }
        if ("gtelcmefce".equals(str)) {
            if (arrayList != null && arrayList.size() == 4) {
                return a2.a(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), ((Boolean) arrayList.get(2)).booleanValue(), ((Boolean) arrayList.get(3)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gteacifo".equals(str)) {
            return a2.ax();
        }
        if ("gtdm".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return a2.h(((Boolean) arrayList.get(0)).booleanValue());
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        if ("gtlstactme".equals(str)) {
            if (arrayList != null && arrayList.size() == 1) {
                return Long.valueOf(a2.f((String) arrayList.get(0)));
            }
            throw new Throwable("array illegal: " + arrayList);
        }
        MobLog.getInstance().d("Not found: " + str, new Object[0]);
        return null;
    }

    private static com.mob.tools.b_.a a(String str) {
        CountDownLatch d2;
        CountDownLatch d3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            MobLog.getInstance().w("WARNING: Call in main: key = " + str);
            b();
        }
        if (!(a.get() == null ? false : a.get().booleanValue())) {
            if (!d.contains(str) && !d.c() && (d3 = d.a(MobSDK.getContext()).d()) != null) {
                try {
                    MobLog.getInstance().d("dhs_ivkr k: " + str + ", cdl: " + d3, new Object[0]);
                    d3.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
            }
        } else {
            boolean booleanValue = b.get() == null ? false : b.get().booleanValue();
            boolean booleanValue2 = c.get() == null ? false : c.get().booleanValue();
            if (booleanValue) {
                MobLog.getInstance().d("isGCFThread true", new Object[0]);
            }
            if (!booleanValue && !booleanValue2 && !d.c() && (d2 = d.a(MobSDK.getContext()).d()) != null) {
                try {
                    MobLog.getInstance().d("dhs_ivkr_new k: " + str + ", cdl: " + d2, new Object[0]);
                    d2.await(3500L, TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    MobLog.getInstance().d(th2);
                }
            }
        }
        return a();
    }

    private static com.mob.tools.b_.a a() {
        if (d.c()) {
            return c.a(MobSDK.getContext()).e();
        }
        return c.a(MobSDK.getContext()).c();
    }

    private static void b() {
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace != null) {
                String str = "";
                for (StackTraceElement stackTraceElement : stackTrace) {
                    if (stackTraceElement != null) {
                        str = str + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")\n";
                    }
                }
                MobLog.getInstance().d(str, new Object[0]);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }
}
