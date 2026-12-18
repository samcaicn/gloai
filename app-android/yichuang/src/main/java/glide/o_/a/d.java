package glide.o_.a;

import android.app.Activity;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import com.hjq.permissions.ManifestException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* compiled from: PermissionUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d {
    public static boolean A(String str) {
        return "android.permission.MANAGE_EXTERNAL_STORAGE".equals(str) || "android.permission.REQUEST_INSTALL_PACKAGES".equals(str) || "android.permission.SYSTEM_ALERT_WINDOW".equals(str) || "android.permission.ACCESS_NOTIFICATION_POLICY".equals(str) || "android.permission.WRITE_SETTINGS".equals(str);
    }

    public static void B(List<String> list) {
        if (list.contains("android.permission.MANAGE_EXTERNAL_STORAGE")) {
            if (!list.contains("android.permission.READ_EXTERNAL_STORAGE") && !list.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                if (!r()) {
                    list.add("android.permission.READ_EXTERNAL_STORAGE");
                    list.add("android.permission.WRITE_EXTERNAL_STORAGE");
                }
            } else {
                throw new IllegalArgumentException("Please do not apply for these two permissions dynamically");
            }
        }
        if (list.contains("android.permission.ANSWER_PHONE_CALLS")) {
            if (!list.contains("android.permission.PROCESS_OUTGOING_CALLS")) {
                if (!q() && !list.contains("android.permission.PROCESS_OUTGOING_CALLS")) {
                    list.add("android.permission.PROCESS_OUTGOING_CALLS");
                }
            } else {
                throw new IllegalArgumentException("Please do not apply for these two permissions dynamically");
            }
        }
        if (!list.contains("android.permission.ACTIVITY_RECOGNITION") || q() || list.contains("android.permission.BODY_SENSORS")) {
            return;
        }
        list.add("android.permission.BODY_SENSORS");
    }

    public static <T> ArrayList<T> a(T... tArr) {
        if (tArr == null) {
            return null;
        }
        ArrayList<T> arrayList = new ArrayList<>(tArr.length);
        for (T t : tArr) {
            arrayList.add(t);
        }
        return arrayList;
    }

    public static void b(Activity activity, List<String> list) {
        List<String> h = h(activity);
        if (h != null && !h.isEmpty()) {
            int i = Build.VERSION.SDK_INT >= 24 ? activity.getApplicationInfo().minSdkVersion : 23;
            for (String str : list) {
                if (i < 30 && "android.permission.MANAGE_EXTERNAL_STORAGE".equals(str)) {
                    if (h.contains("android.permission.READ_EXTERNAL_STORAGE")) {
                        if (!h.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            throw new ManifestException("android.permission.WRITE_EXTERNAL_STORAGE");
                        }
                    } else {
                        throw new ManifestException("android.permission.READ_EXTERNAL_STORAGE");
                    }
                }
                if (i < 29 && "android.permission.ACTIVITY_RECOGNITION".equals(str) && !h.contains("android.permission.BODY_SENSORS")) {
                    throw new ManifestException("android.permission.BODY_SENSORS");
                }
                if (i < 26) {
                    if ("android.permission.ANSWER_PHONE_CALLS".equals(str) && !h.contains("android.permission.PROCESS_OUTGOING_CALLS")) {
                        throw new ManifestException("android.permission.PROCESS_OUTGOING_CALLS");
                    }
                    if ("android.permission.READ_PHONE_NUMBERS".equals(str) && !h.contains("android.permission.READ_PHONE_STATE")) {
                        throw new ManifestException("android.permission.READ_PHONE_STATE");
                    }
                }
                if (!"android.permission.ACCESS_NOTIFICATION_POLICY".equals(str) && !h.contains(str)) {
                    throw new ManifestException(str);
                }
            }
            return;
        }
        throw new ManifestException();
    }

    public static void c(Context context, List<String> list) {
        int i;
        if (list.contains("android.permission.MANAGE_EXTERNAL_STORAGE")) {
            i = 30;
        } else if (list.contains("android.permission.ACCESS_BACKGROUND_LOCATION") || list.contains("android.permission.ACTIVITY_RECOGNITION") || list.contains("android.permission.ACCESS_MEDIA_LOCATION")) {
            i = 29;
        } else {
            i = (list.contains("android.permission.REQUEST_INSTALL_PACKAGES") || list.contains("android.permission.ANSWER_PHONE_CALLS") || list.contains("android.permission.READ_PHONE_NUMBERS")) ? 26 : 23;
        }
        if (context.getApplicationInfo().targetSdkVersion >= i) {
            return;
        }
        throw new RuntimeException("The targetSdkVersion SDK must be " + i + " or more");
    }

    public static boolean d(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (A(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static Activity e(Context context) {
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper) || (context = ((ContextWrapper) context).getBaseContext()) == null) {
                return null;
            }
        }
        return (Activity) context;
    }

    public static List<String> f(String[] strArr, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] == -1) {
                arrayList.add(strArr[i]);
            }
        }
        return arrayList;
    }

    public static List<String> g(String[] strArr, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] == 0) {
                arrayList.add(strArr[i]);
            }
        }
        return arrayList;
    }

    public static List<String> h(Context context) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                return a(strArr);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return null;
    }

    public static int i(Context context, String str) {
        return w(context, str) ? 0 : -1;
    }

    public static int j() {
        return new Random().nextInt((int) Math.pow(2.0d, 16.0d));
    }

    public static boolean k(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 65536).isEmpty();
    }

    public static boolean l(Context context) {
        if (u()) {
            return context.getPackageManager().canRequestPackageInstalls();
        }
        return true;
    }

    public static boolean m(Context context) {
        if (t()) {
            return ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled();
        }
        if (!s()) {
            return true;
        }
        AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
        try {
            Class<?> cls = appOpsManager.getClass();
            Class<?> cls2 = Integer.TYPE;
            return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) appOpsManager.getClass().getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(context.getApplicationInfo().uid), context.getPackageName())).intValue() == 0;
        } catch (IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }

    public static boolean n(Context context) {
        if (s()) {
            return Settings.System.canWrite(context);
        }
        return true;
    }

    public static boolean o(Context context) {
        if (r()) {
            return Environment.isExternalStorageManager();
        }
        return e.b(context, b.a);
    }

    public static boolean p(Context context) {
        if (s()) {
            return Settings.canDrawOverlays(context);
        }
        return true;
    }

    public static boolean q() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean r() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean s() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static boolean t() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public static boolean u() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean v(Context context) {
        return (context.getApplicationInfo() == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    public static boolean w(Context context, String str) {
        if (!s()) {
            return true;
        }
        if ("android.permission.MANAGE_EXTERNAL_STORAGE".equals(str)) {
            return o(context);
        }
        if ("android.permission.REQUEST_INSTALL_PACKAGES".equals(str)) {
            return l(context);
        }
        if ("android.permission.SYSTEM_ALERT_WINDOW".equals(str)) {
            return p(context);
        }
        if ("android.permission.ACCESS_NOTIFICATION_POLICY".equals(str)) {
            return m(context);
        }
        if ("android.permission.WRITE_SETTINGS".equals(str)) {
            return n(context);
        }
        if (!q()) {
            if ("android.permission.ACCESS_BACKGROUND_LOCATION".equals(str) || "android.permission.ACCESS_MEDIA_LOCATION".equals(str)) {
                return true;
            }
            if ("android.permission.ACTIVITY_RECOGNITION".equals(str)) {
                return context.checkSelfPermission("android.permission.BODY_SENSORS") == 0;
            }
        }
        if (!u()) {
            if ("android.permission.ANSWER_PHONE_CALLS".equals(str)) {
                return context.checkSelfPermission("android.permission.PROCESS_OUTGOING_CALLS") == 0;
            }
            if ("android.permission.READ_PHONE_NUMBERS".equals(str)) {
                return context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            }
        }
        return context.checkSelfPermission(str) == 0;
    }

    public static boolean x(Context context, List<String> list) {
        if (!s()) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!w(context, it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean y(Activity activity, String str) {
        if (!s() || A(str)) {
            return false;
        }
        if (!q()) {
            if ("android.permission.ACCESS_BACKGROUND_LOCATION".equals(str) || "android.permission.ACCESS_MEDIA_LOCATION".equals(str)) {
                return false;
            }
            if ("android.permission.ACTIVITY_RECOGNITION".equals(str)) {
                return activity.checkSelfPermission("android.permission.BODY_SENSORS") == -1 && !activity.shouldShowRequestPermissionRationale(str);
            }
        }
        if (!u()) {
            if ("android.permission.ANSWER_PHONE_CALLS".equals(str)) {
                return activity.checkSelfPermission("android.permission.PROCESS_OUTGOING_CALLS") == -1 && !activity.shouldShowRequestPermissionRationale(str);
            }
            if ("android.permission.READ_PHONE_NUMBERS".equals(str)) {
                return activity.checkSelfPermission("android.permission.READ_PHONE_STATE") == -1 && !activity.shouldShowRequestPermissionRationale(str);
            }
        }
        return activity.checkSelfPermission(str) == -1 && !activity.shouldShowRequestPermissionRationale(str);
    }

    public static boolean z(Activity activity, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (y(activity, it.next())) {
                return true;
            }
        }
        return false;
    }
}
