package com.oplus.content;

import android.text.TextUtils;
import android.util.Log;
import com.oplus.annotation.OplusFeature;
import com.oplus.annotation.OplusFeaturePermission;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusFeatureHelper {
    private static final String TAG = "OplusFeatureHelper";

    private OplusFeatureHelper() {
    }

    public static void loadFeatures(Class<?> featureClass, List<String> featuresList) {
        loadFeatures(featureClass, featuresList, null);
    }

    public static void loadFeatures(Class<?> featureClass, List<String> featuresList, Map<String, String> featurePermissions) {
        featuresList.clear();
        try {
            Field[] fields = featureClass.getDeclaredFields();
            for (Field field : fields) {
                boolean isAnnotation = field.isAnnotationPresent(OplusFeature.class);
                boolean isPermissionAnnotation = field.isAnnotationPresent(OplusFeaturePermission.class);
                if (isAnnotation) {
                    String featureName = (String) field.get(null);
                    OplusFeature annotation = (OplusFeature) field.getDeclaredAnnotation(OplusFeature.class);
                    String permission = null;
                    if (isPermissionAnnotation) {
                        OplusFeaturePermission annotationP = (OplusFeaturePermission) field.getDeclaredAnnotation(OplusFeaturePermission.class);
                        permission = annotationP.value();
                    }
                    if (annotation != null) {
                        featuresList.add(featureName);
                        if (featurePermissions != null && !TextUtils.isEmpty(permission)) {
                            featurePermissions.put(featureName, permission);
                        }
                    }
                }
            }
        } catch (IllegalAccessException e) {
            Log.e(TAG, "IllegalAccessException:");
        }
    }
}
