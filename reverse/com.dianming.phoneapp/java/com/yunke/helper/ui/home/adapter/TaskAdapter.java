package com.yunke.helper.ui.home.adapter;
public final class TaskAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable = 0;
    public static final com.yunke.helper.ui.home.adapter.TaskAdapter$Companion Companion = None;
    public static final int TASK_ADD_FRIENDS = 6;
    public static final int TASK_BATCH = 0;
    public static final int TASK_DEFAULT = 7;
    public static final int TASK_IMG = 2;
    public static final int TASK_LINK = 4;
    public static final int TASK_MATERIAL = 5;
    public static final int TASK_TEXT = 1;
    public static final int TASK_VIDEO = 3;

    static TaskAdapter()
    {
        com.yunke.helper.ui.home.adapter.TaskAdapter.Companion = new com.yunke.helper.ui.home.adapter.TaskAdapter$Companion(0);
        return;
    }

    public TaskAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.TaskBatchProvider());
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.TaskTextProvider());
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.TaskImgProvider());
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.TaskVideoProvider());
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.TaskLinkProvider());
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.TaskMaterialProvider());
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.TaskAddFriendsProvider());
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.TaskDefaultProvider());
        return;
    }

    private final String getNoMoreThanTwoDigits(double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.##");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        String v3_1 = v0_1.format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(number)");
        return v3_1;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.helper.entity.TaskMultiEntity p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        super.convert(p9, p10);
        if (p10.getTaskEntity() != null) {
            String v1_5 = com.yunke.helper.ui.task.TaskDataUtils.a;
            v1_5.I(this.getContext(), p9, p10);
            int v2_0 = p10.getTaskEntity().getTaskType();
            double v3_5 = p10.getTaskEntity().getTaskTypeQ();
            int v4_0 = p10.getTaskEntity().getIsCondition();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "item.taskEntity.isCondition");
            p9.setText(2131365987, com.yunke.helper.ui.task.TaskDataUtils.B(v1_5, v2_0, v3_5, v4_0, 0, 8, 0));
            if (!android.text.TextUtils.equals(p10.getTaskEntity().getTaskTypeQ(), "1")) {
                p9.setGone(2131363239, 1);
                p9.setText(2131365977, "企业微信任务");
                p9.setTextColor(2131365977, androidx.core.content.ContextCompat.getColor(this.getContext(), 2131100682));
                p9.setBackgroundResource(2131365977, 2131233112);
            } else {
                p9.setText(2131365977, "个人微信任务");
                p9.setTextColor(2131365977, androidx.core.content.ContextCompat.getColor(this.getContext(), 2131100683));
                p9.setBackgroundResource(2131365977, 2131233113);
                if (p10.getTaskEntity().getReward() == null) {
                    p9.setGone(2131363239, 1);
                    return;
                } else {
                    if (p10.getTaskEntity().getReward().getIsEnable() != 1) {
                        p9.setGone(2131363239, 1);
                        return;
                    } else {
                        String v10_4;
                        p9.setVisible(2131363239, 1);
                        int v0_29 = p10.getTaskEntity().getReward().getStatus();
                        if (v0_29 == 1) {
                            if (p10.getTaskEntity().getReward().getType() != 1) {
                                String v10_3 = this.getNoMoreThanTwoDigits((((double) p10.getTaskEntity().getReward().getMin()) / 4636737291354636288));
                                int v0_3 = new StringBuilder();
                                v0_3.append("奖励￥");
                                v0_3.append(v10_3);
                                v10_4 = v0_3.toString();
                            } else {
                                v10_4 = "最高￥99";
                            }
                        } else {
                            if (v0_29 == 2) {
                                String v10_8 = this.getNoMoreThanTwoDigits((((double) p10.getTaskEntity().getReward().getMoney()) / 4636737291354636288));
                                int v0_5 = new StringBuilder();
                                v0_5.append("已到账￥");
                                v0_5.append(v10_8);
                                v10_4 = v0_5.toString();
                            } else {
                                if (v0_29 == 3) {
                                    v10_4 = "错过了一笔任务奖金";
                                } else {
                                    v10_4 = "";
                                }
                            }
                        }
                        p9.setText(2131365983, v10_4);
                        return;
                    }
                }
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.entity.TaskMultiEntity) p2));
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        return ((com.yunke.helper.entity.TaskMultiEntity) p2.get(p3)).getType();
    }
}
