package com.yunke.helper.ui.task.adapter.provider;
public class TaskMoreDetailsTextProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public TaskMoreDetailsTextProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.entity.TaskMoreDetailsMultiEntity p3)
    {
        String v3_1 = p3.getItem();
        if ((v3_1 != null) && (!android.text.TextUtils.isEmpty(v3_1.getContent()))) {
            p2.setText(2131365207, v3_1.getContent());
        }
        return;
    }

    public void b(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, android.view.View p2, com.yunke.helper.entity.TaskMoreDetailsMultiEntity p3, int p4)
    {
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559718;
    }

    public bridge synthetic void onChildClick(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, android.view.View p2, Object p3, int p4)
    {
        this.b(p1, p2, ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p3), p4);
        return;
    }
}
