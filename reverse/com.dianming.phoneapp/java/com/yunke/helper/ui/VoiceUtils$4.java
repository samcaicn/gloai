package com.yunke.helper.ui;
 class VoiceUtils$4 implements java.util.Comparator {

    VoiceUtils$4()
    {
        return;
    }

    public int a(java.util.Map p6, java.util.Map p7)
    {
        if (com.yunke.helper.ui.VoiceUtils.a(((String) p6.get("date"))).getTime() <= com.yunke.helper.ui.VoiceUtils.a(((String) p7.get("date"))).getTime()) {
            if (com.yunke.helper.ui.VoiceUtils.a(((String) p6.get("date"))).getTime() >= com.yunke.helper.ui.VoiceUtils.a(((String) p7.get("date"))).getTime()) {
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
        return this.a(((java.util.Map) p1), ((java.util.Map) p2));
    }
}
