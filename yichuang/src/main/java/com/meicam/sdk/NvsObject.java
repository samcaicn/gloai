package com.meicam.sdk;

import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsObject {
    public static final String TEMPLATE_KEY_BEST_SEEK_TIME = "MSTemplate-BestSeekTime";
    public static final String TEMPLATE_KEY_CLIP_RAW_HEIGHT = "MSTemplate-ClipRawHeight";
    public static final String TEMPLATE_KEY_CLIP_RAW_WIDTH = "MSTemplate-ClipRawWidth";
    public static final String TEMPLATE_KEY_CURVE_SPEED_TYPE = "MSTemplate-CurveSpeedType";
    public static final String TEMPLATE_KEY_FOOTAGE_CAN_REPLACE = "MSTemplate-FootageCanReplace";
    public static final String TEMPLATE_KEY_FOOTAGE_ID = "MSTemplate-FootageId";
    public static final String TEMPLATE_KEY_FOOTAGE_M3U8_NAME = "MSTemplate-FootageM3U8Name";
    public static final String TEMPLATE_KEY_FOOTAGE_NAME = "MSTemplate-FootageName";
    public static final String TEMPLATE_KEY_FOOTAGE_NEED_REVERSE = "MSTemplate-FootageNeedReverse";
    public static final String TEMPLATE_KEY_FOOTAGE_TAGS = "MSTemplate-FootageTags";
    public static final String TEMPLATE_KEY_FOOTAGE_TYPE = "MSTemplate-FootageType";
    public static final String TEMPLATE_KEY_FX_GROUP = "MSTemplate-FxGroup";
    public static final String TEMPLATE_KEY_MASK_TYPE = "MSTemplate-MaskType";
    public static final String TEMPLATE_KEY_REPLACE_ID = "MSTemplate-ReplaceId";
    public static final String TEMPLATE_KEY_TRANS_TYPE_CUT = "MSTemplate-TransType-Cut";
    public static final String TEMPLATE_KEY_VOLUME_TYPE = "MSTemplate-VolumeType";
    public static final String TEMPLATE_VALUE_CURVE_SPEED_TYPE_BULLET = "MSTemplate-CurveSpeedType-bullet";
    public static final String TEMPLATE_VALUE_CURVE_SPEED_TYPE_CUSTOM = "MSTemplate-CurveSpeedType-Custom";
    public static final String TEMPLATE_VALUE_CURVE_SPEED_TYPE_HERO = "MSTemplate-CurveSpeedType-Hero";
    public static final String TEMPLATE_VALUE_CURVE_SPEED_TYPE_IN = "MSTemplate-CurveSpeedType-In";
    public static final String TEMPLATE_VALUE_CURVE_SPEED_TYPE_MONTAGE = "MSTemplate-CurveSpeedType-Montage";
    public static final String TEMPLATE_VALUE_CURVE_SPEED_TYPE_OUT = "MSTemplate-CurveSpeedType-Out";
    public static final String TEMPLATE_VALUE_CURVE_SPEED_TYPE_PLUS = "MSTemplate-CurveSpeedType-Plus";
    public static final String TEMPLATE_VALUE_MASK_TYPE_CIRCLE = "MSTemplate-MaskType-Circle";
    public static final String TEMPLATE_VALUE_MASK_TYPE_HEART = "MSTemplate-MaskType-Heart";
    public static final String TEMPLATE_VALUE_MASK_TYPE_LINE = "MSTemplate-MaskType-Line";
    public static final String TEMPLATE_VALUE_MASK_TYPE_MIRROR = "MSTemplate-MaskType-Mirror";
    public static final String TEMPLATE_VALUE_MASK_TYPE_RECT = "MSTemplate-MaskType-Rect";
    public static final String TEMPLATE_VALUE_MASK_TYPE_STAR = "MSTemplate-MaskType-Star";
    public long m_internalObject = 0;
    private HashMap<String, Object> m_attachmentMap = new HashMap<>();

    private native String nativeGetTemplateAttachment(long j2, String str);

    private native void nativeSetTemplateAttachment(long j2, String str, String str2);

    public Object getAttachment(String str) {
        return this.m_attachmentMap.get(str);
    }

    public long getInternalObject() {
        return this.m_internalObject;
    }

    public String getTemplateAttachment(String str) {
        return nativeGetTemplateAttachment(this.m_internalObject, str);
    }

    public void setAttachment(String str, Object obj) {
        this.m_attachmentMap.put(str, obj);
    }

    public void setInternalObject(long j2) {
        this.m_internalObject = j2;
    }

    public void setTemplateAttachment(String str, String str2) {
        nativeSetTemplateAttachment(this.m_internalObject, str, str2);
    }
}
