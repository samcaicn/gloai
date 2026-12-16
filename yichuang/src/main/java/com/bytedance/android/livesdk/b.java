package com.bytedance.android.livesdk;

import androidx.lifecycle.MutableLiveData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;

/* compiled from: DialogAndTipManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private static volatile b c;
    private static volatile int d;
    public MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final Observable<Boolean> b;
    private final PublishSubject<Boolean> e;

    public b() {
        PublishSubject<Boolean> create = PublishSubject.create();
        this.e = create;
        this.b = create.observeOn(AndroidSchedulers.mainThread());
    }

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    public void b() {
        d++;
        this.a.postValue(true);
    }

    public void c() {
        d--;
        if (d < 0) {
            d = 0;
        }
        if (d == 0) {
            this.a.postValue(false);
        }
    }

    public boolean d() {
        return d > 0 || c.a().d();
    }

    public void e() {
        c.a().e();
        d = 0;
    }
}
