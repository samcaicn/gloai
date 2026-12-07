package com.yunke.helper.ui.materialHome;
public final class NewMaterialGroupActivity$initNewsRv$1$onItemViewClick$1 implements com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.NewMaterialGroupActivity a;
    final synthetic int b;

    NewMaterialGroupActivity$initNewsRv$1$onItemViewClick$1(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        int v0 = this.b;
        if (v0 > 0) {
            com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.T(this.a, v0, -1);
        }
        return;
    }

    public void b()
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener$DefaultImpls.onEdit(this);
        return;
    }

    public void c()
    {
        com.yunke.helper.ui.materialHome.NewMaterialGroupActivity v0_0 = this.b;
        int v1_4 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.P(this.a);
        if (v1_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v1_4 = 0;
        }
        if (v0_0 < (v1_4.getData().size() - 1)) {
            com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.T(this.a, this.b, 1);
        }
        return;
    }

    public void onDelete()
    {
        androidx.recyclerview.widget.RecyclerView v0_5 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.P(this.a);
        String v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_5 = 0;
        }
        v0_5.removeAt(this.b);
        androidx.recyclerview.widget.RecyclerView v0_2 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.P(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_2 = 0;
        }
        if (v0_2.getData().size() <= 0) {
            androidx.recyclerview.widget.RecyclerView v0_7 = com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.M(this.a);
            if (v0_7 != null) {
                v2 = v0_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.rv.setVisibility(8);
        }
        return;
    }
}
