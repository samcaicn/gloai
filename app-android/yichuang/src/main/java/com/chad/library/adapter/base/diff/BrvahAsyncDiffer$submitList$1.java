package com.chad.library.adapter.base.diff;

import androidx.recyclerview.widget.DiffUtil;
import f.i.a.a.a.e.a;
import java.util.List;
import java.util.concurrent.Executor;
import l.m.b.f;

/* compiled from: BrvahAsyncDiffer.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class BrvahAsyncDiffer$submitList$1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BrvahAsyncDiffer f46915a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f46916b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f46917c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f46919e;

    /* compiled from: BrvahAsyncDiffer.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ DiffUtil.DiffResult f46921b;

        public a(DiffUtil.DiffResult diffResult) {
            this.f46921b = diffResult;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i2;
            i2 = BrvahAsyncDiffer$submitList$1.this.f46915a.f46911e;
            BrvahAsyncDiffer$submitList$1 brvahAsyncDiffer$submitList$1 = BrvahAsyncDiffer$submitList$1.this;
            if (i2 == brvahAsyncDiffer$submitList$1.f46918d) {
                brvahAsyncDiffer$submitList$1.f46915a.e(brvahAsyncDiffer$submitList$1.f46917c, this.f46921b, brvahAsyncDiffer$submitList$1.f46919e);
            }
        }
    }

    public BrvahAsyncDiffer$submitList$1(BrvahAsyncDiffer brvahAsyncDiffer, List list, List list2, int i2, Runnable runnable) {
        this.f46915a = brvahAsyncDiffer;
        this.f46916b = list;
        this.f46917c = list2;
        this.f46918d = i2;
        this.f46919e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        DiffUtil.DiffResult calculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.chad.library.adapter.base.diff.BrvahAsyncDiffer$submitList$1$result$1
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areContentsTheSame(int i2, int i3) {
                a aVar;
                Object obj = BrvahAsyncDiffer$submitList$1.this.f46916b.get(i2);
                Object obj2 = BrvahAsyncDiffer$submitList$1.this.f46917c.get(i3);
                if (obj != null && obj2 != null) {
                    aVar = BrvahAsyncDiffer$submitList$1.this.f46915a.f46913g;
                    return aVar.b().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public boolean areItemsTheSame(int i2, int i3) {
                a aVar;
                Object obj = BrvahAsyncDiffer$submitList$1.this.f46916b.get(i2);
                Object obj2 = BrvahAsyncDiffer$submitList$1.this.f46917c.get(i3);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                aVar = BrvahAsyncDiffer$submitList$1.this.f46915a.f46913g;
                return aVar.b().areItemsTheSame(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public Object getChangePayload(int i2, int i3) {
                a aVar;
                Object obj = BrvahAsyncDiffer$submitList$1.this.f46916b.get(i2);
                Object obj2 = BrvahAsyncDiffer$submitList$1.this.f46917c.get(i3);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                aVar = BrvahAsyncDiffer$submitList$1.this.f46915a.f46913g;
                return aVar.b().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getNewListSize() {
                return BrvahAsyncDiffer$submitList$1.this.f46917c.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public int getOldListSize() {
                return BrvahAsyncDiffer$submitList$1.this.f46916b.size();
            }
        });
        f.b(calculateDiff, "DiffUtil.calculateDiff(o…         }\n            })");
        executor = this.f46915a.f46908b;
        executor.execute(new a(calculateDiff));
    }
}
