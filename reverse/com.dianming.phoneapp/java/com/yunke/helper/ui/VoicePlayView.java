package com.yunke.helper.ui;
public class VoicePlayView extends android.widget.FrameLayout {
    private android.media.MediaPlayer a;
    private final android.content.Context b;
    private android.widget.TextView c;
    private android.widget.ImageView d;
    private int e;
    private final android.os.Handler f;
    private final Runnable g;
    private com.yunke.helper.ui.VoicePlayView$UpdateBtnListener h;

    public VoicePlayView(android.content.Context p2)
    {
        super(p2);
        super.e = 0;
        super.f = new com.yunke.helper.ui.VoicePlayView$1(super);
        super.g = new com.yunke.helper.ui.VoicePlayView$2(super);
        super.b = p2;
        super.i();
        return;
    }

    public VoicePlayView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.e = 0;
        super.f = new com.yunke.helper.ui.VoicePlayView$1(super);
        super.g = new com.yunke.helper.ui.VoicePlayView$2(super);
        super.b = p1;
        super.i();
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.VoicePlayView p0, android.media.MediaPlayer p1)
    {
        p0.a.start();
        p0.f.post(p0.g);
        return;
    }

    static bridge synthetic int b(com.yunke.helper.ui.VoicePlayView p0)
    {
        return p0.e;
    }

    static bridge synthetic android.os.Handler c(com.yunke.helper.ui.VoicePlayView p0)
    {
        return p0.f;
    }

    static bridge synthetic com.yunke.helper.ui.VoicePlayView$UpdateBtnListener d(com.yunke.helper.ui.VoicePlayView p0)
    {
        return p0.h;
    }

    static bridge synthetic android.media.MediaPlayer e(com.yunke.helper.ui.VoicePlayView p0)
    {
        return p0.a;
    }

    static bridge synthetic android.widget.TextView f(com.yunke.helper.ui.VoicePlayView p0)
    {
        return p0.c;
    }

    static bridge synthetic void g(com.yunke.helper.ui.VoicePlayView p0, int p1)
    {
        p0.e = p1;
        return;
    }

    static bridge synthetic void h(com.yunke.helper.ui.VoicePlayView p0, android.view.View p1)
    {
        p0.k(p1);
        return;
    }

    private void i()
    {
        android.view.LayoutInflater.from(this.b).inflate(2131560515, this);
        this.c = ((android.widget.TextView) this.findViewById(2131366130));
        this.d = ((android.widget.ImageView) this.findViewById(2131363534));
        return;
    }

    private void k(android.view.View p2)
    {
        try {
            com.yunke.helper.ui.g8 v0_0 = this.a;
        } catch (java.io.IOException) {
            return;
        }
        if ((v0_0 == null) || (!v0_0.isPlaying())) {
            this.a.reset();
            this.a.setDataSource(p2.getTag().toString());
            this.a.prepare();
            this.a.setOnPreparedListener(new com.yunke.helper.ui.g8(this));
            return;
        } else {
            this.a.stop();
            return;
        }
    }

    public void j(String p2, String p3, boolean p4)
    {
        this.a = new android.media.MediaPlayer();
        this.c.setText(p3);
        if (!p4) {
            this.d.setVisibility(8);
            this.c.setTag(p2);
        } else {
            this.d.setVisibility(0);
            this.c.setTag(p2);
        }
        if (this.a == null) {
            com.yunke.helper.util.f.a("音频文件读取失败");
            return;
        } else {
            this.c.setOnClickListener(new com.yunke.helper.ui.VoicePlayView$3(this, p4));
            this.d.setOnClickListener(new com.yunke.helper.ui.VoicePlayView$4(this));
            return;
        }
    }

    public void l(boolean p3)
    {
        android.os.Handler v0_0 = this.a;
        if (v0_0 != null) {
            if (v0_0.isPlaying()) {
                this.a.stop();
                android.os.Handler v0_4 = android.os.Message.obtain();
                v0_4.what = 2;
                this.f.sendMessage(v0_4);
                this.f.removeCallbacks(this.g);
            }
            if (p3 != 0) {
                this.a.release();
                this.a = 0;
            }
        }
        return;
    }

    public void setListener(com.yunke.helper.ui.VoicePlayView$UpdateBtnListener p1)
    {
        this.h = p1;
        return;
    }
}
