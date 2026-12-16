package com.bytedance.android.livesdkapi.wallet;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DynamicCellData {

    @SerializedName("description")
    private String desc;

    @SerializedName("icon")
    private ImageModel icon;

    @SerializedName("id")
    private int id;

    @SerializedName("link")
    private String schema;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    private String title;

    @SerializedName("type")
    private String type;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getSchema() {
        return this.schema;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public ImageModel getIcon() {
        return this.icon;
    }

    public void setIcon(ImageModel imageModel) {
        this.icon = imageModel;
    }
}
