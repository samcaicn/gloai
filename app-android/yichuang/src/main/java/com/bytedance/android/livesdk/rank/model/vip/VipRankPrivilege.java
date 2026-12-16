package com.bytedance.android.livesdk.rank.model.vip;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VipRankPrivilege {

    @SerializedName(FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)
    public String description;

    @SerializedName("icon")
    public ImageModel privilegeIcon;

    public ImageModel getPrivilegeIcon() {
        return this.privilegeIcon;
    }

    public void setPrivilegeIcon(ImageModel imageModel) {
        this.privilegeIcon = imageModel;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }
}
