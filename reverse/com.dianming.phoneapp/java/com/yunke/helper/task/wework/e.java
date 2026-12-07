package com.yunke.helper.task.wework;
public class e {

    public e()
    {
        return;
    }

    private static boolean a(String p9)
    {
        com.yunke.rpa.uni.BySelector v0_1 = new StringBuilder();
        v0_1.append("----clickHomeBottom--寻找--");
        v0_1.append(p9);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.rpa.uni.BySelector v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_4.q("TextView").n0(p9).P(100);
        if (v2_2 == null) {
            com.yunke.helper.w0.h(2000);
            v2_2 = v0_4.q("TextView").n0(p9).P(100);
        }
        if (v2_2 == null) {
            com.yunke.util.j.d("----clickHomeBottom--1111--");
            com.yunke.helper.w0.h(1000);
            com.yunke.helper.util.g.T(com.yunke.helper.a0.n().p().a());
            com.yunke.helper.w0.h(2000);
            v2_2 = v0_4.q("TextView").n0(p9).P(100);
        }
        if (v2_2 == null) {
            com.yunke.util.j.d("----clickHomeBottom--2222--");
            com.yunke.helper.w0.h(2000);
            v2_2 = v0_4.q("TextView").n0(p9).P(100);
        }
        if (v2_2 == null) {
            com.yunke.util.j.d("暂未找到工作台");
            com.yunke.helper.task.wework.b.c("暂未找到工作台");
            return 0;
        } else {
            com.yunke.util.j.d("----clickHomeBottom--3333--");
            com.yunke.util.j.d("点击工作台");
            v2_2.q0();
            com.yunke.helper.w0.h(1000);
            v2_2.q0();
            return 1;
        }
    }

    private static void b()
    {
        long v0_0 = com.yunke.rpa.api.By.a;
        String v1_4 = v0_0.q("androidx.recyclerview.widget.RecyclerView").P(100);
        if (v1_4 == null) {
            com.yunke.util.j.d("-=----recyclerView ==null");
            v0_0.f();
            com.yunke.helper.task.wework.b.A(500);
            v0_0.f();
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            String v1_1 = v1_4.N(v0_0.q("TextView").n0("发表"));
            if (v1_1 == null) {
                com.yunke.util.j.d("-=----没有发表按钮了----");
                v0_0.f();
                com.yunke.helper.task.wework.b.A(500);
                v0_0.f();
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                v1_1.q0();
                com.yunke.util.j.d("clickPushBtn----11111");
                com.yunke.helper.task.wework.b.A(2500);
                com.yunke.helper.task.wework.e.b();
                return;
            }
        }
    }

    private static void c()
    {
        com.yunke.util.j.d("--clickSop---");
        com.yunke.helper.task.wework.b.A(3000);
        com.yunke.rpa.uni.UiObject v0_2 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("收到一个朋友圈群发任务").E();
        if ((v0_2 == null) || (v0_2.size() <= 0)) {
            com.yunke.util.j.d("--当前界面找不到朋友圈sop任务--");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            ((com.yunke.rpa.uni.UiObject) v0_2.get((v0_2.size() - 1))).q0();
            com.yunke.helper.task.wework.e.f();
            return;
        }
    }

    private static void d()
    {
        com.yunke.util.j.d("--准备执行--findPushText--");
        com.yunke.helper.task.wework.b.A(2000);
        String v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_1 = v0_4.q("TextView").o0("通知你发表朋友圈").P(50);
        String v1_2 = v0_4.q("TextView").o0("待你发表").P(50);
        if (v2_1 == null) {
            if (v1_2 == null) {
                com.yunke.util.j.d("--不存在sns--sop任务--");
                v0_4.f();
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.util.j.d("--findPushText--222--");
                v1_2.q0();
                com.yunke.helper.task.wework.b.A(1500);
                com.yunke.helper.task.wework.e.b();
                return;
            }
        } else {
            com.yunke.util.j.d("--findPushText--111--");
            v2_1.q0();
            com.yunke.helper.task.wework.b.A(1500);
            com.yunke.helper.task.wework.e.b();
            return;
        }
    }

