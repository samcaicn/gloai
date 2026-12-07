package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerConfirmPopup extends com.lxj.xpopup.core.CenterPopupView {
    public static final synthetic int x;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final kotlin.jvm.functions.Function0 w;

    public CustomerConfirmPopup(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, String p2, kotlin.jvm.functions.Function0 p3)
    {
        super(p1);
        super.s = "提示";
        super.t = p2;
        super.u = "确定";
        super.v = "取消";
        super.w = p3;
        return;
    }

    public int getImplLayoutId()
    {
        return ap3.popup_customer_confirm;
    }

    public final void k()
    {
        ((android.widget.TextView) this.findViewById(jo3.tv_title)).setText(this.s);
        ((android.widget.TextView) this.findViewById(jo3.tv_content)).setText(this.t);
        android.widget.TextView v0_3 = ((android.widget.TextView) this.findViewById(jo3.tv_cancel));
        v0_3.setText(this.v);
        v0_3.setOnClickListener(new lt0(this, 0));
        android.widget.TextView v0_7 = ((android.widget.TextView) this.findViewById(jo3.tv_confirm));
        v0_7.setText(this.u);
        v0_7.setOnClickListener(new lt0(this, 1));
        return;
    }

    public final void q()
    {
        this.getContext();
        pd3 v0_1 = new pd3();
        Boolean v1 = Boolean.TRUE;
        v0_1.b = 0;
        v0_1.d = v1;
        v0_1.e = 1;
        v0_1.f = 1;
        v0_1.g = 0;
        v0_1.a = v1;
        v0_1.c = Boolean.FALSE;
        v0_1.h = 1;
        this.a = v0_1;
        this.n();
        return;
    }
}
