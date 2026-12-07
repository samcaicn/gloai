package com.yunke.helper.action;
public class ActionAddFriendLoadingUi implements com.yunke.helper.action.Action {

    public ActionAddFriendLoadingUi()
    {
        return;
    }

    private void b()
    {
        com.yunke.util.j.d("---clickEdit---");
        com.yunke.helper.action.WechatCurrentActivity v0_3 = com.yunke.rpa.api.By.a;
        if (v0_3.q("android.widget.TextView").v("取消按钮").P(-1) == null) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.util.j.d("---performBack---updateCurrent");
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fts.ui.FTSMainUI");
            return;
        } else {
            com.yunke.util.j.d("---uiObject---");
            com.yunke.helper.action.WechatCurrentActivity v0_5 = v0_3.q("android.widget.EditText").P(-1);
            if (v0_5 != null) {
                v0_5.q0();
                com.yunke.util.j.d("---uiObject---updateCurrent");
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fts.ui.FTSMainUI");
            }
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.action.WechatCurrentActivity v3_2 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("头像").P(-1);
        if (v3_2 != null) {
            com.yunke.util.j.d("---uiHead---");
        }
        if ((!com.yunke.helper.task.TaskId.assertTaskId(2)) || (com.yunke.helper.task.data.k.t())) {
            if (((!com.yunke.helper.task.TaskId.assertTaskId(58)) && ((!com.yunke.helper.task.TaskId.assertTaskId(91)) && ((!com.yunke.helper.task.TaskId.assertTaskId(111)) && (!com.yunke.helper.task.TaskId.assertTaskId(113))))) || (com.yunke.helper.task.data.a.y())) {
                if ((!com.yunke.helper.task.TaskId.assertTaskId(143)) || (!com.yunke.helper.task.data.v.r())) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(149)) || (com.yunke.helper.task.data.m.b() != null)) {
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(156)) || (!com.yunke.helper.task.data.g0.j())) {
                            com.yunke.util.j.d("---暂时不满足，不用管---");
                            if (v3_2 == null) {
                                if (com.yunke.helper.task.TaskId.assertTaskId(156)) {
                                    com.yunke.util.j.d("---当前是TASK_SEND_FRIEND_FOR_SEARCH---");
                                    if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MAIN_ADDRESSBOOK) != null) {
                                        com.yunke.util.j.d("---刷新主界面---");
                                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.LauncherUI");
                                    }
                                }
                                return;
                            } else {
                                com.yunke.util.j.d("---uiHead---updateCurrent(WechatUI.UI_CONTACT_INFO)");
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                return;
                            }
                        } else {
                            com.yunke.util.j.d("-----ActionAddFriendLoadingUi--44");
                            this.b();
                            return;
                        }
                    } else {
                        com.yunke.util.j.d("-----ActionAddFriendLoadingUi--33");
                        this.b();
                        return;
                    }
                } else {
                    com.yunke.util.j.d("-----ActionAddFriendLoadingUi--22");
                    this.b();
                    return;
                }
            } else {
                com.yunke.util.j.d("-----ActionAddFriendLoadingUi--11");
                this.b();
                return;
            }
        } else {
            com.yunke.util.j.d("-----ActionAddFriendLoadingUi--00");
            this.b();
            return;
        }
    }
}
