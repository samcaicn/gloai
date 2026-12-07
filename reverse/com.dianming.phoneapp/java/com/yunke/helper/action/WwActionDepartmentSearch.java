package com.yunke.helper.action;
public class WwActionDepartmentSearch implements com.yunke.helper.action.Action {

    public WwActionDepartmentSearch()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        if (com.yunke.helper.util.i.c(com.yunke.helper.a0.n().p().a())) {
            com.yunke.helper.w0.g();
            String v8_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            if (v8_2 != null) {
                com.yunke.helper.accessibility.n.C1(v8_2, com.yunke.helper.task.data.b1.e());
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                String v8_4 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
                if (v8_4 != null) {
                    v8_4.getChildCount();
                    int v1 = 0;
                    while (v1 < v8_4.getChildCount()) {
                        android.view.accessibility.AccessibilityNodeInfo v2_1 = v8_4.getChild(v1);
                        if (v2_1 != null) {
                            boolean v3_3 = com.yunke.helper.accessibility.n.N(v2_1, com.yunke.helper.util.WeworkUI.ID_SEARCH_COMPANY_VIEW_GROUP);
                            if (v3_3) {
                                if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b1.d())) {
                                    boolean v3_4 = v3_3.getChild(0);
                                    String v4_2 = com.yunke.helper.accessibility.n.g0(v3_4);
                                    if ((v3_4) && (!android.text.TextUtils.isEmpty(v4_2))) {
                                        boolean v3_7 = com.yunke.helper.task.data.b1.e().substring(0, (com.yunke.helper.task.data.b1.e().length() - 2));
                                        if (!v4_2.equals(com.yunke.helper.task.data.b1.e())) {
                                            if (v4_2.startsWith(v3_7)) {
                                                com.yunke.helper.accessibility.n.N0(v2_1);
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.accessibility.n.N0(v2_1);
                                            return;
                                        }
                                    }
                                } else {
                                    if (v3_3.getChildCount() >= 2) {
                                        String v4_4 = v3_3.getChild(0);
                                        boolean v3_9 = v3_3.getChild(1);
                                        boolean v5_4 = com.yunke.helper.accessibility.n.g0(v4_4);
                                        String v6_0 = com.yunke.helper.accessibility.n.g0(v3_9);
                                        if ((v4_4 != null) && ((android.text.TextUtils.equals(com.yunke.helper.task.data.b1.e(), v5_4)) && ((v3_9) && (!android.text.TextUtils.isEmpty(v6_0))))) {
                                            if (v6_0.contains("＠")) {
                                                v6_0 = v6_0.replace("＠", "");
                                            }
                                            if (v6_0.equals(com.yunke.helper.task.data.b1.d())) {
                                                com.yunke.helper.accessibility.n.N0(v2_1);
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        v1++;
                    }
                    com.yunke.helper.task.TaskId.stop("暂未获取到好友");
                }
            }
        }
        return;
    }
}
