package com.yunke.lib_call.remote;
public final class RemoteSessionManager implements iu3 {
    public static final com.yunke.lib_call.remote.RemoteSessionManager a;
    public static final kotlinx.coroutines.flow.MutableStateFlow b;
    public static final kotlinx.coroutines.flow.StateFlow c;
    public static final kotlinx.coroutines.flow.MutableStateFlow d;
    public static final kotlinx.coroutines.flow.StateFlow e;
    public static final kotlinx.coroutines.CoroutineScope f;
    public static ku3 g;
    public static final android.os.Handler h;
    public static s70 i;
    public static String j;
    public static int k;
    public static int l;
    public static final java.util.concurrent.atomic.AtomicLong m;
    public static final java.util.concurrent.atomic.AtomicBoolean n;
    public static String o;
    public static cu3 p;
    public static volatile boolean q;
    public static cu3 r;
    public static cu3 s;
    public static u42 t;
    public static int u;

    static RemoteSessionManager()
    {
        com.yunke.lib_call.remote.RemoteSessionManager.a = new com.yunke.lib_call.remote.RemoteSessionManager();
        java.util.concurrent.atomic.AtomicBoolean v0_6 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Idle.a);
        com.yunke.lib_call.remote.RemoteSessionManager.b = v0_6;
        com.yunke.lib_call.remote.RemoteSessionManager.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_6);
        java.util.concurrent.atomic.AtomicLong v2_1 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Long.valueOf(0));
        com.yunke.lib_call.remote.RemoteSessionManager.d = v2_1;
        com.yunke.lib_call.remote.RemoteSessionManager.e = kotlinx.coroutines.flow.FlowKt.asStateFlow(v2_1);
        com.yunke.lib_call.remote.RemoteSessionManager.f = ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0));
        com.yunke.lib_call.remote.RemoteSessionManager.h = new android.os.Handler(android.os.Looper.getMainLooper());
        com.yunke.lib_call.remote.RemoteSessionManager.k = -1;
        com.yunke.lib_call.remote.RemoteSessionManager.m = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.lib_call.remote.RemoteSessionManager.n = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    private RemoteSessionManager()
    {
        return;
    }

    public static void a()
    {
        boolean v0_0 = com.yunke.lib_call.remote.RemoteSessionManager.g;
        if (v0_0) {
            String v2_0 = v0_0.e;
            String v3_0 = v0_0.d;
            int v5_0 = 1;
            int v6 = 0;
            try {
                long v7_3;
                long v7_11 = v0_0.c;
            } catch (long v7_0) {
                ec4.n("检查连接状态异常: ", v7_0.getMessage(), "RemoteMqttManager");
                v7_3 = 0;
                if ((v3_0.get()) && (v7_3 == 0)) {
                    com.yunke.lib_common.util.LogUtil.w("RemoteMqttManager", "检测到连接状态不一致，实际已断开");
                    v3_0.set(0);
                }
                if (v7_3 == 0) {
                    if (!v2_0.get()) {
                        long v7_7;
                        com.yunke.lib_common.util.LogUtil.w("RemoteMqttManager", "MQTT未连接，触发重连");
                        if (v0_0.h <= 0) {
                            v7_7 = 9223372036854775807;
                        } else {
                            v7_7 = ((android.os.SystemClock.elapsedRealtime() - v0_0.h) / 1000);
                        }
                        if (v7_7 >= 120) {
                            v0_0.f.set(0);
                        }
                        v0_0.b();
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("RemoteMqttManager", "MQTT正在连接中");
                    }
                }
                if (!v0_0.f()) {
                    try {
                        boolean v0_1 = v0_0.c;
                    } catch (Exception) {
                        boolean v0_3 = v3_0.get();
                        String v2_1 = v2_0.get();
                        boolean v0_4 = s12.o("isConnected=", v0_3, ", clientConnected=", v6, ", isConnecting=");
                        v0_4.append(v2_1);
                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "MQTT连接检查: ".concat(v0_4.toString()));
                    }
                    if ((!v0_1) || (v0_1.isConnected() != 1)) {
                        v5_0 = 0;
                    }
                    v6 = v5_0;
                }
                return;
            }
            if ((v7_11 == 0) || (v7_11.isConnected() != 1)) {
            } else {
                v7_3 = 1;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "MQTT服务未启动，尝试启动");
            com.yunke.lib_call.remote.RemoteSessionManager.n();
            return;
        }
    }

    public static void b()
    {
        boolean v0_0 = com.yunke.lib_call.remote.RemoteSessionManager.o;
        if (!v0_0) {
            v0_0 = p70.o;
        }
        if (v0_0) {
            int v3_0;
            com.yunke.lib_common.util.SharedManage.INSTANCE.setTaskIgnoreCommonPrompt(v0_0, 0);
            int v3_2 = p70.b;
            if (v3_2 == 0) {
                v3_0 = 0;
            } else {
                v3_0 = v3_2.getTaskId();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v3_0, v0_0)) {
                p70.x(0);
            }
        }
        com.yunke.lib_call.remote.RemoteSessionManager.o = 0;
        p70.o = 0;
        p70.p = 0;
        p70.q = 0;
        p70.r = 0;
        return;
    }

    public static String c()
    {
        int v0_3 = ((mu3) com.yunke.lib_call.remote.RemoteSessionManager.b.getValue());
        if (!(v0_3 instanceof com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active)) {
            return 0;
        } else {
            return ((com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active) v0_3).b.a();
        }
    }

    public static boolean d()
    {
        return (com.yunke.lib_call.remote.RemoteSessionManager.b.getValue() instanceof com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active);
    }

    public static boolean e()
    {
        int v0_4 = ((mu3) com.yunke.lib_call.remote.RemoteSessionManager.b.getValue());
        if ((!(v0_4 instanceof com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active)) || (((com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active) v0_4).b != lu3.b)) {
            return 0;
        } else {
            return 1;
        }
    }

    public static void i(String p12, String p13, String p14, String p15)
    {
        ku3 v0 = com.yunke.lib_call.remote.RemoteSessionManager.g;
        if (v0 != null) {
            boolean v2 = com.yunke.lib_call.remote.RemoteSessionManager.d();
            if (!p15) {
                p15 = p70.i();
            }
            v0.m(com.yunke.lib_call.remote.CallState.IDLE, v2, p15, com.yunke.lib_call.remote.RemoteSessionManager.j, ((Number) com.yunke.lib_call.remote.RemoteSessionManager.d.getValue()).longValue(), com.yunke.lib_call.remote.RemoteSessionManager.c(), p12, p13, p14, Boolean.valueOf(tm2.Y(0)));
        }
        return;
    }

    public static void j()
    {
        if (com.yunke.lib_call.remote.RemoteSessionManager.d()) {
            com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "通话断开但仍处接管态，本地自愈复位接管");
            j61 v0_11 = com.yunke.lib_call.remote.RemoteSessionManager.e();
            com.yunke.lib_call.remote.RemoteSessionManager.j = 0;
            com.yunke.lib_call.remote.RemoteSessionManager.b.setValue(com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Idle.a);
            android.os.Handler v2_1 = com.yunke.lib_call.remote.RemoteSessionManager.p;
            if (v2_1 != null) {
                v2_1.e();
            }
            com.yunke.lib_call.remote.RemoteSessionManager.p = 0;
            android.os.Handler v2_2 = com.yunke.lib_call.remote.RemoteSessionManager.g;
            if (v2_2 != null) {
                v2_2.n(0);
            }
            android.os.Handler v2_3 = com.yunke.lib_call.remote.RemoteSessionManager.g;
            if (v2_3 != null) {
                v2_3.r(0);
            }
            if (v0_11 != null) {
                com.yunke.lib_call.remote.RemoteSessionManager.m(1);
            }
            com.yunke.lib_call.remote.RemoteSessionManager.h.post(new j61(25));
        }
        String v11 = com.yunke.lib_call.remote.RemoteSessionManager.o;
        int v3_2 = com.yunke.lib_call.remote.RemoteSessionManager.g;
        if (v3_2 != 0) {
            String v12;
            boolean v5 = com.yunke.lib_call.remote.RemoteSessionManager.d();
            long v8 = ((Number) com.yunke.lib_call.remote.RemoteSessionManager.d.getValue()).longValue();
            String v10 = com.yunke.lib_call.remote.RemoteSessionManager.c();
            if ((v11 != null) && (v11.length() != 0)) {
                v12 = "ended";
            } else {
                v12 = 0;
            }
            v3_2.m(com.yunke.lib_call.remote.CallState.IDLE, v5, 0, com.yunke.lib_call.remote.RemoteSessionManager.j, v8, v10, v11, v12, 0, Boolean.valueOf(tm2.Y(0)));
        }
        return;
    }

    public static void k()
    {
        boolean v0_1;
        boolean v0_3 = hy.a.ordinal();
        if (v0_3 == 1) {
            v0_1 = com.yunke.lib_call.remote.CallState.DIALING;
        } else {
            if (v0_3 == 2) {
                v0_1 = com.yunke.lib_call.remote.CallState.RINGING;
            } else {
                if (v0_3 == 3) {
                    v0_1 = com.yunke.lib_call.remote.CallState.CONNECTED;
                } else {
                    v0_1 = com.yunke.lib_call.remote.CallState.IDLE;
                }
            }
        }
        String v10;
        com.yunke.lib_call.remote.CallState v2 = v0_1;
        String v9 = com.yunke.lib_call.remote.RemoteSessionManager.o;
        if ((v9 != null) && (v9.length() != 0)) {
            v10 = v2.getValue();
        } else {
            v10 = 0;
        }
        ku3 v1_2 = com.yunke.lib_call.remote.RemoteSessionManager.g;
        if (v1_2 != null) {
            v1_2.m(v2, com.yunke.lib_call.remote.RemoteSessionManager.d(), p70.i(), com.yunke.lib_call.remote.RemoteSessionManager.j, ((Number) com.yunke.lib_call.remote.RemoteSessionManager.d.getValue()).longValue(), com.yunke.lib_call.remote.RemoteSessionManager.c(), v9, v10, 0, Boolean.valueOf(tm2.Y(0)));
        }
        return;
    }

    public static void l(byte[] p5)
    {
        if (com.yunke.lib_call.remote.RemoteSessionManager.d()) {
            ku3 v0_1 = com.yunke.lib_call.remote.RemoteSessionManager.g;
            if ((v0_1 != null) && (v0_1.f())) {
                String v1_6 = v0_1.s;
                if ((v1_6 == null) || (v1_6.a != bu3.b)) {
                    byte[] v5_1 = jg4.Q(System.currentTimeMillis(), v0_1.k.incrementAndGet(), p5);
                    String v1_2 = v0_1.b;
                    v1_2.getClass();
                    java.util.concurrent.ExecutorService v2_3 = new StringBuilder("yunke/remote/");
                    v2_3.append(v1_2);
                    v2_3.append("/audio/up");
                    v0_1.g(v2_3.toString(), v5_1);
                } else {
                    v0_1.v.execute(new br(v0_1, v1_6, p5, 11));
                    return;
                }
            }
        }
        return;
    }

    public static void m(boolean p3)
    {
        android.content.Context v0_1 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        if (v0_1 != null) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.setAction("action_is_open_call");
            v1_1.putExtra("intent_boolean", p3);
            v1_1.setClass(v0_1, com.yunke.lib_call.service.CallingService);
            v0_1.startForegroundService(v1_1);
        }
        return;
    }

    public static void n()
    {
        if (com.yunke.lib_call.remote.RemoteSessionManager.g == null) {
            vu3 v0_7 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
            if ((v0_7 != null) && (v0_7.length() != 0)) {
                android.content.Context v2_1 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                if (v2_1 != null) {
                    com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "启动远程接管服务, userId=".concat(v0_7));
                    com.yunke.lib_call.remote.RemoteSessionManager.b.setValue(com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Connecting.a);
                    ku3 v1_3 = new ku3(v2_1, v0_7);
                    v1_3.w = com.yunke.lib_call.remote.RemoteSessionManager.a;
                    v1_3.b();
                    com.yunke.lib_call.remote.RemoteSessionManager.g = v1_3;
                    vu3.a.g();
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.e("RemoteSessionManager", "Context 为空，无法启动远程服务");
                    return;
                }
            } else {
                com.yunke.lib_common.util.LogUtil.e("RemoteSessionManager", "用户未登录，无法启动远程服务");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "服务已启动");
            return;
        }
    }

    public static void o()
    {
        com.yunke.lib_call.remote.RemoteSessionManager.q = 0;
        ku3 v1_2 = com.yunke.lib_call.remote.RemoteSessionManager.r;
        if (v1_2 != null) {
            v1_2.e();
        }
        com.yunke.lib_call.remote.RemoteSessionManager.r = 0;
        ku3 v2_1 = com.yunke.lib_call.remote.RemoteSessionManager.s;
        if (v2_1 != null) {
            v2_1.e();
        }
        com.yunke.lib_call.remote.RemoteSessionManager.s = 0;
        com.yunke.lib_call.remote.RemoteSessionManager.t = 0;
        com.yunke.lib_call.remote.RemoteSessionManager.u = 0;
        ku3 v2_0 = com.yunke.lib_call.remote.RemoteSessionManager.g;
        if (v2_0 != null) {
            v2_0.o(0, 0);
        }
        if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
            ku3 v1_1 = com.yunke.lib_call.remote.RemoteSessionManager.g;
            if (v1_1 != null) {
                v1_1.r(0);
            }
        }
        return;
    }

    public final void f(int p4, byte[] p5)
    {
        p5.getClass();
        if (com.yunke.lib_call.remote.RemoteSessionManager.d()) {
            String v3_4 = com.yunke.lib_call.remote.RemoteSessionManager.k;
            if ((v3_4 >= null) && (p4 != (v3_4 + 1))) {
                String v3_6 = ((p4 - v3_4) - 1);
                if (v3_6 > null) {
                    String v0_1 = (com.yunke.lib_call.remote.RemoteSessionManager.l + v3_6);
                    com.yunke.lib_call.remote.RemoteSessionManager.l = v0_1;
                    StringBuilder v1_1 = new StringBuilder("音频丢包: ");
                    v1_1.append(v3_6);
                    v1_1.append(" 包, 累计: ");
                    v1_1.append(v0_1);
                    com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v1_1.toString());
                }
            }
            com.yunke.lib_call.remote.RemoteSessionManager.k = p4;
            String v3_3 = com.yunke.lib_call.remote.RemoteSessionManager.i;
            if (v3_3 != null) {
                v3_3.invoke(p5);
            }
        }
        return;
    }

    public final void g(com.yunke.lib_call.remote.RemoteCommandData p38)
    {
        if ((p38.getCmd() != com.yunke.lib_call.remote.CommandType.HEARTBEAT) && (p38.getCmd() != com.yunke.lib_call.remote.CommandType.HEARTBEAT_ECHO)) {
            String v0_1 = p38.getCmd();
            String v1_24 = new StringBuilder("onCommandReceived  收到PC指令: ");
            v1_24.append(v0_1);
            com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v1_24.toString());
        }
        String v1_46 = nu3.$EnumSwitchMapping$1;
        int v9_4 = "Unknown-PC";
        switch (v1_46[p38.getCmd().ordinal()]) {
            case 1:
                String v0_236 = p38.getPcId();
                if (v0_236 != null) {
                    v9_4 = v0_236;
                }
                String v0_238;
                if (!p38.isTempTakeover()) {
                    v0_238 = lu3.a;
                } else {
                    v0_238 = lu3.b;
                }
                String v1_102 = v0_238;
                String v0_240 = p38.getAudioCodec();
                com.yunke.lib_call.remote.CommandType v3_52 = p38.getSampleRate();
                android.content.Context v10_9 = p38.getFrameDurationMs();
                String v0_241 = qq0.m("PC请求接管: ", v9_4, ", audioCodec=", v0_240, ", sampleRate=");
                v0_241.append(v3_52);
                v0_241.append(", frameDurationMs=");
                v0_241.append(v10_9);
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", v0_241.toString());
                if (com.yunke.lib_call.remote.RemoteSessionManager.q) {
                    com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "接管前先停止监听");
                    com.yunke.lib_call.remote.RemoteSessionManager.o();
                }
                com.yunke.lib_call.remote.RemoteSessionManager.j = v9_4;
                com.yunke.lib_call.remote.RemoteSessionManager.k = -1;
                com.yunke.lib_call.remote.RemoteSessionManager.l = 0;
                com.yunke.lib_call.remote.RemoteSessionManager.n.set(0);
                com.yunke.lib_call.remote.RemoteSessionManager.b.setValue(new com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Active(v9_4, v1_102));
                if (b30.e != null) {
                    ec4.w("坐席已接管，停止排队保活 queueId=", b30.d, "CallCenterAgentRequester");
                }
                b30.b();
                if (v1_102 != lu3.b) {
                    String v0_254 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                    if (v0_254 != null) {
                        com.yunke.lib_call.remote.CommandType v3_57 = new android.content.Intent();
                        v3_57.setAction("action_remote_suspend_ai");
                        v3_57.putExtra("intent_boolean", 1);
                        v3_57.setClass(v0_254, com.yunke.lib_call.service.CallingService);
                        v0_254.startForegroundService(v3_57);
                    }
                } else {
                    com.yunke.lib_call.remote.RemoteSessionManager.m(0);
                }
                String v0_255 = com.yunke.lib_call.remote.RemoteSessionManager.p;
                if (v0_255 != null) {
                    v0_255.e();
                }
                String v0_257;
                com.yunke.lib_call.remote.CommandType v3_59 = new cu3();
                if (!p38.isOpusCodec()) {
                    v0_257 = bu3.a;
                } else {
                    v0_257 = bu3.b;
                }
                int v8_0;
                v3_59.d(v0_257, p38.getSampleRate(), p38.getFrameDurationMs());
                String v0_2 = p38.getOpusHeader();
                if (v0_2 == null) {
                    v8_0 = 0;
                } else {
                    v8_0 = 0;
                    try {
                        String v0_3 = android.util.Base64.decode(v0_2, 0);
                        v0_3.getClass();
                        v3_59.f(v0_3);
                    } catch (String v0_4) {
                        ec4.n("解码 OpusHead Base64 失败: ", v0_4.getMessage(), "RemoteAudioCodec");
                    }
                }
                com.yunke.lib_call.remote.RemoteSessionManager.p = v3_59;
                String v0_6 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_6 != null) {
                    v0_6.n(v3_59);
                }
                String v0_8;
                String v0_7 = com.yunke.lib_call.remote.RemoteSessionManager.p;
                if (v0_7 == null) {
                    v0_8 = 0;
                } else {
                    v0_8 = v0_7.a;
                }
                com.yunke.lib_call.remote.CommandType v3_1 = new StringBuilder("音频编解码器已初始化: ");
                v3_1.append(v0_8);
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", v3_1.toString());
                String v0_10 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_10 != null) {
                    v0_10.r(1);
                }
                boolean v13_0;
                com.yunke.lib_call.remote.RemoteSessionManager.h.post(new h51(v9_4, 5));
                String v0_13 = com.yunke.lib_call.remote.RemoteSessionManager.p;
                if (v0_13 == null) {
                    v13_0 = 0;
                } else {
                    String v0_14 = v0_13.l;
                    if (v0_14 == null) {
                    } else {
                        v13_0 = android.util.Base64.encodeToString(v0_14, 2);
                    }
                }
                String v0_15 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_15 != null) {
                    String v1_0 = v1_102.a();
                    String v2_5 = new org.json.JSONObject();
                    v2_5.put("type", "status");
                    v2_5.put("isTakeover", 1);
                    v2_5.put("msg", "接管成功");
                    v2_5.put("timestamp", System.currentTimeMillis());
                    if (v13_0) {
                        v2_5.put("opusHeader", v13_0);
                    }
                    if (v1_0 != null) {
                        v2_5.put("takeoverMode", v1_0);
                    }
                    boolean v13_1;
                    String v1_1 = v2_5.toString();
                    v1_1.getClass();
                    String v2_6 = v0_15.b;
                    v2_6.getClass();
                    com.yunke.lib_call.remote.CommandType v3_9 = new StringBuilder("yunke/remote/");
                    v3_9.append(v2_6);
                    v3_9.append("/status");
                    String v2_8 = v3_9.toString();
                    String v1_2 = v1_1.getBytes(kotlin.text.Charsets.UTF_8);
                    v1_2.getClass();
                    v0_15.g(v2_8, v1_2);
                    if (!v13_0) {
                        v13_1 = v8_0;
                    } else {
                        v13_1 = 1;
                    }
                    String v0_19 = new StringBuilder("发送接管确认: success=true, hasOpusHeader=");
                    v0_19.append(v13_1);
                    com.yunke.lib_common.util.LogUtil.i("RemoteMqttManager", v0_19.toString());
                }
                com.yunke.lib_call.remote.RemoteSessionManager.k();
                return;
            case 2:
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "PC释放接管");
                String v0_231 = com.yunke.lib_call.remote.RemoteSessionManager.e();
                com.yunke.lib_call.remote.RemoteSessionManager.j = 0;
                com.yunke.lib_call.remote.RemoteSessionManager.b.setValue(com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Idle.a);
                String v1_96 = com.yunke.lib_call.remote.RemoteSessionManager.p;
                if (v1_96 != null) {
                    v1_96.e();
                }
                com.yunke.lib_call.remote.RemoteSessionManager.p = 0;
                String v1_97 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v1_97 != null) {
                    v1_97.n(0);
                }
                String v1_98 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v1_98 != null) {
                    v1_98.r(0);
                }
                if (v0_231 != null) {
                    com.yunke.lib_call.remote.RemoteSessionManager.m(1);
                }
                com.yunke.lib_common.util.LogUtil.w("CallCenterAgentRequester", "坐席交回AI，复位转人工入队标记，允许二次转人工");
                b30.b();
                b30.d = 0;
                b30.c.set(0);
                un4.a = 0;
                com.yunke.lib_call.remote.RemoteSessionManager.h.post(new j61(25));
                String v0_235 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_235 == null) {
                } else {
                    v0_235.h(com.yunke.lib_call.remote.CommandType.RELEASE, 1, "已释放");
                }
                break;
            case 3:
                String v0_209 = p38.getPcId();
                if (v0_209 != null) {
                    v9_4 = v0_209;
                }
                String v0_210 = p38.getAudioCodec();
                String v1_85 = p38.getSampleRate();
                com.yunke.lib_call.remote.CommandType v3_46 = p38.getFrameDurationMs();
                String v0_211 = qq0.m("PC请求监听: ", v9_4, ", audioCodec=", v0_210, ", sampleRate=");
                v0_211.append(v1_85);
                v0_211.append(", frameDurationMs=");
                v0_211.append(v3_46);
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", v0_211.toString());
                if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
                    String v0_215;
                    com.yunke.lib_call.remote.RemoteSessionManager.j = v9_4;
                    if (!p38.isOpusCodec()) {
                        v0_215 = bu3.a;
                    } else {
                        v0_215 = bu3.b;
                    }
                    String v1_86 = com.yunke.lib_call.remote.RemoteSessionManager.r;
                    if (v1_86 != null) {
                        v1_86.e();
                    }
                    String v1_87 = com.yunke.lib_call.remote.RemoteSessionManager.s;
                    if (v1_87 != null) {
                        v1_87.e();
                    }
                    String v1_89 = new cu3();
                    v1_89.d(v0_215, p38.getSampleRate(), p38.getFrameDurationMs());
                    com.yunke.lib_call.remote.RemoteSessionManager.r = v1_89;
                    String v1_91 = new cu3();
                    v1_91.d(v0_215, p38.getSampleRate(), p38.getFrameDurationMs());
                    com.yunke.lib_call.remote.RemoteSessionManager.s = v1_91;
                    String v0_217 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_217 != null) {
                        v0_217.o(com.yunke.lib_call.remote.RemoteSessionManager.r, v1_91);
                    }
                    com.yunke.lib_call.remote.RemoteSessionManager.q = 1;
                    String v0_218 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_218 != null) {
                        v0_218.r(1);
                    }
                    String v0_222;
                    String v0_220 = com.yunke.lib_call.remote.RemoteSessionManager.r;
                    if (v0_220 == null) {
                        v0_222 = 0;
                    } else {
                        String v0_221 = v0_220.l;
                        if (v0_221 == null) {
                        } else {
                            v0_222 = android.util.Base64.encodeToString(v0_221, 2);
                        }
                    }
                    String v1_92 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v1_92 != null) {
                        v1_92.j("监听已开启", v0_222, 1);
                    }
                    boolean v13_9;
                    String v0_223 = com.yunke.lib_call.remote.RemoteSessionManager.r;
                    if (v0_223 == null) {
                        v13_9 = 0;
                    } else {
                        v13_9 = v0_223.a;
                    }
                    String v0_226 = new StringBuilder("监听已开启: codec=");
                    v0_226.append(v13_9);
                    com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", v0_226.toString());
                    com.yunke.lib_call.remote.RemoteSessionManager.k();
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "当前正在接管，拒绝监听请求");
                    String v0_229 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_229 == null) {
                    } else {
                        v0_229.j("正在接管中，无法监听", 0, 0);
                        return;
                    }
                }
            case 4:
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "PC停止监听");
                com.yunke.lib_call.remote.RemoteSessionManager.o();
                String v0_208 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_208 == null) {
                } else {
                    v0_208.h(com.yunke.lib_call.remote.CommandType.LISTEN_STOP, 1, "监听已停止");
                    return;
                }
            case 5:
                String v0_203 = p38.getPhone();
                if ((v0_203 != null) && (v0_203.length() != 0)) {
                    com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "PC请求拨号: ".concat(v0_203));
                    String v1_81 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                    if (v1_81 != null) {
                        String v2_53 = new android.content.Intent(v1_81, com.yunke.lib_call.service.CallingService);
                        v2_53.setAction("action_check_phone");
                        v2_53.putExtra("intent_number", v0_203);
                        v1_81.startForegroundService(v2_53);
                    }
                    String v0_205 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_205 == null) {
                    } else {
                        v0_205.h(com.yunke.lib_call.remote.CommandType.DIAL, 1, "拨号中...");
                        return;
                    }
                } else {
                    String v0_206 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_206 == null) {
                    } else {
                        v0_206.h(com.yunke.lib_call.remote.CommandType.DIAL, 0, "电话号码为空");
                        return;
                    }
                }
            case 6:
                com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC请求挂断 handleHangup");
                q40.H(2, "action_call_end", 0, "ACTION_CALL_END=PC请求挂断");
                String v0_202 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_202 == null) {
                } else {
                    v0_202.h(com.yunke.lib_call.remote.CommandType.HANGUP, 1, "挂断中...");
                    return;
                }
            case 7:
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "PC请求接听");
                String v0_197 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                if (v0_197 != null) {
                    String v1_73 = new android.content.Intent(v0_197, com.yunke.lib_call.service.CallingService);
                    v1_73.setAction("action_answer");
                    v0_197.startForegroundService(v1_73);
                }
                String v0_198 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_198 == null) {
                } else {
                    v0_198.h(com.yunke.lib_call.remote.CommandType.ANSWER, 1, "接听中...");
                    return;
                }
            case 8:
            case 9:
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "PC请求状态");
                com.yunke.lib_call.remote.RemoteSessionManager.k();
                return;
            case 10:
                String v0_192 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_192 == null) {
                } else {
                    v0_192.i();
                    return;
                }
            case 11:
                String v0_186 = p38.getTimestamp();
                if (v0_186 <= 0) {
                } else {
                    com.yunke.lib_call.remote.CommandType v3_43 = (System.currentTimeMillis() - v0_186);
                    String v0_189 = (v3_43 / 2);
                    com.yunke.lib_call.remote.RemoteSessionManager.d.setValue(Long.valueOf(v0_189));
                    if (com.yunke.lib_call.remote.RemoteSessionManager.d()) {
                        wu3.g.post(new qj2(v0_189, 1));
                    }
                    if (v0_189 < 300) {
                    } else {
                        String v0_190 = ec4.f(v0_189, "网络延迟偏高: ", "ms (RTT: ");
                        v0_190.append(v3_43);
                        v0_190.append("ms)");
                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v0_190.toString());
                        return;
                    }
                }
            case 12:
                int v8_32;
                String v0_177 = p38.getDate();
                String v1_66 = p38.getPath();
                com.yunke.lib_call.remote.CommandType v3_37 = new StringBuilder("PC请求获取日志: date=");
                v3_37.append(v0_177);
                v3_37.append(", path=");
                v3_37.append(v1_66);
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", v3_37.toString());
                fu3.d = new m63(6);
                String v0_183 = p38.getDate();
                String v1_68 = p38.getPath();
                if (!fu3.b.get()) {
                    v8_32 = 1;
                    new Thread(new ms2(1, v0_183, v1_68)).start();
                } else {
                    fu3.d("日志传输正在进行中");
                    v8_32 = 1;
                }
                String v0_185 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_185 == null) {
                } else {
                    v0_185.h(com.yunke.lib_call.remote.CommandType.GET_LOG, v8_32, "开始传输日志");
                    return;
                }
            case 13:
                int v8_31;
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "PC请求取消日志传输");
                if (!fu3.b.get()) {
                    v8_31 = 1;
                } else {
                    v8_31 = 1;
                    fu3.c.set(1);
                    com.yunke.lib_common.util.LogUtil.i("RemoteLogTransfer", "取消日志传输");
                }
                String v0_176 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_176 == null) {
                } else {
                    v0_176.h(com.yunke.lib_call.remote.CommandType.CANCEL_LOG, v8_31, "已取消");
                    return;
                }
            case 14:
                kotlinx.coroutines.CoroutineScope v4_30 = p38.getPhone();
                String v0_153 = p38.getTaskId();
                if (v0_153 == null) {
                    v0_153 = s12.d(System.currentTimeMillis(), "remote_");
                }
                int v9_7 = v0_153;
                if ((v4_30 != null) && (v4_30.length() != 0)) {
                    if (tm2.Y(0)) {
                        if (v2.a) {
                            String v1_59;
                            String v0_158 = p38.isCustomPromptEnabled();
                            if (v0_158 == null) {
                                v1_59 = 0;
                            } else {
                                v1_59 = p38.getPrompt();
                                if ((v1_59 == null) || (kotlin.text.StringsKt.isBlank(v1_59))) {
                                }
                            }
                            com.yunke.lib_call.remote.CommandType v3_32 = p38.getGreeting();
                            if ((v3_32 == null) || (kotlin.text.StringsKt.isBlank(v3_32))) {
                                v3_32 = 0;
                            }
                            boolean v13_7;
                            com.yunke.lib_call.remote.RemoteSessionManager.o = v9_7;
                            p70.o = v9_7;
                            p70.p = v1_59;
                            p70.q = v0_158;
                            if ((v3_32 == null) || (kotlin.text.StringsKt.isBlank(v3_32))) {
                                v13_7 = 0;
                            } else {
                                v13_7 = v3_32;
                            }
                            int v6_13;
                            p70.r = v13_7;
                            com.yunke.lib_common.util.SharedManage.INSTANCE.setTaskIgnoreCommonPrompt(v9_7, v0_158);
                            int v5_26 = new com.yunke.module_api.bean.TaskDetailBean(v4_30, "", "", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32760, 0);
                            v5_26.setTaskId(v9_7);
                            v5_26.setId(v9_7);
                            if (v1_59 == null) {
                                v6_13 = 0;
                            } else {
                                v6_13 = v1_59.length();
                            }
                            String v1_61;
                            if (v1_59 == null) {
                                v1_61 = "";
                            } else {
                                v1_61 = kotlin.text.StringsKt.take(v1_59, 200);
                                if (v1_61 == null) {
                                }
                            }
                            boolean v13_8;
                            if (v3_32 == null) {
                                v13_8 = 0;
                            } else {
                                v13_8 = v3_32.length();
                            }
                            com.yunke.lib_call.remote.CommandType v3_34;
                            if (v3_32 == null) {
                                v3_34 = "";
                            } else {
                                v3_34 = kotlin.text.StringsKt.take(v3_32, 100);
                                if (v3_34 == null) {
                                }
                            }
                            m84 v7_16 = qq0.m("PC下发AI任务: taskId=", v9_7, ", phone=", v4_30, ", useCustomPrompt=");
                            v7_16.append(v0_158);
                            v7_16.append(", promptLen=");
                            v7_16.append(v6_13);
                            v7_16.append(", prompt=");
                            qq0.v(v7_16, v1_61, ", greetingLen=", v13_8, ", greeting=");
                            v7_16.append(v3_34);
                            com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", v7_16.toString());
                            g2.j0(v5_26);
                            String v1_62 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                            if (v1_62 == null) {
                            } else {
                                String v2_41 = com.yunke.lib_call.remote.CallState.DIALING;
                                v1_62.m(v2_41, com.yunke.lib_call.remote.RemoteSessionManager.d(), v4_30, com.yunke.lib_call.remote.RemoteSessionManager.j, ((Number) com.yunke.lib_call.remote.RemoteSessionManager.d.getValue()).longValue(), com.yunke.lib_call.remote.RemoteSessionManager.c(), v9_7, v2_41.getValue(), 0, Boolean.TRUE);
                                return;
                            }
                        } else {
                            com.yunke.lib_call.remote.RemoteSessionManager.i(v9_7, "blocked", "ai_not_open", v4_30);
                            return;
                        }
                    } else {
                        com.yunke.lib_call.remote.RemoteSessionManager.i(v9_7, "blocked", "not_in_takeover_time", v4_30);
                        return;
                    }
                } else {
                    com.yunke.lib_call.remote.RemoteSessionManager.i(v9_7, "failed", "phone_empty", v4_30);
                    return;
                }
            case 15:
                com.yunke.lib_call.remote.CommandType v3_29;
                String v0_144 = wy3.k;
                String v1_54 = g2.E();
                if (v0_144 == null) {
                    v3_29 = "ordinary";
                } else {
                    v3_29 = "scheduled";
                }
                ec4.p("[远程指令] PAUSE_TASK 受理  scheduledRunning=", "RemoteSessionManager", v0_144);
                if (v0_144 == null) {
                } else {
                    String v0_147 = g2.b.size();
                    String v1_55 = qq0.m("[远程指令] PAUSE_TASK 受理：定时态 activeTaskId=", v1_54, " taskType=", v3_29, " queue=");
                    v1_55.append(v0_147);
                    com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v1_55.toString());
                    g2.o0("remote_pause_task", 0);
                    String v0_151 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_151 != null) {
                        v0_151.h(com.yunke.lib_call.remote.CommandType.PAUSE_TASK, 1, "已暂停");
                    }
                    vu3.a.e();
                    return;
                }
            case 16:
                if (g2.G()) {
                    com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", "PC请求结束任务");
                    String v0_136 = hy.a;
                    if (v0_136 != r60.e) {
                        String v1_50 = new StringBuilder("当前有活跃通话(callStatus=");
                        v1_50.append(v0_136);
                        v1_50.append(")，先挂断再结束任务");
                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v1_50.toString());
                        q40.H(6, "action_call_end", 0, 0);
                    }
                    g2.B("remote_end_task");
                    String v0_141 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_141 == null) {
                    } else {
                        v0_141.h(com.yunke.lib_call.remote.CommandType.END_TASK, 1, "任务已结束");
                        return;
                    }
                } else {
                    com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC请求结束任务：无执行中任务");
                    String v0_143 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_143 == null) {
                    } else {
                        v0_143.h(com.yunke.lib_call.remote.CommandType.END_TASK, 0, "无执行中任务");
                        return;
                    }
                }
            case 17:
                String v0_201;
                String v0_159 = p38.getTaskId();
                String v1_63 = p38.getPhone();
                kotlinx.coroutines.CoroutineScope v4_33 = new StringBuilder("收到简化外呼指令 taskId=");
                v4_33.append(v0_159);
                v4_33.append(" phone=");
                v4_33.append(v1_63);
                com.yunke.lib_common.util.LogUtil.i("RemoteSessionManager", v4_33.toString());
                String v0_196 = p38.getPhone();
                if (v0_196 == null) {
                    v0_201 = 0;
                } else {
                    v0_201 = kotlin.text.StringsKt.trim(v0_196).toString();
                }
                int v6_20;
                if (v0_201 != null) {
                    v6_20 = v0_201;
                } else {
                    v6_20 = "";
                }
                String v0_219;
                String v0_216 = p38.getAudioUrl();
                if (v0_216 == null) {
                    v0_219 = 0;
                } else {
                    v0_219 = kotlin.text.StringsKt.trim(v0_216).toString();
                }
                int v23_1;
                if (v0_219 != null) {
                    v23_1 = v0_219;
                } else {
                    v23_1 = "";
                }
                String v0_245;
                String v0_239 = p38.getCallbackUrl();
                if (v0_239 == null) {
                    v0_245 = 0;
                } else {
                    v0_245 = kotlin.text.StringsKt.trim(v0_239).toString();
                }
                m84 v7_0;
                if (v0_245 != null) {
                    v7_0 = v0_245;
                } else {
                    v7_0 = "";
                }
                String v0_16;
                String v0_12 = p38.getTaskId();
                if (v0_12 == null) {
                    v0_16 = 0;
                } else {
                    v0_16 = kotlin.text.StringsKt.trim(v0_12).toString();
                }
                if (v0_16 == null) {
                    v0_16 = "";
                }
                if (v0_16.length() == 0) {
                    v0_16 = s12.d(System.currentTimeMillis(), "SIMPLE-");
                }
                String v0_40;
                kotlinx.coroutines.CoroutineScope v4_7 = v0_16;
                String v0_35 = p38.getBizId();
                if (v0_35 == null) {
                    v0_40 = 0;
                } else {
                    v0_40 = kotlin.text.StringsKt.trim(v0_35).toString();
                }
                int v5_17;
                if (v0_40 != null) {
                    v5_17 = v0_40;
                } else {
                    v5_17 = "";
                }
                String v0_100;
                String v1_29 = "internal_error";
                if (v6_20.length() != 0) {
                    if (v23_1.length() != 0) {
                        if (v7_0.length() != 0) {
                            String v2_17 = n84.a;
                            if (v2_17.compareAndSet(0, 1)) {
                                int v25_0 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                                if (v25_0 != 0) {
                                    String v0_94;
                                    if (!tm2.g0()) {
                                        if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isTutuMode()) {
                                            v0_94 = 0;
                                        } else {
                                            v0_94 = "图图智控模式不支持通知外呼";
                                        }
                                    } else {
                                        v0_94 = "SIP模式不支持通知外呼";
                                    }
                                    if (v0_94 == null) {
                                        android.content.Context v10_1 = v25_0;
                                        try {
                                            String v0_95 = v10_1.getSystemService("phone");
                                            v0_95.getClass();
                                            String v0_97 = ((android.telephony.TelephonyManager) v0_95).getCallState();
                                        } catch (String v0_98) {
                                            v0_98.printStackTrace();
                                            n84.h(v4_7, v5_17, v6_20, v7_0, p38.getExtraParams(), "device_in_call");
                                            v2_17.set(0);
                                            v0_100 = kotlin.TuplesKt.to(Boolean.FALSE, "device_in_call");
                                        }
                                        if ((v0_97 == 1) || (v0_97 == 2)) {
                                        } else {
                                            int v25_1 = kotlin.ranges.RangesKt.coerceAtLeast(p38.getMaxRingSeconds(), 5);
                                            int v26_0 = kotlin.ranges.RangesKt.coerceAtLeast(p38.getMaxCallSeconds(), 5);
                                            String v2_22 = p38.getPlayPolicy();
                                            d84.a.getClass();
                                            String v0_105 = d84.values();
                                            int v11_0 = 0;
                                            while (v11_0 < v0_105.length) {
                                                d84 v12_0 = v0_105[v11_0];
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_0.a(), v2_22)) {
                                                    v11_0++;
                                                }
                                                if (v12_0 == null) {
                                                    v12_0 = d84.b;
                                                }
                                                n84.d = new e84(v4_7, v5_17, v6_20, v23_1, v7_0, v25_1, v26_0, v12_0, kotlin.ranges.RangesKt.coerceAtLeast(p38.getWaitAfterPlaySeconds(), 0), p38.getExtraParams());
                                                hy.s("SimpleCall", 1);
                                                hy.p = n84.m;
                                                if (n84.g == null) {
                                                    String v0_113 = new android.content.IntentFilter();
                                                    v0_113.addAction("com.yunke.ACTION_CALL_CONNECTED");
                                                    v0_113.addAction("com.yunke.ACTION_CALL_DISCONNECTED");
                                                    String v2_26 = new tc1(2);
                                                    if (android.os.Build$VERSION.SDK_INT < 33) {
                                                        v10_1.registerReceiver(v2_26, v0_113);
                                                    } else {
                                                        v10_1.registerReceiver(v2_26, v0_113, 4);
                                                    }
                                                    n84.g = v2_26;
                                                    com.yunke.lib_common.util.LogUtil.w("SimpleCallTaskHandler", "SimpleCall 广播已注册（observer + receiver 双通道）");
                                                }
                                                String v0_120;
                                                if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isBleOutbotAudioMode()) {
                                                    v0_120 = new com.yunke.lib_call.remote.simplecall.audio.PhoneBridgeChannel();
                                                } else {
                                                    v0_120 = new com.yunke.lib_call.remote.simplecall.audio.BleSoundCardChannel();
                                                }
                                                v0_120.b(v10_1);
                                                n84.e = v0_120;
                                                kotlinx.coroutines.BuildersKt.launch$default(n84.b, 0, 0, new m84(v10_1, 0), 3, 0);
                                                v0_100 = kotlin.TuplesKt.to(Boolean.TRUE, 0);
                                            }
                                            v12_0 = 0;
                                        }
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("SimpleCallTaskHandler", "模式不支持通知外呼: ".concat(v0_94));
                                        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, v25_0, v0_94, 0, 4, 0);
                                        int v9_5 = p38.getExtraParams();
                                        boolean v13_5 = System.currentTimeMillis();
                                        android.content.Context v10_6 = new org.json.JSONObject();
                                        v10_6.put("taskId", v4_7);
                                        v10_6.put("bizId", v5_17);
                                        v10_6.put("phone", v6_20);
                                        v10_6.put("status", f84.i.a());
                                        v10_6.put("failReason", "mode_not_supported");
                                        v10_6.put("dialStartTime", 0);
                                        v10_6.put("answerTime", org.json.JSONObject.NULL);
                                        v10_6.put("endTime", v13_5);
                                        v10_6.put("answerDuration", 0);
                                        v10_6.put("playedFull", 0);
                                        v10_6.put("hangupBy", c84.d.a());
                                        kotlinx.coroutines.CoroutineScope v4_26 = n84.f(v9_5);
                                        v4_26.put("tip", v0_94);
                                        v10_6.put("extraParams", v4_26);
                                        v10_6.put("timestamp", v13_5);
                                        z74.a(v10_6, v7_0);
                                        v2_17.set(0);
                                        v0_100 = kotlin.TuplesKt.to(Boolean.FALSE, "mode_not_supported");
                                    }
                                } else {
                                    v2_17.set(0);
                                    v0_100 = kotlin.TuplesKt.to(Boolean.FALSE, "internal_error");
                                }
                            } else {
                                n84.h(v4_7, v5_17, v6_20, v7_0, p38.getExtraParams(), "task_in_progress");
                                v0_100 = kotlin.TuplesKt.to(Boolean.FALSE, "busy");
                            }
                        } else {
                            v0_100 = kotlin.TuplesKt.to(Boolean.FALSE, "callback_url_empty");
                        }
                    } else {
                        v0_100 = kotlin.TuplesKt.to(Boolean.FALSE, "audio_url_empty");
                    }
                } else {
                    v0_100 = kotlin.TuplesKt.to(Boolean.FALSE, "phone_empty");
                }
                String v0_131 = ((String) v0_100.component2());
                if (!((Boolean) v0_100.component1()).booleanValue()) {
                    String v2_36 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v2_36 == null) {
                    } else {
                        if (v0_131 != null) {
                            v1_29 = v0_131;
                        }
                        v2_36.h(com.yunke.lib_call.remote.CommandType.SIMPLE_CALL, 0, v1_29);
                    }
                } else {
                    String v0_132 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                    if (v0_132 == null) {
                    } else {
                        v0_132.h(com.yunke.lib_call.remote.CommandType.SIMPLE_CALL, 1, "已接收");
                    }
                }
                break;
            case 18:
                qq0.s("doudou=", com.yunke.lib_common.util.GSonUtil.toJson(p38.getDoudou()), "   general=", com.yunke.lib_common.util.GSonUtil.toJson(p38.getGeneral()), "后端下发设置配置，目前只有芯质力");
                return;
            case 19:
                com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "收到远程读取配置指令 get_app_config");
                return;
            case 20:
                break;
            default:
                if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isPublicDomain()) {
                    switch (v1_46[p38.getCmd().ordinal()]) {
                        case 21:
                            ec4.o("后端下发设置配置，新版模型command=", com.yunke.lib_common.util.GSonUtil.toJson(p38), " ", "RemoteSessionManager");
                            tm2.q0();
                            return;
                        case 22:
                            ec4.o("后端下发设置配置，修改统一话术配置 command=", com.yunke.lib_common.util.GSonUtil.toJson(p38), " ", "RemoteSessionManager");
                            tm2.j();
                            tm2.q0();
                            return;
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                            com.yunke.lib_call.remote.CommandType v3_19;
                            String v0_41 = p38.getPayload();
                            if (v0_41 == null) {
                                v3_19 = 0;
                            } else {
                                v3_19 = v0_41.getTaskId();
                                if ((v3_19 == null) || (kotlin.text.StringsKt.isBlank(v3_19))) {
                                }
                            }
                            if (v0_41 == null) {
                                String v0_42 = p38.getCmd();
                                kotlinx.coroutines.CoroutineScope v4_10 = new StringBuilder("MQTT下发定时任务  cmd=");
                                v4_10.append(v0_42);
                                v4_10.append("  payload is null ");
                                com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v4_10.toString());
                            } else {
                                int v6_4 = p38.getCmd();
                                m84 v7_3 = com.yunke.lib_common.util.GSonUtil.toJson(v0_41);
                                int v8_5 = new StringBuilder("MQTT下发定时任务  cmd=");
                                v8_5.append(v6_4);
                                v8_5.append("  payload=");
                                v8_5.append(v7_3);
                                com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v8_5.toString());
                                int v5_16 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                                if (v5_16 != 0) {
                                    int v6_6 = new android.content.Intent();
                                    v6_6.setAction("action_ai_task");
                                    v6_6.putExtra("taskId", String.valueOf(v0_41.getTaskId()));
                                    v6_6.putExtra("name", String.valueOf(v0_41.getTaskName()));
                                    v6_6.putExtra("title", String.valueOf(v0_41.getPushTitle()));
                                    v6_6.setClass(v5_16, com.yunke.lib_call.service.CallingService);
                                    v5_16.startForegroundService(v6_6);
                                }
                            }
                            switch (v1_46[p38.getCmd().ordinal()]) {
                                case 23:
                                    com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_list").postLiveData("MQTT下发创建定时任务");
                                    wy3.X("MQTT下发定时任务");
                                    String v0_82 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                    if (v0_82 == null) {
                                    } else {
                                        v0_82.h(p38.getCmd(), 1, "已刷新定时任务列表");
                                        return;
                                    }
                                case 24:
                                    if (v3_19 != null) {
                                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC 取消定时任务 taskId=".concat(v3_19));
                                        wy3.t(v3_19);
                                        String v0_76 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v0_76 == null) {
                                        } else {
                                            v0_76.h(p38.getCmd(), 1, "已取消定时任务");
                                            return;
                                        }
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC 取消定时任务缺少 taskId，忽略");
                                        String v0_78 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v0_78 == null) {
                                        } else {
                                            v0_78.h(p38.getCmd(), 0, "缺少 taskId");
                                            return;
                                        }
                                    }
                                case 25:
                                    if (v3_19 != null) {
                                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC 暂停定时任务 taskId=".concat(v3_19));
                                        String v0_68 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
                                        v0_68.with("event_refresh_task_list").postLiveData("MQTT下发暂停定时任务");
                                        v0_68.with("event_pause_task").postLiveData("MQTT下发暂停定时任务");
                                        wy3.u(v3_19);
                                        String v0_70 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v0_70 == null) {
                                        } else {
                                            v0_70.h(p38.getCmd(), 1, "已暂停定时任务");
                                            return;
                                        }
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC 暂停定时任务缺少 taskId，忽略");
                                        String v0_72 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v0_72 == null) {
                                        } else {
                                            v0_72.h(p38.getCmd(), 0, "缺少 taskId");
                                            return;
                                        }
                                    }
                                case 26:
                                    if (v3_19 != null) {
                                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC 恢复定时任务 taskId=".concat(v3_19));
                                        wy3.v(v3_19);
                                        String v0_62 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v0_62 == null) {
                                        } else {
                                            v0_62.h(p38.getCmd(), 1, "已恢复定时任务");
                                            return;
                                        }
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC 恢复定时任务缺少 taskId，忽略");
                                        String v0_64 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v0_64 == null) {
                                        } else {
                                            v0_64.h(p38.getCmd(), 0, "缺少 taskId");
                                            return;
                                        }
                                    }
                                case 27:
                                    if (v3_19 != null) {
                                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC 编辑定时任务 taskId=".concat(v3_19));
                                        wy3.X("MQTT下发编辑定时任务---编辑");
                                        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_task_list").postLiveData("MQTT下发编辑定时任务");
                                        String v0_56 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v0_56 == null) {
                                        } else {
                                            v0_56.h(p38.getCmd(), 1, "已编辑定时任务");
                                            return;
                                        }
                                    } else {
                                        com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "PC 编辑定时任务缺少 taskId，忽略");
                                        String v0_59 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                        if (v0_59 == null) {
                                        } else {
                                            v0_59.h(p38.getCmd(), 0, "缺少 taskId");
                                            return;
                                        }
                                    }
                                default:
                            }
                            break;
                        case 28:
                            String v1_16;
                            String v0_34 = p38.getPayload();
                            if (v0_34 == null) {
                                v1_16 = 0;
                            } else {
                                v1_16 = com.yunke.lib_common.util.GSonUtil.toJson(v0_34);
                            }
                            kotlinx.coroutines.CoroutineScope v4_8;
                            com.yunke.lib_call.remote.CommandType v3_16 = new StringBuilder("MQTT 充值支付成功 payload=");
                            v3_16.append(v1_16);
                            com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v3_16.toString());
                            if (v0_34 == null) {
                                v4_8 = 0;
                            } else {
                                v4_8 = v0_34.getRecordId();
                            }
                            int v5_10;
                            if (v0_34 == null) {
                                v5_10 = 0;
                            } else {
                                v5_10 = v0_34.getOrderNo();
                            }
                            int v6_3;
                            if (v0_34 == null) {
                                v6_3 = 0;
                            } else {
                                v6_3 = v0_34.getRechargePoints();
                            }
                            m84 v7_2;
                            if (v0_34 == null) {
                                v7_2 = 0;
                            } else {
                                v7_2 = v0_34.getActualAmount();
                            }
                            int v8_3;
                            if (v0_34 == null) {
                                v8_3 = 0;
                            } else {
                                v8_3 = v0_34.getPushTitle();
                            }
                            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_recharge_pay_success").postLiveData(new com.yunke.module_api.bean.RechargePaySuccessBean(v4_8, v5_10, v6_3, v7_2, v8_3));
                            String v0_39 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                            if (v0_39 == null) {
                            } else {
                                v0_39.h(p38.getCmd(), 1, "ok");
                                return;
                            }
                        case 29:
                            String v0_31;
                            String v0_30 = p38.getPayload();
                            if (v0_30 == null) {
                                v0_31 = 0;
                            } else {
                                v0_31 = v0_30.getValue();
                            }
                            boolean v13_2;
                            String v1_15 = new StringBuilder("收到MQTT 修改企业统一使用开关  value=");
                            v1_15.append(v0_31);
                            com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v1_15.toString());
                            String v0_33 = p38.getPayload();
                            if (v0_33 == null) {
                                v13_2 = 0;
                            } else {
                                v13_2 = v0_33.getValue();
                            }
                            tm2.w0(v13_2);
                            return;
                        case 30:
                            String v0_27;
                            String v0_26 = p38.getPayload();
                            if (v0_26 == null) {
                                v0_27 = "doubao";
                            } else {
                                v0_27 = v0_26.getProvider();
                                if (v0_27 == null) {
                                } else {
                                    if (kotlin.text.StringsKt.isBlank(v0_27)) {
                                        v0_27 = 0;
                                    }
                                    if (v0_27 == null) {
                                    }
                                }
                            }
                            kotlinx.coroutines.CoroutineScope v4_5;
                            kotlinx.coroutines.CoroutineScope v4_4 = p38.getPayload();
                            if (v4_4 == null) {
                                v4_5 = 0;
                            } else {
                                v4_5 = v4_4.getVoiceId();
                            }
                            if (v4_5 == null) {
                                v4_5 = "";
                            }
                            qq0.s("收到音色重训通知 provider=", v0_27, " voiceId=", v4_5, "RemoteSessionManager");
                            if (!kotlin.text.StringsKt.isBlank(v4_5)) {
                                int v5_8 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                if (v5_8 != 0) {
                                    v5_8.h(p38.getCmd(), 1, "已接收");
                                }
                                if (kotlin.text.StringsKt.v(v0_27, "doubao")) {
                                    if (!kotlin.text.StringsKt.isBlank(v4_5)) {
                                        String v1_10 = i61.s();
                                        v1_10.remove(v4_5);
                                        i61.m(v1_10);
                                    }
                                    u81.b(v4_5);
                                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.lib_call.remote.RemoteSessionManager.f, 0, 0, new ou3(v4_5, v0_27, 0), 3, 0);
                                    return;
                                } else {
                                    ec4.o("音色重训通知非豆包 provider=", v0_27, "，忽略开场白缓存", "RemoteSessionManager");
                                    return;
                                }
                            } else {
                                String v0_29 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                                if (v0_29 == null) {
                                } else {
                                    v0_29.h(p38.getCmd(), 0, "缺少 voiceId");
                                    return;
                                }
                            }
                        default:
                    }
                }
                String v0_86 = p38.getCmd();
                String v1_43 = new StringBuilder("未知指令: ");
                v1_43.append(v0_86);
                com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v1_43.toString());
                String v0_88 = com.yunke.lib_call.remote.RemoteSessionManager.g;
                if (v0_88 == null) {
                } else {
                    v0_88.h(p38.getCmd(), 0, "未知指令");
                    return;
                }
        }
        return;
    }

    public final void h(String p8)
    {
        com.yunke.lib_common.util.LogUtil.e("RemoteSessionManager", "网络错误: ".concat(p8));
        String v1_0 = 0;
        if (com.yunke.lib_call.remote.RemoteSessionManager.n.compareAndSet(0, 1)) {
            com.yunke.lib_common.util.LogUtil.e("RemoteSessionManager", "网络错误，准备处理: ".concat(p8));
            j61 v7_3 = com.yunke.lib_call.remote.RemoteSessionManager.d();
            int v8_1 = com.yunke.lib_call.remote.RemoteSessionManager.b;
            v8_1.setValue(new com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Error(p8));
            android.os.Handler v4_1 = com.yunke.lib_call.remote.RemoteSessionManager.h;
            v4_1.post(new j61(25));
            int v3_4 = com.yunke.lib_call.remote.RemoteSessionManager.p;
            if (v3_4 != 0) {
                v3_4.e();
            }
            com.yunke.lib_call.remote.RemoteSessionManager.p = 0;
            r60 v5_0 = com.yunke.lib_call.remote.RemoteSessionManager.g;
            if (v5_0 != null) {
                v5_0.n(0);
            }
            r60 v5_1 = com.yunke.lib_call.remote.RemoteSessionManager.g;
            if (v5_1 != null) {
                v5_1.r(0);
            }
            r60 v5_2 = hy.a;
            if ((v5_2 == r60.b) || ((v5_2 == r60.c) || (v5_2 == r60.d))) {
                v1_0 = 1;
            }
            if ((v7_3 == null) || (v1_0 == null)) {
                String v1_2 = new StringBuilder("MQTT 失败不挂断通话 takeover=");
                v1_2.append(v7_3);
                v1_2.append(" callStatus=");
                v1_2.append(v5_2);
                com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v1_2.toString());
            } else {
                j61 v7_8 = new StringBuilder;
                v7_8("接管中 MQTT 失败，挂断当前通话 callStatus=");
                v7_8.append(v5_2);
                com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", v7_8.toString());
                q40.H(2, "action_call_end", 0, "ACTION_CALL_END=接管中MQTT失败挂断");
            }
            com.yunke.lib_call.remote.RemoteSessionManager.j = 0;
            v8_1.setValue(com.yunke.lib_call.remote.RemoteSessionManager$TakeoverState$Idle.a);
            j61 v7_12 = new j61;
            v7_12(26);
            v4_1.postDelayed(v7_12, 3000);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("RemoteSessionManager", "网络错误已在处理中，跳过: ".concat(p8));
            return;
        }
    }
}
