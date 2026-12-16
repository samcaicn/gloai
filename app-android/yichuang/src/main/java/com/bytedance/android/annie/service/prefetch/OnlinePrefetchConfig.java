package com.bytedance.android.annie.service.prefetch;

import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.prefetch.IPrefetchConfigProvider;
import com.bytedance.android.annie.service.resource.IResourceService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.e.d;
import kotlin.io.n;
import kotlin.jvm.internal.l;

/* compiled from: OnlinePrefetchConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/OnlinePrefetchConfig;", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider;", "()V", "config", "Lio/reactivex/Observable;", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "getConfig", "()Lio/reactivex/Observable;", "loader", "Lcom/bytedance/android/annie/service/prefetch/AnnieGeckoResLoader;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OnlinePrefetchConfig implements IPrefetchConfigProvider {

    /* renamed from: a, reason: collision with root package name */
    private final AnnieGeckoResLoader f1773a = new AnnieGeckoResLoader();

    /* compiled from: OnlinePrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "channel", "", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T, R> implements Function<T, R> {
        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final IPrefetchConfigProvider.ChanneledConfig a(String str) {
            l.d(str, "channel");
            InputStream a2 = OnlinePrefetchConfig.this.f1773a.a("prefetch." + str + ".json", str);
            if (a2 != null) {
                Reader reader = (Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(a2, d.b), Reader.class, "com.byted.broadcast.lite");
                Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(reader, BufferedReader.class) ? (BufferedReader) ZeusTransformUtils.preCheckCast(reader, BufferedReader.class, "com.byted.broadcast.lite") : new BufferedReader(reader, 8192), Closeable.class, "com.byted.broadcast.lite");
                Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                try {
                    String b2 = n.b((Reader) ZeusTransformUtils.preCheckCast((BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite"), Reader.class, "com.byted.broadcast.lite"));
                    kotlin.io.c.a(closeable, th);
                    if (b2 != null) {
                        return new IPrefetchConfigProvider.ChanneledConfig(str, b2);
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        kotlin.io.c.a(closeable, th2);
                        throw th3;
                    }
                }
            }
            return IPrefetchConfigProvider.ChanneledConfig.f1767a.a();
        }
    }

    /* compiled from: OnlinePrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "it", "", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T, R> implements Function<Throwable, IPrefetchConfigProvider.ChanneledConfig> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1775a = new b();

        b() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final IPrefetchConfigProvider.ChanneledConfig a(Throwable th) {
            l.d(th, "it");
            return IPrefetchConfigProvider.ChanneledConfig.f1767a.a();
        }
    }

    /* compiled from: OnlinePrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Predicate<IPrefetchConfigProvider.ChanneledConfig> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f1776a = new c();

        c() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((IPrefetchConfigProvider.ChanneledConfig) ZeusTransformUtils.preCheckCast(obj, IPrefetchConfigProvider.ChanneledConfig.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(IPrefetchConfigProvider.ChanneledConfig channeledConfig) {
            l.d(channeledConfig, "it");
            return channeledConfig != IPrefetchConfigProvider.ChanneledConfig.f1767a.a();
        }
    }

    @Override // com.bytedance.android.annie.service.prefetch.IPrefetchConfigProvider
    public Observable<IPrefetchConfigProvider.ChanneledConfig> a() {
        Observable<IPrefetchConfigProvider.ChanneledConfig> filter = Observable.fromIterable((Iterable) ZeusTransformUtils.preCheckCast(((IResourceService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IResourceService.class), IResourceService.class, "com.byted.broadcast.lite")).a(), Iterable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).map((Function) ZeusTransformUtils.preCheckCast(new a(), Function.class, "com.byted.broadcast.lite")).onErrorReturn((Function) ZeusTransformUtils.preCheckCast(b.f1775a, Function.class, "com.byted.broadcast.lite")).filter((Predicate) ZeusTransformUtils.preCheckCast(c.f1776a, Predicate.class, "com.byted.broadcast.lite"));
        l.b(filter, "Observable.fromIterable(…ChanneledConfig.INVALID }");
        return filter;
    }
}
