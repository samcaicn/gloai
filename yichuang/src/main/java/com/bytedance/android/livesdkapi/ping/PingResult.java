package com.bytedance.android.livesdkapi.ping;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PingResult {

    @SerializedName("mosaic_status")
    private int mosaicStatus;

    @SerializedName("next_ping")
    private long nextPingInterval;

    @SerializedName(IPerformanceManager.Params.room_id)
    private long roomId;

    @SerializedName("room_status")
    private int roomStatus;

    public long getNextPingInterval() {
        return this.nextPingInterval;
    }

    public int getRoomStatus() {
        return this.roomStatus;
    }

    public void setRoomStatus(int i) {
        this.roomStatus = i;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public void setRoomId(long j) {
        this.roomId = j;
    }

    public int getMosaicStatus() {
        return this.mosaicStatus;
    }

    public void setMosaicStatus(int i) {
        this.mosaicStatus = i;
    }

    public String toString() {
        return "PingResult{roomStatus=" + this.roomStatus + ", roomId=" + this.roomId + ", mosaicStatus=" + this.mosaicStatus + ", nextPingInterval=" + this.nextPingInterval + '}';
    }
}
