package com.bytedance.android.live.broadcast.api.model;

import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: RoomStatsResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse;", "", "roomStats", "Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$RoomStats;", "periodStats", "Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$PeriodStats;", "(Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$RoomStats;Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$PeriodStats;)V", "getPeriodStats", "()Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$PeriodStats;", "getRoomStats", "()Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$RoomStats;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "PeriodStats", "RoomStats", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.RoomStatsResponse, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class RoomStatsResponse {

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("room_stats")
    private final RoomStats roomStats;

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("period_stats")
    private final PeriodStats periodStats;

    /* JADX WARN: Multi-variable type inference failed */
    public RoomStatsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, RoomStatsResponse.class)) {
            return false;
        }
        RoomStatsResponse roomStatsResponse = (RoomStatsResponse) ZeusTransformUtils.preCheckCast(other, RoomStatsResponse.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.roomStats, roomStatsResponse.roomStats) && kotlin.jvm.internal.l.a(this.periodStats, roomStatsResponse.periodStats);
    }

    public int hashCode() {
        RoomStats roomStats = this.roomStats;
        int hashCode = (roomStats != null ? roomStats.hashCode() : 0) * 31;
        PeriodStats periodStats = this.periodStats;
        return hashCode + (periodStats != null ? periodStats.hashCode() : 0);
    }

    public String toString() {
        return "RoomStatsResponse(roomStats=" + this.roomStats + ", periodStats=" + this.periodStats + ")";
    }

    public RoomStatsResponse(RoomStats roomStats, PeriodStats periodStats) {
        this.roomStats = roomStats;
        this.periodStats = periodStats;
    }

    public /* synthetic */ RoomStatsResponse(RoomStats roomStats, PeriodStats periodStats, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (RoomStats) ZeusTransformUtils.preCheckCast((Object) null, RoomStats.class, "com.byted.broadcast.lite") : roomStats, (i & 2) != 0 ? (PeriodStats) ZeusTransformUtils.preCheckCast((Object) null, PeriodStats.class, "com.byted.broadcast.lite") : periodStats);
    }

    /* renamed from: a, reason: from getter */
    public final RoomStats getRoomStats() {
        return this.roomStats;
    }

    /* compiled from: RoomStatsResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003Js\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0007HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$RoomStats;", "", "roomId", "", "liveStartTime", "liveEndTime", "totalScore", "", "liveWatchUcnt", "liveNewFansUcnt", "liveConsumeUcnt", "liveCommentUcnt", "liveLikeCnt", "livePauseDuration", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIII)V", "getLiveCommentUcnt", "()I", "getLiveConsumeUcnt", "getLiveEndTime", "()Ljava/lang/String;", "getLiveLikeCnt", "getLiveNewFansUcnt", "getLivePauseDuration", "getLiveStartTime", "getLiveWatchUcnt", "getRoomId", "getTotalScore", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.broadcast.api.model.RoomStatsResponse$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class RoomStats {

        /* renamed from: a, reason: collision with root package name and from toString */
        @SerializedName("room_id")
        private final String roomId;

        /* renamed from: b, reason: collision with root package name and from toString */
        @SerializedName("live_start_time")
        private final String liveStartTime;

        /* renamed from: c, reason: collision with root package name and from toString */
        @SerializedName("live_end_time")
        private final String liveEndTime;

        /* renamed from: d, reason: from toString */
        @SerializedName("total_score")
        private final int totalScore;

        /* renamed from: e, reason: from toString */
        @SerializedName("live_watch_ucnt")
        private final int liveWatchUcnt;

        /* renamed from: f, reason: from toString */
        @SerializedName("live_new_fans_ucnt")
        private final int liveNewFansUcnt;

        /* renamed from: g, reason: from toString */
        @SerializedName("live_consume_ucnt")
        private final int liveConsumeUcnt;

        /* renamed from: h, reason: from toString */
        @SerializedName("live_comment_ucnt")
        private final int liveCommentUcnt;

        /* renamed from: i, reason: from toString */
        @SerializedName("live_like_cnt")
        private final int liveLikeCnt;

        /* renamed from: j, reason: from toString */
        @SerializedName("live_pause_duration")
        private final int livePauseDuration;

        public RoomStats() {
            this(null, null, null, 0, 0, 0, 0, 0, 0, 0, 1023, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, RoomStats.class)) {
                return false;
            }
            RoomStats roomStats = (RoomStats) ZeusTransformUtils.preCheckCast(other, RoomStats.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.roomId, roomStats.roomId) && kotlin.jvm.internal.l.a(this.liveStartTime, roomStats.liveStartTime) && kotlin.jvm.internal.l.a(this.liveEndTime, roomStats.liveEndTime) && this.totalScore == roomStats.totalScore && this.liveWatchUcnt == roomStats.liveWatchUcnt && this.liveNewFansUcnt == roomStats.liveNewFansUcnt && this.liveConsumeUcnt == roomStats.liveConsumeUcnt && this.liveCommentUcnt == roomStats.liveCommentUcnt && this.liveLikeCnt == roomStats.liveLikeCnt && this.livePauseDuration == roomStats.livePauseDuration;
        }

        public int hashCode() {
            String str = this.roomId;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.liveStartTime;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.liveEndTime;
            return ((((((((((((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.totalScore) * 31) + this.liveWatchUcnt) * 31) + this.liveNewFansUcnt) * 31) + this.liveConsumeUcnt) * 31) + this.liveCommentUcnt) * 31) + this.liveLikeCnt) * 31) + this.livePauseDuration;
        }

        public String toString() {
            return "RoomStats(roomId=" + this.roomId + ", liveStartTime=" + this.liveStartTime + ", liveEndTime=" + this.liveEndTime + ", totalScore=" + this.totalScore + ", liveWatchUcnt=" + this.liveWatchUcnt + ", liveNewFansUcnt=" + this.liveNewFansUcnt + ", liveConsumeUcnt=" + this.liveConsumeUcnt + ", liveCommentUcnt=" + this.liveCommentUcnt + ", liveLikeCnt=" + this.liveLikeCnt + ", livePauseDuration=" + this.livePauseDuration + ")";
        }

        public RoomStats(String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.roomId = str;
            this.liveStartTime = str2;
            this.liveEndTime = str3;
            this.totalScore = i;
            this.liveWatchUcnt = i2;
            this.liveNewFansUcnt = i3;
            this.liveConsumeUcnt = i4;
            this.liveCommentUcnt = i5;
            this.liveLikeCnt = i6;
            this.livePauseDuration = i7;
        }

        public /* synthetic */ RoomStats(String str, String str2, String str3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, kotlin.jvm.internal.g gVar) {
            this((i8 & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i8 & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str2, (i8 & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str3, (i8 & 8) != 0 ? 0 : i, (i8 & 16) != 0 ? 0 : i2, (i8 & 32) != 0 ? 0 : i3, (i8 & 64) != 0 ? 0 : i4, (i8 & 128) != 0 ? 0 : i5, (i8 & 256) != 0 ? 0 : i6, (i8 & 512) == 0 ? i7 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final String getLiveStartTime() {
            return this.liveStartTime;
        }

        /* renamed from: b, reason: from getter */
        public final String getLiveEndTime() {
            return this.liveEndTime;
        }

        /* renamed from: c, reason: from getter */
        public final int getTotalScore() {
            return this.totalScore;
        }

        /* renamed from: d, reason: from getter */
        public final int getLiveWatchUcnt() {
            return this.liveWatchUcnt;
        }

        /* renamed from: e, reason: from getter */
        public final int getLiveNewFansUcnt() {
            return this.liveNewFansUcnt;
        }

        /* renamed from: f, reason: from getter */
        public final int getLiveConsumeUcnt() {
            return this.liveConsumeUcnt;
        }

        /* renamed from: g, reason: from getter */
        public final int getLiveCommentUcnt() {
            return this.liveCommentUcnt;
        }
    }

    /* compiled from: RoomStatsResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ2\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$PeriodStats;", "", "statsType", "", "value", "decimalNum", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDecimalNum", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStatsType", "getValue", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/bytedance/android/live/broadcast/api/model/RoomStatsResponse$PeriodStats;", "equals", "", "other", "hashCode", "toString", "", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.broadcast.api.model.RoomStatsResponse$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class PeriodStats {

        /* renamed from: a, reason: collision with root package name and from toString */
        @SerializedName("stats_type")
        private final Integer statsType;

        /* renamed from: b, reason: collision with root package name and from toString */
        @SerializedName("value")
        private final Integer value;

        /* renamed from: c, reason: collision with root package name and from toString */
        @SerializedName("decimal_num")
        private final Integer decimalNum;

        public PeriodStats() {
            this(null, null, null, 7, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, PeriodStats.class)) {
                return false;
            }
            PeriodStats periodStats = (PeriodStats) ZeusTransformUtils.preCheckCast(other, PeriodStats.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.statsType, periodStats.statsType) && kotlin.jvm.internal.l.a(this.value, periodStats.value) && kotlin.jvm.internal.l.a(this.decimalNum, periodStats.decimalNum);
        }

        public int hashCode() {
            Integer num = this.statsType;
            int hashCode = (num != null ? num.hashCode() : 0) * 31;
            Integer num2 = this.value;
            int hashCode2 = (hashCode + (num2 != null ? num2.hashCode() : 0)) * 31;
            Integer num3 = this.decimalNum;
            return hashCode2 + (num3 != null ? num3.hashCode() : 0);
        }

        public String toString() {
            return "PeriodStats(statsType=" + this.statsType + ", value=" + this.value + ", decimalNum=" + this.decimalNum + ")";
        }

        public PeriodStats(Integer num, Integer num2, Integer num3) {
            this.statsType = num;
            this.value = num2;
            this.decimalNum = num3;
        }

        public /* synthetic */ PeriodStats(Integer num, Integer num2, Integer num3, int i, kotlin.jvm.internal.g gVar) {
            this((i & 1) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num, (i & 2) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num2, (i & 4) != 0 ? (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite") : num3);
        }
    }
}
