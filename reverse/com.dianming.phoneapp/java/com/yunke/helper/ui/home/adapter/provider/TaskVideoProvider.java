package com.yunke.helper.ui.home.adapter.provider;
public final class TaskVideoProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskVideoProvider()
    {
        return;
    }

    public TaskVideoProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.helper.entity.TaskMultiEntity p8)
    {
        int v1_15;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        boolean v0_10 = com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().D(4000000)).i()).x(2131231034)).x0(2131231034)));
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskEntity().getTaskType(), "2")) || (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskEntity().getIsCondition(), "3"))) {
            v1_15 = p8.getTaskEntity().getVideoUrl();
        } else {
            v1_15 = ((String) ((com.yunke.common.net.entity.BulkFriendsEntity) p8.getTaskEntity().getBulkFriends().get(0)).getUrls().get(0));
        }
        v0_10.O(com.yunke.common.utils.o.e(v1_15)).p1(((android.widget.ImageView) p7.itemView.findViewById(2131363820)));
        if (android.text.TextUtils.isEmpty(p8.getTaskEntity().getRemark())) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskEntity().getTaskType(), "2")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskEntity().getIsCondition(), "3")) || ((p8.getTaskEntity().getBulkFriends() == null) || ((p8.getTaskEntity().getBulkFriends().size() <= 0) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p8.getTaskEntity().getBulkFriends().get(0)).getRemark())))))) {
                p7.setText(2131365986, "");
                p7.setGone(2131365986, 1);
                return;
            } else {
                p7.setVisible(2131365986, 1);
                p7.setText(2131365986, ((com.yunke.common.net.entity.BulkFriendsEntity) p8.getTaskEntity().getBulkFriends().get(0)).getRemark());
                return;
            }
        } else {
            p7.setText(2131365986, p8.getTaskEntity().getRemark());
            p7.setVisible(2131365986, 1);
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
        return 3;
    }

    public int getLayoutId()
    {
        return 2131559727;
    }
}
