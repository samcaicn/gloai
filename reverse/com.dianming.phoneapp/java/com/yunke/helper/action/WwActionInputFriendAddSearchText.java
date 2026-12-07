package com.yunke.helper.action;
public class WwActionInputFriendAddSearchText implements com.yunke.helper.action.Action {

    public WwActionInputFriendAddSearchText()
    {
        return;
    }

    private void b()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1;
        if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
            v0_1 = com.yunke.helper.task.data.a.b.getFriendKey().trim();
        } else {
            v0_1 = com.yunke.helper.task.data.g.l();
        }
        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), "");
        com.yunke.helper.w0.i();
        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), v0_1);
        com.yunke.helper.w0.g();
        StringBuilder v1_3 = new StringBuilder();
        v1_3.append("搜索：");
        v1_3.append(v0_1);
        StringBuilder v1_5 = com.yunke.helper.accessibility.n.T(v1_3.toString());
        if (v1_5 == null) {
            StringBuilder v1_7 = new StringBuilder();
            v1_7.append("网络查找手机/邮箱：");
            v1_7.append(v0_1);
            android.view.accessibility.AccessibilityNodeInfo v0_4 = com.yunke.helper.accessibility.n.T(v1_7.toString());
            if (v0_4 != null) {
                com.yunke.helper.accessibility.n.N0(v0_4);
            }
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v1_5);
            return;
        }
    }

    private void c()
    {
        if (com.yunke.helper.accessibility.n.T("查找中") == null) {
            if (com.yunke.helper.accessibility.n.T("该用户不存在") != null) {
                if (com.yunke.helper.task.data.a.b != null) {
                    com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "1", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                }
                if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
                    com.yunke.helper.task.data.a.f();
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.friends.controller.WechatFriendAddSearchActivity");
                } else {
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
            if (com.yunke.helper.accessibility.n.T("操作异常，暂无法使用") != null) {
                if (com.yunke.helper.task.data.a.b != null) {
                    com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "5", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                }
                if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
                    com.yunke.helper.task.data.a.f();
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.friends.controller.WechatFriendAddSearchActivity");
                } else {
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.w0.j();
            this.c();
            return;
        }
    }

    private void d()
    {
        android.content.Context v0_0 = com.yunke.helper.task.data.g.g();
        v0_0.setCompanyWechat(Integer.valueOf(2));
        String v3_5 = new StringBuilder();
        v3_5.append("-----企业微信状态  脚本=");
        v3_5.append(com.yunke.util.GsonUtils.a.d(v0_0));
        com.yunke.util.LogUtils.a.c(v3_5.toString());
        android.content.Intent v2_1 = new android.content.Intent();
        v2_1.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.WeChatFriendsOperationsService"));
        v2_1.putExtra("type", 2);
        v2_1.putExtra("data", v0_0);
        com.yunke.helper.a0.n().p().a().startService(v2_1);
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p2)
    {
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
            if ((com.yunke.helper.task.data.a.v() != null) && (com.yunke.helper.task.data.a.v().size() > 0)) {
                com.yunke.helper.task.data.a.f0(0);
            }
            if (!com.yunke.helper.task.data.a.y()) {
                if (com.yunke.helper.task.data.a.e() == null) {
                    if (com.yunke.helper.accessibility.n.L0()) {
                        com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.friends.controller.FriendAddMenu3rdActivity");
                    }
                    return;
                } else {
                    this.b();
                    com.yunke.helper.w0.g();
                    this.c();
                    return;
                }
            } else {
                this.b();
                com.yunke.helper.w0.g();
                this.c();
                return;
            }
        } else {
            if (!com.yunke.helper.task.data.g.p()) {
                this.b();
                com.yunke.helper.w0.g();
                com.yunke.helper.w0.g();
                this.c();
                return;
            } else {
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }
}
