package org.chromium.components.permissions;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1276jH;
import WV.C0817cA;
import WV.ZF;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import java.util.Arrays;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.ui.permissions.PermissionCallback;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PermissionUtil {
    public static final String[] a = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
    public static final String[] b = {"android.permission.ACCESS_COARSE_LOCATION"};
    public static final String[] c = {"android.permission.ACCESS_FINE_LOCATION"};
    public static final String[] d = {"android.permission.CAMERA"};
    public static final String[] e = {"android.permission.RECORD_AUDIO"};
    public static final String[] f = {"android.permission.POST_NOTIFICATIONS"};
    public static final String[] g = {"android.permission.SCENE_UNDERSTANDING_FINE"};
    public static final String[] h = {"android.permission.HAND_TRACKING"};
    public static final String[] i = new String[0];

    public static boolean areAppLevelNotificationsEnabled() {
        return new ZF(AbstractC0721ah.a).a.areNotificationsEnabled();
    }

    public static boolean canRequestSystemPermission(int i2, WindowAndroid windowAndroid) {
        for (String str : getRequiredAndroidPermissionsForContentSetting(i2)) {
            if (!windowAndroid.canRequestPermission(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean canRequestSystemPermissionsForBluetooth(WindowAndroid windowAndroid) {
        if (Build.VERSION.SDK_INT >= 31) {
            if (windowAndroid.canRequestPermission("android.permission.BLUETOOTH_SCAN") && windowAndroid.canRequestPermission("android.permission.BLUETOOTH_CONNECT")) {
                return true;
            }
            return false;
        }
        return windowAndroid.canRequestPermission("android.permission.ACCESS_FINE_LOCATION");
    }

    public static boolean doesAppLevelSettingsAllowSiteNotifications() {
        return false;
    }

    public static String[] getOptionalAndroidPermissionsForContentSetting(int i2) {
        String[] strArr = i;
        if (i2 != 4) {
            return strArr;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return (String[]) Arrays.copyOf(c, 1);
        }
        return strArr;
    }

    public static String[] getRequiredAndroidPermissionsForContentSetting(int i2) {
        if (i2 != 4) {
            String[] strArr = i;
            if (i2 != 5) {
                if (i2 != 8) {
                    String[] strArr2 = d;
                    if (i2 != 9) {
                        String[] strArr3 = g;
                        if (i2 != 54) {
                            if (i2 != 55) {
                                if (i2 == 112 && AbstractC1276jH.b() && N.Z(9)) {
                                    return (String[]) Arrays.copyOf(h, 1);
                                }
                            } else {
                                if (Build.VERSION.SDK_INT >= 34 && AbstractC1276jH.b() && N.Z(10)) {
                                    return (String[]) Arrays.copyOf(strArr3, 1);
                                }
                                return (String[]) Arrays.copyOf(strArr2, 1);
                            }
                        } else {
                            if (Build.VERSION.SDK_INT >= 34 && AbstractC1276jH.b() && N.Z(10)) {
                                return (String[]) Arrays.copyOf(strArr3, 1);
                            }
                            return strArr;
                        }
                    } else {
                        return (String[]) Arrays.copyOf(strArr2, 1);
                    }
                } else {
                    return (String[]) Arrays.copyOf(e, 1);
                }
            } else if (Build.VERSION.SDK_INT >= 33) {
                return (String[]) Arrays.copyOf(f, 1);
            }
            return strArr;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return (String[]) Arrays.copyOf(b, 1);
        }
        return (String[]) Arrays.copyOf(a, 2);
    }

    public static boolean needsLocationPermissionForBluetooth(WindowAndroid windowAndroid) {
        if (Build.VERSION.SDK_INT < 31 && !windowAndroid.hasPermission("android.permission.ACCESS_FINE_LOCATION")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, WV.cA] */
    public static boolean needsLocationServicesForBluetooth() {
        if (Build.VERSION.SDK_INT < 31) {
            if (C0817cA.a == null) {
                C0817cA.a = new Object();
            }
            C0817cA.a.getClass();
            if (!C0817cA.a()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean needsNearbyDevicesPermissionForBluetooth(WindowAndroid windowAndroid) {
        if (Build.VERSION.SDK_INT >= 31) {
            if (!windowAndroid.hasPermission("android.permission.BLUETOOTH_SCAN") || !windowAndroid.hasPermission("android.permission.BLUETOOTH_CONNECT")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, WV.cA] */
    public static void requestLocationServices(WindowAndroid windowAndroid) {
        Activity activity = (Activity) windowAndroid.a().get();
        if (C0817cA.a == null) {
            C0817cA.a = new Object();
        }
        C0817cA.a.getClass();
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        intent.setFlags(268435456);
        activity.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [org.chromium.ui.base.WindowAndroid] */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.chromium.ui.permissions.PermissionCallback] */
    /* JADX WARN: Type inference failed for: r5v1, types: [org.chromium.ui.permissions.PermissionCallback] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    public static void requestSystemPermissionsForBluetooth(WindowAndroid windowAndroid, PermissionCallback permissionCallback) {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 31) {
            strArr = new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};
        } else {
            strArr = new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        }
        if (permissionCallback == 0) {
            permissionCallback = new Object();
        }
        windowAndroid.g(strArr, permissionCallback);
    }
}
