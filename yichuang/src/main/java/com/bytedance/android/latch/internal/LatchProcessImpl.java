package com.bytedance.android.latch.internal;

import android.content.Context;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.latch.Latch;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.internal.jsb.AttachComponentMethod;
import com.bytedance.android.latch.internal.jsb.MethodListenerStore;
import com.bytedance.android.latch.internal.jsb.WorkerBridgeImpl;
import com.bytedance.android.latch.internal.jsb.module.LatchInternalModule;
import com.bytedance.android.latch.internal.jsb.module.LynxLatchModule;
import com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule;
import com.bytedance.android.latch.internal.util.DisposableWrapper;
import com.bytedance.android.latch.internal.util.LatchException;
import com.bytedance.android.latch.internal.util.b;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.y;
import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.worker.IWorkerCallback;
import com.bytedance.vmsdk.worker.JsWorker;
import com.lynx.jsbridge.LynxModule;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: LatchProcessImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0019\b\u0000\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0002EFB%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ$\u0010-\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020.00H\u0016J \u00102\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0002J8\u00103\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010(\u001a\u00020)2\u0006\u0010\t\u001a\u00020\n2\u0006\u00104\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u00105\u001a\u000206H\u0016J\u0018\u00107\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u00108\u001a\u00020.H\u0014J\u0010\u00109\u001a\u00020.2\u0006\u0010:\u001a\u00020\bH\u0002J\u0010\u0010;\u001a\u00020.2\u0006\u0010:\u001a\u00020\bH\u0002J=\u0010<\u001a\u00020.2.\u0010=\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0?0>\"\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0?H\u0002¢\u0006\u0002\u0010@J\b\u0010A\u001a\u00020.H\u0002J\u0010\u0010B\u001a\u00020.2\u0006\u0010C\u001a\u00020,H\u0002J\f\u0010D\u001a\u00020\b*\u00020\bH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b#\u0010$R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchProcessImpl;", "Lcom/bytedance/android/latch/internal/util/DisposableWrapper;", "Lcom/bytedance/android/latch/Latch$Process;", "context", "Landroid/content/Context;", "options", "Lcom/bytedance/android/latch/LatchOptions;", "pageUrl", "", "dataHolder", "Lcom/bytedance/android/latch/Latch$DataHolder;", "(Landroid/content/Context;Lcom/bytedance/android/latch/LatchOptions;Ljava/lang/String;Lcom/bytedance/android/latch/Latch$DataHolder;)V", "bridgeImpl", "Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "getJsBridge2", "()Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "jsBridgeHolder", "Lcom/bytedance/android/latch/LatchOptions$JsBridgeHolder;", "jsWorker", "Lcom/bytedance/vmsdk/worker/JsWorker;", "lynxModuleCreation", "com/bytedance/android/latch/internal/LatchProcessImpl$lynxModuleCreation$2$1", "getLynxModuleCreation", "()Lcom/bytedance/android/latch/internal/LatchProcessImpl$lynxModuleCreation$2$1;", "lynxModuleCreation$delegate", "Lkotlin/Lazy;", "methodListenerStore", "Lcom/bytedance/android/latch/internal/jsb/MethodListenerStore;", "monitorWrapper", "Lcom/bytedance/android/latch/internal/LatchMonitorWrapper;", "pageCachePrefix", "getPageCachePrefix", "()Ljava/lang/String;", "pageCachePrefix$delegate", "readyToReceiveEvents", "", "stateHolder", "Lcom/bytedance/android/latch/internal/LatchStateHolder;", "stateSubject", "Lio/reactivex/subjects/BehaviorSubject;", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State;", "attachToHybridComponent", "", "updateListener", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "createJsBridgeHolder", "createJsWorker", "monitor", "createOrGetLynxModule", "Lcom/bytedance/android/latch/Latch$LynxModuleCreation;", "createStateHolder", "disposeActual", "handleError", NotificationCompat.CATEGORY_MESSAGE, "handleMessage", "loadScripts", "scripts", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)V", "onJsbCall", "transitState", "newState", "toCacheKey", "Companion", "State", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchProcessImpl extends DisposableWrapper implements Latch.d {

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final a f2070a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final CompositeDisposable f2071b;

    /* renamed from: c, reason: collision with root package name */
    private final MethodListenerStore f2072c;
    private final LatchMonitorWrapper d;
    private final LatchStateHolder e;
    private final WorkerBridgeImpl f;
    private final JsWorker g;
    private final BehaviorSubject<b> h;
    private final LatchOptions.a i;
    private boolean j;
    private final kotlin.g k;
    private final kotlin.g l;
    private final Context m;
    private final LatchOptions n;
    private final String o;

    private final l.AnonymousClass1 d() {
        return (l.AnonymousClass1) ZeusTransformUtils.preCheckCast(this.k.a(), l.AnonymousClass1.class, "com.byted.broadcast.lite");
    }

    private final String e() {
        return (String) ZeusTransformUtils.preCheckCast(this.l.a(), String.class, "com.byted.broadcast.lite");
    }

    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/latch/internal/jsb/AttachComponentMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements e.b {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LatchProcessImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.latch.internal.c$c$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.j implements Function0<ab> {
            AnonymousClass1(LatchProcessImpl latchProcessImpl) {
                super(0, latchProcessImpl);
            }

            public final String getName() {
                return "onJsbCall";
            }

            public final kotlin.c.d getOwner() {
                return x.b(LatchProcessImpl.class);
            }

            public final String getSignature() {
                return "onJsbCall()V";
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                ((LatchProcessImpl) ZeusTransformUtils.preCheckCast(this.receiver, LatchProcessImpl.class, "com.byted.broadcast.lite")).c();
            }
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final AttachComponentMethod a() {
            return new AttachComponentMethod(LatchProcessImpl.this.e, (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(LatchProcessImpl.this), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Predicate<JSONObject> {
        d() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(JSONObject jSONObject) {
            kotlin.jvm.internal.l.d(jSONObject, "it");
            return LatchProcessImpl.this.j;
        }
    }

    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<T> implements Consumer<JSONObject> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f2087a;

        e(Function1 function1) {
            this.f2087a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JSONObject jSONObject) {
            Function1 function1 = this.f2087a;
            kotlin.jvm.internal.l.b(jSONObject, "it");
            function1.invoke(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_MESSAGE, "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* synthetic */ class f extends kotlin.jvm.internal.j implements Function1<String, ab> {
        f(LatchProcessImpl latchProcessImpl) {
            super(1, latchProcessImpl);
        }

        public final String getName() {
            return "handleMessage";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LatchProcessImpl.class);
        }

        public final String getSignature() {
            return "handleMessage(Ljava/lang/String;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            kotlin.jvm.internal.l.d(str, "p1");
            ((LatchProcessImpl) ZeusTransformUtils.preCheckCast(this.receiver, LatchProcessImpl.class, "com.byted.broadcast.lite")).b(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "", "Lkotlin/ParameterName;", "name", NotificationCompat.CATEGORY_MESSAGE, "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final /* synthetic */ class g extends kotlin.jvm.internal.j implements Function1<String, ab> {
        g(LatchProcessImpl latchProcessImpl) {
            super(1, latchProcessImpl);
        }

        public final String getName() {
            return "handleError";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LatchProcessImpl.class);
        }

        public final String getSignature() {
            return "handleError(Ljava/lang/String;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            kotlin.jvm.internal.l.d(str, "p1");
            ((LatchProcessImpl) ZeusTransformUtils.preCheckCast(this.receiver, LatchProcessImpl.class, "com.byted.broadcast.lite")).c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h extends kotlin.jvm.internal.m implements Function0<ab> {
        h() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LatchProcessImpl.this.a((b) ZeusTransformUtils.preCheckCast(b.d.f2084a, b.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i extends kotlin.jvm.internal.m implements Function0<ab> {
        i() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            LatchProcessImpl.this.d.d();
            LatchProcessImpl.this.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/latch/internal/util/LatchException;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j extends kotlin.jvm.internal.m implements Function1<LatchException, ab> {
        j() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LatchException) ZeusTransformUtils.preCheckCast(obj, LatchException.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(LatchException latchException) {
            kotlin.jvm.internal.l.d(latchException, "it");
            LatchProcessImpl.this.a((b) ZeusTransformUtils.preCheckCast(new b.C0073b(latchException), b.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0004\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchProcessImpl$State;", "", "ordinal", "", "(I)V", "compareTo", "other", "Evaluating", "Failed", "Loading", "Returned", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State$Loading;", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State$Failed;", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State$Evaluating;", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State$Returned;", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        private final int f2080a;

        /* compiled from: LatchProcessImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchProcessImpl$State$Loading;", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State;", "()V", "lib_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.latch.internal.c$b$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class c extends b {

            /* renamed from: a, reason: collision with root package name */
            public static final c f2083a = new c();

            private c() {
                super(0, null);
            }
        }

        private b(int i) {
            this.f2080a = i;
        }

        public /* synthetic */ b(int i, kotlin.jvm.internal.g gVar) {
            this(i);
        }

        /* compiled from: LatchProcessImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchProcessImpl$State$Failed;", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State;", "exception", "Lcom/bytedance/android/latch/internal/util/LatchException;", "(Lcom/bytedance/android/latch/internal/util/LatchException;)V", "getException", "()Lcom/bytedance/android/latch/internal/util/LatchException;", "lib_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.latch.internal.c$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0073b extends b {

            /* renamed from: a, reason: collision with root package name */
            private final LatchException f2082a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0073b(LatchException latchException) {
                super(1, null);
                kotlin.jvm.internal.l.d(latchException, "exception");
                this.f2082a = latchException;
            }

            /* renamed from: a, reason: from getter */
            public final LatchException getF2082a() {
                return this.f2082a;
            }
        }

        /* compiled from: LatchProcessImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchProcessImpl$State$Evaluating;", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State;", "()V", "lib_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.latch.internal.c$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a extends b {

            /* renamed from: a, reason: collision with root package name */
            public static final a f2081a = new a();

            private a() {
                super(2, null);
            }
        }

        /* compiled from: LatchProcessImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchProcessImpl$State$Returned;", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State;", "()V", "lib_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.latch.internal.c$b$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class d extends b {

            /* renamed from: a, reason: collision with root package name */
            public static final d f2084a = new d();

            private d() {
                super(3, null);
            }
        }
    }

    public LatchProcessImpl(Context context, LatchOptions latchOptions, String str, Latch.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Latch.b bVar2 = (Latch.b) ZeusTransformUtils.wrapperContextForParams(bVar, Latch.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(latchOptions, "options");
        kotlin.jvm.internal.l.d(str, "pageUrl");
        kotlin.jvm.internal.l.d(bVar2, "dataHolder");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.m = wrapperContext;
        this.n = latchOptions;
        this.o = str;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f2071b = compositeDisposable;
        MethodListenerStore methodListenerStore = new MethodListenerStore();
        this.f2072c = methodListenerStore;
        LatchMonitorWrapper latchMonitorWrapper = new LatchMonitorWrapper(str, latchOptions.getF2052c(), latchOptions.getF2050a());
        this.d = latchMonitorWrapper;
        LatchStateHolder a2 = a(methodListenerStore, compositeDisposable);
        this.e = a2;
        WorkerBridgeImpl workerBridgeImpl = new WorkerBridgeImpl(wrapperContext, latchOptions, str, methodListenerStore);
        this.f = workerBridgeImpl;
        this.g = a(wrapperContext, workerBridgeImpl, a2, bVar2, latchMonitorWrapper, latchOptions);
        BehaviorSubject<b> createDefault = BehaviorSubject.createDefault(b.c.f2083a);
        kotlin.jvm.internal.l.b(createDefault, "BehaviorSubject.createDefault(State.Loading)");
        this.h = createDefault;
        this.i = a(latchOptions, wrapperContext, workerBridgeImpl);
        com.bytedance.android.latch.internal.util.b.a(Single.zip((SingleSource) ZeusTransformUtils.preCheckCast(Single.create((SingleOnSubscribe) ZeusTransformUtils.preCheckCast(new SingleOnSubscribe<T>() { // from class: com.bytedance.android.latch.internal.c.1
            public final void subscribe(SingleEmitter<String> singleEmitter) {
                SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(singleEmitter2, "emitter");
                try {
                    LatchProcessImpl.this.n.getF().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LatchProcessImpl.this.m, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (LatchOptions.d.a) ZeusTransformUtils.preCheckCast(new LatchOptions.d.a_.C0072a(LatchProcessImpl.this.o), LatchOptions.d.a_.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new b.a(singleEmitter2), Function1.class, "com.byted.broadcast.lite"));
                } catch (Throwable th) {
                    singleEmitter2.onError(th);
                }
            }
        }, SingleOnSubscribe.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).onErrorReturn((Function) ZeusTransformUtils.preCheckCast(new Function<Throwable, String>() { // from class: com.bytedance.android.latch.internal.c.2
            public final String a(Throwable th) {
                kotlin.jvm.internal.l.d(th, "it");
                return "";
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }, Function.class, "com.byted.broadcast.lite")), SingleSource.class, "com.byted.broadcast.lite"), (SingleSource) ZeusTransformUtils.preCheckCast(Single.create((SingleOnSubscribe) ZeusTransformUtils.preCheckCast(new SingleOnSubscribe<T>() { // from class: com.bytedance.android.latch.internal.c.3
            public final void subscribe(SingleEmitter<String> singleEmitter) {
                SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(singleEmitter2, "emitter");
                try {
                    LatchProcessImpl.this.n.getF().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LatchProcessImpl.this.m, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (LatchOptions.d.a) ZeusTransformUtils.preCheckCast(new LatchOptions.d.a_.b(LatchProcessImpl.this.o), LatchOptions.d.a_.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new b.a(singleEmitter2), Function1.class, "com.byted.broadcast.lite"));
                } catch (Throwable th) {
                    singleEmitter2.onError(th);
                }
            }
        }, SingleOnSubscribe.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).onErrorReturn((Function) ZeusTransformUtils.preCheckCast(new Function<Throwable, String>() { // from class: com.bytedance.android.latch.internal.c.4
            public final String a(Throwable th) {
                kotlin.jvm.internal.l.d(th, "it");
                return "";
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }, Function.class, "com.byted.broadcast.lite")), SingleSource.class, "com.byted.broadcast.lite"), (BiFunction) ZeusTransformUtils.preCheckCast(new BiFunction<String, String, n<? extends String, ? extends String>>() { // from class: com.bytedance.android.latch.internal.c.5
            public /* synthetic */ Object apply(Object obj, Object obj2) {
                return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            }

            public final n<String, String> a(String str2, String str3) {
                kotlin.jvm.internal.l.d(str2, "t1");
                kotlin.jvm.internal.l.d(str3, "t2");
                if (!(!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")))) {
                    n nVar = new n(-1001, "failed to load init script");
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new LatchException(((Number) ZeusTransformUtils.preCheckCast(nVar.c(), Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(nVar.d(), String.class, "com.byted.broadcast.lite"), null, 4, null), Throwable.class, "com.byted.broadcast.lite"));
                }
                if (!(!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite")))) {
                    n nVar2 = new n(-1002, "failed to load prefetch script");
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new LatchException(((Number) ZeusTransformUtils.preCheckCast(nVar2.c(), Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(nVar2.d(), String.class, "com.byted.broadcast.lite"), null, 4, null), Throwable.class, "com.byted.broadcast.lite"));
                }
                return new n<>(str2, str3);
            }
        }, BiFunction.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<n<? extends String, ? extends String>>() { // from class: com.bytedance.android.latch.internal.c.6
            public /* synthetic */ void accept(Object obj) {
                a((n) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
            }

            public final void a(n<String, String> nVar) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(nVar.c(), String.class, "com.byted.broadcast.lite");
                String str3 = (String) ZeusTransformUtils.preCheckCast(nVar.d(), String.class, "com.byted.broadcast.lite");
                LatchProcessImpl.this.a((b) ZeusTransformUtils.preCheckCast(b.a.f2081a, b.class, "com.byted.broadcast.lite"));
                LatchProcessImpl.this.a((n<String, String>[]) new n[]{t.a("NativeModules.get('latch').readyToRunScript()", (Object) null), t.a(str2, LatchProcessImpl.this.a("init.js")), t.a("NativeModules.get('latch').initJsFinished()", (Object) null), t.a(str3, LatchProcessImpl.this.a("prefetch.js"))});
            }
        }, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.latch.internal.c.7
            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Throwable th) {
                LatchProcessImpl latchProcessImpl = LatchProcessImpl.this;
                LatchException.a aVar = LatchException.f2067a;
                kotlin.jvm.internal.l.b(th, "throwable");
                latchProcessImpl.a((b) ZeusTransformUtils.preCheckCast(new b.C0073b(aVar.a(th)), b.class, "com.byted.broadcast.lite"));
                LatchProcessImpl.this.n.getF2050a().d("failed to load latch process", th);
            }
        }, Consumer.class, "com.byted.broadcast.lite")), compositeDisposable);
        this.k = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new l(), Function0.class, "com.byted.broadcast.lite"));
        this.l = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new m(), Function0.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.latch.Latch.d
    public void a(y yVar, Function1<? super JSONObject, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(yVar, "jsBridge2");
        kotlin.jvm.internal.l.d(function12, "updateListener");
        yVar.a("latchAttachComponent", (e.b) ZeusTransformUtils.preCheckCast(new c(), e.b.class, "com.byted.broadcast.lite"));
        com.bytedance.android.latch.internal.util.b.a(this.e.a().filter((Predicate) ZeusTransformUtils.preCheckCast(new d(), Predicate.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(function12), Consumer.class, "com.byted.broadcast.lite")), this.f2071b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        this.j = true;
    }

    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/latch/internal/LatchProcessImpl$lynxModuleCreation$2$1", "invoke", "()Lcom/bytedance/android/latch/internal/LatchProcessImpl$lynxModuleCreation$2$1;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<AnonymousClass1> {
        l() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.latch.internal.c$l$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new Latch.c() { // from class: com.bytedance.android.latch.internal.c.l.1
                @Override // com.bytedance.android.latch.Latch.c
                public String a() {
                    return "latch";
                }

                /* compiled from: LatchProcessImpl.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
                /* renamed from: com.bytedance.android.latch.internal.c$l$1$a */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final /* synthetic */ class a extends kotlin.jvm.internal.j implements Function0<ab> {
                    a(LatchProcessImpl latchProcessImpl) {
                        super(0, latchProcessImpl);
                    }

                    public final String getName() {
                        return "onJsbCall";
                    }

                    public final kotlin.c.d getOwner() {
                        return x.b(LatchProcessImpl.class);
                    }

                    public final String getSignature() {
                        return "onJsbCall()V";
                    }

                    public /* synthetic */ Object invoke() {
                        a();
                        return ab.a;
                    }

                    public final void a() {
                        ((LatchProcessImpl) ZeusTransformUtils.preCheckCast(this.receiver, LatchProcessImpl.class, "com.byted.broadcast.lite")).c();
                    }
                }

                @Override // com.bytedance.android.latch.Latch.c
                public Class<? extends LynxModule> b() {
                    return LynxLatchModule.class;
                }

                @Override // com.bytedance.android.latch.Latch.c
                public Object c() {
                    return new LynxLatchModule.a(LatchProcessImpl.this.e, (Function0) ZeusTransformUtils.preCheckCast(new a(LatchProcessImpl.this), Function0.class, "com.byted.broadcast.lite"));
                }
            };
        }
    }

    @Override // com.bytedance.android.latch.Latch.d
    public Latch.c a() {
        return (Latch.c) ZeusTransformUtils.preCheckCast(d(), Latch.c.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.latch.internal.util.DisposableWrapper
    public void b() {
        this.f2071b.dispose();
        this.i.a();
        this.g.terminate();
    }

    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class m extends kotlin.jvm.internal.m implements Function0<String> {
        m() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            Uri parse = Uri.parse(LatchProcessImpl.this.o);
            Uri.Builder builder = new Uri.Builder();
            kotlin.jvm.internal.l.b(parse, "it");
            return builder.scheme(parse.getScheme()).authority(parse.getAuthority()).path(parse.getPath()).build().toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        return e() + '/' + str;
    }

    private final JsWorker a(Context context, WorkerBridgeImpl workerBridgeImpl, LatchStateHolder latchStateHolder, Latch.b bVar, LatchMonitorWrapper latchMonitorWrapper, LatchOptions latchOptions) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Latch.b bVar2 = (Latch.b) ZeusTransformUtils.wrapperContextForParams(bVar, Latch.b.class, "com.byted.broadcast.lite");
        JSModuleManager jSModuleManager = new JSModuleManager(context2);
        jSModuleManager.registerModule("bridge", WorkerBridgeModule.class, new WorkerBridgeModule.b(workerBridgeImpl, latchStateHolder));
        jSModuleManager.registerModule("latch", LatchInternalModule.class, new LatchInternalModule.a(latchOptions.getF2050a(), latchStateHolder, bVar2, latchMonitorWrapper));
        JsWorker jsWorker = new JsWorker(jSModuleManager, JsWorker.EngineType.QUICKJS);
        workerBridgeImpl.a(jsWorker);
        final Function1 function1 = (Function1) ZeusTransformUtils.preCheckCast(new f((LatchProcessImpl) ZeusTransformUtils.preCheckCast(this, LatchProcessImpl.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite");
        jsWorker.setOnMessageCallback((IWorkerCallback) ZeusTransformUtils.preCheckCast(new IWorkerCallback(function1) { // from class: com.bytedance.android.latch.internal.LatchProcessImpl$sam$i$com_bytedance_vmsdk_worker_IWorkerCallback$0

            /* renamed from: a, reason: collision with root package name */
            private final /* synthetic */ Function1 f2054a;

            {
                this.f2054a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            }

            public final /* synthetic */ void execute(String str) {
                l.b(this.f2054a.invoke(str), "invoke(...)");
            }
        }, IWorkerCallback.class, "com.byted.broadcast.lite"));
        final Function1 function12 = (Function1) ZeusTransformUtils.preCheckCast(new g((LatchProcessImpl) ZeusTransformUtils.preCheckCast(this, LatchProcessImpl.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite");
        jsWorker.setOnErrorCallback((IWorkerCallback) ZeusTransformUtils.preCheckCast(new IWorkerCallback(function12) { // from class: com.bytedance.android.latch.internal.LatchProcessImpl$sam$i$com_bytedance_vmsdk_worker_IWorkerCallback$0

            /* renamed from: a, reason: collision with root package name */
            private final /* synthetic */ Function1 f2054a;

            {
                this.f2054a = (Function1) ZeusTransformUtils.wrapperContextForParams(function12, Function1.class, "com.byted.broadcast.lite");
            }

            public final /* synthetic */ void execute(String str) {
                l.b(this.f2054a.invoke(str), "invoke(...)");
            }
        }, IWorkerCallback.class, "com.byted.broadcast.lite"));
        return jsWorker;
    }

    private final LatchStateHolder a(MethodListenerStore methodListenerStore, CompositeDisposable compositeDisposable) {
        return (LatchStateHolder) ZeusTransformUtils.preCheckCast(com.bytedance.android.latch.internal.util.b.a((Disposable) ZeusTransformUtils.preCheckCast(new LatchStateHolder(methodListenerStore, (Function0) ZeusTransformUtils.preCheckCast(new h(), Function0.class, "com.byted.broadcast.lite"), (Function0) ZeusTransformUtils.preCheckCast(new i(), Function0.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new j(), Function1.class, "com.byted.broadcast.lite"), (Function0) ZeusTransformUtils.preCheckCast(new k(), Function0.class, "com.byted.broadcast.lite")), Disposable.class, "com.byted.broadcast.lite"), compositeDisposable), LatchStateHolder.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k extends kotlin.jvm.internal.m implements Function0<b> {
        k() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            Object value = LatchProcessImpl.this.h.getValue();
            if (value != null) {
                return (b) ZeusTransformUtils.preCheckCast(value, b.class, "com.byted.broadcast.lite");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Required value was null.".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private final LatchOptions.a a(LatchOptions latchOptions, Context context, WorkerBridgeImpl workerBridgeImpl) {
        return (LatchOptions.a) ZeusTransformUtils.preCheckCast(latchOptions.b().invoke((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), workerBridgeImpl), LatchOptions.a.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(n<String, String>... nVarArr) {
        JsWorker jsWorker = this.g;
        for (n<String, String> nVar : nVarArr) {
            String str = (String) ZeusTransformUtils.preCheckCast(nVar.c(), String.class, "com.byted.broadcast.lite");
            jsWorker.evaluateJavaScript(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(b bVar) {
        Object value = this.h.getValue();
        if (value == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Required value was null.".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(value, b.C0073b.class)) {
            return;
        }
        this.h.onNext(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        LatchOptions.b.a.b(this.n.getF2050a(), str, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        this.d.a(-1, str, ak.a());
    }

    /* compiled from: LatchProcessImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchProcessImpl$Companion;", "", "()V", "OCCASION_HANDLE_ERROR", "", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
