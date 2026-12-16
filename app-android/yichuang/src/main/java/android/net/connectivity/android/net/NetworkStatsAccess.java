package android.net.connectivity.android.net;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.UserHandle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class NetworkStatsAccess {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface Level {
        public static final int DEFAULT = 0;
        public static final int DEVICE = 3;
        public static final int DEVICESUMMARY = 2;
        public static final int USER = 1;
    }

    private NetworkStatsAccess() {
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0026 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #1 {all -> 0x0021, blocks: (B:47:0x0019, B:5:0x0026), top: B:46:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int checkAccessLevel(android.content.Context r12, int r13, int r14, java.lang.String r15) {
        /*
            java.lang.Class<android.app.admin.DevicePolicyManager> r0 = android.app.admin.DevicePolicyManager.class
            java.lang.Object r0 = r12.getSystemService(r0)
            android.app.admin.DevicePolicyManager r0 = (android.app.admin.DevicePolicyManager) r0
            java.lang.String r1 = "phone"
            java.lang.Object r1 = r12.getSystemService(r1)
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1
            long r2 = android.os.Binder.clearCallingIdentity()
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L23
            int r6 = r1.checkCarrierPrivilegesForPackageAnyPhone(r15)     // Catch: java.lang.Throwable -> L21
            if (r6 != r5) goto L23
            r6 = r5
            goto L24
        L21:
            r4 = move-exception
            goto L2e
        L23:
            r6 = r4
        L24:
            if (r0 == 0) goto L32
            boolean r7 = r0.isDeviceOwnerApp(r15)     // Catch: java.lang.Throwable -> L21
            if (r7 == 0) goto L32
            r7 = r5
            goto L33
        L2e:
            android.os.Binder.restoreCallingIdentity(r2)
            throw r4
        L32:
            r7 = r4
        L33:
            android.os.Binder.restoreCallingIdentity(r2)
            int r8 = android.os.UserHandle.getAppId(r14)
            java.lang.String r9 = "android.permission.NETWORK_STACK"
            java.lang.String r10 = "android.permission.MAINLINE_NETWORK_STACK"
            java.lang.String[] r9 = new java.lang.String[]{r9, r10}
            boolean r9 = android.net.connectivity.com.android.net.module.util.PermissionUtils.hasAnyPermissionOf(r12, r13, r14, r9)
            if (r6 != 0) goto L80
            if (r7 != 0) goto L80
            r10 = 1000(0x3e8, float:1.401E-42)
            if (r8 == r10) goto L80
            if (r9 == 0) goto L52
            goto L80
        L52:
            boolean r10 = hasAppOpsPermission(r12, r14, r15)
            if (r10 != 0) goto L7e
            java.lang.String r11 = "android.permission.READ_NETWORK_USAGE_HISTORY"
            int r11 = r12.checkCallingOrSelfPermission(r11)
            if (r11 != 0) goto L62
            goto L7e
        L62:
            long r2 = android.os.Binder.clearCallingIdentity()
            if (r0 == 0) goto L75
            boolean r11 = r0.isProfileOwnerApp(r15)     // Catch: java.lang.Throwable -> L70
            if (r11 == 0) goto L75
            r11 = r5
            goto L76
        L70:
            r4 = move-exception
            android.os.Binder.restoreCallingIdentity(r2)
            throw r4
        L75:
            r11 = r4
        L76:
            android.os.Binder.restoreCallingIdentity(r2)
            if (r11 == 0) goto L7d
            return r5
        L7d:
            return r4
        L7e:
            r4 = 2
            return r4
        L80:
            r4 = 3
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.android.net.NetworkStatsAccess.checkAccessLevel(android.content.Context, int, int, java.lang.String):int");
    }

    public static boolean isAccessibleToUser(int uid, int callerUid, int accessLevel) {
        int userId = UserHandle.getUserHandleForUid(uid).getIdentifier();
        int callerUserId = UserHandle.getUserHandleForUid(callerUid).getIdentifier();
        switch (accessLevel) {
            case 1:
                return uid == 1000 || uid == -4 || uid == -5 || userId == callerUserId;
            case 2:
                return uid == 1000 || uid == -4 || uid == -5 || uid == -1 || userId == callerUserId;
            case 3:
                return true;
            default:
                return uid == callerUid;
        }
    }

    private static boolean hasAppOpsPermission(Context context, int callingUid, String callingPackage) {
        if (callingPackage == null) {
            return false;
        }
        AppOpsManager appOps = (AppOpsManager) context.getSystemService("appops");
        int mode = appOps.noteOp("android:get_usage_stats", callingUid, callingPackage, null, null);
        if (mode != 3) {
            return mode == 0;
        }
        int permissionCheck = context.checkCallingPermission("android.permission.PACKAGE_USAGE_STATS");
        return permissionCheck == 0;
    }
}
