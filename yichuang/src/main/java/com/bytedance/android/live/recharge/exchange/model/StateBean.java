package com.bytedance.android.live.recharge.exchange.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: StateBean.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/recharge/exchange/model/StateBean;", "", "status", "", "message", "", "(ILjava/lang/Throwable;)V", "getMessage", "()Ljava/lang/Throwable;", "getStatus", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.exchange.model.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class StateBean {

    /* renamed from: a, reason: from toString */
    private final int status;

    /* renamed from: b, reason: from toString */
    private final Throwable message;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, StateBean.class)) {
            return false;
        }
        StateBean stateBean = (StateBean) ZeusTransformUtils.preCheckCast(other, StateBean.class, "com.byted.broadcast.lite");
        return this.status == stateBean.status && l.a(this.message, stateBean.message);
    }

    public int hashCode() {
        int i = this.status * 31;
        Throwable th = this.message;
        return i + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "StateBean(status=" + this.status + ", message=" + this.message + ")";
    }

    public StateBean(int i, Throwable th) {
        this.status = i;
        this.message = th;
    }

    /* renamed from: a, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public /* synthetic */ StateBean(int i, Throwable th, int i2, g gVar) {
        this(i, (i2 & 2) != 0 ? (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite") : th);
    }

    /* renamed from: b, reason: from getter */
    public final Throwable getMessage() {
        return this.message;
    }
}
