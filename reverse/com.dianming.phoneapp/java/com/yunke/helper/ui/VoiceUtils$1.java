package com.yunke.helper.ui;
 class VoiceUtils$1 implements java.util.Comparator {

    VoiceUtils$1()
    {
        return;
    }

    public int a(com.yunke.helper.ui.VoiceInfo p5, com.yunke.helper.ui.VoiceInfo p6)
    {
        if (com.yunke.helper.ui.VoiceUtils.a(p5.f).getTime() <= com.yunke.helper.ui.VoiceUtils.a(p6.f).getTime()) {
            if (com.yunke.helper.ui.VoiceUtils.a(p5.f).getTime() >= com.yunke.helper.ui.VoiceUtils.a(p5.f).getTime()) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return -1;
        }
    }

    public bridge synthetic int compare(Object p1, Object p2)
    {
        return this.a(((com.yunke.helper.ui.VoiceInfo) p1), ((com.yunke.helper.ui.VoiceInfo) p2));
    }
}
