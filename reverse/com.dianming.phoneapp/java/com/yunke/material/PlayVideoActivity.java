package com.yunke.material;
public final class PlayVideoActivity extends com.yunke.view.YunkeBaseActivity {
    public static final com.yunke.material.PlayVideoActivity$Companion g = None;
    private static final String h = "PlayVideoActivity";
    private com.yunke.material.databinding.ActivityPlayVideoBinding a;
    private com.google.android.exoplayer2.SimpleExoPlayer b;
    private com.google.android.exoplayer2.upstream.v$b c;
    private boolean d;
    private String e;
    private boolean f;

    static PlayVideoActivity()
    {
        com.yunke.material.PlayVideoActivity.g = new com.yunke.material.PlayVideoActivity$Companion(0);
        return;
    }

    public PlayVideoActivity()
    {
        this.e = "";
        return;
    }

    public static synthetic com.google.android.exoplayer2.extractor.j[] J()
    {
        return com.yunke.material.PlayVideoActivity.T();
    }

    public static final synthetic com.google.android.exoplayer2.source.m0 K(com.yunke.material.PlayVideoActivity p0, String p1, boolean p2)
    {
        return p0.S(p1, p2);
    }

    public static final synthetic boolean L(com.yunke.material.PlayVideoActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.google.android.exoplayer2.SimpleExoPlayer M(com.yunke.material.PlayVideoActivity p0)
    {
        return p0.b;
    }

    public static final synthetic String N(com.yunke.material.PlayVideoActivity p0)
    {
        return p0.e;
    }

    public static final synthetic boolean O(com.yunke.material.PlayVideoActivity p0)
    {
        return p0.f;
    }

    public static final synthetic void P(com.yunke.material.PlayVideoActivity p0, boolean p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.material.PlayVideoActivity p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void R(com.yunke.material.PlayVideoActivity p0, String p1)
    {
        p0.U(p1);
        return;
    }

    private final com.google.android.exoplayer2.source.m0 S(String p7, boolean p8)
    {
        com.google.android.exoplayer2.s2 v0_3 = new com.google.android.exoplayer2.s2$c().L(p7).a();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "Builder().setUri(url).build()");
        com.google.android.exoplayer2.upstream.v$b v4 = 0;
        if (!kotlin.text.StringsKt.endsWith(p7, ".m3u8", 1)) {
            if (!kotlin.text.StringsKt.endsWith(p7, ".mpd", 1)) {
                com.google.android.exoplayer2.source.b1 v7_4;
                if (p8 == null) {
                    v7_4 = new com.google.android.exoplayer2.extractor.g().m(1);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "{\n                    De…_LISTS)\n                }");
                } else {
                    v7_4 = new com.yunke.material.r0();
                }
                com.google.android.exoplayer2.upstream.v$b v1_2 = this.c;
                if (v1_2 != null) {
                    v4 = v1_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("httpDataSourceFactory");
                }
                com.google.android.exoplayer2.source.b1 v7_6 = new com.google.android.exoplayer2.source.b1$b(v4, v7_4).f(v0_3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "{\n                val ex…(mediaItem)\n            }");
                return v7_6;
            } else {
                String v8_5 = this.c;
                if (v8_5 != null) {
                    v4 = v8_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("httpDataSourceFactory");
                }
                com.google.android.exoplayer2.source.b1 v7_9 = new com.google.android.exoplayer2.source.dash.DashMediaSource$Factory(v4).h(v0_3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "Factory(httpDataSourceFa…ateMediaSource(mediaItem)");
                return v7_9;
            }
        } else {
            String v8_6 = this.c;
            if (v8_6 != null) {
                v4 = v8_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("httpDataSourceFactory");
            }
            com.google.android.exoplayer2.source.b1 v7_12 = new com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory(v4).h(v0_3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_12, "Factory(httpDataSourceFa…ateMediaSource(mediaItem)");
            return v7_12;
        }
    }

    private static final com.google.android.exoplayer2.extractor.j[] T()
    {
        return ((com.google.android.exoplayer2.extractor.j[]) new com.google.android.exoplayer2.extractor.mp4.g[] {new com.google.android.exoplayer2.extractor.mp4.g()}));
    }

    private final void U(String p3)
    {
        try {
            android.content.Intent v0_1 = new android.content.Intent("android.intent.action.VIEW");
            v0_1.setDataAndType(android.net.Uri.parse(p3), "video/*");
            v0_1.addFlags(268435456);
            this.startActivity(v0_1);
        } catch (Exception) {
        }
        return;
    }

    protected void initView()
    {
        com.google.android.exoplayer2.SimpleExoPlayer v0_1;
        com.google.android.exoplayer2.SimpleExoPlayer v0_0 = this.getIntent();
        com.google.android.exoplayer2.SimpleExoPlayer v1_0 = 0;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getStringExtra("url");
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            com.yunke.material.PlayVideoActivity$initView$1 v2_4 = new com.google.android.exoplayer2.upstream.v$b().d(1).k("YunkePlayer/1.0 (Android)").g(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("Accept-Encoding", "identity")));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "Factory()\n              …Encoding\" to \"identity\"))");
            this.c = v2_4;
            this.b = new com.google.android.exoplayer2.SimpleExoPlayer$Builder(this).b();
            com.yunke.material.PlayVideoActivity$initView$1 v2_8 = this.a;
            if (v2_8 != null) {
                v1_0 = v2_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.playerView.setPlayer(this.b);
            com.google.android.exoplayer2.SimpleExoPlayer v1_2 = this.b;
            if (v1_2 != null) {
                v1_2.D1(new com.yunke.material.PlayVideoActivity$initView$1(this));
            }
            if (v0_1 == null) {
                v0_1 = "";
            }
            this.e = v0_1;
            com.google.android.exoplayer2.SimpleExoPlayer v0_2 = this.S(v0_1, 0);
            com.google.android.exoplayer2.SimpleExoPlayer v1_3 = this.b;
            if (v1_3 != null) {
                v1_3.Z(v0_2);
            }
            com.google.android.exoplayer2.SimpleExoPlayer v0_3 = this.b;
            if (v0_3 != null) {
                v0_3.prepare();
            }
            return;
        } else {
            com.google.android.exoplayer2.SimpleExoPlayer v1_4 = new Object[0];
            com.blankj.utilcode.util.ToastUtils.W("视频地址为空！", v1_4);
            this.finish();
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.google.android.exoplayer2.SimpleExoPlayer v0 = this.b;
        if (v0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
            v0.release();
        }
        return;
    }

    protected void onPause()
    {
        super.onPause();
        this.getWindow().clearFlags(128);
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.getWindow().addFlags(128);
        return;
    }

    protected void onStart()
    {
        super.onStart();
        com.google.android.exoplayer2.ui.PlayerView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.playerView.B();
        return;
    }

    protected void onStop()
    {
        super.onStop();
        com.google.android.exoplayer2.ui.PlayerView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.playerView.A();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.material.databinding.ActivityPlayVideoBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…(this@PlayVideoActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
