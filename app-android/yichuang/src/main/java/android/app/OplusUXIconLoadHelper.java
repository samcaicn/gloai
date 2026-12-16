package android.app;

import android.app.OplusUxIconConstants;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.IResourcesExt;
import android.content.res.IUxIconPackageManagerExt;
import android.content.res.Resources;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.net.wifi.OplusWifiManager;
import android.os.Trace;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusUXIconLoadHelper {
    private static final String TAG = "OplusUXIconLoader";
    private static int sSupportUxOnline = -1;
    private static int sCustomIconConfig = -1;
    private static int sMaterialNoPadding = -1;
    private static final OplusUXIconLoader sIconLoader = OplusUXIconLoader.getLoader();

    public static synchronized Drawable getDrawable(IUxIconPackageManagerExt packageManagerExt, String packageName, String activityName, int id, ApplicationInfo app, boolean loadByResolver) {
        synchronized (OplusUXIconLoadHelper.class) {
            Drawable drawable = packageManagerExt.getCachedIconForThemeHelper(packageName, id);
            if ((drawable instanceof AdaptiveIconDrawable) && ((AdaptiveIconDrawable) drawable).getWrapper().getAdaptiveIconDrawableExt() != null) {
                if (((AdaptiveIconDrawable) drawable).getWrapper().getAdaptiveIconDrawableExt().hookGetIconMask() != null) {
                    if (OplusUxIconConstants.DEBUG_UX_ICON) {
                        Log.v(TAG, "loadIcon getCached enable; packageName = " + packageName + ",activityName =:" + activityName + "; " + loadByResolver);
                    }
                    sIconLoader.setDarkFilterToDrawable(drawable);
                    return drawable;
                }
            }
            Trace.traceBegin(OplusWifiManager.OPLUS_WIFI_FEATURE_NOT_SUPPORT_AUTO_CHANGE, "#UxIcon.getDrawable");
            if (!loadByResolver) {
                sIconLoader.mOplusUxIconDrawableManager = IOplusResolverUxIconDrawableManager.DEFAULT;
            }
            Drawable drawable2 = sIconLoader.loadUxIcon(packageManagerExt, packageName, activityName, id, app, loadByResolver);
            Trace.traceEnd(OplusWifiManager.OPLUS_WIFI_FEATURE_NOT_SUPPORT_AUTO_CHANGE);
            if (drawable2 == null) {
                return null;
            }
            packageManagerExt.putCachedIconForThemeHelper(packageName, id, drawable2);
            return drawable2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean supportUxIcon(android.content.res.IUxIconPackageManagerExt r18, android.content.pm.ApplicationInfo r19, java.lang.String r20) {
        /*
            r1 = r18
            r0 = 0
            if (r19 != 0) goto Lb
            boolean r2 = android.text.TextUtils.isEmpty(r20)
            if (r2 != 0) goto Ld
        Lb:
            if (r1 != 0) goto Le
        Ld:
            return r0
        Le:
            r2 = 0
            java.lang.String r3 = "OplusUXIconLoader"
            if (r19 != 0) goto L2d
            android.content.pm.PackageManager r4 = r18.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L26
            if (r4 == 0) goto L2d
            android.content.pm.PackageManager r4 = r18.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L26
            r5 = r20
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r5, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L24
            goto L31
        L24:
            r0 = move-exception
            goto L29
        L26:
            r0 = move-exception
            r5 = r20
        L29:
            r4 = r19
            goto Lc2
        L2d:
            r5 = r20
            r4 = r19
        L31:
            if (r4 != 0) goto L34
            return r0
        L34:
            android.content.res.IResourcesExt r6 = r1.getOplusBaseResourcesForThemeHelper(r4)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            if (r6 != 0) goto L3b
            return r0
        L3b:
            r7 = 0
            r8 = 0
            java.lang.String r9 = "system"
            java.lang.String r10 = r4.packageName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            boolean r9 = r9.equals(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            if (r9 == 0) goto L4e
            android.content.res.Configuration r9 = r6.getConfiguration()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            r8 = r9
            goto L53
        L4e:
            android.content.res.Configuration r9 = r6.getSystemConfiguration()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            r8 = r9
        L53:
            if (r8 == 0) goto L5a
            oplus.content.res.OplusExtraConfiguration r9 = r8.getOplusExtraConfiguration()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            r7 = r9
        L5a:
            if (r7 != 0) goto L5e
            r9 = r0
            goto L60
        L5e:
            int r9 = r7.mUserId     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
        L60:
            java.lang.String r10 = "persist.sys.themeflag"
            r11 = r10
            if (r9 <= 0) goto L7e
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            r12.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.StringBuilder r10 = r12.append(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.String r12 = "."
            java.lang.StringBuilder r10 = r10.append(r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.StringBuilder r10 = r10.append(r9)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.String r10 = r10.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            r11 = r10
        L7e:
            r12 = 0
            if (r7 != 0) goto L87
            long r14 = android.os.SystemProperties.getLong(r11, r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            goto L89
        L87:
            long r14 = r7.mThemeChangedFlags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
        L89:
            java.lang.Long r10 = java.lang.Long.valueOf(r14)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            long r14 = r10.longValue()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            r16 = 16
            long r14 = r14 & r16
            int r12 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r12 != 0) goto L9a
            r0 = 1
        L9a:
            r2 = r0
            boolean r0 = android.app.OplusUxIconConstants.DEBUG_UX_ICON     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            if (r0 == 0) goto Lc0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            r0.<init>()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.String r12 = "supportUxIcon themeFlag =:"
            java.lang.StringBuilder r0 = r0.append(r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.StringBuilder r0 = r0.append(r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.String r12 = "; supportUxIcon = "
            java.lang.StringBuilder r0 = r0.append(r12)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            java.lang.String r0 = r0.toString()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
            android.util.Log.v(r3, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc1
        Lc0:
            goto Le1
        Lc1:
            r0 = move-exception
        Lc2:
            boolean r6 = android.app.OplusUxIconConstants.DEBUG_UX_ICON
            if (r6 == 0) goto Le1
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "supportUxIcon NameNotFoundException =:"
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            android.util.Log.e(r3, r6)
        Le1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.OplusUXIconLoadHelper.supportUxIcon(android.content.res.IUxIconPackageManagerExt, android.content.pm.ApplicationInfo, java.lang.String):boolean");
    }

    public static synchronized Drawable getUxIconDrawable(Resources res, IResourcesExt oplusRes, Drawable src, boolean isForegroundDrawable) {
        Drawable uxIconDrawable;
        synchronized (OplusUXIconLoadHelper.class) {
            uxIconDrawable = getUxIconDrawable(null, res, oplusRes, src, isForegroundDrawable);
        }
        return uxIconDrawable;
    }

    public static synchronized Drawable getUxIconDrawable(IUxIconPackageManagerExt packageManagerExt, Resources res, IResourcesExt oplusRes, Drawable src, boolean isForegroundDrawable) {
        Drawable uxIconDrawable;
        synchronized (OplusUXIconLoadHelper.class) {
            uxIconDrawable = sIconLoader.getUxIconDrawable(packageManagerExt, res, oplusRes, src, isForegroundDrawable);
        }
        return uxIconDrawable;
    }

    public static void updateExtraConfig(int changes) {
        if ((8388608 & changes) != 0) {
            sIconLoader.updateExtraConfig();
        } else if ((changes & 512) != 0) {
            sIconLoader.updateDarkModeConfig();
        }
    }

    public static synchronized OplusUxIconConstants.UxIconCustomConfig supportIconSizeScale(PackageManager packageManager, String sourcePackageName) {
        synchronized (OplusUXIconLoadHelper.class) {
            if (packageManager == null || sourcePackageName == null) {
                Log.e(TAG, "supportIconSizeScale : packageManager or sourcePackageName == null:" + (packageManager != null));
                return new OplusUxIconConstants.UxIconCustomConfig();
            }
            if (sCustomIconConfig == -1) {
                ApplicationInfo appInfo = null;
                try {
                    appInfo = packageManager.getApplicationInfo(sourcePackageName, 128);
                } catch (PackageManager.NameNotFoundException ex) {
                    Log.e(TAG, "supportIconSizeScale ex :" + ex.getMessage());
                }
                if (appInfo != null && appInfo.metaData != null) {
                    try {
                        int supportUxOnline = appInfo.metaData.getInt(OplusUxIconConstants.IconTheme.OPLUS_UXIOCN_ICON_CUSTOM_META_DATA, 1);
                        if (OplusUxIconConstants.DEBUG_UX_ICON) {
                            Log.i(TAG, "supportIconSizeScale :" + supportUxOnline);
                        }
                        sCustomIconConfig = supportUxOnline;
                    } catch (Exception ex2) {
                        Log.e(TAG, "supportIconSizeScale error:" + ex2.getMessage());
                        sCustomIconConfig = 1;
                    }
                    try {
                        sMaterialNoPadding = appInfo.metaData.getInt(OplusUxIconConstants.IconTheme.OPLUS_UXIOCN_ICON_NO_PADDING_MATERIAL, 0);
                        if (OplusUxIconConstants.DEBUG_UX_ICON) {
                            Log.i(TAG, "support_no_padding_material_icon :" + sMaterialNoPadding);
                        }
                    } catch (Exception ex3) {
                        Log.e(TAG, "support_no_padding_material_icon error:" + ex3.getMessage());
                        sMaterialNoPadding = 0;
                    }
                }
            }
            return new OplusUxIconConstants.UxIconCustomConfig((sCustomIconConfig & 1) == 1, sMaterialNoPadding == 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00da, code lost:
    
        android.app.OplusUXIconLoadHelper.sSupportUxOnline = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized boolean supportUxOnline(android.content.pm.PackageManager r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.OplusUXIconLoadHelper.supportUxOnline(android.content.pm.PackageManager, java.lang.String):boolean");
    }

    public static synchronized Drawable loadOverlayResolverDrawable(IUxIconPackageManagerExt packageManagerExt, String packageName, int resourceId, ApplicationInfo app, String resolverIconName) {
        Drawable drawable;
        synchronized (OplusUXIconLoadHelper.class) {
            sIconLoader.mOplusUxIconDrawableManager = new OplusResolverUxIconDrawableImpl(resolverIconName);
            drawable = getDrawable(packageManagerExt, packageName, null, resourceId, app, true);
        }
        return drawable;
    }

    public static synchronized void setDarkFilterToDrawable(Drawable drawable) {
        synchronized (OplusUXIconLoadHelper.class) {
            sIconLoader.setDarkFilterToDrawable(drawable);
        }
    }
}
