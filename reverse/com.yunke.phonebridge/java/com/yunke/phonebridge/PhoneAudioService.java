package com.yunke.phonebridge;
public class PhoneAudioService extends android.app.Service {
    public static final java.util.HashMap D;
    public static final java.util.HashSet E;
    public static final java.util.ArrayList F;
    public static boolean G;
    public static String H;
    public final X1.h A;
    public final X1.i B;
    public long C;
    public final java.util.ArrayList h;
    public final java.util.HashMap i;
    public final java.util.HashMap j;
    public int k;
    public int l;
    public int m;
    public android.media.AudioRecord n;
    public boolean o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public X1.a t;
    public android.media.AudioTrack u;
    public int v;
    public android.os.HandlerThread w;
    public V1.a x;
    public String y;
    public boolean z;

    static PhoneAudioService()
    {
        int v0_1 = new java.util.HashMap();
        com.yunke.phonebridge.PhoneAudioService.D = v0_1;
        if (android.os.Build.MANUFACTURER.equalsIgnoreCase("huawei")) {
            v0_1.put(android.os.Build.MODEL, Integer.valueOf(1));
        }
        v0_1.put("PKV110", Integer.valueOf(2));
        v0_1.put("V2443A", Integer.valueOf(2));
        v0_1.put("V2506A", Integer.valueOf(2));
        v0_1.put("V2516A", Integer.valueOf(2));
        com.yunke.phonebridge.PhoneAudioService.E = new java.util.HashSet();
        com.yunke.phonebridge.PhoneAudioService.F = new java.util.ArrayList();
        com.yunke.phonebridge.PhoneAudioService.G = 0;
        com.yunke.phonebridge.PhoneAudioService.H = 0;
        return;
    }

    public PhoneAudioService()
    {
        this.h = new java.util.ArrayList();
        this.i = new java.util.HashMap();
        this.j = new java.util.HashMap();
        this.k = 16;
        this.l = 3;
        this.m = 5;
        this.o = 1;
        this.p = 0;
        this.q = 16000;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.v = -1;
        this.y = "";
        this.z = 0;
        this.A = new X1.h(0, this);
        this.B = new X1.i(this);
        this.C = 0;
        return;
    }

    public static String a(com.yunke.phonebridge.PhoneAudioService p2)
    {
        try {
            String v2_6 = p2.getPackageManager().getPackagesForUid(android.os.Binder.getCallingUid());
        } catch (String v2_7) {
            int v0_2 = new StringBuilder("Error getting caller package name: ");
            v0_2.append(v2_7.getMessage());
            q0.j.g("PhoneAudioService", v0_2.toString());
            return "unknown";
        }
        if ((v2_6 == null) || (v2_6.length <= 0)) {
            return "unknown";
        } else {
            return v2_6[0];
        }
    }

    public static void b(com.yunke.phonebridge.PhoneAudioService p7)
    {
        try {
            p7.u.stop();
            q0.j.m("PhoneAudioService", "flushAudioTrack stop success");
            try {
                p7.u.flush();
                q0.j.m("PhoneAudioService", "flushAudioTrack success");
                try {
                    p7.g();
                    p7.u.play();
                    q0.j.m("PhoneAudioService", "flushAudioTrack play success");
                } catch (String v7_3) {
                    StringBuilder v2_7 = new StringBuilder("flushAudioTrack play err: ");
                    v2_7.append(v7_3.getMessage());
                    q0.j.g("PhoneAudioService", v2_7.toString());
                }
                return;
            } catch (StringBuilder v2_5) {
                StringBuilder v5_2 = new StringBuilder("flushAudioTrack flush err: ");
                v5_2.append(v2_5.getMessage());
                q0.j.g("PhoneAudioService", v5_2.toString());
            }
        } catch (String v4_4) {
            StringBuilder v6_1 = new StringBuilder("flushAudioTrack stop err: ");
            v6_1.append(v4_4.getMessage());
            q0.j.g("PhoneAudioService", v6_1.toString());
        } catch (String v7_6) {
            throw v7_6;
        }
    }

