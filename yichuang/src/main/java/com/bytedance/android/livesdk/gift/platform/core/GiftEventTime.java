package com.bytedance.android.livesdk.gift.platform.core;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GiftContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/GiftEventTime;", "", "openDialog", "", "giftPreview", "giftDoubleClick", "sendGift", "giftShow", "(JJJJJ)V", "getGiftDoubleClick", "()J", "getGiftPreview", "getGiftShow", "getOpenDialog", "getSendGift", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class GiftEventTime {

    /* renamed from: a, reason: from toString */
    private final long openDialog;

    /* renamed from: b, reason: from toString */
    private final long giftPreview;

    /* renamed from: c, reason: from toString */
    private final long giftDoubleClick;

    /* renamed from: d, reason: from toString */
    private final long sendGift;

    /* renamed from: e, reason: from toString */
    private final long giftShow;

    public final GiftEventTime a(long j, long j2, long j3, long j4, long j5) {
        return new GiftEventTime(j, j2, j3, j4, j5);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GiftEventTime.class)) {
            return false;
        }
        GiftEventTime giftEventTime = (GiftEventTime) ZeusTransformUtils.preCheckCast(other, GiftEventTime.class, "com.byted.broadcast.lite");
        return this.openDialog == giftEventTime.openDialog && this.giftPreview == giftEventTime.giftPreview && this.giftDoubleClick == giftEventTime.giftDoubleClick && this.sendGift == giftEventTime.sendGift && this.giftShow == giftEventTime.giftShow;
    }

    public int hashCode() {
        return (((((((hashCode.hashCode(this.openDialog) * 31) + hashCode.hashCode(this.giftPreview)) * 31) + hashCode.hashCode(this.giftDoubleClick)) * 31) + hashCode.hashCode(this.sendGift)) * 31) + hashCode.hashCode(this.giftShow);
    }

    public String toString() {
        return "GiftEventTime(openDialog=" + this.openDialog + ", giftPreview=" + this.giftPreview + ", giftDoubleClick=" + this.giftDoubleClick + ", sendGift=" + this.sendGift + ", giftShow=" + this.giftShow + ")";
    }

    public GiftEventTime(long j, long j2, long j3, long j4, long j5) {
        this.openDialog = j;
        this.giftPreview = j2;
        this.giftDoubleClick = j3;
        this.sendGift = j4;
        this.giftShow = j5;
    }

    /* renamed from: a, reason: from getter */
    public final long getOpenDialog() {
        return this.openDialog;
    }

    /* renamed from: b, reason: from getter */
    public final long getGiftPreview() {
        return this.giftPreview;
    }

    /* renamed from: c, reason: from getter */
    public final long getGiftDoubleClick() {
        return this.giftDoubleClick;
    }

    /* renamed from: d, reason: from getter */
    public final long getSendGift() {
        return this.sendGift;
    }

    /* renamed from: e, reason: from getter */
    public final long getGiftShow() {
        return this.giftShow;
    }
}
