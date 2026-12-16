package com.bytedance.android.livesdk.ak;

import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.Subject;

/* compiled from: RxBus.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private static volatile a b;
    private final Subject<Object> a = PublishSubject.create().toSerialized();

    private a() {
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a();
                }
            }
        }
        return b;
    }

    public void a(Object obj) {
        this.a.onNext(obj);
    }

    public <T> Observable<T> a(Class<T> cls) {
        return this.a.ofType(cls).observeOn(AndroidSchedulers.mainThread());
    }
}
