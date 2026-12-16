package com.bytedance.android.live.base.model.live;

import com.bytedance.android.live.GsonHelper;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoomAttrs implements a {

    @SerializedName("admin_flag")
    private int adminFlag;

    @SerializedName("fanticket_this_room")
    public long currentRoomContribution;

    @SerializedName("rank_this_room")
    public int currentRoomRank;

    @SerializedName("rank")
    public int rank;

    @SerializedName("silence_flag")
    private int silenceFlag;

    @Override // com.bytedance.android.live.base.model.live.a
    public int getSilenceFlag() {
        return this.silenceFlag;
    }

    public void setSilenceFlag(int i) {
        this.silenceFlag = i;
    }

    @Override // com.bytedance.android.live.base.model.live.a
    public int getAdminFlag() {
        return this.adminFlag;
    }

    public void setAdminFlag(int i) {
        this.adminFlag = i;
    }

    @Override // com.bytedance.android.live.base.model.live.a
    public int getRank() {
        return this.rank;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    private void initWith(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.silenceFlag = aVar2.getSilenceFlag();
        this.adminFlag = aVar2.getAdminFlag();
        this.rank = aVar2.getRank();
    }

    public static RoomAttrs from(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(aVar2, RoomAttrs.class)) {
            Gson gson = GsonHelper.get();
            return (RoomAttrs) ZeusTransformUtils.preCheckCast(gson.fromJson(gson.toJson(aVar2), RoomAttrs.class), RoomAttrs.class, "com.byted.broadcast.lite");
        }
        RoomAttrs roomAttrs = new RoomAttrs();
        roomAttrs.initWith(aVar2);
        return roomAttrs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoomAttrs roomAttrs = (RoomAttrs) ZeusTransformUtils.preCheckCast(obj, RoomAttrs.class, "com.byted.broadcast.lite");
        return this.silenceFlag == roomAttrs.silenceFlag && this.adminFlag == roomAttrs.adminFlag && this.rank == roomAttrs.rank;
    }

    public int hashCode() {
        return (((this.silenceFlag * 31) + this.adminFlag) * 31) + this.rank;
    }
}
