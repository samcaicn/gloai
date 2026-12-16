package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ToolbarTipConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/config/ToolbarTipConfig;", "", "messageType", "", "expire", "(Ljava/lang/Number;Ljava/lang/Number;)V", "getExpire", "()Ljava/lang/Number;", "getMessageType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.bj, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class ToolbarTipConfig {

    /* renamed from: a, reason: from toString */
    @SerializedName("message_type")
    private final Number messageType;

    /* renamed from: b, reason: from toString */
    @SerializedName("expire")
    private final Number expire;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ToolbarTipConfig() {
        /*
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.config.ToolbarTipConfig.<init>():void");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ToolbarTipConfig.class)) {
            return false;
        }
        ToolbarTipConfig toolbarTipConfig = (ToolbarTipConfig) ZeusTransformUtils.preCheckCast(other, ToolbarTipConfig.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.messageType, toolbarTipConfig.messageType) && kotlin.jvm.internal.l.a(this.expire, toolbarTipConfig.expire);
    }

    public int hashCode() {
        Number number = this.messageType;
        int hashCode = (number != null ? number.hashCode() : 0) * 31;
        Number number2 = this.expire;
        return hashCode + (number2 != null ? number2.hashCode() : 0);
    }

    public String toString() {
        return "ToolbarTipConfig(messageType=" + this.messageType + ", expire=" + this.expire + ")";
    }

    public ToolbarTipConfig(Number number, Number number2) {
        kotlin.jvm.internal.l.d(number, "messageType");
        kotlin.jvm.internal.l.d(number2, "expire");
        this.messageType = number;
        this.expire = number2;
    }

    public /* synthetic */ ToolbarTipConfig(Number number, Number number2, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (Number) ZeusTransformUtils.preCheckCast(-1, Number.class, "com.byted.broadcast.lite") : number, (i & 2) != 0 ? (Number) ZeusTransformUtils.preCheckCast(-1, Number.class, "com.byted.broadcast.lite") : number2);
    }

    /* renamed from: a, reason: from getter */
    public final Number getMessageType() {
        return this.messageType;
    }

    /* renamed from: b, reason: from getter */
    public final Number getExpire() {
        return this.expire;
    }
}
