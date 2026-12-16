package com.bytedance.android.livesdk.rank.model.vip;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class VipSeatResult {

    @SerializedName("top_users")
    public List<User> topUsers;

    @SerializedName("total_count")
    public long totalCount;

    public List<User> getTopUsers() {
        return this.topUsers;
    }

    public void setTopUsers(List<User> list) {
        this.topUsers = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public long getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(long j) {
        this.totalCount = j;
    }
}
