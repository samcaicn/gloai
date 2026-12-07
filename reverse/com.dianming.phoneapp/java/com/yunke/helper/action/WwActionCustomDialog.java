package com.yunke.helper.action;
public class WwActionCustomDialog implements com.yunke.helper.action.Action {

    public WwActionCustomDialog()
    {
        return;
    }

    private void b()
    {
        if (com.yunke.helper.accessibility.n.T("发送申请") != null) {
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.L0();
            if (com.yunke.helper.accessibility.n.T("添加为联系人") != null) {
                com.yunke.helper.w0.i();
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.wework.msg.controller.ExternalGroupMemberActivity");
            }
        }
        return;
    }

    private void c()
    {
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.T("发消息");
        if (v1_1 != null) {
            com.yunke.util.j.c("wxz", "DIALOG CLICK NEWS");
            com.yunke.helper.accessibility.n.N0(v1_1);
            return;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v1_0 = com.yunke.helper.accessibility.n.I("android.widget.ScrollView");
            if (v1_0 != null) {
                com.yunke.helper.accessibility.n.z0(v1_0);
                String v0_1 = com.yunke.helper.accessibility.n.T("发消息");
                if (v0_1 == null) {
                    com.yunke.helper.accessibility.n.N0(v0_1);
                    com.yunke.util.j.c("wxz", "DIALOG CLICK NEWS222222");
                }
            }
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p10)
    {
        com.yunke.helper.w0.i();
        boolean v10_10 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.T("需要微信授权"));
        boolean v0_0 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.T("对方已离职，无法添加"));
        String v1_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.T("当前功能暂时被限制，请稍后再试"));
        String v2_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.T("因包含企业设置的敏感词，请确认是否发送"));
        String v3_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.T("已离开当前企业"));
        String v5_1 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.T("查看同事信息过于频繁，请注意保密"));
        String v6_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.T("为方便对方准确识别你，添加好友前请先完成实名认证。"));
        if (!com.yunke.helper.task.TaskId.assertTaskId(134)) {
            if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
                if (!v10_10) {
                    if (v1_2 == null) {
                        if (v6_2 != null) {
                            com.yunke.helper.task.TaskId.stop("添加好友前请先完成实名认证。");
                        }
                    } else {
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("确定"));
                        com.yunke.helper.w0.i();
                        return;
                    }
                } else {
                    com.yunke.helper.task.TaskId.stop("请授权后重新执行任务");
                    return;
                }
            } else {
                if (!com.yunke.helper.util.i.e(com.yunke.helper.a0.n().p().a())) {
                    if (android.text.TextUtils.isEmpty(v10_10)) {
                        if (android.text.TextUtils.isEmpty(v1_2)) {
                            if (android.text.TextUtils.isEmpty(v0_0)) {
                                if (android.text.TextUtils.isEmpty(v2_2)) {
                                    if (android.text.TextUtils.isEmpty(v3_2)) {
                                        if (android.text.TextUtils.isEmpty(v5_1)) {
                                            if (!android.text.TextUtils.isEmpty(v6_2)) {
                                                com.yunke.helper.task.data.g.J(v6_2);
                                            }
                                        } else {
                                            com.yunke.helper.task.data.g.J(v5_1);
                                        }
                                    } else {
                                        com.yunke.helper.task.data.g.J(v3_2);
                                    }
                                } else {
                                    com.yunke.helper.task.data.g.J(v2_2);
                                }
                            } else {
                                com.yunke.helper.task.data.g.J(v0_0);
                            }
                        } else {
                            com.yunke.helper.task.data.g.J(v1_2);
                        }
                    } else {
                        com.yunke.helper.task.data.g.J(v10_10);
                    }
                } else {
                    boolean v10_1 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O("com.tencent.wework:id/cfm"));
                    if (!android.text.TextUtils.isEmpty(v10_1)) {
                        com.yunke.helper.task.data.g.J(v10_1);
                    }
                }
                com.yunke.helper.w0.i();
                boolean v10_2 = com.yunke.helper.accessibility.n.T("确定");
                if (!v10_2) {
                    v10_2 = com.yunke.helper.accessibility.n.T("取消");
                }
                com.yunke.helper.accessibility.n.N0(v10_2);
                com.yunke.helper.w0.i();
                return;
            }
        } else {
            if (android.text.TextUtils.isEmpty(v5_1)) {
                boolean v10_5 = com.yunke.helper.accessibility.n.T("我知道了");
                boolean v0_3 = com.yunke.helper.accessibility.n.T("确定");
                if (v10_5) {
                    com.yunke.helper.accessibility.n.N0(v10_5);
                    com.yunke.helper.w0.g();
                    this.c();
                }
                if (v0_3) {
                    com.yunke.helper.accessibility.n.N0(v0_3);
                    com.yunke.helper.w0.g();
                    this.c();
                    return;
                }
            } else {
                com.yunke.helper.w0.g();
                com.yunke.util.j.c("wxz", "查看同事信息过于频繁，请注意保密");
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("我知道了"));
                com.yunke.helper.w0.g();
                this.c();
                return;
            }
        }
        return;
    }
}
