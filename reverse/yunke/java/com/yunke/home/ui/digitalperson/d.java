package com.yunke.home.ui.digitalperson;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment a;
    public final synthetic int b;
    public final synthetic com.yunke.home.model.response.HBScriptInfo c;

    public synthetic d(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, int p2, com.yunke.home.model.response.HBScriptInfo p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.home.ui.digitalperson.DigitalPersonFragment.l0(this.a, this.b, this.c);
        return;
    }
}
