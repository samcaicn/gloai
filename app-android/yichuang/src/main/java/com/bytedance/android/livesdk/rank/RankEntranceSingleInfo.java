package com.bytedance.android.livesdk.rank;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RankEntranceSingleInfo {
    public static final int PositionGlobal = 0;
    public static final int PositionVertical = 1;

    @SerializedName("icon")
    public ImageModel icon;

    @SerializedName("pages")
    public List<RankEntrancePage> pages;

    @SerializedName("position")
    public int position = 0;

    public List<RankEntrancePage> getPages() {
        return this.pages;
    }

    public void setPages(List<RankEntrancePage> list) {
        this.pages = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String toString() {
        return "RankEntranceSingleInfo{pages=" + this.pages + ", position=" + this.position + '}';
    }
}
