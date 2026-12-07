package com.yunke.helper.action;
public class ActionClickPictureWhichNeedTransfer implements com.yunke.helper.action.Action {

    public ActionClickPictureWhichNeedTransfer()
    {
        return;
    }

    private static android.view.accessibility.AccessibilityNodeInfo b(android.view.accessibility.AccessibilityNodeInfo p0, int p1)
    {
        int v0_1 = p0.getChild(p1);
        if (v0_1 == 0) {
            return 0;
        } else {
            return com.yunke.helper.accessibility.n.N(v0_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_NOTE);
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p15)
    {
        com.yunke.util.j.c("wxz", "---进入ActionClickPictureWhichNeedTransfer");
        int v2_2 = 1;
        if ((((!com.yunke.helper.task.TaskId.assertTaskId(42)) && (!com.yunke.helper.task.TaskId.assertTaskId(41))) || ((!com.yunke.helper.task.data.y0.Z()) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.C())))) && ((!com.yunke.helper.task.TaskId.assertTaskId(43)) && (!com.yunke.helper.task.TaskId.assertTaskId(35)))) {
            com.yunke.helper.a0.n().p().c0(0);
            if (com.yunke.helper.task.data.y0.T()) {
                com.yunke.helper.accessibility.n.L0();
                return;
            } else {
                float v0_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
                if (com.yunke.helper.task.TaskId.assertTaskId(118)) {
                    com.yunke.helper.task.TaskId.stop("暂不支持转发此类型");
                    return;
                }
                while ((v0_11 != 0) && (v2_2 < v0_11.getChildCount())) {
                    android.view.accessibility.AccessibilityNodeInfo v1_19 = v0_11.getChild(v2_2);
                    String v5_2 = new android.graphics.Rect();
                    v1_19.getBoundsInScreen(v5_2);
                    boolean v6_3 = com.yunke.helper.task.data.y0.l;
                    if ((v6_3) && ((v5_2.top < v6_3) && (v5_2.bottom > v6_3))) {
                        String v5_5 = com.yunke.helper.accessibility.n.N(v1_19, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_VIDEO);
                        if (com.yunke.helper.task.TaskId.assertTaskId(41)) {
                            boolean v6_6 = com.yunke.helper.accessibility.n.N(v1_19, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_VIDEO_PUBLIC);
                            if (v6_6) {
                                com.yunke.helper.accessibility.n.N0(v6_6.getParent());
                                return;
                            }
                        }
                        if (((v5_5 == null) && (com.yunke.helper.task.TaskId.assertTaskId(42))) || ((v5_5 != null) && (com.yunke.helper.task.TaskId.assertTaskId(41)))) {
                            android.view.accessibility.AccessibilityNodeInfo v1_20 = com.yunke.helper.accessibility.n.N(v1_19, com.yunke.helper.util.WechatUI.ID_FRIEND_DYNAMIC_LINEARLAYOUT);
                            if (v1_20 != null) {
                                android.view.accessibility.AccessibilityNodeInfo v1_21 = com.yunke.helper.accessibility.n.N(v1_20, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO);
                                if (v1_21 != null) {
                                    com.yunke.helper.accessibility.n.N0(v1_21);
                                    return;
                                }
                            }
                        }
                        com.yunke.helper.task.TaskId.stop("暂不支持转发此类型");
                    }
                    v2_2++;
                }
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        } else {
            com.yunke.util.j.c("wxz", "--11111");
            android.view.accessibility.AccessibilityNodeInfo v1_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
            if ((v1_3 != null) && (v1_3.getChildCount() >= 3)) {
                com.yunke.util.j.c("wxz", "--2222");
                boolean v6_0 = com.yunke.helper.action.ActionClickPictureWhichNeedTransfer.b(v1_3, 2);
                if ((!v6_0) || (!v6_0.isVisibleToUser())) {
                    com.yunke.util.j.c("wxz", "--2222---不展示，等待一下---");
                    com.yunke.helper.w0.h(3000);
                    v6_0 = com.yunke.helper.action.ActionClickPictureWhichNeedTransfer.b(v1_3, 2);
                }
                int v7_1 = com.yunke.helper.accessibility.n.g0(v6_0);
                if (android.text.TextUtils.isEmpty(v7_1)) {
                    v6_0 = com.yunke.helper.action.ActionClickPictureWhichNeedTransfer.b(v1_3, 3);
                    v7_1 = com.yunke.helper.accessibility.n.g0(v6_0);
                }
                if (android.text.TextUtils.isEmpty(v7_1)) {
                    v6_0 = com.yunke.helper.action.ActionClickPictureWhichNeedTransfer.b(v1_3, 1);
                    v7_1 = com.yunke.helper.accessibility.n.g0(v6_0);
                }
                com.yunke.util.j.c("wxz", "--33333");
                if (!android.text.TextUtils.isEmpty(v7_1)) {
                    com.yunke.util.j.c("wxz", "--44444");
                    int v7_2 = v7_1.trim();
                    int v8_6 = com.yunke.helper.task.data.y0.o().trim();
                    v7_2.length();
                    v8_6.length();
                    String v9_1 = new StringBuilder();
                    v9_1.append("当前item： ");
                    v9_1.append(v7_2);
                    com.yunke.util.j.c("wxz", v9_1.toString());
                    String v9_4 = new StringBuilder();
                    v9_4.append("WechatShareSnsMem: ");
                    v9_4.append(v8_6);
                    v9_4.append("       message.length:");
                    v9_4.append(v8_6.length());
                    com.yunke.util.j.c("wxz", v9_4.toString());
                    if ((!v8_6.equals(v7_2)) && ((!v7_2.startsWith(v8_6)) && ((!v8_6.contains(v7_2)) && (!v8_6.startsWith(v7_2))))) {
                        int v7_5 = ((int) (com.yunke.helper.util.c.c(v7_2, v8_6) * 4636737291354636288));
                        int v8_8 = new StringBuilder();
                        v8_8.append("当前相似度:");
                        v8_8.append(v7_5);
                        com.yunke.util.j.c("wxz", v8_8.toString());
                        if (v7_5 > 85) {
                            com.yunke.util.j.c("wxz", "-----1111----11111:");
                            com.yunke.helper.w0.h(2000);
                            com.yunke.helper.accessibility.n.d1(v6_0);
                            return;
                        }
                    } else {
                        com.yunke.util.j.c("wxz", "-----1111----00000");
                        com.yunke.helper.w0.h(2000);
                        com.yunke.helper.accessibility.n.N0(v6_0);
                        return;
                    }
                }
                if (((com.yunke.helper.task.TaskId.assertTaskId(42)) || (com.yunke.helper.task.TaskId.assertTaskId(41))) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o()))) {
                    String v15_5 = v1_3.getChild(2);
                    if (com.yunke.helper.accessibility.n.z(v15_5, "拍照分享", 1) != null) {
                        v15_5 = v1_3.getChild(3);
                    }
                    if (v15_5 != null) {
                        float v0_4 = new android.graphics.Rect();
                        v15_5.getBoundsInScreen(v0_4);
                        com.yunke.helper.accessibility.n.S0((((float) v0_4.left) + (((float) v0_4.width()) / 1077936128)), ((float) v0_4.centerY()));
                        return;
                    }
                }
            }
            com.yunke.util.j.c("wxz", "1212121212121212");
            com.yunke.helper.a0.n().p().c0("评论在成功后执行，请勿操作");
            com.yunke.helper.w0.h(5000);
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }
}
