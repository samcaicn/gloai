package com.bytedance.android.live.core.rxutils;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;

/* compiled from: RxUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {

    /* renamed from: b, reason: collision with root package name */
    private static Consumer<Throwable> f3490b = new Consumer() { // from class: com.bytedance.android.live.core.rxutils.-$$Lambda$j$-IR91FN3_5_iiaiGVHOe29VJHzQ
        public final void accept(Object obj) {
            j.a((Throwable) obj);
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private static Consumer<Object> f3491c = new Consumer() { // from class: com.bytedance.android.live.core.rxutils.-$$Lambda$j$Qumh6FzfmjAQJqS3yQ7p9WMUZDE
        public final void accept(Object obj) {
            j.a(obj);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public static final Object f3489a = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ObservableSource a(Observable observable) {
        return observable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Object obj) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    public static <T> f<T> a() {
        return new f<>();
    }

    public static h a(int i) {
        return a(i, 500L);
    }

    public static h a(int i, long j) {
        return new h(i, j);
    }

    public static Consumer<Throwable> b() {
        return f3490b;
    }

    public static Consumer<Object> c() {
        return f3491c;
    }

    @Deprecated
    public static <T> ObservableTransformer<T, T> a(Activity activity) {
        return a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.b_.b.DESTROY);
    }

    @Deprecated
    public static <T> ObservableTransformer<T, T> a(Fragment fragment) {
        return a(fragment, com.bytedance.android.live.core.rxutils.b_.b.DESTROY);
    }

    public static <T> ObservableTransformer<T, T> a(Activity activity, com.bytedance.android.live.core.rxutils.b_.b bVar) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(activity2, AppCompatActivity.class)) {
            return com.bytedance.android.live.core.rxutils.b_.c.a((AppCompatActivity) ZeusTransformUtils.preCheckCast(activity2, AppCompatActivity.class, "com.byted.broadcast.lite")).a((com.bytedance.android.live.core.rxutils.b_.c<com.bytedance.android.live.core.rxutils.b_.b>) bVar);
        }
        return new ObservableTransformer() { // from class: com.bytedance.android.live.core.rxutils.-$$Lambda$j$sbzCJefMfL2hDcrQWIJacx4ys7Y
            public final ObservableSource apply(Observable observable) {
                ObservableSource a2;
                a2 = j.a(observable);
                return a2;
            }
        };
    }

    public static <T> ObservableTransformer<T, T> a(Fragment fragment, com.bytedance.android.live.core.rxutils.b_.b bVar) {
        return com.bytedance.android.live.core.rxutils.b_.c.a(fragment.getChildFragmentManager()).a((com.bytedance.android.live.core.rxutils.b_.c<com.bytedance.android.live.core.rxutils.b_.b>) bVar);
    }

    public static <T, R> R a(Function<T, R> function, T t) {
        try {
            return (R) ((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite")).apply(t);
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static <T, U, R> R a(BiFunction<T, U, R> biFunction, T t, U u) {
        try {
            return (R) ((BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite")).apply(t, u);
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static <T1, T2, T3, R> R a(Function3<T1, T2, T3, R> function3, T1 t1, T2 t2, T3 t3) {
        try {
            return (R) ((Function3) ZeusTransformUtils.wrapperContextForParams(function3, Function3.class, "com.byted.broadcast.lite")).apply(t1, t2, t3);
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static <T1, T2, T3, T4, R> R a(Function4<T1, T2, T3, T4, R> function4, T1 t1, T2 t2, T3 t3, T4 t4) {
        try {
            return (R) ((Function4) ZeusTransformUtils.wrapperContextForParams(function4, Function4.class, "com.byted.broadcast.lite")).apply(t1, t2, t3, t4);
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static <T> void a(Consumer<T> consumer, T t) {
        try {
            ((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite")).accept(t);
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static <T> T call(Callable<T> callable) {
        try {
            return (T) ((Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite")).call();
        } catch (Throwable th) {
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }
}
