package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Metadata;

/* compiled from: CalendarMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J\u0019\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0016H\u0094\u0002J\b\u0010\u0017\u001a\u00020\u000fH\u0014J\b\u0010\u0018\u001a\u00020\u000fH\u0014J\f\u0010\u0019\u001a\u00020\u001a*\u00020\u001bH\u0002R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/CalendarMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/google/gson/JsonObject;", "", "context", "Landroid/content/Context;", "permissionHandler", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$IPermissionHandler;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$IPermissionHandler;)V", "calendarManager", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager;", "kotlin.jvm.PlatformType", "methodTasks", "Lio/reactivex/disposables/CompositeDisposable;", "finish", "", "errorCode", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "data", "Lcom/google/gson/JsonElement;", "invoke", "params", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onDestroy", "onTerminate", "bindMethod", "", "Lio/reactivex/disposables/Disposable;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CalendarMethod extends com.bytedance.ies.web.jsbridge2.e<JsonObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final CompositeDisposable f2992a;

    /* renamed from: b, reason: collision with root package name */
    private final ICalendarManager f2993b;

    /* renamed from: c, reason: collision with root package name */
    private final ICalendarManager.IPermissionHandler f2994c;

    public void onTerminate() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CalendarMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<ICalendarManager.ErrorCode> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ICalendarManager.ErrorCode) ZeusTransformUtils.preCheckCast(obj, ICalendarManager.ErrorCode.class, "com.byted.broadcast.lite"));
        }

        public final void a(ICalendarManager.ErrorCode errorCode) {
            CalendarMethod calendarMethod = CalendarMethod.this;
            kotlin.jvm.internal.l.b(errorCode, "it");
            calendarMethod.a(errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CalendarMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            CalendarMethod.this.a(ICalendarManager.ErrorCode.NoPermission);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CalendarMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<ICalendarManager.ErrorCode> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ICalendarManager.ErrorCode) ZeusTransformUtils.preCheckCast(obj, ICalendarManager.ErrorCode.class, "com.byted.broadcast.lite"));
        }

        public final void a(ICalendarManager.ErrorCode errorCode) {
            CalendarMethod calendarMethod = CalendarMethod.this;
            kotlin.jvm.internal.l.b(errorCode, "it");
            calendarMethod.a(errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CalendarMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            CalendarMethod.this.finishWithFailure(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CalendarMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventRecord;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g<T> implements Consumer<kotlin.n<? extends ICalendarManager.ErrorCode, ? extends ICalendarManager.EventRecord>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Gson f3005b;

        g(Gson gson) {
            this.f3005b = gson;
        }

        public /* synthetic */ void accept(Object obj) {
            a((kotlin.n) ZeusTransformUtils.preCheckCast(obj, kotlin.n.class, "com.byted.broadcast.lite"));
        }

        public final void a(kotlin.n<? extends ICalendarManager.ErrorCode, ? extends ICalendarManager.EventRecord> nVar) {
            CalendarMethod.this.a((ICalendarManager.ErrorCode) ZeusTransformUtils.preCheckCast(nVar.a(), ICalendarManager.ErrorCode.class, "com.byted.broadcast.lite"), this.f3005b.toJsonTree(nVar.b()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CalendarMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h<T> implements Consumer<Throwable> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            CalendarMethod.this.finishWithFailure(th);
        }
    }

    public CalendarMethod(Context context, ICalendarManager.IPermissionHandler iPermissionHandler) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICalendarManager.IPermissionHandler iPermissionHandler2 = (ICalendarManager.IPermissionHandler) ZeusTransformUtils.wrapperContextForParams(iPermissionHandler, ICalendarManager.IPermissionHandler.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(iPermissionHandler2, "permissionHandler");
        this.f2994c = iPermissionHandler2;
        this.f2992a = new CompositeDisposable();
        this.f2993b = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCalendarManager(context2);
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JsonObject jsonObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        String str;
        kotlin.jvm.internal.l.d(jsonObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        Gson gson = GsonHelper.get();
        JsonElement jsonElement = jsonObject.get("params");
        kotlin.jvm.internal.l.b(jsonElement, "params.get(\"params\")");
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        JsonElement jsonElement2 = jsonObject.get("action");
        kotlin.jvm.internal.l.b(jsonElement2, "params.get(\"action\")");
        String asString = jsonElement2.getAsString();
        if (asString != null) {
            int hashCode = asString.hashCode();
            if (hashCode != -934610812) {
                if (hashCode == 96417) {
                    if (asString.equals("add")) {
                        ICalendarManager iCalendarManager = this.f2993b;
                        Object fromJson = gson.fromJson((JsonElement) ZeusTransformUtils.preCheckCast(asJsonObject, JsonElement.class, "com.byted.broadcast.lite"), ICalendarManager.EventParams.class);
                        kotlin.jvm.internal.l.b(fromJson, "gson.fromJson(args, EventParams::class.java)");
                        Disposable subscribe = iCalendarManager.requestPermissionAndAdd((ICalendarManager.EventParams) ZeusTransformUtils.preCheckCast(fromJson, ICalendarManager.EventParams.class, "com.byted.broadcast.lite"), this.f2994c).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
                        kotlin.jvm.internal.l.b(subscribe, "calendarManager.requestP…rrorCode.NoPermission) })");
                        a(subscribe);
                        return;
                    }
                } else if (hashCode == 102230 && asString.equals("get")) {
                    JsonElement jsonElement3 = asJsonObject.get("event_id");
                    kotlin.jvm.internal.l.b(jsonElement3, "args.get(\"event_id\")");
                    Disposable subscribe2 = Single.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new f(jsonElement3.getAsString()), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(gson), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
                    kotlin.jvm.internal.l.b(subscribe2, "Single.fromCallable {\n  … finishWithFailure(it) })");
                    a(subscribe2);
                    return;
                }
            } else if (asString.equals("remove")) {
                JsonElement jsonElement4 = asJsonObject.get("event_id");
                kotlin.jvm.internal.l.b(jsonElement4, "args.get(\"event_id\")");
                String asString2 = jsonElement4.getAsString();
                JsonElement jsonElement5 = asJsonObject.get("anchor_id");
                if (jsonElement5 == null || (str = jsonElement5.getAsString()) == null) {
                    str = "";
                }
                Disposable subscribe3 = Single.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new c(asString2, str), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
                kotlin.jvm.internal.l.b(subscribe3, "Single.fromCallable {\n  … finishWithFailure(it) })");
                a(subscribe3);
                return;
            }
        }
        finishWithFailure((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("unknown action " + asString), Throwable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: CalendarMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<V, T> implements Callable<T> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2998b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2999c;

        c(String str, String str2) {
            this.f2998b = str;
            this.f2999c = str2;
        }

        @Override // java.util.concurrent.Callable
        public final ICalendarManager.ErrorCode call() {
            ICalendarManager iCalendarManager = CalendarMethod.this.f2993b;
            String str = this.f2998b;
            kotlin.jvm.internal.l.b(str, "eventId");
            return iCalendarManager.remove(str, this.f2999c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: CalendarMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$ErrorCode;", "Lcom/bytedance/android/livesdkapi/calendar/ICalendarManager$EventRecord;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.i$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f<V, T> implements Callable<T> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3003b;

        f(String str) {
            this.f3003b = str;
        }

        @Override // java.util.concurrent.Callable
        public final kotlin.n<ICalendarManager.ErrorCode, ICalendarManager.EventRecord> call() {
            ICalendarManager iCalendarManager = CalendarMethod.this.f2993b;
            String str = this.f3003b;
            kotlin.jvm.internal.l.b(str, "eventId");
            return iCalendarManager.get(str);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.f2992a.clear();
    }

    private final boolean a(Disposable disposable) {
        return this.f2992a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ICalendarManager.ErrorCode errorCode) {
        a(errorCode, (JsonElement) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ICalendarManager.ErrorCode errorCode, JsonElement jsonElement) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("status_code", (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(errorCode.getValue()), Number.class, "com.byted.broadcast.lite"));
        if (jsonElement != null) {
            jsonObject.add("data", jsonElement);
        }
        finishWithResult(jsonObject);
    }
}
