package com.bytedance.android.livesdkapi.depend.model.broadcast;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveBroadcastHashTagUpdateParams {
    private final long newHashTagId;
    private final String newHashTagName;
    private final long oldHashTagId;
    private final long roomId;

    public LiveBroadcastHashTagUpdateParams(long j, long j2, long j3, String str) {
        this.roomId = j;
        this.oldHashTagId = j2;
        this.newHashTagId = j3;
        this.newHashTagName = str;
    }

    public long getRoomId() {
        return this.roomId;
    }

    public long getOldHashTagId() {
        return this.oldHashTagId;
    }

    public long getNewHashTagId() {
        return this.newHashTagId;
    }

    public String getNewHashTagName() {
        return this.newHashTagName;
    }
}
