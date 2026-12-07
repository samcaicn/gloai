package com.yunke.helper.ui.home.adapter.provider;
public final class TaskImgProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static TaskImgProvider()
    {
        return;
    }

    public TaskImgProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.entity.TaskMultiEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        if (android.text.TextUtils.isEmpty(p7.getTaskEntity().getRemark())) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p7.getTaskEntity().getTaskType(), "2")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p7.getTaskEntity().getIsCondition(), "3")) || ((p7.getTaskEntity().getBulkFriends() == null) || ((p7.getTaskEntity().getBulkFriends().size() <= 0) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p7.getTaskEntity().getBulkFriends().get(0)).getRemark())))))) {
                p6.setGone(2131365986, 1);
                p6.setText(2131365986, "");
            } else {
                p6.setVisible(2131365986, 1);
                p6.setText(2131365986, ((com.yunke.common.net.entity.BulkFriendsEntity) p7.getTaskEntity().getBulkFriends().get(0)).getRemark());
            }
        } else {
            p6.setVisible(2131365986, 1);
            p6.setText(2131365986, p7.getTaskEntity().getRemark());
        }
        if (p7.getTaskEntity().getType() != 9) {
            if ((p7.getTaskEntity().getBulkFriends() == null) || ((p7.getTaskEntity().getBulkFriends().size() <= 0) || ((((com.yunke.common.net.entity.BulkFriendsEntity) p7.getTaskEntity().getBulkFriends().get(0)).getUrls() == null) || (((com.yunke.common.net.entity.BulkFriendsEntity) p7.getTaskEntity().getBulkFriends().get(0)).getUrls().size() <= 0)))) {
                if ((p7.getTaskEntity().getPics() == null) || (p7.getTaskEntity().getPics().size() <= 0)) {
                    ((com.yunke.view.Image4View) p6.itemView.findViewById(2131363513)).setVisibility(8);
                    return;
                } else {
                    ((com.yunke.view.Image4View) p6.itemView.findViewById(2131363513)).setImages(p7.getTaskEntity().getPics());
                    ((com.yunke.view.Image4View) p6.itemView.findViewById(2131363513)).setVisibility(0);
                    return;
                }
            } else {
                ((com.yunke.view.Image4View) p6.itemView.findViewById(2131363513)).setImages(((com.yunke.common.net.entity.BulkFriendsEntity) p7.getTaskEntity().getBulkFriends().get(0)).getUrls());
                ((com.yunke.view.Image4View) p6.itemView.findViewById(2131363513)).setVisibility(0);
                return;
            }
        } else {
            if ((p7.getTaskEntity().getPosters() == null) || (p7.getTaskEntity().getPosters().size() <= 0)) {
                ((com.yunke.view.Image4View) p6.itemView.findViewById(2131363513)).setVisibility(8);
                return;
            } else {
                com.yunke.view.Image4View v0_28 = new java.util.ArrayList();
                java.util.List v7_10 = p7.getTaskEntity().getPosters().iterator();
                while (v7_10.hasNext()) {
                    String v1_3 = ((com.yunke.common.net.entity.TaskPostersEntity) v7_10.next());
                    if (v1_3.getAliossUrl() != null) {
                        v0_28.add(v1_3.getAliossUrl());
                    }
                }
                ((com.yunke.view.Image4View) p6.itemView.findViewById(2131363513)).setImages(v0_28);
                ((com.yunke.view.Image4View) p6.itemView.findViewById(2131363513)).setVisibility(0);
                return;
            }
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559712;
    }
}
