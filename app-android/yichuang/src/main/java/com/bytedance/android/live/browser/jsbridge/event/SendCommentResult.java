package com.bytedance.android.live.browser.jsbridge.event;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: CommentEvents.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/event/SendCommentResult;", "Lcom/bytedance/android/live/browser/jsbridge/event/ICommentEvent;", "subject", "Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent;", "success", "", "(Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent;Z)V", "getSubject", "()Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent;", "getSuccess", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.event.t, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class SendCommentResult {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final ISendCommentEvent subject;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final boolean success;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, SendCommentResult.class)) {
            return false;
        }
        SendCommentResult sendCommentResult = (SendCommentResult) ZeusTransformUtils.preCheckCast(other, SendCommentResult.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.subject, sendCommentResult.subject) && this.success == sendCommentResult.success;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        ISendCommentEvent iSendCommentEvent = this.subject;
        int hashCode = (iSendCommentEvent != null ? iSendCommentEvent.hashCode() : 0) * 31;
        boolean z = this.success;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        return "SendCommentResult(subject=" + this.subject + ", success=" + this.success + ")";
    }

    public SendCommentResult(ISendCommentEvent iSendCommentEvent, boolean z) {
        ISendCommentEvent iSendCommentEvent2 = (ISendCommentEvent) ZeusTransformUtils.wrapperContextForParams(iSendCommentEvent, ISendCommentEvent.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iSendCommentEvent2, "subject");
        this.subject = iSendCommentEvent2;
        this.success = z;
    }

    /* renamed from: a, reason: from getter */
    public final ISendCommentEvent getSubject() {
        return this.subject;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }
}
