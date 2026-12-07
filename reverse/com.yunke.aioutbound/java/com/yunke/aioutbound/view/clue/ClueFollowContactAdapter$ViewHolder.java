package com.yunke.aioutbound.view.clue;
public final class ClueFollowContactAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemClueFollowContactBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public final com.yunke.aioutbound.view.clue.ClueFollowContactAdapter c;

    public ClueFollowContactAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemClueFollowContactBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.aioutbound.view.clue.ClueFollowContactAdapter p4)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        return;
    }

    public static java.util.Calendar a(String p4)
    {
        int v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p4);
    }

    public final void bindData(Object p12, int p13)
    {
        String v2_4;
        ((com.yunke.module_api.bean.ClueFollowItem) p12).getClass();
        wg0 v0_3 = this.a;
        v0_3.tvPhone.setText(tm2.L(((com.yunke.module_api.bean.ClueFollowItem) p12).getCellPhone()));
        v0_3.tvName.setText(((com.yunke.module_api.bean.ClueFollowItem) p12).getName());
        android.widget.LinearLayout v1_2 = v0_3.tvName;
        String v2_2 = ((com.yunke.module_api.bean.ClueFollowItem) p12).getName();
        if ((v2_2 != null) && (!kotlin.text.StringsKt.isBlank(v2_2))) {
            v2_4 = 0;
        } else {
            v2_4 = 8;
        }
        String v2_8;
        v1_2.setVisibility(v2_4);
        v0_3.tvCompany.setText(((com.yunke.module_api.bean.ClueFollowItem) p12).getCompanyName());
        android.widget.LinearLayout v1_10 = v0_3.tvCompany;
        String v2_6 = ((com.yunke.module_api.bean.ClueFollowItem) p12).getCompanyName();
        if ((v2_6 != null) && (!kotlin.text.StringsKt.isBlank(v2_6))) {
            v2_8 = 0;
        } else {
            v2_8 = 8;
        }
        v1_10.setVisibility(v2_8);
        android.widget.LinearLayout v1_11 = ((com.yunke.module_api.bean.ClueFollowItem) p12).getUnlockTime();
        String v5_9 = "";
        java.util.Date v6_0 = "yyyy-MM-dd HH:mm";
        if ((v1_11 != null) && (!kotlin.text.StringsKt.isBlank(v1_11))) {
            java.util.Calendar v8_1 = com.yunke.aioutbound.view.clue.ClueFollowContactAdapter$ViewHolder.a(v1_11);
            if (v8_1 != null) {
                android.widget.LinearLayout v1_14;
                android.widget.LinearLayout v1_12 = java.util.Calendar.getInstance();
                v1_12.getClass();
                if (v8_1.get(1) != v1_12.get(1)) {
                    v1_14 = "yyyy-MM-dd HH:mm";
                } else {
                    v1_14 = "MM-dd HH:mm";
                }
                v1_11 = new java.text.SimpleDateFormat(v1_14, java.util.Locale.getDefault()).format(v8_1.getTime());
                v1_11.getClass();
            }
        } else {
            v1_11 = "";
        }
        java.util.Calendar v8_2 = v0_3.tvUnlockTime;
        if (v1_11.length() != 0) {
            v5_9 = "解锁 ".concat(v1_11);
        }
        v8_2.setText(v5_9);
        android.widget.LinearLayout v1_16 = v0_3.tvLastCall;
        String v5_3 = ((com.yunke.module_api.bean.ClueFollowItem) p12).getLastCallTime();
        if ((v5_3 != null) && (!kotlin.text.StringsKt.isBlank(v5_3))) {
            java.util.Calendar v8_4 = com.yunke.aioutbound.view.clue.ClueFollowContactAdapter$ViewHolder.a(v5_3);
            if (v8_4 != null) {
                String v5_11 = java.util.Calendar.getInstance();
                v5_11.getClass();
                if ((v8_4.get(1) != v5_11.get(1)) || (v8_4.get(6) != v5_11.get(6))) {
                    if (v8_4.get(1) == v5_11.get(1)) {
                        v6_0 = "MM-dd HH:mm";
                    }
                    v5_3 = new java.text.SimpleDateFormat(v6_0, java.util.Locale.getDefault()).format(v8_4.getTime());
                    v5_3.getClass();
                } else {
                    v5_3 = ee.h("今天 ", new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(v8_4.getTime()));
                }
            }
        } else {
            v5_3 = "未外呼";
        }
        v1_16.setText("｜ 最后外呼 ".concat(v5_3));
        android.widget.LinearLayout v1_1 = this.c;
        java.util.Date v6_6 = v0_3.cbSelect;
        if (!v1_1.f) {
            v6_6.setVisibility(8);
            v0_3.getRoot().setOnClickListener(new n(this, p13, ((com.yunke.module_api.bean.ClueFollowItem) p12), 11));
            v0_3.getRoot().setOnLongClickListener(new wg0(1, this, ((com.yunke.module_api.bean.ClueFollowItem) p12)));
            return;
        } else {
            v6_6.setVisibility(0);
            v0_3.cbSelect.setChecked(v1_1.g.contains(((com.yunke.module_api.bean.ClueFollowItem) p12).getId()));
            v0_3.cbSelect.setOnClickListener(new m9(11, this, ((com.yunke.module_api.bean.ClueFollowItem) p12)));
            v0_3.getRoot().setOnClickListener(new i(this, 20));
            return;
        }
    }
}
