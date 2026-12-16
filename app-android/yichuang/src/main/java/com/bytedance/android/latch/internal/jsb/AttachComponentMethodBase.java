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

/* compiled from: AttachComponentMethodBase.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\u0010\nJ\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\tH\u0002J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0006R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/AttachComponentMethodBase;", "", "stateHolder", "Lcom/bytedance/android/latch/internal/LatchStateHolder;", "onCall", "Lkotlin/Function0;", "", "finishWithResult", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "(Lcom/bytedance/android/latch/internal/LatchStateHolder;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "handleError", "throwable", "", "handleResult", "result", "invoke", "release", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.jsb.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AttachComponentMethodBase {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f2114a;

    /* renamed from: b, reason: collision with root package name */
    private final LatchStateHolder f2115b;

    /* renamed from: c, reason: collision with root package name */
    private final Function0<ab> f2116c;
    private final Function1<JSONObject, ab> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttachComponentMethodBase.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lorg/json/JSONArray;", "path", "Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends m implements Function1<LatchStateHolder.a, JSONArray> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2117a = new a();

        a() {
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

    /* compiled from: AttachComponentMethodBase.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lorg/json/JSONObject;", "Lkotlin/ParameterName;", "name", "result", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final /* synthetic */ class b extends j implements Function1<JSONObject, ab> {
        b(AttachComponentMethodBase attachComponentMethodBase) {
            super(1, attachComponentMethodBase);
        }

        public final String getName() {
            return "handleResult";
        }

        public final kotlin.c.d getOwner() {
            return x.b(AttachComponentMethodBase.class);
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
            ((AttachComponentMethodBase) ZeusTransformUtils.preCheckCast(this.receiver, AttachComponentMethodBase.class, "com.byted.broadcast.lite")).a(jSONObject);
        }
    }

    /* compiled from: AttachComponentMethodBase.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "", "Lkotlin/ParameterName;", "name", "throwable", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final /* synthetic */ class c extends j implements Function1<Throwable, ab> {
        c(AttachComponentMethodBase attachComponentMethodBase) {
            super(1, attachComponentMethodBase);
        }

        public final String getName() {
            return "handleError";
        }

        public final kotlin.c.d getOwner() {
            return x.b(AttachComponentMethodBase.class);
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
            ((AttachComponentMethodBase) ZeusTransformUtils.preCheckCast(this.receiver, AttachComponentMethodBase.class, "com.byted.broadcast.lite")).a(th);
        }
    }

    public AttachComponentMethodBase(LatchStateHolder latchStateHolder, Function0<ab> function0, Function1<? super JSONObject, ab> function1) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        Function1<JSONObject, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(latchStateHolder, "stateHolder");
        l.d(function02, "onCall");
        l.d(function12, "finishWithResult");
        this.f2115b = latchStateHolder;
        this.f2116c = function02;
        this.d = function12;
    }

    public final void a() {
        this.f2114a = this.f2115b.d().subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d((Function1) ZeusTransformUtils.preCheckCast(new b((AttachComponentMethodBase) ZeusTransformUtils.preCheckCast(this, AttachComponentMethodBase.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d((Function1) ZeusTransformUtils.preCheckCast(new c((AttachComponentMethodBase) ZeusTransformUtils.preCheckCast(this, AttachComponentMethodBase.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void b() {
        Disposable disposable = this.f2114a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONObject jSONObject) {
        this.d.invoke(com.bytedance.android.latch.internal.util.b.a(com.bytedance.android.latch.internal.util.b.a((n<String, ? extends Object>[]) new n[]{t.a("latch_code", 1), t.a("jsb_paths", com.bytedance.android.latch.internal.util.b.a(kotlin.d.h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(this.f2115b.c(), Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(a.f2117a, Function1.class, "com.byted.broadcast.lite"))))}), jSONObject));
        this.f2116c.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        LatchException a2 = LatchException.f2067a.a(th);
        this.d.invoke(com.bytedance.android.latch.internal.util.b.a((n<String, ? extends Object>[]) new n[]{t.a("message", a2.getF2069c()), t.a("latch_code", Integer.valueOf(a2.getF2068b()))}));
        this.f2116c.invoke();
    }
}
