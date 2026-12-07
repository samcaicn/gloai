package com.yunke.tts;
public final class TTSAudioPlayer implements com.yunke.tts.ITTSAudioPlayer {
    public static final com.yunke.tts.TTSAudioPlayer$Companion Companion;
    public final int a;
    public final int b;
    public final com.yunke.tts.ITTSAudioPlayer$a c;
    public android.media.AudioTrack d;
    public com.yunke.tts.ITTSAudioPlayer$PlayerState e;
    public kotlinx.coroutines.u1 f;
    public long g;
    public long h;
    public float i;
    public volatile boolean j;

    static TTSAudioPlayer()
    {
        com.yunke.tts.TTSAudioPlayer.Companion = new com.yunke.tts.TTSAudioPlayer$Companion(0);
        return;
    }

    public TTSAudioPlayer()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TTSAudioPlayer(int p1, int p2, com.yunke.tts.ITTSAudioPlayer$a p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.IDLE;
        this.i = 1065353216;
        return;
    }

    public synthetic TTSAudioPlayer(int p1, int p2, com.yunke.tts.ITTSAudioPlayer$a p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 24000;
        }
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.tts.ITTSAudioPlayer$b e(com.yunke.tts.TTSAudioPlayer p0)
    {
        p0.getClass();
        return 0;
    }

    public static final synthetic Object f(com.yunke.tts.TTSAudioPlayer p0, byte[] p1, j4.a p2, kotlin.coroutines.c p3)
    {
        return p0.j(p1, p2, p3);
    }

    public static final synthetic Object g(com.yunke.tts.TTSAudioPlayer p0, byte[] p1, j4.a p2, kotlin.coroutines.c p3)
    {
        return p0.k(p1, p2, p3);
    }

    public static final synthetic void h(com.yunke.tts.TTSAudioPlayer p0, com.yunke.tts.ITTSAudioPlayer$PlayerState p1)
    {
        p0.e = p1;
        return;
    }

