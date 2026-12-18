package com.mob.commons;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.mob.commons.r, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class C0244r {
    public static volatile String a = null;
    public static volatile String b = null;
    public static volatile String c = null;
    public static volatile String d = null;
    public static volatile InternationalDomain e = null;

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f270f = false;
    public static volatile boolean g = false;
    public static volatile boolean h = true;
    public static volatile boolean i;
    public static volatile String j;
    private static AtomicBoolean k = new AtomicBoolean(false);
    private static final String l = b("0090gbcjeedkekhbckce@h");
    private static final String m = b("011.dk6gcZciIe;dkekhbckceSh");
    private static final String n = b("0108gbcjeefkcfeh?gEckce3h");
    private static final String o = b("012ZdkHebDfj[eEcichdedbckce h");
    private static final String p = b("009Ddkgbdkdkekhbckce^h");
    private static final String q = b("010Vgbcjeeedch3dHdgckce(h");
    private static HashMap<String, HashMap<String, Object>> r = new HashMap<>();

    public static void a(Context context) {
        try {
            if (k.compareAndSet(false, true)) {
                try {
                    if (a == null) {
                        String str = (String) MobMeta.get(null, b("010;gbcjeegjecSiiDhb0e?db"), String.class, null);
                        if (!TextUtils.isEmpty(str)) {
                            a = str;
                            c = str;
                            ab.a().e(str);
                        } else {
                            String k2 = ab.a().k();
                            if (TextUtils.isEmpty(k2)) {
                                k2 = x.i();
                            }
                            if (!TextUtils.isEmpty(k2)) {
                                c = k2;
                                ab.a().e(k2);
                            }
                        }
                    }
                    if (b == null) {
                        String str2 = (String) MobMeta.get(null, b("013Egbcjeegjec_ii0dk(eb=ciYeh"), String.class, null);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = (String) MobMeta.get(null, b("012 gbcjeegjec_ii6dk@eAci!eh"), String.class, null);
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            b = str2;
                            d = str2;
                            ab.a().f(str2);
                        } else {
                            String l2 = ab.a().l();
                            if (!TextUtils.isEmpty(l2)) {
                                d = l2;
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                try {
                    String str3 = (String) MobMeta.get(null, b("006)ekcjce!c<chCd"), String.class, null);
                    if (str3 != null) {
                        e = InternationalDomain.domainOf(str3);
                    }
                } catch (Throwable unused2) {
                    e = InternationalDomain.DEFAULT;
                }
                j = (String) MobMeta.get(null, b("015NgbcjeegjfgcbfjchcccjecHii4ddcb"), String.class, null);
                String b2 = b("0090gbcjeegjejUhhiNeh");
                Class cls = Boolean.TYPE;
                Boolean bool = Boolean.FALSE;
                f270f = ((Boolean) MobMeta.get(null, b2, cls, bool)).booleanValue();
                g = ((Boolean) MobMeta.get(null, b("006Sgbcjeegjfjgg"), cls, bool)).booleanValue();
                h = ((Boolean) MobMeta.get(null, b("008TgbcjeegjRef5cjdi"), cls, Boolean.TRUE)).booleanValue();
                i = ((Boolean) MobMeta.get(null, b("007?gbcjeegjhcfkfk"), cls, bool)).booleanValue();
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }

    public static String b(String str) {
        return v.a(str, 98);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T> T a(java.lang.String r9, java.lang.Class<T> r10, com.mob.commons.MobProduct r11) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.C0244r.a(java.lang.String, java.lang.Class, com.mob.commons.MobProduct):java.lang.Object");
    }

    public static <T> T a(String str) {
        try {
            Bundle bundle = com.mob.tools.b_.c.a(MobSDK.getContext()).d().a(MobSDK.getContext().getPackageName(), 128).metaData;
            if (bundle == null) {
                return null;
            }
            T t = (T) bundle.get(str);
            if (b("009Fgbcjeegjej2hhiGeh").equals(str) && t != null && (t instanceof String)) {
                return (T) Boolean.valueOf(b("0035dbKe:eh").equalsIgnoreCase(String.valueOf(t)));
            }
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private static String a(MobProduct mobProduct) {
        String str;
        String str2 = l;
        if (mobProduct == null) {
            return str2;
        }
        try {
            String productTag = mobProduct.getProductTag();
            if (b("008^dkejecfifhdkekhb").equals(productTag)) {
                str = m;
            } else if (b("006Bdkgbdkdkekhb").equals(productTag)) {
                str = p;
            } else if (b("007Kgbfgeieddddfhb").equals(productTag)) {
                str = q;
            } else if (b("0072gbfgeifkdjdkej").equals(productTag)) {
                str = n;
            } else {
                if (!b("009[dkfhdcfjfhfiddfbhk").equals(productTag)) {
                    return str2;
                }
                str = o;
            }
            return str;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return str2;
        }
    }
}
