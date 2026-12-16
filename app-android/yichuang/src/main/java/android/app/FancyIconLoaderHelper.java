package android.app;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import com.android.internal.os.ClassLoaderFactory;
import com.google.android.collect.Sets;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Method;
import java.util.HashSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FancyIconLoaderHelper {
    private static final HashSet<String> FANCY_ICON_APP_PACKAGES = Sets.newHashSet(new String[]{"com.coloros.alarmclock", "com.oneplus.deskclock", "com.coloros.calendar", "com.oplus.calendar"});
    private static final String FANCY_ICON_META_DATA = "support_fancy_icon";
    private static final String JAR_PATH = "/system_ext/framework/oplusex/com.oplus.fancyIconLoader/fancyicon.jar";
    private static final String MANAGER_CLASS_NAME = "com.oplus.fancyicon.AppsIconsManager";
    private static final String TAG = "FancyIconLoaderHelper";

    public static Boolean isSupportedFancyIcon(String pkgName) {
        return Boolean.valueOf(FANCY_ICON_APP_PACKAGES.contains(pkgName));
    }

    public static Boolean isSupportLoadFancyIcon(Context mContext) {
        boolean supportFancyIcon = false;
        try {
            ApplicationInfo usageAppInfo = mContext.getPackageManager().getApplicationInfo(mContext.getPackageName(), 128);
            if (usageAppInfo != null && usageAppInfo.metaData != null) {
                supportFancyIcon = usageAppInfo.metaData.getBoolean(FANCY_ICON_META_DATA, false);
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "isSupportFancyIcon, NameNotFoundException error: " + e);
        }
        return Boolean.valueOf(supportFancyIcon);
    }

    public static Drawable loadFancyDrawable(String pkgName, Context mContext) {
        ClassLoader classLoader = createClassLoader(JAR_PATH, FancyIconLoaderHelper.class.getClassLoader());
        Drawable drawable = null;
        Class<?> cls = null;
        Object obj = null;
        try {
            cls = classLoader.loadClass(MANAGER_CLASS_NAME);
            obj = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            Log.e(TAG, "loadFancyDrawable, 1.load fancy icon occur error: " + e.getCause() + ", e = " + e);
        }
        if (cls == null || obj == null) {
            Log.w(TAG, "loadFancyDrawable, cls or obj error: " + (cls == null));
            return null;
        }
        try {
            Method method = cls.getDeclaredMethod("getIcon", Context.class, String.class);
            method.setAccessible(true);
            drawable = (Drawable) method.invoke(obj, mContext.getApplicationContext(), pkgName);
        } catch (Exception e2) {
            Log.e(TAG, "loadFancyDrawable, 2.load fancy icon occur error: " + e2.getCause() + ", e = " + e2);
        }
        if (drawable == null) {
            Log.w(TAG, "loadFancyDrawable, has no drawable");
            return null;
        }
        try {
            Method clearUpMethod = cls.getDeclaredMethod("cleanUp", Drawable.class);
            clearUpMethod.setAccessible(true);
            Bitmap bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            drawable.draw(canvas);
            clearUpMethod.invoke(obj, drawable);
            Drawable drawable2 = new BitmapDrawable(mContext.getResources(), bitmap);
            return drawable2;
        } catch (Exception e3) {
            Log.e(TAG, "loadFancyDrawable, 3.load fancy icon occur error: " + e3.getCause() + ", e = " + e3);
            return drawable;
        }
    }

    private static PathClassLoader createClassLoader(String path, ClassLoader parent) {
        PathClassLoader pathClassLoader = (PathClassLoader) ClassLoaderFactory.createClassLoader(path, (String) null, (String) null, parent, Build.VERSION.SDK_INT, true, (String) null);
        return pathClassLoader;
    }
}
