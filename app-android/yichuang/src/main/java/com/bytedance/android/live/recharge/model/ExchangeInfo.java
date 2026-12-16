package com.bytedance.android.live.recharge.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ExchangeInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006$"}, d2 = {"Lcom/bytedance/android/live/recharge/model/ExchangeInfo;", "", "exchangeBalance", "", "exchangeDiamond", "isFirstExchange", "", "flameTitle", "", "rebateLimit", "giftAmount", "leftAmount", "(IIZLjava/lang/String;III)V", "getExchangeBalance", "()I", "setExchangeBalance", "(I)V", "getExchangeDiamond", "getFlameTitle", "()Ljava/lang/String;", "getGiftAmount", "()Z", "getLeftAmount", "getRebateLimit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "liverecharge-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class ExchangeInfo {
    private int exchangeBalance;
    private final int exchangeDiamond;
    private final String flameTitle;
    private final int giftAmount;
    private final boolean isFirstExchange;
    private final int leftAmount;
    private final int rebateLimit;

    public static /* synthetic */ ExchangeInfo copy$default(ExchangeInfo exchangeInfo, int i, int i2, boolean z, String str, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = exchangeInfo.exchangeBalance;
        }
        if ((i6 & 2) != 0) {
            i2 = exchangeInfo.exchangeDiamond;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            z = exchangeInfo.isFirstExchange;
        }
        boolean z2 = z;
        if ((i6 & 8) != 0) {
            str = exchangeInfo.flameTitle;
        }
        String str2 = str;
        if ((i6 & 16) != 0) {
            i3 = exchangeInfo.rebateLimit;
        }
        int i8 = i3;
        if ((i6 & 32) != 0) {
            i4 = exchangeInfo.giftAmount;
        }
        int i9 = i4;
        if ((i6 & 64) != 0) {
            i5 = exchangeInfo.leftAmount;
        }
        return exchangeInfo.copy(i, i7, z2, str2, i8, i9, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getExchangeBalance() {
        return this.exchangeBalance;
    }

    /* renamed from: component2, reason: from getter */
    public final int getExchangeDiamond() {
        return this.exchangeDiamond;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsFirstExchange() {
        return this.isFirstExchange;
    }

    /* renamed from: component4, reason: from getter */
    public final String getFlameTitle() {
        return this.flameTitle;
    }

    /* renamed from: component5, reason: from getter */
    public final int getRebateLimit() {
        return this.rebateLimit;
    }

    /* renamed from: component6, reason: from getter */
    public final int getGiftAmount() {
        return this.giftAmount;
    }

    /* renamed from: component7, reason: from getter */
    public final int getLeftAmount() {
        return this.leftAmount;
    }

    public final ExchangeInfo copy(int exchangeBalance, int exchangeDiamond, boolean isFirstExchange, String flameTitle, int rebateLimit, int giftAmount, int leftAmount) {
        return new ExchangeInfo(exchangeBalance, exchangeDiamond, isFirstExchange, flameTitle, rebateLimit, giftAmount, leftAmount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ExchangeInfo.class)) {
            return false;
        }
        ExchangeInfo exchangeInfo = (ExchangeInfo) ZeusTransformUtils.preCheckCast(other, ExchangeInfo.class, "com.byted.broadcast.lite");
        return this.exchangeBalance == exchangeInfo.exchangeBalance && this.exchangeDiamond == exchangeInfo.exchangeDiamond && this.isFirstExchange == exchangeInfo.isFirstExchange && l.a(this.flameTitle, exchangeInfo.flameTitle) && this.rebateLimit == exchangeInfo.rebateLimit && this.giftAmount == exchangeInfo.giftAmount && this.leftAmount == exchangeInfo.leftAmount;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = ((this.exchangeBalance * 31) + this.exchangeDiamond) * 31;
        boolean z = this.isFirstExchange;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        String str = this.flameTitle;
        return ((((((i3 + (str != null ? str.hashCode() : 0)) * 31) + this.rebateLimit) * 31) + this.giftAmount) * 31) + this.leftAmount;
    }

    public String toString() {
        return "ExchangeInfo(exchangeBalance=" + this.exchangeBalance + ", exchangeDiamond=" + this.exchangeDiamond + ", isFirstExchange=" + this.isFirstExchange + ", flameTitle=" + this.flameTitle + ", rebateLimit=" + this.rebateLimit + ", giftAmount=" + this.giftAmount + ", leftAmount=" + this.leftAmount + ")";
    }

    public ExchangeInfo(int i, int i2, boolean z, String str, int i3, int i4, int i5) {
        this.exchangeBalance = i;
        this.exchangeDiamond = i2;
        this.isFirstExchange = z;
        this.flameTitle = str;
        this.rebateLimit = i3;
        this.giftAmount = i4;
        this.leftAmount = i5;
    }

    public final int getExchangeBalance() {
        return this.exchangeBalance;
    }

    public final void setExchangeBalance(int i) {
        this.exchangeBalance = i;
    }

    public final int getExchangeDiamond() {
        return this.exchangeDiamond;
    }

    public final boolean isFirstExchange() {
        return this.isFirstExchange;
    }

    public /* synthetic */ ExchangeInfo(int i, int i2, boolean z, String str, int i3, int i4, int i5, int i6, g gVar) {
        this(i, i2, (i6 & 4) != 0 ? false : z, (i6 & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i6 & 16) != 0 ? 0 : i3, (i6 & 32) != 0 ? 0 : i4, (i6 & 64) != 0 ? 0 : i5);
    }

    public final String getFlameTitle() {
        return this.flameTitle;
    }

    public final int getRebateLimit() {
        return this.rebateLimit;
    }

    public final int getGiftAmount() {
        return this.giftAmount;
    }

    public final int getLeftAmount() {
        return this.leftAmount;
    }
}
