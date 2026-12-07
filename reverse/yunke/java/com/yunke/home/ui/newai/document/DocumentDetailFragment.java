package com.yunke.home.ui.newai.document;
public final class DocumentDetailFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final com.yunke.home.ui.newai.document.ChunkAdapter e;
    public com.yunke.home.model.response.Document f;
    public int g;
    public final int h;
    public final java.text.SimpleDateFormat i;

    public DocumentDetailFragment()
    {
        java.text.SimpleDateFormat v0_8 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.newai.document.DocumentDetailFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.newai.document.DocumentDetailFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.newai.document.DocumentDetailViewModel), new com.yunke.home.ui.newai.document.DocumentDetailFragment$special$$inlined$viewModels$default$3(v0_8), new com.yunke.home.ui.newai.document.DocumentDetailFragment$special$$inlined$viewModels$default$4(0, v0_8), new com.yunke.home.ui.newai.document.DocumentDetailFragment$special$$inlined$viewModels$default$5(this, v0_8));
        this.e = new com.yunke.home.ui.newai.document.ChunkAdapter();
        this.h = 20;
        this.i = new java.text.SimpleDateFormat("yyyy/MM/dd HH:mm", java.util.Locale.getDefault());
        return;
    }

    public static final synthetic int J(com.yunke.home.ui.newai.document.DocumentDetailFragment p0)
    {
        return p0.h;
    }

    private final void L()
    {
        androidx.lifecycle.LiveData v0_1 = this.K().c();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.newai.document.DocumentDetailFragment$b v3_1 = new com.yunke.home.ui.newai.document.DocumentDetailFragment$b;
        v3_1(new com.yunke.home.ui.newai.document.DocumentDetailFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentDocumentDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.newai.document.DocumentDetailFragment$a(this));
        return;
    }

    public void B()
    {
        super.B();
        this.g = (this.g + this.h);
        String v0_3 = this.f;
        if (v0_3 != null) {
            this.K().e(v0_3.getDataset_id(), v0_3.getId(), this.g, this.h);
            return;
        } else {
            return;
        }
    }

    public void C()
    {
        super.C();
        this.g = 0;
        String v0_2 = this.f;
        if (v0_2 != null) {
            this.K().f(v0_2.getDataset_id(), v0_2.getId(), this.h);
            return;
        } else {
            return;
        }
    }

    public s.b F(android.view.View p9, android.os.Bundle p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "view");
        ((com.yunke.home.databinding.FragmentDocumentDetailBinding) this.getVb()).baseListLayout.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        com.yunke.home.ui.newai.document.ChunkAdapter v2 = this.e;
        androidx.recyclerview.widget.RecyclerView v3 = ((com.yunke.home.databinding.FragmentDocumentDetailBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v2, v3, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.newai.document.DocumentDetailViewModel K()
    {
        return ((com.yunke.home.ui.newai.document.DocumentDetailViewModel) this.d.getValue());
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        int v2_2 = this.getArguments();
        if (v2_2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.home.model.response.Document) v2_2.getParcelable("key_document"));
        }
        this.f = v2_1;
        this.initView();
        this.L();
        this.c();
        return;
    }
}
