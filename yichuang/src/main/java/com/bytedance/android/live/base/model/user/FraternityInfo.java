package com.bytedance.android.live.base.model.user;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FraternityInfo {

    @SerializedName("background")
    ImageModel background;

    @SerializedName("font_color")
    String fontColor;

    @SerializedName("level")
    long level;

    @SerializedName("name")
    String name;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public long getLevel() {
        return this.level;
    }

    public void setLevel(long j) {
        this.level = j;
    }

    public ImageModel getBackground() {
        return this.background;
    }

    public void setBackground(ImageModel imageModel) {
        this.background = imageModel;
    }

    public String getFontColor() {
        return this.fontColor;
    }

    public void setFontColor(String str) {
        this.fontColor = str;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.name) || this.level <= 0 || this.background == null) ? false : true;
    }
}
