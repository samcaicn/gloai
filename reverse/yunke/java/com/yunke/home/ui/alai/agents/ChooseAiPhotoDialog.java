package com.yunke.home.ui.alai.agents;
public final class ChooseAiPhotoDialog extends com.lxj.xpopup.core.BottomPopupView {
    public androidx.recyclerview.widget.RecyclerView A;
    public com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog$a w;
    public String x;
    public final java.util.List y;
    public com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter z;

    public ChooseAiPhotoDialog(android.content.Context p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "urls");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "list");
        super(p2);
        super.x = p3;
        super.y = p4;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog.T(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog.S(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog.R(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog.U(p0, p1, p2, p3);
        return;
    }

    public static final void R(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void S(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog$a v2_1 = p1.w;
        if (v2_1 != null) {
            v2_1.a(p1.getChooseUrl());
        }
        p1.p();
        return;
    }

    public static final void T(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void U(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_4 = p1.z;
        p3 = 0;
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_4 = 0;
        }
        String v2_1 = ((com.yunke.home.model.vo.EnterpriseEntity) v2_4.getItem(p4));
        if (v2_1 != null) {
            p1.x = v2_1.getIcon();
            String v2_3 = p1.z;
            if (v2_3 != null) {
                p3 = v2_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            java.util.List v1_1 = p1.getList();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.home.model.vo.EnterpriseEntity>");
            p3.submitList(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v1_1));
            return;
        } else {
            return;
        }
    }

    private final String getChooseUrl()
    {
        String v3_1 = this.z;
        Object v0_0 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        String v3_6 = v3_1.getItems().iterator();
        while (v3_6.hasNext()) {
            Object v1_1 = v3_6.next();
            if (((com.yunke.home.model.vo.EnterpriseEntity) v1_1).isChoose()) {
                v0_0 = v1_1;
                break;
            }
        }
        Object v0_1 = ((com.yunke.home.model.vo.EnterpriseEntity) v0_0);
        if (v0_1 == null) {
            return "";
        } else {
            return v0_1.getIcon();
        }
    }

    private final java.util.List getList()
    {
        if (!this.y.isEmpty()) {
            java.util.Iterator v1_3 = this.y;
            java.util.ArrayList v2_0 = new java.util.ArrayList(kotlin.collections.p.t(v1_3, 10));
            java.util.Iterator v1_1 = v1_3.iterator();
            while (v1_1.hasNext()) {
                boolean v3_2 = ((String) v1_1.next());
                com.yunke.home.model.vo.EnterpriseEntity v4_1 = new com.yunke.home.model.vo.EnterpriseEntity(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                v4_1.setIcon(v3_2);
                v4_1.setChoose(kotlin.jvm.internal.Intrinsics.areEqual(this.x, v3_2));
                v2_0.add(v4_1);
            }
            return v2_0;
        } else {
            return kotlin.collections.o.j();
        }
    }

    public void D()
    {
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_cancel)).setOnClickListener(new com.yunke.home.ui.alai.agents.i(this));
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_choose)).setOnClickListener(new com.yunke.home.ui.alai.agents.j(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.cl_close)).setOnClickListener(new com.yunke.home.ui.alai.agents.k(this));
        this.A = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv));
        this.z = new com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter();
        com.yunke.home.ui.alai.agents.l v0_13 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter v1_5 = this.A;
        if (v1_5 != null) {
            v1_5.setLayoutManager(v0_13);
        }
        com.yunke.home.ui.alai.agents.l v0_14 = this.A;
        com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter v1_6 = 0;
        if (v0_14 != null) {
            java.util.List v3_0 = this.z;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_0 = 0;
            }
            v0_14.setAdapter(v3_0);
        }
        com.yunke.home.ui.alai.agents.l v0_15 = this.A;
        if (v0_15 != null) {
            v0_15.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(13, 0));
        }
        com.yunke.home.ui.alai.agents.l v0_16 = this.z;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_16 = 0;
        }
        v0_16.submitList(this.getList());
        com.yunke.home.ui.alai.agents.l v0_17 = this.z;
        if (v0_17 != null) {
            v1_6 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1_6.setOnItemClickListener(new com.yunke.home.ui.alai.agents.l(this));
        return;
    }

    public final com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog V(com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_photo_ai;
    }
}
