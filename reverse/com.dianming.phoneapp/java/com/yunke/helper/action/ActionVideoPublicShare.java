package com.yunke.helper.action;
public class ActionVideoPublicShare implements com.yunke.helper.action.Action {

    public ActionVideoPublicShare()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        if (!com.yunke.helper.task.TaskId.assertTaskId(41)) {
            if ((!com.yunke.helper.task.TaskId.assertTaskId(40)) || (!com.yunke.helper.task.data.y0.Q())) {
                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC_PARENT) == null) {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.w0.j();
                    com.yunke.helper.w0.j();
                    com.yunke.helper.w0.j();
                }
                boolean v5_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC_PARENT);
                if (!v5_6) {
                    com.yunke.helper.task.TaskId.stop();
                    return;
                } else {
                    boolean v5_7 = v5_6.getChild(0);
                    if (v5_7) {
                        boolean v5_8 = com.yunke.helper.accessibility.n.N(v5_7, com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC_SHARE);
                        if (v5_8) {
                            com.yunke.helper.accessibility.n.N0(v5_8);
                            com.yunke.helper.w0.j();
                            com.yunke.helper.w0.j();
                            boolean v5_9 = com.yunke.helper.accessibility.n.T("分享到朋友圈");
                            if (v5_9) {
                                com.yunke.helper.accessibility.n.N0(v5_9);
                                if (com.yunke.helper.task.TaskId.assertTaskId(40)) {
                                    com.yunke.helper.task.data.y0.C0();
                                    com.yunke.helper.task.data.y0.z0(1);
                                }
                            }
                        }
                    }
                }
            } else {
                com.yunke.helper.w0.j();
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            com.yunke.helper.w0.i();
            com.yunke.helper.w0.i();
            com.yunke.helper.w0.i();
            boolean v5_12 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC_SHARE);
            if (!v5_12) {
                com.yunke.helper.w0.i();
                com.yunke.helper.w0.i();
                com.yunke.helper.w0.i();
                v5_12 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC_SHARE);
            }
            if (!v5_12) {
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.helper.accessibility.n.N0(v5_12);
                com.yunke.helper.w0.j();
                boolean v5_14 = com.yunke.helper.accessibility.n.T("分享到朋友圈");
                if (v5_14) {
                    com.yunke.helper.accessibility.n.N0(v5_14);
                    if (com.yunke.helper.task.TaskId.assertTaskId(40)) {
                        com.yunke.helper.task.data.y0.C0();
                        com.yunke.helper.task.data.y0.z0(1);
                        return;
                    }
                }
            }
        }
        return;
    }
}
