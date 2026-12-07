package com.yunke.phonebridge.service;
public class FloatingWindowService extends android.app.Service implements k2.i {
    public static final synthetic int e0;
    public android.widget.Button A;
    public android.widget.LinearLayout B;
    public android.widget.ImageButton C;
    public android.widget.ImageButton D;
    public android.widget.LinearLayout E;
    public android.view.View F;
    public android.widget.Spinner G;
    public android.widget.ImageButton H;
    public android.widget.TextView I;
    public l2.b J;
    public com.yunke.phonebridge.IPhoneBridgeInterface K;
    public boolean L;
    public final android.os.Handler M;
    public final StringBuilder N;
    public final StringBuilder O;
    public i2.a P;
    public android.content.SharedPreferences Q;
    public Q.b R;
    public boolean S;
    public boolean T;
    public int U;
    public String V;
    public String W;
    public k2.c X;
    public android.net.Uri Y;
    public long Z;
    public android.os.Vibrator a0;
    public Q.b b0;
    public final j2.h c0;
    public final j2.i d0;
    public android.view.WindowManager h;
    public android.view.WindowManager$LayoutParams i;
    public android.view.View j;
    public int k;
    public int l;
    public int m;
    public float n;
    public float o;
    public float p;
    public float q;
    public androidx.cardview.widget.CardView r;
    public androidx.cardview.widget.CardView s;
    public androidx.recyclerview.widget.RecyclerView t;
    public Y1.c u;
    public android.widget.Button v;
    public android.widget.Button w;
    public android.widget.Button x;
    public android.widget.Button y;
    public android.widget.Button z;

    public FloatingWindowService()
    {
        this.k = 0;
        this.L = 0;
        this.M = new android.os.Handler(android.os.Looper.getMainLooper());
        this.N = new StringBuilder();
        this.O = new StringBuilder();
        this.S = 0;
        this.T = 1;
        this.U = -1;
        this.V = 0;
        this.W = 0;
        this.Y = 0;
        this.Z = 0;
        this.c0 = new j2.h(this);
        this.d0 = new j2.i(this);
        return;
    }

    public static String c(i2.a p3)
    {
        String v3_7;
        String v0_2 = new java.text.SimpleDateFormat("yyyy年M月d日H点m分", java.util.Locale.CHINA).format(new java.util.Date());
        if (p3 == null) {
            v3_7 = "录音";
        } else {
            String v3_11 = p3.a;
            int v1_1 = -1;
            switch (v3_11.hashCode()) {
                case -1349088399:
                    if (v3_11.equals("custom")) {
                        v1_1 = 0;
                    } else {
                    }
                    break;
                case -1019337635:
                    if (v3_11.equals("product_manager")) {
                        v1_1 = 1;
                    } else {
                    }
                    break;
                case -201434239:
                    if (v3_11.equals("onsite_meeting_assistant")) {
                        v1_1 = 2;
                    } else {
                    }
                    break;
                case 217019174:
                    if (v3_11.equals("tech_support")) {
                        v1_1 = 3;
                    } else {
                    }
                    break;
                case 696347098:
                    if (v3_11.equals("meeting_assistant")) {
                        v1_1 = 4;
                    } else {
                    }
                    break;
                case 1873286030:
                    if (v3_11.equals("sales_consultant")) {
                        v1_1 = 5;
                    } else {
                    }
                    break;
                default:
            }
            switch (v1_1) {
                case 0:
                    v3_7 = "自定义通话";
                    break;
                case 1:
                    v3_7 = "产品面试";
                    break;
                case 2:
                    v3_7 = "现场会议";
                    break;
                case 3:
                    v3_7 = "技术支持";
                    break;
                case 4:
                    v3_7 = "电话会议";
                    break;
                case 5:
                    v3_7 = "销售通话";
                    break;
                default:
            }
        }
        int v1_5 = new StringBuilder();
        v1_5.append(v3_7);
        v1_5.append("-");
        v1_5.append(v0_2);
        v1_5.append(".wav");
        return v1_5.toString();
    }

