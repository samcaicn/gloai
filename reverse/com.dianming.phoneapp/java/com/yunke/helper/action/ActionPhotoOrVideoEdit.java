package com.yunke.helper.action;
public class ActionPhotoOrVideoEdit implements com.yunke.helper.action.Action {

    public ActionPhotoOrVideoEdit()
    {
        return;
    }

    private void b()
    {
        long v0_1 = com.yunke.helper.accessibility.n.T("正在处理...");
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && (v0_1 == 0)) {
            return;
        } else {
            com.yunke.helper.w0.h(2000);
            this.b();
            return;
        }
    }

    private void c()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_LONG_CLICK_COMPLETE) == null) {
            com.yunke.helper.w0.j();
            this.c();
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        com.yunke.helper.action.H v5_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUSH_VIDEO_MORE_BTN);
        int v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CUT_LONG_VIDEO);
        android.view.accessibility.AccessibilityEvent v1_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_LONG_CLICK_COMPLETE);
        if ((v5_3 == null) && ((v0_6 == 0) && (v1_3 == null))) {
            return;
        } else {
            com.yunke.helper.w0.g();
            if (v0_6 != 0) {
                com.yunke.helper.a0.n().p().c0("请截取视频");
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                this.c();
                com.yunke.helper.a0.n().p().c0(0);
                com.yunke.helper.w0.h(1000);
            }
            if ((v1_3 != null) && (v1_3.isEnabled())) {
                com.yunke.helper.accessibility.n.N0(v1_3);
                if (!com.yunke.helper.task.TaskId.assertTaskId(68)) {
                    this.b();
                    com.yunke.helper.w0.j();
                    com.yunke.helper.action.H.getInstance().excuteServiceMethods(com.yunke.helper.task.TaskId.get().mCurrentId, com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent("com.tencent.mm.plugin.sns.ui.SnsUploadUI"));
                } else {
                    com.yunke.helper.w0.j();
                    com.yunke.helper.task.data.n.e();
                    com.yunke.helper.task.TaskId.stop(68);
                    return;
                }
            }
            return;
        }
    }
}
