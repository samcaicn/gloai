package org.chromium.base;

import android.util.ArrayMap;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JNIUtils {
    public static ClassLoader a;

    public static ClassLoader getSplitClassLoader(String str) {
        ClassLoader classLoader;
        ClassLoader classLoader2;
        if (!str.isEmpty()) {
            boolean z = false;
            if (BundleUtils.isBundle() && BundleUtils.c(str) != null) {
                z = true;
            }
            Log.i("cr_JNIUtils", "Init JNI Classloader for " + str + ". isInstalled=" + z);
            if (z) {
                if (!BundleUtils.isBundle()) {
                    return BundleUtils.class.getClassLoader();
                }
                ArrayMap arrayMap = BundleUtils.a;
                synchronized (arrayMap) {
                    classLoader = (ClassLoader) arrayMap.get(str);
                }
                if (classLoader == null) {
                    BundleUtils.a(str);
                    synchronized (arrayMap) {
                        classLoader2 = (ClassLoader) arrayMap.get(str);
                    }
                    return classLoader2;
                }
                return classLoader;
            }
        }
        ClassLoader classLoader3 = a;
        if (classLoader3 != null) {
            return classLoader3;
        }
        return JNIUtils.class.getClassLoader();
    }
}
