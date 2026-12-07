package com.yunke.lib_call.bridge;
public final class LocalPhoneBridge {
    public final android.content.Context a;
    public android.media.AudioTrack b;
    public vk c;
    public android.media.AudioRecord d;
    public boolean e;
    public int f;
    public final android.os.Handler g;
    public final long h;
    public final Object i;
    public volatile boolean j;
    public volatile boolean k;
    public volatile boolean l;
    public volatile boolean m;
    public volatile boolean n;
    public volatile boolean o;
    public volatile de2 p;
    public final float q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public kotlin.jvm.functions.Function1 w;

    public LocalPhoneBridge(android.content.Context p3)
    {
        p3.getClass();
        this.a = p3;
        this.g = new android.os.Handler(android.os.Looper.getMainLooper());
        this.h = 4000;
        this.i = new Object();
        this.q = 1045220557;
        this.r = 16000;
        this.s = 16000;
        this.t = 16;
        this.u = 3;
        this.v = 3;
        return;
    }

    public final boolean a()
    {
        if (this.n) {
            String v1_4 = this.b;
            if (v1_4 != null) {
                int v3_1 = 1;
                this.o = 1;
                try {
                    try {
                        v1_4.pause();
                    } catch (String v0_2) {
                        throw v0_2;
                    }
                    v1_4.stop();
                    v1_4.flush();
                    this.b(v1_4);
                    try {
                        v1_4.play();
                        this.j = 1;
                        com.yunke.lib_common.util.LogUtil.w("callingService", "restartAudioInjection success");
                    } catch (String v1_2) {
                        String v1_3 = v1_2.getMessage();
                        StringBuilder v5_2 = new StringBuilder("restartAudioInjection play error: ");
                        v5_2.append(v1_3);
                        com.yunke.lib_common.util.LogUtil.w("callingService", v5_2.toString());
                        v3_1 = 0;
                    }
                    this.o = 0;
                    return v3_1;
                } catch (String v0_3) {
                    this.o = 0;
                    throw v0_3;
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w("callingService", "restartAudioInjection failed: audioTrack=null");
                return 0;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("callingService", "restartAudioInjection ignored: not in injection mode");
            return 0;
        }
    }

    public final void b(android.media.AudioTrack p7)
    {
        if (p7 != null) {
            String v6_9 = this.a.getSystemService("audio");
            v6_9.getClass();
            String v6_1 = ((android.media.AudioManager) v6_9).getDevices(2);
            v6_1.getClass();
            int v2 = 0;
            while (v2 < v6_1.length) {
                String v3 = v6_1[v2];
                if (v3.getType() != 18) {
                    v2++;
                } else {
                    p7.setPreferredDevice(v3);
                    String v6_4 = new StringBuilder;
                    v6_4();
                    v6_4.append("routeAudioTrackToTelephony success: ");
                    v6_4.append(v3);
                    com.yunke.lib_common.util.LogUtil.w("LocalPhoneBridge", v6_4.toString());
                    return;
                }
            }
            com.yunke.lib_common.util.LogUtil.w("LocalPhoneBridge", "routeAudioTrackToTelephony no telephony device found");
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("LocalPhoneBridge", "routeAudioTrackToTelephony skipped: audioTrack=null");
            return;
        }
    }

    public final void c(byte[] p6)
    {
        p6.getClass();
        if (!this.o) {
            String v1_2 = this.b;
            if (v1_2 != null) {
                if (v1_2.getState() == 1) {
                    if ((!this.j) || (v1_2.getPlayState() != 3)) {
                        try {
                            v1_2.play();
                            this.j = 1;
                            com.yunke.lib_common.util.LogUtil.w("callingService", "auto play audioTrack before write");
                        } catch (java.util.concurrent.ConcurrentLinkedQueue v5_1) {
                            ec4.w("audioTrack.play before write error: ", v5_1.getMessage(), "callingService");
                            return;
                        }
                    }
                    if (this.p == null) {
                        try {
                        } catch (java.util.concurrent.ConcurrentLinkedQueue v5_10) {
                            ec4.w("audioTrack.write exception: ", v5_10.getMessage(), "callingService");
                            return;
                        }
                        if (this.p == null) {
                            java.util.concurrent.ConcurrentLinkedQueue v5_4 = v1_2.write(p6, 0, p6.length);
                            if (v5_4 < null) {
                                byte[] v6_2 = p6.length;
                                StringBuilder v3_4 = new StringBuilder("audioTrack.write error code=");
                                v3_4.append(v5_4);
                                v3_4.append(" len=");
                                v3_4.append(v6_2);
                                com.yunke.lib_common.util.LogUtil.w("callingService", v3_4.toString());
                            }
                        } else {
                            java.util.concurrent.ConcurrentLinkedQueue v5_7 = this.p;
                            if (v5_7 != null) {
                                if (v5_7.k.get()) {
                                    v5_7.l.offer(java.util.Arrays.copyOf(p6, p6.length));
                                } else {
                                }
                            }
                        }
                        return;
                    } else {
                        java.util.concurrent.ConcurrentLinkedQueue v5_12 = this.p;
                        if ((v5_12 != null) && (v5_12.k.get())) {
                            v5_12.l.offer(java.util.Arrays.copyOf(p6, p6.length));
                        }
                    }
                } else {
                    ax3.z(v1_2.getState(), "sendAudioData dropped: track not initialized state=", "callingService");
                    return;
                }
            }
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("callingService", "sendAudioData skipped: reinjecting");
            return;
        }
    }

    public final void d(boolean p2)
    {
        this.l = p2;
        if (this.k) {
            de2 v0_2 = this.p;
            if (v0_2 != null) {
                v0_2.n = p2;
            }
            java.util.concurrent.atomic.AtomicBoolean v1_3 = this.c;
            if (v1_3 != null) {
                v1_3.g.set(p2);
            }
            return;
        } else {
            java.util.concurrent.atomic.AtomicBoolean v1_1 = new StringBuilder;
            v1_1("setAiAmbientPaused=");
            v1_1.append(p2);
            v1_1.append(" but ambient disabled");
            com.yunke.lib_common.util.LogUtil.w("callingService", v1_1.toString());
            return;
        }
    }

    public final void e(int p13, int p14, int p15, int p16, int p17, int p18, boolean p19)
    {
        boolean v6_6 = ee.o("LocalPhoneBridge.startPhoneBridgeCustom sr=", p13, p14, " ch=", " outSr=");
        ax3.B(v6_6, p15, " outCh=", p16, " src=");
        ax3.B(v6_6, p17, " bei=", p18, " enableAiAmbient=");
        v6_6.append(p19);
        com.yunke.lib_common.util.LogUtil.w("callingService", v6_6.toString());
        this.f();
        this.k = p19;
        this.l = 0;
        try {
            boolean v6_2;
            boolean v6_1 = android.os.Build.HARDWARE;
        } catch (Throwable) {
            boolean v6_3 = 0;
            le2 v0_5;
            this.m = v6_3;
            if (p14 == 0) {
                v0_5 = 0;
            } else {
                v0_5 = 1;
            }
            le2 v0_6;
            this.n = v0_5;
            this.r = p13;
            this.s = p15;
            this.t = p16;
            this.u = p17;
            if (p18 > 0) {
                v0_6 = p18;
            } else {
                v0_6 = 3;
            }
            this.v = v0_6;
            this.b = new android.media.AudioTrack(0, this.r, 4, 2, android.media.AudioTrack.getMinBufferSize(p13, 4, 2), 1);
            if (this.n) {
                this.b(this.b);
                String v13_17 = this.b;
                if (v13_17 != null) {
                    v13_17.play();
                }
                this.j = 1;
                if (this.k) {
                    this.g.postDelayed(new le2(this, 0), this.h);
                }
            }
            this.f = (android.media.AudioRecord.getMinBufferSize(this.s, this.t, 2) * this.v);
            if (af2.m(this.a, "android.permission.RECORD_AUDIO") == 0) {
                String v13_3 = new android.media.AudioRecord(this.u, this.s, this.t, 2, this.f);
                this.d = v13_3;
                if (v13_3.getState() != 1) {
                    com.yunke.lib_common.util.LogUtil.w("LocalPhoneBridge", "AudioRecord init failed");
                } else {
                    try {
                        String v13_5 = this.d;
                    } catch (le2 v0_1) {
                        ec4.w("audioRecord.startRecording error: ", v0_1.getMessage(), "callingService");
                    }
                    if (v13_5 != null) {
                        v13_5.startRecording();
                    }
                    this.e = 1;
                    int v1_1 = this.t;
                    long v2_2 = this.u;
                    String v13_8 = ee.o("LocalPhoneBridge.initRecord start capture bs=", this.f, this.s, " sr=", " ch=");
                    v13_8.append(v1_1);
                    v13_8.append(" src=");
                    v13_8.append(v2_2);
                    com.yunke.lib_common.util.LogUtil.w("callingService", v13_8.toString());
                    new Thread(new le2(this, 1)).start();
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w("LocalPhoneBridge", "No RECORD_AUDIO permission");
            }
            return;
        }
        if (v6_1) {
            int v10_1 = java.util.Locale.getDefault();
            v10_1.getClass();
            v6_2 = v6_1.toLowerCase(v10_1);
            v6_2.getClass();
        } else {
            v6_2 = "";
        }
        v6_3 = kotlin.text.StringsKt.Y(v6_2, "mt");
    }

    public final void f()
    {
        this.g.removeCallbacksAndMessages(0);
        this.e = 0;
        vk v2_3 = this.d;
    }
}
