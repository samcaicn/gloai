package com.yunke.helper.ui;
 class VoicePlayView$3 implements android.view.View$OnClickListener {
    final synthetic boolean a;
    final synthetic com.yunke.helper.ui.VoicePlayView b;

    VoicePlayView$3(com.yunke.helper.ui.VoicePlayView p1, boolean p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        if (this.a) {
            com.yunke.helper.util.f.a("正在读取语音文件...");
        }
        com.yunke.helper.ui.VoicePlayView.h(this.b, p2);
        return;
    }
}
