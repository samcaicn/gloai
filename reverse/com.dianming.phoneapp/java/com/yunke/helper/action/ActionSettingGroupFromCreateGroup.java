package com.yunke.helper.action;
public class ActionSettingGroupFromCreateGroup implements com.yunke.helper.action.Action {

    public ActionSettingGroupFromCreateGroup()
    {
        return;
    }

    private void b(String p6, boolean p7, com.yunke.util.h p8)
    {
        long v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        if (v0_1 != 0) {
            p8.b = "";
            int v1_3 = 0;
            while (v1_3 < v0_1.getChildCount()) {
                String v2_0 = v0_1.getChild(v1_3);
                android.view.accessibility.AccessibilityNodeInfo v3 = com.yunke.helper.accessibility.n.S(v2_0, p6);
                android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_GROUP_OPTIONS_CHECKBOX);
                p8.b = com.yunke.util.h.b(v2_0);
                if (v3 == null) {
                    v1_3++;
                } else {
                    if (p7 == null) {
                        com.yunke.helper.accessibility.n.N0(v3);
                        return;
                    } else {
                        if ((v4_1 != null) && ("已关闭".equals(com.yunke.helper.accessibility.n.f0(v4_1)))) {
                            com.yunke.helper.accessibility.n.V0(v4_1);
                        }
                        return;
                    }
                }
            }
        }
        if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p8.c())) {
            com.yunke.helper.action.ActionSettingGroupFromCreateGroup.c(v0_1);
            return;
        } else {
            com.yunke.helper.accessibility.n.z0(v0_1);
            com.yunke.helper.w0.h(1300);
            this.b(p6, p7, p8);
            return;
        }
    }

    public static void c(android.view.accessibility.AccessibilityNodeInfo p1)
    {
        if (com.yunke.helper.accessibility.n.F1(p1)) {
            com.yunke.helper.w0.g();
            com.yunke.helper.action.ActionSettingGroupFromCreateGroup.c(p1);
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.j();
        com.yunke.util.h v3_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        if (v3_8 != null) {
            com.yunke.helper.action.ActionSettingGroupFromCreateGroup.c(v3_8);
        }
        if (android.text.TextUtils.isEmpty(com.yunke.helper.action.CreateGroupMem.c())) {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.action.CreateGroupMem.b())) {
                if (android.text.TextUtils.isEmpty(com.yunke.helper.action.CreateGroupMem.d())) {
                    if (android.text.TextUtils.isEmpty(com.yunke.helper.action.CreateGroupMem.e())) {
                        if (com.yunke.helper.action.CreateGroupMem.g()) {
                            com.yunke.helper.w0.j();
                            com.yunke.helper.w0.j();
                            this.b("消息免打扰", 1, new com.yunke.util.h());
                        }
                        if (com.yunke.helper.action.CreateGroupMem.j()) {
                            com.yunke.helper.w0.j();
                            com.yunke.helper.w0.j();
                            this.b("置顶聊天", 1, new com.yunke.util.h());
                        }
                        if (com.yunke.helper.action.CreateGroupMem.h()) {
                            com.yunke.helper.w0.j();
                            com.yunke.helper.w0.j();
                            this.b("保存到通讯录", 1, new com.yunke.util.h());
                        }
                        if (com.yunke.helper.action.CreateGroupMem.i()) {
                            com.yunke.helper.w0.j();
                            com.yunke.helper.w0.j();
                            this.b("显示群成员昵称", 1, new com.yunke.util.h());
                        }
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    } else {
                        this.b("我在群里的昵称", 0, new com.yunke.util.h());
                        return;
                    }
                } else {
                    this.b("备注", 0, new com.yunke.util.h());
                    return;
                }
            } else {
                this.b("群公告", 0, new com.yunke.util.h());
                return;
            }
        } else {
            this.b("群聊名称", 0, new com.yunke.util.h());
            return;
        }
    }
}
