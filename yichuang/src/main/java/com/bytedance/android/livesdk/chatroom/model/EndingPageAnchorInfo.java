package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveEndInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\nR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000f\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/EndingPageAnchorInfo;", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "totalScore", "", "rankIndex", "totalUserCount", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getRankIndex", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getTotalScore", "getTotalUserCount", "component1", "component2", "component3", "component4", "copy", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/bytedance/android/livesdk/chatroom/model/EndingPageAnchorInfo;", "equals", "", "other", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.m, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class EndingPageAnchorInfo {

    /* renamed from: a, reason: from toString */
    @SerializedName("room")
    private final Room room;

    /* renamed from: b, reason: from toString */
    @SerializedName("total_score")
    private final Long totalScore;

    /* renamed from: c, reason: from toString */
    @SerializedName("rank_index")
    private final Long rankIndex;

    /* renamed from: d, reason: from toString */
    @SerializedName("total_user_count")
    private final Long totalUserCount;

    public EndingPageAnchorInfo() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, EndingPageAnchorInfo.class)) {
            return false;
        }
        EndingPageAnchorInfo endingPageAnchorInfo = (EndingPageAnchorInfo) ZeusTransformUtils.preCheckCast(other, EndingPageAnchorInfo.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.room, endingPageAnchorInfo.room) && kotlin.jvm.internal.l.a(this.totalScore, endingPageAnchorInfo.totalScore) && kotlin.jvm.internal.l.a(this.rankIndex, endingPageAnchorInfo.rankIndex) && kotlin.jvm.internal.l.a(this.totalUserCount, endingPageAnchorInfo.totalUserCount);
    }

    public int hashCode() {
        Room room = this.room;
        int hashCode = (room != null ? room.hashCode() : 0) * 31;
        Long l = this.totalScore;
        int hashCode2 = (hashCode + (l != null ? l.hashCode() : 0)) * 31;
        Long l2 = this.rankIndex;
        int hashCode3 = (hashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31;
        Long l3 = this.totalUserCount;
        return hashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        return "EndingPageAnchorInfo(room=" + this.room + ", totalScore=" + this.totalScore + ", rankIndex=" + this.rankIndex + ", totalUserCount=" + this.totalUserCount + ")";
    }

    public EndingPageAnchorInfo(Room room, Long l, Long l2, Long l3) {
        this.room = room;
        this.totalScore = l;
        this.rankIndex = l2;
        this.totalUserCount = l3;
    }

    public /* synthetic */ EndingPageAnchorInfo(Room room, Long l, Long l2, Long l3, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite") : room, (i & 2) != 0 ? 0L : l, (i & 4) != 0 ? 0L : l2, (i & 8) != 0 ? (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, "com.byted.broadcast.lite") : l3);
    }

    /* renamed from: a, reason: from getter */
    public final Room getRoom() {
        return this.room;
    }

    /* renamed from: b, reason: from getter */
    public final Long getTotalScore() {
        return this.totalScore;
    }

    /* renamed from: c, reason: from getter */
    public final Long getRankIndex() {
        return this.rankIndex;
    }
}
