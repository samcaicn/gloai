package com.oplus.crmodel;

import android.os.Build;
import android.os.SystemProperties;
import java.lang.reflect.Field;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ConfidentialRealModel {
    private static final String TAG = "CRmodel";
    private String mFactoryProductName = SystemProperties.get("ro.build.display.full_id");
    private String mMtkFactoryProductName = SystemProperties.get("ro.mediatek.version.release");

    public boolean ConfidentialRealModelOk(String cmPackageName) {
        boolean isConfVersion = "true".equals(SystemProperties.get("persist.version.confidential"));
        if (!isConfVersion || 0 == 0) {
            return false;
        }
        return true;
    }

    public void changeToRealModel() {
        String realModelName = null;
        if (this.mFactoryProductName != null && this.mFactoryProductName.length() != 0) {
            realModelName = this.mFactoryProductName.substring(0, this.mFactoryProductName.indexOf("_"));
        } else if (this.mMtkFactoryProductName != null && this.mMtkFactoryProductName.length() != 0) {
            realModelName = this.mMtkFactoryProductName.substring(0, this.mMtkFactoryProductName.indexOf("_"));
        }
        if (realModelName != null && realModelName.length() != 0) {
            try {
                Field field = Build.class.getField("MODEL");
                field.setAccessible(true);
                field.set(Build.class, realModelName);
            } catch (IllegalAccessException | NoSuchFieldException e) {
                e.printStackTrace();
            }
        }
    }
}
