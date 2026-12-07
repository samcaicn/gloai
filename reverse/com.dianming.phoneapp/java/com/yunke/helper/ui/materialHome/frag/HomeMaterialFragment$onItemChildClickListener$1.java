package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment$onItemChildClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$onItemChildClickListener$1(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v3_1 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.t(this.a);
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v3_4 = ((com.yunke.helper.ui.ActivityIntentEntity) v3_1.getData().get(p5));
        androidx.fragment.app.FragmentActivity v4_2 = com.yunke.helper.utils.FunctionConfigHelper.a.c(v3_4.e());
        if (v4_2 != null) {
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v3_6 = this.a;
            android.content.Intent v5_3 = new android.content.Intent();
            Class v0_1 = this.a;
            v5_3.putExtra("functionItem", v4_2);
            v5_3.setClass(v0_1.requireActivity(), com.yunke.helper.ui.function.FunctionActivity);
            v3_6.startActivity(v5_3);
            return;
        } else {
            this.a.startActivity(new android.content.Intent(this.a.requireActivity(), v3_4.g()));
            return;
        }
    }
}
