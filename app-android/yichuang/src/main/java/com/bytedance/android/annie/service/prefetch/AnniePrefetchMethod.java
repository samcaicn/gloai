package com.bytedance.android.annie.service.prefetch;

import android.view.View;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.bridge.BridgePiperDataOptimization;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.annie.param.r;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.latch.LatchUtils;
import com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.annie.service.prefetch.lynx.IInternalLynxService;
import com.bytedance.android.annie.service.prefetch.lynx.ILynxOperationService;
import com.bytedance.android.annie.service.setting.d;
import com.bytedance.android.latch.misc.LatchView;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.IPrefetchMethodStub;
import com.bytedance.ies.tools.prefetch.IPrefetchResultListener;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import kotlin.n;
import org.json.JSONObject;

/* compiled from: AnniePrefetchMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0010\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0002J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002J\u0019\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001cH\u0094\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0014J\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/AnniePrefetchMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "processor", "Lcom/bytedance/android/annie/service/prefetch/AnniePrefetchProcessor;", "(Lcom/bytedance/android/annie/service/prefetch/AnniePrefetchProcessor;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "hybridView", "Landroid/view/View;", "lynxOperationService", "Lcom/bytedance/android/annie/service/prefetch/lynx/ILynxOperationService;", "getLynxOperationService", "()Lcom/bytedance/android/annie/service/prefetch/lynx/ILynxOperationService;", "params", "resultListener", "com/bytedance/android/annie/service/prefetch/AnniePrefetchMethod$resultListener$1", "Lcom/bytedance/android/annie/service/prefetch/AnniePrefetchMethod$resultListener$1;", "stub", "Lcom/bytedance/ies/tools/prefetch/IPrefetchMethodStub;", "timingSession", "Lcom/bytedance/android/annie/bridge/FetchTimingSession;", "finishWithResultAndTiming", "", "response", "handleJSCallback", "invoke", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "reportPrefetchCallbackDuration", "()Lkotlin/Unit;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnniePrefetchMethod extends e<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f1737a;

    /* renamed from: b, reason: collision with root package name */
    private View f1738b;

    /* renamed from: c, reason: collision with root package name */
    private CompositeDisposable f1739c;
    private k d;
    private FetchTimingSession e;
    private final c f;
    private final AnniePrefetchProcessor g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<JSONObject> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f1741b;

        a(JSONObject jSONObject) {
            this.f1741b = jSONObject;
        }

        public /* synthetic */ void accept(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JSONObject jSONObject) {
            AnniePrefetchMethod.this.b();
            AnniePrefetchMethod.this.b(this.f1741b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnniePrefetchMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            AnniePrefetchMethod.this.b();
            AnniePrefetchMethod.this.finishWithFailure(th);
        }
    }

    public /* synthetic */ void invoke(Object obj, g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public AnniePrefetchMethod(AnniePrefetchProcessor anniePrefetchProcessor) {
        l.d(anniePrefetchProcessor, "processor");
        this.g = anniePrefetchProcessor;
        this.f1739c = new CompositeDisposable();
        this.f = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ILynxOperationService a() {
        return (ILynxOperationService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(ILynxOperationService.class), ILynxOperationService.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AnniePrefetchMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/annie/service/prefetch/AnniePrefetchMethod$resultListener$1", "Lcom/bytedance/ies/tools/prefetch/IPrefetchResultListener$Stub;", "handleJSONResponse", "", "result", "Lorg/json/JSONObject;", "onFailed", "throwable", "", "onSucceed", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends m.a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AnniePrefetchMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "Lorg/json/JSONObject;", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.l.c$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class b<T> implements Consumer<n<? extends JSONObject, ? extends Object>> {
            b() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((n) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
            }

            public final void a(n<? extends JSONObject, ? extends Object> nVar) {
                JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(nVar.c(), JSONObject.class, "com.byted.broadcast.lite");
                Object d = nVar.d();
                View view = AnniePrefetchMethod.this.f1738b;
                if (view != null && d != null) {
                    ILynxOperationService.a.a(AnniePrefetchMethod.this.a(), view, d, false, 4, null);
                }
                AnniePrefetchMethod.this.a(jSONObject);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AnniePrefetchMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.l.c$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0064c<T> implements Consumer<Throwable> {
            C0064c() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Throwable th) {
                AnniePrefetchMethod.this.b();
                AnniePrefetchMethod.this.finishWithFailure(th);
            }
        }

        c() {
        }

        public void a(h.b bVar) {
            Object a2;
            l.d(bVar, "response");
            FetchTimingSession fetchTimingSession = AnniePrefetchMethod.this.e;
            if (fetchTimingSession != null) {
                fetchTimingSession.c();
            }
            if (ZeusTransformUtils.instanceOf(bVar, PrefetchNetworkExecutorImpl.a.b.class)) {
                b(((PrefetchNetworkExecutorImpl.a.b) ZeusTransformUtils.preCheckCast(bVar, PrefetchNetworkExecutorImpl.a.b.class, "com.byted.broadcast.lite")).b());
                return;
            }
            JSONObject jSONObject = AnniePrefetchMethod.this.f1737a;
            if (!(jSONObject != null)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("params shouldn't be null".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            String optString = jSONObject.optString("process_name", null);
            View view = AnniePrefetchMethod.this.f1738b;
            if (optString != null && view != null && (a2 = AnniePrefetchMethod.this.a().a(r.a(((PrefetchNetworkExecutorImpl.a.c) ZeusTransformUtils.preCheckCast(bVar, PrefetchNetworkExecutorImpl.a.c.class, "com.byted.broadcast.lite")).b()), optString)) != null) {
                ILynxOperationService.a.a(AnniePrefetchMethod.this.a(), view, a2, false, 4, null);
            }
            AnniePrefetchMethod.this.a(((PrefetchNetworkExecutorImpl.a.c) ZeusTransformUtils.preCheckCast(bVar, PrefetchNetworkExecutorImpl.a.c.class, "com.byted.broadcast.lite")).b());
        }

        private final void b(JSONObject jSONObject) {
            Object a2;
            JSONObject jSONObject2 = AnniePrefetchMethod.this.f1737a;
            if (!(jSONObject2 != null)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("params shouldn't be null".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            JSONObject optJSONObject = jSONObject2.optJSONObject("_filter_keys");
            String optString = jSONObject2.optString("process_name", null);
            if (optJSONObject == null) {
                View view = AnniePrefetchMethod.this.f1738b;
                if (optString != null && view != null && (a2 = AnniePrefetchMethod.this.a().a(r.a(jSONObject), optString)) != null) {
                    ILynxOperationService.a.a(AnniePrefetchMethod.this.a(), view, a2, false, 4, null);
                }
                AnniePrefetchMethod.this.a(jSONObject);
                return;
            }
            AnniePrefetchMethod.this.f1739c.add(Observable.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new a(jSONObject, optJSONObject, optString), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new C0064c(), Consumer.class, "com.byted.broadcast.lite")));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: AnniePrefetchMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lorg/json/JSONObject;", "", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.l.c$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a<V, T> implements Callable<T> {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ JSONObject f1745b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ JSONObject f1746c;
            final /* synthetic */ String d;

            a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                this.f1745b = jSONObject;
                this.f1746c = jSONObject2;
                this.d = str;
            }

            @Override // java.util.concurrent.Callable
            public final n<JSONObject, Object> call() {
                JSONObject a2 = r.a(this.f1745b, this.f1746c);
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, "com.byted.broadcast.lite");
                return new n<>(a2, !(charSequence == null || kotlin.e.n.a(charSequence)) ? AnniePrefetchMethod.this.a().a(r.a(a2), this.d) : null);
            }
        }

        public void a(Throwable th) {
            l.d(th, "throwable");
            AnniePrefetchMethod.this.b();
            AnniePrefetchMethod.this.finishWithFailure(th);
        }
    }

    public final void a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        l.d(jSONObject, "response");
        d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.s;
        l.b(dVar, "AnnieConfigSettingKeys.L…CH_SUPPORT_ASYNC_CALLBACK");
        Boolean a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.L…PORT_ASYNC_CALLBACK.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (jSONObject2 = this.f1737a) != null && jSONObject2.optInt("async_callback", 0) == 1) {
            this.f1739c.add(Observable.just(jSONObject).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(jSONObject), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
        } else {
            b();
            b(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(JSONObject jSONObject) {
        FetchTimingSession fetchTimingSession = this.e;
        if (fetchTimingSession != null) {
            fetchTimingSession.a(jSONObject);
        }
        BridgePiperDataOptimization.f991a.a(this.f1737a, jSONObject);
        finishWithResult(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ab b() {
        String a2;
        g callContext = getCallContext();
        if (callContext == null || (a2 = callContext.a()) == null) {
            return null;
        }
        LatchUtils latchUtils = LatchUtils.f1824a;
        l.b(a2, "it");
        latchUtils.a(a2);
        return ab.a;
    }

    public void a(JSONObject jSONObject, g gVar) {
        com.bytedance.ies.c.a.a.a b2;
        k a2;
        l.d(jSONObject, "params");
        l.d(gVar, "context");
        this.f1737a = jSONObject;
        this.e = FetchTimingSession.f995a.a(jSONObject);
        this.f1738b = gVar.b();
        View b3 = gVar.b();
        if (ZeusTransformUtils.instanceOf(b3, WebView.class)) {
            b2 = this.g.b(((WebView) ZeusTransformUtils.preCheckCast(b3, WebView.class, "com.byted.broadcast.lite")).getUrl());
        } else if (ZeusTransformUtils.instanceOf(b3, LatchView.class)) {
            b2 = this.g.b(((LatchView) ZeusTransformUtils.preCheckCast(b3, LatchView.class, "com.byted.broadcast.lite")).getF2125a());
        } else if (((IInternalLynxService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IInternalLynxService.class), IInternalLynxService.class, "com.byted.broadcast.lite")).a(b3)) {
            b2 = this.g.b(((IInternalLynxService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IInternalLynxService.class), IInternalLynxService.class, "com.byted.broadcast.lite")).b(b3));
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Unknown hybrid view class: ");
            sb.append(b3 != null ? b3.getClass() : null);
            sb.append(". Failed to obtain url.");
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(sb.toString().toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (b2 == null || (a2 = b2.a((m) ZeusTransformUtils.preCheckCast(this.f, m.class, "com.byted.broadcast.lite"))) == null) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("Failed to create method stub.".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        this.d = a2;
        FetchTimingSession fetchTimingSession = this.e;
        if (fetchTimingSession != null) {
            fetchTimingSession.b();
        }
        k kVar = this.d;
        if (kVar != null) {
            if (jSONObject.optInt("force_fetch", 0) != 1) {
                d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.r;
                l.b(dVar, "AnnieConfigSettingKeys.HYBRID_PREFETCH_ENABLED");
                if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    kVar.a(jSONObject);
                    return;
                }
            }
            kVar.b(jSONObject);
        }
    }

    public void onTerminate() {
        FetchTimingSession fetchTimingSession = this.e;
        if (fetchTimingSession != null) {
            fetchTimingSession.clear();
        }
        k kVar = this.d;
        if (kVar != null) {
            kVar.a();
        }
        this.f1739c.clear();
    }
}