    public Object a(long p9, kotlin.coroutines.c p11)
    {
        com.yunke.tts.TTSAudioPlayer$pauseWithFadeOut$1 v0_2;
        if (!(p11 instanceof com.yunke.tts.TTSAudioPlayer$pauseWithFadeOut$1)) {
            v0_2 = new com.yunke.tts.TTSAudioPlayer$pauseWithFadeOut$1(this, p11);
        } else {
            v0_2 = ((com.yunke.tts.TTSAudioPlayer$pauseWithFadeOut$1) p11);
            Object v1_2 = ((com.yunke.tts.TTSAudioPlayer$pauseWithFadeOut$1) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSAudioPlayer$pauseWithFadeOut$1) p11).label = (v1_2 - -2147483648);
            }
        }
        int v11_4;
        com.yunke.tts.ITTSAudioPlayer$PlayerState v9_4;
        float v2_2;
        float v10_1;
        kotlin.l v8_1;
        int v11_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        float v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v11_1);
            if (this.e == com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING) {
                int v11_3 = this.i;
                com.yunke.tts.ITTSAudioPlayer$PlayerState v9_3 = kotlin.ranges.a.d(((int) (p9 / 20)), 1);
                v10_1 = (v11_3 / ((float) v9_3));
                if (1 > v9_3) {
                    this.j = 1;
                    com.yunke.tts.ITTSAudioPlayer$PlayerState v9_7 = this.d;
                    if (v9_7 != null) {
                        v9_7.pause();
                    }
                    this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED;
                    return kotlin.l.a;
                } else {
                    v2_2 = v11_3;
                    v11_4 = v9_3;
                    v9_4 = this;
                    v8_1 = 1;
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v8_3 = new IllegalStateException;
                v8_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_3;
            } else {
                v8_1 = v0_2.I$1;
                com.yunke.tts.ITTSAudioPlayer$PlayerState v9_6 = v0_2.F$1;
                float v10_2 = v0_2.I$0;
                v2_2 = v0_2.F$0;
                int v6_1 = ((com.yunke.tts.TTSAudioPlayer) v0_2.L$0);
                kotlin.e.b(v11_1);
                v11_4 = v10_2;
                v10_1 = v9_6;
                v9_4 = v6_1;
                if (v8_1 == v11_4) {
                    this = v9_4;
                } else {
                    v8_1++;
                }
            }
        }
        float vtmp3 = kotlin.ranges.a.c((v2_2 - (((float) v8_1) * v10_1)), 0);
        try {
            android.media.AudioTrack v7_1 = v9_4.d;
        } catch (Exception) {
            v0_2.L$0 = v9_4;
            v0_2.F$0 = v2_2;
            v0_2.I$0 = v11_4;
            v0_2.F$1 = v10_1;
            v0_2.I$1 = v8_1;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.b(20, v0_2) != v1_1) {
            } else {
                return v1_1;
            }
        }
        if (v7_1 == null) {
        } else {
            d4.a.c(v7_1.setVolume(vtmp3));
        }
    }

    public Object b(long p9, kotlin.coroutines.c p11)
    {
        com.yunke.tts.TTSAudioPlayer$resumeWithFadeIn$1 v0_2;
        if (!(p11 instanceof com.yunke.tts.TTSAudioPlayer$resumeWithFadeIn$1)) {
            v0_2 = new com.yunke.tts.TTSAudioPlayer$resumeWithFadeIn$1(this, p11);
        } else {
            v0_2 = ((com.yunke.tts.TTSAudioPlayer$resumeWithFadeIn$1) p11);
            Object v1_2 = ((com.yunke.tts.TTSAudioPlayer$resumeWithFadeIn$1) p11).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSAudioPlayer$resumeWithFadeIn$1) p11).label = (v1_2 - -2147483648);
            }
        }
        float v10_1;
        int v11_3;
        int v8_1;
        int v11_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        android.media.AudioTrack v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v11_1);
            if (this.e == com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED) {
                v11_3 = this.i;
                int v9_3 = kotlin.ranges.a.d(((int) (p9 / 20)), 1);
                v10_1 = (v11_3 / ((float) v9_3));
                try {
                    android.media.AudioTrack v2_2 = this.d;
                } catch (Exception) {
                    this.j = 0;
                    android.media.AudioTrack v2_5 = this.d;
                    if (v2_5 != null) {
                        v2_5.play();
                    }
                    this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING;
                    if (1 > v9_3) {
                        try {
                            int v8_4 = this.d;
                        } catch (Exception) {
                            return kotlin.l.a;
                        }
                        if (v8_4 == 0) {
                            return kotlin.l.a;
                        } else {
                            d4.a.c(v8_4.setVolume(v11_3));
                            return kotlin.l.a;
                        }
                    } else {
                        android.media.AudioTrack v2_7 = v11_3;
                        int v11_4 = v9_3;
                        int v9_4 = this;
                        v8_1 = 1;
                    }
                }
                if (v2_2 == null) {
                } else {
                    d4.a.c(v2_2.setVolume(0));
                }
            } else {
                return kotlin.l.a;
            }
        } else {
            if (v2_0 != 1) {
                int v8_3 = new IllegalStateException;
                v8_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_3;
            } else {
                v8_1 = v0_2.I$1;
                int v9_6 = v0_2.F$1;
                float v10_2 = v0_2.I$0;
                v2_7 = v0_2.F$0;
                int v6_2 = ((com.yunke.tts.TTSAudioPlayer) v0_2.L$0);
                kotlin.e.b(v11_1);
                v11_4 = v10_2;
                v10_1 = v9_6;
                v9_4 = v6_2;
                if (v8_1 == v11_4) {
                    this = v9_4;
                    v11_3 = v2_7;
                } else {
                    v8_1++;
                }
            }
        }
        int v6_5 = kotlin.ranges.a.g((((float) v8_1) * v10_1), v2_7);
        try {
            android.media.AudioTrack v7 = v9_4.d;
        } catch (Exception) {
            v0_2.L$0 = v9_4;
            v0_2.F$0 = v2_7;
            v0_2.I$0 = v11_4;
            v0_2.F$1 = v10_1;
            v0_2.I$1 = v8_1;
            v0_2.label = 1;
            if (kotlinx.coroutines.DelayKt.b(20, v0_2) != v1_1) {
            } else {
                return v1_1;
            }
        }
        if (v7 == null) {
        } else {
            d4.a.c(v7.setVolume(v6_5));
        }
    }

    public Object c(byte[] p4, String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.c(), new com.yunke.tts.TTSAudioPlayer$playAndAwait$2(this, p4, p5, 0), p6);
    }

    public void d()
    {
        if (this.e == com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED) {
            this.j = 0;
            com.yunke.tts.ITTSAudioPlayer$PlayerState v0_2 = this.d;
            if (v0_2 != null) {
                v0_2.play();
            }
            this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING;
        }
        return;
    }

    public long getCurrentPosition()
    {
        return this.g;
    }

    public void i(byte[] p9, String p10, j4.a p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "audioData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "format");
        if (p9.length != 0) {
            this.release();
            this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.PREPARING;
            this.j = 0;
            this.f = kotlinx.coroutines.g.b(kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.b()), 0, 0, new com.yunke.tts.TTSAudioPlayer$play$1(p10, this, p9, p11, 0), 3, 0);
            return;
        } else {
            if (p11 != null) {
                p11.invoke();
            }
            return;
        }
    }

    public final Object j(byte[] p26, j4.a p27, kotlin.coroutines.c p28)
    {
        int v3_1;
        Object v0_0 = this;
        if (!(p28 instanceof com.yunke.tts.TTSAudioPlayer$playMp3Audio$1)) {
            v3_1 = new com.yunke.tts.TTSAudioPlayer$playMp3Audio$1(this, p28);
        } else {
            v3_1 = ((com.yunke.tts.TTSAudioPlayer$playMp3Audio$1) p28);
            java.nio.ByteBuffer v4_4 = ((com.yunke.tts.TTSAudioPlayer$playMp3Audio$1) p28).label;
            if ((v4_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSAudioPlayer$playMp3Audio$1) p28).label = (v4_4 - -2147483648);
            }
        }
        boolean v28_1;
        int v12_8;
        j4.a v9_7;
        android.media.AudioTrack v6_4;
        int v14_6;
        int v8_1;
        android.media.AudioTrack v2_18;
        com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_20;
        int v3_3;
        int v5_6;
        j4.a v9_3;
        com.yunke.tts.TTSAudioPlayer v19_0;
        int v5_4;
        int v1_8;
        android.media.AudioTrack v6_7;
        j4.a v11_19;
        com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_17;
        int v3_2;
        int v1_5;
        com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_27;
        j4.a v9_1;
        android.media.AudioTrack v6_1;
        j4.a v11_11;
        int v5_1;
        int v12_10;
        java.nio.ByteBuffer v4_2;
        int v1_7;
        android.media.AudioTrack v13_3;
        Object v0_7;
        int v7_1;
        int v12_11;
        android.media.AudioTrack v2_4 = v3_1.result;
        java.nio.ByteBuffer v4_1 = kotlin.coroutines.intrinsics.a.e();
        int v5_2 = v3_1.label;
        com.yunke.tts.TTSAudioPlayer v15_0 = 2;
        try {
            if (v5_2 == 0) {
                v28_1 = 4;
                kotlin.e.b(v2_4);
                if (p26.length > 2) {
                    android.media.AudioTrack v2_20 = p26[0];
                    if ((((v2_20 & 255) != 255) || ((p26[1] & 224) != 224)) && (((v2_20 & 255) != 73) || (((p26[1] & 255) != 68) || ((p26[2] & 255) != 51)))) {
                        throw new IllegalArgumentException("Invalid MP3 data");
                    }
                }
                v8_1 = new android.media.MediaExtractor();
                v7_1 = new com.yunke.tts.TTSAudioPlayer$a(p26);
                try {
                    v8_1.setDataSource(v7_1);
                    android.media.AudioTrack v2_26 = v8_1.getTrackCount();
                    int v5_3 = 0;
                } catch (Object v0_20) {
                    Object v0_22 = v0_20.getMessage();
                    android.media.AudioTrack v2_28 = new StringBuilder();
                    v2_28.append("Failed to parse MP3 data: ");
                    v2_28.append(v0_22);
                    throw new java.io.IOException(v2_28.toString());
                }
                while (v5_3 < v2_26) {
                    j4.a v9_18 = v8_1.getTrackFormat(v5_3);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_18, "getTrackFormat(...)");
                    com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_29 = v9_18.getString("mime");
                    if ((v10_29 == null) || (!kotlin.text.t.F(v10_29, "audio/", 0, 2, 0))) {
                        v5_3++;
                    }
                    if ((v5_3 < 0) || (v9_18 == null)) {
                        throw new java.io.IOException("No audio track found in MP3 data");
                    } else {
                        v8_1.selectTrack(v5_3);
                        android.media.AudioTrack v2_0 = v9_18.getString("mime");
                        if (v2_0 == null) {
                            v2_0 = "audio/mpeg";
                        }
                        com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_3;
                        v5_1 = v9_18.getInteger("sample-rate");
                        v6_1 = v9_18.getInteger("channel-count");
                        if (!v9_18.containsKey("durationUs")) {
                            v10_3 = ((((long) p26.length) * 1000) / ((long) 16384));
                        } else {
                            v10_3 = (v9_18.getLong("durationUs") / ((long) 1000));
                        }
                        android.media.AudioTrack v2_3;
                        this.h = v10_3;
                        int v1_4 = android.media.MediaCodec.createDecoderByType(v2_0);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "createDecoderByType(...)");
                        v1_4.configure(v9_18, 0, 0, 0);
                        v1_4.start();
                        if (v6_1 != 1) {
                            v2_3 = 12;
                        } else {
                            v2_3 = 4;
                        }
                        j4.a v9_0 = android.media.AudioTrack.getMinBufferSize(v5_1, v2_3, 2);
                        com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_5 = this.c;
                        if (v10_5 != null) {
                            v10_5.b(v5_1, v6_1);
                        }
                        android.media.AudioTrack v2_11 = new android.media.AudioTrack$Builder().setAudioAttributes(new android.media.AudioAttributes$Builder().setContentType(1).setUsage(1).build()).setAudioFormat(new android.media.AudioFormat$Builder().setSampleRate(v5_1).setChannelMask(v2_3).setEncoding(2).build()).setBufferSizeInBytes((v9_0 * 2)).setTransferMode(1).build();
                        this.d = v2_11;
                        if (v2_11 != null) {
                            d4.a.c(v2_11.setVolume(this.i));
                        }
                        android.media.AudioTrack v2_13 = this.d;
                        if (v2_13 != null) {
                            v2_13.play();
                        }
                        this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING;
                        android.media.AudioTrack v2_15 = kotlinx.coroutines.x0.c();
                        com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_12 = new com.yunke.tts.TTSAudioPlayer$playMp3Audio$2(this, 0);
                        v3_1.L$0 = this;
                        v3_1.L$1 = p27;
                        v3_1.L$2 = v8_1;
                        v3_1.L$3 = v7_1;
                        v3_1.L$4 = v1_4;
                        v3_1.I$0 = v5_1;
                        v3_1.I$1 = v6_1;
                        v3_1.I$2 = v9_0;
                        v3_1.label = 1;
                        if (kotlinx.coroutines.g.e(v2_15, v10_12, v3_1) != v4_1) {
                            v2_18 = v1_4;
                            v1_5 = v9_0;
                            v9_1 = p27;
                            v11_11 = new android.media.MediaCodec$BufferInfo();
                            v12_8 = 0;
                            v10_17 = v9_1;
                            v9_3 = v6_1;
                            v6_4 = v5_1;
                            v5_4 = v3_1;
                            v3_2 = 0;
                            if (v3_2 != 0) {
                                v3_1 = v5_4;
                                v0_7 = (((((long) (v1_5 * 2)) * 1000) / ((long) ((v6_4 * v9_3) * 2))) + ((long) 500));
                                v14_6 = System.currentTimeMillis();
                                v12_11 = v0_0;
                                v11_19 = v10_17;
                                kotlinx.coroutines.w1.i(v3_1.getContext());
                                if (!v12_11.j) {
                                    j4.a v9 = 50;
                                    android.media.AudioTrack v6_17 = v12_11.d;
                                    if (v6_17 != null) {
                                        if (v12_11.g < (v12_11.h - ((long) 100))) {
                                            if (v6_17.getPlayState() != 1) {
                                                if ((System.currentTimeMillis() - v14_6) <= v0_7) {
                                                    v3_1.L$0 = v12_11;
                                                    v3_1.L$1 = v11_19;
                                                    v3_1.L$2 = v8_1;
                                                    v3_1.L$3 = v7_1;
                                                    v3_1.L$4 = v2_18;
                                                    v3_1.L$5 = 0;
                                                    v3_1.J$0 = v14_6;
                                                    v3_1.J$1 = v0_7;
                                                    v10_27 = v28_1;
                                                    v3_1.label = v10_27;
                                                    if (kotlinx.coroutines.DelayKt.b(30, v3_1) == v4_1) {
                                                        return v4_1;
                                                    } else {
                                                        v28_1 = v10_27;
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                    Object v0_10 = v12_11.d;
                                    if (v0_10 != null) {
                                        v0_10.stop();
                                    }
                                    v12_11.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED;
                                    v12_11.g = 0;
                                    Object v0_13 = kotlinx.coroutines.x0.c();
                                    int v1_14 = new com.yunke.tts.TTSAudioPlayer$playMp3Audio$3(v12_11, v11_19, 0);
                                    v3_1.L$0 = v8_1;
                                    v3_1.L$1 = v7_1;
                                    v3_1.L$2 = v2_18;
                                    v3_1.L$3 = 0;
                                    v3_1.L$4 = 0;
                                    v3_1.L$5 = 0;
                                    v3_1.label = 5;
                                    if (kotlinx.coroutines.g.e(v0_13, v1_14, v3_1) != v4_1) {
                                        v1_8 = v2_18;
                                        v4_2 = v7_1;
                                        v3_3 = v8_1;
                                    }
                                } else {
                                    while (v12_11.j) {
                                        kotlinx.coroutines.w1.i(v3_1.getContext());
                                        v3_1.L$0 = v12_11;
                                        v3_1.L$1 = v11_19;
                                        v3_1.L$2 = v8_1;
                                        v3_1.L$3 = v7_1;
                                        v3_1.L$4 = v2_18;
                                        v3_1.L$5 = 0;
                                        v3_1.J$0 = v14_6;
                                        v3_1.J$1 = v0_7;
                                        v3_1.label = 3;
                                        if (kotlinx.coroutines.DelayKt.b(50, v3_1) == v4_1) {
                                            return v4_1;
                                        }
                                    }
                                }
                            } else {
                                kotlinx.coroutines.w1.i(v5_4.getContext());
                                android.media.AudioTrack v13_9 = v2_18;
                                v2_18 = v1_5;
                                v1_7 = v12_8;
                                v12_10 = v5_4;
                                v5_6 = v13_9;
                                v13_3 = v6_4;
                                v6_7 = v7_1;
                                v7_1 = v8_1;
                                v8_1 = v9_3;
                                v9_7 = v10_17;
                                v10_20 = v11_11;
                                try {
                                    if (!v0_0.j) {
                                        int v22;
                                        int v14_2;
                                        int v20_0;
                                        int v21_0;
                                        com.yunke.tts.TTSAudioPlayer v15_1;
                                        com.yunke.tts.TTSAudioPlayer v19_1 = v15_0;
                                        if (v1_7 != 0) {
                                            v21_0 = v6_7;
                                            v20_0 = v7_1;
                                            v22 = v8_1;
                                            v15_1 = v9_7;
                                            v14_2 = v10_20;
                                        } else {
                                            j4.a v11_14 = v6_7;
                                            android.media.AudioTrack v6_8 = v5_6.dequeueInputBuffer(10000);
                                            if (v6_8 >= null) {
                                                int v14_3 = v5_6.getInputBuffer(v6_8);
                                                if (v14_3 != 0) {
                                                    int v14_4 = v7_1.readSampleData(v14_3, 0);
                                                    if (v14_4 >= 0) {
                                                        v20_0 = v7_1;
                                                        v22 = v8_1;
                                                        v15_1 = v9_7;
                                                        v21_0 = v11_14;
                                                        v14_2 = v10_20;
                                                        v5_6.queueInputBuffer(v6_8, 0, v14_4, v20_0.getSampleTime(), 0);
                                                        v20_0.advance();
                                                        android.media.AudioTrack v6_11 = v5_6.dequeueOutputBuffer(v14_2, 10000);
                                                        if (v6_11 < null) {
                                                            v12_8 = v1_7;
                                                            v1_5 = v2_18;
                                                            v2_18 = v5_6;
                                                            v5_4 = v12_10;
                                                            v6_4 = v13_3;
                                                            v11_11 = v14_2;
                                                            v8_1 = v20_0;
                                                            v7_1 = v21_0;
                                                            v9_3 = v22;
                                                        } else {
                                                            int v7_7 = v5_6.getOutputBuffer(v6_11);
                                                            if (v7_7 == 0) {
                                                            } else {
                                                                int v8_7 = v14_2.size;
                                                                if (v8_7 <= 0) {
                                                                } else {
                                                                    j4.a v9_10 = new byte[v8_7];
                                                                    v7_7.get(v9_10);
                                                                    v7_7.clear();
                                                                    int v7_8 = v0_0.d;
                                                                    if (v7_8 != 0) {
                                                                        d4.a.c(v7_8.write(v9_10, 0, v8_7));
                                                                    }
                                                                    int v7_10 = v0_0.c;
                                                                    if (v7_10 != 0) {
                                                                        v7_10.a(v9_10);
                                                                    }
                                                                    v0_0.g = (v14_2.presentationTimeUs / ((long) 1000));
                                                                }
                                                            }
                                                            v5_6.releaseOutputBuffer(v6_11, 0);
                                                            if ((v14_2.flags & 4) == 0) {
                                                            } else {
                                                                v12_8 = v1_7;
                                                                v1_5 = v2_18;
                                                                v2_18 = v5_6;
                                                                v5_4 = v12_10;
                                                                v6_4 = v13_3;
                                                                v11_11 = v14_2;
                                                                v8_1 = v20_0;
                                                                v7_1 = v21_0;
                                                                v9_3 = v22;
                                                                v3_2 = 1;
                                                            }
                                                        }
                                                        v10_17 = v15_1;
                                                        v15_0 = v19_1;
                                                    } else {
                                                        v15_1 = v9_7;
                                                        v22 = v8_1;
                                                        v21_0 = v11_14;
                                                        int v1_10 = v10_20;
                                                        v20_0 = v7_1;
                                                        v5_6.queueInputBuffer(v6_8, 0, 0, 0, 4);
                                                        v14_2 = v1_10;
                                                        v1_7 = 1;
                                                    }
                                                }
                                            }
                                            v20_0 = v7_1;
                                            v22 = v8_1;
                                            v15_1 = v9_7;
                                            v14_2 = v10_20;
                                            v21_0 = v11_14;
                                        }
                                    } else {
                                        try {
                                            kotlinx.coroutines.w1.i(v12_10.getContext());
                                            v12_10.L$0 = v0_0;
                                            v12_10.L$1 = v9_7;
                                            v12_10.L$2 = v7_1;
                                            v12_10.L$3 = v6_7;
                                            v12_10.L$4 = v5_6;
                                            v12_10.L$5 = v10_20;
                                            v12_10.I$0 = v13_3;
                                            v12_10.I$1 = v8_1;
                                            v12_10.I$2 = v2_18;
                                            v12_10.I$3 = v1_7;
                                            v12_10.I$4 = v3_2;
                                            v12_10.label = v15_0;
                                            v19_0 = v15_0;
                                        } catch (Object v0_3) {
                                            v1_8 = v5_6;
                                            v4_2 = v6_7;
                                            v3_3 = v7_1;
                                            v1_8.stop();
                                            v1_8.release();
                                            v3_3.release();
                                            v4_2.close();
                                            throw v0_3;
                                        }
                                        if (kotlinx.coroutines.DelayKt.b(50, v12_10) == v4_1) {
                                        } else {
                                            do {
                                                v15_0 = v19_0;
                                            } while(kotlinx.coroutines.DelayKt.b(50, v12_10) == v4_1);
                                        }
                                        v1_8.stop();
                                        v1_8.release();
                                        v3_3.release();
                                        v4_2.close();
                                        return kotlin.l.a;
                                    }
                                    v1_8 = v5_6;
                                    v3_3 = v20_0;
                                    v4_2 = v21_0;
                                } catch (Object v0_3) {
                                    v21_0 = v6_7;
                                    v20_0 = v7_1;
                                }
                                return v4_1;
                            }
                        }
                    }
                }
                v5_3 = -1;
                v9_18 = 0;
            } else {
                if (v5_2 == 1) {
                    v28_1 = 4;
                    Object v0_1 = v3_1.I$2;
                    int v1_6 = v3_1.I$1;
                    v5_1 = v3_1.I$0;
                    android.media.AudioTrack v6_3 = ((android.media.MediaCodec) v3_1.L$4);
                    v7_1 = ((com.yunke.tts.TTSAudioPlayer$a) v3_1.L$3);
                    v8_1 = ((android.media.MediaExtractor) v3_1.L$2);
                    v9_1 = ((j4.a) v3_1.L$1);
                    com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_14 = ((com.yunke.tts.TTSAudioPlayer) v3_1.L$0);
                    kotlin.e.b(v2_4);
                    v2_18 = v6_3;
                    v6_1 = v1_6;
                    v1_5 = v0_1;
                    v0_0 = v10_14;
                } else {
                    if (v5_2 == 2) {
                        v28_1 = 4;
                        Object v0_2 = v3_1.I$4;
                        v1_7 = v3_1.I$3;
                        int v5_5 = v3_1.I$2;
                        j4.a v11_12 = v3_1.I$1;
                        int v12_9 = v3_1.I$0;
                        android.media.AudioTrack v13_2 = ((android.media.MediaCodec$BufferInfo) v3_1.L$5);
                        android.media.AudioTrack v6_6 = ((android.media.MediaCodec) v3_1.L$4);
                        int v7_3 = ((com.yunke.tts.TTSAudioPlayer$a) v3_1.L$3);
                        j4.a v9_6 = ((android.media.MediaExtractor) v3_1.L$2);
                        com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_19 = ((j4.a) v3_1.L$1);
                        int v8_3 = ((com.yunke.tts.TTSAudioPlayer) v3_1.L$0);
                        try {
                            kotlin.e.b(v2_4);
                            v2_18 = v5_5;
                            v5_6 = v6_6;
                            v6_7 = v7_3;
                            v7_1 = v9_6;
                            v9_7 = v10_19;
                            v10_20 = v13_2;
                            v19_0 = 2;
                            v13_3 = v12_9;
                            v12_10 = v3_1;
                            v3_2 = v0_2;
                            v0_0 = v8_3;
                            v8_1 = v11_12;
                        } catch (Object v0_3) {
                            v1_8 = v6_7;
                            v4_2 = v7_1;
                            v3_3 = v9_7;
                        }
                    } else {
                        android.media.AudioTrack v13_11;
                        if (v5_2 == 3) {
                            v28_1 = 4;
                            v0_7 = v3_1.J$1;
                            com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_24 = v3_1.J$0;
                            int v5_13 = ((android.media.MediaCodec) v3_1.L$4);
                            int v12_13 = ((com.yunke.tts.TTSAudioPlayer$a) v3_1.L$3);
                            v13_11 = ((android.media.MediaExtractor) v3_1.L$2);
                            int v14_9 = ((j4.a) v3_1.L$1);
                            com.yunke.tts.TTSAudioPlayer v15_4 = ((com.yunke.tts.TTSAudioPlayer) v3_1.L$0);
                            try {
                                kotlin.e.b(v2_4);
                                v2_18 = v5_13;
                                v7_1 = v12_13;
                                v8_1 = v13_11;
                                v12_11 = v15_4;
                                v11_19 = v14_9;
                                v14_6 = v10_24;
                            } catch (Object v0_3) {
                                v1_8 = 3;
                                v4_2 = v12_11;
                            }
                        } else {
                            if (v5_2 == 4) {
                                v0_7 = v3_1.J$1;
                                v14_6 = v3_1.J$0;
                                int v5_17 = ((android.media.MediaCodec) v3_1.L$4);
                                com.yunke.tts.TTSAudioPlayer$playMp3Audio$2 v10_26 = ((com.yunke.tts.TTSAudioPlayer$a) v3_1.L$3);
                                v13_11 = ((android.media.MediaExtractor) v3_1.L$2);
                                v11_19 = ((j4.a) v3_1.L$1);
                                v12_11 = ((com.yunke.tts.TTSAudioPlayer) v3_1.L$0);
                                try {
                                    kotlin.e.b(v2_4);
                                    v2_18 = v5_17;
                                    v7_1 = v10_26;
                                    v8_1 = v13_11;
                                    v10_27 = 4;
                                } catch (Object v0_3) {
                                    v1_8 = v5_17;
                                    v4_2 = 4;
                                }
                            } else {
                                if (v5_2 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    v1_8 = ((android.media.MediaCodec) v3_1.L$2);
                                    v4_2 = ((com.yunke.tts.TTSAudioPlayer$a) v3_1.L$1);
                                    v3_3 = ((android.media.MediaExtractor) v3_1.L$0);
                                    try {
                                        kotlin.e.b(v2_4);
                                    } catch (Object v0_3) {
                                    }
                                }
                            }
                        }
                        v3_3 = v13_11;
                    }
                }
            }
        } catch (Object v0_3) {
            v1_8 = v2_18;
            v4_2 = v7_1;
            v3_3 = v8_1;
        }
        v1_8.stop();
        v1_8.release();
        v3_3.release();
        v4_2.close();
        return kotlin.l.a;
    }

    public final Object k(byte[] p20, j4.a p21, kotlin.coroutines.c p22)
    {
        int v3_1;
        Object v0_0 = this;
        com.yunke.tts.TTSAudioPlayer$playPcmAudio$3 v1_0 = p20;
        if (!(p22 instanceof com.yunke.tts.TTSAudioPlayer$playPcmAudio$1)) {
            v3_1 = new com.yunke.tts.TTSAudioPlayer$playPcmAudio$1(this, p22);
        } else {
            v3_1 = ((com.yunke.tts.TTSAudioPlayer$playPcmAudio$1) p22);
            Object v4_2 = ((com.yunke.tts.TTSAudioPlayer$playPcmAudio$1) p22).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSAudioPlayer$playPcmAudio$1) p22).label = (v4_2 - -2147483648);
            }
        }
        int v6_3;
        int v9_2;
        kotlin.l v8_1;
        long v10_5;
        long v10_2;
        kotlin.l v5_0;
        kotlin.l v5_5;
        Object v0_3;
        long v18_0;
        long v16;
        kotlin.l v5_2;
        long v15_2;
        kotlin.l v8_4;
        int v7_4;
        int v2_1;
        int v3_2;
        int v6_2;
        long v11_6;
        int v2_2 = v3_1.result;
        Object v4_1 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v5_4 = v3_1.label;
        long v15_0 = 2;
        if (v5_4 == null) {
            v16 = 1000;
            kotlin.e.b(v2_2);
            int v2_9 = this.c;
            if (v2_9 != 0) {
                v2_9.b(this.a, this.b);
            }
            int v2_18;
            if (this.b != 1) {
                v2_18 = 12;
            } else {
                v2_18 = 4;
            }
            kotlin.l v5_8 = android.media.AudioTrack.getMinBufferSize(this.a, v2_18, 2);
            v6_2 = ((this.a * this.b) * 2);
            this.h = ((((long) p20.length) * 1000) / ((long) v6_2));
            int v2_26 = new android.media.AudioTrack$Builder().setAudioAttributes(new android.media.AudioAttributes$Builder().setContentType(1).setUsage(1).build()).setAudioFormat(new android.media.AudioFormat$Builder().setSampleRate(this.a).setChannelMask(v2_18).setEncoding(2).build()).setBufferSizeInBytes((v5_8 * 2)).setTransferMode(1).build();
            this.d = v2_26;
            if (v2_26 != 0) {
                d4.a.c(v2_26.setVolume(this.i));
            }
            int v2_28 = this.d;
            if (v2_28 != 0) {
                v2_28.play();
            }
            this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING;
            int v2_30 = kotlinx.coroutines.x0.c();
            int v7_17 = new com.yunke.tts.TTSAudioPlayer$playPcmAudio$2(this, 0);
            v3_1.L$0 = this;
            v3_1.L$1 = p20;
            v3_1.L$2 = p21;
            v3_1.I$0 = v5_8;
            v3_1.I$1 = v6_2;
            v3_1.label = 1;
            if (kotlinx.coroutines.g.e(v2_30, v7_17, v3_1) != v4_1) {
                v2_1 = v5_8;
                v5_0 = p21;
                int v7_3;
                System.currentTimeMillis();
                int v7_2 = v0_0.d;
                if (v7_2 == 0) {
                    v7_3 = 0;
                } else {
                    v7_3 = v7_2.getPlaybackHeadPosition();
                }
                v10_2 = (v1_0.length / (v0_0.b * 2));
                v9_2 = 0;
                v8_1 = v7_3;
                v7_4 = v6_2;
                v6_3 = v5_0;
                v5_2 = v3_1;
                v3_2 = v2_1;
                if (v9_2 >= v1_0.length) {
                    v11_6 = System.currentTimeMillis();
                    v3_1 = v5_2;
                    v15_2 = v8_1;
                    v5_5 = v10_2;
                    v8_4 = v0_0;
                    v0_3 = (((((long) (v2_1 * 2)) * v16) / ((long) v7_4)) + ((long) 500));
                    v10_5 = v6_3;
                    do {
                        kotlinx.coroutines.w1.i(v3_1.getContext());
                        if (!v8_4.j) {
                            long v18_2;
                            int v6 = 50;
                            Object v13_4 = v8_4.d;
                            if (v13_4 != null) {
                                int v14_6 = (v13_4.getPlaybackHeadPosition() - v15_2);
                                v18_2 = v10_5;
                                v8_4.g = ((((long) v14_6) * v16) / ((long) v8_4.a));
                                if ((v14_6 < (v5_5 - 100)) && ((v13_4.getPlayState() != 1) && ((System.currentTimeMillis() - v11_6) <= v0_3))) {
                                    v10_5 = v18_2;
                                    v3_1.L$0 = v8_4;
                                    v3_1.L$1 = v10_5;
                                    v3_1.L$2 = 0;
                                    v3_1.I$0 = v15_2;
                                    v3_1.I$1 = v5_5;
                                    v3_1.J$0 = v11_6;
                                    v3_1.J$1 = v0_3;
                                    v3_1.label = 4;
                                }
                            } else {
                                v18_2 = v10_5;
                            }
                            Object v0_4 = v8_4.d;
                            if (v0_4 != null) {
                                v0_4.stop();
                            }
                            v8_4.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED;
                            v8_4.g = 0;
                            Object v0_7 = kotlinx.coroutines.x0.c();
                            com.yunke.tts.TTSAudioPlayer$playPcmAudio$3 v1_8 = new com.yunke.tts.TTSAudioPlayer$playPcmAudio$3(v8_4, v18_2, 0);
                            v3_1.L$0 = 0;
                            v3_1.L$1 = 0;
                            v3_1.L$2 = 0;
                            v3_1.label = 5;
                            if (kotlinx.coroutines.g.e(v0_7, v1_8, v3_1) == v4_1) {
                                break;
                            }
                        } else {
                            while (v8_4.j) {
                                kotlinx.coroutines.w1.i(v3_1.getContext());
                                v3_1.L$0 = v8_4;
                                v3_1.L$1 = v10_5;
                                v3_1.L$2 = 0;
                                v3_1.I$0 = v15_2;
                                v3_1.I$1 = v5_5;
                                v3_1.J$0 = v11_6;
                                v3_1.J$1 = v0_3;
                                v3_1.label = 3;
                                if (kotlinx.coroutines.DelayKt.b(50, v3_1) == v4_1) {
                                    return v4_1;
                                }
                            }
                        }
                    } while(kotlinx.coroutines.DelayKt.b(30, v3_1) != v4_1);
                    return v4_1;
                } else {
                    kotlinx.coroutines.w1.i(v5_2.getContext());
                    if (!v0_0.j) {
                        long v18_1 = v15_0;
                        long v11_4 = Math.min(v3_2, (v1_0.length - v9_2));
                        int v12_2 = (v9_2 + v11_4);
                        long v15_1 = kotlin.collections.h.h(v1_0, v9_2, v12_2);
                        int v14_0 = v0_0.d;
                        if (v14_0 != 0) {
                            d4.a.c(v14_0.write(v1_0, v9_2, v11_4));
                        }
                        int v9_6 = v0_0.c;
                        if (v9_6 != 0) {
                            v9_6.a(v15_1);
                        }
                        v0_0.g = ((((long) v12_2) * v16) / ((long) v7_4));
                        v9_2 = v12_2;
                        v15_0 = v18_1;
                        int v14 = 1;
                    } else {
                        kotlinx.coroutines.w1.i(v5_2.getContext());
                        v5_2.L$0 = v0_0;
                        v5_2.L$1 = v1_0;
                        v5_2.L$2 = v6_3;
                        v5_2.I$0 = v2_1;
                        v5_2.I$1 = v7_4;
                        v5_2.I$2 = v3_2;
                        v5_2.I$3 = v9_2;
                        v5_2.I$4 = v8_1;
                        v5_2.I$5 = v10_2;
                        v5_2.label = v15_0;
                        v18_0 = v15_0;
                        if (kotlinx.coroutines.DelayKt.b(50, v5_2) == v4_1) {
                            return v4_1;
                        } else {
                            do {
                                v15_0 = v18_0;
                            } while(kotlinx.coroutines.DelayKt.b(50, v5_2) == v4_1);
                            return v4_1;
                        }
                    }
                }
            }
        } else {
            if (v5_4 == 1) {
                v16 = 1000;
                Object v0_1 = v3_1.I$1;
                com.yunke.tts.TTSAudioPlayer$playPcmAudio$3 v1_1 = v3_1.I$0;
                v5_0 = ((j4.a) v3_1.L$2);
                int v6_1 = ((byte[]) v3_1.L$1);
                int v7_1 = ((com.yunke.tts.TTSAudioPlayer) v3_1.L$0);
                kotlin.e.b(v2_2);
                v2_1 = v1_1;
                v1_0 = v6_1;
                v6_2 = v0_1;
                v0_0 = v7_1;
            } else {
                if (v5_4 == 2) {
                    v16 = 1000;
                    Object v0_2 = v3_1.I$5;
                    com.yunke.tts.TTSAudioPlayer$playPcmAudio$3 v1_2 = v3_1.I$4;
                    kotlin.l v5_3 = v3_1.I$3;
                    kotlin.l v8_2 = v3_1.I$2;
                    long v10_3 = v3_1.I$1;
                    long v11_0 = v3_1.I$0;
                    int v12_1 = ((j4.a) v3_1.L$2);
                    int v9_4 = ((byte[]) v3_1.L$1);
                    int v6_5 = ((com.yunke.tts.TTSAudioPlayer) v3_1.L$0);
                    kotlin.e.b(v2_2);
                    v8_1 = v1_2;
                    v1_0 = v9_4;
                    v9_2 = v5_3;
                    v5_2 = v3_1;
                    v3_2 = v8_2;
                    v7_4 = v10_3;
                    v2_1 = v11_0;
                    v18_0 = 2;
                    v10_2 = v0_2;
                    v0_0 = v6_5;
                    v6_3 = v12_1;
                } else {
                    if (v5_4 == 3) {
                        v16 = 1000;
                        v0_3 = v3_1.J$1;
                        long v10_6 = v3_1.J$0;
                        v5_5 = v3_1.I$1;
                        kotlin.l v8_5 = v3_1.I$0;
                        int v12_4 = ((j4.a) v3_1.L$1);
                        long v15_5 = ((com.yunke.tts.TTSAudioPlayer) v3_1.L$0);
                        kotlin.e.b(v2_2);
                        v15_2 = v8_5;
                        v8_4 = v15_5;
                        v10_5 = v12_4;
                        v11_6 = v10_6;
                        v6 = 50;
                    } else {
                        if (v5_4 == 4) {
                            v0_3 = v3_1.J$1;
                            v16 = 1000;
                            v11_6 = v3_1.J$0;
                            v5_5 = v3_1.I$1;
                            v15_2 = v3_1.I$0;
                            v10_5 = ((j4.a) v3_1.L$1);
                            v8_4 = ((com.yunke.tts.TTSAudioPlayer) v3_1.L$0);
                            kotlin.e.b(v2_2);
                            v6 = 1;
                            int v7 = 4;
                        } else {
                            if (v5_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.e.b(v2_2);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public void release()
    {
        int v0_0 = this.f;
        if (v0_0 != 0) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.f = 0;
        try {
            int v0_4 = this.d;
        } catch (Exception) {
            this.d = 0;
            this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.IDLE;
            this.g = 0;
            this.h = 0;
            this.j = 0;
            return;
        }
        if (v0_4 == 0) {
            this.d = 0;
            this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.IDLE;
            this.g = 0;
            this.h = 0;
            this.j = 0;
            return;
        } else {
            v0_4.pause();
            v0_4.flush();
            v0_4.stop();
            v0_4.release();
            this.d = 0;
            this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.IDLE;
            this.g = 0;
            this.h = 0;
            this.j = 0;
            return;
        }
    }

    public void setVolume(float p3)
    {
        float v3_1 = kotlin.ranges.a.k(p3, 0, 1065353216);
        this.i = v3_1;
        try {
            android.media.AudioTrack v2_1 = this.d;
        } catch (Exception) {
            return;
        }
        if (v2_1 == null) {
            return;
        } else {
            v2_1.setVolume(v3_1);
            return;
        }
    }

    public void stop()
    {
        long v0_0 = this.e;
        if ((v0_0 != com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING) && (v0_0 != com.yunke.tts.ITTSAudioPlayer$PlayerState.PAUSED)) {
            return;
        } else {
            long v0_4 = this.f;
            if (v0_4 != 0) {
                kotlinx.coroutines.u1$a.b(v0_4, 0, 1, 0);
            }
            this.f = 0;
            try {
                long v0_1 = this.d;
            } catch (Exception) {
                this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED;
                this.g = 0;
                return;
            }
            if (v0_1 == 0) {
                this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED;
                this.g = 0;
                return;
            } else {
                v0_1.pause();
                v0_1.flush();
                v0_1.stop();
                this.e = com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED;
                this.g = 0;
                return;
            }
        }
    }
}
