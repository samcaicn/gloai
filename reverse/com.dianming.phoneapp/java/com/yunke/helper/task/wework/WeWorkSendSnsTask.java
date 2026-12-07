package com.yunke.helper.task.wework;
public final class WeWorkSendSnsTask {
    public static final com.yunke.helper.task.wework.WeWorkSendSnsTask a;

    static WeWorkSendSnsTask()
    {
        com.yunke.helper.task.wework.WeWorkSendSnsTask.a = new com.yunke.helper.task.wework.WeWorkSendSnsTask();
        return;
    }

    private WeWorkSendSnsTask()
    {
        return;
    }

    private final void b(String p8)
    {
        long v0_1 = new StringBuilder();
        v0_1.append("---clickStagingChild----");
        v0_1.append(p8);
        com.yunke.util.j.d(v0_1.toString());
        long v0_3 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").P(100);
        if (v0_3 == 0) {
            com.yunke.util.j.d("--recyclerView == null");
            return;
        } else {
            int v1_2 = v0_3.p();
            int v3_0 = 0;
            while (v3_0 < v1_2) {
                com.yunke.rpa.uni.UiObject v4_0 = v0_3.o(v3_0);
                if (v4_0 != null) {
                    com.yunke.rpa.uni.UiObject v4_1 = v4_0.N(com.yunke.rpa.api.By.a.q("TextView").n0(p8));
                    if (v4_1 != null) {
                        com.yunke.util.j.d("uiObjects.oldClicks();");
                        v4_1.q0();
                        com.yunke.helper.task.wework.b.A(2000);
                        return;
                    }
                }
                v3_0++;
            }
            if (!com.yunke.rpa.uni.UiObject.E0(v0_3, 0, 0, 2, 0)) {
                com.yunke.util.j.d("---无法滑动，还是没找到群发助手，肯定是失败了");
                return;
            } else {
                com.yunke.helper.task.wework.b.A(500);
                this.b(p8);
                return;
            }
        }
    }

    public final void a()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        int v2_4 = v0_0.q("TextView").n0("照片").P(50);
        if (v2_4 != 0) {
            int v2_0 = v2_4.u0();
            if (v2_0 != 0) {
                v2_0.q0();
                com.yunke.helper.task.wework.b.A(2000);
                com.yunke.helper.task.wework.b.e(1);
                com.yunke.helper.task.wework.b.A(1000);
                com.yunke.rpa.uni.UiObject v0_3 = v0_0.q("TextView").o0("确定").P(50);
                if (v0_3 != null) {
                    v0_3.q0();
                }
            }
        }
        return;
    }

    public final void c()
    {
        com.yunke.helper.task.wework.b.A(1500);
        com.yunke.rpa.uni.UiObject v0_1 = com.yunke.rpa.api.By.a;
        com.yunke.helper.task.wework.WeWorkSendSnsTask v2_0 = v0_1.q("TextView").o0("自己发表内容").P(100);
        if (v2_0 != null) {
            v2_0.q0();
            com.yunke.helper.task.wework.b.A(2000);
        }
        com.yunke.helper.task.wework.WeWorkSendSnsTask v2_3 = v0_1.q("EditText").P(50);
        if (v2_3 != null) {
            v2_3.J0("测试111222333");
            com.yunke.helper.task.wework.b.A(2000);
        }
        com.yunke.helper.task.wework.WeWorkSendSnsTask v2_6 = v0_1.q("ImageView").F(1);
        if (v2_6 != null) {
            ((com.yunke.rpa.uni.UiObject) v2_6.get(0)).q0();
            com.yunke.helper.task.wework.b.A(1000);
            com.yunke.helper.task.wework.WeWorkSendSnsTask.a.a();
            com.yunke.helper.task.wework.b.A(2000);
        }
        com.yunke.rpa.uni.UiObject v0_4 = v0_1.q("TextView").n0("发表").P(50);
        if (v0_4 != null) {
            v0_4.q0();
        }
        return;
    }

    public final void d()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_17 = v0_0.q("TextView").n0("可见的客户").P(50);
        if (v2_17 != null) {
            v2_17.q0();
            com.yunke.helper.task.wework.b.A(2000);
            com.yunke.rpa.uni.UiObject v2_2 = v0_0.q("TextView").n0("按条件筛选的客户").P(50);
            if (v2_2 != null) {
                v2_2.q0();
            }
            com.yunke.helper.task.wework.b.A(1000);
            com.yunke.rpa.uni.UiObject v2_6 = v0_0.q("TextView").n0("谁可以看").P(50);
            if (v2_6 != null) {
                v2_6.q0();
            }
            com.yunke.helper.task.wework.b.A(1000);
            com.yunke.rpa.uni.UiObject v2_9 = v0_0.q("TextView").r0("根据标签筛选").P(50);
            if (v2_9 != null) {
                v2_9.q0();
            }
            com.yunke.helper.task.wework.b.A(1000);
            com.yunke.rpa.uni.UiObject v2_12 = v0_0.q("TextView").v("女").P(50);
            if (v2_12 != null) {
                v2_12.q0();
            }
            com.yunke.helper.task.wework.b.A(1000);
            com.yunke.rpa.uni.UiObject v2_16 = v0_0.q("TextView").n0("确定").P(50);
            if (v2_16 != null) {
                v2_16.q0();
            }
            com.yunke.helper.task.wework.b.A(1000);
            com.yunke.rpa.uni.UiObject v0_3 = v0_0.q("TextView").n0("确定").P(50);
            if (v0_3 != null) {
                v0_3.q0();
            }
            com.yunke.helper.task.wework.b.A(1000);
        }
        return;
    }

    public final void e()
    {
        com.yunke.util.j.d("WeWorkSopTask----startTask");
        com.yunke.helper.task.wework.b.a();
        String v0_4 = com.yunke.rpa.api.By.a;
        String v2_0 = v0_4.q("TextView").n0("工作台").P(100);
        if (v2_0 == null) {
            com.yunke.util.j.d("暂未找到工作台");
            return;
        } else {
            v2_0.q0();
            com.yunke.util.j.d("点击工作台");
            com.yunke.helper.task.wework.b.A(1000);
            this.b("客户朋友圈");
            String v0_5 = v0_4.q("TextView").o0("客户在微信中查看").P(100);
            if (v0_5 == null) {
                com.yunke.util.j.d("暂未找到发表到客户的朋友圈");
                return;
            } else {
                com.yunke.util.j.d("发表到客户的朋友圈");
                v0_5.q0();
                this.c();
                return;
            }
        }
    }
}
