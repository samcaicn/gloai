package com.bytedance.android.livesdk.floatwindow;

import android.app.AppOpsManager;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import com.bytedance.android.live.core.utils.ar;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: PermissionUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h {
    private static final String a = "com.bytedance.android.livesdk.floatwindow.h";

    private h() {
    }

    private static String a() {
        return ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getPackageName();
    }

    public static boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return Settings.canDrawOverlays(context2);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return e(context2);
        }
        return true;
    }

    private static boolean e(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            return ((Integer) ZeusTransformUtils.preCheckCast(AppOpsManager.class.getMethod("checkOp", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("appops"), AppOpsManager.class, "com.byted.broadcast.lite"), 24, Integer.valueOf(Binder.getCallingUid()), ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageName()), Integer.class, "com.byted.broadcast.lite")).intValue() == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void b(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 28) {
            l(context2);
        } else {
            c(context2);
        }
    }

    public static void c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String str = Build.MANUFACTURER;
        Logger.e(h.class.getCanonicalName(), "jumpPermissionPage --- name : " + str);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1678088054:
                if (str.equals("Coolpad")) {
                    c = 0;
                    break;
                }
                break;
            case -1675632421:
                if (str.equals("Xiaomi")) {
                    c = 1;
                    break;
                }
                break;
            case 2427:
                if (str.equals("LG")) {
                    c = 2;
                    break;
                }
                break;
            case 2432928:
                if (str.equals("OPPO")) {
                    c = 3;
                    break;
                }
                break;
            case 2582855:
                if (str.equals("Sony")) {
                    c = 4;
                    break;
                }
                break;
            case 3620012:
                if (str.equals("vivo")) {
                    c = 5;
                    break;
                }
                break;
            case 74224812:
                if (str.equals("Meizu")) {
                    c = 6;
                    break;
                }
                break;
            case 1864941562:
                if (str.equals("samsung")) {
                    c = 7;
                    break;
                }
                break;
            case 2141820391:
                if (str.equals("HUAWEI")) {
                    c = '\b';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                o(context2);
                return;
            case 1:
                i(context2);
                return;
            case 2:
                f(context2);
                return;
            case 3:
                n(context2);
                return;
            case 4:
                g(context2);
                return;
            case 5:
                p(context2);
                return;
            case 6:
                j(context2);
                return;
            case 7:
                k(context2);
                return;
            case '\b':
                h(context2);
                return;
            default:
                m(context2);
                return;
        }
    }

    private static void f(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Intent intent = new Intent(a());
            intent.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$AccessLockSummaryActivity"));
            if (a(context2, intent)) {
                ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            } else {
                m(context2);
            }
        } catch (Exception unused) {
            m(context2);
        }
    }

    private static void g(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Intent intent = new Intent(a());
            intent.setComponent(new ComponentName("com.sonymobile.cta", "com.sonymobile.cta.SomcCTAMainActivity"));
            if (a(context2, intent)) {
                ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            } else {
                m(context2);
            }
        } catch (Exception e) {
            Logger.e(a, "goSonyMainager: ", e);
            m(context2);
        }
    }

    private static void h(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Intent intent = new Intent(a());
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            if (a(context2, intent)) {
                ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            } else {
                m(context2);
            }
        } catch (Exception unused) {
            m(context2);
        }
    }

    private static String b() {
        return ar.a("ro.miui.ui.version.name");
    }

    private static void i(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String b = b();
        Logger.e(a, "goMiaoMiMainager --- rom : " + b);
        Intent intent = new Intent();
        if ("V6".equals(b) || "V7".equals(b)) {
            intent.setAction("miui.intent.action.APP_PERM_EDITOR");
            intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
            intent.putExtra("extra_pkgname", a());
        } else if ("V8".equals(b) || "V9".equals(b) || "V10".equals(b)) {
            intent.setAction("miui.intent.action.APP_PERM_EDITOR");
            intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
            intent.putExtra("extra_pkgname", a());
        } else if ("V11".equals(b)) {
            l(context2);
            return;
        } else {
            m(context2);
            return;
        }
        if (a(context2, intent)) {
            ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
        }
    }

    private static void j(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.putExtra("packageName", a());
            if (a(context2, intent)) {
                ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            } else {
                m(context2);
            }
        } catch (ActivityNotFoundException e) {
            Logger.e(e.getMessage());
            m(context2);
        }
    }

    private static void k(Context context) {
        m((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    private static void l(Context context) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "android.settings.action.MANAGE_OVERLAY_PERMISSION");
    }

    private static void m(Context context) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "android.settings.APPLICATION_DETAILS_SETTINGS");
    }

    private static void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent(str);
        intent.setData(Uri.fromParts("package", context2.getPackageName(), null));
        try {
            if (a(context2, intent)) {
                ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            }
        } catch (Exception e) {
            Logger.e(e.getMessage());
        }
    }

    private static boolean a(Context context, Intent intent) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (intent != null && context2 != null) {
            try {
                return context2.getPackageManager().resolveActivity(intent, 0) != null;
            } catch (Exception e) {
                Logger.e(e.getMessage());
            }
        }
        return false;
    }

    private static void n(Context context) {
        a("com.coloros.safecenter", (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    private static void o(Context context) {
        a("com.yulong.android.security:remote", (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    private static void p(Context context) {
        a("com.bairenkeji.icaller", (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    private static void a(String str, Context context) {
        PackageInfo packageInfo;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            packageInfo = context2.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e(a, "doStartApplicationWithPackageName: ", e);
            packageInfo = null;
        }
        if (packageInfo == null) {
            m(context2);
            return;
        }
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage(packageInfo.packageName);
        List<ResolveInfo> queryIntentActivities = context2.getPackageManager().queryIntentActivities(intent, 0);
        Logger.e("PermissionPageManager", "resolveinfoList" + queryIntentActivities.size());
        for (int i = 0; i < queryIntentActivities.size(); i++) {
            Logger.e("PermissionPageManager", ((ResolveInfo) ZeusTransformUtils.preCheckCast(queryIntentActivities.get(i), ResolveInfo.class, "com.byted.broadcast.lite")).activityInfo.packageName + ((ResolveInfo) ZeusTransformUtils.preCheckCast(queryIntentActivities.get(i), ResolveInfo.class, "com.byted.broadcast.lite")).activityInfo.name);
        }
        try {
            ResolveInfo resolveInfo = (ResolveInfo) ZeusTransformUtils.preCheckCast(queryIntentActivities.iterator().next(), ResolveInfo.class, "com.byted.broadcast.lite");
            if (resolveInfo != null) {
                String str2 = resolveInfo.activityInfo.packageName;
                String str3 = resolveInfo.activityInfo.name;
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.addCategory("android.intent.category.LAUNCHER");
                intent2.setComponent(new ComponentName(str2, str3));
                ZeusTransformUtils.startActivity(context2, intent2, "com.byted.broadcast.lite");
            }
        } catch (Exception e2) {
            m(context2);
            Logger.e(a, "doStartApplicationWithPackageName: ", e2);
        }
    }

    public static boolean d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String str = Build.MANUFACTURER;
        str.hashCode();
        if (str.equals("Xiaomi") && Build.VERSION.SDK_INT >= 19) {
            return q(context2);
        }
        return true;
    }

    private static boolean q(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            AppOpsManager appOpsManager = (AppOpsManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("appops"), AppOpsManager.class, "com.byted.broadcast.lite");
            return ((Integer) ZeusTransformUtils.preCheckCast(appOpsManager.getClass().getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke(appOpsManager, 10021, Integer.valueOf(Process.myUid()), context2.getPackageName()), Integer.class, "com.byted.broadcast.lite")).intValue() == 0;
        } catch (Exception e) {
            Logger.e(a, "not support", e);
            return true;
        }
    }
}
