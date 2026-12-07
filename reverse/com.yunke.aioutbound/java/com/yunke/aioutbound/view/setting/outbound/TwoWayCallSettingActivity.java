package com.yunke.aioutbound.view.setting.outbound;
public final class TwoWayCallSettingActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final synthetic int d;
    public boolean a;
    public android.app.AlertDialog b;
    public android.widget.TextView c;

    public TwoWayCallSettingActivity()
    {
        return;
    }

    public final void initData()
    {
        kotlinx.coroutines.CoroutineScope v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            kotlinx.coroutines.CoroutineDispatcher v1_4 = this.getString(com.yunke.lib_common.R$string.outbound_assistant_two_way);
            v1_4.getClass();
            v0_0.setTitleText(v1_4);
        }
        kotlinx.coroutines.CoroutineScope v0_8 = this.getToolBarView();
        if (v0_8 != null) {
            v0_8.setMenuLayoutVisibility(8);
        }
        this.l();
        kotlinx.coroutines.CoroutineScope v0_2 = ((com.yunke.aioutbound.view.setting.outbound.TwoWayCallSettingViewModel) this.viewModel());
        if (v0_2 != null) {
            kotlinx.coroutines.CoroutineScope v0_3 = v0_2.b;
            if (v0_3 != null) {
                v0_3.observe(this, new k04(18, new sp4(this, 0)));
            }
        }
        kotlinx.coroutines.CoroutineScope v0_5 = ((com.yunke.aioutbound.view.setting.outbound.TwoWayCallSettingViewModel) this.viewModel());
        if (v0_5 != null) {
            kotlinx.coroutines.CoroutineScope v0_6 = v0_5.d;
            if (v0_6 != null) {
                v0_6.observe(this, new k04(18, new sp4(this, 1)));
            }
        }
        com.yunke.aioutbound.view.setting.outbound.TwoWayCallSettingViewModel v6_2 = ((com.yunke.aioutbound.view.setting.outbound.TwoWayCallSettingViewModel) this.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new wp4(v6_2, 0), 2, 0);
        }
        return;
    }

    public final boolean isDefaultTitle()
    {
        return 1;
    }

    public final void l()
    {
        android.widget.Switch v0_5 = com.yunke.lib_common.util.SharedManage.INSTANCE.getBoolean("key_call_proxy_double_way", 0);
        String v1_4 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_call_proxy_double_way_phone", "");
        boolean v3_2 = kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_call_proxy_double_way_state", ""), "0");
        int v4_2 = android.graphics.Color.parseColor("#661A1A1A");
        int v5_2 = android.graphics.Color.parseColor("#1A1A1A");
        int v6_1 = android.graphics.Color.parseColor("#331A1A1A");
        com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding v7_1 = ((com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding) this.viewBinding());
        if (v7_1 != null) {
            int v8_0 = v7_1.layoutTopCard;
            if (v0_5 == null) {
                v8_0.setVisibility(0);
                v7_1.llNoWaihu.setVisibility(8);
                v7_1.tvCallerLabel.setVisibility(8);
                v7_1.tvPhoneNumber.setVisibility(8);
                v7_1.tvModify.setVisibility(8);
                v7_1.tvBindTitle.setTextColor(fn0.a(this, com.yunke.lib_common.R$color.app_text_color));
                v7_1.switchEnable.setEnabled(1);
                this.a = 1;
                v7_1.switchEnable.setChecked(0);
                this.a = 0;
            } else {
                v8_0.setVisibility(0);
                v7_1.llNoWaihu.setVisibility(8);
                v7_1.tvCallerLabel.setVisibility(0);
                v7_1.tvPhoneNumber.setVisibility(0);
                v7_1.tvModify.setVisibility(0);
                if (v1_4.length() == 0) {
                    v1_4 = "--";
                }
                v7_1.tvPhoneNumber.setText(v1_4);
                android.widget.Switch v0_15 = v7_1.tvBindTitle;
                if (!v3_2) {
                    v0_15.setTextColor(fn0.a(this, com.yunke.lib_common.R$color.app_text_color));
                    v7_1.tvCallerLabel.setTextColor(v4_2);
                    v7_1.tvPhoneNumber.setTextColor(v5_2);
                    v7_1.tvModify.setText(this.getString(com.yunke.lib_common.R$string.two_way_modify));
                } else {
                    v0_15.setTextColor(v6_1);
                    v7_1.tvCallerLabel.setTextColor(v6_1);
                    v7_1.tvPhoneNumber.setTextColor(v6_1);
                    v7_1.tvModify.setText(this.getString(com.yunke.lib_common.R$string.two_way_reverify));
                }
                v7_1.tvModify.setEnabled(1);
                v7_1.switchEnable.setEnabled(0);
                this.a = 1;
                v7_1.switchEnable.setChecked(1);
                this.a = 0;
                return;
            }
        }
        return;
    }

    public final void m()
    {
        int v0_0 = this.b;
        if ((v0_0 == 0) || (v0_0.isShowing() != 1)) {
            int v0_1 = com.yunke.aioutbound.databinding.DialogTwoWayBindPhoneBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
            v0_1.getClass();
            String v2_1 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_call_proxy_double_way_phone", "");
            if (v2_1.length() > 0) {
                v0_1.etPhone.setText(v2_1);
                v0_1.etPhone.setSelection(v2_1.length());
            }
            v0_1.etPhone.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(11)})));
            android.app.AlertDialog v3_8 = new android.app.AlertDialog$Builder(this.getContext(), com.yunke.module_base.R$style.transparentDialog).setView(v0_1.getRoot()).create();
            v3_8.setCanceledOnTouchOutside(0);
            this.b = v3_8;
            this.c = v0_1.tvConfirm;
            v0_1.tvCancel.setOnClickListener(new dt1(20, this, v3_8));
            v0_1.tvConfirm.setOnClickListener(new n9(v0_1, this, v2_1));
            v3_8.setOnDismissListener(new mn(1, this, v3_8));
            v3_8.show();
            int v0_5 = v3_8.getWindow();
            if (v0_5 != 0) {
                v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
            }
            int v0_7 = v3_8.getWindow();
            if (v0_7 != 0) {
                v0_7.setLayout(((int) (((float) com.yunke.lib_common.util.DisplayUtil.getWidth(this.getContext())) * 1064011039)), -2);
            }
            android.view.Window v8_6 = v3_8.getWindow();
            if (v8_6 != null) {
                v8_6.addFlags(2);
            }
            android.view.Window v8_7 = v3_8.getWindow();
            if (v8_7 != null) {
                v8_7.setDimAmount(1055286886);
            }
        }
        return;
    }

    public final void onResume()
    {
        super.onResume();
        this.l();
        return;
    }

    public final void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.switchEnable;
            if (v0_5 != null) {
                v0_5.setOnCheckedChangeListener(new xj(this, 7));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvModify;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new ro4(this, 2));
            }
        }
        return;
    }
}
