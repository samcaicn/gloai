package com.yunke.helper.action;
public class ActionSelectFromAlbum implements com.yunke.helper.action.Action {

    public ActionSelectFromAlbum()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p4, int p5)
    {
        if ((p4 != null) && (p4.getChildCount() > 0)) {
            int v0_0 = 0;
            while (v0_0 < p5) {
                android.view.accessibility.AccessibilityNodeInfo v1_0 = com.yunke.helper.accessibility.n.N(p4.getChild(v0_0), com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW_ITEM_CHECK_BOX);
                if (v1_0 != null) {
                    com.yunke.helper.accessibility.n.N0(v1_0);
                }
                v0_0++;
            }
        }
        return;
    }

    private void c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if (v0_2 == null) {
            com.yunke.util.j.c("wxz", "---clickSendButton111------112222---");
            v0_2 = com.yunke.helper.accessibility.n.T("发送(");
            if (v0_2 == null) {
                v0_2 = com.yunke.helper.accessibility.n.T("发送");
            }
            if (v0_2 == null) {
                v0_2 = com.yunke.helper.accessibility.n.T("完成(");
            }
            if (v0_2 == null) {
                v0_2 = com.yunke.helper.accessibility.n.T("完成");
            }
            if (v0_2 == null) {
                v0_2 = com.yunke.helper.accessibility.n.T("下一步");
            }
            if (v0_2 == null) {
                v0_2 = com.yunke.helper.accessibility.n.T("下一步(");
            }
        }
        if (v0_2 == null) {
            com.yunke.util.j.c("wxz", "---clickSendButton111------10000000---");
            return;
        } else {
            if (!v0_2.isEnabled()) {
                com.yunke.util.j.c("wxz", "---clickSendButton111------没选图片吗？不能点击---");
                return;
            } else {
                com.yunke.helper.accessibility.n.N0(v0_2);
                return;
            }
        }
    }

    private void d()
    {
        com.yunke.helper.w0.g();
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && (com.yunke.helper.accessibility.n.T("请稍候...") == null)) {
            return;
        } else {
            com.yunke.helper.w0.h(2000);
            this.d();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p5)
    {
        boolean v5_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW);
        if (!com.yunke.helper.task.TaskId.assertTaskId(117)) {
            if (v5_2) {
                android.view.accessibility.AccessibilityNodeInfo v2_1 = com.yunke.helper.accessibility.n.N(v5_2.getChild(0), com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW_ITEM_CHECK_BOX);
                if (v2_1 == null) {
                    v2_1 = com.yunke.helper.accessibility.n.N(v5_2.getChild(1), com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW_ITEM_CHECK_BOX);
                }
                com.yunke.helper.accessibility.n.N0(v2_1);
            }
            this.c();
            com.yunke.helper.task.data.h0.l();
            if (com.yunke.helper.task.TaskId.assertTaskId(24)) {
                com.yunke.helper.task.data.h0.y0(0);
            }
            if (com.yunke.helper.task.TaskId.assertTaskId(48)) {
                com.yunke.helper.task.TaskId.stop();
            }
            return;
        } else {
            this.b(v5_2, com.yunke.helper.task.data.a0.o());
            this.c();
            com.yunke.helper.task.data.a0.C(1);
            return;
        }
    }
}
