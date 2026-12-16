package com.android.ttcjpaysdk.base.service.api;

import com.android.ttcjpaysdk.base.service.annotation.constants.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayDataKeepAPI {
    public static void autoWiredData(Object obj, Object obj2) {
        try {
            Class forName = ZeusTransformUtils.forName("com.android.ttcjpaysdk.base.service." + obj2.getClass().getSimpleName() + Constants.CJPAY_DATA_SUFFIX, "com.byted.broadcast.lite");
            forName.getDeclaredMethod("autoWiredData", Object.class, Object.class).invoke(forName, obj, obj2);
        } catch (Exception unused) {
        }
    }

    public static void restoreData(Object obj, Object obj2) {
        try {
            Class forName = ZeusTransformUtils.forName("com.android.ttcjpaysdk.base.service." + obj2.getClass().getSimpleName() + Constants.CJPAY_DATA_SUFFIX, "com.byted.broadcast.lite");
            forName.getDeclaredMethod("restoreData", Object.class, Object.class).invoke(forName, obj, obj2);
        } catch (Exception unused) {
        }
    }

    public static void saveData(Object obj, Object obj2) {
        try {
            Class forName = ZeusTransformUtils.forName("com.android.ttcjpaysdk.base.service." + obj2.getClass().getSimpleName() + Constants.CJPAY_DATA_SUFFIX, "com.byted.broadcast.lite");
            forName.getDeclaredMethod("saveData", Object.class, Object.class).invoke(forName, obj, obj2);
        } catch (Exception unused) {
        }
    }
}
