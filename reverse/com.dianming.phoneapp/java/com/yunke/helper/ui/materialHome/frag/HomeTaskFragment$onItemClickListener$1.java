package com.yunke.helper.ui.materialHome.frag;
public final class HomeTaskFragment$onItemClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$onItemClickListener$1(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment v3_2 = this.a;
        android.content.Intent v4_2 = new android.content.Intent();
        Class v0_2 = this.a;
        String v1_1 = com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.p(v0_2);
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_1 = 0;
        }
        androidx.fragment.app.FragmentActivity v5_4;
        androidx.fragment.app.FragmentActivity v5_3 = ((com.yunke.helper.entity.TaskMultiEntity) v1_1.getData().get(p5)).getTaskEntity();
        if (!v5_3.isDefault()) {
            v5_4 = v5_3.getTaskKey();
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getTaskType(), "3")) {
                v5_4 = "default_task";
            } else {
                v5_4 = "default_add_task";
            }
        }
        v4_2.putExtra("task_key", v5_4);
        v4_2.setClass(v0_2.requireActivity(), com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity);
        v3_2.startActivity(v4_2);
        return;
    }
}
