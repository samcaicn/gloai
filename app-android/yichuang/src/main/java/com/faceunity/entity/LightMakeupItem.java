package com.faceunity.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class LightMakeupItem {
    public static final int FACE_MAKEUP_TYPE_BLUSHER = 1;
    public static final int FACE_MAKEUP_TYPE_EYEBROW = 2;
    public static final int FACE_MAKEUP_TYPE_EYELASH = 5;
    public static final int FACE_MAKEUP_TYPE_EYE_LINER = 4;
    public static final int FACE_MAKEUP_TYPE_EYE_PUPIL = 6;
    public static final int FACE_MAKEUP_TYPE_EYE_SHADOW = 3;
    public static final int FACE_MAKEUP_TYPE_LIPSTICK = 0;
    public static final int FACE_MAKEUP_TYPE_NONE = -1;
    private float defaultLevel;
    private int iconId;
    private float level;
    private String name;
    private int nameId;
    private String path;
    private int type;

    public LightMakeupItem(String str, String str2, int i, int i2, int i3, float f2) {
        this(str, str2, i, i2, i3, f2, f2);
    }

    public LightMakeupItem cloneSelf() {
        return new LightMakeupItem(this.name, this.path, this.type, this.nameId, this.iconId, this.level);
    }

    public float getDefaultLevel() {
        return this.defaultLevel;
    }

    public int getIconId() {
        return this.iconId;
    }

    public float getLevel() {
        return this.level;
    }

    public String getName() {
        return this.name;
    }

    public int getNameId() {
        return this.nameId;
    }

    public String getPath() {
        return this.path;
    }

    public int getType() {
        return this.type;
    }

    public void setDefaultLevel(float f2) {
        this.defaultLevel = f2;
    }

    public void setIconId(int i) {
        this.iconId = i;
    }

    public void setLevel(float f2) {
        this.level = f2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNameId(int i) {
        this.nameId = i;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "LightMakeupItem{name='" + this.name + "', path='" + this.path + "', type=" + this.type + ", iconId=" + this.iconId + ", nameId=" + this.nameId + ", level=" + this.level + ", defaultLevel=" + this.defaultLevel + '}';
    }

    public LightMakeupItem(String str, String str2, int i, int i2, int i3, float f2, float f3) {
        this.name = str;
        this.path = str2;
        this.type = i;
        this.nameId = i2;
        this.iconId = i3;
        this.level = f2;
        this.defaultLevel = f3;
    }
}
