package com.bytedance.android.annie.api.d.subscribe;

import com.bytedance.android.annie.api.d.subscribe.IDataObservableProvider;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;

/* compiled from: IDataSubscribe.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u000eJ\"\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00102\u0006\u0010\u0014\u001a\u00020\u0011H\u0016J\u0019\u0010\u0015\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017R'\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00058DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/annie/api/data/subscribe/BaseDataObsProvider;", "T", "Lcom/bytedance/android/annie/api/data/subscribe/IDataObservableProvider;", "()V", "subject", "Lio/reactivex/subjects/PublishSubject;", "Lcom/bytedance/android/annie/api/data/subscribe/NullableData;", "getSubject", "()Lio/reactivex/subjects/PublishSubject;", "subject$delegate", "Lkotlin/Lazy;", "notifyUpdate", "", "data", "(Ljava/lang/Object;)V", "observeWithKey", "Lkotlin/Pair;", "", "Lio/reactivex/Observable;", "Lcom/google/gson/JsonElement;", "path", "packData", "packData$annie_api_release", "(Ljava/lang/Object;)Lcom/google/gson/JsonElement;", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.d.a_.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseDataObsProvider<T> implements IDataObservableProvider<T> {

    /* renamed from: b, reason: collision with root package name */
    private final g f956b = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f958a, Function0.class, "com.byted.broadcast.lite"));

    public final PublishSubject<NullableData<T>> a() {
        return (PublishSubject) ZeusTransformUtils.preCheckCast(this.f956b.a(), PublishSubject.class, "com.byted.broadcast.lite");
    }

    /* compiled from: IDataSubscribe.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonElement;", "T", "it", "Lcom/bytedance/android/annie/api/data/subscribe/NullableData;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.d.a_.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T, R> implements Function<T, R> {
        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((NullableData) ZeusTransformUtils.preCheckCast(obj, NullableData.class, "com.byted.broadcast.lite"));
        }

        public final JsonElement a(NullableData<T> nullableData) {
            l.d(nullableData, "it");
            return BaseDataObsProvider.this.a((BaseDataObsProvider) nullableData.a());
        }
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement a(String str, JsonElement jsonElement) {
        l.d(str, "keyParam");
        l.d(jsonElement, "element");
        return IDataObservableProvider.a.a(this, str, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement a(List<String> list, JsonElement jsonElement) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "paths");
        l.d(jsonElement, "element");
        return IDataObservableProvider.a.a(this, (List<String>) list2, jsonElement);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public char b() {
        return IDataObservableProvider.a.a(this);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public JsonElement b(String str) {
        l.d(str, "key");
        return IDataObservableProvider.a.a(this, str);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataProvider
    public IDataProvider<T> c() {
        return IDataObservableProvider.a.b(this);
    }

    @Override // com.bytedance.android.annie.api.d.subscribe.IDataObservableProvider
    public n<String, Observable<JsonElement>> a(String str) {
        l.d(str, "path");
        return new n<>(c_(), a().map((Function) ZeusTransformUtils.preCheckCast(new a(), Function.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()));
    }

    public final JsonElement a(T t) {
        JsonElement a2;
        if (ZeusTransformUtils.instanceOf(t, JsonElement.class)) {
            return (JsonElement) ZeusTransformUtils.preCheckCast(t, JsonElement.class, "com.byted.broadcast.lite");
        }
        return (t == null || (a2 = GsonUtil.f962a.a(t)) == null) ? (JsonElement) ZeusTransformUtils.preCheckCast(new JsonObject(), JsonElement.class, "com.byted.broadcast.lite") : a2;
    }

    /* compiled from: IDataSubscribe.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u0002H\u0003 \u0004*\n\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/subjects/PublishSubject;", "Lcom/bytedance/android/annie/api/data/subscribe/NullableData;", "T", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.d.a_.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<PublishSubject<NullableData<T>>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f958a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PublishSubject<NullableData<T>> invoke() {
            return PublishSubject.create();
        }
    }

    public final void b(T t) {
        a().onNext(new NullableData(t));
    }
}
