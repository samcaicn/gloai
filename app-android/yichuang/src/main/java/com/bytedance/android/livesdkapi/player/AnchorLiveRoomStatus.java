package com.bytedance.android.livesdkapi.player;

import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: AnchorLiveRoomStatus.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdkapi/player/AnchorLiveRoomStatus;", "", "roomId", "", "status", "", "(JI)V", "getRoomId", "()J", "getStatus", "()I", "Companion", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AnchorLiveRoomStatus {
    public static final int STATUS_BANNED = 2;
    public static final int STATUS_NORMAL = 0;
    public static final int STATUS_PAUSE = 1;

    @SerializedName(IPerformanceManager.Params.room_id)
    private final long roomId;

    @SerializedName("status")
    private final int status;

    public AnchorLiveRoomStatus() {
        this(0L, 0, 3, null);
    }

    public AnchorLiveRoomStatus(long j, int i) {
        this.roomId = j;
        this.status = i;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public /* synthetic */ AnchorLiveRoomStatus(long j, int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0 : i);
    }

    public final int getStatus() {
        return this.status;
    }
}
