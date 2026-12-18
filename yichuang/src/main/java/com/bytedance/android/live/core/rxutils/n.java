package com.bytedance.android.live.core.rxutils;

import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RxViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class n extends ViewModel {

    /* renamed from: a, reason: collision with root package name */
    private final CompositeDisposable f3505a = new CompositeDisposable();

    /* renamed from: b, reason: collision with root package name */
    private final BehaviorSubject<com.bytedance.android.live.core.rxutils.b_.b> f3506b = BehaviorSubject.create();

    /* renamed from: c, reason: collision with root package name */
    private final List<Pair<LiveData, Observer>> f3507c = new ArrayList();

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.f3505a.clear();
        Iterator<Pair<LiveData, Observer>> it = this.f3507c.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
            ((LiveData) ZeusTransformUtils.preCheckCast(pair.first, LiveData.class, "com.byted.broadcast.lite")).removeObserver((Observer) ZeusTransformUtils.preCheckCast(pair.second, Observer.class, "com.byted.broadcast.lite"));
        }
        this.f3507c.clear();
        this.f3506b.onNext(com.bytedance.android.live.core.rxutils.b_.b.DESTROY);
    }

    public final void a(Disposable disposable) {
        this.f3505a.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }
}
