package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class NobleLevelInfo {

    @SerializedName("expire_time")
    public long expireTime;

    @SerializedName("noble_background")
    ImageModel nobleBackground;

    @SerializedName("noble_background_color")
    public List<String> nobleBackgroundColor;

    @SerializedName("noble_big_icon")
    ImageModel nobleBigIcon;

    @SerializedName("noble_boarder")
    public ImageModel nobleBoarder;

    @SerializedName("noble_icon")
    ImageModel nobleIcon;

    @SerializedName("noble_icon_with_back")
    ImageModel nobleIconWithBack;

    @SerializedName("noble_level")
    long nobleLevel;

    @SerializedName("noble_name")
    String nobleName;

    public ImageModel getNobleBackground() {
        return this.nobleBackground;
    }

    public void setNobleBackground(ImageModel imageModel) {
        this.nobleBackground = imageModel;
    }

    public long getNobleLevel() {
        return this.nobleLevel;
    }

    public void setNobleLevel(long j) {
        this.nobleLevel = j;
    }

    public ImageModel getNobleIcon() {
        return this.nobleIcon;
    }

    public void setNobleIcon(ImageModel imageModel) {
        this.nobleIcon = imageModel;
    }

    public String getNobleName() {
        return this.nobleName;
    }

    public void setNobleName(String str) {
        this.nobleName = str;
    }

    public ImageModel getNobleBigIcon() {
        return this.nobleBigIcon;
    }

    public void setNobleBigIcon(ImageModel imageModel) {
        this.nobleBigIcon = imageModel;
    }

    public ImageModel getNobleIconWithBack() {
        return this.nobleIconWithBack;
    }

    public void setNobleIconWithBack(ImageModel imageModel) {
        this.nobleIconWithBack = imageModel;
    }

    public long getExpireTime() {
        return this.expireTime;
    }

    public void setExpireTime(long j) {
        this.expireTime = j;
    }

    public ImageModel getNobleBoarder() {
        return this.nobleBoarder;
    }

    public void setNobleBoarder(ImageModel imageModel) {
        this.nobleBoarder = imageModel;
    }

    public List<String> getNobleBackgroundColor() {
        return this.nobleBackgroundColor;
    }

    public void setNobleBackgroundColor(List<String> list) {
        this.nobleBackgroundColor = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }
}
