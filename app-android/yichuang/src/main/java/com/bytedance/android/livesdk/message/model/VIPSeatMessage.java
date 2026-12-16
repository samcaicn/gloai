package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class VIPSeatMessage extends i {

    @SerializedName("top_users")
    public List<User> topUsers;

    @SerializedName("total_count")
    public long totalCount;

    public VIPSeatMessage() {
        this.type = MessageType.VIP_SEAT_MESSAGE;
    }

    public List<User> getTopUsers() {
        return this.topUsers;
    }

    public void setTopUsers(List<User> list) {
        this.topUsers = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public long getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(long j) {
        this.totalCount = j;
    }
}
