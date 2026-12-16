package com.bytedance.android.livesdk.broadcast.lottery.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LotteryInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003¢\u0006\u0002\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\t\u00103\u001a\u00020\u0006HÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J¥\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020\tHÖ\u0001J\t\u0010>\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0016\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0018R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)¨\u0006?"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "", "lotteryId", "", "roomId", "lotteryIdStr", "", "roomIdStr", "status", "", "prizeCount", "luckyCount", "countDown", "startTime", "drawTime", "realLuckyCount", "realDrawTime", "luckyUsers", "", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryLuckyUser;", "currentTime", "candidateNum", "(JJLjava/lang/String;Ljava/lang/String;IJJJJJJJLjava/util/List;JJ)V", "getCandidateNum", "()J", "getCountDown", "getCurrentTime", "getDrawTime", "getLotteryId", "getLotteryIdStr", "()Ljava/lang/String;", "getLuckyCount", "getLuckyUsers", "()Ljava/util/List;", "getPrizeCount", "getRealDrawTime", "getRealLuckyCount", "getRoomId", "getRoomIdStr", "getStartTime", "getStatus", "()I", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.b.i, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LotteryInfo {

    /* renamed from: a, reason: from toString */
    @SerializedName("lottery_id")
    private final long lotteryId;

    /* renamed from: b, reason: from toString */
    @SerializedName(DefaultLivePlayerActivity.ROOM_ID)
    private final long roomId;

    /* renamed from: c, reason: from toString */
    @SerializedName("lottery_id_str")
    private final String lotteryIdStr;

    /* renamed from: d, reason: from toString */
    @SerializedName("room_id_str")
    private final String roomIdStr;

    /* renamed from: e, reason: from toString */
    @SerializedName("status")
    private final int status;

    /* renamed from: f, reason: from toString */
    @SerializedName("prize_count")
    private final long prizeCount;

    /* renamed from: g, reason: from toString */
    @SerializedName("lucky_count")
    private final long luckyCount;

    /* renamed from: h, reason: from toString */
    @SerializedName("count_down")
    private final long countDown;

    /* renamed from: i, reason: from toString */
    @SerializedName("start_time")
    private final long startTime;

    /* renamed from: j, reason: from toString */
    @SerializedName("draw_time")
    private final long drawTime;

    /* renamed from: k, reason: from toString */
    @SerializedName("real_lucky_count")
    private final long realLuckyCount;

    /* renamed from: l, reason: from toString */
    @SerializedName("real_draw_time")
    private final long realDrawTime;

    /* renamed from: m, reason: from toString */
    @SerializedName("lucky_users")
    private final List<LotteryLuckyUser> luckyUsers;

    /* renamed from: n, reason: from toString */
    @SerializedName("current_time")
    private final long currentTime;

    /* renamed from: o, reason: from toString */
    @SerializedName("candidate_num")
    private final long candidateNum;

    public LotteryInfo() {
        this(0L, 0L, null, null, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, 0L, 0L, 32767, null);
    }

    public static /* synthetic */ LotteryInfo a(LotteryInfo lotteryInfo, long j, long j2, String str, String str2, int i, long j3, long j4, long j5, long j6, long j7, long j8, long j9, List list, long j10, long j11, int i2, Object obj) {
        List<LotteryLuckyUser> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        return lotteryInfo.a((i2 & 1) != 0 ? lotteryInfo.lotteryId : j, (i2 & 2) != 0 ? lotteryInfo.roomId : j2, (i2 & 4) != 0 ? lotteryInfo.lotteryIdStr : str, (i2 & 8) != 0 ? lotteryInfo.roomIdStr : str2, (i2 & 16) != 0 ? lotteryInfo.status : i, (i2 & 32) != 0 ? lotteryInfo.prizeCount : j3, (i2 & 64) != 0 ? lotteryInfo.luckyCount : j4, (i2 & 128) != 0 ? lotteryInfo.countDown : j5, (i2 & 256) != 0 ? lotteryInfo.startTime : j6, (i2 & 512) != 0 ? lotteryInfo.drawTime : j7, (i2 & 1024) != 0 ? lotteryInfo.realLuckyCount : j8, (i2 & 2048) != 0 ? lotteryInfo.realDrawTime : j9, (i2 & 4096) != 0 ? lotteryInfo.luckyUsers : list2, (i2 & 8192) != 0 ? lotteryInfo.currentTime : j10, (i2 & 16384) != 0 ? lotteryInfo.candidateNum : j11);
    }

    public final LotteryInfo a(long j, long j2, String str, String str2, int i, long j3, long j4, long j5, long j6, long j7, long j8, long j9, List<LotteryLuckyUser> list, long j10, long j11) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(str, "lotteryIdStr");
        l.d(str2, "roomIdStr");
        l.d(list2, "luckyUsers");
        return new LotteryInfo(j, j2, str, str2, i, j3, j4, j5, j6, j7, j8, j9, list2, j10, j11);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LotteryInfo.class)) {
            return false;
        }
        LotteryInfo lotteryInfo = (LotteryInfo) ZeusTransformUtils.preCheckCast(other, LotteryInfo.class, "com.byted.broadcast.lite");
        return this.lotteryId == lotteryInfo.lotteryId && this.roomId == lotteryInfo.roomId && l.a(this.lotteryIdStr, lotteryInfo.lotteryIdStr) && l.a(this.roomIdStr, lotteryInfo.roomIdStr) && this.status == lotteryInfo.status && this.prizeCount == lotteryInfo.prizeCount && this.luckyCount == lotteryInfo.luckyCount && this.countDown == lotteryInfo.countDown && this.startTime == lotteryInfo.startTime && this.drawTime == lotteryInfo.drawTime && this.realLuckyCount == lotteryInfo.realLuckyCount && this.realDrawTime == lotteryInfo.realDrawTime && l.a(this.luckyUsers, lotteryInfo.luckyUsers) && this.currentTime == lotteryInfo.currentTime && this.candidateNum == lotteryInfo.candidateNum;
    }

    public int hashCode() {
        int hashCode = ((hashCode.hashCode(this.lotteryId) * 31) + hashCode.hashCode(this.roomId)) * 31;
        String str = this.lotteryIdStr;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.roomIdStr;
        int hashCode3 = (((((((((((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.status) * 31) + hashCode.hashCode(this.prizeCount)) * 31) + hashCode.hashCode(this.luckyCount)) * 31) + hashCode.hashCode(this.countDown)) * 31) + hashCode.hashCode(this.startTime)) * 31) + hashCode.hashCode(this.drawTime)) * 31) + hashCode.hashCode(this.realLuckyCount)) * 31) + hashCode.hashCode(this.realDrawTime)) * 31;
        List<LotteryLuckyUser> list = this.luckyUsers;
        return ((((hashCode3 + (list != null ? list.hashCode() : 0)) * 31) + hashCode.hashCode(this.currentTime)) * 31) + hashCode.hashCode(this.candidateNum);
    }

    public String toString() {
        return "LotteryInfo(lotteryId=" + this.lotteryId + ", roomId=" + this.roomId + ", lotteryIdStr=" + this.lotteryIdStr + ", roomIdStr=" + this.roomIdStr + ", status=" + this.status + ", prizeCount=" + this.prizeCount + ", luckyCount=" + this.luckyCount + ", countDown=" + this.countDown + ", startTime=" + this.startTime + ", drawTime=" + this.drawTime + ", realLuckyCount=" + this.realLuckyCount + ", realDrawTime=" + this.realDrawTime + ", luckyUsers=" + this.luckyUsers + ", currentTime=" + this.currentTime + ", candidateNum=" + this.candidateNum + ")";
    }

    public LotteryInfo(long j, long j2, String str, String str2, int i, long j3, long j4, long j5, long j6, long j7, long j8, long j9, List<LotteryLuckyUser> list, long j10, long j11) {
        List<LotteryLuckyUser> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(str, "lotteryIdStr");
        l.d(str2, "roomIdStr");
        l.d(list2, "luckyUsers");
        this.lotteryId = j;
        this.roomId = j2;
        this.lotteryIdStr = str;
        this.roomIdStr = str2;
        this.status = i;
        this.prizeCount = j3;
        this.luckyCount = j4;
        this.countDown = j5;
        this.startTime = j6;
        this.drawTime = j7;
        this.realLuckyCount = j8;
        this.realDrawTime = j9;
        this.luckyUsers = list2;
        this.currentTime = j10;
        this.candidateNum = j11;
    }

    /* renamed from: a, reason: from getter */
    public final long getLotteryId() {
        return this.lotteryId;
    }

    /* renamed from: b, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* renamed from: c, reason: from getter */
    public final long getPrizeCount() {
        return this.prizeCount;
    }

    /* renamed from: d, reason: from getter */
    public final long getLuckyCount() {
        return this.luckyCount;
    }

    /* renamed from: e, reason: from getter */
    public final long getDrawTime() {
        return this.drawTime;
    }

    /* renamed from: f, reason: from getter */
    public final long getRealLuckyCount() {
        return this.realLuckyCount;
    }

    /* renamed from: g, reason: from getter */
    public final long getRealDrawTime() {
        return this.realDrawTime;
    }

    public /* synthetic */ LotteryInfo(long j, long j2, String str, String str2, int i, long j3, long j4, long j5, long j6, long j7, long j8, long j9, List list, long j10, long j11, int i2, g gVar) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? "" : str, (i2 & 8) == 0 ? str2 : "", (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? 0L : j3, (i2 & 64) != 0 ? 0L : j4, (i2 & 128) != 0 ? 0L : j5, (i2 & 256) != 0 ? 0L : j6, (i2 & 512) != 0 ? 0L : j7, (i2 & 1024) != 0 ? 0L : j8, (i2 & 2048) != 0 ? 0L : j9, (i2 & 4096) != 0 ? s.a() : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i2 & 8192) != 0 ? 0L : j10, (i2 & 16384) != 0 ? 0L : j11);
    }

    public final List<LotteryLuckyUser> h() {
        return this.luckyUsers;
    }

    /* renamed from: i, reason: from getter */
    public final long getCurrentTime() {
        return this.currentTime;
    }

    /* renamed from: j, reason: from getter */
    public final long getCandidateNum() {
        return this.candidateNum;
    }
}
