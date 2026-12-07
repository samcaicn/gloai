package com.yunke.aioutbound.view.setting.outbound;
public final class DefaultOutboundCallBottomPopup extends com.lxj.xpopup.core.BottomPopupView {
    public static final synthetic int u;
    public final ef2 s;
    public final java.util.ArrayList t;

    public DefaultOutboundCallBottomPopup(android.content.Context p1, ef2 p2)
    {
        p1.getClass();
        super(p1);
        super.s = p2;
        super.t = new java.util.ArrayList();
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.dialog_default_outbound_call;
    }

    public final void k()
    {
        ((android.widget.TextView) this.findViewById(jo3.tv_title)).setText(this.getContext().getString(com.yunke.lib_common.R$string.outbound_assistant_default_call));
        boolean v0_9 = ((android.widget.LinearLayout) this.findViewById(jo3.ll_items));
        t21 v1_5 = android.view.LayoutInflater.from(this.getContext());
        int v2_1 = a75.m();
        String v3_0 = a75.k();
        v1_5.getClass();
        v0_9.getClass();
        v21 v4 = v21.a;
        com.yunke.lib_common.util.SharedManage v5_1 = this.getContext().getString(com.yunke.lib_common.R$string.default_outbound_sim);
        v5_1.getClass();
        this.p(v1_5, v0_9, v4, v5_1);
        com.yunke.lib_common.util.SharedManage v5_2 = com.yunke.lib_common.util.SharedManage.INSTANCE;
        if ((v5_2.getBoolean("key_call_proxy_double_way", 0)) && (v2_1 == 0)) {
            String v8_2 = this.getContext().getString(com.yunke.lib_common.R$string.default_outbound_double_way);
            v8_2.getClass();
            this.p(v1_5, v0_9, v21.b, v8_2);
        }
        if ((v5_2.getBoolean("key_call_proxy_axb", 0)) && (v3_0 == null)) {
            String v8_5 = this.getContext().getString(com.yunke.lib_common.R$string.default_outbound_axb);
            v8_5.getClass();
            this.p(v1_5, v0_9, v21.c, v8_5);
        }
        if (rw3.a()) {
            String v8_7 = this.getContext().getString(com.yunke.lib_common.R$string.default_outbound_sip);
            v8_7.getClass();
            this.p(v1_5, v0_9, v21.d, v8_7);
        }
        boolean v0_12 = a75.m();
        t21 v1_7 = a75.k();
        if ((!tm2.f0()) || (!rw3.a())) {
            if ((!tm2.d0()) || ((!v5_2.getBoolean("key_call_proxy_double_way", 0)) || (v0_12))) {
                if ((kotlin.jvm.internal.Intrinsics.areEqual(tm2.l(), com.yunke.module_api.bean.DialModeEnum.AXB.getCode())) && ((v5_2.getBoolean("key_call_proxy_axb", 0)) && (v1_7 == null))) {
                    v4 = v21.c;
                }
            } else {
                v4 = v21.b;
            }
        } else {
            v4 = v21.d;
        }
        this.q(v4);
        ((android.widget.TextView) this.findViewById(jo3.tv_confirm)).setOnClickListener(new t21(this, 0));
        ((android.widget.TextView) this.findViewById(jo3.tv_cancel)).setOnClickListener(new t21(this, 1));
        return;
    }

    public final void p(android.view.LayoutInflater p3, android.widget.LinearLayout p4, v21 p5, String p6)
    {
        android.view.View v3_1 = p3.inflate(ap3.item_default_outbound_option_check, p4, 0);
        int v0_5 = ((android.widget.TextView) v3_1.findViewById(jo3.tv_label));
        android.widget.ImageView v1_2 = ((android.widget.ImageView) v3_1.findViewById(jo3.iv_check));
        v0_5.setText(p6);
        v1_2.getClass();
        this.t.add(new u21(p5, v3_1, v0_5, v1_2));
        v3_1.setOnClickListener(new m9(24, this, p5));
        p4.addView(v3_1);
        return;
    }

    public final void q(v21 p7)
    {
        java.util.ArrayList v0 = this.t;
        int v1_3 = v0.size();
        int v2 = 0;
        int v3_5 = 0;
        while (v3_5 < v1_3) {
            int v5_1;
            android.widget.TextView v4_1 = v0.get(v3_5);
            v3_5++;
            android.widget.TextView v4_2 = ((u21) v4_1);
            if (v4_2.a != p7) {
                v5_1 = 0;
            } else {
                v5_1 = 1;
            }
            v4_2.e = v5_1;
        }
        int v7_1 = v0.size();
        while (v2 < v7_1) {
            int v1_0 = v0.get(v2);
            v2++;
            int v1_1 = ((u21) v1_0);
            android.widget.TextView v4_0 = v1_1.c;
            int v1_2 = v1_1.d;
            if (!v1_1.e) {
                v1_2.setImageDrawable(0);
                v4_0.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_8694A7));
            } else {
                v1_2.setImageResource(ep3.ic_check_list_p);
                v4_0.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            }
        }
        return;
    }

    public final v21 r()
    {
        v21 v5_1 = this.t;
        int v0 = v5_1.size();
        int v1 = 0;
        while (v1 < v0) {
            u21 v3_1 = v5_1.get(v1);
            v1++;
            if (((u21) v3_1).e) {
            }
            u21 v3_0 = ((u21) v3_1);
            if (v3_0 == null) {
                return 0;
            } else {
                return v3_0.a;
            }
        }
        v3_1 = 0;
    }
}
