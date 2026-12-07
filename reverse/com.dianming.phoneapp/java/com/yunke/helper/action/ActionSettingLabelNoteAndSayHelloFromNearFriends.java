package com.yunke.helper.action;
public class ActionSettingLabelNoteAndSayHelloFromNearFriends implements com.yunke.helper.action.Action {

    public ActionSettingLabelNoteAndSayHelloFromNearFriends()
    {
        return;
    }

    private void b()
    {
        if (com.yunke.helper.accessibility.n.T("正在发送...") == null) {
            if (com.yunke.helper.accessibility.n.T("向TA说句话打个招呼") == null) {
                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                    com.yunke.helper.accessibility.n.L0();
                }
                return;
            } else {
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            com.yunke.helper.w0.j();
            this.b();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p11)
    {
        if (!com.yunke.helper.action.SayHelloMem.h()) {
            if ((!android.text.TextUtils.isEmpty(com.yunke.helper.action.SayHelloMem.F())) || (!android.text.TextUtils.isEmpty(com.yunke.helper.action.SayHelloMem.B()))) {
                android.view.accessibility.AccessibilityNodeInfo v11_17 = b3.e.e();
                if (!com.yunke.helper.util.h.g()) {
                    String v6_5 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE).iterator();
                    while (v6_5.hasNext()) {
                        String v7_19 = ((android.view.accessibility.AccessibilityNodeInfo) v6_5.next());
                        int v8_3 = com.yunke.helper.accessibility.n.g0(v7_19);
                        if ((!android.text.TextUtils.isEmpty(v8_3)) && (("设置备注和标签".equals(v8_3)) || (v8_3.contains("资料")))) {
                            com.yunke.helper.accessibility.n.N0(v7_19);
                            break;
                        }
                    }
                    com.yunke.helper.w0.j();
                    String v6_6 = com.yunke.helper.accessibility.n.T("备注名");
                    if (v6_6 != null) {
                        com.yunke.helper.accessibility.n.N0(v6_6);
                        com.yunke.helper.w0.j();
                    }
                }
                String v6_7 = com.yunke.helper.util.h.u();
                if (v6_7 != null) {
                    if (!android.text.TextUtils.equals(v6_7.getClassName(), "android.widget.EditText")) {
                        v6_7 = com.yunke.helper.accessibility.n.G(v6_7, "android.widget.EditText");
                    }
                    if ((v6_7 != null) && (!android.text.TextUtils.isEmpty(com.yunke.helper.action.SayHelloMem.F()))) {
                        if (android.text.TextUtils.isEmpty(v11_17)) {
                            v11_17 = com.yunke.helper.accessibility.n.g0(v6_7);
                        }
                        if (!v11_17.startsWith(com.yunke.helper.action.SayHelloMem.F())) {
                            v11_17 = com.yunke.helper.action.SayHelloMem.F().concat(v11_17);
                        }
                        com.yunke.helper.accessibility.n.C1(v6_7, v11_17);
                    }
                    com.yunke.helper.w0.j();
                    if (!android.text.TextUtils.isEmpty(com.yunke.helper.action.SayHelloMem.B())) {
                        com.yunke.util.j.a("标签测试", "附近加人");
                        android.view.accessibility.AccessibilityNodeInfo v11_45 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_TEXTVIEW);
                        if (v11_45 == null) {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_VIEWGROUP);
                        } else {
                            com.yunke.helper.accessibility.n.N0(v11_45);
                        }
                        com.yunke.helper.w0.h(1500);
                        android.view.accessibility.AccessibilityNodeInfo v11_2 = com.yunke.helper.action.SayHelloMem.B().split("#,#");
                        if (android.text.TextUtils.equals("选择标签", com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE)))) {
                            com.yunke.util.j.a("标签测试", "editLabels--进入新添加标签");
                            String v7_7 = new java.util.ArrayList();
                            v7_7.add(v11_2[0]);
                            android.view.accessibility.AccessibilityNodeInfo v11_5 = com.yunke.helper.action.WechatScriptLableUtil.a.a(v7_7);
                            if (!android.text.TextUtils.isEmpty(v11_5)) {
                                com.yunke.helper.task.TaskId.stop(v11_5);
                                return;
                            }
                        } else {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                            com.yunke.helper.w0.i();
                            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT), v11_2[0]);
                        }
                        com.yunke.helper.w0.j();
                        android.view.accessibility.AccessibilityNodeInfo v11_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        if ((v11_9 == null) || (!v11_9.isEnabled())) {
                            com.yunke.helper.w0.h(1000);
                            android.view.accessibility.AccessibilityNodeInfo v11_12 = com.yunke.helper.accessibility.n.J("android.widget.Button", "完成");
                            if (v11_12 == null) {
                                com.yunke.helper.accessibility.n.L0();
                            } else {
                                com.yunke.util.j.a("标签测试", "点击完成");
                                com.yunke.helper.accessibility.n.V0(v11_12);
                            }
                        } else {
                            com.yunke.helper.accessibility.n.N0(v11_9);
                        }
                    }
                    com.yunke.helper.w0.h(1500);
                    String v6_0 = com.yunke.helper.accessibility.n.T("保存");
                    String v7_16 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    if ((v6_0 == null) || (!v6_0.isEnabled())) {
                        if ((v7_16 == null) || ((!android.text.TextUtils.equals("保存", com.yunke.helper.accessibility.n.g0(v7_16))) || (!v7_16.isEnabled()))) {
                            com.yunke.helper.accessibility.n.L0();
                            com.yunke.helper.w0.i();
                            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP) != null) {
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                            }
                        } else {
                            com.yunke.helper.accessibility.n.N0(v7_16);
                        }
                    } else {
                        com.yunke.helper.accessibility.n.N0(v6_0);
                    }
                } else {
                    com.yunke.helper.task.TaskId.stop("设置备注标签失败");
                    return;
                }
            }
            com.yunke.helper.action.SayHelloMem.T(1);
            com.yunke.helper.w0.h(1500);
            if ((com.yunke.helper.accessibility.n.T("备注名") != null) || (com.yunke.helper.accessibility.n.M("android.widget.TextView", "备注和标签") != null)) {
                com.yunke.helper.accessibility.n.L0();
            }
            com.yunke.helper.w0.j();
            if ((!com.yunke.helper.action.SayHelloMem.h()) || (com.yunke.helper.action.SayHelloMem.z())) {
                if (com.yunke.helper.action.SayHelloMem.z()) {
                    com.yunke.helper.accessibility.n.L0();
                }
            } else {
                if (com.yunke.helper.o0.a(com.yunke.common.utils.b0.d())) {
                    android.view.accessibility.AccessibilityNodeInfo v11_30 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
                    if ((v11_30 == null) || (!v11_30.isVisibleToUser())) {
                        com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW));
                        com.yunke.helper.w0.h(1000);
                    }
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
                    com.yunke.helper.w0.h(5000);
                    android.view.accessibility.AccessibilityNodeInfo v11_36 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_MESSAGE);
                    if ((v11_36 != null) && (!android.text.TextUtils.equals(v11_36.getClassName(), "android.widget.EditText"))) {
                        v11_36 = com.yunke.helper.accessibility.n.G(v11_36, "android.widget.EditText");
                    }
                    com.yunke.helper.accessibility.n.C1(v11_36, " ");
                    com.yunke.helper.w0.i();
                    if (!android.text.TextUtils.isEmpty(com.yunke.helper.action.SayHelloMem.D())) {
                        com.yunke.helper.accessibility.n.C1(v11_36, com.yunke.helper.action.SayHelloMem.D());
                        com.yunke.helper.action.SayHelloMem.D();
                    }
                    com.yunke.helper.action.SayHelloMem.J();
                    com.yunke.helper.w0.i();
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                    com.yunke.helper.w0.j();
                    this.b();
                    return;
                }
            }
        }
        return;
    }
}
