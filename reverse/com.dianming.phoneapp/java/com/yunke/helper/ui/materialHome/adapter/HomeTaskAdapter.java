package com.yunke.helper.ui.materialHome.adapter;
public final class HomeTaskAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static HomeTaskAdapter()
    {
        return;
    }

    public HomeTaskAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskTextProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskNewsProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskImageProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskVideoProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskLinkProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.TaskHomePhraseryProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskMaterialProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskDefaultProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.adapter.provider.task.HomeTaskXhsAiPhotoProvider());
        return;
    }

    private final double getTaskProgress(com.yunke.common.net.entity.TaskEntity p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getTaskType(), "3")) {
            return 0;
        } else {
            return this.calculatePercentage(p3.getTaskQuan(), p3.getDoneQuan());
        }
    }

    private final String getTitle(com.yunke.helper.entity.TaskMultiEntity p2)
    {
        String v2_3 = p2.getTaskEntity().getTitle();
        if (!android.text.TextUtils.isEmpty(v2_3)) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "title");
            return v2_3;
        } else {
            return "";
        }
    }

    private final boolean isStart(String p5)
    {
        if (System.currentTimeMillis() < com.blankj.utilcode.util.p1.X0(p5)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void setImage(android.widget.ImageView p9, String p10, String p11, String p12, String p13)
    {
        if (!android.text.TextUtils.isEmpty(p10)) {
            String v13_1;
            if (p10) {
                v13_1 = p10;
            } else {
                v13_1 = "";
            }
            int v0 = v13_1.hashCode();
            int v2 = 2131231879;
            if (v0 == 1575) {
                if (v13_1.equals("18")) {
                    v2 = 2131231878;
                }
            } else {
                if (v0 == 1576) {
                    if (v13_1.equals("19")) {
                        v2 = 2131231882;
                    }
                } else {
                    if (v0 == 1629) {
                        if (v13_1.equals("30")) {
                            if ((p12 == null) || ((android.text.TextUtils.isEmpty(p12)) || (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "4")))) {
                                if ((p12 == null) || ((android.text.TextUtils.isEmpty(p12)) || (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "5")))) {
                                    v2 = 2131231845;
                                } else {
                                    v2 = 2131231847;
                                }
                            } else {
                                v2 = 2131232518;
                            }
                        }
                    } else {
                        if (v0 == 1634) {
                            if (v13_1.equals("35")) {
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(p10, "35")) && ((p12.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "5")))) {
                                    v2 = 2131231895;
                                    p9.setImageResource(v2);
                                    return;
                                }
                            }
                        } else {
                            switch (v0) {
                                case 49:
                                    if (v13_1.equals("1")) {
                                        v2 = 2131231881;
                                        p9.setImageResource(v2);
                                        return;
                                    }
                                case 50:
                                    if (v13_1.equals("2")) {
                                    }
                                    break;
                                case 51:
                                    if (v13_1.equals("3")) {
                                        v2 = 2131231877;
                                        p9.setImageResource(v2);
                                        return;
                                    }
                                case 52:
                                    if (v13_1.equals("4")) {
                                    }
                                    break;
                                case 53:
                                    if (v13_1.equals("5")) {
                                    }
                                    break;
                                default:
                                    switch (v0) {
                                        case 1569:
                                            if (v13_1.equals("12")) {
                                            }
                                            p9.setImageResource(v2);
                                            return;
                                        case 1570:
                                            if (v13_1.equals("13")) {
                                            }
                                            p9.setImageResource(v2);
                                            return;
                                        case 1571:
                                            if (v13_1.equals("14")) {
                                            }
                                            p9.setImageResource(v2);
                                            return;
                                        case 1572:
                                            if (v13_1.equals("15")) {
                                                if ((p11.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(p11, "2"))) {
                                                    if ((p11.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(p11, "1"))) {
                                                        v2 = 2131231860;
                                                        p9.setImageResource(v2);
                                                        return;
                                                    }
                                                } else {
                                                    v2 = 2131231859;
                                                    p9.setImageResource(v2);
                                                    return;
                                                }
                                            }
                                        case 1573:
                                            if (v13_1.equals("16")) {
                                            }
                                            break;
                                        default:
                                            switch (v0) {
                                                case 1599:
                                                    if (v13_1.equals("21")) {
                                                        v2 = 2131231883;
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                case 1600:
                                                    if (v13_1.equals("22")) {
                                                        v2 = 2131231856;
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                case 1601:
                                                    if (v13_1.equals("23")) {
                                                        v2 = 2131231855;
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                case 1602:
                                                    if (v13_1.equals("24")) {
                                                        v2 = 2131231857;
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                case 1603:
                                                    if (v13_1.equals("25")) {
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                case 1604:
                                                    if (v13_1.equals("26")) {
                                                        v2 = 2131232504;
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                case 1605:
                                                    if (v13_1.equals("27")) {
                                                        v2 = 2131232503;
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                case 1606:
                                                    if (v13_1.equals("28")) {
                                                        v2 = 2131232505;
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                case 1607:
                                                    if (v13_1.equals("29")) {
                                                        if ((p12 == null) || ((android.text.TextUtils.isEmpty(p12)) || (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "4")))) {
                                                            if ((p12 == null) || ((android.text.TextUtils.isEmpty(p12)) || (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "5")))) {
                                                                if ((p12 == null) || ((android.text.TextUtils.isEmpty(p12)) || (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "8")))) {
                                                                    if ((p12 == null) || ((android.text.TextUtils.isEmpty(p12)) || (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "9")))) {
                                                                        if ((p12 != null) && ((!android.text.TextUtils.isEmpty(p12)) && (kotlin.jvm.internal.Intrinsics.areEqual(p12, "10")))) {
                                                                            v2 = 2131231841;
                                                                        }
                                                                    } else {
                                                                        v2 = 2131231839;
                                                                    }
                                                                } else {
                                                                    v2 = 2131231837;
                                                                }
                                                            } else {
                                                                v2 = 2131231846;
                                                            }
                                                        } else {
                                                            v2 = 2131231843;
                                                        }
                                                    }
                                                    p9.setImageResource(v2);
                                                    return;
                                                default:
                                                    switch (v0) {
                                                        case 1660:
                                                            if (v13_1.equals("40")) {
                                                            }
                                                            p9.setImageResource(v2);
                                                            return;
                                                        case 1661:
                                                            if (v13_1.equals("41")) {
                                                            }
                                                            p9.setImageResource(v2);
                                                            return;
                                                        case 1662:
                                                            if (v13_1.equals("42")) {
                                                            }
                                                            p9.setImageResource(v2);
                                                            return;
                                                        case 1663:
                                                            if (v13_1.equals("43")) {
                                                            }
                                                            p9.setImageResource(v2);
                                                            return;
                                                        default:
                                                            p9.setImageResource(v2);
                                                            return;
                                                    }
                                            }
                                            v2 = 2131232507;
                                            p9.setImageResource(v2);
                                            return;
                                    }
                            }
                            v2 = 2131231880;
                            p9.setImageResource(v2);
                            return;
                        }
                        v2 = 2131231896;
                    }
                }
            }
            p9.setImageResource(v2);
            return;
        } else {
            return;
        }
    }

    static synthetic void setImage$default(com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter p6, android.widget.ImageView p7, String p8, String p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        p6.setImage(p7, p8, p9, p10, p11);
        return;
    }

    public final double calculatePercentage(int p3, int p4)
    {
        if (p3 != 0) {
            return ((((double) p4) / ((double) p3)) * ((double) 100));
        } else {
            return 0;
        }
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p15, com.yunke.helper.entity.TaskMultiEntity p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "item");
        this = super.convert(p15, p16);
        String v4_1 = 1;
        p15.setGone(2131364632, (kotlin.jvm.internal.Intrinsics.areEqual(p16.getTaskEntity().getTaskType(), "3") ^ 1));
        String v3_13 = p16.getTaskEntity().getTaskName();
        String v5_1 = "";
        if (v3_13 == null) {
            v3_13 = "";
        }
        String v3_31;
        p15.setText(2131365595, v3_13);
        if (((!kotlin.jvm.internal.Intrinsics.areEqual(p16.getTaskEntity().getTaskType(), "15")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p16.getTaskEntity().getIsCondition(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p16.getTaskEntity().getIsCondition(), "2")))) || (p16.getTaskEntity().getTui() != null)) {
            v3_31 = 0;
        } else {
            v3_31 = 1;
        }
        com.yunke.common.net.entity.XhsSmartEntity v7_23;
        if (p16.getTaskEntity().getTui() == null) {
            v7_23 = 0;
        } else {
            v7_23 = 1;
        }
        p15.setGone(2131366066, v7_23);
        p15.setText(2131366066, this.getTitle(p16));
        StringBuilder v8_15 = com.yunke.helper.ui.materialHome.TaskTypeUtil.a;
        String v11 = 0;
        if ((p16.getType() != v8_15.e()) && (p16.getType() != v8_15.c())) {
            String v3_2;
            if (v3_31 == null) {
                v3_2 = p16.getTaskEntity().getContent();
            } else {
                com.yunke.common.net.entity.XhsSmartEntity v7_5;
                String v3_36 = p16.getTaskEntity().getRemark();
                if (!android.text.TextUtils.isEmpty(p16.getTaskEntity().getTopic())) {
                    com.yunke.common.net.entity.XhsSmartEntity v7_1 = p16.getTaskEntity().getTopic();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "item.taskEntity.topic");
                    if (!kotlin.text.StringsKt.startsWith$default(v7_1, "#", 0, 2, 0)) {
                        com.yunke.common.net.entity.XhsSmartEntity v7_4 = p16.getTaskEntity().getTopic();
                        StringBuilder v8_3 = new StringBuilder();
                        v8_3.append("#");
                        v8_3.append(v7_4);
                        v7_5 = v8_3.toString();
                    } else {
                        v7_5 = p16.getTaskEntity().getTopic();
                    }
                } else {
                    v7_5 = "";
                }
                StringBuilder v8_5 = new StringBuilder();
                v8_5.append(v3_36);
                v8_5.append(v7_5);
                v3_2 = v8_5.toString();
            }
            StringBuilder v8_7 = new StringBuilder();
            v8_7.append("-----taskTitle:");
            v8_7.append(v3_2);
            com.yunke.util.LogUtils.a.c(v8_7.toString());
            if ((!android.text.TextUtils.isEmpty(v3_2)) && (p16.getTaskEntity().getTui() == null)) {
                v4_1 = 0;
            }
            p15.setGone(2131365207, v4_1);
            if ((android.text.TextUtils.isEmpty(v3_2)) || (kotlin.jvm.internal.Intrinsics.areEqual("null", v3_2))) {
                v3_2 = "";
            }
            p15.setText(2131365207, v3_2);
        } else {
            String v3_9;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p16.getTaskEntity().getTaskType(), "36")) {
                com.yunke.common.net.entity.XhsSmartEntity v7_13 = p16.getTaskEntity().getTaskType();
                StringBuilder v8_10 = p16.getTaskEntity().getTaskTypeQ();
                String v9_2 = p16.getTaskEntity().getIsCondition();
                if (v9_2 == null) {
                    v9_2 = "";
                }
                String v13_2;
                String v13_0 = p16.getTaskEntity();
                if (v13_0 == null) {
                    v13_2 = 0;
                } else {
                    String v13_1 = v13_0.getWaterArmyConfig();
                    if (v13_1 == null) {
                    } else {
                        v13_2 = v13_1.getPlatform();
                    }
                }
                v3_9 = com.yunke.helper.ui.task.TaskDataUtils.a.A(v7_13, v8_10, v9_2, v13_2);
            } else {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p16.getTaskEntity().getAddScene(), "WEIXIN_REMARK_SYNC")) {
                    v3_9 = "打标签";
                } else {
                    v3_9 = "改备注";
                }
            }
            StringBuilder v8_12 = new StringBuilder();
            v8_12.append("-----taskTitle:");
            v8_12.append(v3_9);
            com.yunke.util.LogUtils.a.c(v8_12.toString());
            if ((!android.text.TextUtils.isEmpty(v3_9)) && (p16.getTaskEntity().getTui() == null)) {
                v4_1 = 0;
            }
            p15.setGone(2131365207, v4_1);
            p15.setText(2131365207, v3_9);
        }
        String v3_14 = this.getContext();
        String v4_5 = p16.getTaskEntity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "item.taskEntity");
        this.getResource(v3_14, p15, v4_5);
        android.widget.ImageView v1_1 = ((android.widget.ImageView) p15.getView(2131363584));
        String v3_17 = p16.getTaskEntity().getTaskType();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "item.taskEntity.taskType");
        String v4_8 = p16.getTaskEntity().getIsCondition();
        if (v4_8 != null) {
            v5_1 = v4_8;
        }
        String v4_10 = p16.getTaskEntity().getTaskTypeQ();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "item.taskEntity.taskTypeQ");
        String v2_2 = p16.getTaskEntity().getWaterArmyConfig();
        if (v2_2 != null) {
            v11 = v2_2.getPlatform();
        }
        this.setImage(v1_1, v3_17, v5_1, v4_10, v11);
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

    public final void getResource(android.content.Context p18, com.chad.library.adapter.base.viewholder.BaseViewHolder p19, com.yunke.common.net.entity.TaskEntity p20)
    {
        int v11_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "item");
        com.yunke.util.LogUtils v4_0 = com.yunke.util.LogUtils.a;
        v4_0.c("---getResourcegetResourcegetResourcegetResource----");
        android.widget.TextView v5_3 = ((android.widget.TextView) p19.getView(2131365944));
        String v2_4 = ((com.google.android.material.progressindicator.LinearProgressIndicator) p19.getView(2131363920));
        double v6_1 = p20.getTaskStatus();
        int[] v7_4 = p20.getDoStatus();
        String v10 = "已完成";
        int v13 = 2131100620;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "6")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "3")) {
                if (v7_4 == null) {
                    v2_4.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(p18, 2131100605)}));
                    v2_4.setProgress(0);
                    v4_0.c("未执行---未执行");
                } else {
                    int v11_1 = v7_4.hashCode();
                    if (v11_1 == 1444) {
                        if (!v7_4.equals("-1")) {
                        } else {
                            v13 = 2131100595;
                            v2_4.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(p18, 2131100595)}));
                            v2_4.setProgress(((int) this.getTaskProgress(p20)));
                            v4_0.c("任务中断---任务中断");
                            v11_0 = 2131233116;
                            v10 = "任务中断";
                            v5_3.setTextColor(androidx.core.content.ContextCompat.getColor(p18, v13));
                            v5_3.setText(v10);
                            v5_3.setBackgroundResource(v11_0);
                            return;
                        }
                    } else {
                        switch (v11_1) {
                            case 49:
                                if (v7_4.equals("1")) {
                                    if (!android.text.TextUtils.isEmpty(p20.getStartTime())) {
                                        int v3_0 = p20.getStartTime();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "item.startTime");
                                        if (!this.isStart(v3_0)) {
                                            v2_4.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(p18, 2131100605)}));
                                            v2_4.setProgress(0);
                                            v4_0.c("未执行---未执行");
                                            v11_0 = 2131233117;
                                            v13 = 2131099999;
                                            v10 = "未开始";
                                            v5_3.setTextColor(androidx.core.content.ContextCompat.getColor(p18, v13));
                                            v5_3.setText(v10);
                                            v5_3.setBackgroundResource(v11_0);
                                            return;
                                        }
                                    }
                                    v2_4.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(p18, 2131100605)}));
                                    v2_4.setProgress(0);
                                    v4_0.c("未执行---未执行");
                                }
                            case 50:
                                if (v7_4.equals("2")) {
                                    v2_4.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(p18, 2131100605)}));
                                    v2_4.setProgress(((int) this.getTaskProgress(p20)));
                                    v4_0.c("进行中---进行中");
                                    v11_0 = 2131233110;
                                    v10 = "进行中";
                                    v13 = 2131100721;
                                    v5_3.setTextColor(androidx.core.content.ContextCompat.getColor(p18, v13));
                                    v5_3.setText(v10);
                                    v5_3.setBackgroundResource(v11_0);
                                    return;
                                }
                            case 51:
                                if (v7_4.equals("3")) {
                                    v2_4.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(p18, 2131100620)}));
                                    v2_4.setProgress(100);
                                    v4_0.c("已完成---已完成");
                                    v11_0 = 2131233114;
                                    v5_3.setTextColor(androidx.core.content.ContextCompat.getColor(p18, v13));
                                    v5_3.setText(v10);
                                    v5_3.setBackgroundResource(v11_0);
                                    return;
                                }
                            default:
                        }
                    }
                }
                v10 = "未执行";
                v13 = 2131100721;
                v11_0 = 2131233115;
            } else {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_4, "3")) {
                    v10 = "已失效";
                }
                v2_4.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(p18, 2131100620)}));
                v2_4.setProgress(100);
                v4_0.c("已完成--已失效");
            }
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_4, "3")) {
                v10 = "已停止";
            }
            v2_4.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(p18, 2131100620)}));
            v2_4.setProgress(100);
            v4_0.c("已停止--已停止");
        }
        v5_3.setTextColor(androidx.core.content.ContextCompat.getColor(p18, v13));
        v5_3.setText(v10);
        v5_3.setBackgroundResource(v11_0);
        return;
    }
}
