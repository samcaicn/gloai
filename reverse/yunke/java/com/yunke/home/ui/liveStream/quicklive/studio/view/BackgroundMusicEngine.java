package com.yunke.home.ui.liveStream.quicklive.studio.view;
public final class BackgroundMusicEngine {
    public final com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public final android.content.Context b;
    public androidx.media3.exoplayer.ExoPlayer c;
    public boolean d;
    public com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog e;
    public com.yunke.api.studio.model.BGMusicComponent f;

    public BackgroundMusicEngine(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fragment");
        this.a = p2;
        this.b = com.yunke.base.YKAppContext.Companion.getContext();
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog a(com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment b(com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine p0)
    {
        return p0.a;
    }

    public static final synthetic void c(com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine p0)
    {
        p0.q();
        return;
    }

    public static final synthetic void d(com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine p0)
    {
        p0.v();
        return;
    }

    public static final synthetic void e(com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog p1)
    {
        p0.e = p1;
        return;
    }

    public final void A()
    {
        timber.log.Timber$a v3_3;
        timber.log.Timber$a v3_1 = this.c;
        if (v3_1 == null) {
            v3_3 = 0;
        } else {
            if (v3_1.getMediaItemCount() <= 0) {
                Object[] v2_1 = new Object[0];
                timber.log.Timber.a.r("No audio items to play", v2_1);
            } else {
                v3_1.setPlayWhenReady(1);
                v3_1.prepare();
                Object[] v2_0 = new Object[0];
                timber.log.Timber.a.a("Audio playback started", v2_0);
            }
            v3_3 = kotlin.l.a;
        }
        if (v3_3 == null) {
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.r("AudioPlayer is null, cannot start playback", v0_1);
        }
        return;
    }

    public final void B()
    {
        timber.log.Timber$a v2_1 = this.c;
        if (v2_1 != null) {
            v2_1.stop();
            v2_1.clearMediaItems();
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.a("Audio playback stopped", v0_1);
        }
        return;
    }

    public final void C()
    {
        androidx.media3.exoplayer.ExoPlayer v0 = this.c;
        if (v0 != null) {
            boolean v1 = v0.getShuffleModeEnabled();
            v0.clearMediaItems();
            java.util.Iterator v2_1 = this.f;
            if (v2_1 != null) {
                java.util.Iterator v2_2 = v2_1.getAudioLibraryList();
                if (v2_2 != null) {
                    java.util.Iterator v2_0 = v2_2.iterator();
                    while (v2_0.hasNext()) {
                        androidx.media3.common.MediaItem v3_2 = ((com.yunke.api.live.model.AudioInfo) v2_0.next());
                        androidx.media3.common.MediaItem v3_5 = new androidx.media3.common.MediaItem$Builder().setMediaId(v3_2.getId()).setTag(v3_2).setUri(this.n(v3_2.getRealSourceUrl())).build();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "build(...)");
                        v0.addMediaItem(v3_5);
                    }
                }
            }
            com.yunke.api.studio.model.BGMusicComponent v7_1 = this.f;
            if (v7_1 != null) {
                v1 = v7_1.getShuffleModeEnabled();
            }
            v0.setShuffleModeEnabled(v1);
        }
        return;
    }

    public final void D(java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "newOrder");
        Object[] v0_3 = this.f;
        if (v0_3 != null) {
            Object[] v0_4 = v0_3.getAudioLibraryList();
            if (v0_4 != null) {
                if (p11.size() == v0_4.size()) {
                    v0_4.clear();
                    v0_4.addAll(p11);
                    Object[] v0_2 = this.c;
                    if (v0_2 != null) {
                        String v1_2;
                        String v1_0 = v0_2.getCurrentMediaItemIndex();
                        long v4 = v0_2.getCurrentPosition();
                        if ((v1_0 < null) || (v1_0 >= v0_2.getMediaItemCount())) {
                            v1_2 = 0;
                        } else {
                            try {
                                v1_2 = v0_2.getMediaItemAt(v1_0).mediaId;
                            } catch (String v1_3) {
                                String v7_0 = new Object[0];
                                timber.log.Timber.a.t(v1_3, "Failed to get current media item", v7_0);
                            }
                        }
                        v0_2.clearMediaItems();
                        int v2_4 = p11.iterator();
                        while (v2_4.hasNext()) {
                            boolean v6_8 = ((com.yunke.api.live.model.AudioInfo) v2_4.next());
                            boolean v6_11 = new androidx.media3.common.MediaItem$Builder().setMediaId(v6_8.getId()).setTag(v6_8).setUri(this.n(v6_8.getRealSourceUrl())).build();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_11, "build(...)");
                            v0_2.addMediaItem(v6_11);
                        }
                        if (v1_2 != null) {
                            timber.log.Timber$a v10_1 = p11.iterator();
                            int v2_5 = 0;
                            while (v10_1.hasNext()) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.live.model.AudioInfo) v10_1.next()).getId(), v1_2)) {
                                    v2_5++;
                                }
                                if (v2_5 >= 0) {
                                    v0_2.seekTo(v2_5, v4);
                                }
                            }
                            v2_5 = -1;
                        }
                        String v11_4 = p11.size();
                        Object[] v0_6 = new StringBuilder();
                        v0_6.append("Playlist order updated, count: ");
                        v0_6.append(v11_4);
                        Object[] v0_7 = new Object[0];
                        timber.log.Timber.a.a(v0_6.toString(), v0_7);
                    }
                } else {
                    String v11_6 = p11.size();
                    Object[] v0_8 = v0_4.size();
                    String v1_7 = new StringBuilder();
                    v1_7.append("New order size (");
                    v1_7.append(v11_6);
                    v1_7.append(") doesn\'t match current size (");
                    v1_7.append(v0_8);
                    v1_7.append(")");
                    Object[] v0_1 = new Object[0];
                    timber.log.Timber.a.r(v1_7.toString(), v0_1);
                    return;
                }
            }
        }
        return;
    }

    public final void f(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioLibraryList");
        if (!p4.isEmpty()) {
            Object[] v0_9 = this.f;
            if (v0_9 != null) {
                Object[] v0_10 = v0_9.getAudioLibraryList();
                if (v0_10 != null) {
                    v0_10.addAll(p4);
                }
            }
            if (!this.d) {
                this.h();
                this.d = 1;
            }
            this.C();
            timber.log.Timber$a v3_1 = this.e;
            if (v3_1 != null) {
                v3_1.g0();
            }
            String v4_2 = p4.size();
            Object[] v0_6 = new StringBuilder();
            v0_6.append("Audio list added, count: ");
            v0_6.append(v4_2);
            Object[] v0_7 = new Object[0];
            timber.log.Timber.a.a(v0_6.toString(), v0_7);
            return;
        } else {
            Object[] v0_8 = new Object[0];
            timber.log.Timber.a.r("Audio list is empty", v0_8);
            return;
        }
    }

    public final void g()
    {
        com.yunke.api.studio.model.BGMusicComponent v0_2 = this.a.a2().r(com.yunke.api.studio.model.ComponentType.BG_MUSIC);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type com.yunke.api.studio.model.BGMusicComponent");
        this.f = ((com.yunke.api.studio.model.BGMusicComponent) v0_2);
        return;
    }

    public final void h()
    {
        if (this.c != null) {
            this.s();
        }
        int v1_2;
        androidx.media3.exoplayer.ExoPlayer v0_3 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.b).build();
        v0_3.addListener(new com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine$createPlayer$1$1(this));
        v0_3.setRepeatMode(2);
        int v1_1 = this.f;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.getShuffleModeEnabled();
        }
        v0_3.setShuffleModeEnabled(v1_2);
        this.c = v0_3;
        v0_3.setVolume(1045220557);
        return;
    }

    public final void i()
    {
        int v0_0 = this.e;
        if (v0_0 != 0) {
            v0_0.p();
        }
        this.e = 0;
        return;
    }

    public final java.util.List j()
    {
        java.util.List v0_1 = this.f;
        if (v0_1 != null) {
            java.util.List v0_2 = v0_1.getAudioLibraryList();
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return kotlin.collections.o.j();
    }

    public final com.yunke.api.studio.model.BGMusicComponent k()
    {
        return this.f;
    }

    public final int l()
    {
        int v0_1 = this.c;
        if (v0_1 == 0) {
            return -1;
        } else {
            return v0_1.getCurrentMediaItemIndex();
        }
    }

    public final long m()
    {
        androidx.media3.exoplayer.ExoPlayer v2_1 = this.c;
        if (v2_1 == null) {
            return 0;
        } else {
            return v2_1.getCurrentPosition();
        }
    }

    public final String n(String p3)
    {
        if (com.yunke.base.utils.u.a.a(p3)) {
            java.io.File v0_3 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(this.b, p3));
            if (w.b.a(v0_3)) {
                p3 = v0_3.getAbsolutePath();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        }
        return p3;
    }

    public final float o()
    {
        int v0_1 = this.c;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.getVolume();
        }
    }

    public final void p()
    {
        if (!this.d) {
            try {
                this.h();
                this.d = 1;
                String v2_1 = new Object[0];
                timber.log.Timber.a.a("AudioEngine initialized successfully", v2_1);
                return;
            } catch (Exception v3_1) {
                Object[] v1_1 = new Object[0];
                timber.log.Timber.a.t(v3_1, "Failed to initialize AudioEngine", v1_1);
                return;
            }
        } else {
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.r("AudioEngine already initialized", v1_2);
            return;
        }
    }

    public final void q()
    {
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("Audio playback ended", v0_1);
        return;
    }

    public final void r()
    {
        this.B();
        this.s();
        this.i();
        this.d = 0;
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("AudioEngine released", v0_1);
        return;
    }

    public final void s()
    {
        Object[] v0_0 = this.c;
        if (v0_0 != null) {
            try {
                v0_0.stop();
                try {
                    v0_0.release();
                } catch (Object[] v0_4) {
                    timber.log.Timber.a.s(v0_4);
                }
                this.c = 0;
                Object[] v0_3 = new Object[0];
                timber.log.Timber.a.a("AudioPlayer released", v0_3);
            } catch (String v1_1) {
                timber.log.Timber.a.s(v1_1);
            }
        }
        return;
    }

    public final void t(int p6)
    {
        String v0_0 = this.f;
        if (v0_0 != null) {
            String v0_1 = v0_0.getAudioLibraryList();
            if (v0_1 != null) {
                if ((p6 >= null) && (p6 < v0_1.size())) {
                    v0_1.remove(p6);
                    timber.log.Timber$a v2_0 = this.c;
                    if ((v2_0 != null) && (p6 < v2_0.getMediaItemCount())) {
                        v2_0.removeMediaItem(p6);
                        Object[] v3_2 = new StringBuilder();
                        v3_2.append("Audio removed at index: ");
                        v3_2.append(p6);
                        Object[] v3_3 = new Object[0];
                        timber.log.Timber.a.a(v3_2.toString(), v3_3);
                    }
                    if (v0_1.isEmpty()) {
                        this.B();
                        Object[] v1_0 = new Object[0];
                        timber.log.Timber.a.a("All audios removed, playback stopped", v1_0);
                    }
                    this.a.a2().H();
                    this.a.C3();
                    return;
                } else {
                    String v0_3 = v0_1.size();
                    timber.log.Timber$a v2_3 = new StringBuilder();
                    v2_3.append("Invalid index: ");
                    v2_3.append(p6);
                    v2_3.append(", audioLibraryList size: ");
                    v2_3.append(v0_3);
                    String v0_4 = new Object[0];
                    timber.log.Timber.a.r(v2_3.toString(), v0_4);
                }
            }
        }
        return;
    }

    public final void u(com.yunke.api.studio.model.BGMusicComponent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "component");
        this.f = p6;
        timber.log.Timber$a v0_2 = this.c;
        if (v0_2 != null) {
            v0_2.setShuffleModeEnabled(p6.getShuffleModeEnabled());
            String v2_0 = p6.getShuffleModeEnabled();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("Component restored, shuffleModeEnabled: ");
            v3_1.append(v2_0);
            StringBuilder v3_2 = new Object[0];
            timber.log.Timber.a.a(v3_1.toString(), v3_2);
        }
        timber.log.Timber$a v0_1 = this.c;
        if (v0_1 != null) {
            v0_1.setVolume(kotlin.ranges.a.k(p6.getVolume(), 0, 1065353216));
            String v2_4 = p6.getVolume();
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append("Component restored, volume: ");
            v3_5.append(v2_4);
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.a(v3_5.toString(), v1_1);
        }
        if (!p6.getAudioLibraryList().isEmpty()) {
            this.C();
            this.A();
        }
        return;
    }

    public final void v()
    {
        int v4_1;
        String v1_1 = this.l();
        Object[] v2_3 = this.m();
        int v4_0 = this.f;
        if (v4_0 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = v4_0.getShuffleModeEnabled();
        }
        this.s();
        this.h();
        this.C();
        androidx.media3.exoplayer.ExoPlayer v5 = this.c;
        if (v5 != null) {
            v5.setShuffleModeEnabled(v4_1);
        } else {
        }
        if (v1_1 >= null) {
            this.w(v1_1, v2_3);
        }
        this.A();
        String v1_3 = new StringBuilder();
        v1_3.append("AudioPlayer resumed from error, shuffleModeEnabled: ");
        v1_3.append(v4_1);
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.a(v1_3.toString(), v2_2);
        return;
    }

    public final void w(int p4, long p5)
    {
        timber.log.Timber$a v3_1 = this.c;
        if (v3_1 != null) {
            if ((p4 < null) || (p4 >= v3_1.getMediaItemCount())) {
                timber.log.Timber$a v3_4 = v3_1.getMediaItemCount();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("Invalid index: ");
                v6_1.append(p4);
                v6_1.append(", mediaItemCount: ");
                v6_1.append(v3_4);
                String v4_2 = new Object[0];
                timber.log.Timber.a.r(v6_1.toString(), v4_2);
            } else {
                v3_1.seekTo(p4, p5);
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("Seek to index: ");
                v1_2.append(p4);
                v1_2.append(", position: ");
                v1_2.append(p5);
                v1_2.append("ms");
                Object[] v5_1 = new Object[0];
                timber.log.Timber.a.a(v1_2.toString(), v5_1);
                return;
            }
        }
        return;
    }

    public final void x(boolean p4)
    {
        com.yunke.api.studio.model.BGMusicComponent v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.setShuffleModeEnabled(p4);
        }
        String v1_2 = new StringBuilder();
        v1_2.append("Shuffle mode set to: ");
        v1_2.append(p4);
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.a(v1_2.toString(), v2_1);
        com.yunke.api.studio.model.BGMusicComponent v0_1 = this.k();
        if (v0_1 != null) {
            v0_1.setShuffleModeEnabled(p4);
        }
        this.a.a2().H();
        return;
    }

    public final void y(float p5)
    {
        com.yunke.api.studio.model.BGMusicComponent v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.setVolume(kotlin.ranges.a.k(p5, 0, 1065353216));
        }
        com.yunke.api.studio.model.BGMusicComponent v0_1 = this.f;
        if (v0_1 != null) {
            v0_1.setVolume(kotlin.ranges.a.k(p5, 0, 1065353216));
        }
        this.a.a2().H();
        return;
    }

    public final void z()
    {
        if (this.e == null) {
            Boolean v2_5 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
            this.e = new com.yunke.home.ui.liveStream.quicklive.studio.dialog.BackgroundMusicEditDialog(v2_5, this, new com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine$showBackgroundMusicDialog$1(this));
            y1.a$a v0_2 = this.l();
            if (v0_2 >= null) {
                Boolean v2_0 = this.e;
                if (v2_0 != null) {
                    v2_0.j0(v0_2);
                }
            }
            new y1.a$a(this.a.requireContext()).p(Boolean.FALSE).k(0).j(Boolean.TRUE).n(1).s(new com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine$a(this)).d(this.e).J();
            return;
        } else {
            com.yunke.home.ui.liveStream.quicklive.studio.view.BackgroundMusicEngine$a v1_5 = new Object[0];
            timber.log.Timber.a.a("Background music edit dialog is already showing", v1_5);
            return;
        }
    }
}
