package com.chad.library.adapter.base.diff;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.chad.library.adapter.base.BaseQuickAdapter;
import glide.i_.a.a.a.e.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import l.m.b.f;

/* compiled from: BrvahAsyncDiffer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class BrvahAsyncDiffer<T> {

    /* renamed from: a, reason: collision with root package name */
    public final ListUpdateCallback f46907a;

    /* renamed from: b, reason: collision with root package name */
    public Executor f46908b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f46909c;

    /* renamed from: d, reason: collision with root package name */
    public final List<b<T>> f46910d;

    /* renamed from: e, reason: collision with root package name */
    public int f46911e;

    /* renamed from: f, reason: collision with root package name */
    public final BaseQuickAdapter<T, ?> f46912f;

    /* renamed from: g, reason: collision with root package name */
    public final glide.i_.a.a.a.e.a<T> f46913g;

    /* compiled from: BrvahAsyncDiffer.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a implements Executor {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f46914a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            glide.f(runnable, IHostShare.ShareType.COMMAND);
            this.f46914a.post(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.concurrent.Executor] */
    public BrvahAsyncDiffer(BaseQuickAdapter<T, ?> baseQuickAdapter, glide.i_.a.a.a.e.a<T> aVar) {
        glide.f(baseQuickAdapter, "adapter");
        glide.f(aVar, "config");
        this.f46912f = baseQuickAdapter;
        this.f46913g = aVar;
        this.f46907a = new BrvahListUpdateCallback(baseQuickAdapter);
        a aVar2 = new a();
        this.f46909c = aVar2;
        var c2 = aVar.c();
        this.f46908b = c2 != 0 ? c2 : aVar2;
        this.f46910d = new CopyOnWriteArrayList();
    }

    public static /* synthetic */ void h(BrvahAsyncDiffer brvahAsyncDiffer, List list, Runnable runnable, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            runnable = null;
        }
        brvahAsyncDiffer.g(list, runnable);
    }

    public final void e(List<T> list, DiffUtil.DiffResult diffResult, Runnable runnable) {
        List<? extends T> data = this.f46912f.getData();
        this.f46912f.setData$com_github_CymChad_brvah(list);
        diffResult.dispatchUpdatesTo(this.f46907a);
        f(data, runnable);
    }

    public final void f(List<? extends T> list, Runnable runnable) {
        Iterator<b<T>> iterator2 = this.f46910d.iterator2();
        while (iterator2.getHasNext()) {
            iterator2.next().onCurrentListChanged(list, this.f46912f.getData());
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void g(List<T> list, Runnable runnable) {
        int i2 = this.f46911e + 1;
        this.f46911e = i2;
        if (list == this.f46912f.getData()) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<? extends T> data = this.f46912f.getData();
        if (list == null) {
            int size = this.f46912f.getData().size();
            this.f46912f.setData$com_github_CymChad_brvah(new ArrayList());
            this.f46907a.onRemoved(0, size);
            f(data, runnable);
            return;
        }
        if (!this.f46912f.getData().isEmpty()) {
            this.f46913g.a().execute(new BrvahAsyncDiffer$submitList$1(this, data, list, i2, runnable));
            return;
        }
        this.f46912f.setData$com_github_CymChad_brvah(list);
        this.f46907a.onInserted(0, list.size());
        f(data, runnable);
    }
}
