package com.yunke.helper.ui.home.adapter.provider;
public final class TaskDefaultProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskDefaultProvider()
    {
        return;
    }

    public TaskDefaultProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.helper.entity.TaskMultiEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getTaskEntity().getTaskType(), "2")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getTaskEntity().getIsCondition(), "3")) || ((p5.getTaskEntity().getBulkFriends() == null) || ((p5.getTaskEntity().getBulkFriends().size() <= 0) || (((com.yunke.common.net.entity.BulkFriendsEntity) p5.getTaskEntity().getBulkFriends().get(0)).getUrls().size() <= 0))))) {
            p4.setGone(2131362376, 1);
            return;
        } else {
            p4.setGone(2131362376, 0);
            p4.setText(2131365480, ((com.yunke.common.net.entity.BulkFriendsEntity) p5.getTaskEntity().getBulkFriends().get(0)).getLabel());
            p4.setText(2131365986, ((com.yunke.common.net.entity.BulkFriendsEntity) p5.getTaskEntity().getBulkFriends().get(0)).getRemark());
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
        return 7;
    }

    public int getLayoutId()
    {
        return 2131559706;
    }
}
