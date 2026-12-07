package com.yunke.home.ui.interactionbank.choosegroup;
public final class ChooseGroupDialogFragment extends com.lxj.xpopup.core.BottomPopupView {
    public final com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter w;
    public com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment$a x;
    public androidx.recyclerview.widget.RecyclerView y;
    public java.util.List z;

    public ChooseGroupDialogFragment(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.w = new com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter();
        super.z = new java.util.ArrayList();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment.S(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment.R(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment.Q(p0, p1);
        return;
    }

    public static final void Q(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void R(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void S(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p2.w.n() != -1) {
            com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment$a v3_3 = p2.x;
            if (v3_3 != null) {
                com.yunke.home.model.vo.GroupVO v0_3 = p2.w;
                com.yunke.home.model.vo.GroupVO v0_0 = v0_3.getItem(v0_3.n());
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
                v3_3.a(((com.yunke.home.model.vo.GroupVO) v0_0));
            }
        }
        p2.p();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter v0_10 = this.findViewById(com.yunke.home.R$id.rv);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "findViewById(...)");
        this.y = ((androidx.recyclerview.widget.RecyclerView) v0_10);
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new o2.b(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new o2.c(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_ok)).setOnClickListener(new o2.d(this));
        this.w.setAnimationEnable(1);
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter v0_11 = this.y;
        android.content.Context v2_0 = 0;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRv");
            v0_11 = 0;
        }
        v0_11.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3));
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter v0_12 = this.y;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRv");
            v0_12 = 0;
        }
        v0_12.setAdapter(this.w);
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter v0_13 = this.y;
        if (v0_13 != null) {
            v2_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRv");
        }
        v2_0.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(3, 10, 0));
        this.w.setStateViewEnable(1);
        this.w.setStateView(new com.yunke.home.view.EmptyView(this.getContext(), com.yunke.home.R$drawable.icon_empty_bg, w.d.d(com.yunke.home.R$string.empty_msg), 300));
        this.w.submitList(this.z);
        return;
    }

    public final com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment T(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.x = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_group;
    }

    public int getMaxHeight()
    {
        return ((int) (((double) com.lxj.xpopup.util.e.q(this.getContext())) * 4603579539098121011));
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setData(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        this.z.clear();
        this.z.addAll(p2);
        this.w.notifyDataSetChanged();
        return;
    }
}
