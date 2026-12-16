package com.bytedance.android.live.browser.jsbridge.state;

import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseState;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.subjects.PublishSubject;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: BaseState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0017J\b\u0010\u0019\u001a\u00020\u0011H&J\u0012\u0010\u001a\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u001bH\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR'\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/BaseObservableState;", "T", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseState;", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IObservableState;", "()V", "stateType", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$ObservableState;", "getStateType", "()Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$ObservableState;", "subject", "Lio/reactivex/subjects/PublishSubject;", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseState$NullableData;", "getSubject", "()Lio/reactivex/subjects/PublishSubject;", "subject$delegate", "Lkotlin/Lazy;", "notifyUpdate", "", "data", "(Ljava/lang/Object;)V", "observe", "Lio/reactivex/Observable;", "Lcom/google/gson/JsonElement;", "jsonObject", "Lcom/google/gson/JsonObject;", "onRelease", "packData", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseObservableState<T> extends BaseState<T> implements IStateObservingService.a {

    /* renamed from: b, reason: collision with root package name */
    private final g f2672b;

    private final PublishSubject<BaseState.NullableData<T>> e() {
        return (PublishSubject) ZeusTransformUtils.preCheckCast(this.f2672b.a(), PublishSubject.class, "com.byted.broadcast.lite");
    }

    public abstract void b();

    /* compiled from: BaseState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonElement;", "T", "it", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseState$NullableData;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T, R> implements Function<T, R> {
        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((BaseState.NullableData) ZeusTransformUtils.preCheckCast(obj, BaseState.NullableData.class, "com.byted.broadcast.lite"));
        }

        public final JsonElement a(BaseState.NullableData<T> nullableData) {
            l.d(nullableData, "it");
            return BaseObservableState.this.b(nullableData.a());
        }
    }

    public BaseObservableState() {
        super(null);
        this.f2672b = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f2677a, Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: BaseState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u0002H\u0003 \u0004*\n\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/subjects/PublishSubject;", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseState$NullableData;", "T", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<PublishSubject<BaseState.NullableData<T>>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2677a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PublishSubject<BaseState.NullableData<T>> invoke() {
            return PublishSubject.create();
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.a
    public Observable<JsonElement> a(JsonObject jsonObject) {
        Observable<JsonElement> map = e().map((Function) ZeusTransformUtils.preCheckCast(new a(), Function.class, "com.byted.broadcast.lite"));
        l.b(map, "subject.map { packData(it.data) }");
        return map;
    }

    public final void a(T t) {
        e().onNext(new BaseState.NullableData(t));
    }

    public final JsonElement b(Object obj) {
        JsonElement jsonTree;
        return (obj == null || (jsonTree = c().toJsonTree(obj)) == null) ? (JsonElement) ZeusTransformUtils.preCheckCast(new JsonObject(), JsonElement.class, "com.byted.broadcast.lite") : jsonTree;
    }
}
