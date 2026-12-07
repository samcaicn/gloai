package com.yunke.helper.ui.home.adapter.provider;
public final class TaskMaterialProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskMaterialProvider()
    {
        return;
    }

    public TaskMaterialProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.helper.entity.TaskMultiEntity p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        if (android.text.TextUtils.isEmpty(p10.getTaskEntity().getRemark())) {
            ((com.yunke.view.MaterialAllView) p9.itemView.findViewById(2131366275)).setVisibility(8);
            return;
        } else {
            com.yunke.view.MaterialAllView v2_0 = p10.getTaskEntity().getRemark();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "item.taskEntity.remark");
            com.yunke.view.MaterialAllView v2_1 = new String[0];
            int v10_7 = ((String[]) kotlin.text.StringsKt.split$default(v2_0, new String[] {","}), 0, 0, 6, 0).toArray(v2_1));
            int v10_9 = kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v10_7, v10_7.length));
            ((com.yunke.view.MaterialAllView) p9.itemView.findViewById(2131366275)).setVisibility(0);
            ((com.yunke.view.MaterialAllView) p9.itemView.findViewById(2131366275)).setDatas(v10_9);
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
        return 5;
    }

    public int getLayoutId()
    {
        return 2131559714;
    }
}
