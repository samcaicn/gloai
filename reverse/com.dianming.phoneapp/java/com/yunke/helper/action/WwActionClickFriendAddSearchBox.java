package com.yunke.helper.action;
public class WwActionClickFriendAddSearchBox implements com.yunke.helper.action.Action {

    public WwActionClickFriendAddSearchBox()
    {
        return;
    }

    private void b()
    {
        if (!com.yunke.helper.util.i.b(com.yunke.helper.a0.n().p().a())) {
            com.yunke.helper.accessibility.n.V0(com.yunke.helper.accessibility.n.I("android.widget.EditText"));
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("搜索客户手机号添加"));
            com.yunke.helper.w0.j();
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.wework.friends.controller.WechatFriendAddSearchActivity");
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.helper.w0.j();
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.wework.friends.controller.FriendAddMenu3rdActivity")) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
                if (!com.yunke.helper.task.data.a.y()) {
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.helper.w0.j();
                    if (!com.yunke.helper.util.i.b(com.yunke.helper.a0.n().p().a())) {
                        com.yunke.helper.accessibility.n.V0(com.yunke.helper.accessibility.n.I("android.widget.EditText"));
                        return;
                    } else {
                        android.view.accessibility.AccessibilityNodeInfo v2_10 = com.yunke.helper.accessibility.n.T("搜索客户手机号添加");
                        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.T("搜索手机号添加");
                        if (v2_10 == null) {
                            if (v0_1 != null) {
                                com.yunke.helper.accessibility.n.N0(v0_1);
                                return;
                            }
                        } else {
                            com.yunke.helper.accessibility.n.N0(v2_10);
                            return;
                        }
                    }
                }
            } else {
                if (!com.yunke.helper.task.data.g.p()) {
                    com.yunke.helper.w0.j();
                    this.b();
                    return;
                } else {
                    com.yunke.helper.w0.i();
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
        }
        return;
    }
}
