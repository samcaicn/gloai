package com.bytedance.android.live.core.rxutils.a;

import android.os.Looper;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;

/* compiled from: RxView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    static final Object f3402a = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Observer<?> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        observer2.onError(new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName()));
        return false;
    }

    public static Observable<Object> a(View view) {
        return new b(view);
    }
}
