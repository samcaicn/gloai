package com.bytedance.android.livesdk.broadcast.lottery.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: LotteryInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/model/GetLotteryUserResult;", "", "()V", "lotteryInfo", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "(Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;)V", "candidateUserNum", "", "getCandidateUserNum", "()J", "candidateUsers", "", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/CandidateUser;", "getCandidateUsers", "()Ljava/util/List;", "getLotteryInfo", "()Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GetLotteryUserResult {

    @SerializedName("lottery_info")
    private final LotteryInfo a;

    @SerializedName("candidate_users")
    private final List<CandidateUser> b;

    @SerializedName("candidate_user_num")
    private final long c;

    public GetLotteryUserResult(LotteryInfo lotteryInfo) {
        this.a = lotteryInfo;
        this.b = s.a();
    }

    public GetLotteryUserResult() {
        this(null);
    }

    /* renamed from: a, reason: from getter */
    public final LotteryInfo getA() {
        return this.a;
    }

    public final List<CandidateUser> b() {
        return this.b;
    }
}
