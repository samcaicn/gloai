package glide.o_.a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.List;

/* compiled from: PermissionSettingPage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c {
    public static Intent a(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        return intent;
    }

    public static Intent b(Context context) {
        Intent intent;
        if (d.u()) {
            intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
        } else {
            intent = null;
        }
        return (intent == null || !d.k(context, intent)) ? a(context) : intent;
    }

    public static Intent c(Context context) {
        Intent intent;
        if (d.u()) {
            intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else {
            intent = null;
        }
        return (intent == null || !d.k(context, intent)) ? a(context) : intent;
    }

    public static Intent d(Context context) {
        Intent intent;
        if (d.s()) {
            intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
        } else {
            intent = null;
        }
        return (intent == null || !d.k(context, intent)) ? a(context) : intent;
    }

    public static Intent e(Context context, List<String> list) {
        if (list != null && !list.isEmpty()) {
            if (d.d(list)) {
                if (list.size() == 1) {
                    String str = list.get(0);
                    if ("android.permission.MANAGE_EXTERNAL_STORAGE".equals(str)) {
                        return f(context);
                    }
                    if ("android.permission.REQUEST_INSTALL_PACKAGES".equals(str)) {
                        return b(context);
                    }
                    if ("android.permission.SYSTEM_ALERT_WINDOW".equals(str)) {
                        return g(context);
                    }
                    if ("android.permission.ACCESS_NOTIFICATION_POLICY".equals(str)) {
                        return c(context);
                    }
                    if ("android.permission.WRITE_SETTINGS".equals(str)) {
                        return d(context);
                    }
                    return a(context);
                }
                if (list.size() == 3 && list.contains("android.permission.MANAGE_EXTERNAL_STORAGE") && list.contains("android.permission.READ_EXTERNAL_STORAGE") && list.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    if (d.r()) {
                        return f(context);
                    }
                    return a(context);
                }
                return a(context);
            }
            return a(context);
        }
        return a(context);
    }

    public static Intent f(Context context) {
        Intent intent;
        if (d.r()) {
            intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
        } else {
            intent = null;
        }
        return (intent == null || !d.k(context, intent)) ? a(context) : intent;
    }

    public static Intent g(Context context) {
        Intent intent;
        if (d.s()) {
            intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
        } else {
            intent = null;
        }
        return (intent == null || !d.k(context, intent)) ? a(context) : intent;
    }
}
