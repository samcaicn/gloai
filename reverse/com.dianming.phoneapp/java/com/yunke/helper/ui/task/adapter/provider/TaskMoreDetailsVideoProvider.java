package com.yunke.helper.ui.task.adapter.provider;
public class TaskMoreDetailsVideoProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public TaskMoreDetailsVideoProvider()
    {
        this.addChildClickViewIds(new int[] {2131363820}));
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.helper.entity.TaskMoreDetailsMultiEntity p4)
    {
        String v4_1 = p4.getItem();
        if ((v4_1 != null) && (!android.text.TextUtils.isEmpty(v4_1.getContent()))) {
            v4_1.getContent();
            com.yunke.common.h.a().l(this.getContext(), v4_1.getContent(), ((com.shehuan.niv.NiceImageView) p3.findView(2131363820)));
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
        return 3;
    }

    public int getLayoutId()
    {
        return 2131559720;
    }

    public bridge synthetic void onChildClick(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, android.view.View p2, Object p3, int p4)
    {
        this.b(p1, p2, ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p3), p4);
        return;
    }
}
