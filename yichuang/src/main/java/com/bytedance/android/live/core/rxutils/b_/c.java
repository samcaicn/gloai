package com.bytedance.android.live.core.rxutils.b_;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import java.util.Objects;

/* compiled from: RxLifecycle.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c<V> {

    /* renamed from: a, reason: collision with root package name */
    private final Observable<V> f3475a;

    public static <T> c<T> a(Observable<T> observable) {
        return new c<>(observable);
    }

    public static c<b> a(AppCompatActivity appCompatActivity) {
        return a(((AppCompatActivity) ZeusTransformUtils.wrapperContextForParams(appCompatActivity, AppCompatActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager());
    }

    public static c<b> a(FragmentManager fragmentManager) {
        a aVar = (a) ZeusTransformUtils.preCheckCast(fragmentManager.findFragmentByTag("_LIVE_LIFECYCLE_BINDING_FRAGMENT_"), a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            aVar = new a();
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            beginTransaction.add(aVar, "_LIVE_LIFECYCLE_BINDING_FRAGMENT_");
            beginTransaction.commitAllowingStateLoss();
        } else if (aVar.isDetached()) {
            FragmentTransaction beginTransaction2 = fragmentManager.beginTransaction();
            beginTransaction2.attach(aVar);
            beginTransaction2.commitAllowingStateLoss();
        }
        return a((Observable) aVar.a());
    }

    private c(Observable<V> observable) {
        this.f3475a = observable;
    }

    public <T> ObservableTransformer<T, T> a(V v) {
        a(v, "event == null");
        return new com.bytedance.android.live.core.rxutils.b_.a_.b(this.f3475a, v);
    }

    public static <T> T a(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }
}
