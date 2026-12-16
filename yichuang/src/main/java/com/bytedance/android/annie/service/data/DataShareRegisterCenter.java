package com.bytedance.android.annie.service.data;

import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.d.subscribe.IDataObservableProvider;
import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.bytedance.android.annie.service.log.AnnieLogDelegate;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;

/* compiled from: DataShareRegisterCenter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000e\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0011J\u0014\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0005J\u001a\u0010\u0014\u001a\u00020\u0015\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0006J\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u001aH\u0007J\u001a\u0010\u001b\u001a\u00020\u0015\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0006R$\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/annie/service/data/DataShareRegisterCenter;", "", "()V", "dataMap", "", "", "Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;", "getDataMap$annie_release", "()Ljava/util/Map;", "spiltMap", "", "", "getSpiltMap$annie_release", "filterIsInstance", "", "R", "klass", "Ljava/lang/Class;", "getDataProviderWithKey", "key", "register", "", "T", "state", "registerObs", "Lio/reactivex/Observable;", "Lcom/bytedance/android/annie/api/data/subscribe/IDataObservableProvider;", "unregister", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DataShareRegisterCenter {

    /* renamed from: a, reason: collision with root package name */
    public static final DataShareRegisterCenter f1712a = new DataShareRegisterCenter();

    /* renamed from: b, reason: collision with root package name */
    private static final Map<String, IDataProvider<?>> f1713b = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, "com.byted.broadcast.lite");

    /* renamed from: c, reason: collision with root package name */
    private static final Map<Character, Integer> f1714c = (Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, "com.byted.broadcast.lite");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DataShareRegisterCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "it", "Lio/reactivex/disposables/Disposable;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.d.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Consumer<Disposable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IDataObservableProvider f1715a;

        a(IDataObservableProvider iDataObservableProvider) {
            this.f1715a = (IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Disposable) ZeusTransformUtils.preCheckCast(obj, Disposable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Disposable disposable) {
            DataShareRegisterCenter.f1712a.a((IDataProvider) ZeusTransformUtils.preCheckCast(this.f1715a, IDataProvider.class, "com.byted.broadcast.lite"));
        }
    }

    private DataShareRegisterCenter() {
    }

    public final Map<String, IDataProvider<?>> a() {
        return f1713b;
    }

    public final Map<Character, Integer> b() {
        return f1714c;
    }

    public final <T> void a(IDataProvider<T> iDataProvider) {
        IDataProvider<?> iDataProvider2 = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite");
        l.d(iDataProvider2, "state");
        AnnieLogDelegate g = AnnieEnv.f1249c.g();
        StringBuilder sb = new StringBuilder();
        sb.append("register data provider, key:");
        sb.append(iDataProvider2.c_());
        sb.append(", split: ");
        sb.append(iDataProvider2.b());
        sb.append(", hashcode: ");
        sb.append(iDataProvider2.hashCode());
        sb.append(", hasExist: ");
        Map<String, IDataProvider<?>> map = f1713b;
        sb.append(map.containsKey(iDataProvider2.c_()));
        g.a(sb.toString());
        map.put(iDataProvider2.c_(), iDataProvider2);
        Map<Character, Integer> map2 = f1714c;
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(map2.get(Character.valueOf(iDataProvider2.b())), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            map2.put(Character.valueOf(iDataProvider2.b()), Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue() + 1));
        } else {
            map2.put(Character.valueOf(iDataProvider2.b()), 1);
        }
    }

    public final synchronized <T> Observable<ab> a(IDataObservableProvider<T> iDataObservableProvider) {
        Observable<ab> doOnDispose;
        IDataObservableProvider iDataObservableProvider2 = (IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite");
        l.d(iDataObservableProvider2, "state");
        doOnDispose = Observable.empty().doOnSubscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(iDataObservableProvider2), Consumer.class, "com.byted.broadcast.lite")).doOnDispose((Action) ZeusTransformUtils.preCheckCast(new b(iDataObservableProvider2), Action.class, "com.byted.broadcast.lite"));
        l.b(doOnDispose, "Observable.empty<Unit>()…ster(state)\n            }");
        return doOnDispose;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DataShareRegisterCenter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.d.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Action {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IDataObservableProvider f1716a;

        b(IDataObservableProvider iDataObservableProvider) {
            this.f1716a = (IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite");
        }

        public final void run() {
            this.f1716a.e();
            DataShareRegisterCenter.f1712a.b((IDataProvider) ZeusTransformUtils.preCheckCast(this.f1716a, IDataProvider.class, "com.byted.broadcast.lite"));
        }
    }

    public final synchronized <T> void b(IDataProvider<T> iDataProvider) {
        IDataProvider iDataProvider2 = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite");
        l.d(iDataProvider2, "state");
        AnnieLogDelegate g = AnnieEnv.f1249c.g();
        StringBuilder sb = new StringBuilder();
        sb.append("unregister data provider, key:");
        sb.append(iDataProvider2.c_());
        sb.append(", split: ");
        sb.append(iDataProvider2.b());
        sb.append(", hashcode: ");
        sb.append(iDataProvider2.hashCode());
        sb.append(", hasExist: ");
        Map<String, IDataProvider<?>> map = f1713b;
        sb.append(map.containsKey(iDataProvider2.c_()));
        g.a(sb.toString());
        if (l.a((IDataProvider) ZeusTransformUtils.preCheckCast(map.get(iDataProvider2.c_()), IDataProvider.class, "com.byted.broadcast.lite"), iDataProvider2)) {
            map.remove(iDataProvider2.c_());
        }
        Map<Character, Integer> map2 = f1714c;
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(map2.get(Character.valueOf(iDataProvider2.b())), Integer.class, "com.byted.broadcast.lite");
        if (num != null) {
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
            if (intValue > 1) {
                map2.put(Character.valueOf(iDataProvider2.b()), Integer.valueOf(intValue - 1));
            } else {
                map2.remove(Character.valueOf(iDataProvider2.b()));
            }
        }
    }
}
