package com.yunke.aioutbound.view.task.call;
public final class TaskCallDetailAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int d;
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding b;
    public final synthetic com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter c;

    public TaskCallDetailAdapter$ViewHolder(com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter p1, android.view.ViewGroup p2, com.yunke.aioutbound.databinding.ItemTaskCallDetailBinding p3)
    {
        p3.getClass();
        this.c = p1;
        super(p3);
        super.a = p2;
        super.b = p3;
        return;
    }

    public final void bindData(Object p10, int p11)
    {
        com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter v1_6;
        ((com.yunke.module_db.bean.CallRecordDbBean) p10).getClass();
        android.widget.ImageButton v10_2 = this.b;
        hn v0_9 = v10_2.tvName;
        com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter v1_8 = ((com.yunke.module_db.bean.CallRecordDbBean) p10).getCustomerName();
        com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter$ViewHolder v2_6 = ((com.yunke.module_db.bean.CallRecordDbBean) p10).getPhone();
        com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter v1_2 = kotlin.text.StringsKt.trim(v1_8).toString();
        com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter$ViewHolder v2_3 = kotlin.text.StringsKt.trim(v2_6).toString();
        if ((v1_2.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2, v2_3))) {
            int v3_3 = com.yunke.lib_common.util.PhoneUtil.INSTANCE;
            if ((v3_3.mainNumber(v1_2).length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v3_3.mainNumber(v1_2), v3_3.mainNumber(v2_3)))) {
                v1_6 = ec4.c(v1_2, " ", tm2.L(v2_3));
            } else {
                if (v1_2.length() < v2_3.length()) {
                    v1_2 = v2_3;
                }
                v1_6 = tm2.L(v1_2);
            }
        } else {
            v1_6 = tm2.L(v2_3);
        }
        v0_9.setText(v1_6);
        com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter v1_7 = v10_2.tvPersonnel;
        if (((com.yunke.module_db.bean.CallRecordDbBean) p10).getCompany().length() <= 0) {
            v1_7.setVisibility(8);
        } else {
            v1_7.setVisibility(0);
            v10_2.tvPersonnel.setText(((com.yunke.module_db.bean.CallRecordDbBean) p10).getCompany());
        }
        hn v0_13 = ((com.yunke.module_db.bean.CallRecordDbBean) p10).getHangUpType();
        int v5_10 = this.a;
        if (v0_13 != hq1.a.a()) {
            com.yunke.lib_common.listener.ViewClick v6_8 = v10_2.tvHangUp;
            if (v0_13 != hq1.b.a()) {
                v6_8.setVisibility(8);
            } else {
                v6_8.setText(v5_10.getContext().getString(com.yunke.lib_common.R$string.customer_hung_up));
                v10_2.tvHangUp.setVisibility(0);
            }
        } else {
            v10_2.tvHangUp.setText(v5_10.getContext().getString(com.yunke.lib_common.R$string.hang_up_voluntarily));
            v10_2.tvHangUp.setVisibility(0);
        }
        int v5_0;
        com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter v1_1 = com.yunke.lib_common.util.DateUtil.INSTANCE;
        long v7_0 = new String[0];
        v10_2.tvTime.setText(v1_1.timeStampToDate(Long.valueOf(((com.yunke.module_db.bean.CallRecordDbBean) p10).getCreateTime()), v7_0));
        hn v0_0 = v10_2.tvIntention;
        if (((com.yunke.module_db.bean.CallRecordDbBean) p10).getIntention().length() <= 0) {
            v5_0 = 8;
        } else {
            com.yunke.lib_common.listener.ViewClick v6_5 = v10_2.tvIntention;
            int v5_1 = v5_10.getContext();
            v5_1.getClass();
            v6_5.setText(com.yunke.lib_common.util.CallTagI18n.INSTANCE.localize(v5_1, ((com.yunke.module_db.bean.CallRecordDbBean) p10).getIntention()));
            v5_0 = 0;
        }
        v0_0.setVisibility(v5_0);
        int v5_4 = v10_2.tvCallSeconds;
        if (((com.yunke.module_db.bean.CallRecordDbBean) p10).getCallSeconds() <= 0) {
            v5_4.setVisibility(8);
        } else {
            v5_4.setText(v1_1.timeToString(((com.yunke.module_db.bean.CallRecordDbBean) p10).getCallSeconds()));
            v10_2.tvCallSeconds.setVisibility(0);
        }
        com.yunke.aioutbound.view.task.call.TaskCallDetailAdapter$ViewHolder v2_1 = v10_2.ivCallType;
        if (((com.yunke.module_db.bean.CallRecordDbBean) p10).getCallType() != com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()) {
            v2_1.setImageResource(ep3.ic_item_call_in);
        } else {
            v2_1.setImageResource(ep3.ic_item_call_out);
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v10_2.ibCall, new hn(this.c, this, p11, ((com.yunke.module_db.bean.CallRecordDbBean) p10), 2));
        return;
    }
}
