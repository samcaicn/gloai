package com.bytedance.android.live.recharge.exchange.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: IncomeInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo;", "", "()V", "data", "Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Data;", "getData", "()Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Data;", "setData", "(Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Data;)V", "extra", "Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Extra;", "getExtra", "()Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Extra;", "setExtra", "(Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Extra;)V", "Data", "Extra", "Rebate", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class IncomeInfo {

    @SerializedName("data")
    private a data;

    @SerializedName("extra")
    private b extra;

    public final a getData() {
        return this.data;
    }

    public final void setData(a aVar) {
        this.data = aVar;
    }

    public final b getExtra() {
        return this.extra;
    }

    public final void setExtra(b bVar) {
        this.extra = bVar;
    }

    /* compiled from: IncomeInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Data;", "", "()V", "cashBalance", "", "getCashBalance", "()I", "setCashBalance", "(I)V", "flameTitle", "", "getFlameTitle", "()Ljava/lang/String;", "setFlameTitle", "(Ljava/lang/String;)V", "maxCash", "getMaxCash", "setMaxCash", "rebateData", "Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Rebate;", "getRebateData", "()Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Rebate;", "setRebateData", "(Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Rebate;)V", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("cash_balance")
        private int a;

        @SerializedName("max_cash")
        private int b;

        @SerializedName("flame_title")
        private String c;

        @SerializedName("rebate_data")
        private c d;

        /* renamed from: a, reason: from getter */
        public final int getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* renamed from: c, reason: from getter */
        public final c getD() {
            return this.d;
        }
    }

    /* compiled from: IncomeInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Extra;", "", "()V", "firstExchange", "", "getFirstExchange", "()Z", "setFirstExchange", "(Z)V", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {

        @SerializedName("is_first_income_exchange")
        private boolean a;

        /* renamed from: a, reason: from getter */
        public final boolean getA() {
            return this.a;
        }
    }

    /* compiled from: IncomeInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo$Rebate;", "", "()V", "giftAmount", "", "getGiftAmount", "()Ljava/lang/Integer;", "setGiftAmount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "leftAmount", "getLeftAmount", "setLeftAmount", "rebateLimit", "getRebateLimit", "setRebateLimit", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c {

        @SerializedName("rebate_limit")
        private Integer a;

        @SerializedName("gift_amount")
        private Integer b;

        @SerializedName("left_amount")
        private Integer c;

        /* renamed from: a, reason: from getter */
        public final Integer getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final Integer getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final Integer getC() {
            return this.c;
        }
    }
}
