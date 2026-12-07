package com.yunke.helper.ui;
 class VoicePlayView$1 extends android.os.Handler {
    final synthetic com.yunke.helper.ui.VoicePlayView a;

    VoicePlayView$1(com.yunke.helper.ui.VoicePlayView p1)
    {
        this.a = p1;
        return;
    }

    public void handleMessage(android.os.Message p5)
    {
        android.graphics.drawable.Drawable v5_6;
        android.graphics.drawable.Drawable v5_1 = p5.what;
        if (v5_1 == 1) {
            if (com.yunke.helper.ui.VoicePlayView.b(this.a) != 0) {
                if (com.yunke.helper.ui.VoicePlayView.b(this.a) != 1) {
                    v5_6 = 0;
                } else {
                    v5_6 = this.a.getResources().getDrawable(2131231953, 0);
                    com.yunke.helper.ui.VoicePlayView.g(this.a, 0);
                }
            } else {
                v5_6 = this.a.getResources().getDrawable(2131231947, 0);
                com.yunke.helper.ui.VoicePlayView.g(this.a, 1);
            }
        } else {
            if (v5_1 == 2) {
                v5_6 = this.a.getResources().getDrawable(2131231947, 0);
                com.yunke.helper.ui.VoicePlayView.g(this.a, 0);
            }
        }
        v5_6.setBounds(0, 0, v5_6.getMinimumWidth(), v5_6.getMinimumHeight());
        com.yunke.helper.ui.VoicePlayView.f(this.a).setCompoundDrawables(v5_6, 0, 0, 0);
        return;
    }
}
