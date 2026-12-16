package com.bytedance.android.livesdkapi.model;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveRecreationCenterConfig {

    @SerializedName("bubble_text")
    private String bubble;

    @SerializedName("bubble_duration")
    private long bubbleDuration;

    @SerializedName("icon_url")
    private String iconUrl;

    @SerializedName("item_list")
    private List<RecreationItem> recreationItem;

    public String getBubble() {
        return this.bubble;
    }

    public void setBubble(String str) {
        this.bubble = str;
    }

    public long getBubbleDuration() {
        return this.bubbleDuration;
    }

    public void setBubbleDuration(long j) {
        this.bubbleDuration = j;
    }

    public List<RecreationItem> getRecreationItem() {
        return this.recreationItem;
    }

    public void setRecreationItem(List<RecreationItem> list) {
        this.recreationItem = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }
}