    private static void e()
    {
        String v0_5 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").P(200);
        if (v0_5 == null) {
            com.yunke.util.j.d("---找不到首页RV----");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            int v2_0 = 0;
            while (v2_0 < v0_5.p()) {
                com.yunke.rpa.uni.UiObject v3_1 = v0_5.o(v2_0);
                if ((v3_1 == null) || (v3_1.N(com.yunke.rpa.api.By.a.R0("云客SCRM").m("TextView")) == null)) {
                    v2_0++;
                } else {
                    v3_1.q0();
                    return;
                }
            }
            if (!v0_5.D0(0, 1)) {
                com.yunke.util.j.d("---无法滑动----");
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.helper.task.wework.b.A(1000);
                com.yunke.helper.task.wework.e.e();
                return;
            }
        }
    }

    private static void f()
    {
        com.yunke.util.j.d("--pushSnsButton---");
        com.yunke.helper.task.wework.b.A(3000);
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v4_0 = v2.R0("发送至客户朋友圈").P(200);
        if (v4_0 == null) {
            com.yunke.util.j.d("--pushSnsButton---1111");
            com.yunke.helper.task.wework.b.A(3000);
            v4_0 = v2.R0("发送至客户朋友圈").P(200);
        }
        if (v4_0 == null) {
            com.yunke.util.j.d("--pushSnsButton---2222");
            com.yunke.helper.task.wework.b.A(3000);
            v4_0 = v2.R0("发送至客户朋友圈").P(200);
        }
        if (v4_0 == null) {
            com.yunke.util.j.d("--pushSnsButton---4444");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            com.yunke.util.j.d("--pushSnsButton---333");
            v4_0.q0();
            com.yunke.helper.task.wework.b.A(3000);
            com.yunke.rpa.uni.UiObject v4_5 = v2.R0("发表").P(200);
            if (v4_5 == null) {
                com.yunke.util.j.d("--pushSnsButton---444");
                com.yunke.helper.task.wework.b.A(3000);
                v4_5 = v2.R0("发表").P(200);
            }
            if (v4_5 == null) {
                com.yunke.util.j.d("--pushSnsButton---556666");
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.util.j.d("--pushSnsButton---5555");
                v4_5.q0();
                com.yunke.helper.task.wework.b.A(2000);
                com.yunke.helper.task.wework.b.d();
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        }
    }

    public static void g()
    {
        com.yunke.util.j.d("WeWorkSopTask----startTask");
        com.yunke.helper.a0.n().p().L(com.yunke.helper.a0.n().p().a(), "", 0);
        com.yunke.helper.task.wework.b.A(1000);
        com.yunke.helper.task.wework.b.a();
        com.yunke.helper.task.wework.b.q();
        if (com.yunke.helper.task.wework.e.a("工作台")) {
            com.yunke.helper.task.wework.b.A(1000);
            if (com.yunke.helper.task.wework.b.g()) {
                com.yunke.util.j.d("点击右上角搜索成功---");
                com.yunke.helper.task.wework.b.A(1000);
                if (!com.yunke.helper.task.wework.b.s("客户朋友圈")) {
                    com.yunke.rpa.api.By.a.f();
                } else {
                    com.yunke.util.j.d("搜索客户朋友圈成功---");
                    com.yunke.helper.task.wework.e.d();
                    return;
                }
            }
            com.yunke.util.j.d("---右上角搜索失败---");
            com.yunke.helper.task.wework.b.r();
            com.yunke.helper.task.wework.b.f("客户朋友圈", 0);
            com.yunke.helper.task.wework.b.A(2000);
            com.yunke.helper.task.wework.e.d();
        }
        return;
    }
}