    public static void c(com.yunke.phonebridge.PhoneAudioService p2, boolean p3)
    {
        try {
            java.util.concurrent.atomic.AtomicBoolean v2_1 = p2.t;
        } catch (java.util.concurrent.atomic.AtomicBoolean v2_3) {
            String v3_3 = new StringBuilder("updateAmbientPauseState ambientMixer error: ");
            v3_3.append(v2_3.getMessage());
            q0.j.o("PhoneAudioService", v3_3.toString());
            return;
        }
        if (v2_1 == null) {
            return;
        } else {
            String v0_1 = new StringBuilder("setBackgroundPaused: ");
            v0_1.append(p3);
            q0.j.m("AmbientMixer", v0_1.toString());
            v2_1.h.set(p3);
            return;
        }
    }

    public static byte[] d(byte[] p7, int p8, int p9)
    {
        int v1 = 0;
        if (p7.length != 0) {
            int v9_6;
            if (p9 != 4) {
                v9_6 = 1;
            } else {
                v9_6 = 2;
            }
            if (16000 != p8) {
                if (v9_6 != 2) {
                    return com.yunke.phonebridge.PhoneAudioService.e(p7, p8);
                } else {
                    int v9_3 = ((p7.length / 2) / 2);
                    byte[] v2_0 = (v9_3 * 2);
                    int v3_0 = new byte[v2_0];
                    byte[] v2_1 = new byte[v2_0];
                    int v4_0 = 0;
                    while (v4_0 < v9_3) {
                        int v5_0 = (v4_0 * 4);
                        int v6 = (v4_0 * 2);
                        System.arraycopy(p7, v5_0, v3_0, v6, 2);
                        System.arraycopy(p7, (v5_0 + 2), v2_1, v6, 2);
                        v4_0++;
                    }
                    byte[] v7_2 = com.yunke.phonebridge.PhoneAudioService.e(v3_0, p8);
                    byte[] v8_1 = com.yunke.phonebridge.PhoneAudioService.e(v2_1, p8);
                    int v9_5 = (v7_2.length / 2);
                    byte[] v2_3 = new byte[(v9_5 * 4)];
                    while (v1 < v9_5) {
                        int v3_1 = (v1 * 2);
                        int v4_1 = (v1 * 4);
                        System.arraycopy(v7_2, v3_1, v2_3, v4_1, 2);
                        System.arraycopy(v8_1, v3_1, v2_3, (v4_1 + 2), 2);
                        v1++;
                    }
                    return v2_3;
                }
            } else {
                return ((byte[]) p7.clone());
            }
        } else {
            byte[] v7_5 = new byte[0];
            return v7_5;
        }
    }

    public static byte[] e(byte[] p11, int p12)
    {
        int v1 = 0;
        if (p11.length != 0) {
            double v2_1 = (((double) p12) / ((double) 16000));
            int v12_3 = (p11.length / 2);
            int v0_1 = ((int) Math.ceil((((double) v12_3) * v2_1)));
            byte[] v4_3 = new byte[(v0_1 * 2)];
            while (v1 < v0_1) {
                byte v5_1 = (((double) v1) / v2_1);
                byte v7_1 = ((int) Math.floor(v5_1));
                byte v7_2 = (v7_1 * 2);
                byte v7_6 = ((short) ((p11[v7_2] & 255) | ((p11[(v7_2 + 1)] & 255) << 8)));
                int v8_2 = (Math.min((v7_1 + 1), (v12_3 - 1)) * 2);
                byte v5_6 = ((short) ((int) (((v5_1 - ((double) v7_1)) * ((double) (((short) ((p11[v8_2] & 255) | ((p11[(v8_2 + 1)] & 255) << 8))) - v7_6))) + ((double) v7_6))));
                int v6_0 = (v1 * 2);
                v4_3[v6_0] = ((byte) (v5_6 & 255));
                v4_3[(v6_0 + 1)] = ((byte) ((v5_6 >> 8) & 255));
                v1++;
            }
            return v4_3;
        } else {
            byte[] v11_1 = new byte[0];
            return v11_1;
        }
    }

