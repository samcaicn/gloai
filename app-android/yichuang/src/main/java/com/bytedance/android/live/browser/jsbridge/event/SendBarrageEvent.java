package com.bytedance.android.live.browser.jsbridge.event;

import com.bytedance.android.live.browser.jsbridge.event.ISendCommentEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: CommentEvents.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/event/SendBarrageEvent;", "Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent;", "content", "", "style", "", "sender", "Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;", "args", "", "", "(Ljava/lang/String;ILcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;Ljava/util/Map;)V", "getArgs", "()Ljava/util/Map;", "getContent", "()Ljava/lang/String;", "getSender", "()Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;", "getStyle", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.event.s, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class SendBarrageEvent implements ISendCommentEvent {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final String content;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final int style;

    /* renamed from: c, reason: collision with root package name */
    private final ISendCommentEvent.a f2648c;
    private final Map<String, Object> d;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, SendBarrageEvent.class)) {
            return false;
        }
        SendBarrageEvent sendBarrageEvent = (SendBarrageEvent) ZeusTransformUtils.preCheckCast(other, SendBarrageEvent.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.content, sendBarrageEvent.content) && this.style == sendBarrageEvent.style && kotlin.jvm.internal.l.a(getF2648c(), sendBarrageEvent.getF2648c()) && kotlin.jvm.internal.l.a(d(), sendBarrageEvent.d());
    }

    public int hashCode() {
        String str = this.content;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.style) * 31;
        ISendCommentEvent.a f2648c = getF2648c();
        int hashCode2 = (hashCode + (f2648c != null ? f2648c.hashCode() : 0)) * 31;
        Map<String, Object> d = d();
        return hashCode2 + (d != null ? d.hashCode() : 0);
    }

    public String toString() {
        return "SendBarrageEvent(content=" + this.content + ", style=" + this.style + ", sender=" + getF2648c() + ", args=" + d() + ")";
    }

    public SendBarrageEvent(String str, int i, ISendCommentEvent.a aVar, Map<String, ? extends Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "content");
        kotlin.jvm.internal.l.d(aVar, "sender");
        kotlin.jvm.internal.l.d(map2, "args");
        this.content = str;
        this.style = i;
        this.f2648c = aVar;
        this.d = map2;
    }

    /* renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* renamed from: b, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    /* renamed from: c, reason: from getter */
    public ISendCommentEvent.a getF2648c() {
        return this.f2648c;
    }

    public Map<String, Object> d() {
        return this.d;
    }
}
