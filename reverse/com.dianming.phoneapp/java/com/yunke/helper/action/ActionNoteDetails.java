package com.yunke.helper.action;
public class ActionNoteDetails implements com.yunke.helper.action.Action {

    public ActionNoteDetails()
    {
        return;
    }

    private void b(com.yunke.rpa.uni.UiObject p5)
    {
        com.yunke.util.j.c("wxz", "异兜底方案---11111");
        com.yunke.rpa.uni.UiObject v5_9 = p5.l();
        com.yunke.helper.accessibility.n.S0((((float) com.blankj.utilcode.util.g1.i()) - (((float) v5_9.width()) / 1073741824)), ((float) v5_9.centerY()));
        com.yunke.util.j.c("wxz", "异兜底方案---22222");
        com.yunke.helper.w0.h(2000);
        com.yunke.rpa.uni.UiObject v5_8 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("分享到朋友圈").w0(1).P(-1);
        if (v5_8 != null) {
            com.yunke.util.j.c("wxz", "click--分享到朋友圈");
            com.yunke.helper.accessibility.n.Y0(v5_8);
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.helper.w0.i();
        if (!com.yunke.helper.task.TaskId.assertTaskId(118)) {
            com.yunke.helper.w0.h(1000);
            if (!com.yunke.helper.task.data.y0.Y()) {
                android.view.accessibility.AccessibilityNodeInfo v8_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
                if ((v8_3 == null) || (!"笔记详情".equals(com.yunke.helper.accessibility.n.g0(v8_3)))) {
                    com.yunke.util.j.c("wxz", "异常进入，准备兜底方案)");
                    android.view.accessibility.AccessibilityNodeInfo v8_11 = com.yunke.rpa.api.By.a.q("android.view.View").v("笔记").P(-1);
                    if (v8_11 != null) {
                        this.b(v8_11);
                    }
                } else {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                    com.yunke.helper.w0.i();
                    android.view.accessibility.AccessibilityNodeInfo v8_13 = com.yunke.helper.accessibility.n.T("分享到朋友圈");
                    if (v8_13 != null) {
                        com.yunke.util.j.c("wxz", "click--分享到朋友圈");
                        com.yunke.helper.accessibility.n.N0(v8_13);
                        return;
                    }
                }
            } else {
                com.yunke.util.j.c("wxz", "click--AccessibilityHelper.performBack()");
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            android.view.accessibility.AccessibilityNodeInfo v8_18 = com.yunke.rpa.api.By.a.q("android.view.View").v("笔记").P(-1);
            if (v8_18 == null) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                com.yunke.helper.w0.i();
                android.view.accessibility.AccessibilityNodeInfo v8_20 = com.yunke.helper.accessibility.n.T("分享到朋友圈");
                if (v8_20 != null) {
                    com.yunke.helper.accessibility.n.N0(v8_20);
                    return;
                }
            } else {
                this.b(v8_18);
                return;
            }
        }
        return;
    }
}
