package com.bytedance.android.livesdkapi.message;

import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextFormat {
    public static final int BOLD = 700;

    @SerializedName("color")
    String color;

    @SerializedName("font_size")
    int fontSize;

    @SerializedName("italic")
    boolean italic;

    @SerializedName("use_heigh_light_color")
    boolean useHeighLight;

    @SerializedName("use_remote_clor")
    boolean useRemoteColor;

    @SerializedName("weight")
    int weight;

    public boolean isUseHeighLight() {
        return this.useHeighLight;
    }

    public void setUseHeighLight(boolean z) {
        this.useHeighLight = z;
    }

    public boolean isUseRemoteColor() {
        return this.useRemoteColor;
    }

    public void setUseRemoteColor(boolean z) {
        this.useRemoteColor = z;
    }

    public String getColor() {
        return this.color;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public boolean isItalic() {
        return this.italic;
    }

    public void setItalic(boolean z) {
        this.italic = z;
    }

    public int getWeight() {
        return this.weight;
    }

    public void setWeight(int i) {
        this.weight = i;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public void setFontSize(int i) {
        this.fontSize = i;
    }
}
