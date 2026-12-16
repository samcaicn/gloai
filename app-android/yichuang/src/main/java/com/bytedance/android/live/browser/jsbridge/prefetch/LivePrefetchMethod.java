package com.bytedance.android.live.browser.jsbridge.prefetch;

import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.browser.ILynxService;
import com.bytedance.android.live.browser.aa;
import com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.ies.c.a.h;
import com.bytedance.ies.c.a.k;
import com.bytedance.ies.c.a.m;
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
import kotlin.jvm.internal.l;
import kotlin.n;
import org.json.JSONObject;

/* compiled from: LivePrefetchMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0010\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0002J\u0019\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0019H\u0094\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "processor", "Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor;", "lynxService", "Lcom/bytedance/android/live/browser/ILynxService;", "(Lcom/bytedance/ies/tools/prefetch/ies/IESPrefetchProcessor;Lcom/bytedance/android/live/browser/ILynxService;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "hybridView", "Landroid/view/View;", "getLynxService", "()Lcom/bytedance/android/live/browser/ILynxService;", "params", "resultListener", "com/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchMethod$resultListener$1", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchMethod$resultListener$1;", "stub", "Lcom/bytedance/ies/tools/prefetch/IPrefetchMethodStub;", "handleJSCallback", "", "response", "invoke", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.e.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LivePrefetchMethod extends e<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f2568a;

    /* renamed from: b, reason: collision with root package name */
    private View f2569b;

    /* renamed from: c, reason: collision with root package name */
    private CompositeDisposable f2570c;
    private final c d;
    private final k e;
    private final ILynxService f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePrefetchMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<JSONObject> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f2572b;

        a(JSONObject jSONObject) {
            this.f2572b = jSONObject;
        }

        public /* synthetic */ void accept(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JSONObject jSONObject) {
            LivePrefetchMethod.this.finishWithResult(this.f2572b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePrefetchMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            LivePrefetchMethod.this.finishWithFailure(th);
        }
    }

    public /* synthetic */ void invoke(Object obj, g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    /* renamed from: a, reason: from getter */
    public final ILynxService getF() {
        return this.f;
    }

    public LivePrefetchMethod(com.bytedance.ies.c.a.a.a aVar, ILynxService iLynxService) {
        ILynxService iLynxService2 = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
        l.d(aVar, "processor");
        l.d(iLynxService2, "lynxService");
        this.f = iLynxService2;
        this.f2570c = new CompositeDisposable();
        c cVar = new c();
        this.d = cVar;
        this.e = aVar.a((m) ZeusTransformUtils.preCheckCast(cVar, m.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LivePrefetchMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/live/browser/jsbridge/prefetch/LivePrefetchMethod$resultListener$1", "Lcom/bytedance/ies/tools/prefetch/IPrefetchResultListener$Stub;", "handleJSONResponse", "", "result", "Lorg/json/JSONObject;", "onFailed", "throwable", "", "onSucceed", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends m.a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LivePrefetchMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "Lorg/json/JSONObject;", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.e.a$c$b */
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
                View view = LivePrefetchMethod.this.f2569b;
                if (view != null && d != null) {
                    ILynxService.a.a(LivePrefetchMethod.this.getF(), view, d, false, 4, null);
                }
                LivePrefetchMethod.this.a(jSONObject);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LivePrefetchMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.e.a$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0083c<T> implements Consumer<Throwable> {
            C0083c() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Throwable th) {
                LivePrefetchMethod.this.finishWithFailure(th);
            }
        }

        c() {
        }

        public void a(h.b bVar) {
            Object a2;
            l.d(bVar, "response");
            if (ZeusTransformUtils.instanceOf(bVar, PrefetchNetworkExecutorImpl.a.b.class)) {
                b(((PrefetchNetworkExecutorImpl.a.b) ZeusTransformUtils.preCheckCast(bVar, PrefetchNetworkExecutorImpl.a.b.class, "com.byted.broadcast.lite")).b());
                return;
            }
            JSONObject jSONObject = LivePrefetchMethod.this.f2568a;
            if (!(jSONObject != null)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("params shouldn't be null".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            String optString = jSONObject.optString("process_name", null);
            View view = LivePrefetchMethod.this.f2569b;
            if (optString != null && view != null && (a2 = LivePrefetchMethod.this.getF().a(aa.a(((PrefetchNetworkExecutorImpl.a.c) ZeusTransformUtils.preCheckCast(bVar, PrefetchNetworkExecutorImpl.a.c.class, "com.byted.broadcast.lite")).b()), optString)) != null) {
                ILynxService.a.a(LivePrefetchMethod.this.getF(), view, a2, false, 4, null);
            }
            LivePrefetchMethod.this.a(((PrefetchNetworkExecutorImpl.a.c) ZeusTransformUtils.preCheckCast(bVar, PrefetchNetworkExecutorImpl.a.c.class, "com.byted.broadcast.lite")).b());
        }

        private final void b(JSONObject jSONObject) {
            Object a2;
            JSONObject jSONObject2 = LivePrefetchMethod.this.f2568a;
            if (!(jSONObject2 != null)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("params shouldn't be null".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            JSONObject optJSONObject = jSONObject2.optJSONObject("_filter_keys");
            String optString = jSONObject2.optString("process_name", null);
            if (optJSONObject == null) {
                View view = LivePrefetchMethod.this.f2569b;
                if (optString != null && view != null && (a2 = LivePrefetchMethod.this.getF().a(aa.a(jSONObject), optString)) != null) {
                    ILynxService.a.a(LivePrefetchMethod.this.getF(), view, a2, false, 4, null);
                }
                LivePrefetchMethod.this.a(jSONObject);
                return;
            }
            LivePrefetchMethod.this.f2570c.add(Observable.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new a(jSONObject, optJSONObject, optString), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new C0083c(), Consumer.class, "com.byted.broadcast.lite")));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: LivePrefetchMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lorg/json/JSONObject;", "", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.e.a$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a<V, T> implements Callable<T> {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ JSONObject f2576b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ JSONObject f2577c;
            final /* synthetic */ String d;

            a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
                this.f2576b = jSONObject;
                this.f2577c = jSONObject2;
                this.d = str;
            }

            @Override // java.util.concurrent.Callable
            public final n<JSONObject, Object> call() {
                JSONObject a2 = aa.a(this.f2576b, this.f2577c);
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(this.d, CharSequence.class, "com.byted.broadcast.lite");
                return new n<>(a2, !(charSequence == null || kotlin.e.n.a(charSequence)) ? LivePrefetchMethod.this.getF().a(aa.a(a2), this.d) : null);
            }
        }

        public void a(Throwable th) {
            l.d(th, "throwable");
            LivePrefetchMethod.this.finishWithFailure(th);
        }
    }

    public final void a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        l.d(jSONObject, "response");
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_PREFETCH_SUPPORT_ASYNC_CALLBACK;
        l.b(settingKey, "LiveConfigSettingKeys.LI…CH_SUPPORT_ASYNC_CALLBACK");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.LI…PORT_ASYNC_CALLBACK.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (jSONObject2 = this.f2568a) != null && jSONObject2.optInt("async_callback", 0) == 1) {
            this.f2570c.add(Observable.just(jSONObject).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(jSONObject), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite")));
        } else {
            finishWithResult(jSONObject);
        }
    }

    public void a(JSONObject jSONObject, g gVar) {
        l.d(jSONObject, "params");
        l.d(gVar, "context");
        this.f2568a = jSONObject;
        this.f2569b = gVar.b();
        if (jSONObject.optInt("force_fetch", 0) != 1) {
            SettingKey settingKey = LiveConfigSettingKeys.HYBRID_PREFETCH_ENABLED;
            l.b(settingKey, "LiveConfigSettingKeys.HYBRID_PREFETCH_ENABLED");
            if (((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                this.e.a(jSONObject);
                return;
            }
        }
        this.e.b(jSONObject);
    }

    public void onTerminate() {
        this.e.a();
        this.f2570c.clear();
    }
}
