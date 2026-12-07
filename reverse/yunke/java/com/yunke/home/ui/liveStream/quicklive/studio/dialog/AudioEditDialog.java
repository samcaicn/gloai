package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class AudioEditDialog extends com.lxj.xpopup.core.BottomPopupView {
    public androidx.recyclerview.widget.ItemTouchHelper A;
    public boolean B;
    public int C;
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine w;
    public final j4.a x;
    public com.yunke.home.databinding.DialogEditBackgroundMusicBinding y;
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter z;

    public AudioEditDialog(android.content.Context p2, com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine p3, j4.a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "audioEngine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onAddAudio");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.z = new com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter(0, 1, 0);
        super.C = 100;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.c0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.d0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.f0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, int p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.j0(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog.e0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.AudioEngine S(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0)
    {
        return p0.w;
    }

    public static final synthetic com.yunke.home.databinding.DialogEditBackgroundMusicBinding T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0)
    {
        return p0.y;
    }

    public static final synthetic int U(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0)
    {
        return p0.C;
    }

    public static final synthetic androidx.recyclerview.widget.ItemTouchHelper V(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0)
    {
        return p0.A;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.adapter.AudioPlaylistAdapter W(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0)
    {
        return p0.z;
    }

    public static final synthetic void X(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, int p1)
    {
        p0.C = p1;
        return;
    }

    public static final synthetic void Y(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, com.yunke.api.live.model.AudioInfo p1, int p2)
    {
        p0.i0(p1, p2);
        return;
    }

    private final void b0()
    {
        android.widget.TextView v0_0 = this.y;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.f v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTitle.setText("语音");
        android.widget.TextView v0_1 = this.y;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.c(this));
        android.widget.TextView v0_3 = this.y;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        android.widget.TextView v0_7;
        v0_3.tvAddMusic.setText("+ 添加语音");
        android.widget.TextView v0_6 = this.w.m();
        if (v0_6 == null) {
            v0_7 = 0;
        } else {
            v0_7 = v0_6.getShuffleModeEnabled();
        }
        this.B = v0_7;
        android.widget.TextView v0_8 = this.y;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.rbPlayRandom.setChecked(this.B);
        android.widget.TextView v0_10 = this.y;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.rbPlaySequence.setChecked((this.B ^ 1));
        android.widget.TextView v0_12 = this.y;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.rbPlayRandom.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.d(this));
        android.widget.TextView v0_14 = this.y;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.rbPlaySequence.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.e(this));
        android.widget.TextView v0_17 = this.y;
        if (v0_17 != null) {
            v1_0 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvAddMusic.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.f(this));
        this.g0();
        return;
    }

    public static final void c0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void d0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.B = 1;
        p1.w.w(1);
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

    public static final void e0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.B = 0;
        p1.w.w(0);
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

    public static final void f0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.x.invoke();
        return;
    }

    public static final void j0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        Object[] v0_2 = p6.w.n();
        p6.z.D(p7);
        p6.w.t(p7);
        int v1_0 = p6.w.l();
        if (!v1_0.isEmpty()) {
            if (p7 != v0_2) {
                if (p7 < v0_2) {
                    p6.z.E((v0_2 - 1));
                }
            } else {
                p6.Z(p7, v1_0.size());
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
        this.b0();
        this.a0();
        return;
    }

    public final void Z(int p4, int p5)
    {
        if (p5 != null) {
            if (p4 >= p5) {
                p4 = 0;
            }
            this.w.v(p4, 0);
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

    public final void a0()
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
        this.z.F(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog$initPlaylist$2(this));
        this.z.G(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog$initPlaylist$3(this));
        this.z.I(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog$initPlaylist$4(this));
        this.z.H(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog$initPlaylist$5(this));
        this.z.b(this.w.l());
        int v0_12 = this.w.n();
        if (v0_12 >= 0) {
            this.z.E(v0_12);
        }
        return;
    }

    public final void g0()
    {
        android.widget.SeekBar v1_2;
        com.yunke.api.studio.model.AudioComponent v0_1 = this.w.m();
        if (v0_1 == null) {
            v1_2 = 1065353216;
        } else {
            v1_2 = v0_1.getVolume();
        }
        this.C = kotlin.ranges.a.l(((int) (((float) 100) * v1_2)), 0, 100);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog$a v2_1 = this.y;
        com.yunke.home.databinding.DialogEditBackgroundMusicBinding v3_1 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.seekBarVolume.setProgress(this.C);
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog$a v2_3 = this.y;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        v2_3.tvVolumeValue.setText(String.valueOf(this.C));
        this.w.x(v1_2);
        android.widget.SeekBar v1_0 = this.y;
        if (v1_0 != null) {
            v3_1 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_1.seekBarVolume.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.AudioEditDialog$a(this, v0_1));
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_background_music;
    }

    public final void h0()
    {
        this.z.b(this.w.l());
        int v0_3 = this.w.n();
        if (v0_3 >= 0) {
            this.z.E(v0_3);
        }
        return;
    }

    public final void i0(com.yunke.api.live.model.AudioInfo p11, int p12)
    {
        StringBuilder v1_4 = 1;
        if (this.w.l().size() != 1) {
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
            v1_3.append("\" 吗？删除后将清空所有语音。");
            v11_3 = v1_3.toString();
        }
        v2_0.b("删除语音", v11_3, "取消", "删除", new com.yunke.home.ui.liveStream.quicklive.studio.dialog.g(this, p12), 0, 0).J();
        return;
    }

    public final void k0(int p1)
    {
        this.z.E(p1);
        return;
    }
}
