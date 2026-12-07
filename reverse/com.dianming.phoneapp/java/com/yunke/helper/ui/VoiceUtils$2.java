package com.yunke.helper.ui;
 class VoiceUtils$2 implements java.util.Comparator {

    VoiceUtils$2()
    {
        return;
    }

    public int a(String p6, String p7)
    {
        long v0_1 = new java.io.File(p6);
        int v6_3 = new java.io.File(p7);
        if (new java.util.Date(v0_1.lastModified()).getTime() <= new java.util.Date(v6_3.lastModified()).getTime()) {
            if (new java.util.Date(v0_1.lastModified()).getTime() >= new java.util.Date(v6_3.lastModified()).getTime()) {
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
        return this.a(((String) p1), ((String) p2));
    }
}
