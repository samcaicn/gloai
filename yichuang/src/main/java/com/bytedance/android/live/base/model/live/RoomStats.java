package com.bytedance.android.live.base.model.live;

import com.bytedance.android.live.GsonHelper;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoomStats implements com.bytedance.android.live.base.model.c {

    @SerializedName("fan_ticket")
    long ticket;

    @SerializedName("total_user")
    int totalUser;

    @SerializedName("total_user_desp")
    public String totalUserDesp;

    @SerializedName("total_user_str")
    public String totalUserStr;

    @SerializedName("user_count_str")
    public String userCountStr;
    final int INT_32 = 32;
    final int INT_31 = 31;

    @Override // com.bytedance.android.live.base.model.c
    public String getTotalUserStr() {
        return this.totalUserStr;
    }

    public void setTotalUserStr(String str) {
        this.totalUserStr = str;
    }

    @Override // com.bytedance.android.live.base.model.c
    public String getUserCountStr() {
        return this.userCountStr;
    }

    public void setUserCountStr(String str) {
        this.userCountStr = str;
    }

    @Override // com.bytedance.android.live.base.model.c
    public long getTicket() {
        return this.ticket;
    }

    public void setTicket(long j) {
        this.ticket = j;
    }

    @Override // com.bytedance.android.live.base.model.c
    public int getTotalUser() {
        return this.totalUser;
    }

    public void setTotalUser(int i) {
        this.totalUser = i;
    }

    private void initWith(com.bytedance.android.live.base.model.c cVar) {
        com.bytedance.android.live.base.model.c cVar2 = (com.bytedance.android.live.base.model.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.live.base.model.c_.class, "com.byted.broadcast.lite");
        this.ticket = cVar2.getTicket();
        this.totalUser = cVar2.getTotalUser();
        this.totalUserStr = cVar2.getTotalUserStr();
        this.userCountStr = cVar2.getUserCountStr();
    }

    public static RoomStats from(com.bytedance.android.live.base.model.c cVar) {
        com.bytedance.android.live.base.model.c cVar2 = (com.bytedance.android.live.base.model.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.live.base.model.c_.class, "com.byted.broadcast.lite");
        if (cVar2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(cVar2, RoomStats.class)) {
            Gson gson = GsonHelper.get();
            return (RoomStats) ZeusTransformUtils.preCheckCast(gson.fromJson(gson.toJson(cVar2), RoomStats.class), RoomStats.class, "com.byted.broadcast.lite");
        }
        RoomStats roomStats = new RoomStats();
        roomStats.initWith(cVar2);
        return roomStats;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoomStats roomStats = (RoomStats) ZeusTransformUtils.preCheckCast(obj, RoomStats.class, "com.byted.broadcast.lite");
        return this.ticket == roomStats.ticket && this.totalUser == roomStats.totalUser && this.totalUserStr.equals(roomStats.totalUserStr) && this.userCountStr.equals(roomStats.userCountStr);
    }

    public int hashCode() {
        long j = this.ticket;
        return (((int) (j ^ (j >>> 32))) * 31) + this.totalUser;
    }
}
