package com.yunke.helper.ui.task.adapter.provider;
public class TaskMoreDetailsLinkProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {

    public TaskMoreDetailsLinkProvider()
    {
        this.addChildClickViewIds(new int[] {2131362468}));
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.helper.entity.TaskMoreDetailsMultiEntity p6)
    {
        String v6_1 = p6.getItem();
        if (v6_1 != null) {
            boolean v0_7 = ((android.widget.ImageView) p5.findView(2131363618));
            if (android.text.TextUtils.isEmpty(v6_1.getImagePath())) {
                v0_7.setVisibility(8);
            } else {
                v0_7.setVisibility(0);
                com.yunke.common.h.a().i(this.getContext(), com.yunke.material.tools.photo.a.a(v6_1.getImagePath()), v0_7);
            }
            if (android.text.TextUtils.isEmpty(v6_1.getTitle())) {
                p5.setText(2131365479, "");
            } else {
                p5.setText(2131365479, v6_1.getTitle());
            }
            if (android.text.TextUtils.isEmpty(v6_1.getRemark())) {
                p5.setGone(2131365770, 1);
                p5.setText(2131365770, "");
            } else {
                p5.setVisible(2131365770, 1);
                p5.setText(2131365770, v6_1.getRemark());
                return;
            }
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
        return 4;
    }

    public int getLayoutId()
    {
        return 2131559717;
    }

    public bridge synthetic void onChildClick(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, android.view.View p2, Object p3, int p4)
    {
        this.b(p1, p2, ((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) p3), p4);
        return;
    }
}
