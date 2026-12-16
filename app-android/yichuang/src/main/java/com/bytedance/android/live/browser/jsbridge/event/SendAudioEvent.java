package com.bytedance.android.live.browser.jsbridge.event;

import com.bytedance.android.live.browser.jsbridge.event.ISendCommentEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: CommentEvents.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/event/SendAudioEvent;", "Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent;", "filePath", "", "sender", "Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;", "args", "", "", "(Ljava/lang/String;Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;Ljava/util/Map;)V", "getArgs", "()Ljava/util/Map;", "getFilePath", "()Ljava/lang/String;", "getSender", "()Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.event.r, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class SendAudioEvent implements ISendCommentEvent {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final String filePath;

    /* renamed from: b, reason: collision with root package name */
    private final ISendCommentEvent.a f2644b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, Object> f2645c;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, SendAudioEvent.class)) {
            return false;
        }
        SendAudioEvent sendAudioEvent = (SendAudioEvent) ZeusTransformUtils.preCheckCast(other, SendAudioEvent.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.filePath, sendAudioEvent.filePath) && kotlin.jvm.internal.l.a(getF2644b(), sendAudioEvent.getF2644b()) && kotlin.jvm.internal.l.a(b(), sendAudioEvent.b());
    }

    public int hashCode() {
        String str = this.filePath;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        ISendCommentEvent.a f2644b = getF2644b();
        int hashCode2 = (hashCode + (f2644b != null ? f2644b.hashCode() : 0)) * 31;
        Map<String, Object> b2 = b();
        return hashCode2 + (b2 != null ? b2.hashCode() : 0);
    }

    public String toString() {
        return "SendAudioEvent(filePath=" + this.filePath + ", sender=" + getF2644b() + ", args=" + b() + ")";
    }

    public SendAudioEvent(String str, ISendCommentEvent.a aVar, Map<String, ? extends Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "filePath");
        kotlin.jvm.internal.l.d(aVar, "sender");
        kotlin.jvm.internal.l.d(map2, "args");
        this.filePath = str;
        this.f2644b = aVar;
        this.f2645c = map2;
    }

    /* renamed from: a, reason: from getter */
    public ISendCommentEvent.a getF2644b() {
        return this.f2644b;
    }

    public Map<String, Object> b() {
        return this.f2645c;
    }
}
