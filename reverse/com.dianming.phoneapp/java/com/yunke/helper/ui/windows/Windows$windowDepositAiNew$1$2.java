package com.yunke.helper.ui.windows;
public final class Windows$windowDepositAiNew$1$2 implements com.hjq.window.n$d {
    final synthetic String a;
    final synthetic com.hjq.window.n b;

    Windows$windowDepositAiNew$1$2(String p1, com.hjq.window.n p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void d(com.hjq.window.n p19)
    {
        double v5_0;
        super.d(p19);
        com.yunke.helper.ui.windows.Windows v2_25 = com.yunke.helper.ui.windows.Windows.a.t();
        if (p19 == null) {
            v5_0 = 0;
        } else {
            v5_0 = 1;
        }
        int v6_1 = new StringBuilder();
        v6_1.append("windowTaskExecuteSuspend windowDepositAi ");
        v6_1.append(v5_0);
        com.yunke.util.j.a(v2_25, v6_1.toString());
        com.yunke.util.TaskGlobalTimesManager.a.l("key_start_time");
        try {
            if (p19 != null) {
                if (!android.text.TextUtils.isEmpty(this.a)) {
                    ((android.widget.TextView) this).setText(this.a);
                    com.yunke.helper.ui.windows.Windows v2_22 = com.yunke.common.utils.b0.e("key_old_task", -1);
                    if (v2_22 > null) {
                        double v5_23 = ((android.widget.TextView) p19.n(2131365576));
                        int v6_7 = new StringBuilder();
                        v6_7.append(v2_22);
                        v6_7.append("条消息生成回复中..");
                        v5_23.setText(v6_7.toString());
                    }
                }
                com.yunke.helper.ui.windows.Windows v2_27 = com.yunke.login.l0.C().userId;
                if (v2_27 == null) {
                    v2_27 = "";
                }
                com.yunke.helper.ui.windows.Windows v2_34;
                int v6_8 = v2_27;
                android.widget.TextView v8_8 = com.yunke.helper.autoTask.AiAutoDBUtil.a.w(1);
                if (v8_8 == null) {
                    v2_34 = kotlin.collections.CollectionsKt.emptyList();
                } else {
                    if (!v8_8.isEmpty()) {
                        int v3_18 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_18, "mContext");
                        v2_34 = com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFindOrdered$default(com.yunke.repository.db.AppDB.Companion.get(v3_18).getPendingTasksDao(), v6_8, Integer.valueOf(500), v8_8, 0, com.yunke.common.util.DateUtils.a.f(), v8_8, 8, 0);
                        if (v2_34 == null) {
                            v2_34 = kotlin.collections.CollectionsKt.emptyList();
                        }
                    } else {
                    }
                }
                int v3_22;
                int v3_20 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.c();
                if (v3_20 == 0) {
                    v3_22 = 0;
                } else {
                    int v3_21 = v3_20.f();
                    if (v3_21 == 0) {
                    } else {
                        v3_22 = v3_21.getHostingFuncs();
                    }
                }
                java.util.Set v7_5;
                if (v3_22 == 0) {
                    v7_5 = kotlin.collections.SetsKt.emptySet();
                } else {
                    java.util.Set v7_1 = new java.util.ArrayList();
                    android.widget.TextView v8_0 = v3_22.iterator();
                    while (v8_0.hasNext()) {
                        java.util.ArrayList v9_15 = v8_0.next();
                        StringBuilder v10_25 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v9_15);
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v10_25.getTaskType(), "15")) && (v10_25.isSelected())) {
                            v7_1.add(v9_15);
                        }
                    }
                    android.widget.TextView v8_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_1, 10));
                    java.util.Set v7_2 = v7_1.iterator();
                    while (v7_2.hasNext()) {
                        v8_2.add(((com.yunke.repository.model.GetEnterpriseHostingListModel) v7_2.next()).isCondition());
                    }
                    java.util.Set v7_4 = new java.util.ArrayList();
                    android.widget.TextView v8_3 = v8_2.iterator();
                    while (v8_3.hasNext()) {
                        java.util.ArrayList v9_11 = v8_3.next();
                        if (((String) v9_11).length() > 0) {
                            v7_4.add(v9_11);
                        }
                    }
                    v7_5 = kotlin.collections.CollectionsKt.toSet(v7_4);
                    if (v7_5 == null) {
                    } else {
                    }
                }
                int v3_4;
                if (v3_22 == 0) {
                    v3_4 = kotlin.collections.SetsKt.emptySet();
                } else {
                    java.util.ArrayList v9_5 = new java.util.ArrayList();
                    int v3_0 = v3_22.iterator();
                    while (v3_0.hasNext()) {
                        StringBuilder v10_20 = v3_0.next();
                        int v11_12 = ((com.yunke.repository.model.GetEnterpriseHostingListModel) v10_20);
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v11_12.getTaskType(), "16")) && (v11_12.isSelected())) {
                            v9_5.add(v10_20);
                        }
                    }
                    int v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_5, 10));
                    java.util.ArrayList v9_6 = v9_5.iterator();
                    while (v9_6.hasNext()) {
                        v3_2.add(((com.yunke.repository.model.GetEnterpriseHostingListModel) v9_6.next()).getTaskTypeQ());
                    }
                    java.util.ArrayList v9_8 = new java.util.ArrayList();
                    int v3_3 = v3_2.iterator();
                    while (v3_3.hasNext()) {
                        StringBuilder v10_16 = v3_3.next();
                        if (((String) v10_16).length() > 0) {
                            v9_8.add(v10_16);
                        }
                    }
                    v3_4 = kotlin.collections.CollectionsKt.toSet(v9_8);
                    if (v3_4 == 0) {
                    } else {
                    }
                }
                java.util.ArrayList v9_10 = new java.util.ArrayList();
                com.yunke.helper.ui.windows.Windows v2_0 = v2_34.iterator();
                while (v2_0.hasNext()) {
                    StringBuilder v10_15 = v2_0.next();
                    int v11_5 = ((com.yunke.repository.db.table.PendingTasksModel) v10_15);
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v11_5.getTaskType(), "15")) || (kotlin.collections.CollectionsKt.contains(v7_5, v11_5.isCondition()))) {
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v11_5.getTaskType(), "16")) || (kotlin.collections.CollectionsKt.contains(v3_4, v11_5.getTaskTypeQ()))) {
                            v9_10.add(v10_15);
                        } else {
                        }
                    }
                }
                String v14_0;
                com.yunke.helper.ui.windows.Windows v2_1 = v9_10.isEmpty();
                double v5_4 = ((android.widget.TextView) p19.n(2131365572));
                java.util.Set v7_9 = ((android.widget.TextView) p19.n(2131365099));
                android.widget.TextView v8_7 = ((android.widget.TextView) p19.n(2131365098));
                StringBuilder v10_7 = ((androidx.constraintlayout.widget.ConstraintLayout) p19.n(2131362671));
                int v11_2 = ((androidx.constraintlayout.widget.ConstraintLayout) p19.n(2131362667));
                com.yunke.repository.model.TaskExecuteLogModel v12_2 = ((androidx.recyclerview.widget.RecyclerView) p19.n(2131364436));
                String v1_2 = ((com.google.android.material.progressindicator.LinearProgressIndicator) p19.n(2131364048));
                int v13_1 = 8;
                if (v2_1 == null) {
                    v14_0 = 8;
                } else {
                    v14_0 = 0;
                }
                int v3_8;
                ((android.widget.TextView) p19.n(2131365305)).setVisibility(v14_0);
                if (v2_1 != null) {
                    v3_8 = 8;
                } else {
                    v3_8 = 0;
                }
                int v3_9;
                v11_2.setVisibility(v3_8);
                if (v2_1 != null) {
                    v3_9 = 8;
                } else {
                    v3_9 = 0;
                }
                int v3_10;
                v10_7.setVisibility(v3_9);
                if (v2_1 != null) {
                    v3_10 = 8;
                } else {
                    v3_10 = 0;
                }
                v1_2.setVisibility(v3_10);
                if (v2_1 == null) {
                    if (v9_10.size() > 4) {
                        v13_1 = 0;
                    }
                    v5_4.setVisibility(v13_1);
                    com.yunke.helper.ui.windows.Windows v2_5 = new com.yunke.helper.ui.windows.adapter.TaskExecuteLogAdapter();
                    v2_5.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.SlideInBottom);
                    v12_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.b.p()));
                    v12_2.setAdapter(v2_5);
                    v12_2.addItemDecoration(new com.yunke.helper.ui.windows.Windows$windowDepositAiNew$1$2$onWindowShow$1());
                    int v3_12 = kotlin.collections.CollectionsKt.take(v9_10, 4);
                    double v5_12 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_12, 10));
                    int v3_13 = v3_12.iterator();
                    int v6_3 = 0;
                    while (v3_13.hasNext()) {
                        StringBuilder v10_11 = v3_13.next();
                        int v11_3 = (v6_3 + 1);
                        if (v6_3 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        int v6_5 = ((com.yunke.repository.db.table.PendingTasksModel) v10_11).getTaskName();
                        StringBuilder v10_14 = new StringBuilder();
                        v10_14.append("执行任务");
                        v10_14.append(v11_3);
                        v10_14.append("：");
                        v10_14.append(v6_5);
                        v5_12.add(new com.yunke.repository.model.TaskExecuteLogModel(5, v10_14.toString(), 0, 4, 0));
                        v6_3 = v11_3;
                    }
                    v2_5.addData(v5_12);
                    com.yunke.helper.ui.windows.Windows v2_9 = com.yunke.util.TaskAutoManager.a.i();
                    int v3_15 = (v9_10.size() + v2_9);
                    double v5_14 = new StringBuilder();
                    v5_14.append("/");
                    v5_14.append(v3_15);
                    v8_7.setText(v5_14.toString());
                    v7_9.setText(String.valueOf(v2_9));
                    if (v2_9 != null) {
                        v1_2.setProgress(((int) (new java.math.BigDecimal((((double) v2_9) / ((double) v3_15))).setScale(2, java.math.RoundingMode.HALF_UP).doubleValue() * ((double) 100))));
                    } else {
                        v1_2.setProgress(0);
                    }
                    String v1_4 = com.yunke.login.l0.C().userId;
                    if (v1_4 != null) {
                        com.yunke.helper.ui.windows.Windows.r(com.yunke.helper.ui.windows.Windows.a, v1_4);
                    }
                } else {
                }
            }
        } catch (Exception) {
        }
        return;
    }
}
