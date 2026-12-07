package com.yunke.helper.action;
public class ActionToastForAddGroupFriend implements com.yunke.helper.action.Action {

    public ActionToastForAddGroupFriend()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        if (!com.yunke.helper.task.data.k.m) {
            if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) {
                com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.fts.ui.FTSMainUI");
            }
            com.yunke.helper.w0.h(500);
            if (com.yunke.helper.util.h.x()) {
                com.yunke.helper.w0.h(500);
                com.yunke.helper.accessibility.n.E1(0);
                com.yunke.helper.w0.h(500);
                if (b3.h.d()) {
                    String v3_7 = b3.g.a(com.yunke.helper.task.data.b.u().trim(), Boolean.TRUE);
                    if (v3_7 == null) {
                        com.yunke.helper.task.TaskId.stop("搜索不到该群组名称");
                    } else {
                        com.yunke.helper.accessibility.n.N0(v3_7);
                        return;
                    }
                }
            } else {
                com.yunke.helper.task.TaskId.stop("当前微信号获取失败");
                return;
            }
        }
        return;
    }
}
