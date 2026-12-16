package android.icu.impl;

import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.MissingResourceException;
import java.util.logging.Logger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class ICUData {
    public static final String ICU_BASE_NAME = "android/icu/impl/data/icudt75b";
    public static final String ICU_BRKITR_BASE_NAME = "android/icu/impl/data/icudt75b/brkitr";
    public static final String ICU_BRKITR_NAME = "brkitr";
    public static final String ICU_BUNDLE = "data/icudt75b";
    public static final String ICU_COLLATION_BASE_NAME = "android/icu/impl/data/icudt75b/coll";
    public static final String ICU_CURR_BASE_NAME = "android/icu/impl/data/icudt75b/curr";
    static final String ICU_DATA_PATH = "android/icu/impl/";
    public static final String ICU_LANG_BASE_NAME = "android/icu/impl/data/icudt75b/lang";
    public static final String ICU_RBNF_BASE_NAME = "android/icu/impl/data/icudt75b/rbnf";
    public static final String ICU_REGION_BASE_NAME = "android/icu/impl/data/icudt75b/region";
    public static final String ICU_TRANSLIT_BASE_NAME = "android/icu/impl/data/icudt75b/translit";
    public static final String ICU_UNIT_BASE_NAME = "android/icu/impl/data/icudt75b/unit";
    public static final String ICU_ZONE_BASE_NAME = "android/icu/impl/data/icudt75b/zone";
    static final String PACKAGE_NAME = "icudt75b";
    private static final boolean logBinaryDataFromInputStream = false;
    private static final Logger logger = null;

    public static boolean exists(final String resourceName) {
        URL i;
        if (System.getSecurityManager() != null) {
            i = (URL) AccessController.doPrivileged(new PrivilegedAction<URL>() { // from class: android.icu.impl.ICUData.1
                @Override // java.security.PrivilegedAction
                public URL run() {
                    return ICUData.class.getResource(resourceName);
                }
            });
        } else {
            i = ICUData.class.getResource(resourceName);
        }
        return i != null;
    }

    private static InputStream getStream(final Class<?> root, final String resourceName, boolean required) {
        InputStream i;
        if (System.getSecurityManager() != null) {
            i = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() { // from class: android.icu.impl.ICUData.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedAction
                public InputStream run() {
                    return root.getResourceAsStream(resourceName);
                }
            });
        } else {
            i = root.getResourceAsStream(resourceName);
        }
        if (i == null && required) {
            throw new MissingResourceException("could not locate data " + resourceName, root.getPackage().getName(), resourceName);
        }
        checkStreamForBinaryData(i, resourceName);
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static InputStream getStream(final ClassLoader loader, final String resourceName, boolean required) {
        InputStream i;
        if (System.getSecurityManager() != null) {
            i = (InputStream) AccessController.doPrivileged(new PrivilegedAction<InputStream>() { // from class: android.icu.impl.ICUData.3
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.security.PrivilegedAction
                public InputStream run() {
                    return loader.getResourceAsStream(resourceName);
                }
            });
        } else {
            i = loader.getResourceAsStream(resourceName);
        }
        if (i == null && required) {
            throw new MissingResourceException("could not locate data", loader.toString(), resourceName);
        }
        checkStreamForBinaryData(i, resourceName);
        return i;
    }

    private static void checkStreamForBinaryData(InputStream is, String resourceName) {
    }

    public static InputStream getStream(ClassLoader loader, String resourceName) {
        return getStream(loader, resourceName, false);
    }

    public static InputStream getRequiredStream(ClassLoader loader, String resourceName) {
        return getStream(loader, resourceName, true);
    }

    public static InputStream getStream(String resourceName) {
        return getStream((Class<?>) ICUData.class, resourceName, false);
    }

    public static InputStream getRequiredStream(String resourceName) {
        return getStream((Class<?>) ICUData.class, resourceName, true);
    }

    public static InputStream getStream(Class<?> root, String resourceName) {
        return getStream(root, resourceName, false);
    }

    public static InputStream getRequiredStream(Class<?> root, String resourceName) {
        return getStream(root, resourceName, true);
    }
}
