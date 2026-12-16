package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DoodleTemplate {

    @SerializedName("template_id")
    public long id;

    @SerializedName("image")
    public ImageModel image;
    public boolean selected;

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public ImageModel getImage() {
        return this.image;
    }

    public void setImage(ImageModel imageModel) {
        this.image = imageModel;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }
}
