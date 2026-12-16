package com.bytedance.android.live.core.g;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* compiled from: BaseViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class a<T> extends RecyclerView.ViewHolder {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3369a;

    /* renamed from: b, reason: collision with root package name */
    private final CompositeDisposable f3370b;

    /* JADX WARN: Multi-variable type inference failed */
    public T a(Object obj) {
        return obj;
    }

    public abstract void a(T t, int i);

    public boolean b() {
        return false;
    }

    public void a(Disposable disposable) {
        this.f3370b.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    public a(View view) {
        super(view);
        this.f3369a = false;
        this.f3370b = new CompositeDisposable();
    }

    public void a() {
        this.f3370b.clear();
    }

    public void c() {
        this.f3369a = true;
    }

    public void d() {
        this.f3369a = false;
    }

    public boolean e() {
        return this.f3369a;
    }
}
