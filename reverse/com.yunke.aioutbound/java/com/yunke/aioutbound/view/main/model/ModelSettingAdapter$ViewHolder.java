package com.yunke.aioutbound.view.main.model;
public final class ModelSettingAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int d;
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemModelSettingBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public ModelSettingAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemModelSettingBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p9, int p10)
    {
        go2 v4_17;
        ((u34) p9).getClass();
        android.widget.ImageButton v0_0 = this.b;
        int v2_5 = 8;
        if (p10 != 0) {
            v4_17 = 0;
        } else {
            v4_17 = 8;
        }
        v0_0.topLine.setVisibility(v4_17);
        v0_0.tvTitle.setText(((u34) p9).h());
        com.yunke.lib_common.listener.ViewClick v1_14 = ((u34) p9).e();
        go2 v4_11 = this.a;
        if ((v1_14 == null) || (v1_14.length() <= 0)) {
            int v5_3 = v4_11.getContext();
            v5_3.getClass();
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v5_3, v0_0.tvTitle, 0);
        } else {
            int v5_4 = v4_11.getContext();
            v5_4.getClass();
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v5_4, v0_0.tvTitle, ep3.ic_item_remark);
        }
        com.yunke.lib_common.listener.ViewClick v1_27 = ((u34) p9).h();
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_27, v4_11.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_in_time2))) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_27, v4_11.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_out_time2)))) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_27, v4_11.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_in_time))) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_27, v4_11.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_out_time)))) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_27, v4_11.getContext().getString(com.yunke.lib_common.R$string.name))) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_27, v4_11.getContext().getString(com.yunke.lib_common.R$string.phone_number)))) {
                    v0_0.tvTitle.setVisibility(0);
                    v0_0.tvTitleFlag.setVisibility(8);
                    v0_0.tvValue.setTextColor(v4_11.getContext().getColor(com.yunke.lib_common.R$color.color_ADBACC));
                } else {
                    v0_0.tvTitleFlag.setVisibility(0);
                }
            } else {
                int v5_2 = v0_0.tvValue;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((u34) p9).i(), v4_11.getContext().getString(com.yunke.lib_common.R$string.not_set))) {
                    v5_2.setTextColor(v4_11.getContext().getColor(com.yunke.lib_common.R$color.app_theme_color));
                } else {
                    v5_2.setTextColor(v4_11.getContext().getColor(com.yunke.lib_common.R$color.card_outline));
                }
            }
        } else {
            v0_0.tvTitle.setVisibility(8);
        }
        go2 v4_3 = v0_0.tvDesc;
        if (((u34) p9).b().length() <= 0) {
            v4_3.setVisibility(8);
        } else {
            v4_3.setText(((u34) p9).b());
            v0_0.tvDesc.setVisibility(0);
        }
        go2 v4_5;
        if (!((u34) p9).k()) {
            v4_5 = 8;
        } else {
            v4_5 = 0;
        }
        go2 v4_7;
        v0_0.ibNext.setVisibility(v4_5);
        if (((u34) p9).g() == null) {
            v4_7 = 0;
        } else {
            v4_7 = 8;
        }
        v0_0.tvValue.setVisibility(v4_7);
        com.yunke.lib_common.listener.ViewClick v1_13 = v0_0.mSwitch;
        if (((u34) p9).g() != null) {
            go2 v4_10;
            int v2_0 = v0_0.mSwitch;
            go2 v4_9 = ((u34) p9).g();
            if (v4_9 == null) {
                v4_10 = 0;
            } else {
                v4_10 = v4_9.booleanValue();
            }
            v2_0.setChecked(v4_10);
            v0_0.mSwitch.setEnabled(((u34) p9).j());
            go2 v4_13 = v0_0.mSwitch;
            if (!((u34) p9).j()) {
                v4_13.setAlpha(1056964608);
            } else {
                v4_13.setAlpha(1065353216);
            }
            v2_5 = 0;
        }
        v1_13.setVisibility(v2_5);
        v0_0.tvValue.setText(((u34) p9).i());
        v0_0.mSwitch.setOnClickListener(new n(p10, 21, ((u34) p9), this));
        if ((((u34) p9).j()) || (((u34) p9).d().length() <= 0)) {
            v0_0.mSwitch.setOnTouchListener(0);
        } else {
            v0_0.mSwitch.setOnTouchListener(new fo2(this, ((u34) p9), 0));
        }
        com.yunke.lib_common.listener.ViewClick v1_23 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        v1_23.setOnTouchListener(v0_0.rootView, new go2(this, p10, ((u34) p9), 0));
        v1_23.setOnTouchListener(v0_0.ibNext, new go2(this, p10, ((u34) p9), 1));
        return;
    }
}
