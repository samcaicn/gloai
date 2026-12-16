package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: SendGiftErrorEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J+\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/event/SendGiftErrorEvent;", "", "throwable", "", "runnable", "Ljava/lang/Runnable;", "allowCharge", "", "(Ljava/lang/Throwable;Ljava/lang/Runnable;I)V", "getAllowCharge", "()I", "getRunnable", "()Ljava/lang/Runnable;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "livebase_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.event.ar, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class SendGiftErrorEvent {

    /* renamed from: a, reason: from toString */
    private final Throwable throwable;

    /* renamed from: b, reason: from toString */
    private final Runnable runnable;

    /* renamed from: c, reason: from toString */
    private final int allowCharge;

    public SendGiftErrorEvent() {
        this(null, null, 0, 7, null);
    }

    public SendGiftErrorEvent(Throwable th, Runnable runnable) {
        this(th, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, SendGiftErrorEvent.class)) {
            return false;
        }
        SendGiftErrorEvent sendGiftErrorEvent = (SendGiftErrorEvent) ZeusTransformUtils.preCheckCast(other, SendGiftErrorEvent.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.throwable, sendGiftErrorEvent.throwable) && kotlin.jvm.internal.l.a(this.runnable, sendGiftErrorEvent.runnable) && this.allowCharge == sendGiftErrorEvent.allowCharge;
    }

    public int hashCode() {
        Throwable th = this.throwable;
        int hashCode = (th != null ? th.hashCode() : 0) * 31;
        Runnable runnable = this.runnable;
        return ((hashCode + (runnable != null ? runnable.hashCode() : 0)) * 31) + this.allowCharge;
    }

    public String toString() {
        return "SendGiftErrorEvent(throwable=" + this.throwable + ", runnable=" + this.runnable + ", allowCharge=" + this.allowCharge + ")";
    }

    public SendGiftErrorEvent(Throwable th, Runnable runnable, int i) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        this.throwable = th;
        this.runnable = runnable2;
        this.allowCharge = i;
    }

    public /* synthetic */ SendGiftErrorEvent(Throwable th, Runnable runnable, int i, int i2, kotlin.jvm.internal.g gVar) {
        this((i2 & 1) != 0 ? (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite") : th, (i2 & 2) != 0 ? (Runnable) ZeusTransformUtils.preCheckCast((Object) null, Runnable.class, "com.byted.broadcast.lite") : (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 1 : i);
    }

    /* renamed from: a, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    /* renamed from: b, reason: from getter */
    public final Runnable getRunnable() {
        return this.runnable;
    }
}
