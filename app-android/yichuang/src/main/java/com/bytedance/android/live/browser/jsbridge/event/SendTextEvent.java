package com.bytedance.android.live.browser.jsbridge.event;

import com.bytedance.android.live.browser.jsbridge.event.ISendCommentEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: CommentEvents.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0002\u0010\tR\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/event/SendTextEvent;", "Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent;", "content", "", "sender", "Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;", "args", "", "", "(Ljava/lang/String;Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;Ljava/util/Map;)V", "getArgs", "()Ljava/util/Map;", "getContent", "()Ljava/lang/String;", "getSender", "()Lcom/bytedance/android/live/browser/jsbridge/event/ISendCommentEvent$Sender;", "livebase_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.event.u, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SendTextEvent implements ISendCommentEvent {

    /* renamed from: a, reason: collision with root package name */
    private final String f2651a;

    /* renamed from: b, reason: collision with root package name */
    private final ISendCommentEvent.a f2652b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, Object> f2653c;

    public SendTextEvent(String str, ISendCommentEvent.a aVar, Map<String, ? extends Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "content");
        kotlin.jvm.internal.l.d(aVar, "sender");
        kotlin.jvm.internal.l.d(map2, "args");
        this.f2651a = str;
        this.f2652b = aVar;
        this.f2653c = map2;
    }

    /* renamed from: a, reason: from getter */
    public final String getF2651a() {
        return this.f2651a;
    }

    /* renamed from: b, reason: from getter */
    public ISendCommentEvent.a getF2652b() {
        return this.f2652b;
    }

    public Map<String, Object> c() {
        return this.f2653c;
    }
}
