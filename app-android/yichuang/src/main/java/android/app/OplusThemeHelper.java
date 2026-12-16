package android.app;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.IResourcesExt;
import android.content.res.IUxIconPackageManagerExt;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.theme.OplusAppIconInfo;
import com.oplus.theme.OplusConvertIcon;
import com.oplus.theme.OplusThemeUtil;
import com.oplus.theme.OplusThirdPartUtil;
import java.io.File;
import java.util.concurrent.locks.ReentrantLock;
import oplus.content.res.OplusExtraConfiguration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusThemeHelper {
    private static final String TAG = "OplusThemeHelper";
    private ReentrantLock mLock = new ReentrantLock();
    private volatile long mLastModified = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SingleTonHelper {
        private static final OplusThemeHelper INSTANCE = new OplusThemeHelper();

        private SingleTonHelper() {
        }
    }

    public static OplusThemeHelper getInstance() {
        return SingleTonHelper.INSTANCE;
    }

    public static void handleExtraConfigurationChanges(int i, Configuration configuration, Context context, Handler handler) {
        if ((134217728 & i) != 0 || (i & 512) != 0 || (8388608 & i) != 0) {
            getInstance().handleExtraConfigurationChanges(i);
        }
    }

    public void handleExtraConfigurationChanges(int i) {
        if ((134217728 & i) != 0) {
            Canvas.freeCaches();
        } else if ((i & 512) != 0) {
            Canvas.freeCaches();
        } else if ((8388608 & i) != 0) {
            Canvas.freeCaches();
        }
    }

    public Drawable getDrawable(IUxIconPackageManagerExt packagemanagerExt, String packageName, int id, ApplicationInfo applicationinfo, PackageItemInfo packageiteminfo, boolean flag) {
        if (!flag || packageiteminfo == null) {
            Drawable drawable = packagemanagerExt.getPackageManager().getDrawable(packageName, id, applicationinfo);
            return drawable;
        }
        Drawable drawable2 = getDrawable(packagemanagerExt, packageName, id, applicationinfo, packageiteminfo.name);
        return drawable2;
    }

    private boolean isGoogleApps(String packageName, boolean isDefaultTheme) {
        if (isDefaultTheme && !TextUtils.isEmpty(packageName)) {
            if (packageName.startsWith("com.google.android") || packageName.equals("com.googlesuit.ggkj") || packageName.equals("com.google.earth") || packageName.equals("net.eeekeie.kekegdleiedec") || packageName.equals("com.jsoh.GoogleService") || packageName.equals("lin.wang.allspeak") || packageName.equals("com.android.vending") || packageName.equals("com.android.chrome")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v10, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    public Drawable getDrawable(IUxIconPackageManagerExt iUxIconPackageManagerExt, String str, int i, ApplicationInfo applicationInfo, String str2) {
        ApplicationInfo applicationInfo2;
        ApplicationInfo applicationInfo3;
        if (i == 0) {
            return null;
        }
        Drawable cachedIconForThemeHelper = iUxIconPackageManagerExt.getCachedIconForThemeHelper(str, i);
        if (cachedIconForThemeHelper != null) {
            if (OplusUxIconConstants.DEBUG_UX_ICON) {
                Log.v(TAG, "getDrawable cached; packageName:" + str + ",id =" + i);
            }
            if (!(cachedIconForThemeHelper instanceof BitmapDrawable)) {
                return cachedIconForThemeHelper;
            }
            Bitmap bitmap = ((BitmapDrawable) cachedIconForThemeHelper).getBitmap();
            if (bitmap != null && !bitmap.isRecycled()) {
                return cachedIconForThemeHelper;
            }
            Log.e(TAG, "getDrawable bitmap is recycled, bitmap:" + bitmap + ",packageName:" + str + ",id:" + i);
        }
        ?? r8 = true;
        int i2 = 0;
        if (applicationInfo == null) {
            try {
                applicationInfo2 = iUxIconPackageManagerExt.getPackageManager().getApplicationInfo(str, 0);
            } catch (PackageManager.NameNotFoundException e) {
                return null;
            }
        } else {
            applicationInfo2 = applicationInfo;
        }
        try {
            IResourcesExt oplusBaseResourcesForThemeHelper = iUxIconPackageManagerExt.getOplusBaseResourcesForThemeHelper(applicationInfo2);
            if (oplusBaseResourcesForThemeHelper == null) {
                return null;
            }
            Resources resources = oplusBaseResourcesForThemeHelper.getResources();
            OplusExtraConfiguration extraConfig = getExtraConfig(oplusBaseResourcesForThemeHelper, applicationInfo2.packageName);
            if (extraConfig != null) {
                i2 = extraConfig.mUserId;
            }
            if (needUpdateTheme(extraConfig, i2)) {
                OplusConvertIcon.initConvertIconForUser(resources, i2);
                r8 = OplusAppIconInfo.parseIconXmlForUser(i2);
            } else {
                if (!OplusConvertIcon.hasInit()) {
                    OplusConvertIcon.initConvertIconForUser(resources, i2);
                }
                if (OplusAppIconInfo.getAppsNumbers() <= 0) {
                    r8 = OplusAppIconInfo.parseIconXmlForUser(i2);
                }
            }
            if (resources != null) {
                try {
                    boolean isThirdPart = OplusAppIconInfo.isThirdPart(applicationInfo2);
                    applicationInfo3 = applicationInfo;
                    if (!isThirdPart) {
                        boolean z = OplusThirdPartUtil.mIsDefaultTheme;
                        int indexOfPackageName = OplusAppIconInfo.indexOfPackageName(applicationInfo2.packageName);
                        ?? iconName = indexOfPackageName >= 0 ? OplusAppIconInfo.getIconName(indexOfPackageName) : null;
                        if (!TextUtils.isEmpty(iconName) && i == applicationInfo2.icon) {
                            cachedIconForThemeHelper = oplusBaseResourcesForThemeHelper.loadIcon(i, (String) iconName, z);
                            applicationInfo3 = iconName;
                        } else {
                            cachedIconForThemeHelper = oplusBaseResourcesForThemeHelper.loadIcon(i, z);
                            applicationInfo3 = iconName;
                        }
                    }
                    if (cachedIconForThemeHelper == null) {
                        isThirdPart = true;
                        cachedIconForThemeHelper = iUxIconPackageManagerExt.getPackageManager().getResourcesForApplication(applicationInfo2).getDrawable(i, null);
                    }
                    if (cachedIconForThemeHelper != null && r8 != false && !(cachedIconForThemeHelper instanceof LayerDrawable)) {
                        cachedIconForThemeHelper = new BitmapDrawable(resources, OplusConvertIcon.convertIconBitmap(cachedIconForThemeHelper, resources, isThirdPart));
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    e = e2;
                } catch (Resources.NotFoundException e3) {
                    e = e3;
                }
                try {
                    if (!OplusUxIconConstants.DEBUG_UX_ICON) {
                        applicationInfo3 = r8;
                    } else {
                        Bitmap bitmap2 = cachedIconForThemeHelper instanceof BitmapDrawable ? ((BitmapDrawable) cachedIconForThemeHelper).getBitmap() : null;
                        if (bitmap2 != null) {
                            applicationInfo3 = r8;
                            Log.v(TAG, "getDrawable success:  packageName:" + str + ",id =" + i + "drawable:" + cachedIconForThemeHelper + ",isRecycle:" + bitmap2.isRecycled());
                        } else {
                            applicationInfo3 = r8;
                            Log.v(TAG, "getDrawable success:  packageName:" + str + ",id =" + i + "drawable:" + cachedIconForThemeHelper);
                        }
                    }
                    if (cachedIconForThemeHelper != null) {
                        iUxIconPackageManagerExt.putCachedIconForThemeHelper(str, i, cachedIconForThemeHelper);
                    }
                } catch (PackageManager.NameNotFoundException e4) {
                    e = e4;
                    Log.w(TAG, "getDrawable. Failure get resourcesExt for " + applicationInfo2.packageName + ": " + e.getMessage());
                    return null;
                } catch (Resources.NotFoundException e5) {
                    e = e5;
                    Log.w(TAG, "getDrawable. Failure retrieving icon 0x" + Integer.toHexString(i) + " in package " + str, e);
                    return null;
                }
            }
            return cachedIconForThemeHelper;
        } catch (PackageManager.NameNotFoundException e6) {
            e = e6;
        } catch (Resources.NotFoundException e7) {
            e = e7;
        }
    }

    public Drawable getDrawableByConvert(IResourcesExt colorRes, Resources res, Drawable drawable) {
        if (res == null || drawable == null) {
            return drawable;
        }
        boolean parseSucceed = true;
        OplusExtraConfiguration exConfig = getExtraConfig(colorRes, null);
        int userId = exConfig == null ? 0 : exConfig.mUserId;
        if (needUpdateTheme(exConfig, userId)) {
            OplusConvertIcon.initConvertIconForUser(res, userId);
            parseSucceed = OplusAppIconInfo.parseIconXmlForUser(userId);
        } else {
            if (!OplusConvertIcon.hasInit()) {
                OplusConvertIcon.initConvertIconForUser(res, userId);
            }
            if (OplusAppIconInfo.getAppsNumbers() <= 0) {
                parseSucceed = OplusAppIconInfo.parseIconXmlForUser(userId);
            }
        }
        if (!parseSucceed || (drawable instanceof LayerDrawable)) {
            return drawable;
        }
        Drawable dr = new BitmapDrawable(res, OplusConvertIcon.convertIconBitmap(drawable, res, true));
        return dr;
    }

    public boolean isCustomizedIcon(IntentFilter intentfilter) {
        return false;
    }

    private boolean needUpdateTheme(OplusExtraConfiguration configuration, int userId) {
        boolean z = false;
        if (configuration == null) {
            return false;
        }
        File icons = null;
        if ((configuration.mThemeChangedFlags & 256) != 0) {
            if (TextUtils.isEmpty(configuration.mThemePrefix)) {
                icons = new File(OplusThemeUtil.CUSTOM_THEME_PATH, "icons");
            } else {
                icons = new File(configuration.mThemePrefix, "icons");
            }
        } else if ((configuration.mThemeChangedFlags & 1) != 0) {
            if (userId > 0) {
                icons = new File("/data/theme/" + userId, "icons");
            } else {
                icons = new File("/data/theme/", "icons");
            }
        }
        if (icons != null && icons.exists() && icons.lastModified() != this.mLastModified) {
            this.mLastModified = icons.lastModified();
            return true;
        }
        long flag = configuration.mThemeChangedFlags;
        if ((1 & flag) == 0) {
            z = true;
        }
        return z ^ OplusThirdPartUtil.mIsDefaultTheme;
    }

    private OplusExtraConfiguration getExtraConfig(IResourcesExt colorRes, String packageName) {
        if ("system".equals(packageName)) {
            Configuration configuration = colorRes.getConfiguration();
            OplusExtraConfiguration exConfig = configuration != null ? configuration.getOplusExtraConfiguration() : null;
            return exConfig;
        }
        Configuration systemConfiguration = colorRes.getSystemConfiguration();
        OplusExtraConfiguration exConfig2 = systemConfiguration != null ? systemConfiguration.getOplusExtraConfiguration() : null;
        return exConfig2;
    }
}
