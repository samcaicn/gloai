package com.android.internal.os;

import android.os.SystemProperties;
import android.util.Log;
import com.oplus.cust.OplusCfgFilePolicy;
import java.io.File;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PowerProfileExtImpl implements IPowerProfileExt {
    private static final String ATTR_NAME = "name";
    private static final String CONFIG_FILE = "power_profile.xml";
    private static final String FILE_DIR = "/etc/power_profile/";
    static final String TAG = "PowerProfile";
    private static final String TAG_ARRAY = "array";
    private static final String TAG_ARRAYITEM = "value";
    private static final String TAG_DEVICE = "device";
    private static final String TAG_ITEM = "item";
    private static volatile PowerProfileExtImpl sInstance = null;
    private PowerProfile mPowerProfile;
    private String mStrProjectVersion = SystemProperties.get("ro.product.prjversion");
    private String mProjectPowerProfile = null;

    private PowerProfileExtImpl() {
    }

    public static PowerProfileExtImpl getInstance(Object base) {
        if (sInstance == null) {
            synchronized (PowerProfileExtImpl.class) {
                if (sInstance == null) {
                    sInstance = new PowerProfileExtImpl();
                }
            }
        }
        return sInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean readPowerValuesFromXml(java.util.HashMap<java.lang.String, java.lang.Double[]> r19, java.util.HashMap<java.lang.String, java.lang.Double> r20) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.os.PowerProfileExtImpl.readPowerValuesFromXml(java.util.HashMap, java.util.HashMap):boolean");
    }

    private static String getLocalConfigListFilePath(String file, String fileDir) {
        File productListFile = OplusCfgFilePolicy.getCfgTopPriorityFile(file, fileDir, -1);
        if (productListFile == null) {
            return "";
        }
        try {
            String aProductListFilePath = productListFile.getCanonicalPath();
            return aProductListFilePath;
        } catch (IOException e) {
            Log.e(TAG, "getCanonicalPath IOException!");
            return "";
        }
    }
}
