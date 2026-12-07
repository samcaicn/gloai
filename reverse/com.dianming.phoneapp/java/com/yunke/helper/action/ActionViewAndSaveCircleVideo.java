package com.yunke.helper.action;
public class ActionViewAndSaveCircleVideo implements com.yunke.helper.action.Action {
    private long a;

    public ActionViewAndSaveCircleVideo()
    {
        return;
    }

    private void b()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SAVE_SNS_VIDEO_PROGRESS) == null) {
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SAVE_SNS_VIDEO_PROGRESS) == null) {
                if (this.a == 0) {
                    this.a = System.currentTimeMillis();
                }
                if ((System.currentTimeMillis() - this.a) < 1000) {
                    com.yunke.helper.w0.h(500);
                    this.b();
                }
                return;
            } else {
                this.a = 0;
                com.yunke.helper.w0.h(500);
                this.b();
                return;
            }
        } else {
            this.a = 0;
            com.yunke.helper.w0.h(500);
            this.b();
            return;
        }
    }

    private void c()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_BROWSER_VIDEO_PROGRESS) != null) {
            com.yunke.helper.w0.h(500);
            this.c();
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.task.data.y0.T()) {
            com.yunke.helper.task.data.y0.C0();
            this.c();
            if (!com.yunke.helper.util.g.m(com.yunke.helper.a0.n().p().a())) {
                com.yunke.helper.accessibility.n.z1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_LONG_CLICK_RELATIVELAYOUT));
            } else {
                com.yunke.helper.accessibility.n.T0(((float) (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2)), ((float) (com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a()) / 2)), 1500);
            }
            android.view.accessibility.AccessibilityNodeInfo v4_16;
            com.yunke.helper.w0.j();
            com.yunke.helper.w0.j();
            if (!com.yunke.helper.util.g.e(com.yunke.helper.a0.n().p().a())) {
                v4_16 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SELECT_PIC_LIST_VIEW);
            } else {
                android.view.accessibility.AccessibilityNodeInfo v4_18 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SELECT_PIC_LIST_VIEW);
                if (v4_18 == null) {
                    v4_16 = 0;
                } else {
                    v4_16 = v4_18.getParent();
                }
            }
            if (v4_16 != null) {
                com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.S(v4_16, "保存视频"));
                com.yunke.helper.w0.j();
                this.b();
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                com.yunke.helper.accessibility.n.L0();
            }
        }
        return;
    }
}
