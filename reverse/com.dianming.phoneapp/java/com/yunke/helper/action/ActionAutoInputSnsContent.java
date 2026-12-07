package com.yunke.helper.action;
public class ActionAutoInputSnsContent implements com.yunke.helper.action.Action {

    public ActionAutoInputSnsContent()
    {
        return;
    }

    private void b(String p8)
    {
        com.yunke.helper.w0.h(500);
        com.yunke.rpa.uni.BySelector v0_1 = com.yunke.rpa.api.By.a;
        String v1_3 = v0_1.z("评论").P(-1);
        if (v1_3 != null) {
            v1_3.q0();
            com.yunke.helper.w0.h(1500);
            com.yunke.rpa.uni.UiObject v6_2 = v0_1.q("android.widget.TextView").n0(p8).P(-1);
            if (v6_2 == null) {
                com.yunke.helper.w0.h(1500);
                v6_2 = v0_1.q("android.widget.TextView").n0(p8).P(-1);
            }
            if (v6_2 != null) {
                v6_2.q0();
                com.yunke.helper.w0.h(1500);
            }
        }
        return;
    }

    private void c()
    {
        long v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = v0_0.q("android.widget.EditText").P(-1);
        if (v2_0 == null) {
            com.yunke.helper.w0.h(2500);
            v2_0 = v0_0.q("android.widget.EditText").P(-1);
        }
        if (v2_0 != null) {
            String v1_3 = com.yunke.helper.task.data.m0.h().getReply();
            String v7_1 = new StringBuilder();
            v7_1.append("---输入回复内容---");
            v7_1.append(v1_3);
            com.yunke.util.j.d(v7_1.toString());
            v2_0.J0(v1_3);
            com.yunke.helper.w0.h(2500);
            String v1_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COMMENTS_INPUT_TEXT_SEND_PUSH);
            if (v1_5 == null) {
                com.yunke.helper.w0.h(2000);
                v1_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_COMMENTS_INPUT_TEXT_SEND_PUSH);
            }
            if (v1_5 != null) {
                com.yunke.util.j.d("---输入回复内容---hhh222");
                com.yunke.helper.accessibility.n.N0(v1_5);
            } else {
                com.yunke.util.j.d("---输入回复内容---hhh");
                long v0_4 = v0_0.q("android.widget.Button").n0("发送").P(-1);
                if (v0_4 != 0) {
                    com.yunke.util.j.d("---输入回复内容---hhh111");
                    v0_4.q0();
                }
            }
            com.yunke.helper.w0.h(1000);
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.w0.h(700);
        com.yunke.util.j.d("---点赞评论界面--");
        com.yunke.helper.a0.n().p().p0(1);
        this.b("评论");
        this.c();
        com.yunke.helper.w0.h(100);
        if (com.yunke.helper.task.data.m0.h().getLike() == 1) {
            com.yunke.util.j.d("---需要点赞--");
            com.yunke.helper.w0.h(500);
            this.b("赞");
        }
        com.yunke.util.j.d("---评论和点赞都完了，去查看是否还有数据----");
        if (com.yunke.helper.task.data.m0.f() == 0) {
            com.yunke.util.j.d("当前这个人需要回复的内容没了，删除key");
            if (com.yunke.helper.task.data.m0.e() == 0) {
                com.yunke.util.j.d("总的数据都没了，直接结束吧");
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.TaskId.stop();
            }
            com.yunke.helper.w0.h(50);
        }
        com.yunke.helper.accessibility.n.L0();
        com.yunke.helper.a0.n().p().p0(0);
        return;
    }
}
