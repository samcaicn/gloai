package com.yunke.tts;
public final class ExoPlayerAudioPlayer implements com.yunke.tts.ITTSAudioPlayer {
    public static final com.yunke.tts.ExoPlayerAudioPlayer$Companion Companion;
    public final android.content.Context a;
    public final com.yunke.tts.ITTSAudioPlayer$a b;
    public androidx.media3.exoplayer.ExoPlayer c;
    public com.yunke.tts.ITTSAudioPlayer$PlayerState d;
    public kotlinx.coroutines.u1 e;
    public long f;
    public float g;
    public byte[] h;
    public j4.l i;
    public final com.yunke.tts.ExoPlayerAudioPlayer$playerListener$1 j;

    static ExoPlayerAudioPlayer()
    {
        com.yunke.tts.ExoPlayerAudioPlayer.Companion = new com.yunke.tts.ExoPlayerAudioPlayer$Companion(0);
        return;
    }

    public ExoPlayerAudioPlayer(android.content.Context p7, com.yunke.tts.ITTSAudioPlayer$a p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        this.a = p7;
        this.b = p8;
        this.d = com.yunke.tts.ITTSAudioPlayer$PlayerState.IDLE;
        this.g = 1065353216;
        this.j = new com.yunke.tts.ExoPlayerAudioPlayer$playerListener$1(this);
        kotlinx.coroutines.g.b(kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.c()), 0, 0, new com.yunke.tts.ExoPlayerAudioPlayer$1(this, 0), 3, 0);
        return;
    }

    public static final synthetic Object e(com.yunke.tts.ExoPlayerAudioPlayer p0, kotlin.coroutines.c p1)
    {
        return p0.q(p1);
    }

    public static final synthetic com.yunke.tts.ITTSAudioPlayer$b f(com.yunke.tts.ExoPlayerAudioPlayer p0)
    {
        p0.getClass();
        return 0;
    }

    public static final synthetic com.yunke.tts.ITTSAudioPlayer$PlayerState g(com.yunke.tts.ExoPlayerAudioPlayer p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.media3.exoplayer.ExoPlayer h(com.yunke.tts.ExoPlayerAudioPlayer p0)
    {
        return p0.c;
    }

    public static final synthetic j4.l i(com.yunke.tts.ExoPlayerAudioPlayer p0)
    {
        return p0.i;
    }

    public static final synthetic void j(com.yunke.tts.ExoPlayerAudioPlayer p0)
    {
        p0.r();
        return;
    }

    public static final synthetic void k(com.yunke.tts.ExoPlayerAudioPlayer p0, byte[] p1)
    {
        p0.s(p1);
        return;
    }

    public static final synthetic void l(com.yunke.tts.ExoPlayerAudioPlayer p0, byte[] p1, String p2, j4.l p3)
    {
        p0.t(p1, p2, p3);
        return;
    }

    public static final synthetic void m(com.yunke.tts.ExoPlayerAudioPlayer p0, long p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void n(com.yunke.tts.ExoPlayerAudioPlayer p0, com.yunke.tts.ITTSAudioPlayer$PlayerState p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void o(com.yunke.tts.ExoPlayerAudioPlayer p0, j4.l p1)
    {
        p0.i = p1;
        return;
    }

    public Object a(long p13, kotlin.coroutines.c p15)
    {
        com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$1 v0_2;
        if (!(p15 instanceof com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$1)) {
            v0_2 = new com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$1(this, p15);
        } else {
            v0_2 = ((com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$1) p15);
            Object v1_2 = ((com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$1) p15).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.tts.ITTSAudioPlayer$PlayerState v14_2;
        kotlin.l v12_5;
        int v2_3;
        com.yunke.tts.ITTSAudioPlayer$PlayerState v14_1;
        String v13_5;
        int v15_4;
        String v13_6;
        kotlin.l v9_1;
        int v2_2;
        int v15_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v15_2);
            if (this.d == com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING) {
                v15_4 = this.g;
                v13_5 = kotlin.ranges.a.d(((int) (p13 / 20)), 1);
                v14_1 = (v15_4 / ((float) v13_5));
                if (1 > v13_5) {
                    String v13_7 = kotlinx.coroutines.x0.c();
                    com.yunke.tts.ITTSAudioPlayer$PlayerState v14_4 = new com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$3(this, 0);
                    v0_2.L$0 = this;
                    v0_2.label = 3;
                    if (kotlinx.coroutines.g.e(v13_7, v14_4, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    v2_2 = 1;
                    kotlin.l v9_6 = kotlin.ranges.a.c((v15_4 - (((float) v2_2) * v14_1)), 0);
                    kotlinx.coroutines.a2 v10_1 = kotlinx.coroutines.x0.c();
                    com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$2 v11_1 = new com.yunke.tts.ExoPlayerAudioPlayer$pauseWithFadeOut$2(this, v9_6, 0);
                    v0_2.L$0 = this;
                    v0_2.F$0 = v15_4;
                    v0_2.I$0 = v13_5;
                    v0_2.F$1 = v14_1;
                    v0_2.I$1 = v2_2;
                    v0_2.label = 1;
                    if (kotlinx.coroutines.g.e(v10_1, v11_1, v0_2) != v1_1) {
                        v14_2 = v13_5;
                        v13_6 = v14_1;
                        v9_1 = this;
                        v12_5 = v2_2;
                        v2_3 = v15_4;
                        v0_2.L$0 = v9_1;
                        v0_2.F$0 = v2_3;
                        v0_2.I$0 = v14_2;
                        v0_2.F$1 = v13_6;
                        v0_2.I$1 = v12_5;
                        v0_2.label = 2;
                        if (v9_1.p(20, v0_2) == v1_1) {
                            return v1_1;
                        } else {
                            v14_1 = v13_6;
                            v13_5 = v14_2;
                            v15_4 = v2_3;
                            if (v12_5 == v13_5) {
                                this = v9_1;
                            } else {
                                v2_2 = (v12_5 + 1);
                                this = v9_1;
                            }
                        }
                    }
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v2_0 == 1) {
                v12_5 = v0_2.I$1;
                v13_6 = v0_2.F$1;
                v14_2 = v0_2.I$0;
                v2_3 = v0_2.F$0;
                v9_1 = ((com.yunke.tts.ExoPlayerAudioPlayer) v0_2.L$0);
                kotlin.e.b(v15_2);
            } else {
                if (v2_0 == 2) {
                    v12_5 = v0_2.I$1;
                    v13_6 = v0_2.F$1;
                    v14_2 = v0_2.I$0;
                    v2_3 = v0_2.F$0;
                    v9_1 = ((com.yunke.tts.ExoPlayerAudioPlayer) v0_2.L$0);
                    kotlin.e.b(v15_2);
                } else {
                    if (v2_0 != 3) {
                        kotlin.l v12_1 = new IllegalStateException;
                        v12_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v12_1;
                    } else {
                        this = ((com.yunke.tts.ExoPlayerAudioPlayer) v0_2.L$0);
                        kotlin.e.b(v15_2);
                    }
                }
            }
        }
        this.d = com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED;
        return kotlin.l.a;
    }

    public Object b(long p18, kotlin.coroutines.c p20)
    {
        com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$1 v2_1;
        if (!(p20 instanceof com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$1)) {
            v2_1 = new com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$1(this, p20);
        } else {
            v2_1 = ((com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$1) p20);
            Object v3_2 = ((com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$1) p20).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$1) p20).label = (v3_2 - -2147483648);
            }
        }
        int v11_0;
        IllegalStateException v0_1;
        float v4_3;
        com.yunke.tts.ExoPlayerAudioPlayer v13_3;
        float v4_0;
        IllegalStateException v0_5;
        float v12;
        String v1_4 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.a.e();
        float v4_1 = v2_1.label;
        int v11_1 = 1;
        if (v4_1 == 0) {
            kotlin.e.b(v1_4);
            if (this.d == com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED) {
                v12 = this.g;
                v4_3 = kotlin.ranges.a.d(((int) (p18 / 20)), 1);
                String v1_8 = (v12 / ((float) v4_3));
                com.yunke.tts.ExoPlayerAudioPlayer v13_1 = kotlinx.coroutines.x0.c();
                kotlinx.coroutines.a2 v14_1 = new com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$2(this, 0);
                v2_1.L$0 = this;
                v2_1.F$0 = v12;
                v2_1.I$0 = v4_3;
                v2_1.F$1 = v1_8;
                v2_1.label = 1;
                if (kotlinx.coroutines.g.e(v13_1, v14_1, v2_1) != v3_1) {
                    v13_3 = this;
                    v0_5 = v1_8;
                    v13_3.d = com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING;
                    if (1 > v4_3) {
                        IllegalStateException v0_7 = kotlinx.coroutines.x0.c();
                        String v1_11 = new com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$4(v13_3, v12, 0);
                        v2_1.L$0 = 0;
                        v2_1.label = 4;
                        if (kotlinx.coroutines.g.e(v0_7, v1_11, v2_1) == v3_1) {
                            return v3_1;
                        }
                    } else {
                        String v1_14 = kotlin.ranges.a.g((((float) v11_1) * v0_5), v12);
                        kotlinx.coroutines.a2 v14_2 = kotlinx.coroutines.x0.c();
                        com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$3 v15_0 = new com.yunke.tts.ExoPlayerAudioPlayer$resumeWithFadeIn$3(v13_3, v1_14, 0);
                        v2_1.L$0 = v13_3;
                        v2_1.F$0 = v12;
                        v2_1.I$0 = v4_3;
                        v2_1.F$1 = v0_5;
                        v2_1.I$1 = v11_1;
                        v2_1.label = 2;
                        if (kotlinx.coroutines.g.e(v14_2, v15_0, v2_1) != v3_1) {
                            v4_0 = v0_5;
                            v0_1 = v11_1;
                            v11_0 = v4_3;
                            v2_1.L$0 = v13_3;
                            v2_1.F$0 = v12;
                            v2_1.I$0 = v11_0;
                            v2_1.F$1 = v4_0;
                            v2_1.I$1 = v0_1;
                            v2_1.label = 3;
                            if (v13_3.p(20, v2_1) == v3_1) {
                                return v3_1;
                            } else {
                                if (v0_1 == v11_0) {
                                } else {
                                    v11_1 = (v0_1 + 1);
                                    v0_5 = v4_0;
                                    v4_3 = v11_0;
                                }
                            }
                        }
                    }
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v4_1 == 1) {
                v0_5 = v2_1.F$1;
                v4_3 = v2_1.I$0;
                v12 = v2_1.F$0;
                v13_3 = ((com.yunke.tts.ExoPlayerAudioPlayer) v2_1.L$0);
                kotlin.e.b(v1_4);
            } else {
                if (v4_1 == 2) {
                    v0_1 = v2_1.I$1;
                    v4_0 = v2_1.F$1;
                    v11_0 = v2_1.I$0;
                    v12 = v2_1.F$0;
                    v13_3 = ((com.yunke.tts.ExoPlayerAudioPlayer) v2_1.L$0);
                    kotlin.e.b(v1_4);
                } else {
                    if (v4_1 == 3) {
                        v0_1 = v2_1.I$1;
                        v4_0 = v2_1.F$1;
                        v11_0 = v2_1.I$0;
                        v12 = v2_1.F$0;
                        v13_3 = ((com.yunke.tts.ExoPlayerAudioPlayer) v2_1.L$0);
                        kotlin.e.b(v1_4);
                    } else {
                        if (v4_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.e.b(v1_4);
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public Object c(byte[] p4, String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.c(), new com.yunke.tts.ExoPlayerAudioPlayer$playAndAwait$2(this, p4, p5, 0), p6);
    }

    public void d()
    {
        if (this.d == com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED) {
            com.yunke.tts.ITTSAudioPlayer$PlayerState v0_1 = this.c;
            if (v0_1 != null) {
                v0_1.play();
            }
            this.d = com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING;
        }
        return;
    }

    public long getCurrentPosition()
    {
        androidx.media3.exoplayer.ExoPlayer v2_1 = this.c;
        if (v2_1 == null) {
            return 0;
        } else {
            return v2_1.getCurrentPosition();
        }
    }

    public Object p(long p3, kotlin.coroutines.c p5)
    {
        if (p3 <= 0) {
            return kotlin.l.a;
        } else {
            kotlin.l v2_3 = kotlinx.coroutines.DelayKt.b(p3, p5);
            if (v2_3 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v2_3;
            }
        }
    }

    public final Object q(kotlin.coroutines.c p4)
    {
        if (this.c != null) {
            return kotlin.l.a;
        } else {
            kotlin.l v3_1 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.c(), new com.yunke.tts.ExoPlayerAudioPlayer$ensureExoPlayerInitialized$2(this, 0), p4);
            if (v3_1 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v3_1;
            }
        }
    }

    public final void r()
    {
        try {
            if (this.c == null) {
                androidx.media3.exoplayer.ExoPlayer v0_4 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.a);
                float v1_8 = this.b;
                if (v1_8 != 0) {
                    v0_4.setRenderersFactory(new com.yunke.tts.ExoPlayerAudioPlayer$TTSCustomRenderersFactory(this.a, v1_8));
                }
                androidx.media3.exoplayer.ExoPlayer v0_3 = v0_4.setAudioAttributes(new androidx.media3.common.AudioAttributes$Builder().setContentType(1).setUsage(1).build(), 0).build();
                v0_3.addListener(this.j);
                v0_3.setVolume(this.g);
                this.c = v0_3;
            }
        } catch (Exception) {
        }
        return;
    }

    public void release()
    {
        com.yunke.tts.ITTSAudioPlayer$PlayerState v0_0 = this.e;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.e = 0;
        com.yunke.tts.ITTSAudioPlayer$PlayerState v0_2 = this.c;
        if (v0_2 != null) {
            v0_2.removeListener(this.j);
            v0_2.stop();
            v0_2.release();
        }
        this.c = 0;
        this.d = com.yunke.tts.ITTSAudioPlayer$PlayerState.IDLE;
        this.f = 0;
        this.h = 0;
        this.i = 0;
        return;
    }

    public final void s(byte[] p4)
    {
        Boolean v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.stop();
            v0_0.setVolume(this.g);
            int v3_8 = new com.yunke.tts.ExoPlayerAudioPlayer$b;
            v3_8(p4);
            int v4_5 = new androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory(v3_8);
            int v3_1 = java.util.UUID.randomUUID();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("memory://audio_");
            v1_1.append(v3_1);
            int v3_5 = v4_5.createMediaSource(androidx.media3.common.MediaItem.fromUri(android.net.Uri.parse(v1_1.toString())));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "createMediaSource(...)");
            v0_0.setMediaSource(v3_5);
            v0_0.prepare();
            v0_0.setPlayWhenReady(1);
            return;
        } else {
            int v4_2 = this.i;
            if (v4_2 != 0) {
                v4_2.invoke(Boolean.FALSE);
            }
            this.i = 0;
            return;
        }
    }

    public void setVolume(float p3)
    {
        float v3_1 = kotlin.ranges.a.k(p3, 0, 1065353216);
        this.g = v3_1;
        androidx.media3.exoplayer.ExoPlayer v2_1 = this.c;
        if (v2_1 != null) {
            v2_1.setVolume(v3_1);
            return;
        } else {
            return;
        }
    }

    public void stop()
    {
        j4.l v0_0 = this.d;
        if ((v0_0 != com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING) && (v0_0 != com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED)) {
            return;
        } else {
            j4.l v0_4 = this.e;
            if (v0_4 != null) {
                kotlinx.coroutines.u1$a.b(v0_4, 0, 1, 0);
            }
            this.e = 0;
            j4.l v0_1 = this.c;
            if (v0_1 != null) {
                v0_1.stop();
            }
            this.d = com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED;
            j4.l v0_3 = this.i;
            if (v0_3 != null) {
                v0_3.invoke(Boolean.FALSE);
            }
            this.i = 0;
            return;
        }
    }

    public final void t(byte[] p7, String p8, j4.l p9)
    {
        if (p7.length != 0) {
            int v8_4 = p8.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "toLowerCase(...)");
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_4, "pcm")) {
                this.d = com.yunke.tts.ITTSAudioPlayer$PlayerState.PREPARING;
                this.h = p7;
                this.i = p9;
                this.e = kotlinx.coroutines.g.b(kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.c()), 0, 0, new com.yunke.tts.ExoPlayerAudioPlayer$playWithResult$1(this, p7, p9, 0), 3, 0);
                return;
            } else {
                if (p9 != null) {
                    p9.invoke(Boolean.FALSE);
                }
            }
        } else {
            if (p9 != null) {
                p9.invoke(Boolean.FALSE);
                return;
            }
        }
        return;
    }
}
