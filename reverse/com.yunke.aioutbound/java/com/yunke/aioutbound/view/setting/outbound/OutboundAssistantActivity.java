package com.yunke.aioutbound.view.setting.outbound;
public final class OutboundAssistantActivity extends com.yunke.module_base.view.activity.ViewModelActivity {

    public OutboundAssistantActivity()
    {
        return;
    }

    private static final kotlin.Unit initData$lambda$0(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p0, kotlin.Unit p1)
    {
        p0.refreshRows();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p0)
    {
        return com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity.setListener$lambda$2$0(p0);
    }

    public static synthetic void m(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p0, kotlin.Unit p1)
    {
        return com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity.initData$lambda$0(p0, p1);
    }

    public static synthetic void p(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity.setListener$lambda$1(p0, p1);
        return;
    }

    private final void refreshRows()
    {
        String v0_0 = this.getContext();
        android.view.View v8_2 = ((com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding) this.viewBinding());
        if (v8_2 != null) {
            int v4_2;
            int v1_2 = com.yunke.lib_common.util.SharedManage.INSTANCE;
            int v3 = 0;
            int v4_0 = v1_2.getBoolean("key_call_proxy_double_way", 0);
            String v6_0 = v1_2.getBoolean("key_call_proxy_axb", 0);
            android.widget.TextView v7 = v8_2.tvTwoWayStatus;
            if (v4_0 == 0) {
                v4_2 = v0_0.getString(com.yunke.lib_common.R$string.outbound_assistant_not_opened);
            } else {
                v4_2 = v0_0.getString(com.yunke.lib_common.R$string.outbound_assistant_opened);
            }
            String v6_2;
            v7.setText(v4_2);
            int v4_4 = v8_2.tvAxbStatus;
            if (v6_0 == null) {
                v6_2 = v0_0.getString(com.yunke.lib_common.R$string.outbound_assistant_not_opened);
            } else {
                v6_2 = v0_0.getString(com.yunke.lib_common.R$string.outbound_assistant_opened);
            }
            String v0_1;
            v4_4.setText(v6_2);
            int v4_5 = v8_2.tvDefaultCall;
            if ((!tm2.f0()) || (!rw3.a())) {
                if ((!tm2.d0()) || (!v1_2.getBoolean("key_call_proxy_double_way", 0))) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(tm2.l(), com.yunke.module_api.bean.DialModeEnum.AXB.getCode())) || (!v1_2.getBoolean("key_call_proxy_axb", 0))) {
                        v0_1 = v0_0.getString(com.yunke.lib_common.R$string.default_outbound_sim);
                    } else {
                        v0_1 = v0_0.getString(com.yunke.lib_common.R$string.default_outbound_axb);
                    }
                } else {
                    v0_1 = v0_0.getString(com.yunke.lib_common.R$string.default_outbound_double_way);
                }
            } else {
                v0_1 = v0_0.getString(com.yunke.lib_common.R$string.default_outbound_sip);
            }
            int v5_1;
            v4_5.setText(v0_1);
            String v0_2 = a75.m();
            int v1_6 = a75.k();
            if (v0_2 != null) {
                v5_1 = 8;
            } else {
                v5_1 = 0;
            }
            int v5_2;
            v8_2.rowTwoWay.setVisibility(v5_1);
            if (v1_6 != 0) {
                v5_2 = 8;
            } else {
                v5_2 = 0;
            }
            int v5_3;
            v8_2.rowAxb.setVisibility(v5_2);
            if ((v0_2 != null) || (v1_6 != 0)) {
                v5_3 = 8;
            } else {
                v5_3 = 0;
            }
            v8_2.dividerTwoWayAxb.setVisibility(v5_3);
            if ((v0_2 != null) && (v1_6 != 0)) {
                v3 = 8;
            }
            v8_2.dividerBeforeDefaultCall.setVisibility(v3);
        }
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p2, android.view.View p3)
    {
        p2.startActivity(new android.content.Intent(p2.getContext(), com.yunke.aioutbound.view.setting.outbound.TwoWayCallSettingActivity));
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p2, android.view.View p3)
    {
        p2.startActivity(new android.content.Intent(p2.getContext(), com.yunke.aioutbound.view.setting.outbound.AxbCallSettingActivity));
        return;
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p4, android.view.View p5)
    {
        p4.getContext();
        pd3 v5_1 = new pd3();
        com.yunke.aioutbound.view.setting.outbound.DefaultOutboundCallBottomPopup v0_2 = Boolean.TRUE;
        v5_1.b = 0;
        v5_1.h = 0;
        v5_1.d = v0_2;
        v5_1.e = 1;
        v5_1.f = 1;
        v5_1.g = 0;
        v5_1.a = v0_2;
        v5_1.c = Boolean.FALSE;
        com.yunke.aioutbound.view.setting.outbound.DefaultOutboundCallBottomPopup v0_1 = new com.yunke.aioutbound.view.setting.outbound.DefaultOutboundCallBottomPopup(p4.getContext(), new ef2(p4, 7));
        v0_1.a = v5_1;
        v0_1.n();
        return;
    }

    private static final kotlin.Unit setListener$lambda$2$0(com.yunke.aioutbound.view.setting.outbound.OutboundAssistantActivity p0)
    {
        p0.refreshRows();
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        kotlinx.coroutines.CoroutineScope v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            kotlinx.coroutines.CoroutineDispatcher v1_5 = this.getString(com.yunke.lib_common.R$string.sip_test_mode);
            v1_5.getClass();
            v0_0.setTitleText(v1_5);
        }
        kotlinx.coroutines.CoroutineScope v0_5 = this.getToolBarView();
        if (v0_5 != null) {
            v0_5.setMenuLayoutVisibility(8);
        }
        this.refreshRows();
        kotlinx.coroutines.CoroutineScope v0_2 = ((com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel) this.viewModel());
        if (v0_2 != null) {
            kotlinx.coroutines.CoroutineScope v0_3 = v0_2.a;
            if (v0_3 != null) {
                v0_3.observe(this, new e50(14, new bv0(this, 28)));
            }
        }
        com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel v6_2 = ((com.yunke.aioutbound.view.setting.outbound.OutboundAssistantViewModel) this.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new x63(v6_2, 0), 2, 0);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onResume()
    {
        super.onResume();
        this.refreshRows();
        return;
    }

    public void setListener()
    {
        android.widget.LinearLayout v0_4 = ((com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.LinearLayout v0_8 = v0_4.rowTwoWay;
            if (v0_8 != null) {
                v0_8.setOnClickListener(new v63(this, 0));
            }
        }
        android.widget.LinearLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.LinearLayout v0_3 = v0_2.rowAxb;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new v63(this, 1));
            }
        }
        android.widget.LinearLayout v0_6 = ((com.yunke.aioutbound.databinding.ActivityOutboundAssistantBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.LinearLayout v0_7 = v0_6.rowDefaultCall;
            if (v0_7 != null) {
                v0_7.setOnClickListener(new v63(this, 2));
            }
        }
        return;
    }
}
