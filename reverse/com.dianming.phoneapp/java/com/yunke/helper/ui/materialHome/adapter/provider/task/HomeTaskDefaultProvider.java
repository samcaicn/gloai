package com.yunke.helper.ui.materialHome.adapter.provider.task;
public final class HomeTaskDefaultProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeTaskDefaultProvider()
    {
        return;
    }

    public HomeTaskDefaultProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.TaskMultiEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getTaskEntity().getTaskType(), "3")) {
            p6.setText(2131364091, "");
            p6.setText(2131362870, "");
            return;
        } else {
            String v0_4 = p7.getTaskEntity().getTaskQuan();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("/");
            v3_1.append(v0_4);
            p6.setText(2131364091, v3_1.toString());
            p6.setText(2131362870, String.valueOf(p7.getTaskEntity().getDoneQuan()));
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return com.yunke.helper.ui.materialHome.TaskTypeUtil.a.e();
    }

    public int getLayoutId()
    {
        return 2131559614;
    }
}
