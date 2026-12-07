package com.yunke.helper.ui.task.adapter;
public class TaskDetailsAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {

    public TaskDetailsAdapter()
    {
        super(2131559707);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.TaskReadInfoEntity p6)
    {
        if (p6 != null) {
            com.yunke.common.h.a().i(this.getContext(), com.yunke.material.tools.photo.a.a(p6.getHeadImg()), ((android.widget.ImageView) p5.findView(2131362180)));
            p5.setText(2131365595, p6.getName());
            p5.setText(2131366129, p6.getBrowseTime().replace(" ", "\n"));
            p5.setText(2131365742, String.valueOf(p6.getReadNum()));
            p5.setText(2131365744, com.yunke.common.utils.e.q(((long) p6.getReadTime())));
        }
        return;
    }

    protected bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.TaskReadInfoEntity) p2));
        return;
    }

    public void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p1)
    {
        super.setOnItemChildClickListener(p1);
        return;
    }
}
