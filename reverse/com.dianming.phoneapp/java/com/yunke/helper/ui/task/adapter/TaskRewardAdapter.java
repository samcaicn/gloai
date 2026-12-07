package com.yunke.helper.ui.task.adapter;
public final class TaskRewardAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static TaskRewardAdapter()
    {
        return;
    }

    public TaskRewardAdapter()
    {
        super(2131559721, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.RewardListEntity p5)
    {
        int v0_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        p4.setText(2131365188, p5.getCompanyName());
        p4.setText(2131365267, String.valueOf(com.yunke.common.utils.e.E(String.valueOf(p5.getCreateTime()))));
        switch (p5.getTaskType()) {
            case 1:
                v0_6 = "群发朋友圈";
                break;
            case 2:
                v0_6 = "群发消息";
                break;
            case 3:
                v0_6 = "添加好友任务";
                break;
            case 4:
                v0_6 = "群转发素材组任务";
                break;
            case 5:
                v0_6 = "群转发素材";
                break;
            case 6:
                v0_6 = "客户标签同步";
                break;
            default:
                v0_6 = "";
        }
        String v5_1 = p5.getMoney();
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("您完成了【");
        v1_2.append(v0_6);
        v1_2.append("】的任务获得了");
        v1_2.append(v5_1);
        v1_2.append("元的奖励。");
        p4.setText(2131365517, v1_2.toString());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.RewardListEntity) p2));
        return;
    }
}
