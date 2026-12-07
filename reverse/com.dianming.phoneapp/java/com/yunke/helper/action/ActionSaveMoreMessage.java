package com.yunke.helper.action;
public class ActionSaveMoreMessage implements com.yunke.helper.action.Action {

    public ActionSaveMoreMessage()
    {
        return;
    }

    private void b()
    {
        com.yunke.common.net.d.with().U(new com.yunke.common.net.request.MyCardMessageBody(com.yunke.helper.task.data.x0.i(), com.yunke.helper.task.data.x0.e(), com.yunke.helper.task.data.x0.g(), com.yunke.helper.task.data.x0.h())).enqueue(new com.yunke.helper.action.ActionSaveMoreMessage$1(this));
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p7)
    {
        String v7_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        int v0_1 = 0;
        while ((v7_2 != null) && (v0_1 < v7_2.getChildCount())) {
            boolean v2_0 = v7_2.getChild(v0_1);
            if (!com.yunke.helper.task.TaskId.assertTaskId(77)) {
                if (com.yunke.helper.accessibility.n.S(v2_0, "个性签名") != null) {
                    com.yunke.helper.task.data.x0.m("message", com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_ADDRESS_TEXT)));
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.L0();
                    break;
                }
            } else {
                String v3_3 = com.yunke.helper.accessibility.n.S(v2_0, "地区");
                android.view.accessibility.AccessibilityNodeInfo v4_1 = com.yunke.helper.accessibility.n.S(v2_0, "个性签名");
                if (v3_3 != null) {
                    String v3_5 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_ADDRESS_TEXT);
                    String v5 = com.yunke.helper.accessibility.n.g0(v3_5);
                    if ((v3_5 != null) && (!android.text.TextUtils.isEmpty(v5))) {
                        com.yunke.helper.task.data.x0.q(v5);
                    }
                }
                if (v4_1 != null) {
                    boolean v2_1 = com.yunke.helper.accessibility.n.N(v2_0, com.yunke.helper.util.WechatUI.ID_ADDRESS_TEXT);
                    String v3_8 = com.yunke.helper.accessibility.n.g0(v2_1);
                    if ((v2_1) && (!android.text.TextUtils.isEmpty(v3_8))) {
                        com.yunke.helper.task.data.x0.r(v3_8);
                        break;
                    }
                }
            }
            v0_1++;
        }
        if (com.yunke.helper.task.TaskId.assertTaskId(77)) {
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.g();
            com.yunke.helper.task.TaskId.stop(77);
            this.b();
        }
        return;
    }
}
