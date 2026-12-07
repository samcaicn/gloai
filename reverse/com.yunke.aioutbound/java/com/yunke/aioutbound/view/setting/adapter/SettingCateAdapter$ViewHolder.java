package com.yunke.aioutbound.view.setting.adapter;
public final class SettingCateAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemSettingCateBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public final com.yunke.lib_common.listener.OnItemClickListener d;
    public final com.yunke.lib_common.listener.OnItemClickListener e;
    public final v34 f;

    public SettingCateAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSettingCateBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.lib_common.listener.OnItemClickListener p4, com.yunke.lib_common.listener.OnItemClickListener p5, v34 p6)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.d = p4;
        super.e = p5;
        super.f = p6;
        androidx.recyclerview.widget.RecyclerView v0_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(p1.getContext(), 1084227584);
        p2.recyclerView.setLayoutManager(new com.library.flowlayout.FlowLayoutManager());
        p2.recyclerView.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v0_2));
        p2.recyclerView.setItemAnimator(0);
        return;
    }

    public final void bindData(Object p9, int p10)
    {
        int v3_3;
        ((x34) p9).getClass();
        android.widget.LinearLayout v0_10 = this.a.getContext();
        w34 v1_2 = this.b;
        v1_2.tvSection.setText(((x34) p9).f());
        int v5_0 = 0;
        if (((x34) p9).f().length() <= 0) {
            v3_3 = 8;
        } else {
            v3_3 = 0;
        }
        int v3_6;
        v1_2.tvSection.setVisibility(v3_3);
        if (!((x34) p9).e()) {
            v3_6 = com.yunke.lib_common.R$color.color_ADBACC;
        } else {
            v3_6 = com.yunke.lib_common.R$color.app_theme_color;
        }
        v1_2.tvSection.setTextColor(v0_10.getColor(v3_6));
        v1_2.tvTitle.setText(((x34) p9).k());
        int v3_9 = v1_2.ivIcon;
        if (((x34) p9).b() == 0) {
            v3_9.setVisibility(8);
        } else {
            v3_9.setImageResource(((x34) p9).b());
            v1_2.ivIcon.setVisibility(0);
        }
        w34 v2_22;
        if (((x34) p9).l() != 1) {
            v2_22 = 0;
        } else {
            v2_22 = 1;
        }
        Object[] v6_12;
        if (((x34) p9).g().length() <= 0) {
            v6_12 = 0;
        } else {
            v6_12 = 1;
        }
        Object[] v6_13;
        if (v6_12 == null) {
            v6_13 = 8;
        } else {
            v6_13 = 0;
        }
        int v7_3;
        v1_2.tvSubtitle.setVisibility(v6_13);
        v1_2.tvSubtitle.setText(((x34) p9).g());
        if (v2_22 == null) {
            v7_3 = 8;
        } else {
            v7_3 = 0;
        }
        int v7_6;
        v1_2.mSwitch.setVisibility(v7_3);
        if (((x34) p9).a().length() <= 0) {
            v7_6 = 8;
        } else {
            v7_6 = 0;
        }
        int v7_8;
        v1_2.tvDesc.setVisibility(v7_6);
        v1_2.tvDesc.setText(((x34) p9).a());
        if (v2_22 == null) {
            v7_8 = 0;
        } else {
            v7_8 = 8;
        }
        v1_2.recyclerView.setVisibility(v7_8);
        if (v2_22 == null) {
            v1_2.metricOptions.setVisibility(8);
            w34 v2_26 = new com.yunke.aioutbound.view.setting.adapter.SettingCateTagAdapter();
            v2_26.setList(((x34) p9).j());
            v2_26.setOnItemClickListener(this.c);
            v1_2.recyclerView.setAdapter(v2_26);
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(((x34) p9).k(), v0_10.getString(com.yunke.lib_common.R$string.customer_script))) || (((x34) p9).j().size() != 6)) {
                v1_2.tvMore.setVisibility(8);
                return;
            } else {
                v1_2.tvMore.setVisibility(0);
                v1_2.tvMore.setOnClickListener(new w34(this, p10, ((x34) p9), 3));
                return;
            }
        } else {
            w34 v2_9;
            v1_2.mSwitch.setChecked(((x34) p9).i());
            v1_2.mSwitch.setOnClickListener(new w34(this, p10, ((x34) p9), 0));
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(((x34) p9).h(), "metric")) || (!((x34) p9).i())) {
                v2_9 = 0;
            } else {
                v2_9 = 1;
            }
            if (v2_9 == null) {
                v5_0 = 8;
            }
            v1_2.metricOptions.setVisibility(v5_0);
            if (v2_9 == null) {
                v1_2.metricTypeRow.setOnClickListener(0);
                v1_2.metricValueRow.setOnClickListener(0);
            } else {
                int v5_4;
                w34 v2_10 = v1_2.tvMetricType;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((x34) p9).c(), "duration")) {
                    v5_4 = v0_10.getString(com.yunke.lib_common.R$string.hangup_metric_type_rounds);
                    v5_4.getClass();
                } else {
                    v5_4 = v0_10.getString(com.yunke.lib_common.R$string.hangup_metric_type_duration);
                    v5_4.getClass();
                }
                android.widget.LinearLayout v0_6;
                v2_10.setText(v5_4);
                w34 v2_11 = v1_2.tvMetricValue;
                int v5_6 = ((x34) p9).c();
                int v7_0 = ((x34) p9).d();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_6, "duration")) {
                    v0_6 = v0_10.getString(com.yunke.lib_common.R$string.hangup_metric_rounds_format, new Object[] {Integer.valueOf(v7_0)}));
                    v0_6.getClass();
                } else {
                    v0_6 = v0_10.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(v7_0)}));
                    v0_6.getClass();
                }
                v2_11.setText(v0_6);
                v1_2.metricTypeRow.setOnClickListener(new w34(this, p10, ((x34) p9), 1));
                v1_2.metricValueRow.setOnClickListener(new w34(this, p10, ((x34) p9), 2));
            }
            v1_2.tvMore.setVisibility(8);
            return;
        }
    }
}
