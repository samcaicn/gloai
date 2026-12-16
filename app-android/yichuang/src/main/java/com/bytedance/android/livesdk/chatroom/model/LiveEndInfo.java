package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveEndInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/LiveEndInfo;", "", "anchorInfo", "Lcom/bytedance/android/livesdk/chatroom/model/EndingPageAnchorInfo;", "recommendedRooms", "Lcom/bytedance/android/livesdk/chatroom/model/RecommendedRooms;", "endingReplayInfo", "Lcom/bytedance/android/livesdk/chatroom/model/EndingReplayInfo;", "(Lcom/bytedance/android/livesdk/chatroom/model/EndingPageAnchorInfo;Lcom/bytedance/android/livesdk/chatroom/model/RecommendedRooms;Lcom/bytedance/android/livesdk/chatroom/model/EndingReplayInfo;)V", "getAnchorInfo", "()Lcom/bytedance/android/livesdk/chatroom/model/EndingPageAnchorInfo;", "getEndingReplayInfo", "()Lcom/bytedance/android/livesdk/chatroom/model/EndingReplayInfo;", "getRecommendedRooms", "()Lcom/bytedance/android/livesdk/chatroom/model/RecommendedRooms;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.y, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveEndInfo {

    /* renamed from: a, reason: from toString */
    @SerializedName("anchor_info")
    private final EndingPageAnchorInfo anchorInfo;

    /* renamed from: b, reason: from toString */
    @SerializedName("recommend_room")
    private final RecommendedRooms recommendedRooms;

    /* renamed from: c, reason: from toString */
    @SerializedName("ending_replay_info")
    private final EndingReplayInfo endingReplayInfo;

    public LiveEndInfo() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveEndInfo.class)) {
            return false;
        }
        LiveEndInfo liveEndInfo = (LiveEndInfo) ZeusTransformUtils.preCheckCast(other, LiveEndInfo.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.anchorInfo, liveEndInfo.anchorInfo) && kotlin.jvm.internal.l.a(this.recommendedRooms, liveEndInfo.recommendedRooms) && kotlin.jvm.internal.l.a(this.endingReplayInfo, liveEndInfo.endingReplayInfo);
    }

    public int hashCode() {
        EndingPageAnchorInfo endingPageAnchorInfo = this.anchorInfo;
        int hashCode = (endingPageAnchorInfo != null ? endingPageAnchorInfo.hashCode() : 0) * 31;
        RecommendedRooms recommendedRooms = this.recommendedRooms;
        int hashCode2 = (hashCode + (recommendedRooms != null ? recommendedRooms.hashCode() : 0)) * 31;
        EndingReplayInfo endingReplayInfo = this.endingReplayInfo;
        return hashCode2 + (endingReplayInfo != null ? endingReplayInfo.hashCode() : 0);
    }

    public String toString() {
        return "LiveEndInfo(anchorInfo=" + this.anchorInfo + ", recommendedRooms=" + this.recommendedRooms + ", endingReplayInfo=" + this.endingReplayInfo + ")";
    }

    public LiveEndInfo(EndingPageAnchorInfo endingPageAnchorInfo, RecommendedRooms recommendedRooms, EndingReplayInfo endingReplayInfo) {
        this.anchorInfo = endingPageAnchorInfo;
        this.recommendedRooms = recommendedRooms;
        this.endingReplayInfo = endingReplayInfo;
    }

    public /* synthetic */ LiveEndInfo(EndingPageAnchorInfo endingPageAnchorInfo, RecommendedRooms recommendedRooms, EndingReplayInfo endingReplayInfo, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (EndingPageAnchorInfo) ZeusTransformUtils.preCheckCast((Object) null, EndingPageAnchorInfo.class, "com.byted.broadcast.lite") : endingPageAnchorInfo, (i & 2) != 0 ? (RecommendedRooms) ZeusTransformUtils.preCheckCast((Object) null, RecommendedRooms.class, "com.byted.broadcast.lite") : recommendedRooms, (i & 4) != 0 ? (EndingReplayInfo) ZeusTransformUtils.preCheckCast((Object) null, EndingReplayInfo.class, "com.byted.broadcast.lite") : endingReplayInfo);
    }

    /* renamed from: a, reason: from getter */
    public final EndingPageAnchorInfo getAnchorInfo() {
        return this.anchorInfo;
    }

    /* renamed from: b, reason: from getter */
    public final RecommendedRooms getRecommendedRooms() {
        return this.recommendedRooms;
    }

    /* renamed from: c, reason: from getter */
    public final EndingReplayInfo getEndingReplayInfo() {
        return this.endingReplayInfo;
    }
}
