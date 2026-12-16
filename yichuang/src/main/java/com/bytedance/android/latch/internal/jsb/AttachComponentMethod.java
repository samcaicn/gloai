package com.bytedance.android.latch.internal.jsb;

import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.android.latch.internal.util.LatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import kotlin.n;
import kotlin.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AttachComponentMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0002H\u0002J\u0019\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0094\u0002J\b\u0010\u0014\u001a\u00020\u0007H\u0014R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/AttachComponentMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "stateHolder", "Lcom/bytedance/android/latch/internal/LatchStateHolder;", "onCall", "Lkotlin/Function0;", "", "(Lcom/bytedance/android/latch/internal/LatchStateHolder;Lkotlin/jvm/functions/Function0;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "handleError", "throwable", "", "handleResult", "result", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "Companion", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.jsb.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AttachComponentMethod extends com.bytedance.ies.web.jsbridge2.e<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2109a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Disposable f2110b;

    /* renamed from: c, reason: collision with root package name */
    private final LatchStateHolder f2111c;
    private final Function0<ab> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttachComponentMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lorg/json/JSONArray;", "path", "Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends m implements Function1<LatchStateHolder.a, JSONArray> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2112a = new b();

        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((LatchStateHolder.a) ZeusTransformUtils.preCheckCast(obj, LatchStateHolder.a.class, "com.byted.broadcast.lite"));
        }

        public final JSONArray a(LatchStateHolder.a aVar) {
            l.d(aVar, "path");
            LinkedList linkedList = new LinkedList();
            Iterator a2 = aVar.a().a();
            while (a2.hasNext()) {
                linkedList.addFirst(((LatchStateHolder.a) ZeusTransformUtils.preCheckCast(a2.next(), LatchStateHolder.a.class, "com.byted.broadcast.lite")).getF2099b());
            }
            return com.bytedance.android.latch.internal.util.b.a((List) ZeusTransformUtils.preCheckCast(linkedList, List.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttachComponentMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lorg/json/JSONObject;", "Lkotlin/ParameterName;", "name", "result", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* synthetic */ class c extends j implements Function1<JSONObject, ab> {
        c(AttachComponentMethod attachComponentMethod) {
            super(1, attachComponentMethod);
        }

        public final String getName() {
            return "handleResult";
        }

        public final kotlin.c.d getOwner() {
            return x.b(AttachComponentMethod.class);
        }

        public final String getSignature() {
            return "handleResult(Lorg/json/JSONObject;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(JSONObject jSONObject) {
            l.d(jSONObject, "p1");
            ((AttachComponentMethod) ZeusTransformUtils.preCheckCast(this.receiver, AttachComponentMethod.class, "com.byted.broadcast.lite")).a(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttachComponentMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "", "Lkotlin/ParameterName;", "name", "throwable", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* synthetic */ class d extends j implements Function1<Throwable, ab> {
        d(AttachComponentMethod attachComponentMethod) {
            super(1, attachComponentMethod);
        }

        public final String getName() {
            return "handleError";
        }

        public final kotlin.c.d getOwner() {
            return x.b(AttachComponentMethod.class);
        }

        public final String getSignature() {
            return "handleError(Ljava/lang/Throwable;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(Throwable th) {
            l.d(th, "p1");
            ((AttachComponentMethod) ZeusTransformUtils.preCheckCast(this.receiver, AttachComponentMethod.class, "com.byted.broadcast.lite")).a(th);
        }
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public AttachComponentMethod(LatchStateHolder latchStateHolder, Function0<ab> function0) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(latchStateHolder, "stateHolder");
        l.d(function02, "onCall");
        this.f2111c = latchStateHolder;
        this.d = function02;
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        l.d(jSONObject, "params");
        l.d(gVar, "context");
        this.f2110b = this.f2111c.d().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.latch.internal.jsb.b((Function1) ZeusTransformUtils.preCheckCast(new c((AttachComponentMethod) ZeusTransformUtils.preCheckCast(this, AttachComponentMethod.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.latch.internal.jsb.b((Function1) ZeusTransformUtils.preCheckCast(new d((AttachComponentMethod) ZeusTransformUtils.preCheckCast(this, AttachComponentMethod.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject) {
        finishWithResult(com.bytedance.android.latch.internal.util.b.a(com.bytedance.android.latch.internal.util.b.a((n<String, ? extends Object>[]) new n[]{t.a("latch_code", 1), t.a("jsb_paths", com.bytedance.android.latch.internal.util.b.a(kotlin.d.h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(this.f2111c.c(), Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(b.f2112a, Function1.class, "com.byted.broadcast.lite"))))}), jSONObject));
        this.d.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        LatchException a2 = LatchException.f2067a.a(th);
        finishWithResult(com.bytedance.android.latch.internal.util.b.a((n<String, ? extends Object>[]) new n[]{t.a("message", a2.getF2069c()), t.a("latch_code", Integer.valueOf(a2.getF2068b()))}));
        this.d.invoke();
    }

    public void onTerminate() {
        Disposable disposable = this.f2110b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* compiled from: AttachComponentMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/AttachComponentMethod$Companion;", "", "()V", "METHOD_NAME", "", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
