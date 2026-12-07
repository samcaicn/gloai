package com.yunke.helper.ui.materialHome.adapter;
public final class TaskTreeAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static TaskTreeAdapter()
    {
        return;
    }

    public TaskTreeAdapter()
    {
        super(2131559725, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.WxzTreeEntity p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        p9.setText(2131365595, p10.getName());
        android.widget.ImageView v4_1 = ((android.widget.ImageView) p9.getView(2131363574));
        if (!p10.isDept()) {
            android.content.Context v2 = this.getContext();
            String v0_4 = p10.getHeadUrl();
            if (v0_4 == null) {
                v0_4 = "";
            }
            com.yunke.common.util.GlideUtils.a.w(v2, v0_4, v4_1, 1084227584, 1, 2131232627);
        } else {
            v4_1.setImageResource(2131231874);
        }
        ((android.widget.CheckBox) p9.getView(2131362078)).setChecked(p10.isChecked());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.WxzTreeEntity) p2));
        return;
    }
}
