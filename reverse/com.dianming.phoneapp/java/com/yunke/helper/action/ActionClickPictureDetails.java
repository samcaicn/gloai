package com.yunke.helper.action;
public class ActionClickPictureDetails implements com.yunke.helper.action.Action {

    public ActionClickPictureDetails()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p15)
    {
        com.yunke.util.j.d("---ActionClickPictureDetails---");
        if (com.yunke.helper.task.data.y0.T()) {
            com.yunke.util.j.d("---ActionClickPictureDetails---222");
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            com.yunke.util.j.d("---ActionClickPictureDetails---111");
            String v15_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_TIME);
            android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_TEXT);
            if (!com.yunke.helper.task.data.y0.P()) {
                com.yunke.util.j.d("---ActionClickPictureDetails---18 18 18 ");
                if ((v15_11 != null) && ((com.yunke.helper.task.data.y0.u().longValue() > 0) && (com.yunke.helper.task.data.y0.l().longValue() > 0))) {
                    String v15_48 = com.yunke.helper.accessibility.n.g0(v15_11);
                    v15_48.length();
                    if (v15_48.length() > 10) {
                        com.yunke.util.j.d("---ActionClickPictureDetails---19 19 19 ");
                        long v1_24 = v15_48.substring(0, v15_48.indexOf("年"));
                        long v3_14 = v15_48.substring((v15_48.indexOf("年") + 1), v15_48.indexOf("月"));
                        String v15_50 = v15_48.substring((v15_48.indexOf("月") + 1), v15_48.indexOf("日"));
                        if (v3_14.length() == 1) {
                            StringBuilder v2_15 = new StringBuilder();
                            v2_15.append("0");
                            v2_15.append(v3_14);
                            v3_14 = v2_15.toString();
                        }
                        if (v15_50.length() == 1) {
                            StringBuilder v2_18 = new StringBuilder();
                            v2_18.append("0");
                            v2_18.append(v15_50);
                            v15_50 = v2_18.toString();
                        }
                        com.yunke.util.j.d("---ActionClickPictureDetails---20 20 20 ");
                        StringBuilder v2_21 = new StringBuilder();
                        v2_21.append(v1_24);
                        v2_21.append(v3_14);
                        v2_21.append(v15_50);
                        long v1_0 = com.yunke.helper.task.data.y0.S0(v2_21.toString()).getTime();
                        if ((v1_0 < com.yunke.helper.task.data.y0.u().longValue()) || (v1_0 > com.yunke.helper.task.data.y0.l().longValue())) {
                            com.yunke.util.j.d("---ActionClickPictureDetails---21 21 21 ");
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        }
                    }
                }
            } else {
                com.yunke.util.j.d("---ActionClickPictureDetails---333");
                com.yunke.helper.w0.g();
                if (v15_11 != null) {
                    long v11_1;
                    com.yunke.util.j.d("---ActionClickPictureDetails---444");
                    long v1_5 = com.yunke.helper.accessibility.n.g0(v15_11);
                    long v11_0 = com.yunke.helper.accessibility.n.g0(v0_1);
                    if (android.text.TextUtils.isEmpty(v11_0)) {
                        v11_1 = v1_5;
                    } else {
                        long v12_2 = new StringBuilder();
                        v12_2.append(v1_5);
                        v12_2.append(v11_0);
                        v11_1 = v12_2.toString();
                    }
                    com.yunke.util.j.d("---ActionClickPictureDetails---555");
                    if (com.yunke.helper.task.data.y0.T0(v11_1)) {
                        com.yunke.util.j.d("---ActionClickPictureDetails---17 17 17 ");
                        com.yunke.helper.task.data.y0.y0(0);
                        com.yunke.helper.w0.g();
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    } else {
                        com.yunke.util.j.d("---ActionClickPictureDetails---666");
                        if ((com.yunke.helper.task.data.y0.u().longValue() > 0) && (com.yunke.helper.task.data.y0.l().longValue() > 0)) {
                            com.yunke.util.j.d("---ActionClickPictureDetails---777");
                            String v15_13 = com.yunke.helper.accessibility.n.g0(v15_11);
                            v15_13.length();
                            if (v15_13.length() <= 10) {
                                long v1_9;
                                com.yunke.util.j.d("---ActionClickPictureDetails---11 11 11 ");
                                String v15_15 = java.util.Calendar.getInstance();
                                if (!v1_5.contains("昨天")) {
                                    v1_9 = com.yunke.common.utils.e.c(v15_15.getTimeInMillis());
                                } else {
                                    v1_9 = com.yunke.common.utils.e.c((v15_15.getTimeInMillis() - 86400000));
                                }
                                com.yunke.util.j.d("---ActionClickPictureDetails---12 12 12 ");
                                com.yunke.helper.task.data.y0.u();
                                com.yunke.common.utils.e.N(com.yunke.helper.task.data.y0.u().longValue(), "yyyy-MM-dd HH:mm");
                                com.yunke.helper.task.data.y0.l();
                                com.yunke.common.utils.e.N(v1_9, "yyyy-MM-dd HH:mm");
                                com.yunke.util.j.d("---ActionClickPictureDetails---13 13 13 ");
                                if ((v1_9 >= com.yunke.helper.task.data.y0.u().longValue()) && (v1_9 <= com.yunke.helper.task.data.y0.l().longValue())) {
                                    com.yunke.util.j.d("---ActionClickPictureDetails---15 15 15 ");
                                } else {
                                    com.yunke.util.j.d("---ActionClickPictureDetails---14 14 14 ");
                                    com.yunke.helper.task.data.y0.y0(0);
                                    com.yunke.helper.w0.g();
                                    com.yunke.helper.accessibility.n.L0();
                                    return;
                                }
                            } else {
                                com.yunke.util.j.d("---ActionClickPictureDetails---888");
                                long v1_14 = v15_13.substring(0, v15_13.indexOf("年"));
                                long v3_9 = v15_13.substring((v15_13.indexOf("年") + 1), v15_13.indexOf("月"));
                                String v15_26 = v15_13.substring((v15_13.indexOf("月") + 1), v15_13.indexOf("日"));
                                if (v3_9.length() == 1) {
                                    StringBuilder v2_6 = new StringBuilder();
                                    v2_6.append("0");
                                    v2_6.append(v3_9);
                                    v3_9 = v2_6.toString();
                                }
                                if (v15_26.length() == 1) {
                                    StringBuilder v2_9 = new StringBuilder();
                                    v2_9.append("0");
                                    v2_9.append(v15_26);
                                    v15_26 = v2_9.toString();
                                }
                                StringBuilder v2_11 = new StringBuilder();
                                v2_11.append(v1_14);
                                v2_11.append(v3_9);
                                v2_11.append(v15_26);
                                long v1_15 = com.yunke.helper.task.data.y0.S0(v2_11.toString()).getTime();
                                if ((v1_15 >= com.yunke.helper.task.data.y0.u().longValue()) && (v1_15 <= com.yunke.helper.task.data.y0.l().longValue())) {
                                    com.yunke.util.j.d("---ActionClickPictureDetails---101010");
                                } else {
                                    com.yunke.util.j.d("---ActionClickPictureDetails---999");
                                    com.yunke.helper.task.data.y0.y0(0);
                                    com.yunke.helper.w0.g();
                                    com.yunke.helper.accessibility.n.L0();
                                    return;
                                }
                            }
                        }
                        com.yunke.helper.task.data.y0.e(v11_1);
                        com.yunke.helper.task.data.y0.x0(0);
                        com.yunke.util.j.d("---ActionClickPictureDetails---16 16 16 ");
                    }
                }
            }
            com.yunke.util.j.d("---ActionClickPictureDetails---22 22 22 ");
            if (v0_1 != null) {
                com.yunke.helper.task.data.y0.s0(com.yunke.helper.accessibility.n.g0(v0_1));
            }
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_MORE_PHOTO) != null) {
                com.yunke.util.j.d("---ActionClickPictureDetails---23 23 23 ");
                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_HEART) == null) {
                    com.yunke.util.j.d("---ActionClickPictureDetails---24 24 24 ");
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.task.TaskId.stop(40);
                }
            }
            com.yunke.util.j.d("---ActionClickPictureDetails---25 25 25");
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_HEART);
            return;
        }
    }
}