    public final void a()
    {
        int v0_0 = this.R;
        if (v0_0 != 0) {
            this.M.removeCallbacks(v0_0);
            this.R = 0;
        }
        return;
    }

    public final int b(float p2)
    {
        return ((int) ((p2 * this.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public final void d()
    {
        String v0_0 = this.k;
        this.U = v0_0;
        if (v0_0 == null) {
            android.util.Log.d("FloatingWindowService", "悬浮窗已经是最小化状态，无需切换");
            return;
        } else {
            this.i(0);
            String v0_1 = new StringBuilder("已自动最小化悬浮窗，保存的状态: ");
            v0_1.append(this.U);
            android.util.Log.d("FloatingWindowService", v0_1.toString());
            return;
        }
    }

    public final void e()
    {
        if ((this.j != null) && ((this.h != null) && (this.i != null))) {
            if (this.k == 0) {
                this.i(1);
                android.util.Log.d("FloatingWindowService", "分享时从最小化状态切换到1/4屏幕状态");
            }
            android.util.Log.d("FloatingWindowService", "分享模式：保持当前悬浮窗大小不变");
            return;
        }
        return;
    }

    public final void f()
    {
        this.a();
        Q.b v0_1 = new Q.b(15, this);
        this.R = v0_1;
        this.M.postDelayed(v0_1, 10000);
        return;
    }

    public final void g()
    {
        if (!this.L) {
            this.L = 1;
            String v1_3 = this.u;
            v1_3.d.clear();
            v1_3.a.b();
            String v1_5 = 0;
            this.V = 0;
            this.W = 0;
            android.util.Log.d("FloatingWindowService", "开始新录音，已清除总结缓存");
            this.v.setEnabled(0);
            this.w.setEnabled(1);
            this.B.setVisibility(8);
            this.E.setVisibility(0);
            this.j(1);
            this.Y = 0;
            this.Z = System.currentTimeMillis();
            String v3_10 = this.J;
            if (!v3_10.g) {
                i2.c v5_13 = "9316555a31774533bc3fbe87bcca5433.cJApkPi1Z8lKckPs".split("\\.");
                boolean v4_18 = v5_13[0];
                Y1.c v0_23 = v5_13[1];
                String v7_5 = ((new java.util.Date().getTime() / 1000) + 86400);
                int v9_3 = new java.util.Date().getTime();
                i2.c v5_19 = new java.util.HashMap();
                v5_19.put("api_key", v4_18);
                v5_19.put("exp", Long.valueOf(v7_5));
                v5_19.put("timestamp", Long.valueOf(v9_3));
                boolean v4_22 = new java.util.HashMap();
                v4_22.put("alg", "HS256");
                v4_22.put("sign_type", "SIGN");
                try {
                    String v7_11 = new U1.b(14);
                    v7_11.q(v5_19);
                    boolean v4_24 = v4_22.entrySet().iterator();
                } catch (Y1.c v0_1) {
                    android.util.Log.e("AiWebSocketManager", "Failed to generate token", v0_1);
                    Y1.c v0_3 = new okhttp3.Request$Builder();
                    boolean v4_2 = new StringBuilder("wss://open.bigmodel.cn/api/paas/v4/realtime?token=");
                    v4_2.append(v1_5);
                    Y1.c v0_4 = v0_3.url(v4_2.toString());
                    boolean v4_5 = new StringBuilder("Bearer ");
                    v4_5.append(v1_5);
                    v3_10.c = v3_10.b.newWebSocket(v0_4.addHeader("Authorization", v4_5.toString()).build(), v3_10.d);
                }
                while (v4_24.hasNext()) {
                    i2.c v5_22 = ((java.util.Map$Entry) v4_24.next());
                    int v9_5 = ((java.util.LinkedHashMap) v7_11.j);
                    if (v5_22.getValue() != null) {
                        v9_5.put(((String) v5_22.getKey()), v5_22.getValue());
                    } else {
                        v9_5.remove(v5_22.getKey());
                    }
                }
                v1_5 = v7_11.m(new U1.b(v0_23.getBytes("utf-8")));
            } else {
                android.util.Log.w("AiWebSocketManager", "Already connected");
            }
            if (this.K != null) {
                Y1.c v0_11;
                Y1.c v0_10 = this.P;
                if (v0_10 == null) {
                    v0_11 = k2.d.k;
                } else {
                    v0_11 = v0_10.f;
                }
                k2.e.a(v0_11);
                String v3_1 = v0_11.i;
                boolean v4_10;
                int v9_0 = v0_11.h;
                Y1.c v0_13 = new StringBuilder();
                v0_13.append("开始录音 - 角色: ");
                boolean v4_9 = this.P;
                if (!v4_9) {
                    v4_10 = "未知";
                } else {
                    v4_10 = v4_9.b;
                }
                v0_13.append(v4_10);
                v0_13.append(", 录音源: ");
                v0_13.append(v3_1);
                v0_13.append(" (");
                v0_13.append(v9_0);
                v0_13.append(")");
                android.util.Log.d("FloatingWindowService", v0_13.toString());
                this.K.startPhoneBridgeCustom(16000, 0, 16000, 1, v9_0, 5);
                Y1.c v0_16 = com.yunke.phonebridge.service.FloatingWindowService.c(this.P);
                boolean v4_17 = this.X.c(this, v0_16);
                if (!v4_17) {
                    android.util.Log.w("FloatingWindowService", "音频文件录制启动失败");
                } else {
                    i2.c v5_6 = new StringBuilder();
                    v5_6.append("音频文件录制已启动: ");
                    v5_6.append(v0_16);
                    android.util.Log.d("FloatingWindowService", v5_6.toString());
                }
                String v3_5;
                Y1.c v0_19 = this.u;
                StringBuilder v6_3 = new StringBuilder();
                v6_3.append("已启动录音 - ");
                v6_3.append(v3_1);
                if (!v4_17) {
                    v3_5 = "（仅AI分析）";
                } else {
                    v3_5 = "（同时保存文件）";
                }
                v6_3.append(v3_5);
                v0_19.e(new i2.c(4, v6_3.toString()));
            }
        }
        return;
    }

    public final void h()
    {
        if (this.L) {
            this.L = 0;
            if (!this.X.c) {
                android.util.Log.w("FloatingWindowService", "AudioFileManager未处于录制状态");
            } else {
                String v7_1;
                int v4_4 = (System.currentTimeMillis() - this.Z);
                android.os.RemoteException v1_5 = this.X;
                if (v1_5.c) {
                    v7_1 = v1_5.b;
                    try {
                        if ((v1_5.a instanceof java.io.FileOutputStream)) {
                            android.util.Log.d("AudioFileManager", "WAV header update skipped (MediaStore limitation)");
                            StringBuilder v9_5 = new StringBuilder("WAV recording stopped, file saved to: ");
                            v9_5.append(v7_1);
                            v9_5.append(", total bytes: ");
                            v9_5.append(v1_5.d);
                            android.util.Log.d("AudioFileManager", v9_5.toString());
                        } else {
                            android.util.Log.w("AudioFileManager", "Cannot update WAV header: not a file output stream");
                        }
                    } catch (String v6_4) {
                        android.util.Log.e("AudioFileManager", "Failed to stop recording properly", v6_4);
                    } catch (Throwable v0_2) {
                        v1_5.a();
                        throw v0_2;
                    }
                    v1_5.a();
                } else {
                    android.util.Log.w("AudioFileManager", "stopRecordingAndGetUri called but not recording");
                    v7_1 = 0;
                }
                this.Y = v7_1;
                android.os.RemoteException v1_10 = new StringBuilder("AudioFileManager.stopRecordingAndGetUri() 返回: ");
                v1_10.append(this.Y);
                android.util.Log.d("FloatingWindowService", v1_10.toString());
                if (this.Y == null) {
                    android.util.Log.e("FloatingWindowService", "音频文件录制失败: AudioFileManager返回null URI");
                    this.u.e(new i2.c(4, "音频文件保存失败"));
                } else {
                    android.os.RemoteException v1_16 = new StringBuilder("音频文件录制完成: ");
                    v1_16.append(this.Y);
                    v1_16.append(", 时长: ");
                    int v4_7 = (v4_4 / 1000);
                    v1_16.append(v4_7);
                    v1_16.append("秒");
                    android.util.Log.d("FloatingWindowService", v1_16.toString());
                    android.os.RemoteException v1_18 = this.u;
                    StringBuilder v9_8 = new StringBuilder("录音文件已保存，时长: ");
                    v9_8.append(v4_7);
                    v9_8.append("秒");
                    v1_18.e(new i2.c(4, v9_8.toString()));
                }
            }
            int v4_0 = 1;
            this.v.setEnabled(1);
            this.w.setEnabled(0);
            this.B.setVisibility(0);
            this.E.setVisibility(8);
            this.j(0);
            if (this.Y == null) {
                v4_0 = 0;
            }
            this.z.setEnabled(v4_0);
            android.os.RemoteException v1_2 = this.K;
            if (v1_2 != null) {
                try {
                    v1_2.stopPhoneBridge();
                } catch (android.os.RemoteException v1_3) {
                    android.util.Log.e("FloatingWindowService", "Failed to stop recording", v1_3);
                }
            }
            android.os.RemoteException v1_4 = this.J;
            okhttp3.WebSocket v3_0 = v1_4.c;
            if (v3_0 != null) {
                v3_0.close(1000, "User disconnect");
                v1_4.c = 0;
            }
            v1_4.g = 0;
        }
        return;
    }

    public final void i(int p4)
    {
        if (this.k != p4) {
            if ((p4 != 0) && (p4 != 3)) {
                this.a();
                this.S = 0;
                this.r.setAlpha(1065353216);
            }
            android.view.WindowManager$LayoutParams v1_0 = this.k;
            this.k = p4;
            this.l();
            if (p4 != 2) {
                if (v1_0 == 2) {
                    android.view.WindowManager$LayoutParams v1_1 = this.i;
                    v1_1.gravity = 8388661;
                    v1_1.x = 0;
                    v1_1.y = 100;
                }
            } else {
                android.view.WindowManager$LayoutParams v1_2 = this.i;
                v1_2.x = 0;
                v1_2.y = 0;
                v1_2.gravity = 8388659;
            }
            this.h.updateViewLayout(this.j, this.i);
            this.k();
            if (p4 == 0) {
                this.f();
            }
        }
        return;
    }

    public final void j(boolean p3)
    {
        androidx.cardview.widget.CardView v0 = this.r;
        if (v0 != null) {
            if (p3 == null) {
                v0.setCardBackgroundColor(-872415232);
                android.util.Log.d("FloatingWindowService", "最小化按钮恢复到正常状态UI");
            } else {
                v0.setCardBackgroundColor(-2147450880);
                android.util.Log.d("FloatingWindowService", "最小化按钮切换到录音状态UI（半透明绿色）");
                return;
            }
        }
        return;
    }

    public final void k()
    {
        android.widget.ImageButton v0_0 = this.k;
        if (v0_0 == null) {
            this.r.setVisibility(0);
            this.s.setVisibility(8);
            return;
        } else {
            if ((v0_0 == 1) || (v0_0 == 2)) {
                int v1_2;
                this.r.setVisibility(8);
                this.s.setVisibility(0);
                if (this.k != 2) {
                    v1_2 = 2131165334;
                } else {
                    v1_2 = 2131165335;
                }
                this.D.setImageResource(v1_2);
                return;
            } else {
                return;
            }
        }
    }

    public final void l()
    {
        android.view.WindowManager$LayoutParams v0_0 = this.k;
        if (v0_0 != null) {
            if (v0_0 == 1) {
                android.view.WindowManager$LayoutParams v0_4 = this.i;
                v0_4.width = ((int) (((double) this.l) * 4605200834963974390));
                v0_4.height = ((int) (((double) this.m) * 4600697235336603894));
                return;
            } else {
                if (v0_0 == 2) {
                    android.view.WindowManager$LayoutParams v0_1 = this.i;
                    v0_1.width = -1;
                    v0_1.height = -1;
                    return;
                } else {
                    if (v0_0 != 3) {
                        return;
                    }
                }
            }
        }
        this.i.width = this.b(1113587712);
        this.i.height = this.b(1113587712);
        return;
    }

    public final android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public final void onCreate()
    {
        super.onCreate();
        android.util.Log.d("FloatingWindowService", "FloatingWindowService onCreate");
        this.Q = this.getSharedPreferences("PhoneBridgePrefs", 0);
        this.h = ((android.view.WindowManager) this.getSystemService("window"));
        String v4_44 = new android.util.DisplayMetrics();
        this.h.getDefaultDisplay().getMetrics(v4_44);
        this.l = v4_44.widthPixels;
        this.m = v4_44.heightPixels;
        String v4_55 = new l2.b();
        v4_55.f = new StringBuilder();
        v4_55.g = 0;
        String v6_5 = 0;
        v4_55.h = 0;
        v4_55.e = this;
        v4_55.b = new okhttp3.OkHttpClient();
        v4_55.d = new l2.a(v4_55);
        this.J = v4_55;
        String v4_91 = new k2.c();
        v4_91.c = 0;
        v4_91.d = 0;
        this.X = v4_91;
        this.a0 = ((android.os.Vibrator) this.getSystemService("vibrator"));
        String v4_97 = new android.view.WindowManager$LayoutParams();
        this.i = v4_97;
        v4_97.type = 2038;
        v4_97.format = -3;
        v4_97.flags = 16777736;
        v4_97.gravity = 8388661;
        v4_97.x = 0;
        v4_97.y = 100;
        this.l();
        String v4_100 = android.view.LayoutInflater.from(this).inflate(2131427378, 0);
        this.j = v4_100;
        this.r = ((androidx.cardview.widget.CardView) v4_100.findViewById(2131231030));
        this.s = ((androidx.cardview.widget.CardView) this.j.findViewById(2131230935));
        this.t = ((androidx.recyclerview.widget.RecyclerView) this.j.findViewById(2131230873));
        this.v = ((android.widget.Button) this.j.findViewById(2131230836));
        this.w = ((android.widget.Button) this.j.findViewById(2131230837));
        this.x = ((android.widget.Button) this.j.findViewById(2131230838));
        this.y = ((android.widget.Button) this.j.findViewById(2131230825));
        this.z = ((android.widget.Button) this.j.findViewById(2131230834));
        this.A = ((android.widget.Button) this.j.findViewById(2131230828));
        this.B = ((android.widget.LinearLayout) this.j.findViewById(2131231161));
        this.C = ((android.widget.ImageButton) this.j.findViewById(2131230830));
        this.D = ((android.widget.ImageButton) this.j.findViewById(2131230829));
        this.E = ((android.widget.LinearLayout) this.j.findViewById(2131231129));
        this.F = this.j.findViewById(2131231128);
        this.G = ((android.widget.Spinner) this.j.findViewById(2131231138));
        this.H = ((android.widget.ImageButton) this.j.findViewById(2131230832));
        this.I = ((android.widget.TextView) this.j.findViewById(2131231257));
        String v4_43 = new Y1.c();
        v4_43.d = new java.util.ArrayList();
        v4_43.e = "面试官";
        v4_43.f = "参考答案";
        this.u = v4_43;
        this.t.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(1));
        this.t.setAdapter(this.u);
        String v4_48 = new android.view.animation.AlphaAnimation(1065353216, 0);
        v4_48.setDuration(600);
        v4_48.setRepeatMode(2);
        v4_48.setRepeatCount(-1);
        this.F.setAnimation(v4_48);
        String v4_50 = new java.util.ArrayList(k2.a.b);
        v4_50.add(new i2.a("custom", "自定义", "", "请总结这次对话的主要内容和要点。", "对话", "建议"));
        this.G.setAdapter(new e.c(this, 2131427440, v4_50));
        String v12_1 = this.Q.getString("custom_prompt", 0);
        if (v12_1 != null) {
            try {
                k2.d v7_29 = k2.d.valueOf(this.Q.getString("custom_audio_source", "VOICE_DOWNLINK"));
            } catch (IllegalArgumentException) {
                StringBuilder v8_8 = new StringBuilder("无效的录音源配置: ");
                v8_8.append(v7_29);
                v8_8.append(", 使用默认值");
                android.util.Log.w("FloatingWindowService", v8_8.toString());
                v7_29 = k2.d.k;
            }
            k2.a.c = new i2.a("custom", "自定义", v12_1, "请总结这次对话的主要内容和要点。", "对话", "建议", v7_29);
        }
        k2.d v7_33 = this.Q.getString("selected_role_id", 0);
        if (v7_33 != null) {
            if ("custom".equals(v7_33)) {
                v6_5 = k2.a.c;
                if (v6_5 != null) {
                    if (v6_5 == null) {
                        v6_5 = ((i2.a) k2.a.b.get(0));
                    }
                    this.P = v6_5;
                    String v4_53 = v4_50.indexOf(v6_5);
                    if (v4_53 >= null) {
                        this.G.setSelection(v4_53);
                    }
                    String v4_54 = this.P;
                    if (v4_54 != null) {
                        k2.e.a(v4_54.f);
                        android.util.Log.d("FloatingWindowService", "初始化录音源: ".concat(this.P.f.i));
                    }
                    this.I.setText(this.P.b);
                    j2.h v3_1 = this.J;
                    v3_1.a = this.P.c;
                    if ((v3_1.g) && (v3_1.c != null)) {
                        v3_1.a();
                    }
                    j2.h v3_2 = this.u;
                    String v4_67 = this.P;
                    String v4_68 = v4_67.e;
                    v3_2.e = v4_67.d;
                    v3_2.f = v4_68;
                    v3_2.a.b();
                    this.G.setOnItemSelectedListener(new j2.j(this));
                    j2.h v3_6 = this.j.findViewById(2131230913);
                    if (v3_6 != null) {
                        v3_6.setOnTouchListener(new j2.l(this, 0));
                    }
                    this.r.setOnTouchListener(new j2.l(this, 1));
                    this.H.setOnClickListener(new j2.a(this, 0));
                    this.C.setOnClickListener(new j2.a(this, 1));
                    this.D.setOnClickListener(new j2.a(this, 2));
                    this.v.setOnClickListener(new j2.a(this, 3));
                    this.w.setOnClickListener(new j2.a(this, 4));
                    this.x.setOnClickListener(new j2.a(this, 5));
                    this.z.setOnClickListener(new j2.a(this, 6));
                    this.A.setOnClickListener(new j2.a(this, 7));
                    this.y.setOnClickListener(new j2.a(this, 8));
                    this.h.addView(this.j, this.i);
                    this.k();
                    if (this.k == 0) {
                        this.f();
                    }
                    android.content.Intent v1_10 = new android.content.Intent("com.yunke.phonebridge.PHONE_BRIDGE");
                    v1_10.setPackage("com.yunke.phonebridge");
                    v1_10.putExtra("fromPackage", this.getPackageName());
                    this.bindService(v1_10, this.c0, 1);
                    return;
                }
            }
            v6_5 = ((i2.a) k2.a.a.get(v7_33));
        }
    }

    public final void onDestroy()
    {
        super.onDestroy();
        this.a();
        j2.h v0_3 = this.b0;
        if (v0_3 != null) {
            this.M.removeCallbacks(v0_3);
        }
        if (this.L) {
            this.h();
        }
        j2.h v0_5 = this.K;
        if (v0_5 != null) {
            try {
                v0_5.unregisterCallback(this.d0);
            } catch (j2.h v0_0) {
                android.util.Log.e("FloatingWindowService", "Failed to unregister callback", v0_0);
            }
            this.unbindService(this.c0);
        }
        j2.h v0_2 = this.j;
        if (v0_2 != null) {
            android.view.WindowManager v1_2 = this.h;
            if (v1_2 != null) {
                v1_2.removeView(v0_2);
            }
        }
        return;
    }
}