    public static void h(String p2, boolean p3)
    {
        android.content.Intent v0_1 = new android.content.Intent("com.yunke.phonebridge.SERVICE_STATUS");
        v0_1.putExtra("isRunning", p3);
        v0_1.putExtra("packageName", p2);
        b0.b.a(com.yunke.phonebridge.PhoneBridgeApp.i).c(v0_1);
        return;
    }

    public final byte[] f(byte[] p11, int p12)
    {
        int v1 = 0;
        if (p11.length != 0) {
            Integer v0_3 = ((Integer) com.yunke.phonebridge.PhoneAudioService.D.get(this.y));
            if (((v0_3 != null) && ((v0_3.intValue() == 1) || (v0_3.intValue() == 2))) && ((p12 == 3) || (p12 == 2))) {
                int v5 = p11.length;
                byte[] v6_0 = (v5 / 2);
                byte[] v7 = new byte[v6_0];
                byte[] v6_1 = new byte[v6_0];
                while (v1 < v5) {
                    int v8 = (v1 / 2);
                    System.arraycopy(p11, v1, v7, v8, 2);
                    System.arraycopy(p11, (v1 + 2), v6_1, v8, 2);
                    v1 += 4;
                }
                if (v0_3.intValue() != 1) {
                    if (p12 != 3) {
                        return v6_1;
                    }
                } else {
                    if (p12 == 3) {
                        return v6_1;
                    }
                }
                return v7;
            } else {
                return p11;
            }
        } else {
            int v11_2 = new byte[0];
            return v11_2;
        }
    }

    public final void g()
    {
        q0.j.f("PhoneAudioService", "初始化音频设备用于声音注入");
        android.media.AudioTrack v0_8 = ((android.media.AudioManager) this.getSystemService("audio")).getDevices(2);
        CharSequence v2_0 = v0_8.length;
        int v3 = 0;
        while (v3 < v2_0) {
            android.media.AudioDeviceInfo v4 = v0_8[v3];
            int v5_1 = new StringBuilder("设备名称: ");
            v5_1.append(v4.getProductName());
            v5_1.append(", 设备类型: ");
            v5_1.append(v4.getType());
            q0.j.f("PhoneAudioService", v5_1.toString());
            if (v4.getType() != 18) {
                v3++;
            } else {
                android.media.AudioTrack v0_3 = new StringBuilder("设置AudioTrack的首选设备为电话设备: ");
                v0_3.append(v4.getProductName());
                q0.j.f("PhoneAudioService", v0_3.toString());
                this.u.setPreferredDevice(v4);
                return;
            }
        }
        return;
    }

    public final void i(String p7, byte[] p8)
    {
        int v0_0 = System.currentTimeMillis();
        if ((v0_0 - this.C) >= 250) {
            this.C = v0_0;
            int v0_9 = 0;
            if ((p8 != 0) && (p8.length >= 2)) {
                int v1_1 = 0;
                while (v0_9 < p8.length) {
                    v1_1 += Math.abs(((p8[v0_9] & 255) | (p8[(v0_9 + 1)] << 8)));
                    v0_9 += 2;
                }
                v0_9 = ((int) Math.min((Math.log10(((((((double) v1_1) / ((double) (p8.length / 2))) / 4674736413210574848) * 4632233691727265792) + 4607182418800017408)) * 4636737291354636288), 4636737291354636288));
            }
            int v8_4 = new android.content.Intent("com.yunke.phonebridge.VOLUME_UPDATE");
            v8_4.putExtra("type", p7);
            v8_4.putExtra("volume", v0_9);
            b0.b.a(com.yunke.phonebridge.PhoneBridgeApp.i).c(v8_4);
            return;
        } else {
            return;
        }
    }

