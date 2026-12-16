package com.bytedance.android.annie.service.prefetch;

import android.app.Application;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.prefetch.IPrefetchConfigProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import kotlin.Metadata;
import kotlin.e.d;
import kotlin.io.n;
import kotlin.jvm.internal.l;

/* compiled from: LocalPrefetchConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/LocalPrefetchConfig;", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider;", "()V", "config", "Lio/reactivex/Observable;", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "getConfig", "()Lio/reactivex/Observable;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LocalPrefetchConfig implements IPrefetchConfigProvider {

    /* compiled from: LocalPrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/io/File;", "it", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T, R> implements Function<T, R> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1770a = new a();

        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((File) ZeusTransformUtils.preCheckCast(obj, File.class, "com.byted.broadcast.lite"));
        }

        public final File a(File file) {
            l.d(file, "it");
            return new File(file, "test.prefetch.json");
        }
    }

    /* compiled from: LocalPrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;", "test"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Predicate<File> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1771a = new b();

        b() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((File) ZeusTransformUtils.preCheckCast(obj, File.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(File file) {
            l.d(file, "it");
            return file.exists();
        }
    }

    /* compiled from: LocalPrefetchConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/prefetch/IPrefetchConfigProvider$ChanneledConfig;", "file", "Ljava/io/File;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.h$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T, R> implements Function<T, R> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f1772a = new c();

        c() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((File) ZeusTransformUtils.preCheckCast(obj, File.class, "com.byted.broadcast.lite"));
        }

        public final IPrefetchConfigProvider.ChanneledConfig a(File file) {
            l.d(file, "file");
            Reader reader = (Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader((InputStream) ZeusTransformUtils.preCheckCast(new FileInputStream(file), InputStream.class, "com.byted.broadcast.lite"), d.b), Reader.class, "com.byted.broadcast.lite");
            Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(reader, BufferedReader.class) ? (BufferedReader) ZeusTransformUtils.preCheckCast(reader, BufferedReader.class, "com.byted.broadcast.lite") : new BufferedReader(reader, 8192), Closeable.class, "com.byted.broadcast.lite");
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
            try {
                String b2 = n.b((Reader) ZeusTransformUtils.preCheckCast((BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite"), Reader.class, "com.byted.broadcast.lite"));
                kotlin.io.c.a(closeable, th);
                return new IPrefetchConfigProvider.ChanneledConfig(null, b2);
            } finally {
            }
        }
    }

    @Override // com.bytedance.android.annie.service.prefetch.IPrefetchConfigProvider
    public Observable<IPrefetchConfigProvider.ChanneledConfig> a() {
        File externalCacheDir;
        Observable<IPrefetchConfigProvider.ChanneledConfig> map;
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
        if (application != null && (externalCacheDir = application.getExternalCacheDir()) != null) {
            if (!AnnieEnv.f1249c.a().getF977b()) {
                externalCacheDir = null;
            }
            if (externalCacheDir != null && (map = Observable.just(externalCacheDir).subscribeOn(Schedulers.io()).map((Function) ZeusTransformUtils.preCheckCast(a.f1770a, Function.class, "com.byted.broadcast.lite")).filter((Predicate) ZeusTransformUtils.preCheckCast(b.f1771a, Predicate.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(c.f1772a, Function.class, "com.byted.broadcast.lite"))) != null) {
                return map;
            }
        }
        Observable<IPrefetchConfigProvider.ChanneledConfig> empty = Observable.empty();
        l.b(empty, "Observable.empty()");
        return empty;
    }
}
