package com.yunke.helper.action;
public class WwActionSendNews implements com.yunke.helper.action.Action {

    public WwActionSendNews()
    {
        return;
    }

    private void b()
    {
        android.view.accessibility.AccessibilityNodeInfo v1_0 = com.yunke.helper.accessibility.n.T("发消息");
        if (v1_0 != null) {
            com.yunke.helper.accessibility.n.N0(v1_0);
            return;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v1_2 = com.yunke.helper.accessibility.n.I("android.widget.ScrollView");
            if (v1_2 != null) {
                com.yunke.helper.accessibility.n.z0(v1_2);
                android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.T("发消息");
                if (v0_1 == null) {
                    com.yunke.helper.accessibility.n.N0(v0_1);
                }
            }
            return;
        }
    }

    private String c()
    {
        String v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_LIST);
        if (v0_1 != null) {
            int v1 = 0;
            while (v1 < v0_1.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v2_0 = v0_1.getChild(v1);
                boolean v3_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_PHONE_TEXT);
                String v4 = com.yunke.helper.accessibility.n.g0(v3_1);
                if ((!v3_1) || ((android.text.TextUtils.isEmpty(v4)) || (!"手机".equals(v4)))) {
                    v1++;
                } else {
                    return com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_TEXT));
                }
            }
        }
        return "";
    }

    private String d(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if ((p2 == null) || (p2.getChildCount() <= 0)) {
            return "";
        } else {
            return com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(p2.getChild(0), com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_TEXT));
        }
    }

    private void e()
    {
        org.greenrobot.eventbus.EventBus v1_3;
        com.yunke.common.net.request.WwCustomerInfoBody v0_1 = new com.yunke.common.net.request.WwCustomerInfoBody();
        v0_1.setUserCompany(com.yunke.helper.task.data.b1.a());
        v0_1.setUserNickName(com.yunke.helper.task.data.b1.b());
        if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.d())) || (!"微信".equals(com.yunke.helper.task.data.b1.d()))) {
            v1_3 = "2";
        } else {
            v1_3 = "1";
        }
        v0_1.setFriendAppType(v1_3);
        v0_1.setFriendNickName(com.yunke.helper.task.data.b1.g());
        v0_1.setFriendRemark(com.yunke.helper.task.data.b1.h());
        v0_1.setFriendPhone(com.yunke.helper.task.data.b1.i());
        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.d())) {
            v0_1.setFriendType("1");
        } else {
            v0_1.setFriendType("2");
            if (!"微信".equals(com.yunke.helper.task.data.b1.d())) {
                v0_1.setFriendCompany(com.yunke.helper.task.data.b1.d());
            }
            v0_1.setFriendLabel(com.yunke.helper.task.data.b1.f());
            v0_1.setFriendSource(com.yunke.helper.task.data.b1.j());
            v0_1.setFriendAddTime(com.yunke.helper.task.data.b1.c());
        }
        org.greenrobot.eventbus.EventBus.getDefault().postSticky(v0_1);
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        if (com.yunke.helper.util.i.c(com.yunke.helper.a0.n().p().a())) {
            int v0_0 = 0;
            if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.d())) {
                String v5_19 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_LIST);
                if (v5_19 != null) {
                    StringBuilder v1_4 = 0;
                    while (v1_4 < v5_19.getChildCount()) {
                        String v2_6 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v5_19.getChild(v1_4), com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_PHONE_TEXT));
                        if ((android.text.TextUtils.isEmpty(v2_6)) || (!"手机".equals(v2_6))) {
                            v1_4++;
                        } else {
                            String v5_26 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_NOTE);
                            StringBuilder v1_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_NICKNAME);
                            String v2_10 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_WECHAT_FRIEND_NICKNAME));
                            StringBuilder v1_7 = com.yunke.helper.accessibility.n.g0(v1_6);
                            String v5_28 = com.yunke.helper.accessibility.n.g0(v5_26);
                            if (android.text.TextUtils.isEmpty(v1_7)) {
                                if (android.text.TextUtils.isEmpty(v2_10)) {
                                    if (!android.text.TextUtils.isEmpty(v5_28)) {
                                        com.yunke.helper.task.data.b1.s(v5_28);
                                    }
                                    String v5_30 = this.c();
                                    if (!android.text.TextUtils.isEmpty(v5_30)) {
                                        com.yunke.helper.task.data.b1.u(v5_30);
                                    }
                                } else {
                                    if (v2_10.contains("微信昵称")) {
                                        v2_10 = v2_10.substring(5).trim();
                                    }
                                    com.yunke.helper.task.data.b1.s(v2_10);
                                    if (!android.text.TextUtils.isEmpty(v5_28)) {
                                        com.yunke.helper.task.data.b1.t(v5_28);
                                    }
                                }
                            } else {
                                com.yunke.helper.task.data.b1.s(v1_7);
                                if (!android.text.TextUtils.isEmpty(v5_28)) {
                                    com.yunke.helper.task.data.b1.t(v5_28);
                                }
                            }
                            if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.d())) {
                                String v5_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_PHONE);
                                if (v5_3 != null) {
                                    String v5_5 = com.yunke.helper.accessibility.n.g0(v5_3.getChild(0));
                                    if (!android.text.TextUtils.isEmpty(v5_5)) {
                                        com.yunke.helper.task.data.b1.u(v5_5);
                                    }
                                }
                                String v5_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_LABELS);
                                if (v5_7 != null) {
                                    StringBuilder v1_2 = new StringBuilder();
                                    while (v0_0 < v5_7.getChildCount()) {
                                        String v2_2 = com.yunke.helper.accessibility.n.g0(v5_7.getChild(v0_0));
                                        if (!android.text.TextUtils.isEmpty(v2_2)) {
                                            if (v0_0 == 0) {
                                                v1_2.append(v2_2);
                                            } else {
                                                v1_2.append(",");
                                                v1_2.append(v2_2);
                                            }
                                        }
                                        v0_0++;
                                    }
                                    com.yunke.helper.task.data.b1.r(v1_2.toString());
                                }
                                String v5_12 = this.d(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_ADD_TIME));
                                if (!android.text.TextUtils.isEmpty(v5_12)) {
                                    com.yunke.helper.task.data.b1.o(v5_12);
                                }
                                String v5_15 = this.d(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_SOURCE));
                                if (!android.text.TextUtils.isEmpty(v5_15)) {
                                    com.yunke.helper.task.data.b1.v(v5_15);
                                }
                            }
                            this.e();
                            this.b();
                            com.yunke.helper.task.TaskId.stop();
                            com.yunke.helper.a0.n().p().g("fl_window_wework_contact_label", com.yunke.helper.a0.n().p().a());
                            return;
                        }
                    }
                }
                com.yunke.helper.task.TaskId.stop("请联系管理员补全该内部联系人手机号，补全后再进行打标签。");
                return;
            } else {
                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CUSTOMER_INFO_PHONE) == null) {
                    com.yunke.helper.task.TaskId.stop("请补全客户手机号后再进行客户打标签。");
                    return;
                }
            }
        } else {
            return;
        }
    }
}
