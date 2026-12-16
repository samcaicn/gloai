package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.browser.jsbridge.event.ISendCommentEvent;
import com.bytedance.android.live.browser.jsbridge.event.SendBarrageEvent;
import com.bytedance.android.live.browser.jsbridge.event.SendCommentResult;
import com.bytedance.android.live.browser.jsbridge.event.SendTextEvent;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: CommentMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002J\b\u0010\f\u001a\u00020\bH\u0014J\u001a\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e*\u00020\u0010H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/CommentMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/bytedance/android/live/browser/jsbridge/newmethods/CommentMethod$Params;", "", "()V", "methodTasks", "Lio/reactivex/disposables/CompositeDisposable;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "asMap", "", "", "Lorg/json/JSONObject;", "Params", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.t, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CommentMethod extends com.bytedance.ies.web.jsbridge2.e<Params, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final CompositeDisposable f3028a = new CompositeDisposable();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u001e\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u00040\u00012\u000e\u0010\u0005\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "", "it", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.t$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends kotlin.jvm.internal.m implements Function1<String, kotlin.n<? extends String, ? extends Object>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f3032a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(JSONObject jSONObject) {
            super(1);
            this.f3032a = jSONObject;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final kotlin.n<String, Object> a(String str) {
            return kotlin.t.a(str, this.f3032a.get(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/event/SendCommentResult;", "test", "com/bytedance/android/live/browser/jsbridge/newmethods/CommentMethod$invoke$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.t$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Predicate<SendCommentResult> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommentMethod f3033a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ISendCommentEvent f3034b;

        c(CommentMethod commentMethod, ISendCommentEvent iSendCommentEvent) {
            ISendCommentEvent iSendCommentEvent2 = (ISendCommentEvent) ZeusTransformUtils.wrapperContextForParams(iSendCommentEvent, ISendCommentEvent.class, "com.byted.broadcast.lite");
            this.f3033a = commentMethod;
            this.f3034b = iSendCommentEvent2;
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((SendCommentResult) ZeusTransformUtils.preCheckCast(obj, SendCommentResult.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(SendCommentResult sendCommentResult) {
            kotlin.jvm.internal.l.d(sendCommentResult, "it");
            return sendCommentResult.getSubject() == this.f3034b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommentMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/browser/jsbridge/event/SendCommentResult;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/browser/jsbridge/newmethods/CommentMethod$invoke$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.t$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<SendCommentResult> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CommentMethod f3035a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ISendCommentEvent f3036b;

        d(CommentMethod commentMethod, ISendCommentEvent iSendCommentEvent) {
            ISendCommentEvent iSendCommentEvent2 = (ISendCommentEvent) ZeusTransformUtils.wrapperContextForParams(iSendCommentEvent, ISendCommentEvent.class, "com.byted.broadcast.lite");
            this.f3035a = commentMethod;
            this.f3036b = iSendCommentEvent2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((SendCommentResult) ZeusTransformUtils.preCheckCast(obj, SendCommentResult.class, "com.byted.broadcast.lite"));
        }

        public final void a(SendCommentResult sendCommentResult) {
            if (sendCommentResult.getSuccess()) {
                this.f3035a.finishWithSuccess();
            } else {
                this.f3035a.finishWithFailure();
            }
        }
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((Params) ZeusTransformUtils.preCheckCast(obj, Params.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(Params params, com.bytedance.ies.web.jsbridge2.g gVar) {
        ISendCommentEvent.a aVar;
        Map<String, Object> a2;
        ISendCommentEvent iSendCommentEvent;
        kotlin.jvm.internal.l.d(params, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        String sender = params.getSender();
        if (sender != null && sender.hashCode() == 354670409 && sender.equals("lottery")) {
            aVar = ISendCommentEvent.a.Lottery;
        } else {
            aVar = ISendCommentEvent.a.Unknown;
        }
        JSONObject args = params.getArgs();
        if (args == null || (a2 = a(args)) == null) {
            a2 = kotlin.collections.ak.a();
        }
        String type = params.getType();
        int hashCode = type.hashCode();
        if (hashCode != -333150752) {
            if (hashCode == 3556653 && type.equals("text")) {
                iSendCommentEvent = (ISendCommentEvent) ZeusTransformUtils.preCheckCast(new SendTextEvent(params.getContent(), aVar, a2), ISendCommentEvent.class, "com.byted.broadcast.lite");
                com.bytedance.android.livesdk.ak.a a3 = com.bytedance.android.livesdk.ak.a.a();
                this.f3028a.add(a3.a(SendCommentResult.class).filter((Predicate) ZeusTransformUtils.preCheckCast(new c(this, iSendCommentEvent), Predicate.class, "com.byted.broadcast.lite")).firstElement().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(this, iSendCommentEvent), Consumer.class, "com.byted.broadcast.lite")));
                a3.a(iSendCommentEvent);
                return;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("unsupported comment type"), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (type.equals("barrage")) {
            iSendCommentEvent = (ISendCommentEvent) ZeusTransformUtils.preCheckCast(new SendBarrageEvent(params.getContent(), 0, aVar, a2), ISendCommentEvent.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.ak.a a32 = com.bytedance.android.livesdk.ak.a.a();
            this.f3028a.add(a32.a(SendCommentResult.class).filter((Predicate) ZeusTransformUtils.preCheckCast(new c(this, iSendCommentEvent), Predicate.class, "com.byted.broadcast.lite")).firstElement().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(this, iSendCommentEvent), Consumer.class, "com.byted.broadcast.lite")));
            a32.a(iSendCommentEvent);
            return;
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("unsupported comment type"), Throwable.class, "com.byted.broadcast.lite"));
    }

    public void onTerminate() {
        this.f3028a.dispose();
    }

    private final Map<String, Object> a(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        kotlin.jvm.internal.l.b(keys, "keys()");
        return kotlin.collections.ak.a(kotlin.d.h.c(kotlin.d.h.a(keys), (Function1) ZeusTransformUtils.preCheckCast(new b(jSONObject), Function1.class, "com.byted.broadcast.lite")));
    }

    /* compiled from: CommentMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/CommentMethod$Params;", "", "type", "", "content", "sender", "args", "Lorg/json/JSONObject;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "getArgs", "()Lorg/json/JSONObject;", "getContent", "()Ljava/lang/String;", "getSender", "getType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.t$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* data */ class Params {

        /* renamed from: a, reason: collision with root package name and from toString */
        @SerializedName("type")
        private final String type;

        /* renamed from: b, reason: collision with root package name and from toString */
        @SerializedName("content")
        private final String content;

        /* renamed from: c, reason: collision with root package name and from toString */
        @SerializedName("sender")
        private final String sender;

        /* renamed from: d, reason: from toString */
        @SerializedName("args")
        private final JSONObject args;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, Params.class)) {
                return false;
            }
            Params params = (Params) ZeusTransformUtils.preCheckCast(other, Params.class, "com.byted.broadcast.lite");
            return kotlin.jvm.internal.l.a(this.type, params.type) && kotlin.jvm.internal.l.a(this.content, params.content) && kotlin.jvm.internal.l.a(this.sender, params.sender) && kotlin.jvm.internal.l.a(this.args, params.args);
        }

        public int hashCode() {
            String str = this.type;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.content;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.sender;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            JSONObject jSONObject = this.args;
            return hashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
        }

        public String toString() {
            return "Params(type=" + this.type + ", content=" + this.content + ", sender=" + this.sender + ", args=" + this.args + ")";
        }

        public final String getType() {
            return this.type;
        }

        /* renamed from: a, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* renamed from: b, reason: from getter */
        public final String getSender() {
            return this.sender;
        }

        /* renamed from: c, reason: from getter */
        public final JSONObject getArgs() {
            return this.args;
        }
    }
}
