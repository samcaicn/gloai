package com.bytedance.android.live.browser.jsbridge.prefetch;

import com.bytedance.android.live.browser.jsbridge.IPrefetchConfigProvider;
import com.bytedance.android.livesdkapi.config.TTLiveWebOfflineConfig;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/OnlinePrefetchConfig;", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchConfigProvider;", "()V", "config", "Lio/reactivex/Observable;", "", "getConfig", "()Lio/reactivex/Observable;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.e.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OnlinePrefetchConfig implements IPrefetchConfigProvider {

    /* compiled from: OnlinePrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "channel", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T, R> implements Function<T, R> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2599a = new a();

        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final String a(String str) {
            l.d(str, "channel");
            InputStream a2 = com.bytedance.android.livesdk.r.b.a.a("prefetch." + str + ".json", str);
            if (a2 != null) {
                Reader reader = (Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader(a2, d.b), Reader.class, "com.byted.broadcast.lite");
                Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(reader, BufferedReader.class) ? (BufferedReader) ZeusTransformUtils.preCheckCast(reader, BufferedReader.class, "com.byted.broadcast.lite") : new BufferedReader(reader, 8192), Closeable.class, "com.byted.broadcast.lite");
                Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                try {
                    String b2 = n.b((Reader) ZeusTransformUtils.preCheckCast((BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite"), Reader.class, "com.byted.broadcast.lite"));
                    kotlin.io.c.a(closeable, th);
                    if (b2 != null) {
                        return b2;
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
            return "";
        }
    }

    /* compiled from: OnlinePrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T, R> implements Function<Throwable, String> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2600a = new b();

        b() {
        }

        public final String a(Throwable th) {
            l.d(th, "it");
            return "";
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: OnlinePrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Predicate<String> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f2601a = new c();

        c() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(String str) {
            l.d(str, "it");
            return !kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IPrefetchConfigProvider
    public Observable<String> a() {
        Observable<String> filter = Observable.fromIterable((Iterable) ZeusTransformUtils.preCheckCast(TTLiveWebOfflineConfig.DOUYIN_CHANNEL_LIST, Iterable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).map((Function) ZeusTransformUtils.preCheckCast(a.f2599a, Function.class, "com.byted.broadcast.lite")).onErrorReturn((Function) ZeusTransformUtils.preCheckCast(b.f2600a, Function.class, "com.byted.broadcast.lite")).filter((Predicate) ZeusTransformUtils.preCheckCast(c.f2601a, Predicate.class, "com.byted.broadcast.lite"));
        l.b(filter, "Observable.fromIterable(…ilter { it.isNotBlank() }");
        return filter;
    }
}
