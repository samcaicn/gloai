package com.yunke.helper.action;
public class ActionCLickFriendDetailDeleteBtn implements com.yunke.helper.action.Action {

    public ActionCLickFriendDetailDeleteBtn()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        String v3_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_RECYCLERVIEW);
        if (!com.yunke.helper.task.TaskId.assertTaskId(50)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(6)) {
                if (com.yunke.helper.task.data.o.A()) {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                    return;
                } else {
                    String v3_3 = com.yunke.helper.util.h.j();
                    if (v3_3 == null) {
                        com.yunke.util.j.d("---找不到info---");
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v3_3);
                        return;
                    }
                }
            } else {
                com.yunke.helper.w0.h(1500);
                if (com.yunke.helper.accessibility.n.C("android.widget.TextView", "红包") != null) {
                    com.yunke.util.j.d("---误点到了红包，准备返回---");
                    com.yunke.helper.accessibility.n.L0();
                }
            }
        } else {
            String v0_10;
            if (!com.yunke.helper.action.SayHelloMem.i().equals("0")) {
                if (!com.yunke.helper.action.SayHelloMem.i().equals("1")) {
                    if (!com.yunke.helper.action.SayHelloMem.i().equals("2")) {
                        v0_10 = "";
                    } else {
                        v0_10 = "只看女生";
                    }
                } else {
                    v0_10 = "只看男生";
                }
            } else {
                v0_10 = "查看全部";
            }
            String v3_9 = com.yunke.helper.accessibility.n.S(v3_4, v0_10);
            if (v3_9 != null) {
                com.yunke.helper.accessibility.n.N0(v3_9);
                com.yunke.helper.action.SayHelloMem.I();
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI11");
                return;
            }
        }
        return;
    }
}
