package com.bytedance.android.livesdk.rank;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RankEntranceInfo {

    @SerializedName("default_rank_infos")
    public List<RankEntranceSingleInfo> defaultPages;

    @SerializedName("customized_default_rank_infos")
    public List<RankEntranceSingleInfo> defaultPagesNoShop;

    @SerializedName("period_remaining_second")
    public long deltaTime;

    @SerializedName("display_ktv_rank")
    public boolean displayKtv;

    @SerializedName("hidden_enter")
    public boolean hiddenEntrance = false;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("rank_infos")
    public List<RankEntranceSingleInfo> rankPages;

    @SerializedName("rank_infos_without_shop")
    public List<RankEntranceSingleInfo> rankPagesNoShop;

    public List<RankEntranceSingleInfo> getRankPages() {
        return this.rankPages;
    }

    public void setRankPages(List<RankEntranceSingleInfo> list) {
        this.rankPages = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public boolean isHiddenEntrance() {
        return this.hiddenEntrance;
    }

    public void setHiddenEntrance(boolean z) {
        this.hiddenEntrance = z;
    }

    public ImageModel getIcon() {
        return this.icon;
    }

    public void setIcon(ImageModel imageModel) {
        this.icon = imageModel;
    }

    public List<RankEntranceSingleInfo> getDefaultPages() {
        return this.defaultPages;
    }

    public void setDefaultPages(List<RankEntranceSingleInfo> list) {
        this.defaultPages = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public List<RankEntranceSingleInfo> getRankPagesNoShop() {
        return this.rankPagesNoShop;
    }

    public void setRankPagesNoShop(List<RankEntranceSingleInfo> list) {
        this.rankPagesNoShop = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public long getDeltaTime() {
        return this.deltaTime;
    }

    public void setDeltaTime(long j) {
        this.deltaTime = j;
    }

    public boolean isDisplayKtv() {
        return this.displayKtv;
    }

    public void setDisplayKtv(boolean z) {
        this.displayKtv = z;
    }

    public String toString() {
        return "RankEntranceInfo{rankPages=" + this.rankPages + ", rankPagesNoShop=" + this.rankPagesNoShop + ", defaultPages=" + this.defaultPages + ", deltaTime=" + this.deltaTime + ", hiddenEntrance=" + this.hiddenEntrance + ", displayKtv=" + this.displayKtv + '}';
    }
}
