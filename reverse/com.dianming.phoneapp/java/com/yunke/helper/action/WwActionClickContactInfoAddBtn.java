package com.yunke.helper.action;
public class WwActionClickContactInfoAddBtn implements com.yunke.helper.action.Action {

    public WwActionClickContactInfoAddBtn()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.w0.i();
        int v0_7 = com.yunke.helper.accessibility.n.T("对方无外部联系人权限，无法添加到通讯录");
        com.yunke.helper.a0$i v1_2 = com.yunke.helper.accessibility.n.T("对方已离职，无法添加");
        android.view.accessibility.AccessibilityNodeInfo vtmp3 = com.yunke.helper.accessibility.n.T("操作异常，暂无法使用");
        if ((v0_7 == 0) && ((v1_2 == null) && (vtmp3 == null))) {
            return;
        } else {
            if (com.yunke.helper.task.data.a.b != null) {
                com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "5", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
            }
            com.yunke.helper.task.data.a.f();
            com.yunke.helper.task.data.a.m = 0;
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }

    private void c(int p5)
    {
        android.content.Context v0_0 = com.yunke.helper.task.data.g.g();
        v0_0.setCompanyWechat(Integer.valueOf(p5));
        String v1_6 = new StringBuilder();
        v1_6.append("-----企业微信状态  脚本=");
        v1_6.append(com.yunke.util.GsonUtils.a.d(v0_0));
        com.yunke.util.LogUtils.a.c(v1_6.toString());
        android.content.Intent v5_2 = new android.content.Intent();
        v5_2.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.WeChatFriendsOperationsService"));
        v5_2.putExtra("type", 3);
        v5_2.putExtra("data", v0_0);
        com.yunke.helper.a0.n().p().a().startService(v5_2);
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p15)
    {
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.TaskId.assertTaskId(126)) {
            if (!com.yunke.helper.task.data.a.y()) {
                com.yunke.helper.task.data.a.m = 0;
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                com.yunke.helper.action.WechatCurrentActivity v15_16 = com.yunke.helper.accessibility.n.T("对方无外部联系人权限，无法添加到通讯录");
                Integer v2_1 = com.yunke.helper.accessibility.n.T("对方已离职，无法添加");
                android.view.accessibility.AccessibilityNodeInfo vtmp8 = com.yunke.helper.accessibility.n.T("操作异常，暂无法使用");
                if ((v15_16 == null) && ((v2_1 == null) && (vtmp8 == null))) {
                    if (((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a.b.getRemark())) && ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a.b.getFriendCompany())) && ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a.b.getFriendPhone())) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a.b.getDetail()))))) || (com.yunke.helper.task.data.a.m)) {
                        if ((com.yunke.helper.task.data.a.v() != null) && ((com.yunke.helper.task.data.a.v().size() > 0) && (!com.yunke.helper.task.data.a.A()))) {
                            com.yunke.helper.action.WechatCurrentActivity v15_37 = com.yunke.helper.accessibility.n.T("设置标签");
                            if (v15_37 != null) {
                                com.yunke.helper.accessibility.n.N0(v15_37);
                                return;
                            }
                        }
                        if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.wework.contact.controller.ContactDetailActivity")) || (com.yunke.helper.accessibility.n.T("发消息") == null)) {
                            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("添加为联系人"));
                            this.b();
                            return;
                        } else {
                            if (com.yunke.helper.task.data.a.b != null) {
                                com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "2", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                            }
                            com.yunke.helper.task.data.a.f();
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.wework.friends.controller.WechatFriendAddSearchActivity");
                            return;
                        }
                    } else {
                        com.yunke.helper.action.WechatCurrentActivity v15_4 = com.yunke.helper.accessibility.n.T("设置备注和描述");
                        if (v15_4 == null) {
                            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("描述"));
                            return;
                        } else {
                            com.yunke.helper.accessibility.n.N0(v15_4);
                            return;
                        }
                    }
                } else {
                    if (com.yunke.helper.task.data.a.b != null) {
                        com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "5", com.yunke.helper.task.data.a.p().isEmpty(), "", com.yunke.common.utils.b0.d());
                    }
                    com.yunke.helper.task.data.a.f();
                    com.yunke.helper.task.data.a.m = 0;
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            }
        } else {
            com.yunke.helper.action.WechatCurrentActivity v15_14 = com.yunke.helper.accessibility.n.T("对方无外部联系人权限，无法添加到通讯录");
            Integer v2_0 = com.yunke.helper.accessibility.n.T("对方已离职，无法添加");
            if ((v15_14 == null) && (v2_0 == null)) {
                com.yunke.helper.action.WechatCurrentActivity v15_15 = com.yunke.helper.accessibility.n.T("发消息");
                String v0_1 = com.yunke.helper.accessibility.n.T("添加为联系人");
                if (com.yunke.helper.task.data.g.n() != 0) {
                    if (v0_1 == null) {
                        if (v15_15 != null) {
                            this.c(1);
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.task.TaskId.stop();
                        }
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.N0(v0_1);
                        return;
                    }
                } else {
                    if (v15_15 != null) {
                        com.yunke.helper.accessibility.n.N0(v15_15);
                    }
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            } else {
                this.c(2);
                com.yunke.helper.task.data.g.E(1);
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }
}