    public final void j()
    {
        if (this.n == null) {
            int v8 = (android.media.AudioRecord.getMinBufferSize(16000, this.k, 2) * this.m);
            if (D2.d.a(com.yunke.phonebridge.PhoneBridgeApp.i, "android.permission.RECORD_AUDIO") == 0) {
                this.n = new android.media.AudioRecord(this.l, 16000, this.k, 2, v8);
                IllegalStateException v0_4 = new StringBuilder("startRecord state: ");
                v0_4.append(this.n.getState());
                v0_4.append(" source: ");
                v0_4.append(this.l);
                v0_4.append(" sampleRate: 16000 channelConfig: ");
                v0_4.append(this.k);
                v0_4.append(" format: 2 bufferSize: ");
                v0_4.append(v8);
                q0.j.f("PhoneAudioService", v0_4.toString());
                if (this.n.getState() != 1) {
                    q0.j.g("PhoneAudioService", "startRecord AudioRecord initialization failed");
                    throw new IllegalStateException("AudioRecord initialization failed");
                } else {
                    try {
                        this.n.startRecording();
                        new Thread(new H.b(v8, 1, this)).start();
                        return;
                    } catch (IllegalStateException v0_15) {
                        String v2_14 = new StringBuilder("startRecord AudioRecord start failed err: ");
                        v2_14.append(v0_15);
                        q0.j.h("PhoneAudioService", v2_14.toString(), v0_15);
                        throw new IllegalStateException(v0_15);
                    }
                }
            } else {
                q0.j.g("PhoneAudioService", "startRecord No RECORD_AUDIO permission");
                return;
            }
        } else {
            q0.j.g("PhoneAudioService", "startRecord audioRecord already initialized");
            return;
        }
    }

    public final declared_synchronized void k()
    {
        try {
            Throwable v2_1 = this.t;
        } catch (Throwable v2_0) {
            java.util.concurrent.ConcurrentLinkedQueue v3_2 = new StringBuilder("stopAmbientSound err: ");
            v3_2.append(v2_0);
            z0.b.m("PhoneAudioService").b().A(v3_2.toString(), 5, v2_0);
            this.t = 0;
            return;
        }
        if (v2_1 == null) {
            this.t = 0;
            return;
        } else {
            v2_1.g.set(0);
            java.util.concurrent.ConcurrentLinkedQueue v3_7 = v2_1.j;
            if (v3_7 == null) {
                v2_1.j = 0;
                v2_1.i.clear();
                v2_1.k = 0;
                v2_1.l = 0;
                this.t = 0;
                return;
            } else {
                v3_7.interrupt();
            }
        }
    }

