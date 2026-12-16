package com.bytedance.android.livesdk.broadcast.lottery.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: LotteryConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\t8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000bR\u0016\u0010\u001a\u001a\u00020\t8\u0006X\u0087D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryConfig;", "", "()V", "countDownsV2", "", "", "getCountDownsV2", "()Ljava/util/List;", "dailyCountLimit", "", "getDailyCountLimit", "()I", "defaultConfig", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryDefaultConfig;", "getDefaultConfig", "()Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryDefaultConfig;", "fansLevelConfigListV2", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/CustomizableOption;", "getFansLevelConfigListV2", "()Lcom/bytedance/android/livesdk/broadcast/lottery/model/CustomizableOption;", "lotteryConditionTypes", "getLotteryConditionTypes", "prizeAveragesV2", "getPrizeAveragesV2", "prizeType", "getPrizeType", "usedCount", "getUsedCount", "userConditionTypes", "getUserConditionTypes", "userNumsV2", "getUserNumsV2", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.d.b.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LotteryConfig {

    @SerializedName("default_config")
    private final LotteryDefaultConfig a;

    @SerializedName("prize_type")
    private final int b;

    @SerializedName("used_count")
    private final int e;

    @SerializedName("daily_count_limit")
    private final int f;

    @SerializedName("user_nums_v2")
    private final CustomizableOption g;

    @SerializedName("prize_averages_v2")
    private final CustomizableOption i;

    @SerializedName("fans_level_config_list_v2")
    private final CustomizableOption j;

    @SerializedName("user_condition_types")
    private final List<Integer> c = s.a();

    @SerializedName("lottery_condition_types")
    private final List<Integer> d = s.a();

    @SerializedName("count_downs_v2")
    private final List<Long> h = s.a();

    /* renamed from: a, reason: from getter */
    public final LotteryDefaultConfig getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final List<Integer> c() {
        return this.c;
    }

    public final List<Integer> d() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final CustomizableOption getG() {
        return this.g;
    }

    public final List<Long> h() {
        return this.h;
    }

    /* renamed from: i, reason: from getter */
    public final CustomizableOption getI() {
        return this.i;
    }

    /* renamed from: j, reason: from getter */
    public final CustomizableOption getJ() {
        return this.j;
    }
}
