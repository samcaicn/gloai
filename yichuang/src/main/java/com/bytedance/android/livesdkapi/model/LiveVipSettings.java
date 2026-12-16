package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveVipSettings {

    @SerializedName("enabled")
    private boolean enable;

    @SerializedName("host_vip_page")
    private String hostVipPage;

    @SerializedName("rank_icons")
    private List<VipRankSettingItem> icons;

    @SerializedName("liveroom_vip_page")
    private String liveRoomVipPage;

    @SerializedName("rank_no_vip_tip")
    private String noVipTopImage;

    @SerializedName("remain_time_to_inactive")
    private int remainTimeToInactive = 3;

    @SerializedName("remain_to_active")
    private int protectiveTime = 7;

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }

    public String getHostVipPage() {
        return this.hostVipPage;
    }

    public void setHostVipPage(String str) {
        this.hostVipPage = str;
    }

    public String getLiveRoomVipPage() {
        return this.liveRoomVipPage;
    }

    public void setLiveRoomVipPage(String str) {
        this.liveRoomVipPage = str;
    }

    public int getRemainTimeToInactive() {
        return this.remainTimeToInactive;
    }

    public void setRemainTimeToInactive(int i) {
        this.remainTimeToInactive = i;
    }

    public int getProtectiveTime() {
        return this.protectiveTime;
    }

    public void setProtectiveTime(int i) {
        this.protectiveTime = i;
    }

    public List<VipRankSettingItem> getIcons() {
        return this.icons;
    }

    public void setIcons(List<VipRankSettingItem> list) {
        this.icons = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getNoVipTopImage() {
        return this.noVipTopImage;
    }

    public void setNoVipTopImage(String str) {
        this.noVipTopImage = str;
    }
}
