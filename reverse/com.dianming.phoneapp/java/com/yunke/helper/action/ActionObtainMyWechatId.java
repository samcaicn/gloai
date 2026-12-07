package com.yunke.helper.action;
public class ActionObtainMyWechatId implements com.yunke.helper.action.Action {

    public ActionObtainMyWechatId()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(89)) || (com.yunke.helper.action.SyncLableBySearchMem.a == null)) {
            com.yunke.helper.accessibility.n.E1(3);
            com.yunke.helper.w0.i();
            if ((!com.yunke.helper.task.TaskId.assertTaskId(76)) && (!com.yunke.helper.task.TaskId.assertTaskId(77))) {
                String v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_WECHAT_ID);
                java.util.ArrayList v1_0 = com.yunke.helper.accessibility.n.g0(v0_4);
                if ((v0_4 == null) || (android.text.TextUtils.isEmpty(v1_0))) {
                    com.yunke.helper.task.TaskId.stop("获取微信号失败");
                    return;
                } else {
                    String v0_9 = v1_0.substring(4).trim();
                    com.yunke.helper.a0.n().O(v0_9);
                    com.yunke.common.utils.b0.s("current_wechat_id", v0_9);
                    if (!com.yunke.helper.task.TaskId.assertTaskId(89)) {
                        if (!com.yunke.helper.task.data.t0.d()) {
                            String v4_4 = new StringBuilder();
                            v4_4.append("获取微信号成功：");
                            v4_4.append(com.yunke.helper.a0.n().o());
                            com.yunke.helper.task.TaskId.stop(v4_4.toString());
                            return;
                        } else {
                            com.yunke.helper.accessibility.n.E1(0);
                            com.yunke.helper.w0.g();
                            b3.h.d();
                            return;
                        }
                    } else {
                        String v0_16 = ((java.util.HashMap) com.yunke.helper.action.SyncLableBySearchMem.b.get(v0_9));
                        if (v0_16 == null) {
                            com.yunke.helper.task.TaskId.stop("没有当前微信号下的数据");
                            return;
                        } else {
                            com.yunke.helper.action.SyncLableBySearchMem.a = v0_16;
                            com.yunke.helper.task.data.k.K(89, new java.util.ArrayList(v0_16.keySet()), 0);
                            com.yunke.helper.accessibility.n.E1(0);
                            return;
                        }
                    }
                }
            } else {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_MY_CARD_QR_CODE);
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.setting.ui.setting.SettingsPersonalInfoUI");
                return;
            }
        } else {
            return;
        }
    }
}
