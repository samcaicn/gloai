package com.yunke.home.ui.timbre;
public final synthetic class m0 implements android.view.View$OnClickListener {
    public final synthetic boolean a;
    public final synthetic com.yunke.home.ui.timbre.TrialListeningActivity b;
    public final synthetic int c;
    public final synthetic com.yunke.api.home.model.SpeakInfo d;

    public synthetic m0(boolean p1, com.yunke.home.ui.timbre.TrialListeningActivity p2, int p3, com.yunke.api.home.model.SpeakInfo p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.home.ui.timbre.TrialListeningActivity.o(this.a, this.b, this.c, this.d, p4);
        return;
    }
}
