package com.bytedance.android.live.uikit.recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LoadMoreRecyclerViewAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends com.bytedance.android.live.uikit.recyclerview.b {
    private b b;
    private InterfaceC0028a c;

    /* compiled from: LoadMoreRecyclerViewAdapter.java */
    /* renamed from: com.bytedance.android.live.uikit.recyclerview.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0028a {
        void a(boolean z);
    }

    public int b() {
        return -1;
    }

    public void a(InterfaceC0028a interfaceC0028a) {
        this.c = (InterfaceC0028a) ZeusTransformUtils.wrapperContextForParams(interfaceC0028a, InterfaceC0028a.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.uikit.recyclerview.b
    public void a(RecyclerView.ViewHolder viewHolder) {
        if (ZeusTransformUtils.instanceOf(viewHolder, b.class)) {
            ((b) ZeusTransformUtils.preCheckCast(viewHolder, b.class, "com.byted.broadcast.lite")).a();
            ViewGroup.LayoutParams layoutParams = (RecyclerView.LayoutParams) ZeusTransformUtils.preCheckCast(this.b.itemView.getLayoutParams(), RecyclerView.LayoutParams.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(layoutParams, StaggeredGridLayoutManager.LayoutParams.class)) {
                ((StaggeredGridLayoutManager.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, StaggeredGridLayoutManager.LayoutParams.class, "com.byted.broadcast.lite")).setFullSpan(true);
            }
            this.b.itemView.setLayoutParams(layoutParams);
        }
    }

    @Override // com.bytedance.android.live.uikit.recyclerview.b
    public RecyclerView.ViewHolder a(ViewGroup viewGroup) {
        LoadingStatusView loadingStatusView = new LoadingStatusView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        int a = a((View) viewGroup);
        int dimensionPixelSize = ZeusTransformUtils.getResources(viewGroup, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.default_list_loadmore_progressbar, "dimen", "default_list_loadmore_progressbar"));
        loadingStatusView.setLayoutParams(a(-1, a));
        LoadingStatusView.a aVar = new LoadingStatusView.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        aVar.b(dimensionPixelSize).a(ZeusTransformUtils.mapRes(R.string.load_status_click_retry, "string", "load_status_click_retry"), new View.OnClickListener() { // from class: com.bytedance.android.live.uikit.recyclerview.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.this.c != null) {
                    a.this.c.a(true);
                }
            }
        });
        if (b() > 0) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), b(), viewGroup, false, "com.byted.broadcast.lite");
            inflate.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.live.uikit.recyclerview.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (a.this.c != null) {
                        a.this.c.a(true);
                    }
                }
            });
            aVar.c(inflate);
        }
        aVar.a(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), a(), viewGroup, false, "com.byted.broadcast.lite"));
        loadingStatusView.setBuilder(aVar);
        b bVar = new b(loadingStatusView);
        this.b = bVar;
        return bVar;
    }

    public int a() {
        return ZeusTransformUtils.mapRes(R.layout.liveuikit_layout_loading_more, "layout", "liveuikit_layout_loading_more");
    }

    public RecyclerView.LayoutParams a(int i, int i2) {
        return new RecyclerView.LayoutParams(i, i2);
    }

    public int a(View view) {
        return ZeusTransformUtils.getResources(view, "com.byted.broadcast.lite").getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.default_list_loadmore_height, "dimen", "default_list_loadmore_height"));
    }

    @Override // com.bytedance.android.live.uikit.recyclerview.b
    public final int getItemCount() {
        if (e() == 0) {
            return 0;
        }
        return super.getItemCount();
    }

    public void c() {
        b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.b();
    }

    public void d() {
        b bVar = this.b;
        if (bVar == null) {
            return;
        }
        bVar.c();
    }

    /* compiled from: LoadMoreRecyclerViewAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    class b extends RecyclerView.ViewHolder {
        public b(View view) {
            super(view);
        }

        public void a() {
            if (!((LoadingStatusView) ZeusTransformUtils.preCheckCast(this.itemView, LoadingStatusView.class, "com.byted.broadcast.lite")).b() || a.this.c == null) {
                return;
            }
            a.this.c.a(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            ((LoadingStatusView) ZeusTransformUtils.preCheckCast(this.itemView, LoadingStatusView.class, "com.byted.broadcast.lite")).c();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            ((LoadingStatusView) ZeusTransformUtils.preCheckCast(this.itemView, LoadingStatusView.class, "com.byted.broadcast.lite")).a();
        }
    }
}
