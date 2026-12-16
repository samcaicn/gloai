package com.bytedance.android.live.profit.privilege.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PrivilegeBarrageResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/profit/privilege/model/PrivilegeBarrageResponse;", "", "orderId", "", "leftDiamond", "", "msgId", "toast", "(Ljava/lang/String;JJLjava/lang/String;)V", "getLeftDiamond", "()J", "getMsgId", "getOrderId", "()Ljava/lang/String;", "getToast", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.profit.privilege.model.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PrivilegeBarrageResponse {

    /* renamed from: a, reason: from toString */
    private final String orderId;

    /* renamed from: b, reason: from toString */
    private final long leftDiamond;

    /* renamed from: c, reason: from toString */
    private final long msgId;

    /* renamed from: d, reason: from toString */
    private final String toast;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PrivilegeBarrageResponse.class)) {
            return false;
        }
        PrivilegeBarrageResponse privilegeBarrageResponse = (PrivilegeBarrageResponse) ZeusTransformUtils.preCheckCast(other, PrivilegeBarrageResponse.class, "com.byted.broadcast.lite");
        return l.a(this.orderId, privilegeBarrageResponse.orderId) && this.leftDiamond == privilegeBarrageResponse.leftDiamond && this.msgId == privilegeBarrageResponse.msgId && l.a(this.toast, privilegeBarrageResponse.toast);
    }

    public int hashCode() {
        String str = this.orderId;
        int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + hashCode.hashCode(this.leftDiamond)) * 31) + hashCode.hashCode(this.msgId)) * 31;
        String str2 = this.toast;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PrivilegeBarrageResponse(orderId=" + this.orderId + ", leftDiamond=" + this.leftDiamond + ", msgId=" + this.msgId + ", toast=" + this.toast + ")";
    }

    /* renamed from: a, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: b, reason: from getter */
    public final long getLeftDiamond() {
        return this.leftDiamond;
    }

    /* renamed from: c, reason: from getter */
    public final String getToast() {
        return this.toast;
    }
}
