package com.yunke.helper.ui.mine.adapter;
public final class TaskMoneyLogAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static TaskMoneyLogAdapter()
    {
        return;
    }

    public TaskMoneyLogAdapter()
    {
        super(2131559681, 0, 2, 0);
        return;
    }

    private final String getNoMoreThanTwoDigits(double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.00");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        return v0_1.format(p3);
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.common.net.entity.TaskMoneyLogEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        if (p7 != null) {
            int v0_2;
            int v0_7 = p7.getTaskType();
            if (v0_7 == 0) {
                v0_2 = "";
            } else {
                switch (v0_7.hashCode()) {
                    case 49:
                        if (v0_7.equals("1")) {
                            v0_2 = "发朋友圈";
                        }
                        break;
                    case 50:
                        if (v0_7.equals("2")) {
                            v0_2 = "群发微信好友";
                        }
                        break;
                    case 51:
                        if (v0_7.equals("3")) {
                            v0_2 = "加好友任务";
                        }
                        break;
                    case 52:
                        if (v0_7.equals("4")) {
                            v0_2 = "群发微信群";
                        }
                        break;
                    case 53:
                    default:
                        break;
                    case 54:
                        if (v0_7.equals("6")) {
                            v0_2 = "标签同步";
                        }
                        break;
                }
            }
            int v0_8;
            p6.setVisible(2131365756, 0);
            if (p7.getType() != 1) {
                v0_8 = "支出：奖励提现 ";
            } else {
                String v1_7 = new StringBuilder();
                v1_7.append("收入：完成任务（");
                v1_7.append(v0_2);
                v1_7.append("）");
                v0_8 = v1_7.toString();
            }
            int v0_15;
            p6.setText(2131366177, String.valueOf(v0_8));
            p6.setText(2131365267, com.yunke.common.utils.e.N(com.yunke.common.utils.e.E(p7.getCreateTime()), "yyyy.MM.dd HH:mm"));
            if (p7.getType() != 1) {
                v0_15 = "-";
            } else {
                v0_15 = "+";
            }
            String v1_14 = this.getNoMoreThanTwoDigits((((double) p7.getMoney()) / 4636737291354636288));
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append(v0_15);
            v2_3.append(v1_14);
            p6.setText(2131365549, v2_3.toString());
            String v7_2 = this.getNoMoreThanTwoDigits((((double) p7.getBalance()) / 4636737291354636288));
            int v0_20 = new StringBuilder();
            v0_20.append("余额");
            v0_20.append(v7_2);
            p6.setText(2131365491, v0_20.toString());
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.TaskMoneyLogEntity) p2));
        return;
    }
}
