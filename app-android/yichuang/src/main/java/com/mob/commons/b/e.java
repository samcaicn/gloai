package com.mob.commons.b;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class e {
    private static h a;

    /* renamed from: com.mob.commons.b.e$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            a = iArr;
            try {
                iArr[a.XIAOMI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[a.REDMI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[a.MEITU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[a.BLACKSHARK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[a.VIVO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[a.HUA_WEI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[a.HORNOR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[a.OPPO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[a.REALME.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[a.ONEPLUS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[a.MOTO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[a.ZUK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[a.LENOVO.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[a.ASUS.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[a.SAMSUNG.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[a.MEIZU.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[a.MBLU.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[a.ALPS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[a.NUBIA.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[a.ZTE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[a.FERRMEOS.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[a.SSUI.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[a.COOLPAD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[a.QIKU.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[a.COOSEA.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
        }
    }

    public static synchronized void a(Context context) {
        synchronized (e.class) {
            if (a != null) {
                return;
            }
            a a2 = a(context, Build.MANUFACTURER, Build.BRAND);
            if (a2 == a.UNSUPPORT) {
                return;
            }
            switch (AnonymousClass2.a[a2.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    a = new q(context);
                    break;
                case 5:
                    a = new p(context);
                    break;
                case 6:
                    a = new g(context);
                    break;
                case 7:
                    a = new f(context);
                    break;
                case 8:
                case 9:
                    a = new m(context);
                    break;
                case 10:
                    a = new l(context);
                    break;
                case 11:
                case 12:
                case 13:
                    a = new j(context);
                    break;
                case 14:
                    a = new com.mob.commons.b.a(context);
                    break;
                case 15:
                    a = new o(context);
                    break;
                case 16:
                case 17:
                case 18:
                    a = new i(context);
                    break;
                case 19:
                    a = new k(context);
                    break;
                case 20:
                case 21:
                case 22:
                    a = new r(context);
                    break;
                case 23:
                    a = new b(context);
                    break;
                case 24:
                    a = new n(context);
                    break;
                case 25:
                    a = new c(context);
                    break;
            }
        }
    }

    public static String b(Context context) {
        a(context);
        h hVar = a;
        if (hVar == null) {
            return null;
        }
        if (hVar instanceof f) {
            String d = hVar.d();
            if (!TextUtils.isEmpty(d) && !Pattern.compile("^[0fF\\-]+").matcher(d).matches()) {
                return d;
            }
            a = new g(context);
        } else if (hVar instanceof l) {
            String d2 = hVar.d();
            if (!TextUtils.isEmpty(d2) && !Pattern.compile("^[0fF\\-]+").matcher(d2).matches()) {
                return d2;
            }
            a = new m(context);
        }
        return a.d();
    }

    private static boolean c(Context context) {
        try {
            final Object[] objArr = new Object[1];
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            DH.requester(context).getMpfo(com.mob.commons.l.a("027eMfmfhfnJe0fmfmPilfHfefnfe$h.fffk ehXfkfehkfiMllNfmflXk"), 0).request(new DH.DHResponder() { // from class: com.mob.commons.b.e.1
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    objArr[0] = dHResponse.getMpfo(new int[0]);
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await(3L, TimeUnit.SECONDS);
            return objArr[0] != null;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public enum a {
        UNSUPPORT(-1, com.mob.commons.l.a("009@fi[g'hkfiJll.fmflPk")),
        HUA_WEI(0, com.mob.commons.l.a("006'hmgmhfihikgg"), com.mob.commons.l.a("021Aflfmfnhhfifk4iYfefnff,h!flhkfkfm4gKfnIhAfhfifk")),
        XIAOMI(1, com.mob.commons.l.a("0064iifkNf4fmfhfk"), com.mob.commons.l.a("023_flfmfnfhfkfifkfnfifkfnffRh6flhkfkfmJg?fnXgf?fhYh")),
        VIVO(2, com.mob.commons.l.a("004Rfffkfffm"), com.mob.commons.l.a("0184flfmfnfffkfffmfnfmhkfnffGh%flhkfkfm:g")),
        OPPO(3, com.mob.commons.l.a("0042fmZll0fm"), com.mob.commons.l.a("024Jflfmfnhhfifk_iAfefnffPhHflhkfkfmEg<fnfmVll.fmflfmfh")),
        MOTO(4, com.mob.commons.l.a("008'fhfm<kDfmflfm'if")),
        LENOVO(5, com.mob.commons.l.a("006ihgTfmfffm")),
        ASUS(6, com.mob.commons.l.a("004f'hkfihk")),
        SAMSUNG(7, com.mob.commons.l.a("007@hkJf<fhhkfiDgJgl")),
        MEIZU(8, com.mob.commons.l.a("005CfhWh7fkiffi")),
        ALPS(9, com.mob.commons.l.a("004fil_hk")),
        NUBIA(10, com.mob.commons.l.a("005g>fihhfkWf")),
        ONEPLUS(11, com.mob.commons.l.a("007TfmRghliJfihk")),
        BLACKSHARK(12, com.mob.commons.l.a("010=hhKifeIgjhkFjf_flgj")),
        ZTE(13, com.mob.commons.l.a("003@ifLkh")),
        FERRMEOS(14, com.mob.commons.l.a("0087ghflUhh>fh1hPfmhk")),
        SSUI(15, com.mob.commons.l.a("004Nhkhkfifk")),
        HORNOR(16, "HONOR"),
        REALME(17, "REALME"),
        REDMI(18, "REDMI"),
        MEITU(19, "MEITU"),
        ZUK(20, "ZUK"),
        MBLU(21, "MBLU"),
        COOLPAD(22, "COOLPAD"),
        COOSEA(23, "COOSEA"),
        QIKU(24, "360OS", com.mob.commons.l.a("018DflfmfnhhfifkZi*fefnfifkffQhFflhkfkfmQg"));

        private final int A;
        private String B;
        private String C;

        a(int i, String str) {
            this.A = i;
            this.B = str;
        }

        a(int i, String str, String str2) {
            this.A = i;
            this.B = str;
            this.C = str2;
        }
    }

    private static boolean c() {
        return "PRIZE".equalsIgnoreCase(DH.SyncMtd.getSystemProperties("ro.odm.manufacturer"));
    }

    private static boolean b() {
        String systemProperties = DH.SyncMtd.getSystemProperties(com.mob.commons.l.a("015.flfmfnhkhkfifkfn_l3flfmfefi9ek"));
        return (TextUtils.isEmpty(systemProperties) || systemProperties.equalsIgnoreCase(com.mob.commons.l.a("007GfiGg+gjIgJfmhi,g"))) ? false : true;
    }

    public static a a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            for (a aVar : a.values()) {
                if (aVar.B.equalsIgnoreCase(str) || aVar.B.equalsIgnoreCase(str2) || !(TextUtils.isEmpty(aVar.C) || TextUtils.isEmpty(DH.SyncMtd.getSystemProperties(aVar.C)))) {
                    return aVar;
                }
            }
        }
        if (!a() && !b()) {
            if (c(context)) {
                return a.COOLPAD;
            }
            if (c()) {
                return a.COOSEA;
            }
            return a.UNSUPPORT;
        }
        return a.ZTE;
    }

    private static boolean a() {
        String systemProperties = DH.SyncMtd.getSystemProperties(com.mob.commons.l.a("021OflfmfnhhfifkVi>fefnghflThhTfh hTfnCif$hhAhi"));
        return !TextUtils.isEmpty(systemProperties) && systemProperties.equalsIgnoreCase(com.mob.commons.l.a("008Sieilikikjeikijgn"));
    }
}
