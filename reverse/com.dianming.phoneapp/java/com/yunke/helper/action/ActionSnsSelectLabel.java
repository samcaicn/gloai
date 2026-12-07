package com.yunke.helper.action;
public class ActionSnsSelectLabel implements com.yunke.helper.action.Action {
    private java.util.ArrayList a;

    public ActionSnsSelectLabel()
    {
        this.a = new java.util.ArrayList();
        return;
    }

    private boolean b(String p5, java.util.List p6)
    {
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            boolean v0_4 = ((String) v6_1.next());
            if (com.yunke.helper.task.data.y0.D() != 2) {
                if (v0_4.equals(p5)) {
                    return 1;
                }
            } else {
                if (p5.contains(v0_4)) {
                    return 1;
                }
            }
        }
        return 0;
    }

    private void c(java.util.List p7, String p8, int p9)
    {
        long v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALL_LABLE);
        if (v0_2 != 0) {
            int v1_0 = 0;
            while (v1_0 < v0_2.getChildCount()) {
                boolean v2_0 = v0_2.getChild(v1_0);
                String v4_2 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_SON_LABLE));
                if (!android.text.TextUtils.isEmpty(v4_2)) {
                    if ((this.b(v4_2, p7)) && (!this.a.contains(v4_2))) {
                        com.yunke.helper.w0.g();
                        this.a.add(v4_2);
                        com.yunke.helper.accessibility.n.N0(v2_0);
                        com.yunke.helper.w0.i();
                    }
                    if (v1_0 == (v0_2.getChildCount() - 1)) {
                        if (!v4_2.equals(p8)) {
                            p8 = v4_2;
                        } else {
                            p9++;
                        }
                    }
                }
                v1_0++;
            }
            if (p9 < 2) {
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.helper.w0.h(1300);
                this.c(p7, p8, p9);
            } else {
                if (this.a.size() <= 0) {
                    com.yunke.helper.accessibility.n.L0();
                } else {
                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON));
                }
                if (com.yunke.helper.task.TaskId.assertTaskId(40)) {
                    this.a.clear();
                }
                com.yunke.helper.task.data.y0.N0(1);
                com.yunke.helper.task.data.y0.R0(Boolean.TRUE);
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.helper.w0.i();
        this.c(com.yunke.helper.task.data.y0.x(), "", 0);
        return;
    }
}
