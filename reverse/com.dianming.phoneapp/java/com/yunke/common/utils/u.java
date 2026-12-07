package com.yunke.common.utils;
public class u {
    private static com.yunke.common.utils.u e;
    private android.media.MediaPlayer a;
    private android.graphics.drawable.AnimationDrawable b;
    private android.widget.ImageView c;
    private com.yunke.common.utils.u$j d;

    private u()
    {
        this.c = 0;
        this.a = new android.media.MediaPlayer();
        return;
    }

    static bridge synthetic com.yunke.common.utils.u$j a(com.yunke.common.utils.u p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.ImageView b(com.yunke.common.utils.u p0)
    {
        return p0.c;
    }

    static bridge synthetic android.media.MediaPlayer c(com.yunke.common.utils.u p0)
    {
        return p0.a;
    }

    static bridge synthetic void d(android.widget.TextView p0, String p1)
    {
        com.yunke.common.utils.u.m(p0, p1);
        return;
    }

    public static com.yunke.common.utils.u g()
    {
        if (com.yunke.common.utils.u.e == null) {
            com.yunke.common.utils.u.e = new com.yunke.common.utils.u();
        }
        return com.yunke.common.utils.u.e;
    }

    private static void m(android.widget.TextView p1, String p2)
    {
        if ((p1 != null) && (!android.text.TextUtils.isEmpty(p2))) {
            p1.setText(p2);
        }
        return;
    }

    public int e()
    {
        int v0_0 = this.a;
        if ((v0_0 == 0) || (!v0_0.isPlaying())) {
            return 0;
        } else {
            return this.a.getCurrentPosition();
        }
    }

    public int f()
    {
        int v0_0 = this.a;
        if ((v0_0 == 0) || (!v0_0.isPlaying())) {
            return 0;
        } else {
            return this.a.getDuration();
        }
    }

    public boolean h()
    {
        int v0_0 = this.a;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.isPlaying();
        }
    }

    public void i()
    {
        android.media.MediaPlayer v0 = this.a;
        if (v0 != null) {
            v0.pause();
        }
        return;
    }

    public void j(android.content.Context p2, String p3)
    {
        if (this.a == null) {
            this.a = new android.media.MediaPlayer();
        }
        String v0_11 = this.a;
        if (v0_11 != null) {
            v0_11.reset();
        }
        this.a.setDataSource(p3);
        this.a.setOnPreparedListener(new com.yunke.common.utils.u$g(this));
        this.a.setOnCompletionListener(new com.yunke.common.utils.u$h(this));
        this.a.setOnErrorListener(new com.yunke.common.utils.u$i(this));
        this.a.prepareAsync();
        return;
    }

    public void k(android.content.Context p2, String p3, android.graphics.drawable.AnimationDrawable p4)
    {
        if (this.a == null) {
            this.a = new android.media.MediaPlayer();
        }
        this.b = p4;
        try {
            com.yunke.common.utils.u$f v0_10 = this.a;
        } catch (java.io.IOException) {
            com.yunke.common.utils.t.b(p2, "文件异常");
            if (p4 != null) {
                p4.stop();
            }
            return;
        }
        if (v0_10 != null) {
            v0_10.reset();
        }
        this.a.setDataSource(p3);
        this.a.setOnPreparedListener(new com.yunke.common.utils.u$d(this));
        this.a.setOnCompletionListener(new com.yunke.common.utils.u$e(this, p4));
        this.a.setOnErrorListener(new com.yunke.common.utils.u$f(this, p4));
        this.a.prepareAsync();
        return;
    }

    public void l(android.content.Context p4, String p5, android.graphics.drawable.AnimationDrawable p6, String p7, android.widget.TextView p8)
    {
        if (this.a == null) {
            this.a = new android.media.MediaPlayer();
        }
        this.b = p6;
        try {
            String v1_2 = new StringBuilder();
            v1_2.append("--------path-");
            v1_2.append(p5);
            com.yunke.common.utils.s.c("------", v1_2.toString());
            com.yunke.common.utils.u$b v0_1 = this.a;
        } catch (java.io.IOException) {
            com.yunke.common.utils.t.b(p4, "文件异常");
            p6.stop();
            return;
        }
        if (v0_1 != null) {
            v0_1.reset();
        }
        this.a.setDataSource(p5);
        this.a.setOnPreparedListener(new com.yunke.common.utils.u$a(this, p6));
        this.a.setOnCompletionListener(new com.yunke.common.utils.u$b(this, p8, p7, p6));
        this.a.setOnErrorListener(new com.yunke.common.utils.u$c(this, p6));
        this.a.prepareAsync();
        return;
    }

    public void n()
    {
        int v0_0 = this.a;
        if (v0_0 != 0) {
            v0_0.stop();
            this.a.release();
            this.a = 0;
        }
        return;
    }

    public void o(android.widget.ImageView p1)
    {
        this.c = p1;
        return;
    }

    public com.yunke.common.utils.u p(com.yunke.common.utils.u$j p1)
    {
        this.d = p1;
        return this;
    }

    public void q()
    {
        android.media.MediaPlayer v0_0 = this.a;
        if ((v0_0 != null) && (v0_0.isPlaying())) {
            this.a.stop();
        }
        return;
    }

    public void r()
    {
        android.media.MediaPlayer v0_0 = this.a;
        try {
            if (v0_0 != null) {
                v0_0.setOnPreparedListener(0);
                this.a.setOnCompletionListener(0);
                this.a.stop();
            }
        } catch (IllegalStateException) {
        }
        this.a = 0;
        return;
    }

    public void setPlayOnCompleteListener(android.media.MediaPlayer$OnCompletionListener p2)
    {
        android.media.MediaPlayer v0 = this.a;
        if (v0 != null) {
            v0.setOnCompletionListener(p2);
        }
        return;
    }
}
