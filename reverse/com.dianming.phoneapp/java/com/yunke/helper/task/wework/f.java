package com.yunke.helper.task.wework;
public class f {

    public f()
    {
        return;
    }

    private static void a(String p6)
    {
        com.yunke.util.j.d("clickPushBtn----");
        boolean v0_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").P(100);
        if (!v0_4) {
            com.yunke.util.j.d("clickPushBtn----recyclerView ==== null");
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            int v2_0 = 0;
            while (v2_0 < v0_4.p()) {
                String v3_1 = v0_4.o(v2_0);
                if (v3_1 != null) {
                    String v3_2 = v3_1.N(com.yunke.rpa.api.By.a.q("TextView").n0(p6));
                    if (v3_2 != null) {
                        com.yunke.util.j.d("clickPushBtn----11111");
                        com.yunke.helper.accessibility.n.Y0(v3_2);
                        com.yunke.helper.task.wework.b.A(2300);
                        com.yunke.util.j.d("clickPushBtn----22222");
                    }
                }
                v2_0++;
            }
            if (!v0_4.D0(0, 1)) {
                com.yunke.util.j.d("clickPushBtn----无法滑动，没东西了");
                com.yunke.rpa.api.By v6_3 = com.yunke.rpa.api.By.a;
                v6_3.f();
                com.yunke.helper.task.wework.b.A(500);
                v6_3.f();
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.helper.task.wework.b.A(500);
                com.yunke.helper.task.wework.f.a(p6);
                return;
            }
        }
    }

    private static void b()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").o0("通知你发表朋友圈").P(50);
        String v0_3 = v0_0.q("TextView").o0("待你发表").P(50);
        if (v2_2 == null) {
            if (v0_3 != null) {
                v0_3.q0();
            }
            return;
        } else {
            v2_2.q0();
            com.yunke.helper.task.wework.b.A(1500);
            com.yunke.helper.task.wework.f.a("发表");
            return;
        }
    }

    private static void c()
    {
        com.yunke.util.j.d("---clickSendFriend--");
        String v0_1 = com.yunke.rpa.api.By.a;
        long v1_0 = v0_1.q("TextView").o0("消息待发送").P(50);
        if (v1_0 == 0) {
            com.yunke.util.j.d("不存在sop任务");
            v0_1.f();
            com.yunke.helper.task.wework.b.A(500);
            v0_1.f();
            com.yunke.helper.task.TaskId.stop();
            return;
        } else {
            v1_0.q0();
            com.yunke.util.j.d("sop--uiTextView.oldClicks();");
            com.yunke.helper.task.wework.b.A(1500);
            com.yunke.helper.task.wework.f.a("发送");
            return;
        }
    }

    public static void d()
    {
        com.yunke.util.j.d("WeWorkSopTask----startTask");
        com.yunke.helper.a0.n().p().L(com.yunke.helper.a0.n().p().a(), "", 0);
        com.yunke.helper.task.wework.b.A(1000);
        com.yunke.helper.task.wework.b.a();
        com.yunke.helper.task.wework.b.q();
        com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a;
        String v4_3 = v2_1.q("TextView").n0("工作台").P(100);
        if (v4_3 == null) {
            com.yunke.util.j.d("暂未找到工作台");
            com.yunke.helper.task.wework.b.c("暂未找到工作台");
            return;
        } else {
            v4_3.q0();
            com.yunke.util.j.d("点击工作台");
            com.yunke.helper.task.wework.b.A(1000);
            if (com.yunke.helper.task.wework.b.g()) {
                com.yunke.util.j.d("点击右上角搜索成功---");
                com.yunke.helper.task.wework.b.A(1000);
                if (!com.yunke.helper.task.wework.b.s("群发助手")) {
                    v2_1.f();
                } else {
                    com.yunke.util.j.d("搜索群发助手成功---");
                    com.yunke.helper.task.wework.f.c();
                    return;
                }
            }
            com.yunke.helper.task.wework.b.r();
            com.yunke.helper.task.wework.b.f("群发助手", 0);
            com.yunke.helper.task.wework.b.A(2000);
            com.yunke.helper.task.wework.f.c();
            return;
        }
    }
}
