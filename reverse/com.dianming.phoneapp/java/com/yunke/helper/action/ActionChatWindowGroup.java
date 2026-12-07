package com.yunke.helper.action;
public class ActionChatWindowGroup implements com.yunke.helper.action.Action {
    private long a;

    public ActionChatWindowGroup()
    {
        return;
    }

    private void b(Boolean p8)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2;
        com.yunke.helper.w0.h(2000);
        com.yunke.helper.accessibility.n.T0((((float) com.blankj.utilcode.util.g1.i()) / 1073741824), (((float) com.blankj.utilcode.util.g1.g()) / 1073741824), 1500);
        com.yunke.helper.w0.h(2000);
        if (!p8.booleanValue()) {
            v0_2 = "保存图片";
        } else {
            v0_2 = "保存视频";
        }
        android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.T(v0_2);
        if (v0_3 == null) {
            com.yunke.helper.task.TaskId.stop("未找到保存图片");
            return;
        } else {
            com.yunke.helper.accessibility.n.N0(v0_3);
            com.yunke.helper.w0.h(1500);
            android.view.accessibility.AccessibilityNodeInfo v0_5 = com.yunke.helper.accessibility.n.T("再次保存");
            if (v0_5 != null) {
                com.yunke.helper.accessibility.n.N0(v0_5);
                com.yunke.helper.w0.h(1500);
            }
            if (p8.booleanValue()) {
                this.c();
            }
            com.yunke.helper.action.LabelSettingMem.A(1);
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }

    private void c()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SAVE_CHAT_VIDEO_PROGRESS) == null) {
            if (this.a == 0) {
                this.a = System.currentTimeMillis();
            }
            if ((System.currentTimeMillis() - this.a) < 1000) {
                com.yunke.helper.w0.h(50);
                this.c();
            }
            return;
        } else {
            this.a = 0;
            com.yunke.helper.w0.h(50);
            this.c();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        com.yunke.helper.w0.h(1000);
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MESSAGE_LIST_ITEM_AVATER) != null) {
            if (com.yunke.helper.action.LabelSettingMem.q()) {
                if ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MESSAGE_LIST_ITEM_AVATER) != null) && (!com.yunke.helper.action.LabelSettingMem.r())) {
                    com.yunke.helper.task.TaskId.dealwithWeixinPictureCache(68);
                    com.yunke.helper.action.LabelSettingMem.B(1);
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.L0();
                }
            } else {
                Boolean v6_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHAT_LIST);
                if ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE) != null) && (v6_6 != null)) {
                    com.yunke.helper.a0.n().p().c0("正在执行请勿操作。");
                    int v0_5 = 0;
                    while (v0_5 < v6_6.getChildCount()) {
                        android.view.accessibility.AccessibilityNodeInfo v1_2 = v6_6.getChild(v0_5);
                        android.view.accessibility.AccessibilityNodeInfo v2_1 = new android.graphics.Rect();
                        v1_2.getBoundsInScreen(v2_1);
                        String v3_0 = com.yunke.helper.task.data.y0.l;
                        if ((v3_0 > null) && ((v2_1.top < v3_0) && (v2_1.bottom > v3_0))) {
                            com.yunke.helper.w0.g();
                            android.view.accessibility.AccessibilityNodeInfo v2_4 = com.yunke.helper.accessibility.n.N(v1_2, com.yunke.helper.util.WechatUI.ID_CHAT_PHOTO);
                            android.view.accessibility.AccessibilityNodeInfo v1_3 = com.yunke.helper.accessibility.n.N(v1_2, com.yunke.helper.util.WechatUI.ID_CHAT_VIDEO);
                            if ((v2_4 == null) || (v1_3 != null)) {
                                if (v1_3 != null) {
                                    com.yunke.helper.accessibility.n.N0(v1_3);
                                    com.yunke.helper.action.LabelSettingMem.z("2");
                                    this.b(Boolean.TRUE);
                                    return;
                                }
                            } else {
                                com.yunke.helper.accessibility.n.N0(v2_4);
                                com.yunke.helper.action.LabelSettingMem.z("1");
                                this.b(Boolean.FALSE);
                                return;
                            }
                        }
                        v0_5++;
                    }
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
            return;
        } else {
            return;
        }
    }
}
