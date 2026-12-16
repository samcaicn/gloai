package com.oplus.wrapper.content;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PermissionChecker {
    private PermissionChecker() {
    }

    public static int checkPermissionForPreflight(android.content.Context context, String permission, int pid, int uid, String packageName) {
        return android.content.PermissionChecker.checkPermissionForPreflight(context, permission, pid, uid, packageName);
    }
}
