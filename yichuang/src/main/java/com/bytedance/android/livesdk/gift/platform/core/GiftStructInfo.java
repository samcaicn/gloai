package com.bytedance.android.livesdk.gift.platform.core;

import com.bytedance.android.livesdk.gift.model.GiftTip;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GiftContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/core/GiftStructInfo;", "", "giftTip", "Lcom/bytedance/android/livesdk/gift/model/GiftTip;", "(Lcom/bytedance/android/livesdk/gift/model/GiftTip;)V", "getGiftTip", "()Lcom/bytedance/android/livesdk/gift/model/GiftTip;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.core.g, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class GiftStructInfo {

    /* renamed from: a, reason: from toString */
    private final GiftTip giftTip;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftStructInfo() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.GiftStructInfo.<init>():void");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (ZeusTransformUtils.instanceOf(other, GiftStructInfo.class)) {
            return l.a(this.giftTip, ((GiftStructInfo) ZeusTransformUtils.preCheckCast(other, GiftStructInfo.class, "com.byted.broadcast.lite")).giftTip);
        }
        return false;
    }

    public int hashCode() {
        GiftTip giftTip = this.giftTip;
        if (giftTip != null) {
            return giftTip.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "GiftStructInfo(giftTip=" + this.giftTip + ")";
    }

    public GiftStructInfo(GiftTip giftTip) {
        this.giftTip = giftTip;
    }

    public /* synthetic */ GiftStructInfo(GiftTip giftTip, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (GiftTip) ZeusTransformUtils.preCheckCast((Object) null, GiftTip.class, "com.byted.broadcast.lite") : giftTip);
    }

    /* renamed from: a, reason: from getter */
    public final GiftTip getGiftTip() {
        return this.giftTip;
    }
}
