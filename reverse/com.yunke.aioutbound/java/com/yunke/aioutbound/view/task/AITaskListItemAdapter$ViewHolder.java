package com.yunke.aioutbound.view.task;
public final class AITaskListItemAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemAiTaskListBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public AITaskListItemAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemAiTaskListBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p11, int p12)
    {
        android.widget.TextView v2_0;
        ((com.yunke.module_api.bean.TaskBean) p11).getClass();
        android.widget.TextView v0_0 = this.b;
        String v3_51 = com.yunke.module_api.bean.SwitchApiEnum.OPEN;
        if (((com.yunke.module_api.bean.TaskBean) p11).isScheduled() != v3_51.getType()) {
            v2_0 = 8;
        } else {
            v2_0 = 0;
        }
        v0_0.tvScheduled.setVisibility(v2_0);
        v0_0.tvName.setText(((com.yunke.module_api.bean.TaskBean) p11).getTaskName());
        v0_0.tvStartTime.setVisibility(0);
        v0_0.tvStart.setVisibility(8);
        com.yunke.lib_common.listener.ViewClick v1_14 = ((com.yunke.module_api.bean.TaskBean) p11).getTaskStatus();
        android.widget.TextView v2_18 = com.yunke.module_api.bean.TaskEnum.NOT_STARTED;
        android.view.ViewGroup v7 = this.a;
        if (v1_14 != v2_18.getKey()) {
            if (v1_14 != com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey()) {
                if (v1_14 != com.yunke.module_api.bean.TaskEnum.EXPIRED.getKey()) {
                    if (v1_14 != com.yunke.module_api.bean.TaskEnum.COMPLETE.getKey()) {
                        if (v1_14 == com.yunke.module_api.bean.TaskEnum.TERMINATED.getKey()) {
                            v0_0.tvStartTime.setVisibility(4);
                        }
                    } else {
                        v0_0.tvStartTime.setVisibility(4);
                    }
                } else {
                    v0_0.tvStartTime.setVisibility(4);
                }
            } else {
                com.yunke.lib_common.listener.ViewClick v1_27 = v7.getContext();
                v1_27.getClass();
                v0_0.tvStart.setVisibility(0);
                String v8_7 = v0_0.tvStart;
                if (((com.yunke.module_api.bean.TaskBean) p11).isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType()) {
                    v8_7.setTextColor(fn0.a(v1_27, com.yunke.lib_common.R$color.color_FF8D00));
                    v0_0.tvStart.setBackgroundResource(co3.shape_task_item_stop);
                    v0_0.tvStart.setText(v1_27.getString(com.yunke.lib_common.R$string.stop));
                } else {
                    v8_7.setTextColor(fn0.a(v1_27, com.yunke.lib_common.R$color.app_theme_color));
                    v0_0.tvStart.setBackgroundResource(co3.shape_task_item_resume);
                    v0_0.tvStart.setText(v1_27.getString(com.yunke.lib_common.R$string.resume));
                }
            }
        } else {
            com.yunke.lib_common.listener.ViewClick v1_30 = v7.getContext();
            v1_30.getClass();
            if (((com.yunke.module_api.bean.TaskBean) p11).isScheduled() != v3_51.getType()) {
                v0_0.tvStart.setVisibility(0);
                v0_0.tvStart.setText(v1_30.getString(com.yunke.lib_common.R$string.start));
                v0_0.tvStart.setTextColor(fn0.a(v1_30, un3.white));
                v0_0.tvStart.setBackgroundResource(co3.shape_task_item_start);
            }
        }
        com.yunke.lib_common.listener.ViewClick v1_9;
        v0_0.tvModel.setText(((com.yunke.module_api.bean.TaskBean) p11).getModelScriptName());
        v0_0.tvStartTime.setText(((com.yunke.module_api.bean.TaskBean) p11).getTaskStartTime());
        if ((((com.yunke.module_api.bean.TaskBean) p11).isPaused() != com.yunke.module_api.bean.TaskStatusEnum.PAUSE.getType()) || ((v2_18.getKey() != ((com.yunke.module_api.bean.TaskBean) p11).getTaskStatus()) && (com.yunke.module_api.bean.TaskEnum.IN_PROGRESS.getKey() != ((com.yunke.module_api.bean.TaskBean) p11).getTaskStatus()))) {
            v1_9 = com.yunke.module_api.bean.TaskEnum.Companion.fromKey(((com.yunke.module_api.bean.TaskBean) p11).getTaskStatus());
        } else {
            v1_9 = com.yunke.module_api.bean.TaskEnum.Companion.fromKey(com.yunke.module_api.bean.TaskEnum.PAUSE.getKey());
        }
        String v3_11 = v0_0.callLayout;
        if (v1_9 != v2_18) {
            android.widget.TextView v2_5;
            v3_11.setVisibility(0);
            v0_0.taskLayout.setVisibility(8);
            v0_0.tvOutCallNum.setText(String.valueOf(((com.yunke.module_api.bean.TaskBean) p11).getCalledNum()));
            v0_0.tvConnectNum.setText(String.valueOf(((com.yunke.module_api.bean.TaskBean) p11).getCallPassCount()));
            android.widget.TextView v2_4 = ((com.yunke.module_api.bean.TaskBean) p11).getCalledNum();
            if (v2_4 == null) {
                v2_5 = 0;
            } else {
                v2_5 = v2_4.intValue();
            }
            String v3_17;
            String v3_16 = ((com.yunke.module_api.bean.TaskBean) p11).getCallPassCount();
            if (v3_16 == null) {
                v3_17 = 0;
            } else {
                v3_17 = v3_16.intValue();
            }
            if ((v2_5 == null) || (v3_17 == null)) {
                v0_0.tvRateNum.setText("0%");
            } else {
                String v3_26;
                String v3_21 = ((((float) v3_17) * 1120403456) / ((float) v2_5));
                android.widget.TextView v2_9 = v0_0.tvRateNum;
                if ((v3_21 % 1065353216) != 0) {
                    v3_26 = String.format("%.1f", java.util.Arrays.copyOf(new Object[] {Float.valueOf(v3_21)}), 1)).concat("%");
                } else {
                    String v3_27 = ((int) v3_21);
                    String v8_6 = new StringBuilder();
                    v8_6.append(v3_27);
                    v8_6.append("%");
                    v3_26 = v8_6.toString();
                }
                v2_9.setText(v3_26);
            }
        } else {
            v3_11.setVisibility(8);
            v0_0.taskLayout.setVisibility(0);
            v0_0.tvTaskNum.setText(String.valueOf(((com.yunke.module_api.bean.TaskBean) p11).getSubTaskTotal()));
        }
        String v3_31 = v0_0.ivStatus;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(java.util.Locale.getDefault().getLanguage(), "zh")) {
            com.yunke.lib_common.listener.ViewClick v1_17;
            v3_31.setVisibility(8);
            v0_0.tvStatus.setVisibility(0);
            android.widget.TextView v2_16 = v0_0.tvStatus;
            String v3_32 = v7.getContext();
            v3_32.getClass();
            v2_16.setText(v1_9.getValue(v3_32));
            android.widget.TextView v2_17 = v0_0.tvStatus;
            String v3_34 = v7.getContext();
            switch (e1.$EnumSwitchMapping$0[v1_9.ordinal()]) {
                case 1:
                    v1_17 = com.yunke.lib_common.R$color.color_9EAABA;
                    break;
                case 2:
                    v1_17 = com.yunke.lib_common.R$color.color_21BA72;
                    break;
                case 3:
                    v1_17 = com.yunke.lib_common.R$color.color_FF3042;
                    break;
                case 4:
                    v1_17 = com.yunke.lib_common.R$color.color_21BA72;
                    break;
                case 5:
                    v1_17 = com.yunke.lib_common.R$color.color_9EAABA;
                    break;
                case 6:
                    v1_17 = com.yunke.lib_common.R$color.color_9EAABA;
                    break;
                default:
                    wq1.q();
                    return;
            }
            v2_17.setTextColor(fn0.a(v3_34, v1_17));
        } else {
            com.yunke.lib_common.listener.ViewClick v1_21;
            v3_31.setVisibility(0);
            v0_0.tvStatus.setVisibility(8);
            switch (e1.$EnumSwitchMapping$0[v1_9.ordinal()]) {
                case 1:
                    v1_21 = ep3.ic_task_not_started;
                case 2:
                    v1_21 = ep3.ic_task_in_progress;
                    break;
                case 3:
                    v1_21 = ep3.ic_task_expired;
                    break;
                case 4:
                    v1_21 = ep3.ic_task_complete;
                    break;
                case 5:
                    v1_21 = ep3.ic_task_terminated;
                    break;
                case 6:
                    v1_21 = ep3.ic_task_pause;
                    break;
                default:
                    wq1.q();
                    return;
            }
            v0_0.ivStatus.setImageResource(v1_21);
        }
        com.yunke.lib_common.listener.ViewClick v1_22 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v1_22.setOnClickListener(v0_0.getRoot(), new d1(this, p12, ((com.yunke.module_api.bean.TaskBean) p11), 0));
        v1_22.setOnTouchListener(v0_0.ibMore, new d1(this, p12, ((com.yunke.module_api.bean.TaskBean) p11), 1));
        v1_22.setOnTouchListener(v0_0.tvStart, new d1(this, p12, ((com.yunke.module_api.bean.TaskBean) p11), 2));
        return;
    }
}
