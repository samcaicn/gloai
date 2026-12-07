package com.yunke.aioutbound.view.setting.adapter;
public final class SettingAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int d;
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemSettingBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public SettingAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSettingBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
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
        android.widget.Switch v4_13;
        ((u34) p9).getClass();
        android.widget.TextView v0_1 = this.b;
        int v2_3 = 8;
        if (p10 != 0) {
            v4_13 = 0;
        } else {
            v4_13 = 8;
        }
        v0_1.topView.setVisibility(v4_13);
        v0_1.tvTitle.setText(((u34) p9).h());
        t34 v1_11 = ((u34) p9).e();
        android.widget.Switch v4_12 = this.a;
        if ((v1_11 == null) || (v1_11.length() <= 0)) {
            int v5_1 = v4_12.getContext();
            v5_1.getClass();
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v5_1, v0_1.tvTitle, 0);
        } else {
            int v5_2 = v4_12.getContext();
            v5_2.getClass();
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextRightImage(v5_2, v0_1.tvTitle, ep3.ic_item_remark);
        }
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(((u34) p9).h(), v4_12.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_in_time2))) && (!kotlin.jvm.internal.Intrinsics.areEqual(((u34) p9).h(), v4_12.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_out_time2)))) {
            v0_1.tvTitle.setVisibility(0);
        } else {
            v0_1.tvTitle.setVisibility(8);
        }
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(((u34) p9).h(), v4_12.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_in_time))) && (!kotlin.jvm.internal.Intrinsics.areEqual(((u34) p9).h(), v4_12.getContext().getString(com.yunke.lib_common.R$string.automatic_takeover_out_time)))) {
            v0_1.tvValue.setTextColor(v4_12.getContext().getColor(com.yunke.lib_common.R$color.color_ADBACC));
        } else {
            int v5_14 = v0_1.tvValue;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((u34) p9).i(), v4_12.getContext().getString(com.yunke.lib_common.R$string.not_set))) {
                v5_14.setTextColor(v4_12.getContext().getColor(com.yunke.lib_common.R$color.app_theme_color));
            } else {
                v5_14.setTextColor(v4_12.getContext().getColor(com.yunke.lib_common.R$color.card_outline));
            }
        }
        android.widget.Switch v4_1 = v0_1.tvDesc;
        if (((u34) p9).b().length() <= 0) {
            v4_1.setVisibility(8);
        } else {
            v4_1.setText(((u34) p9).b());
            v0_1.tvDesc.setVisibility(0);
        }
        android.widget.Switch v4_4;
        if (!((u34) p9).k()) {
            v4_4 = 8;
        } else {
            v4_4 = 0;
        }
        android.widget.Switch v4_6;
        v0_1.ibNext.setVisibility(v4_4);
        if (((u34) p9).g() == null) {
            v4_6 = 0;
        } else {
            v4_6 = 8;
        }
        v0_1.tvValue.setVisibility(v4_6);
        t34 v1_10 = v0_1.mSwitch;
        int v5_0 = 1056964608;
        if (((u34) p9).g() != null) {
            android.widget.Switch v4_9;
            int v2_0 = v0_1.mSwitch;
            android.widget.Switch v4_8 = ((u34) p9).g();
            if (v4_8 == null) {
                v4_9 = 0;
            } else {
                v4_9 = v4_8.booleanValue();
            }
            v2_0.setChecked(v4_9);
            v0_1.mSwitch.setEnabled(((u34) p9).j());
            android.widget.Switch v4_11 = v0_1.mSwitch;
            if (!((u34) p9).j()) {
                v4_11.setAlpha(1056964608);
            } else {
                v4_11.setAlpha(1065353216);
            }
            v2_3 = 0;
        }
        v1_10.setVisibility(v2_3);
        v0_1.tvValue.setText(((u34) p9).i());
        if (((u34) p9).j()) {
            v5_0 = 1065353216;
        }
        v0_1.rootView.setAlpha(v5_0);
        v0_1.mSwitch.setOnClickListener(new t34(((u34) p9), this, p10, 0));
        if ((((u34) p9).j()) || (((u34) p9).d().length() <= 0)) {
            v0_1.mSwitch.setOnTouchListener(0);
        } else {
            v0_1.mSwitch.setOnTouchListener(new fo2(this, ((u34) p9), 1));
        }
        t34 v1_21 = v0_1.rootView;
        if (v1_21 != null) {
            v1_21.setOnClickListener(new t34(((u34) p9), this, p10, 1));
        }
        android.widget.TextView v0_0 = v0_1.tvTitle;
        if (v0_0 != null) {
            v0_0.setOnClickListener(new t34(((u34) p9), this, p10, 2));
        }
        return;
    }
}
