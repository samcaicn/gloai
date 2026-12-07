package com.yunke.lib_call.simulator;
public final class SimulatorCallingService extends com.yunke.lib_call.service.CallingService {

    public SimulatorCallingService()
    {
        return;
    }

    public final boolean e0(String p7)
    {
        int v0_0 = 0;
        if (lk4.b()) {
            if (ay.d != null) {
                com.yunke.lib_common.util.LogUtil.w("BridgeCallController", "桥接接通 watchdog 取消：新拨号");
            }
            String v6_0 = ay.d;
            if (v6_0 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v6_0, 0, 1, 0);
            }
            ay.d = 0;
            ay.e = 0;
            r22.G = 0;
            p70.v(p7);
            String v6_2 = com.yunke.lib_call.accessibility.CallAccessibilityService.o;
            if (v6_2 != null) {
                v6_2.a = p60.a;
                v6_2.c = 0;
                v6_2.b = 0;
                com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", "重置无障碍服务通话状态为 IDLE");
            }
            if (lk4.b()) {
                lk4.h = p7;
                lk4.c(w84.b);
                com.yunke.lib_common.util.LogUtil.w("TestCallSessionManager", "insertSimulatorCallLog 跳过: appContext 为空");
                String v6_7 = lk4.c;
                v6_7.getClass();
                v6_7.a();
                v6_7.b = p7;
                int v0_3 = new StringBuilder("模拟去电 phone=");
                v0_3.append(p7);
                v0_3.append(" delay=800ms");
                com.yunke.lib_common.util.LogUtil.w("MockCallStateDriver", v0_3.toString());
                hy.n(p7);
                v6_7.c = 1;
                v6_7.a.postDelayed(v6_7.d, kotlin.ranges.RangesKt.coerceAtLeast(800, 0));
                v0_0 = 1;
            }
            if (v0_0 != 0) {
                com.yunke.lib_common.util.LogUtil.w("SimulatorCallingService", "onBeforeDial 模拟接管 phone=".concat(p7));
            }
            return v0_0;
        } else {
            return 0;
        }
    }

    public final void l0(String p3)
    {
        p3.getClass();
        if (lk4.b()) {
            com.yunke.lib_common.util.LogUtil.w("SimulatorCallingService", "callConnected 模拟：Mock 音频并通知会话");
            long v0_3 = this.C;
            if (v0_3 != 0) {
                v0_3.b(this);
            }
            w84 v2_1 = this.C;
            if (v2_1 != null) {
                v2_1.f();
            }
            if (lk4.b()) {
                if (!kotlin.text.StringsKt.isBlank(p3)) {
                    lk4.h = p3;
                }
                if (lk4.p <= 0) {
                    lk4.p = System.currentTimeMillis();
                }
                lk4.c(w84.c);
                return;
            }
        }
        return;
    }

    public final void m0(String p2)
    {
        p2.getClass();
        if ((lk4.b()) || (lk4.f == w84.d)) {
            lk4.a.a(w84.e, 0);
            return;
        } else {
            return;
        }
    }

    public final void n0(int p8, String p9, boolean p10)
    {
        boolean v6;
        int v5_0;
        p9.getClass();
        if (lk4.b()) {
            kotlinx.coroutines.CoroutineScope v0_1;
            if (p8 != if0.a.a()) {
                if (p8 != if0.b.a()) {
                    v0_1 = "other";
                } else {
                    v0_1 = "customer";
                }
            } else {
                v0_1 = "ai";
            }
            v5_0 = p9;
            v6 = p10;
            int v1_1 = new n51(System.currentTimeMillis(), v0_1, p9, p10);
            if (p10) {
                lk4.l.add(v1_1);
            }
            java.util.Iterator v9_3 = lk4.d.iterator();
            if (v9_3.hasNext()) {
                v9_3.next().getClass();
                wq1.w();
                return;
            }
        } else {
            v5_0 = p9;
            v6 = p10;
        }
        if ((v6) && ((!kotlin.text.StringsKt.isBlank(v5_0)) && (p8 == if0.a.a()))) {
            kotlinx.coroutines.BuildersKt.launch$default(this.c, 0, 0, new s84(v5_0, 0), 3, 0);
        }
        return;
    }

    public final void o0(String p5)
    {
        if ((lk4.b()) && (lk4.b())) {
            ec4.w("真实来电抢占 phone=", p5, "TestCallSessionManager");
            lk4.j.set(1);
            w84 v5_2 = lk4.c;
            v5_2.a();
            lk4.n = "真实来电抢占";
            try {
                int v0_2 = lk4.h;
                v5_2.a();
            } catch (Exception) {
                lk4.a.a(w84.f, lk4.n);
            }
            if (v0_2 == 0) {
                v0_2 = v5_2.b;
            }
            String v2_1 = new StringBuilder("模拟挂断 phone=");
            v2_1.append(v0_2);
            com.yunke.lib_common.util.LogUtil.w("MockCallStateDriver", v2_1.toString());
            hy.d(v0_2);
            v5_2.b = 0;
        }
        return;
    }

    public final void onCreate()
    {
        super.onCreate();
        com.yunke.lib_common.util.LogUtil.w("SimulatorCallingService", "onCreate");
        return;
    }

    public final void onDestroy()
    {
        try {
            if (lk4.b()) {
                if ((lk4.b()) || (lk4.f == w84.d)) {
                    lk4.a.a(w84.e, 0);
                } else {
                }
            }
        } catch (String v0_1) {
            ec4.n("onDestroy 清理模拟会话异常: ", v0_1.getMessage(), "SimulatorCallingService");
        }
        super.onDestroy();
        return;
    }

    public final void p0()
    {
        if (lk4.b()) {
            h v0_1 = this.C;
            if (v0_1 != null) {
                v0_1.b(this);
            }
        }
        return;
    }
}
