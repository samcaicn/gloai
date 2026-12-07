package com.yunke.helper;
public class d {
    private static com.yunke.helper.d d;
    private int a;
    private android.content.Intent b;
    private android.media.projection.MediaProjectionManager c;

    private d()
    {
        return;
    }

    public static com.yunke.helper.d a()
    {
        if (com.yunke.helper.d.d == null) {
            com.yunke.helper.d.d = new com.yunke.helper.d();
        }
        return com.yunke.helper.d.d;
    }

    public android.content.Intent b()
    {
        return this.b;
    }

    public android.media.projection.MediaProjectionManager c()
    {
        return this.c;
    }

    public int d()
    {
        return this.a;
    }

    public void e(android.content.Intent p1)
    {
        this.b = p1;
        return;
    }

    public void f(android.media.projection.MediaProjectionManager p1)
    {
        this.c = p1;
        return;
    }

    public void g(int p1)
    {
        this.a = p1;
        return;
    }
}
