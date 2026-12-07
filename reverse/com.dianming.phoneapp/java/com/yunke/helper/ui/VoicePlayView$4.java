package com.yunke.helper.ui;
 class VoicePlayView$4 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.VoicePlayView a;

    VoicePlayView$4(com.yunke.helper.ui.VoicePlayView p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (com.yunke.helper.ui.VoicePlayView.f(this.a).getTag() != null) {
            this.a.l(1);
            com.yunke.helper.ui.VoicePlayView.d(this.a).a();
        }
        return;
    }
}
