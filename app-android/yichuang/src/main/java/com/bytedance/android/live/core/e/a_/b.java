package com.bytedance.android.live.core.e.a_;

import android.content.Context;
import android.database.Observable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.paging.PagedList;
import androidx.paging.PagedListAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.j;
import com.bytedance.android.live.core.d.b;
import com.bytedance.android.live.core.e.a_.b;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PagingAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class b<T> extends PagedListAdapter<T, RecyclerView.ViewHolder> {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.live.core.e.d.a<T> f3324a;

    /* renamed from: b, reason: collision with root package name */
    private final Observer<PagedList<T>> f3325b;

    /* renamed from: c, reason: collision with root package name */
    private final Observer<com.bytedance.android.live.core.d.b> f3326c;
    private final Observer<com.bytedance.android.live.core.d.b> d;
    private final Observer<Boolean> e;
    private final Observer<Boolean> f;
    private final Observer<Integer> g;
    private b.a h;
    private b.a i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private final b<T>.C0100b q;
    private final b<T>.a r;

    public abstract int a(int i, T t);

    public int b() {
        return -8888;
    }

    public abstract RecyclerView.ViewHolder d(ViewGroup viewGroup, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.d.b bVar) {
        if (bVar == null) {
            return;
        }
        a(bVar.f3315a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Boolean bool) {
        a((bool == null || bool.booleanValue()) ? false : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        if (bool == null) {
            return;
        }
        b(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        if (num == null || num.intValue() < 0 || num.intValue() >= getItemCount()) {
            return;
        }
        notifyItemChanged(num.intValue());
    }

    public b(DiffUtil.ItemCallback<T> itemCallback) {
        super(itemCallback);
        this.f3325b = new Observer() { // from class: com.bytedance.android.live.core.e.a_.-$$Lambda$1k4lUkbB4GUyKpusBz9BiTKgTwk
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                b.this.submitList((PagedList) obj);
            }
        };
        this.f3326c = new Observer() { // from class: com.bytedance.android.live.core.e.a_.-$$Lambda$b$71fm82ESCTiVKaha8dAv2Yx3YYw
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                b.this.a((com.bytedance.android.live.core.d.b) obj);
            }
        };
        this.d = new Observer<com.bytedance.android.live.core.d.b>() { // from class: com.bytedance.android.live.core.e.a_.b.1
            @Override // androidx.lifecycle.Observer
            public /* synthetic */ void onChanged(com.bytedance.android.live.core.d.b bVar) {
                a((com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.core.d.b bVar) {
                if (bVar == null) {
                    return;
                }
                b.this.i = bVar.f3315a;
                b bVar2 = b.this;
                bVar2.a(bVar2.h);
            }
        };
        this.e = new Observer() { // from class: com.bytedance.android.live.core.e.a_.-$$Lambda$b$u4Ac3Zlzmof6O2LNwFN9sf98vlk
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                b.this.b((Boolean) obj);
            }
        };
        this.f = new Observer() { // from class: com.bytedance.android.live.core.e.a_.-$$Lambda$b$JHCiA30mTMNUXXu9szl-B50hxGY
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                b.this.a((Boolean) obj);
            }
        };
        this.g = new Observer() { // from class: com.bytedance.android.live.core.e.a_.-$$Lambda$b$G1h8-av8reyGyNdkleA2zDMvXDA
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                b.this.a((Integer) obj);
            }
        };
        this.h = null;
        this.i = null;
        this.j = false;
        this.n = true;
        this.o = true;
        this.p = true;
        b<T>.C0100b c0100b = new C0100b();
        this.q = c0100b;
        this.r = new a();
        super.registerAdapterDataObserver(c0100b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -559038738) {
            return a(viewGroup, i);
        }
        if (i == -559038737) {
            return c(viewGroup, i);
        }
        if (i == -1091576148 || i == -1091576149) {
            return b(viewGroup, i);
        }
        if (i == -1091641683) {
            return e(viewGroup, i);
        }
        return d(viewGroup, i);
    }

    public RecyclerView.ViewHolder a(ViewGroup viewGroup, int i) {
        throw new RuntimeException("create your header view holder");
    }

    public RecyclerView.ViewHolder b(ViewGroup viewGroup, int i) {
        if (i == -1091576148) {
            return new c(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_douyin_core_rv_loading_more, "layout", "ttlive_douyin_core_rv_loading_more"), viewGroup, false, "com.byted.broadcast.lite"), this.f3324a);
        }
        if (i == -1091576149) {
            return new e(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_core_rv_loading_error, "layout", "ttlive_core_rv_loading_error"), viewGroup, false, "com.byted.broadcast.lite"), this.f3324a);
        }
        throw new RuntimeException("unknown footer type");
    }

    public RecyclerView.ViewHolder c(ViewGroup viewGroup, int i) {
        return new d(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_core_rv_loading_end, "layout", "ttlive_core_rv_loading_end"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    public RecyclerView.ViewHolder e(ViewGroup viewGroup, int i) {
        return new d(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), a(), viewGroup, false, "com.byted.broadcast.lite"));
    }

    public int a() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_core_rv_loading_empty, "layout", "ttlive_core_rv_loading_empty");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType == -559038738) {
            c(viewHolder, i);
            return;
        }
        if (itemViewType == -559038737) {
            d(viewHolder, i);
            return;
        }
        if (itemViewType == -1091576148 || itemViewType == -1091576149) {
            e(viewHolder, i);
        } else if (itemViewType == -1091641683) {
            b(viewHolder, i);
        } else {
            a(viewHolder, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(RecyclerView.ViewHolder viewHolder, int i) {
        if (ZeusTransformUtils.instanceOf(viewHolder, com.bytedance.android.live.core.g.a.class)) {
            T item = getItem(i);
            if (ZeusTransformUtils.instanceOf(item, j.class)) {
                Object a2 = ((j) ZeusTransformUtils.preCheckCast(item, j.class, "com.byted.broadcast.lite")).a();
                com.bytedance.android.live.core.g.a aVar = (com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite");
                aVar.a(aVar.a(a2), i);
            } else {
                ((com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite")).a(item, i);
            }
            if (((com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite")).b()) {
                a(viewHolder);
            }
        }
    }

    public void b(RecyclerView.ViewHolder viewHolder, int i) {
        a(viewHolder);
    }

    public void c(RecyclerView.ViewHolder viewHolder, int i) {
        a(viewHolder);
    }

    public void a(RecyclerView.ViewHolder viewHolder) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(viewHolder.itemView.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(layoutParams, StaggeredGridLayoutManager.LayoutParams.class)) {
            ((StaggeredGridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, StaggeredGridLayoutManager.LayoutParams.class, "com.byted.broadcast.lite")).setFullSpan(true);
        }
    }

    public void d(RecyclerView.ViewHolder viewHolder, int i) {
        a(viewHolder);
    }

    public void e(RecyclerView.ViewHolder viewHolder, int i) {
        a(viewHolder);
        if (ZeusTransformUtils.instanceOf(viewHolder, glide.class)) {
            ((f) ZeusTransformUtils.preCheckCast(viewHolder, glide.class, "com.byted.broadcast.lite")).a();
        } else if (ZeusTransformUtils.instanceOf(viewHolder, e.class)) {
            ((e) ZeusTransformUtils.preCheckCast(viewHolder, e.class, "com.byted.broadcast.lite")).a(i() || f() == 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (ZeusTransformUtils.instanceOf(viewHolder, com.bytedance.android.live.core.g.a.class)) {
            ((com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite")).c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (ZeusTransformUtils.instanceOf(viewHolder, com.bytedance.android.live.core.g.a.class)) {
            ((com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite")).d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        if (ZeusTransformUtils.instanceOf(viewHolder, com.bytedance.android.live.core.g.a.class)) {
            ((com.bytedance.android.live.core.g.a) ZeusTransformUtils.preCheckCast(viewHolder, com.bytedance.android.live.core.g.a.class, "com.byted.broadcast.lite")).a();
        } else if (ZeusTransformUtils.instanceOf(viewHolder, glide.class)) {
            ((f) ZeusTransformUtils.preCheckCast(viewHolder, glide.class, "com.byted.broadcast.lite")).b();
        } else if (ZeusTransformUtils.instanceOf(viewHolder, e.class)) {
            ((e) ZeusTransformUtils.preCheckCast(viewHolder, e.class, "com.byted.broadcast.lite")).a();
        }
    }

    @Override // androidx.paging.PagedListAdapter
    public T getItem(int i) {
        int f2 = f() + (h() ? 1 : 0);
        if (h() && i == 0) {
            return null;
        }
        if (l() && i == f2) {
            return null;
        }
        if (g() && i == f2) {
            return null;
        }
        if (n() && i == f2) {
            return null;
        }
        return a(b(i));
    }

    public T a(int i) {
        if (i < 0 || i >= f()) {
            return null;
        }
        return (T) super.getItem(i);
    }

    public int b(int i) {
        return i - (h() ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int itemCount = getItemCount() - 1;
        if (n() && i == 0) {
            return -1091641683;
        }
        if (h() && i == 0) {
            return -559038738;
        }
        if (l() && i == itemCount) {
            return k() ? -1091576149 : -1091576148;
        }
        if (g() && i == itemCount) {
            return -559038737;
        }
        int b2 = b(i);
        if (b2 >= f()) {
            return b();
        }
        return a(b2, (int) a(b2));
    }

    public boolean c() {
        return this.n;
    }

    public boolean d() {
        return this.o;
    }

    public boolean e() {
        return this.p;
    }

    @Override // androidx.paging.PagedListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        boolean h = h();
        boolean g = g();
        boolean n = n();
        boolean l = l();
        return (h ? 1 : 0) + f() + (g ? 1 : 0) + (l ? 1 : 0) + (n ? 1 : 0);
    }

    private boolean n() {
        return i() && c() && !h();
    }

    public int f() {
        return super.getItemCount();
    }

    public boolean g() {
        return !i() && f() != 0 && this.k && e();
    }

    public void a(boolean z) {
        if (this.k == z || i()) {
            this.k = z;
            return;
        }
        this.k = z;
        int f2 = f();
        if (z) {
            notifyItemInserted(f2);
        } else {
            notifyItemRemoved(f2);
        }
    }

    public boolean h() {
        return this.l;
    }

    public void b(boolean z) {
        if (this.m == z) {
            return;
        }
        this.m = z;
        notifyDataSetChanged();
    }

    public boolean i() {
        return this.m;
    }

    public void a(b.a aVar) {
        boolean z = this.j;
        this.h = aVar;
        boolean l = l();
        int f2 = f();
        if (!z && l) {
            notifyItemInserted(f2);
        } else if (z && !l) {
            notifyItemRemoved(getItemCount());
        } else if (z && l) {
            notifyItemRemoved(f2);
            notifyItemInserted(f2);
        }
        this.j = l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void registerAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        this.r.registerObserver(adapterDataObserver);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        this.r.unregisterObserver(adapterDataObserver);
    }

    public boolean j() {
        return this.h == b.a.RUNNING;
    }

    public boolean k() {
        return this.h == b.a.FAILED;
    }

    public boolean l() {
        b.a aVar;
        if (g() || !d() || (aVar = this.i) == null) {
            return false;
        }
        if (aVar == b.a.SUCCESS) {
            return j() || k();
        }
        if (this.i == b.a.FAILED) {
            return k();
        }
        return false;
    }

    public com.bytedance.android.live.core.e.d.a<T> m() {
        return this.f3324a;
    }

    public void a(com.bytedance.android.live.core.e.d.a<T> aVar) {
        com.bytedance.android.live.core.e.d.a<T> aVar2 = this.f3324a;
        if (aVar2 != null) {
            aVar2.a().removeObserver(this.f3325b);
            this.f3324a.b().removeObserver(this.f3326c);
            this.f3324a.c().removeObserver(this.d);
            this.f3324a.i().removeObserver(this.e);
            this.f3324a.h().removeObserver(this.f);
            this.f3324a.j().removeObserver(this.g);
        }
        this.f3324a = aVar;
        if (aVar == null) {
            return;
        }
        aVar.a().observeForever(this.f3325b);
        aVar.b().observeForever(this.f3326c);
        aVar.c().observeForever(this.d);
        aVar.i().observeForever(this.e);
        aVar.h().observeForever(this.f);
        aVar.j().observeForever(this.g);
    }

    /* compiled from: PagingAdapter.java */
    /* renamed from: com.bytedance.android.live.core.e.a_.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class C0100b extends RecyclerView.AdapterDataObserver {
        C0100b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            b.this.r.a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2) {
            b.this.r.a(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            b.this.r.b(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            b.this.r.c(i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            b.this.r.d(i, i2);
        }
    }

    /* compiled from: PagingAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class a extends Observable<RecyclerView.AdapterDataObserver> {
        a() {
        }

        public void a() {
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((RecyclerView.AdapterDataObserver) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), RecyclerView.AdapterDataObserver.class, "com.byted.broadcast.lite")).onChanged();
            }
        }

        private int a(int i) {
            return b.this.h() ? i + 1 : i;
        }

        public void a(int i, int i2) {
            a(i, i2, null);
        }

        public void a(int i, int i2, Object obj) {
            int a2 = a(i);
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((RecyclerView.AdapterDataObserver) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), RecyclerView.AdapterDataObserver.class, "com.byted.broadcast.lite")).onItemRangeChanged(a2, i2, obj);
            }
        }

        public void b(int i, int i2) {
            int a2 = a(i);
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((RecyclerView.AdapterDataObserver) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), RecyclerView.AdapterDataObserver.class, "com.byted.broadcast.lite")).onItemRangeInserted(a2, i2);
            }
        }

        public void c(int i, int i2) {
            int a2 = a(i);
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((RecyclerView.AdapterDataObserver) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), RecyclerView.AdapterDataObserver.class, "com.byted.broadcast.lite")).onItemRangeRemoved(a2, i2);
            }
        }

        public void d(int i, int i2) {
            int a2 = a(i);
            int a3 = a(i2);
            for (int size = this.mObservers.size() - 1; size >= 0; size--) {
                ((RecyclerView.AdapterDataObserver) ZeusTransformUtils.preCheckCast(this.mObservers.get(size), RecyclerView.AdapterDataObserver.class, "com.byted.broadcast.lite")).onItemRangeMoved(a2, a3, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PagingAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class f extends RecyclerView.ViewHolder {
        public void a() {
        }

        public void b() {
        }

        f(View view) {
            super(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PagingAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class c extends f {

        /* renamed from: a, reason: collision with root package name */
        private ViewGroup f3330a;

        /* renamed from: b, reason: collision with root package name */
        private View f3331b;

        /* renamed from: c, reason: collision with root package name */
        private com.bytedance.android.live.core.e.d.a f3332c;

        @Override // com.bytedance.android.live.core.e.a_.b.f
        public void b() {
        }

        c(View view, com.bytedance.android.live.core.e.d.a aVar) {
            super(view);
            this.f3332c = aVar;
            this.f3330a = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.loading_container, "id", "loading_container")), ViewGroup.class, "com.byted.broadcast.lite");
            View douyinLoadingLayout = new DouyinLoadingLayout((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            this.f3331b = douyinLoadingLayout;
            this.f3330a.addView(douyinLoadingLayout);
        }

        @Override // com.bytedance.android.live.core.e.a_.b.f
        public void a() {
            this.f3332c.b().observeForever(new Observer<com.bytedance.android.live.core.d.b>() { // from class: com.bytedance.android.live.core.e.a_.b.c.1
                @Override // androidx.lifecycle.Observer
                public /* synthetic */ void onChanged(com.bytedance.android.live.core.d.b bVar) {
                    a((com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite"));
                }

                public void a(com.bytedance.android.live.core.d.b bVar) {
                    if (bVar == null) {
                        return;
                    }
                    if (bVar.a()) {
                        c.this.f3331b.setVisibility(0);
                    } else {
                        c.this.f3331b.setVisibility(8);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PagingAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class e extends RecyclerView.ViewHolder {

        /* renamed from: a, reason: collision with root package name */
        private com.bytedance.android.live.core.e.d.a f3334a;

        /* renamed from: b, reason: collision with root package name */
        private View f3335b;

        /* renamed from: c, reason: collision with root package name */
        private TextView f3336c;

        public void a() {
        }

        e(View view, com.bytedance.android.live.core.e.d.a aVar) {
            super(view);
            this.f3334a = aVar;
            this.f3335b = view.findViewById(ZeusTransformUtils.mapRes(R.id.error_icon, "id", "error_icon"));
            this.f3336c = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.error_tips, "id", "error_tips")), TextView.class, "com.byted.broadcast.lite");
        }

        public void a(boolean z) {
            com.bytedance.android.live.core.d.b bVar = (com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(this.f3334a.c().getValue(), com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite");
            View findViewById = this.itemView.findViewById(ZeusTransformUtils.mapRes(R.id.status_error, "id", "status_error"));
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (bVar != null && bVar.b() && z) {
                layoutParams.height = -1;
                this.f3335b.setVisibility(0);
                TextView textView = this.f3336c;
                textView.setTextColor(ZeusTransformUtils.getResources(textView, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_s12, "color", "ttlive_core_s12")));
                this.f3336c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_core_load_status_retry, "string", "ttlive_core_load_status_retry"));
            } else {
                layoutParams.height = -2;
                this.f3335b.setVisibility(8);
                TextView textView2 = this.f3336c;
                textView2.setTextColor(ZeusTransformUtils.getResources(textView2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_s1, "color", "ttlive_core_s1")));
                this.f3336c.setText(ZeusTransformUtils.mapRes(R.string.ttlive_core_load_status_click_retry, "string", "ttlive_core_load_status_click_retry"));
            }
            findViewById.setLayoutParams(layoutParams);
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.core.e.a_.-$$Lambda$b$e$WKzfrjNfcOyVRJeq6uX_belJH5M
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.e.this.a(view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(View view) {
            this.f3334a.g();
        }
    }

    /* compiled from: PagingAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class d extends RecyclerView.ViewHolder {
        public d(View view) {
            super(view);
        }
    }
}
