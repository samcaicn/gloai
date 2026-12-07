package com.yunke.helper.action;
public class ActionClickSnsCameraBtn implements com.yunke.helper.action.Action {

    public ActionClickSnsCameraBtn()
    {
        return;
    }

    private void b(boolean p4)
    {
        com.yunke.rpa.uni.UiObject v0_1 = new StringBuilder();
        v0_1.append("---clickSnsTopButton----longClick:");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.rpa.uni.UiObject v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        if ((com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) && (v0_2 == null)) {
            com.yunke.util.j.d("---clickSnsTopButton----111111");
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PHOTOGRAPH_BUTTON);
        }
        if (v0_2 == null) {
            com.yunke.util.j.d("---clickSnsTopButton----3333");
            com.yunke.rpa.uni.UiObject v0_8 = com.yunke.rpa.api.By.a.z("拍照分享").P(-1);
            if (v0_8 == null) {
                com.yunke.util.j.d("---clickSnsTopButton----5555");
                return;
            } else {
                com.yunke.util.j.d("---clickSnsTopButton----4444");
                if (p4 == null) {
                    v0_8.s();
                    return;
                } else {
                    v0_8.T();
                    return;
                }
            }
        } else {
            com.yunke.util.j.d("---clickSnsTopButton----2222");
            if (p4 == null) {
                com.yunke.helper.accessibility.n.N0(v0_2);
                return;
            } else {
                com.yunke.helper.accessibility.n.z1(v0_2);
                return;
            }
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.util.j.d("ActionClickSnsCameraBtn---");
        if ((!com.yunke.helper.task.TaskId.assertTaskId(40)) || (com.yunke.helper.task.data.y0.T())) {
            if (((!com.yunke.helper.task.TaskId.assertTaskId(43)) && (!com.yunke.helper.task.TaskId.assertTaskId(35))) || (!com.yunke.helper.task.data.y0.a0())) {
                com.yunke.helper.w0.g();
                com.yunke.helper.task.data.y0.t();
                com.yunke.helper.task.data.y0.c0();
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI"))) {
                    com.yunke.util.j.d("ActionClickSnsCameraBtn---3333333");
                    return;
                } else {
                    com.yunke.util.j.d("ActionClickSnsCameraBtn---1111");
                    int v4 = 0;
                    if (com.yunke.helper.task.TaskId.assertTaskId(68)) {
                        com.yunke.helper.task.data.y0.t0(0);
                    }
                    boolean v2_7 = new StringBuilder();
                    v2_7.append("--WechatShareSnsMem.getSelectCunt()--");
                    v2_7.append(com.yunke.helper.task.data.y0.t());
                    com.yunke.util.j.d(v2_7.toString());
                    boolean v2_10 = new StringBuilder();
                    v2_10.append("--WechatShareSnsMem.picSelectOver()--");
                    v2_10.append(com.yunke.helper.task.data.y0.c0());
                    com.yunke.util.j.d(v2_10.toString());
                    if (((!com.yunke.helper.task.TaskId.assertTaskId(40)) || (!com.yunke.helper.task.data.y0.O())) && (!com.yunke.helper.task.TaskId.assertTaskId(39))) {
                        if ((com.yunke.helper.task.data.y0.t() != 0) && (com.yunke.helper.task.data.y0.c0())) {
                            com.yunke.util.j.d("ActionClickSnsCameraBtn---4444444");
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        } else {
                            boolean v2_19 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                            if ((!com.yunke.helper.task.TaskId.assertTaskId(40)) || ((!v2_19) || (!"发表".equals(com.yunke.helper.accessibility.n.g0(v2_19))))) {
                                this.b(0);
                                if ((com.yunke.helper.task.TaskId.assertTaskId(40)) || ((com.yunke.helper.task.TaskId.assertTaskId(43)) || ((com.yunke.helper.task.TaskId.assertTaskId(35)) || ((com.yunke.helper.task.TaskId.assertTaskId(68)) || (com.yunke.helper.task.TaskId.assertTaskId(120)))))) {
                                    com.yunke.helper.w0.j();
                                    com.yunke.util.j.d("ActionClickSnsCameraBtn---5555555");
                                    android.view.accessibility.AccessibilityNodeInfo v8_8 = com.yunke.helper.accessibility.n.T("从相册选择");
                                    if (v8_8 == null) {
                                        v8_8 = com.yunke.helper.accessibility.n.T("从手机相册选择");
                                    }
                                    String v0_2 = new StringBuilder();
                                    v0_2.append("ActionClickSnsCameraBtn---nodeInfosByText--");
                                    if (v8_8 != null) {
                                        v4 = 1;
                                    }
                                    v0_2.append(v4);
                                    com.yunke.util.j.d(v0_2.toString());
                                    if (v8_8 != null) {
                                        com.yunke.helper.accessibility.n.N0(v8_8);
                                        com.yunke.helper.w0.j();
                                        com.yunke.helper.w0.i();
                                        if (com.yunke.helper.accessibility.n.T("拍照，记录生活") != null) {
                                            com.yunke.util.j.d("ActionClickSnsCameraBtn---6666666");
                                            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON));
                                        }
                                    }
                                }
                            } else {
                                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                                return;
                            }
                        }
                    } else {
                        this.b(1);
                        return;
                    }
                }
            } else {
                com.yunke.util.j.d("ActionClickSnsCameraBtn---22222");
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_MY_HEAD_IMAGE));
                return;
            }
        } else {
            com.yunke.helper.w0.g();
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                com.yunke.util.j.d("ActionClickSnsCameraBtn---朋友圈界面返回");
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
        return;
    }
}
