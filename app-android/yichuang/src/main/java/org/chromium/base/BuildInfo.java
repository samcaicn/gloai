package org.chromium.base;

import WV.AbstractC0468Sb;
import WV.AbstractC0721ah;
import WV.AbstractC1468mH;
import WV.AbstractC1960u;
import WV.C0109Ef;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BuildInfo {
    public static PackageInfo t;
    public final ApplicationInfo a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final int p;
    public String q;
    public final String r;
    public final Object s = new Object();

    public BuildInfo() {
        boolean z;
        Long l;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String charSequence;
        String str7;
        String[] packagesForUid;
        String str8;
        boolean z2;
        boolean z3;
        boolean z4;
        FeatureInfo[] systemAvailableFeatures;
        Context context = AbstractC0721ah.a;
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        C0109Ef c0109Ef = C0109Ef.d;
        int i = 0;
        if (c0109Ef != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = c0109Ef.b("host-package-name");
            str2 = c0109Ef.b("host-package-label");
            str3 = c0109Ef.b("package-name");
            str4 = c0109Ef.b("package-version-name");
            String b = c0109Ef.b("host-version-code");
            if (b != null) {
                l = Long.valueOf(Long.parseLong(b));
            } else {
                l = null;
            }
        } else {
            l = null;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if (str != null && str2 != null && l != null && str3 != null && str4 != null) {
            this.b = str;
            this.c = str2;
            this.d = l.longValue();
            this.f = str4;
            this.e = str3;
            this.a = context.getApplicationInfo();
        } else {
            if (AbstractC0721ah.b() && (packagesForUid = packageManager.getPackagesForUid(Process.myUid() - 10000)) != null && packagesForUid.length > 0) {
                str5 = packagesForUid[0];
                str6 = AbstractC1960u.b(packageName, ":", str5);
            } else {
                str5 = packageName;
                str6 = str5;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            this.b = str6;
            CharSequence applicationLabel = packageManager.getApplicationLabel(applicationInfo);
            if (applicationLabel == null) {
                charSequence = "";
            } else {
                charSequence = applicationLabel.toString();
            }
            this.c = charSequence;
            if (t != null) {
                this.d = AbstractC1468mH.b(0, str5).getLongVersionCode();
                PackageInfo packageInfo = t;
                this.e = packageInfo.packageName;
                String str9 = packageInfo.versionName;
                if (str9 == null) {
                    str7 = "";
                } else {
                    str7 = str9.toString();
                }
                this.f = str7;
                this.a = t.applicationInfo;
                t = null;
            } else {
                this.e = packageName;
                this.d = 699813531L;
                this.f = "134.0.6998.135";
                this.a = applicationInfo;
            }
            packageName = str5;
        }
        String installerPackageName = packageManager.getInstallerPackageName(packageName);
        this.g = installerPackageName != null ? installerPackageName.toString() : "";
        PackageInfo b2 = AbstractC1468mH.b(0, "com.google.android.gms");
        if (b2 != null) {
            str8 = String.valueOf(b2.getLongVersionCode());
        } else {
            str8 = "gms versionCode not available.";
        }
        this.r = str8;
        if (AbstractC1468mH.b(0, "projekt.substratum") != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = String.valueOf(z2);
        this.k = "Not Enabled";
        this.h = TextUtils.join(", ", Build.SUPPORTED_ABIS);
        String str10 = Build.FINGERPRINT;
        this.i = str10.substring(0, Math.min(str10.length(), 128));
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.l = z3;
        try {
            z4 = packageManager.hasSystemFeature("android.hardware.type.automotive");
        } catch (SecurityException e) {
            Log.e("cr_BuildInfo", "Unable to query for Automotive system feature", e);
            z4 = false;
        }
        this.m = z4;
        int i2 = Build.VERSION.SDK_INT;
        this.n = i2 >= 30 && packageManager.hasSystemFeature("android.hardware.sensor.hinge_angle");
        this.o = packageManager.hasSystemFeature("android.hardware.type.pc");
        if (i2 >= 33 && (systemAvailableFeatures = packageManager.getSystemAvailableFeatures()) != null) {
            int length = systemAvailableFeatures.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    break;
                }
                FeatureInfo featureInfo = systemAvailableFeatures[i3];
                if ("android.software.vulkan.deqp.level".equals(featureInfo.name)) {
                    i = featureInfo.version;
                    break;
                }
                i3++;
            }
        }
        this.p = i;
    }

    public static boolean a() {
        String str = Build.TYPE;
        if (!"eng".equals(str) && !"userdebug".equals(str)) {
            return false;
        }
        return true;
    }

    public static String[] getAll() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        BuildInfo buildInfo = AbstractC0468Sb.a;
        buildInfo.getClass();
        int i = Build.VERSION.SDK_INT;
        String valueOf = String.valueOf(i);
        String valueOf2 = String.valueOf(buildInfo.d);
        String valueOf3 = String.valueOf(699813531L);
        String valueOf4 = String.valueOf(AbstractC0721ah.a.getApplicationInfo().targetSdkVersion);
        if (!a()) {
            str = "0";
        } else {
            str = "1";
        }
        if (!buildInfo.l) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        if (i < 33) {
            str3 = "0";
        } else {
            str3 = "1";
        }
        if (!buildInfo.m) {
            str4 = "0";
        } else {
            str4 = "1";
        }
        if (i < 34) {
            str5 = "0";
        } else {
            str5 = "1";
        }
        if (AbstractC0721ah.a.getApplicationInfo().targetSdkVersion < 34) {
            str6 = "0";
        } else {
            str6 = "1";
        }
        String valueOf5 = String.valueOf(buildInfo.p);
        if (!buildInfo.n) {
            str7 = "0";
        } else {
            str7 = "1";
        }
        if (i >= 31) {
            str8 = Build.SOC_MANUFACTURER;
        } else {
            str8 = "";
        }
        String str11 = str8;
        if ((AbstractC0721ah.a.getApplicationInfo().flags & 2) == 0) {
            str9 = "0";
        } else {
            str9 = "1";
        }
        if (!buildInfo.o) {
            str10 = "0";
        } else {
            str10 = "1";
        }
        return new String[]{Build.BRAND, Build.DEVICE, Build.ID, Build.MANUFACTURER, Build.MODEL, valueOf, Build.TYPE, Build.BOARD, buildInfo.b, valueOf2, buildInfo.c, buildInfo.e, valueOf3, buildInfo.f, buildInfo.i, buildInfo.r, buildInfo.g, buildInfo.h, buildInfo.j, buildInfo.k, valueOf4, str, str2, Build.VERSION.INCREMENTAL, Build.HARDWARE, str3, str4, str5, str6, Build.VERSION.CODENAME, valueOf5, str7, str11, str9, str10};
    }

    public static String lazyGetHostSigningCertSha256() {
        String str;
        Signature[] signingCertificateHistory;
        BuildInfo buildInfo = AbstractC0468Sb.a;
        synchronized (buildInfo.s) {
            if (buildInfo.q == null) {
                String str2 = "";
                SigningInfo signingInfo = AbstractC1468mH.b(134217728, AbstractC0721ah.a.getPackageName()).signingInfo;
                if (signingInfo == null) {
                    signingCertificateHistory = null;
                } else {
                    signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                }
                if (signingCertificateHistory != null) {
                    try {
                        str2 = AbstractC1468mH.a(MessageDigest.getInstance("SHA-256").digest(signingCertificateHistory[signingCertificateHistory.length - 1].toByteArray()));
                    } catch (NoSuchAlgorithmException e) {
                        Log.w("cr_BuildInfo", "Unable to hash host app signature", e);
                    }
                }
                buildInfo.q = str2;
            }
            str = buildInfo.q;
        }
        return str;
    }
}