    public final void l(String p11)
    {
        try {
            StringBuilder v7_0 = this.h.removeIf(new X1.g(p11));
            StringBuilder v9_1 = new StringBuilder("stopPhoneBridge - 调用者: ");
            v9_1.append(p11);
            v9_1.append(" 结果: ");
            v9_1.append(v7_0);
            q0.j.f("PhoneAudioService", v9_1.toString());
        } catch (String v11_14) {
            String v2_4 = new StringBuilder("stopPhoneBridge err: ");
            v2_4.append(v11_14);
            q0.j.h("PhoneAudioService", v2_4.toString(), v11_14);
            q0.j.f("PhoneAudioService", "stopPhoneBridge complete");
            return;
        } catch (String v11_2) {
            throw v11_2;
        }
        if ((this.h.isEmpty()) || (android.text.TextUtils.equals(p11, "unknown"))) {
            this.s = 0;
            this.r = 0;
            this.j.clear();
            this.o = 1;
            this.k();
            try {
                String v5_5 = this.n;
            } catch (String v5_6) {
                StringBuilder v8_2 = new StringBuilder("stopPhoneBridge audioRecord err: ");
                v8_2.append(v5_6);
                q0.j.h("PhoneAudioService", v8_2.toString(), v5_6);
                this.n = 0;
                try {
                    StringBuilder v4_2 = this.u;
                } catch (StringBuilder v4_3) {
                    StringBuilder v7_3 = new StringBuilder("stopPhoneBridge audioTrackLocal err: ");
                    v7_3.append(v4_3);
                    q0.j.h("PhoneAudioService", v7_3.toString(), v4_3);
                    this.u = 0;
                    if (this.v == -1) {
                        q0.j.f("PhoneAudioService", "stopPhoneBridge complete");
                        return;
                    } else {
                        try {
                            String v11_11 = ((android.media.AudioManager) this.getSystemService("audio"));
                        } catch (String v11_12) {
                            StringBuilder v4_6 = new StringBuilder("stopPhoneBridge restore ringer err: ");
                            v4_6.append(v11_12);
                            q0.j.g("PhoneAudioService", v4_6.toString());
                            this.v = -1;
                            q0.j.f("PhoneAudioService", "stopPhoneBridge complete");
                            return;
                        }
                        if (v11_11 == null) {
                        } else {
                            v11_11.setRingerMode(this.v);
                            StringBuilder v4_9 = new StringBuilder("stopPhoneBridge restored ringer mode: ");
                            v4_9.append(this.v);
                            q0.j.m("PhoneAudioService", v4_9.toString());
                        }
                    }
                }
                if (v4_2 == null) {
                } else {
                    v4_2.stop();
                    this.u.release();
                    this.u = 0;
                }
            }
            if (v5_5 == null) {
            } else {
                v5_5.stop();
                this.n.release();
                this.n = 0;
            }
        } else {
            return;
        }
    }

