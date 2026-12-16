package com.mediatek.scnmodule;

import android.app.AppGlobals;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.content.pm.PackageInfo;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public class ScnModule {
    private static final String TAG = "ScnModule";
    private static final String[] sGameLibs = {"libunity.so", "libGame.so", "libUE4.so", "libUE5.so"};

    public static native int nativeNotifyAppisGame(String str, String str2, int i, int i2);

    private static void log(String info) {
        Log.i(TAG, info + " ");
    }

    private static void logd(String info) {
        Log.d(TAG, info + " ");
    }

    private static void loge(String info) {
        Log.e(TAG, "ERR: " + info + " ");
    }

    public static boolean hasSystemFlag(String pkgName, ApplicationInfo appInfo) {
        return (appInfo.flags & 1) != 0;
    }

    public static boolean hasGameFlag(String pkgName, ApplicationInfo appInfo) {
        if ((appInfo.flags & 33554432) != 0) {
            log("[GameDetection] packname: " + pkgName + ", flag: game.");
            return true;
        }
        if (appInfo.category == 0) {
            log("[GameDetection] packname: " + pkgName + ", category: game.");
            return true;
        }
        return false;
    }

    public static boolean hasGameEngine(String pkgName, ApplicationInfo appInfo) {
        for (String gameLibName : sGameLibs) {
            File file = new File(appInfo.nativeLibraryDir, gameLibName);
            if (file.isFile()) {
                log("[GameDetection] packname: " + pkgName + ", lib: " + gameLibName + ".");
                return true;
            }
        }
        return false;
    }

    public static boolean hasVibrate(String pkgName, PackageInfo packageInfo) {
        if (packageInfo != null && packageInfo.requestedPermissions != null) {
            for (String permission : packageInfo.requestedPermissions) {
                if (permission.equals("android.permission.VIBRATE")) {
                    log("[GameDetection] packname: " + pkgName + ", permission: android.permission.VIBRATE.");
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isGamePermissionCount(String pkgName, PackageInfo packageInfo, int threshold) {
        if (packageInfo != null && packageInfo.requestedPermissions != null) {
            int permissionCount = packageInfo.requestedPermissions.length;
            log("[GameDetection] packname: " + pkgName + ", permissionCount: " + permissionCount + ".");
            return permissionCount > threshold;
        }
        return false;
    }

    public static boolean isGameAppFileSize(String pkgName, ApplicationInfo appInfo, int threshold) {
        String apkFilePath = appInfo.sourceDir;
        File apkFile = new File(apkFilePath);
        int apkFileSize = (int) apkFile.length();
        log("[GameDetection] packname: " + pkgName + ", apkSize: " + apkFileSize + ".");
        return apkFileSize > threshold;
    }

    public static boolean isGameApp(String pkgName) {
        ApplicationInfo appInfo;
        PackageInfo packageInfo;
        IPackageManager pm = AppGlobals.getPackageManager();
        try {
            appInfo = pm.getApplicationInfo(pkgName, 0L, UserHandle.getCallingUserId());
            packageInfo = pm.getPackageInfo(pkgName, 4096L, UserHandle.getCallingUserId());
        } catch (RemoteException e) {
            loge("isGameApp exception: " + e);
        }
        if (appInfo != null && packageInfo != null && !hasSystemFlag(pkgName, appInfo)) {
            if (!hasGameFlag(pkgName, appInfo) || !hasGameEngine(pkgName, appInfo) || !hasVibrate(pkgName, packageInfo)) {
                if (isGameAppFileSize(pkgName, appInfo, 1073741824)) {
                    if (isGamePermissionCount(pkgName, packageInfo, 20)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean notifyAppisGame(int pid, String packageName, String actName, int state) {
        return notifyAppIsGameExtra(pid, packageName, actName, state, 1);
    }

    public static boolean notifyAppIsGameExtra(int pid, String packageName, String actName, int state, int isGamePredict) {
        if (isGamePredict == 0) {
            nativeNotifyAppisGame(packageName, actName, pid, state);
            return true;
        }
        boolean isGame = isGameApp(packageName);
        if (isGame) {
            nativeNotifyAppisGame(packageName, actName, pid, state);
            return isGame;
        }
        return isGame;
    }
}
