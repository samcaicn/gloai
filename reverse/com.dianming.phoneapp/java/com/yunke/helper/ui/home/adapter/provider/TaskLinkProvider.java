package com.yunke.helper.ui.home.adapter.provider;
public final class TaskLinkProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskLinkProvider()
    {
        return;
    }

    public TaskLinkProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.TaskMultiEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        if (android.text.TextUtils.isEmpty(p7.getTaskEntity().getImagePath())) {
            ((android.widget.ImageView) p6.itemView.findViewById(2131363618)).setVisibility(8);
        } else {
            ((android.widget.ImageView) p6.itemView.findViewById(2131363618)).setVisibility(0);
            com.yunke.common.h.a().i(this.getContext(), com.yunke.common.utils.o.e(p7.getTaskEntity().getImagePath()), ((android.widget.ImageView) p6.itemView.findViewById(2131363618)));
        }
        if (android.text.TextUtils.isEmpty(p7.getTaskEntity().getTitle())) {
            p6.setText(2131365480, "");
            p6.setGone(2131365480, 1);
        } else {
            p6.setText(2131365480, p7.getTaskEntity().getTitle());
            p6.setVisible(2131365480, 1);
        }
        if (android.text.TextUtils.isEmpty(p7.getTaskEntity().getRemark())) {
            p6.setText(2131365986, "");
            p6.setGone(2131365986, 1);
            return;
        } else {
            p6.setText(2131365986, p7.getTaskEntity().getRemark());
            p6.setVisible(2131365986, 1);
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
        return 4;
    }

    public int getLayoutId()
    {
        return 2131559713;
    }
}
