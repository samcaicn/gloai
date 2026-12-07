package com.yunke.material.video;
public class ExoVideoPlayerActivity extends com.yunke.view.YunkeBaseActivity implements com.google.android.exoplayer2.PlaybackPreparer {
    private static final String f = "window";
    private static final String g = "position";
    private static final String h = "auto_play";
    com.google.android.exoplayer2.ui.PlayerView a;
    private com.google.android.exoplayer2.SimpleExoPlayer b;
    private boolean c;
    private int d;
    private long e;

    public ExoVideoPlayerActivity()
    {
        return;
    }

    private void J()
    {
        this.c = 1;
        this.d = -1;
        this.e = -9223372036854775807;
        return;
    }

    private void L()
    {
        if (this.b != null) {
            this.M();
            this.b.release();
            this.b = 0;
        }
        return;
    }

    private void M()
    {
        long v0_0 = this.b;
        if (v0_0 != 0) {
            this.c = v0_0.Z0();
            this.d = this.b.o0();
            this.e = Math.max(0, this.b.B1());
        }
        return;
    }

    public void K()
    {
        this.refresh();
        return;
    }

    protected void initView()
    {
        this.a = ((com.google.android.exoplayer2.ui.PlayerView) this.findViewById(com.yunke.helper.material.R$id.player_view));
        return;
    }

    protected void onCreate(android.os.Bundle p3)
    {
        if ((this.getIntent() != null) && (!android.text.TextUtils.isEmpty(this.getIntent().getStringExtra("extra_video_url")))) {
            if (p3 == null) {
                this.J();
            } else {
                this.c = p3.getBoolean("auto_play");
                this.d = p3.getInt("window");
                this.e = p3.getLong("position");
            }
            super.onCreate(p3);
            return;
        } else {
            com.yunke.material.f1.b("视频地址不能为空");
            this.finish();
            return;
        }
    }

    public void onNewIntent(android.content.Intent p1)
    {
        this.L();
        this.J();
        this.setIntent(p1);
        return;
    }

    public void onPause()
    {
        super.onPause();
        if (com.google.android.exoplayer2.util.x0.a <= 23) {
            com.google.android.exoplayer2.ui.PlayerView v0_1 = this.a;
            if (v0_1 != null) {
                v0_1.A();
            }
            this.L();
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        if ((com.google.android.exoplayer2.util.x0.a <= 23) || (this.b == null)) {
            this.refresh();
            com.google.android.exoplayer2.ui.PlayerView v0_2 = this.a;
            if (v0_2 != null) {
                v0_2.B();
            }
        }
        return;
    }

    public void onSaveInstanceState(android.os.Bundle p4)
    {
        this.M();
        p4.putBoolean("auto_play", this.c);
        p4.putInt("window", this.d);
        p4.putLong("position", this.e);
        return;
    }

    public void onStart()
    {
        super.onStart();
        if (com.google.android.exoplayer2.util.x0.a > 23) {
            this.refresh();
            com.google.android.exoplayer2.ui.PlayerView v0_1 = this.a;
            if (v0_1 != null) {
                v0_1.B();
            }
        }
        return;
    }

    public void onStop()
    {
        super.onStop();
        if (com.google.android.exoplayer2.util.x0.a > 23) {
            com.google.android.exoplayer2.ui.PlayerView v0_1 = this.a;
            if (v0_1 != null) {
                v0_1.A();
            }
            this.L();
        }
        return;
    }

    protected void refresh()
    {
        if (this.b == null) {
            int v2_2;
            com.google.android.exoplayer2.source.ExtractorMediaSource v0_8 = com.google.android.exoplayer2.ExoPlayerFactory.newSimpleInstance(this);
            this.b = v0_8;
            v0_8.q0(this.c);
            this.a.setPlayer(this.b);
            this.a.setPlaybackPreparer(this);
            com.google.android.exoplayer2.source.ExtractorMediaSource v0_7 = new com.google.android.exoplayer2.source.ExtractorMediaSource$Factory(new com.google.android.exoplayer2.upstream.DefaultDataSourceFactory(this, com.google.android.exoplayer2.util.x0.y0(this, this.getApplicationInfo().name))).createMediaSource(android.net.Uri.parse(this.getIntent().getStringExtra("extra_video_url")));
            com.google.android.exoplayer2.SimpleExoPlayer v1_5 = this.d;
            if (v1_5 == -1) {
                v2_2 = 0;
            } else {
                v2_2 = 1;
            }
            if (v2_2 != 0) {
                this.b.W0(v1_5, this.e);
            }
            this.b.T0(v0_7, (v2_2 ^ 1), 0);
        }
        return;
    }

    protected int setContentId()
    {
        return com.yunke.helper.material.R$layout.activity_exo_video_play;
    }
}
