package com.yunke.helper.dialog;
public final class ChooseAiPhotoDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int C = 8;
    private androidx.recyclerview.widget.RecyclerView A;
    private com.chad.library.adapter.base.listener.OnItemClickListener B;
    private com.yunke.helper.dialog.ChooseAiPhotoDialog$OnClickListener w;
    private String x;
    private final java.util.List y;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiPhotoChooseDialogAdapter z;

    static ChooseAiPhotoDialog()
    {
        return;
    }

    public ChooseAiPhotoDialog(android.content.Context p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "urls");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "list");
        super(p2);
        super.x = p3;
        super.y = p4;
        super.B = new com.yunke.helper.dialog.i0(super);
        return;
    }

    public static synthetic void V(com.yunke.helper.dialog.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ChooseAiPhotoDialog.Z(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.dialog.ChooseAiPhotoDialog p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.dialog.ChooseAiPhotoDialog.c0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void X(com.yunke.helper.dialog.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ChooseAiPhotoDialog.a0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.dialog.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        com.yunke.helper.dialog.ChooseAiPhotoDialog.b0(p0, p1);
        return;
    }

    private static final void Z(com.yunke.helper.dialog.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void a0(com.yunke.helper.dialog.ChooseAiPhotoDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.dialog.ChooseAiPhotoDialog$OnClickListener v2_1 = p1.w;
        if (v2_1 != null) {
            v2_1.a(p1.getChooseUrl());
        }
        p1.t();
        return;
    }

    private static final void b0(com.yunke.helper.dialog.ChooseAiPhotoDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void c0(com.yunke.helper.dialog.ChooseAiPhotoDialog p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v2_4 = p1.z;
        p3 = 0;
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_4 = 0;
        }
        String v2_2 = ((com.yunke.common.net.entity.EnterpriseEntity) v2_4.getItem(p4)).getIcon();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mAdapter.getItem(position).icon");
        p1.x = v2_2;
        String v2_3 = p1.z;
        if (v2_3 != null) {
            p3 = v2_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        java.util.List v1_1 = p1.getList();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.EnterpriseEntity>");
        p3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v1_1));
        return;
    }

    private final String getChooseUrl()
    {
        String v0_0 = this.z;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        String v0_5 = v0_0.getData().iterator();
        while (v0_5.hasNext()) {
            Object v2_1 = v0_5.next();
            if (((com.yunke.common.net.entity.EnterpriseEntity) v2_1).isChoose()) {
                v1_0 = v2_1;
                break;
            }
        }
        String v1_1 = ((com.yunke.common.net.entity.EnterpriseEntity) v1_0);
        if (v1_1 == null) {
            return "";
        } else {
            String v0_2 = v1_1.getIcon();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "it.icon");
            return v0_2;
        }
    }

    private final java.util.List getList()
    {
        if (!this.y.isEmpty()) {
            com.yunke.util.j.a("getPhotoUrl=", this.x);
            java.util.Iterator v0_5 = this.y;
            java.util.ArrayList v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_5, 10));
            java.util.Iterator v0_1 = v0_5.iterator();
            while (v0_1.hasNext()) {
                boolean v2_3 = ((String) v0_1.next());
                com.yunke.common.net.entity.EnterpriseEntity v3_1 = new com.yunke.common.net.entity.EnterpriseEntity();
                v3_1.setIcon(v2_3);
                v3_1.setChoose(kotlin.jvm.internal.Intrinsics.areEqual(this.x, v2_3));
                v1_0.add(v3_1);
            }
            return v1_0;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    protected void J()
    {
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(new com.yunke.helper.dialog.j0(this));
        ((android.widget.TextView) this.findViewById(2131365131)).setOnClickListener(new com.yunke.helper.dialog.k0(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.dialog.l0(this));
        this.A = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364389));
        this.z = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiPhotoChooseDialogAdapter();
        com.chad.library.adapter.base.listener.OnItemClickListener v0_13 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiPhotoChooseDialogAdapter v1_5 = this.A;
        if (v1_5 != null) {
            v1_5.setLayoutManager(v0_13);
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_14 = this.A;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiPhotoChooseDialogAdapter v1_6 = 0;
        if (v0_14 != null) {
            java.util.List v3_0 = this.z;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_0 = 0;
            }
            v0_14.setAdapter(v3_0);
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_15 = this.A;
        if (v0_15 != null) {
            v0_15.addItemDecoration(new com.yunke.helper.utils.SpaceItemDecoration(13, 0));
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_16 = this.z;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_16 = 0;
        }
        java.util.List v3_3 = this.getList();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.EnterpriseEntity>");
        v0_16.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v3_3));
        com.chad.library.adapter.base.listener.OnItemClickListener v0_17 = this.z;
        if (v0_17 != null) {
            v1_6 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1_6.setOnItemClickListener(this.B);
        return;
    }

    public final com.yunke.helper.dialog.ChooseAiPhotoDialog d0(com.yunke.helper.dialog.ChooseAiPhotoDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559094;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener getOnItemClickListener()
    {
        return this.B;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.B = p2;
        return;
    }
}
