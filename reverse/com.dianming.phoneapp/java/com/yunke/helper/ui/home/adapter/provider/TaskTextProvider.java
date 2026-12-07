package com.yunke.helper.ui.home.adapter.provider;
public final class TaskTextProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskTextProvider()
    {
        return;
    }

    public TaskTextProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.TaskMultiEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        if (android.text.TextUtils.isEmpty(p7.getTaskEntity().getContent())) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p7.getTaskEntity().getTaskType(), "2")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p7.getTaskEntity().getIsCondition(), "3")) || ((p7.getTaskEntity().getBulkFriends() == null) || ((p7.getTaskEntity().getBulkFriends().size() <= 0) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p7.getTaskEntity().getBulkFriends().get(0)).getContent())))))) {
                p6.setText(2131365986, "");
                p6.setGone(2131365986, 0);
                return;
            } else {
                p6.setText(2131365986, ((com.yunke.common.net.entity.BulkFriendsEntity) p7.getTaskEntity().getBulkFriends().get(0)).getContent());
                p6.setVisible(2131365986, 1);
                return;
            }
        } else {
            p6.setText(2131365986, p7.getTaskEntity().getContent());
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
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559723;
    }
}
