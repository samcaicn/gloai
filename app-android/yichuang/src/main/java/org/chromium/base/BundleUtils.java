package org.chromium.base;

import WV.AbstractC0721ah;
import WV.AbstractC1663pK;
import WV.C1670pR;
import WV.v10;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.util.ArrayMap;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BundleUtils {
    public static final ArrayMap a = new ArrayMap();
    public static Boolean b;

    static {
        Collections.synchronizedMap(new ArrayMap());
    }

    public static Context a(String str) {
        boolean z;
        if (!isBundle()) {
            return AbstractC0721ah.a;
        }
        C1670pR c = C1670pR.c();
        try {
            Context createContextForSplit = AbstractC0721ah.a.createContextForSplit(str);
            c.close();
            ClassLoader parent = createContextForSplit.getClassLoader().getParent();
            Context context = AbstractC0721ah.a;
            boolean z2 = true;
            if (!parent.equals(BundleUtils.class.getClassLoader()) && context != null && !parent.equals(context.getClassLoader())) {
                z = true;
            } else {
                z = false;
            }
            ArrayMap arrayMap = a;
            synchronized (arrayMap) {
                if (z) {
                    try {
                        if (!arrayMap.containsKey(str)) {
                            arrayMap.put(str, new PathClassLoader(c(str), context.getClassLoader()));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ClassLoader classLoader = (ClassLoader) arrayMap.get(str);
                if (classLoader != null) {
                    if (!classLoader.equals(createContextForSplit.getClassLoader())) {
                        Context context2 = createContextForSplit;
                        while (context2 instanceof ContextWrapper) {
                            context2 = ((ContextWrapper) context2).getBaseContext();
                        }
                        Field declaredField = context2.getClass().getDeclaredField("mClassLoader");
                        declaredField.setAccessible(true);
                        declaredField.set(context2, classLoader);
                    }
                } else {
                    arrayMap.put(str, createContextForSplit.getClassLoader());
                }
                z2 = z;
            }
            AbstractC1663pK.c("Android.IsolatedSplits.ClassLoaderReplaced." + str, z2);
            return createContextForSplit;
        } catch (Throwable th2) {
            try {
                c.close();
            } catch (Throwable unused) {
            }
            throw th2;
        }
    }

    public static String b(String str, String str2) {
        String c = c(str2);
        if (c == null) {
            return null;
        }
        ApplicationInfo applicationInfo = AbstractC0721ah.a.getApplicationInfo();
        return c + "!/lib/" + ((String) applicationInfo.getClass().getField("primaryCpuAbi").get(applicationInfo)) + "/" + System.mapLibraryName(str);
    }

    public static String c(String str) {
        int binarySearch;
        ApplicationInfo applicationInfo = AbstractC0721ah.a.getApplicationInfo();
        String[] strArr = applicationInfo.splitNames;
        if (strArr == null || (binarySearch = Arrays.binarySearch(strArr, str)) < 0) {
            return null;
        }
        return applicationInfo.splitSourceDirs[binarySearch];
    }

    public static String getNativeLibraryPath(String str, String str2) {
        C1670pR c = C1670pR.c();
        try {
            String findLibrary = ((BaseDexClassLoader) BundleUtils.class.getClassLoader()).findLibrary(str);
            if (findLibrary != null) {
                c.close();
                return findLibrary;
            }
            ClassLoader classLoader = AbstractC0721ah.a.getClassLoader();
            if (classLoader instanceof BaseDexClassLoader) {
                findLibrary = ((BaseDexClassLoader) classLoader).findLibrary(str);
            } else if (classLoader instanceof v10) {
                findLibrary = ((v10) classLoader).findLibrary(str);
            }
            if (findLibrary != null) {
                c.close();
                return findLibrary;
            }
            String b2 = b(str, str2);
            c.close();
            return b2;
        } catch (Throwable th) {
            try {
                c.close();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }

    public static boolean isBundle() {
        boolean z;
        if (b == null) {
            String[] strArr = AbstractC0721ah.a.getApplicationInfo().splitNames;
            if (strArr != null && strArr.length > 0) {
                z = true;
            } else {
                z = false;
            }
            b = Boolean.valueOf(z);
        }
        return b.booleanValue();
    }
}
