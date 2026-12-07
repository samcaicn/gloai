package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class BackgroundMusicEditDialog extends com.lxj.xpopup.core.BottomPopupView {
    public androidx.recyclerview.widget.ItemTouchHelper A;
    public boolean B;
    public int C;
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine w;
    public final j4.a x;
    public com.yunke.home.databinding.DialogEditBackgroundMusicBinding y;
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter z;

    public BackgroundMusicEditDialog(android.content.Context p2, com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine p3, j4.a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "backgroundMusicEngine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onAddMusic");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.z = new com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter(0, 1, 0);
        super.C = 20;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.e0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.c0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.d0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, int p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.i0(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog.b0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine S(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0)
    {
        return p0.w;
    }

    public static final synthetic com.yunke.home.databinding.DialogEditBackgroundMusicBinding T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0)
    {
        return p0.y;
    }

    public static final synthetic androidx.recyclerview.widget.ItemTouchHelper U(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0)
    {
        return p0.A;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter V(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0)
    {
        return p0.z;
    }

    public static final synthetic void W(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, int p1)
    {
        p0.C = p1;
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, com.yunke.api.live.model.AudioInfo p1, int p2)
    {
        p0.h0(p1, p2);
        return;
    }

    private final void Y(int p4, int p5)
    {
        if (p5 != null) {
            if (p4 >= p5) {
                p4 = 0;
            }
            this.w.w(p4, 0);
            this.z.E(p4);
            Object[] v5_2 = new StringBuilder();
            v5_2.append("Switched to next audio: index=");
            v5_2.append(p4);
            Object[] v5_3 = new Object[0];
            timber.log.Timber.a.a(v5_2.toString(), v5_3);
            return;
        } else {
            Object[] v5_4 = new Object[0];
            timber.log.Timber.a.a("All audios deleted, no need to switch", v5_4);
            return;
        }
    }

    private final void Z()
    {
        int v0_0 = this.y;
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v0_13 = v0_0.rvPlayList;
        v0_13.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_13.getContext()));
        v0_13.setAdapter(this.z);
        androidx.recyclerview.widget.ItemTouchHelper v3_4 = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistItemTouchHelperCallback(this.z));
        this.A = v3_4;
        int v0_3 = this.y;
        if (v0_3 != 0) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_4.attachToRecyclerView(v1_0.rvPlayList);
        this.z.F(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog$initPlaylist$2(this));
        this.z.G(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog$initPlaylist$3(this));
        this.z.I(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog$initPlaylist$4(this));
        this.z.H(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog$initPlaylist$5(this));
        this.z.b(this.w.j());
        int v0_12 = this.w.l();
        if (v0_12 >= 0) {
            this.z.E(v0_12);
        }
        return;
    }

    private final void a0()
    {
        android.widget.TextView v0_0 = this.y;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.l v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTitle.setText("背景音乐");
        android.widget.TextView v0_1 = this.y;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.TextView v0_5;
        v0_1.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.i(this));
        android.widget.TextView v0_4 = this.w.k();
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.getShuffleModeEnabled();
        }
        this.B = v0_5;
        android.widget.TextView v0_6 = this.y;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rbPlayRandom.setChecked(this.B);
        android.widget.TextView v0_8 = this.y;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.rbPlaySequence.setChecked((this.B ^ 1));
        android.widget.TextView v0_10 = this.y;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.rbPlayRandom.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.j(this));
        android.widget.TextView v0_12 = this.y;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.rbPlaySequence.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.k(this));
        android.widget.TextView v0_14 = this.y;
        if (v0_14 != null) {
            v1_0 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvAddMusic.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.l(this));
        this.f0();
        return;
    }

    public static final void b0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void c0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.B = 1;
        p1.w.x(1);
        timber.log.Timber$a v1_1 = p1.y;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.rbPlaySequence.setChecked(0);
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.a("播放模式切换为：随机播放", v2_2);
        return;
    }

    public static final void d0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.B = 0;
        p1.w.x(0);
        timber.log.Timber$a v1_1 = p1.y;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.rbPlayRandom.setChecked(0);
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.a("播放模式切换为：顺序播放", v2_1);
        return;
    }

    public static final void e0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.x.invoke();
        return;
    }

    private final void f0()
    {
        this.C = ((int) (this.w.o() * ((float) 100)));
        android.widget.SeekBar v0_1 = this.y;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog$a v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.seekBarVolume.setProgress(this.C);
        android.widget.SeekBar v0_3 = this.y;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvVolumeValue.setText(String.valueOf(this.C));
        android.widget.SeekBar v0_6 = this.y;
        if (v0_6 != null) {
            v1_0 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.seekBarVolume.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog$a(this));
        return;
    }

    private final void h0(com.yunke.api.live.model.AudioInfo p11, int p12)
    {
        StringBuilder v1_4 = 1;
        if (this.w.j().size() != 1) {
            v1_4 = 0;
        }
        String v11_3;
        y1.a$a v2_0 = new y1.a$a(this.getContext());
        if (v1_4 == null) {
            String v11_1 = p11.getName();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("确定要删除 \"");
            v1_1.append(v11_1);
            v1_1.append("\" 吗？");
            v11_3 = v1_1.toString();
        } else {
            String v11_4 = p11.getName();
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("确定要删除 \"");
            v1_3.append(v11_4);
            v1_3.append("\" 吗？删除后将清空所有背景音乐。");
            v11_3 = v1_3.toString();
        }
        v2_0.b("删除音乐", v11_3, "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.dialog.h(this, p12), 0, 0).J();
        return;
    }

    public static final void i0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        Object[] v0_2 = p6.w.l();
        p6.z.D(p7);
        p6.w.t(p7);
        int v1_0 = p6.w.j();
        if (!v1_0.isEmpty()) {
            if (p7 != v0_2) {
                if (p7 < v0_2) {
                    p6.z.E((v0_2 - 1));
                }
            } else {
                p6.Y(p7, v1_0.size());
            }
        } else {
            Object[] v5 = new Object[0];
            timber.log.Timber.a.a("All audios deleted, closing dialog", v5);
            p6.p();
        }
        int v1_1 = v1_0.size();
        int v2_5 = new StringBuilder();
        v2_5.append("Audio deleted: position=");
        v2_5.append(p7);
        v2_5.append(", currentPlayingIndex=");
        v2_5.append(v0_2);
        v2_5.append(", remaining=");
        v2_5.append(v1_1);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a(v2_5.toString(), v0_3);
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogEditBackgroundMusicBinding v0_1 = com.yunke.home.databinding.DialogEditBackgroundMusicBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.y = v0_1;
        this.a0();
        this.Z();
        return;
    }

    public final void g0()
    {
        this.z.b(this.w.j());
        int v0_3 = this.w.l();
        if (v0_3 >= 0) {
            this.z.E(v0_3);
        }
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_background_music;
    }

    public final void j0(int p1)
    {
        this.z.E(p1);
        return;
    }
}
