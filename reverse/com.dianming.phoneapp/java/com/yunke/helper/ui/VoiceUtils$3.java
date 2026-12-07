package com.yunke.helper.ui;
 class VoiceUtils$3 implements java.util.Comparator {

    VoiceUtils$3()
    {
        return;
    }

    public int a(com.yunke.common.net.entity.VoiceEntity p6, com.yunke.common.net.entity.VoiceEntity p7)
    {
        long v0_3 = new java.io.File(p6.getVoicePath());
        int v6_8 = new java.io.File(p7.getVoicePath());
        if (new java.util.Date(v0_3.lastModified()).getTime() <= new java.util.Date(v6_8.lastModified()).getTime()) {
            if (new java.util.Date(v0_3.lastModified()).getTime() >= new java.util.Date(v6_8.lastModified()).getTime()) {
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
        return this.a(((com.yunke.common.net.entity.VoiceEntity) p1), ((com.yunke.common.net.entity.VoiceEntity) p2));
    }
}
