package com.faceunity.fulivedemo.entity;

import com.example.faceunitytest.R;
import com.faceunity.entity.Filter;
import com.faceunity.fulivedemo.utils.DecimalUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class BeautyParameterModel {
    public static final String BEAUTY_CONFIG_KEY = "beauty_config";
    public static final float DEFAULT_FILTER_LEVEL = 0.4f;
    public static final Map<Integer, Float> FACE_SHAPE_DEFAULT_PARAMS;
    public static final Map<Integer, Float> FACE_SKIN_DEFAULT_PARAMS;
    public static final float HAIR_COLOR_INTENSITY = 0.6f;
    public static final String STR_FILTER_LEVEL = "FilterLevel_";
    public static final String TAG = "BeautyParameterModel";
    public static float sBlurLevel;
    public static float sCheekNarrow;
    public static float sCheekSmall;
    public static float sCheekThinning;
    public static float sCheekV;
    public static float sColorLevel;
    public static float sEyeBright;
    public static float sEyeEnlarging;
    public static float[] sHairLevel;
    public static float sIntensityChin;
    public static float sIntensityForehead;
    public static float sIntensityMouth;
    public static float sIntensityNose;
    public static float sMicroCanthus;
    public static float sMicroEyeRotate;
    public static float sMicroEyeSpace;
    public static float sMicroLongNose;
    public static float sMicroNasolabialFolds;
    public static float sMicroPhiltrum;
    public static float sMicroPouch;
    public static float sMicroSmile;
    public static float sRedLevel;
    public static float sSharpen;
    public static float sToothWhiten;
    public static Map<String, Float> sFilterLevel = new HashMap(16);
    public static Filter sFilter = FilterEnum.origin.create();
    public static Map<Integer, Float> sLightMakeupCombinationLevels = new HashMap(16);

    static {
        float[] fArr = new float[14];
        sHairLevel = fArr;
        Arrays.fill(fArr, 0.6f);
        HashMap hashMap = new HashMap(16);
        FACE_SKIN_DEFAULT_PARAMS = hashMap;
        sColorLevel = 0.6f;
        sBlurLevel = 0.7f;
        sRedLevel = 0.5f;
        sSharpen = 0.0f;
        sEyeBright = 0.0f;
        sToothWhiten = 0.5f;
        sMicroPouch = 0.5f;
        sMicroNasolabialFolds = 0.3f;
        HashMap hashMap2 = new HashMap(16);
        FACE_SHAPE_DEFAULT_PARAMS = hashMap2;
        sCheekThinning = 0.5f;
        sCheekV = 0.5f;
        sCheekNarrow = 0.0f;
        sCheekSmall = 0.0f;
        sEyeEnlarging = 0.4f;
        sIntensityChin = 0.3f;
        sIntensityForehead = 0.3f;
        sIntensityNose = 0.5f;
        sIntensityMouth = 0.4f;
        sMicroCanthus = 0.0f;
        sMicroEyeSpace = 0.5f;
        sMicroEyeRotate = 0.5f;
        sMicroLongNose = 0.5f;
        sMicroPhiltrum = 0.5f;
        sMicroSmile = 0.0f;
        hashMap2.put(Integer.valueOf(R.id.beauty_box_cheek_thinning), Float.valueOf(sCheekThinning));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_cheek_narrow), Float.valueOf(sCheekNarrow));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_cheek_small), Float.valueOf(sCheekSmall));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_cheek_v), Float.valueOf(sCheekV));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_eye_enlarge), Float.valueOf(sEyeEnlarging));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_intensity_chin), Float.valueOf(sIntensityChin));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_intensity_forehead), Float.valueOf(sIntensityForehead));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_intensity_nose), Float.valueOf(sIntensityNose));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_intensity_mouth), Float.valueOf(sIntensityMouth));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_canthus), Float.valueOf(sMicroCanthus));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_eye_space), Float.valueOf(sMicroEyeSpace));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_eye_rotate), Float.valueOf(sMicroEyeRotate));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_long_nose), Float.valueOf(sMicroLongNose));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_philtrum), Float.valueOf(sMicroPhiltrum));
        hashMap2.put(Integer.valueOf(R.id.beauty_box_smile), Float.valueOf(sMicroSmile));
        hashMap.put(Integer.valueOf(R.id.beauty_box_blur_level), Float.valueOf(sBlurLevel));
        hashMap.put(Integer.valueOf(R.id.beauty_box_color_level), Float.valueOf(sColorLevel));
        hashMap.put(Integer.valueOf(R.id.beauty_box_red_level), Float.valueOf(sRedLevel));
        hashMap.put(Integer.valueOf(R.id.beauty_box_sharpen), Float.valueOf(sSharpen));
        hashMap.put(Integer.valueOf(R.id.beauty_box_pouch), Float.valueOf(sMicroPouch));
        hashMap.put(Integer.valueOf(R.id.beauty_box_nasolabial), Float.valueOf(sMicroNasolabialFolds));
        hashMap.put(Integer.valueOf(R.id.beauty_box_eye_bright), Float.valueOf(sEyeBright));
        hashMap.put(Integer.valueOf(R.id.beauty_box_tooth_whiten), Float.valueOf(sToothWhiten));
    }

    public static boolean checkIfFaceShapeChanged() {
        float f2 = sCheekNarrow;
        Map<Integer, Float> map = FACE_SHAPE_DEFAULT_PARAMS;
        return (Float.compare(f2, map.get(Integer.valueOf(R.id.beauty_box_cheek_narrow)).floatValue()) == 0 && Float.compare(sCheekSmall, map.get(Integer.valueOf(R.id.beauty_box_cheek_small)).floatValue()) == 0 && Float.compare(sCheekV, map.get(Integer.valueOf(R.id.beauty_box_cheek_v)).floatValue()) == 0 && Float.compare(sCheekThinning, map.get(Integer.valueOf(R.id.beauty_box_cheek_thinning)).floatValue()) == 0 && Float.compare(sEyeEnlarging, map.get(Integer.valueOf(R.id.beauty_box_eye_enlarge)).floatValue()) == 0 && Float.compare(sIntensityNose, map.get(Integer.valueOf(R.id.beauty_box_intensity_nose)).floatValue()) == 0 && Float.compare(sIntensityChin, map.get(Integer.valueOf(R.id.beauty_box_intensity_chin)).floatValue()) == 0 && Float.compare(sIntensityMouth, map.get(Integer.valueOf(R.id.beauty_box_intensity_mouth)).floatValue()) == 0 && Float.compare(sIntensityForehead, map.get(Integer.valueOf(R.id.beauty_box_intensity_forehead)).floatValue()) == 0 && Float.compare(sMicroCanthus, map.get(Integer.valueOf(R.id.beauty_box_canthus)).floatValue()) == 0 && Float.compare(sMicroEyeSpace, map.get(Integer.valueOf(R.id.beauty_box_eye_space)).floatValue()) == 0 && Float.compare(sMicroEyeRotate, map.get(Integer.valueOf(R.id.beauty_box_eye_rotate)).floatValue()) == 0 && Float.compare(sMicroLongNose, map.get(Integer.valueOf(R.id.beauty_box_long_nose)).floatValue()) == 0 && Float.compare(sMicroPhiltrum, map.get(Integer.valueOf(R.id.beauty_box_philtrum)).floatValue()) == 0 && Float.compare(sMicroSmile, map.get(Integer.valueOf(R.id.beauty_box_smile)).floatValue()) == 0) ? false : true;
    }

    public static boolean checkIfFaceSkinChanged() {
        float f2 = sColorLevel;
        Map<Integer, Float> map = FACE_SKIN_DEFAULT_PARAMS;
        return (Float.compare(f2, map.get(Integer.valueOf(R.id.beauty_box_color_level)).floatValue()) == 0 && Float.compare(sRedLevel, map.get(Integer.valueOf(R.id.beauty_box_red_level)).floatValue()) == 0 && Float.compare(sSharpen, map.get(Integer.valueOf(R.id.beauty_box_sharpen)).floatValue()) == 0 && Float.compare(sMicroPouch, map.get(Integer.valueOf(R.id.beauty_box_pouch)).floatValue()) == 0 && Float.compare(sMicroNasolabialFolds, map.get(Integer.valueOf(R.id.beauty_box_nasolabial)).floatValue()) == 0 && Float.compare(sEyeBright, map.get(Integer.valueOf(R.id.beauty_box_eye_bright)).floatValue()) == 0 && Float.compare(sToothWhiten, map.get(Integer.valueOf(R.id.beauty_box_tooth_whiten)).floatValue()) == 0 && Float.compare(sBlurLevel, map.get(Integer.valueOf(R.id.beauty_box_blur_level)).floatValue()) == 0) ? false : true;
    }

    public static float getValue(int i) {
        if (i == R.id.beauty_box_blur_level) {
            return sBlurLevel;
        }
        if (i == R.id.beauty_box_color_level) {
            return sColorLevel;
        }
        if (i == R.id.beauty_box_red_level) {
            return sRedLevel;
        }
        if (i == R.id.beauty_box_sharpen) {
            return sSharpen;
        }
        if (i == R.id.beauty_box_pouch) {
            return sMicroPouch;
        }
        if (i == R.id.beauty_box_nasolabial) {
            return sMicroNasolabialFolds;
        }
        if (i == R.id.beauty_box_eye_bright) {
            return sEyeBright;
        }
        if (i == R.id.beauty_box_tooth_whiten) {
            return sToothWhiten;
        }
        if (i == R.id.beauty_box_eye_enlarge) {
            return sEyeEnlarging;
        }
        if (i == R.id.beauty_box_cheek_thinning) {
            return sCheekThinning;
        }
        if (i == R.id.beauty_box_cheek_narrow) {
            return sCheekNarrow;
        }
        if (i == R.id.beauty_box_cheek_v) {
            return sCheekV;
        }
        if (i == R.id.beauty_box_cheek_small) {
            return sCheekSmall;
        }
        if (i == R.id.beauty_box_intensity_chin) {
            return sIntensityChin;
        }
        if (i == R.id.beauty_box_intensity_forehead) {
            return sIntensityForehead;
        }
        if (i == R.id.beauty_box_intensity_nose) {
            return sIntensityNose;
        }
        if (i == R.id.beauty_box_intensity_mouth) {
            return sIntensityMouth;
        }
        if (i == R.id.beauty_box_smile) {
            return sMicroSmile;
        }
        if (i == R.id.beauty_box_canthus) {
            return sMicroCanthus;
        }
        if (i == R.id.beauty_box_philtrum) {
            return sMicroPhiltrum;
        }
        if (i == R.id.beauty_box_long_nose) {
            return sMicroLongNose;
        }
        if (i == R.id.beauty_box_eye_space) {
            return sMicroEyeSpace;
        }
        if (i == R.id.beauty_box_eye_rotate) {
            return sMicroEyeRotate;
        }
        return 0.0f;
    }

    public static boolean isOpen(int i) {
        if (i == R.id.beauty_box_blur_level) {
            return sBlurLevel > 0.0f;
        }
        if (i == R.id.beauty_box_color_level) {
            return sColorLevel > 0.0f;
        }
        if (i == R.id.beauty_box_red_level) {
            return sRedLevel > 0.0f;
        }
        if (i == R.id.beauty_box_sharpen) {
            return sSharpen > 0.0f;
        }
        if (i == R.id.beauty_box_pouch) {
            return sMicroPouch > 0.0f;
        }
        if (i == R.id.beauty_box_nasolabial) {
            return sMicroNasolabialFolds > 0.0f;
        }
        if (i == R.id.beauty_box_eye_bright) {
            return sEyeBright > 0.0f;
        }
        if (i == R.id.beauty_box_tooth_whiten) {
            return sToothWhiten != 0.0f;
        }
        if (i == R.id.beauty_box_eye_enlarge) {
            return sEyeEnlarging > 0.0f;
        }
        if (i == R.id.beauty_box_cheek_thinning) {
            return sCheekThinning > 0.0f;
        }
        if (i == R.id.beauty_box_cheek_narrow) {
            return sCheekNarrow > 0.0f;
        }
        if (i == R.id.beauty_box_cheek_v) {
            return sCheekV > 0.0f;
        }
        if (i == R.id.beauty_box_cheek_small) {
            return sCheekSmall > 0.0f;
        }
        if (i == R.id.beauty_box_intensity_chin) {
            return !DecimalUtils.floatEquals(sIntensityChin, 0.5f);
        }
        if (i == R.id.beauty_box_intensity_forehead) {
            return !DecimalUtils.floatEquals(sIntensityForehead, 0.5f);
        }
        if (i == R.id.beauty_box_intensity_nose) {
            return sIntensityNose > 0.0f;
        }
        if (i == R.id.beauty_box_intensity_mouth) {
            return !DecimalUtils.floatEquals(sIntensityMouth, 0.5f);
        }
        if (i == R.id.beauty_box_smile) {
            return sMicroSmile > 0.0f;
        }
        if (i == R.id.beauty_box_canthus) {
            return sMicroCanthus > 0.0f;
        }
        if (i == R.id.beauty_box_philtrum) {
            return !DecimalUtils.floatEquals(sMicroPhiltrum, 0.5f);
        }
        if (i == R.id.beauty_box_long_nose) {
            return !DecimalUtils.floatEquals(sMicroLongNose, 0.5f);
        }
        if (i == R.id.beauty_box_eye_space) {
            return !DecimalUtils.floatEquals(sMicroEyeSpace, 0.5f);
        }
        if (i == R.id.beauty_box_eye_rotate) {
            return !DecimalUtils.floatEquals(sMicroEyeRotate, 0.5f);
        }
        return true;
    }

    public static void recoverFaceShapeToDefValue() {
        Map<Integer, Float> map = FACE_SHAPE_DEFAULT_PARAMS;
        sCheekNarrow = map.get(Integer.valueOf(R.id.beauty_box_cheek_narrow)).floatValue();
        sCheekSmall = map.get(Integer.valueOf(R.id.beauty_box_cheek_small)).floatValue();
        sCheekV = map.get(Integer.valueOf(R.id.beauty_box_cheek_v)).floatValue();
        sCheekThinning = map.get(Integer.valueOf(R.id.beauty_box_cheek_thinning)).floatValue();
        sEyeEnlarging = map.get(Integer.valueOf(R.id.beauty_box_eye_enlarge)).floatValue();
        sIntensityNose = map.get(Integer.valueOf(R.id.beauty_box_intensity_nose)).floatValue();
        sIntensityMouth = map.get(Integer.valueOf(R.id.beauty_box_intensity_mouth)).floatValue();
        sIntensityForehead = map.get(Integer.valueOf(R.id.beauty_box_intensity_forehead)).floatValue();
        sIntensityChin = map.get(Integer.valueOf(R.id.beauty_box_intensity_chin)).floatValue();
        sMicroCanthus = map.get(Integer.valueOf(R.id.beauty_box_canthus)).floatValue();
        sMicroEyeSpace = map.get(Integer.valueOf(R.id.beauty_box_eye_space)).floatValue();
        sMicroEyeRotate = map.get(Integer.valueOf(R.id.beauty_box_eye_rotate)).floatValue();
        sMicroLongNose = map.get(Integer.valueOf(R.id.beauty_box_long_nose)).floatValue();
        sMicroPhiltrum = map.get(Integer.valueOf(R.id.beauty_box_philtrum)).floatValue();
        sMicroSmile = map.get(Integer.valueOf(R.id.beauty_box_smile)).floatValue();
    }

    public static void recoverFaceSkinToDefValue() {
        Map<Integer, Float> map = FACE_SKIN_DEFAULT_PARAMS;
        sBlurLevel = map.get(Integer.valueOf(R.id.beauty_box_blur_level)).floatValue();
        sColorLevel = map.get(Integer.valueOf(R.id.beauty_box_color_level)).floatValue();
        sRedLevel = map.get(Integer.valueOf(R.id.beauty_box_red_level)).floatValue();
        sSharpen = map.get(Integer.valueOf(R.id.beauty_box_sharpen)).floatValue();
        sMicroPouch = map.get(Integer.valueOf(R.id.beauty_box_pouch)).floatValue();
        sMicroNasolabialFolds = map.get(Integer.valueOf(R.id.beauty_box_nasolabial)).floatValue();
        sEyeBright = map.get(Integer.valueOf(R.id.beauty_box_eye_bright)).floatValue();
        sToothWhiten = map.get(Integer.valueOf(R.id.beauty_box_tooth_whiten)).floatValue();
    }

    public static void setValue(int i, float f2) {
        if (i == R.id.beauty_box_blur_level) {
            sBlurLevel = f2;
            return;
        }
        if (i == R.id.beauty_box_color_level) {
            sColorLevel = f2;
            return;
        }
        if (i == R.id.beauty_box_red_level) {
            sRedLevel = f2;
            return;
        }
        if (i == R.id.beauty_box_sharpen) {
            sSharpen = f2;
            return;
        }
        if (i == R.id.beauty_box_pouch) {
            sMicroPouch = f2;
            return;
        }
        if (i == R.id.beauty_box_nasolabial) {
            sMicroNasolabialFolds = f2;
            return;
        }
        if (i == R.id.beauty_box_eye_bright) {
            sEyeBright = f2;
            return;
        }
        if (i == R.id.beauty_box_tooth_whiten) {
            sToothWhiten = f2;
            return;
        }
        if (i == R.id.beauty_box_eye_enlarge) {
            sEyeEnlarging = f2;
            return;
        }
        if (i == R.id.beauty_box_cheek_thinning) {
            sCheekThinning = f2;
            return;
        }
        if (i == R.id.beauty_box_cheek_v) {
            sCheekV = f2;
            return;
        }
        if (i == R.id.beauty_box_cheek_narrow) {
            sCheekNarrow = f2;
            return;
        }
        if (i == R.id.beauty_box_cheek_small) {
            sCheekSmall = f2;
            return;
        }
        if (i == R.id.beauty_box_intensity_chin) {
            sIntensityChin = f2;
            return;
        }
        if (i == R.id.beauty_box_intensity_forehead) {
            sIntensityForehead = f2;
            return;
        }
        if (i == R.id.beauty_box_intensity_nose) {
            sIntensityNose = f2;
            return;
        }
        if (i == R.id.beauty_box_intensity_mouth) {
            sIntensityMouth = f2;
            return;
        }
        if (i == R.id.beauty_box_smile) {
            sMicroSmile = f2;
            return;
        }
        if (i == R.id.beauty_box_canthus) {
            sMicroCanthus = f2;
            return;
        }
        if (i == R.id.beauty_box_philtrum) {
            sMicroPhiltrum = f2;
            return;
        }
        if (i == R.id.beauty_box_long_nose) {
            sMicroLongNose = f2;
        } else if (i == R.id.beauty_box_eye_space) {
            sMicroEyeSpace = f2;
        } else if (i == R.id.beauty_box_eye_rotate) {
            sMicroEyeRotate = f2;
        }
    }
}
