package com.yunke.material.video.player;
public class VideoPlayerActivity extends com.yunke.view.YunkeBaseActivity implements com.universalvideoview.UniversalVideoView$h {
    private static final String i = "SEEK_POSITION_KEY";
    private String a;
    private String b;
    com.universalvideoview.UniversalVideoView c;
    com.universalvideoview.UniversalMediaController d;
    android.view.View e;
    private int f;
    private int g;
    private boolean h;

    public VideoPlayerActivity()
    {
        this.a = this.getClass().getSimpleName();
        return;
    }

    static bridge synthetic String J(com.yunke.material.video.player.VideoPlayerActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic String K(com.yunke.material.video.player.VideoPlayerActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic int L(com.yunke.material.video.player.VideoPlayerActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic void M(com.yunke.material.video.player.VideoPlayerActivity p0, int p1)
    {
        p0.g = p1;
        return;
    }

    private void N()
    {
        this.e.post(new com.yunke.material.video.player.VideoPlayerActivity$b(this));
        return;
    }

    private void O(boolean p1)
    {
        return;
    }

    public void c(boolean p3)
    {
        this.h = p3;
        if (p3 == 0) {
            android.view.ViewGroup$LayoutParams v1_3 = this.e.getLayoutParams();
            v1_3.width = -1;
            v1_3.height = this.g;
            this.e.setLayoutParams(v1_3);
        } else {
            android.view.ViewGroup$LayoutParams v1_1 = this.e.getLayoutParams();
            v1_1.width = -1;
            v1_1.height = -1;
            this.e.setLayoutParams(v1_1);
        }
        this.O((p3 ^ 1));
        return;
    }

    protected void initView()
    {
        this.e = this.findViewById(com.yunke.helper.material.R$id.video_layout);
        this.c = ((com.universalvideoview.UniversalVideoView) this.findViewById(com.yunke.helper.material.R$id.videoView));
        com.universalvideoview.UniversalVideoView v0_2 = ((com.universalvideoview.UniversalMediaController) this.findViewById(com.yunke.helper.material.R$id.media_controller));
        this.d = v0_2;
        this.c.setMediaController(v0_2);
        this.N();
        this.c.setVideoViewCallback(this);
        this.c.setOnCompletionListener(new com.yunke.material.video.player.VideoPlayerActivity$a(this));
        return;
    }

    public void o(android.media.MediaPlayer p1)
    {
        return;
    }

    public void onBackPressed()
    {
        if (!this.h) {
            super.onBackPressed();
            return;
        } else {
            this.c.setFullscreen(0);
            return;
        }
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.b = this.getIntent().getStringExtra("extra_video_url");
        this.initView();
        return;
    }

    protected void onPause()
    {
        super.onPause();
        com.universalvideoview.UniversalVideoView v0_0 = this.c;
        if ((v0_0 != null) && (v0_0.I())) {
            this.f = this.c.getCurrentPosition();
            this.c.pause();
        }
        return;
    }

    public void onRestoreInstanceState(android.os.Bundle p2)
    {
        super.onRestoreInstanceState(p2);
        this.f = p2.getInt("SEEK_POSITION_KEY");
        return;
    }

    public void onSaveInstanceState(android.os.Bundle p3)
    {
        super.onSaveInstanceState(p3);
        this.c.getCurrentPosition();
        p3.putInt("SEEK_POSITION_KEY", this.f);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return com.yunke.helper.material.R$layout.activity_video_player;
    }

    public void w(android.media.MediaPlayer p1)
    {
        return;
    }

    public void x(android.media.MediaPlayer p1)
    {
        return;
    }

    public void y(android.media.MediaPlayer p1)
    {
        return;
    }
}
