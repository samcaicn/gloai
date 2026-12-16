package com.bytedance.android.live.recharge.period.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PeriodCardResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 52\u00020\u0001:\u00015BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J[\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u00020\rHÖ\u0001R \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0019\"\u0004\b'\u0010\u001b¨\u00066"}, d2 = {"Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo;", "", "cardType", "", "dayBonuses", "", "Lcom/bytedance/android/live/recharge/period/model/DayBonus;", "curDayIdx", "beforeBuyIntroImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "chargeDeal", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "afterBuySchemeUrl", "", "status", "(ILjava/util/List;ILcom/bytedance/android/live/base/model/ImageModel;Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;Ljava/lang/String;I)V", "getAfterBuySchemeUrl", "()Ljava/lang/String;", "setAfterBuySchemeUrl", "(Ljava/lang/String;)V", "getBeforeBuyIntroImage", "()Lcom/bytedance/android/live/base/model/ImageModel;", "setBeforeBuyIntroImage", "(Lcom/bytedance/android/live/base/model/ImageModel;)V", "getCardType", "()I", "setCardType", "(I)V", "getChargeDeal", "()Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;", "setChargeDeal", "(Lcom/bytedance/android/livesdkapi/depend/model/ChargeDeal;)V", "getCurDayIdx", "setCurDayIdx", "getDayBonuses", "()Ljava/util/List;", "setDayBonuses", "(Ljava/util/List;)V", "getStatus", "setStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.d.b.e, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class SingleCardInfo {
    public static final a a = new a(null);

    /* renamed from: b, reason: from toString */
    @SerializedName("card_type")
    private int cardType;

    /* renamed from: c, reason: from toString */
    @SerializedName("day_bonuses")
    private List<DayBonus> dayBonuses;

    /* renamed from: d, reason: from toString */
    @SerializedName("cur_day_idx")
    private int curDayIdx;

    /* renamed from: e, reason: from toString */
    @SerializedName("before_buy_intro_image")
    private ImageModel beforeBuyIntroImage;

    /* renamed from: f, reason: from toString */
    @SerializedName("diamond")
    private ChargeDeal chargeDeal;

    /* renamed from: g, reason: from toString */
    @SerializedName("after_buy_scheme_url")
    private String afterBuySchemeUrl;

    /* renamed from: h, reason: from toString */
    @SerializedName("status")
    private int status;

    public SingleCardInfo() {
        this(0, null, 0, null, null, null, 0, 127, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, SingleCardInfo.class)) {
            return false;
        }
        SingleCardInfo singleCardInfo = (SingleCardInfo) ZeusTransformUtils.preCheckCast(other, SingleCardInfo.class, "com.byted.broadcast.lite");
        return this.cardType == singleCardInfo.cardType && l.a(this.dayBonuses, singleCardInfo.dayBonuses) && this.curDayIdx == singleCardInfo.curDayIdx && l.a(this.beforeBuyIntroImage, singleCardInfo.beforeBuyIntroImage) && l.a(this.chargeDeal, singleCardInfo.chargeDeal) && l.a(this.afterBuySchemeUrl, singleCardInfo.afterBuySchemeUrl) && this.status == singleCardInfo.status;
    }

    public int hashCode() {
        int i = this.cardType * 31;
        List<DayBonus> list = this.dayBonuses;
        int hashCode = (((i + (list != null ? list.hashCode() : 0)) * 31) + this.curDayIdx) * 31;
        ImageModel imageModel = this.beforeBuyIntroImage;
        int hashCode2 = (hashCode + (imageModel != null ? imageModel.hashCode() : 0)) * 31;
        ChargeDeal chargeDeal = this.chargeDeal;
        int hashCode3 = (hashCode2 + (chargeDeal != null ? chargeDeal.hashCode() : 0)) * 31;
        String str = this.afterBuySchemeUrl;
        return ((hashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.status;
    }

    public String toString() {
        return "SingleCardInfo(cardType=" + this.cardType + ", dayBonuses=" + this.dayBonuses + ", curDayIdx=" + this.curDayIdx + ", beforeBuyIntroImage=" + this.beforeBuyIntroImage + ", chargeDeal=" + this.chargeDeal + ", afterBuySchemeUrl=" + this.afterBuySchemeUrl + ", status=" + this.status + ")";
    }

    public SingleCardInfo(int i, List<DayBonus> list, int i2, ImageModel imageModel, ChargeDeal chargeDeal, String str, int i3) {
        List<DayBonus> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "dayBonuses");
        this.cardType = i;
        this.dayBonuses = list2;
        this.curDayIdx = i2;
        this.beforeBuyIntroImage = imageModel;
        this.chargeDeal = chargeDeal;
        this.afterBuySchemeUrl = str;
        this.status = i3;
    }

    /* renamed from: a, reason: from getter */
    public final int getCardType() {
        return this.cardType;
    }

    public /* synthetic */ SingleCardInfo(int i, List list, int i2, ImageModel imageModel, ChargeDeal chargeDeal, String str, int i3, int i4, g gVar) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite") : imageModel, (i4 & 16) != 0 ? (ChargeDeal) ZeusTransformUtils.preCheckCast((Object) null, ChargeDeal.class, "com.byted.broadcast.lite") : chargeDeal, (i4 & 32) != 0 ? "" : str, (i4 & 64) == 0 ? i3 : 0);
    }

    public final List<DayBonus> b() {
        return this.dayBonuses;
    }

    /* renamed from: c, reason: from getter */
    public final ImageModel getBeforeBuyIntroImage() {
        return this.beforeBuyIntroImage;
    }

    /* renamed from: d, reason: from getter */
    public final ChargeDeal getChargeDeal() {
        return this.chargeDeal;
    }

    /* renamed from: e, reason: from getter */
    public final String getAfterBuySchemeUrl() {
        return this.afterBuySchemeUrl;
    }

    /* renamed from: f, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* compiled from: PeriodCardResult.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo$Companion;", "", "()V", "CARD_STATUS_PURCHASED", "", "CARD_TYPE_MONTH", "CARD_TYPE_WEEK", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.recharge.d.b.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
