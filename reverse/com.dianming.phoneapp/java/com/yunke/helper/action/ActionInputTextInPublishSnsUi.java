package com.yunke.helper.action;
public class ActionInputTextInPublishSnsUi implements com.yunke.helper.action.Action {

    public ActionInputTextInPublishSnsUi()
    {
        return;
    }

    private void b()
    {
        String v0_10 = com.yunke.helper.accessibility.n.G(com.yunke.helper.accessibility.n.d0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUBLISH_EDITTEXT), "android.widget.ScrollView"), "android.widget.GridView");
        if (v0_10 != null) {
            int v2 = 1;
            if (v0_10.getChildCount() > 1) {
                com.yunke.helper.accessibility.n.N0(v0_10.getChild(1));
                com.yunke.helper.w0.j();
                String v0_4 = com.yunke.helper.accessibility.n.T("从相册选择");
                if (v0_4 == null) {
                    v0_4 = com.yunke.helper.accessibility.n.T("从手机相册选择");
                }
                String v1_2 = new StringBuilder();
                v1_2.append("---nodeInfosByText--");
                if (v0_4 == null) {
                    v2 = 0;
                }
                v1_2.append(v2);
                com.yunke.util.j.d(v1_2.toString());
                if (v0_4 != null) {
                    com.yunke.helper.accessibility.n.N0(v0_4);
                    com.yunke.helper.w0.j();
                    com.yunke.helper.w0.i();
                    if (com.yunke.helper.accessibility.n.T("拍照，记录生活") != null) {
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                    }
                }
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(120)) {
            boolean v3_7 = com.yunke.helper.accessibility.n.N(com.yunke.helper.accessibility.n.I("android.widget.EditText"), com.yunke.helper.util.WechatUI.ID_PUBLISH_EDITTEXT);
            boolean v0_0 = com.yunke.helper.task.data.h0.Z();
            if ((v0_0) && (!android.text.TextUtils.isEmpty(v0_0))) {
                com.yunke.helper.accessibility.n.C1(v3_7, v0_0);
                com.yunke.helper.w0.g();
            }
            if (!com.yunke.helper.task.data.y0.c0()) {
                this.b();
                return;
            } else {
                com.yunke.helper.task.TaskId.onlyStopTask();
                return;
            }
        } else {
            boolean v3_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
            if ((v3_4) && ("发表".equals(com.yunke.helper.accessibility.n.g0(v3_4)))) {
                if (com.yunke.helper.task.data.y0.L()) {
                    com.yunke.helper.accessibility.n.N0(v3_4);
                }
                com.yunke.helper.task.TaskId.stop();
            }
            return;
        }
    }
}
