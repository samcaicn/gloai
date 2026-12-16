package android.icu.impl;

import android.icu.util.UResourceBundle;
import android.icu.util.VersionInfo;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class ICUDataVersion {
    private static final String U_ICU_DATA_KEY = "DataVersion";
    private static final String U_ICU_VERSION_BUNDLE = "icuver";

    public static VersionInfo getDataVersion() {
        try {
            UResourceBundle icudatares = UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, U_ICU_VERSION_BUNDLE, ICUResourceBundle.ICU_DATA_CLASS_LOADER);
            return VersionInfo.getInstance(icudatares.get(U_ICU_DATA_KEY).getString());
        } catch (MissingResourceException e) {
            return null;
        }
    }
}
