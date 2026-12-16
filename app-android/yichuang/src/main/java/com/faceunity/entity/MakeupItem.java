package com.faceunity.entity;

import android.graphics.drawable.Drawable;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class MakeupItem {
    public static final int FACE_MAKEUP_TYPE_BLUSHER = 2;
    public static final int FACE_MAKEUP_TYPE_EYEBROW = 3;
    public static final int FACE_MAKEUP_TYPE_EYELASH = 6;
    public static final int FACE_MAKEUP_TYPE_EYE_LINER = 5;
    public static final int FACE_MAKEUP_TYPE_EYE_PUPIL = 9;
    public static final int FACE_MAKEUP_TYPE_EYE_SHADOW = 4;
    public static final int FACE_MAKEUP_TYPE_FOUNDATION = 0;
    public static final int FACE_MAKEUP_TYPE_HIGHLIGHT = 7;
    public static final int FACE_MAKEUP_TYPE_LIPSTICK = 1;
    public static final int FACE_MAKEUP_TYPE_SHADOW = 8;
    private List<double[]> colorList;
    private String colorName;
    private Drawable iconDrawable;
    private String intensityName;
    private int nameId;
    private Map<String, Object> paramMap;
    private int type;

    public MakeupItem(int i, int i2, String str, String str2, List<double[]> list, Drawable drawable, Map<String, Object> map) {
        this.type = i;
        this.nameId = i2;
        this.intensityName = str;
        this.colorName = str2;
        this.colorList = list;
        this.iconDrawable = drawable;
        this.paramMap = map;
    }

    public List<double[]> getColorList() {
        return this.colorList;
    }

    public String getColorName() {
        return this.colorName;
    }

    public Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public String getIntensityName() {
        return this.intensityName;
    }

    public int getNameId() {
        return this.nameId;
    }

    public Map<String, Object> getParamMap() {
        return this.paramMap;
    }

    public int getType() {
        return this.type;
    }

    public void setColorList(List<double[]> list) {
        this.colorList = list;
    }

    public void setColorName(String str) {
        this.colorName = str;
    }

    public void setIconDrawable(Drawable drawable) {
        this.iconDrawable = drawable;
    }

    public void setIntensityName(String str) {
        this.intensityName = str;
    }

    public void setNameId(int i) {
        this.nameId = i;
    }

    public void setParamMap(Map<String, Object> map) {
        this.paramMap = map;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "MakeupItem{type=" + this.type + ", intensityName='" + this.intensityName + "', colorList=" + this.colorList + ", colorName='" + this.colorName + "', iconDrawable=" + this.iconDrawable + ", paramMap=" + this.paramMap + '}';
    }

    public MakeupItem(int i, int i2, String str, Drawable drawable, Map<String, Object> map) {
        this.type = i;
        this.nameId = i2;
        this.intensityName = str;
        this.iconDrawable = drawable;
        this.paramMap = map;
    }
}
