package com.bytedance.android.livesdk.rank.model.vip;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.rank.model.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VipRankListResult {

    @SerializedName("self_info")
    public i currentUserInfo;

    @SerializedName("background_image")
    public ImageModel emptyBackground;

    @SerializedName("ranks")
    public List<i> items;

    @SerializedName("privilege_intros")
    public List<VipRankPrivilege> privileges;

    public List<i> getItems() {
        return this.items;
    }

    public void setItems(List<i> list) {
        this.items = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public i getCurrentUserInfo() {
        return this.currentUserInfo;
    }

    public void setCurrentUserInfo(i iVar) {
        this.currentUserInfo = iVar;
    }

    public List<VipRankPrivilege> getPrivileges() {
        return this.privileges;
    }

    public void setPrivileges(List<VipRankPrivilege> list) {
        this.privileges = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public ImageModel getEmptyBackground() {
        return this.emptyBackground;
    }

    public void setEmptyBackground(ImageModel imageModel) {
        this.emptyBackground = imageModel;
    }
}
