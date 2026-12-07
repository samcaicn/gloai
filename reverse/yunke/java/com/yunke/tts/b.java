package com.yunke.tts;
public final synthetic class b implements java.util.Comparator {
    public final synthetic j4.p a;

    public synthetic b(j4.p p1)
    {
        this.a = p1;
        return;
    }

    public final int compare(Object p1, Object p2)
    {
        return com.yunke.tts.PlaybackController.a(this.a, p1, p2);
    }
}