    public final android.os.IBinder onBind(android.content.Intent p6)
    {
        String v0_1 = p6.getStringExtra("fromPackage");
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            com.yunke.phonebridge.PhoneAudioService.G = 1;
            com.yunke.phonebridge.PhoneAudioService.F.add(v0_1);
        } else {
            v0_1 = "unknown";
        }
        com.yunke.phonebridge.PhoneAudioService.H = v0_1;
        q0.j.m("PhoneAudioService", "=== onBind called ===");
        boolean v3_2 = new StringBuilder("服务实例: ");
        v3_2.append(this.hashCode());
        q0.j.m("PhoneAudioService", v3_2.toString());
        boolean v3_5 = new StringBuilder("调用者: ");
        v3_5.append(v0_1);
        q0.j.m("PhoneAudioService", v3_5.toString());
        boolean v3_8 = new StringBuilder("Intent Action: ");
        v3_8.append(p6.getAction());
        q0.j.m("PhoneAudioService", v3_8.toString());
        boolean v3_11 = new StringBuilder("Intent Component: ");
        v3_11.append(p6.getComponent());
        q0.j.m("PhoneAudioService", v3_11.toString());
        boolean v3_14 = new StringBuilder("Intent Package: ");
        v3_14.append(p6.getPackage());
        q0.j.m("PhoneAudioService", v3_14.toString());
        X1.i v6_4 = new StringBuilder("设备制造商: ");
        v6_4.append(android.os.Build.MANUFACTURER);
        q0.j.m("PhoneAudioService", v6_4.toString());
        X1.i v6_7 = new StringBuilder("MainActivity.isActivityStarted: ");
        v6_7.append(com.yunke.phonebridge.MainActivity.J);
        q0.j.m("PhoneAudioService", v6_7.toString());
        com.yunke.phonebridge.PhoneAudioService.h(v0_1, 1);
        return this.B;
    }

    public final void onCreate()
    {
        super.onCreate();
        android.content.IntentFilter v0_1 = y0.d.a("channel_config").a.getAll().entrySet().iterator();
        do {
            X1.h v2_2 = com.yunke.phonebridge.PhoneAudioService.D;
            if (!v0_1.hasNext()) {
                android.content.IntentFilter v0_6 = new StringBuilder("init MODEL_CHANNEL_CONFIG: ");
                v0_6.append(v2_2);
                q0.j.m("PhoneAudioService", v0_6.toString());
                android.content.IntentFilter v0_9 = y0.d.a("not_support_ambient").a.getStringSet("not_support_ambient", java.util.Collections.EMPTY_SET);
                X1.h v2_5 = com.yunke.phonebridge.PhoneAudioService.E;
                if (v0_9 != null) {
                    v2_5.addAll(v0_9);
                }
                android.content.IntentFilter v0_12 = new StringBuilder("init NOT_SUPPORT_AMBIENT_MODEL: ");
                v0_12.append(v2_5);
                q0.j.m("PhoneAudioService", v0_12.toString());
                android.content.IntentFilter v0_15 = android.os.Build.MODEL;
                if (v0_15 == null) {
                    v0_15 = "";
                }
                this.y = v0_15;
                q0.j.m("PhoneAudioService", "=== PhoneAudioService onCreate ===");
                android.content.IntentFilter v0_18 = new StringBuilder("设备型号: ");
                v0_18.append(this.y);
                q0.j.m("PhoneAudioService", v0_18.toString());
                android.content.IntentFilter v0_21 = new StringBuilder("进程ID: ");
                v0_21.append(android.os.Process.myPid());
                q0.j.m("PhoneAudioService", v0_21.toString());
                android.content.IntentFilter v0_25 = new StringBuilder("用户ID: ");
                v0_25.append(android.os.Process.myUid());
                q0.j.m("PhoneAudioService", v0_25.toString());
                android.content.IntentFilter v0_28 = new StringBuilder("服务实例: ");
                v0_28.append(this.hashCode());
                q0.j.m("PhoneAudioService", v0_28.toString());
                android.content.IntentFilter v0_32 = new StringBuilder("MainActivity.isActivityStarted: ");
                v0_32.append(com.yunke.phonebridge.MainActivity.J);
                q0.j.m("PhoneAudioService", v0_32.toString());
                q0.j.m("PhoneAudioService", "===============================");
                android.content.IntentFilter v0_36 = new android.os.HandlerThread("AudioHandlerThread");
                this.w = v0_36;
                v0_36.start();
                this.x = new V1.a(this, this.w.getLooper(), 1);
                b0.b.a(this).b(this.A, new android.content.IntentFilter("com.yunke.phonebridge.PLAY_WAV"));
                return;
            } else {
                b0.b v1_3 = ((java.util.Map$Entry) v0_1.next());
                String v3_1 = ((String) v1_3.getKey());
                b0.b v1_5 = ((Integer) v1_3.getValue());
                int v4 = v1_5.intValue();
            }
        } while((!android.text.TextUtils.isEmpty(v3_1)) && ((v4 == 1) || (v4 == 2)));
    }

    public final void onDestroy()
    {
        q0.j.m("PhoneAudioService", "=== onDestroy called ===");
        this.w.quitSafely();
        com.yunke.phonebridge.PhoneAudioService.F.clear();
        com.yunke.phonebridge.PhoneAudioService.G = 0;
        this.l("unknown");
        b0.b.a(this).d(this.A);
        super.onDestroy();
        return;
    }

    public final void onRebind(android.content.Intent p6)
    {
        String v0_1 = p6.getStringExtra("fromPackage");
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            com.yunke.phonebridge.PhoneAudioService.G = 1;
            com.yunke.phonebridge.PhoneAudioService.F.add(v0_1);
        } else {
            v0_1 = "unknown";
        }
        com.yunke.phonebridge.PhoneAudioService.H = v0_1;
        q0.j.m("PhoneAudioService", "=== onRebind called ===");
        boolean v3_2 = new StringBuilder("服务实例: ");
        v3_2.append(this.hashCode());
        q0.j.m("PhoneAudioService", v3_2.toString());
        boolean v3_5 = new StringBuilder("调用者: ");
        v3_5.append(v0_1);
        q0.j.m("PhoneAudioService", v3_5.toString());
        boolean v3_8 = new StringBuilder("Intent Action: ");
        v3_8.append(p6.getAction());
        q0.j.m("PhoneAudioService", v3_8.toString());
        boolean v3_11 = new StringBuilder("Intent Component: ");
        v3_11.append(p6.getComponent());
        q0.j.m("PhoneAudioService", v3_11.toString());
        boolean v3_14 = new StringBuilder("Intent Package: ");
        v3_14.append(p6.getPackage());
        q0.j.m("PhoneAudioService", v3_14.toString());
        String v6_4 = new StringBuilder("设备制造商: ");
        v6_4.append(android.os.Build.MANUFACTURER);
        q0.j.m("PhoneAudioService", v6_4.toString());
        String v6_7 = new StringBuilder("MainActivity.isActivityStarted: ");
        v6_7.append(com.yunke.phonebridge.MainActivity.J);
        q0.j.m("PhoneAudioService", v6_7.toString());
        com.yunke.phonebridge.PhoneAudioService.h(v0_1, 1);
        return;
    }

    public final int onStartCommand(android.content.Intent p4, int p5, int p6)
    {
        android.app.Notification v4_1;
        q0.j.m("PhoneAudioService", "=== onStartCommand called ===");
        int v1_7 = new StringBuilder("服务实例: ");
        v1_7.append(this.hashCode());
        q0.j.m("PhoneAudioService", v1_7.toString());
        int v1_3 = new StringBuilder("startId: ");
        v1_3.append(p6);
        q0.j.m("PhoneAudioService", v1_3.toString());
        int v6_3 = new StringBuilder("flags: ");
        v6_3.append(p5);
        q0.j.m("PhoneAudioService", v6_3.toString());
        int v5_3 = new StringBuilder("Intent: ");
        if (p4 == null) {
            v4_1 = "null";
        } else {
            v4_1 = p4.toString();
        }
        v5_3.append(v4_1);
        q0.j.m("PhoneAudioService", v5_3.toString());
        android.app.Notification v4_4 = new z.g(this, "phone_bridge_service_channel");
        int v5_5 = "电话增强服务";
        if ("电话增强服务".length() > 5120) {
            v5_5 = "电话增强服务".subSequence(0, 5120);
        }
        v4_4.e = v5_5;
        int v5_6 = "通话保护中";
        if ("通话保护中".length() > 5120) {
            v5_6 = "通话保护中".subSequence(0, 5120);
        }
        v4_4.f = v5_6;
        v4_4.k.icon = 2131165338;
        android.app.Notification v4_5 = v4_4.a();
        if (android.os.Build$VERSION.SDK_INT < 30) {
            this.startForeground(1, v4_5);
            return 1;
        } else {
            C.b.o(this, v4_5);
            return 1;
        }
    }

    public final boolean onUnbind(android.content.Intent p5)
    {
        q0.j.m("PhoneAudioService", "=== onUnbind called ===");
        int v5_1 = p5.getStringExtra("fromPackage");
        java.util.ArrayList v2 = com.yunke.phonebridge.PhoneAudioService.F;
        if (!android.text.TextUtils.isEmpty(v5_1)) {
            v2.remove(v5_1);
        } else {
            v5_1 = "unknown";
        }
        int v1_2 = new StringBuilder("调用者: ");
        v1_2.append(v5_1);
        q0.j.m("PhoneAudioService", v1_2.toString());
        this.l(v5_1);
        if (v2.isEmpty()) {
            com.yunke.phonebridge.PhoneAudioService.G = 0;
        }
        com.yunke.phonebridge.PhoneAudioService.h(v5_1, 0);
        return 1;
    }
}
