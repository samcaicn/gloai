package com.bytedance.android.openlive.broadcast.api.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class RoomStatusResp extends BaseResponse {
    public int roomStatus;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public enum RoomStatus {
        Unknown,
        Prepare,
        Living,
        Pause,
        Finish
    }

    public RoomStatus getRoomStatus() {
        int i = this.roomStatus;
        RoomStatus[] values = RoomStatus.values();
        if (i < 0 || i >= values.length) {
            i = 0;
        }
        return values[i];
    }
}
