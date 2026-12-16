package com.bytedance.android.live.profit.redpacket;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RedPacketModels.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/profit/redpacket/RedPacketSkin;", "", "topCover", "Lcom/bytedance/android/live/base/model/ImageModel;", "bottomCover", "(Lcom/bytedance/android/live/base/model/ImageModel;Lcom/bytedance/android/live/base/model/ImageModel;)V", "getBottomCover", "()Lcom/bytedance/android/live/base/model/ImageModel;", "getTopCover", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.profit.redpacket.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class RedPacketSkin {

    /* renamed from: a, reason: from toString */
    private final ImageModel topCover;

    /* renamed from: b, reason: from toString */
    private final ImageModel bottomCover;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, RedPacketSkin.class)) {
            return false;
        }
        RedPacketSkin redPacketSkin = (RedPacketSkin) ZeusTransformUtils.preCheckCast(other, RedPacketSkin.class, "com.byted.broadcast.lite");
        return l.a(this.topCover, redPacketSkin.topCover) && l.a(this.bottomCover, redPacketSkin.bottomCover);
    }

    public int hashCode() {
        ImageModel imageModel = this.topCover;
        int hashCode = (imageModel != null ? imageModel.hashCode() : 0) * 31;
        ImageModel imageModel2 = this.bottomCover;
        return hashCode + (imageModel2 != null ? imageModel2.hashCode() : 0);
    }

    public String toString() {
        return "RedPacketSkin(topCover=" + this.topCover + ", bottomCover=" + this.bottomCover + ")";
    }
}
