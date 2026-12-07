package com.yunke.helper.action;
public class ActionClickPictureFromClone implements com.yunke.helper.action.Action {

    public ActionClickPictureFromClone()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p23, boolean p24, com.yunke.util.h p25)
    {
        android.view.accessibility.AccessibilityNodeInfo v1_0 = p23;
        com.yunke.helper.w0.i();
        if (p23 == null) {
            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  朋友圈List= null  clickSns");
            return;
        } else {
            p25.b = "";
            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  朋友圈List存在clickSns");
            com.yunke.helper.task.data.y0.r();
            int v5_0 = 0;
            String v4_2 = Math.max(com.yunke.helper.task.data.y0.r(), 0);
            while (v4_2 < v1_0.getChildCount()) {
                int v20_0;
                int v19_0;
                String v6_0 = v1_0.getChild(v4_2);
                android.view.accessibility.AccessibilityNodeInfo v9_1 = com.yunke.helper.accessibility.n.N(v6_0, com.yunke.helper.util.WechatUI.ID_FRIEND_DYNAMIC_LINEARLAYOUT);
                if (v9_1 == null) {
                    v20_0 = v4_2;
                    v19_0 = v5_0;
                } else {
                    p25.b = com.yunke.util.h.b(v9_1);
                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------1111111");
                    if ((com.yunke.helper.task.data.y0.l().longValue() > 0) && (com.yunke.helper.task.data.y0.u().longValue() > 0)) {
                        com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------需要时间判断2222222");
                        String v6_1 = com.yunke.helper.accessibility.n.N(v6_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_YEAR_TEXT);
                        if (v6_1 == null) {
                            if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.H())) {
                                com.yunke.helper.task.data.y0.Q0(String.valueOf(java.util.Calendar.getInstance().get(1)));
                            }
                        } else {
                            String v6_8 = com.yunke.helper.accessibility.n.g0(v6_1);
                            com.yunke.helper.task.data.y0.Q0(v6_8.substring(v5_0, (v6_8.length() - 1)));
                        }
                    }
                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------3333333");
                    String v6_12 = com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DAY_TEXT);
                    int v10_14 = com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_MONTH_TEXT);
                    long v12_3 = com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                    android.view.accessibility.AccessibilityNodeInfo v13_1 = com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_VIDEO);
                    android.view.accessibility.AccessibilityNodeInfo v14_1 = com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_VIDEO_PUBLIC);
                    android.view.accessibility.AccessibilityNodeInfo v15_1 = com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO);
                    String v7_2 = com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_NOTE);
                    android.view.accessibility.AccessibilityNodeInfo v8_1 = com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK);
                    String v11_1 = com.yunke.helper.accessibility.n.g0(v6_12);
                    int v5_1 = com.yunke.helper.accessibility.n.g0(v10_14);
                    com.yunke.helper.accessibility.n.g0(v12_3);
                    com.yunke.helper.accessibility.n.g0(v7_2);
                    if ((com.yunke.helper.task.data.y0.l().longValue() <= 0) || (com.yunke.helper.task.data.y0.u().longValue() <= 0)) {
                        v20_0 = v4_2;
                        String v4_51 = com.yunke.helper.accessibility.n.g0(v12_3);
                        if ((v12_3 == 0) || (android.text.TextUtils.isEmpty(v4_51))) {
                            String v4_52 = com.yunke.helper.accessibility.n.g0(v8_1);
                            if (!android.text.TextUtils.isEmpty(v4_52)) {
                                int v5_21 = new StringBuilder();
                                v5_21.append("ActionClickPictureFromClone:  ------小程序字体详细筛选 77777");
                                v5_21.append(v4_52);
                                com.yunke.util.j.c("wxz", v5_21.toString());
                                if (!this.c(v4_52)) {
                                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------小程序字体详细筛选 77777 没有点击过");
                                } else {
                                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------小程序字体详细筛选 77777 点击过下一个");
                                    v19_0 = 0;
                                    v4_2 = (v20_0 + 1);
                                    v1_0 = p23;
                                    v5_0 = v19_0;
                                }
                            }
                        } else {
                            int v5_24 = new StringBuilder();
                            v5_24.append("ActionClickPictureFromClone:  ------备注详细筛选 77777");
                            v5_24.append(v4_51);
                            com.yunke.util.j.c("wxz", v5_24.toString());
                            if (!this.c(v4_51)) {
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------备注详细筛选 77777 没有点击过");
                            } else {
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------备注详细筛选 77777 点击过下一个");
                            }
                        }
                        String v4_57 = com.yunke.helper.accessibility.n.g0(v7_2);
                        if (!android.text.TextUtils.isEmpty(v4_57)) {
                            int v5_28 = new StringBuilder();
                            v5_28.append("ActionClickPictureFromClone:  ------nodeNote详细筛选 77777");
                            v5_28.append(v4_57);
                            com.yunke.util.j.c("wxz", v5_28.toString());
                            if (!this.c(v4_57)) {
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------nodeNote详细筛选 77777 没有点击过");
                            } else {
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------nodeNote详细筛选 77777 点击过下一个");
                            }
                        }
                        if (v8_1 != null) {
                            if ((!"2".equals(com.yunke.helper.task.data.y0.G())) && (!"5".equals(com.yunke.helper.task.data.y0.G()))) {
                                if (("3".equals(com.yunke.helper.task.data.y0.G())) && (v14_1 == null)) {
                                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------如果小程序存在，视频号不存在那么就跳过 8888888");
                                }
                            }
                        }
                        if (((v7_2 == null) && ((v15_1 != null) || (v13_1 != null))) && (v8_1 == null)) {
                            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------纯图片或者视频,没有文字备注---------9999999");
                            com.yunke.helper.task.data.y0.y0(1);
                        }
                        com.yunke.helper.task.data.y0.x0((v20_0 + 1));
                        com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------走到这里说明 时间满足，没有点击过  可以判断类型了--------1010101001");
                        if ((!"0".equals(com.yunke.helper.task.data.y0.G())) && (!"1".equals(com.yunke.helper.task.data.y0.G()))) {
                            if (!"2".equals(com.yunke.helper.task.data.y0.G())) {
                                if (!"3".equals(com.yunke.helper.task.data.y0.G())) {
                                    if (!"4".equals(com.yunke.helper.task.data.y0.G())) {
                                        if ("5".equals(com.yunke.helper.task.data.y0.G())) {
                                            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------文本--------1010101001");
                                            if (v12_3 != 0) {
                                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------文本点击--------1010101001");
                                                com.yunke.helper.task.data.y0.v0(1);
                                                com.yunke.helper.accessibility.n.N0(v12_3.getParent());
                                                return;
                                            }
                                        }
                                    } else {
                                        if (v8_1 != null) {
                                            com.yunke.helper.task.data.y0.I0(1);
                                            com.yunke.helper.accessibility.n.N0(v8_1.getParent());
                                            return;
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------视频--------1010101001");
                                    if (v13_1 == null) {
                                        if (v14_1 != null) {
                                            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------nodeVideoPublic--------1010101001");
                                            com.yunke.helper.accessibility.n.N0(v14_1.getParent());
                                            return;
                                        }
                                    } else {
                                        com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------视频点击--------1010101001");
                                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO));
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------图片--------1010101001");
                                if ((v15_1 != null) && (v13_1 == null)) {
                                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------图片点击--------1010101001");
                                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO));
                                    return;
                                }
                            }
                        } else {
                            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------全部--------1010101001");
                            if (v14_1 == null) {
                                if ((v12_3 == 0) || (v8_1 != null)) {
                                    int v5_31;
                                    if (v8_1 == null) {
                                        v5_31 = 0;
                                    } else {
                                        v5_31 = 1;
                                    }
                                    com.yunke.helper.task.data.y0.I0(v5_31);
                                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------全部好友朋友圈 视频或者链接--------1010101001");
                                    if (v8_1 == null) {
                                        com.yunke.helper.w0.h(100);
                                        com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.N(v9_1, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_PIC_OR_VIDEO));
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v8_1.getParent());
                                    }
                                    return;
                                } else {
                                    if (!"0".equals(com.yunke.helper.task.data.y0.G())) {
                                        com.yunke.helper.task.data.y0.I0(0);
                                        com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------全部nodeText.getParent()--------1010101001");
                                        com.yunke.helper.accessibility.n.N0(v12_3.getParent());
                                        com.yunke.helper.task.data.y0.v0(1);
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.helper.task.data.y0.I0(1);
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------全部nodeVideoPublic.getParent()--------1010101001");
                                com.yunke.helper.accessibility.n.N0(v14_1.getParent());
                                return;
                            }
                        }
                    } else {
                        v20_0 = v4_2;
                        com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------初次筛选本次日期,选择过直接下一个  不墨迹");
                        if ((!android.text.TextUtils.isEmpty(v11_1)) && (!android.text.TextUtils.isEmpty(v5_1))) {
                            String v4_7 = new StringBuilder();
                            v4_7.append(v5_1);
                            v4_7.append(v11_1);
                            if (com.yunke.helper.task.data.y0.T0(v4_7.toString())) {
                            }
                        }
                        if (v6_12 != null) {
                            String v4_11 = new java.text.SimpleDateFormat("yyyyMMdd");
                            if (!"今天".equals(v11_1)) {
                                if (!"昨天".equals(v11_1)) {
                                    com.yunke.helper.task.data.y0.H0(v11_1);
                                    if ((v10_14 != 0) && (!android.text.TextUtils.isEmpty(v5_1))) {
                                        if (v5_1.length() >= 3) {
                                            com.yunke.helper.task.data.y0.J0(v5_1.substring(0, (v5_1.length() - 1)));
                                        } else {
                                            String v4_20 = new StringBuilder();
                                            v4_20.append("0");
                                            v4_20.append(v5_1.substring(0, (v5_1.length() - 1)));
                                            com.yunke.helper.task.data.y0.J0(v4_20.toString());
                                        }
                                        String v4_24 = new StringBuilder();
                                        v4_24.append(v5_1);
                                        v4_24.append(v11_1);
                                        com.yunke.helper.task.data.y0.e(v4_24.toString());
                                    }
                                } else {
                                    int v5_7;
                                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------昨天444444");
                                    String v4_27 = java.util.Calendar.getInstance();
                                    v4_27.set(11, -24);
                                    int v5_5 = (v4_27.get(2) + 1);
                                    String v4_29 = v4_27.get(5);
                                    if (v5_5 < 10) {
                                        int v10_20 = new StringBuilder();
                                        v10_20.append("0");
                                        v10_20.append(v5_5);
                                        v5_7 = v10_20.toString();
                                    } else {
                                        v5_7 = String.valueOf(v5_5);
                                    }
                                    String v4_30;
                                    com.yunke.helper.task.data.y0.J0(v5_7);
                                    if (v4_29 < 10) {
                                        int v5_9 = new StringBuilder();
                                        v5_9.append("0");
                                        v5_9.append(v4_29);
                                        v4_30 = v5_9.toString();
                                    } else {
                                        v4_30 = String.valueOf(v4_29);
                                    }
                                    com.yunke.helper.task.data.y0.H0(v4_30);
                                }
                            } else {
                                String v4_37;
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------今天444444");
                                com.yunke.helper.task.data.y0.S0(v4_11.format(new java.util.Date())).getTime();
                                String v4_36 = (new java.util.Date().getMonth() + 1);
                                int v5_15 = new java.util.Date().getDate();
                                if (v4_36 < 10) {
                                    int v10_22 = new StringBuilder();
                                    v10_22.append("0");
                                    v10_22.append(v4_36);
                                    v4_37 = v10_22.toString();
                                } else {
                                    v4_37 = String.valueOf(v4_36);
                                }
                                String v4_40;
                                com.yunke.helper.task.data.y0.J0(v4_37);
                                if (v5_15 < 10) {
                                    String v4_39 = new StringBuilder();
                                    v4_39.append("0");
                                    v4_39.append(v5_15);
                                    v4_40 = v4_39.toString();
                                } else {
                                    v4_40 = String.valueOf(v5_15);
                                }
                                com.yunke.helper.task.data.y0.H0(v4_40);
                            }
                        }
                        if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.H())) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.B())) && (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.y())))) {
                            String v4_47 = com.yunke.helper.task.data.y0.a();
                            com.yunke.helper.task.data.y0.l();
                            com.yunke.helper.task.data.y0.u();
                            if (v4_47.longValue() <= com.yunke.helper.task.data.y0.l().longValue()) {
                                if (!com.yunke.helper.task.data.y0.d0(v4_47.longValue())) {
                                    com.yunke.helper.task.TaskId.stop();
                                    return;
                                }
                            } else {
                                com.yunke.helper.w0.h(200);
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------还没有到达结束时间，开始往下找");
                            }
                        }
                        com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------到这里说明，时间对得上，可以往下走 6666666");
                    }
                }
            }
            com.yunke.helper.w0.j();
            if (com.yunke.helper.task.TaskId.get().mCurrentId >= 0) {
                if ((com.yunke.helper.task.data.y0.u().longValue() <= 0) || (com.yunke.helper.task.data.y0.l().longValue() <= 0)) {
                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------翻页翻页翻页--02020202");
                    if (!p25.c()) {
                        com.yunke.util.j.c("wxz", "正常滑 ，滑不动");
                        if (com.yunke.helper.accessibility.n.T("朋友仅展示最近") == null) {
                            com.yunke.helper.w0.j();
                            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLONE_LOADING) == null) {
                                com.yunke.util.j.c("wxz", "没有loading， 说明没数据了");
                                com.yunke.helper.w0.h(3000);
                            }
                            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_SPECIAL_LINE_BLACK) == null) {
                                if (!com.yunke.helper.accessibility.n.l1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW))) {
                                    com.yunke.util.j.c("wxz", "TaskId.stop(); ");
                                    com.yunke.helper.task.TaskId.stop();
                                    return;
                                } else {
                                    com.yunke.util.j.c("wxz", "会导致number不重置，这里滑动重置一下");
                                    this.d(p25);
                                    return;
                                }
                            } else {
                                com.yunke.util.j.c("wxz", "-------有到达底部的线，直接结束--");
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            }
                        } else {
                            com.yunke.util.j.c("wxz", "没有loading， 朋友仅展示最近");
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    } else {
                        com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW));
                        com.yunke.helper.w0.h(1300);
                        com.yunke.util.j.c("wxz", "滑页  滑页  滑页");
                        this.d(p25);
                        return;
                    }
                } else {
                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------翻页有时间限制--010101");
                    if ((com.yunke.helper.task.data.y0.a().longValue() <= 0) || ((com.yunke.helper.task.data.y0.a().longValue() < com.yunke.helper.task.data.y0.u().longValue()) || (!p25.c()))) {
                        com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------翻页画不动进来--010101");
                        if (com.yunke.helper.accessibility.n.T("朋友仅展示最近") == null) {
                            com.yunke.helper.w0.j();
                            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLONE_LOADING) == null) {
                                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------翻页 没有loading， 说明没数据了  再次等待一会，再不行直接结束 --010101");
                                com.yunke.helper.w0.h(3000);
                            }
                            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_SPECIAL_LINE_BLACK) == null) {
                                if (!p24) {
                                    com.yunke.helper.accessibility.n.l1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW));
                                    com.yunke.helper.w0.h(1500);
                                    this.d(p25);
                                    return;
                                } else {
                                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------翻页 c重试失败结束任务  --010101");
                                    com.yunke.helper.task.TaskId.stop();
                                    return;
                                }
                            } else {
                                com.yunke.util.j.c("wxz", "-------有到达底部的线，直接结束--");
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            }
                        } else {
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    } else {
                        com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  ------翻页正常翻页--010101");
                        com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW));
                        com.yunke.helper.w0.h(1300);
                        this.d(p25);
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    private boolean c(String p2)
    {
        if (!com.yunke.helper.task.data.y0.K(p2)) {
            com.yunke.helper.task.data.y0.b(p2);
            return 0;
        } else {
            return 1;
        }
    }

    private void d(com.yunke.util.h p3)
    {
        com.yunke.helper.w0.j();
        com.yunke.helper.task.data.y0.x0(0);
        this.b(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW), 0, p3);
        return;
    }

    private void e(boolean p14, com.yunke.util.h p15)
    {
        com.yunke.helper.task.data.y0.r();
        com.yunke.helper.w0.i();
        long v0_10 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        if ((!com.yunke.helper.task.data.y0.X()) && (com.yunke.helper.task.data.y0.r() <= 0)) {
            if (v0_10 != 0) {
                p15.b = "";
                int v4 = 0;
                while (v4 < v0_10.getChildCount()) {
                    String v5_35 = v0_10.getChild(v4);
                    String v7_6 = com.yunke.helper.accessibility.n.N(v5_35, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_YEAR_TEXT);
                    if (v7_6 == null) {
                        if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.H())) {
                            com.yunke.helper.task.data.y0.Q0(String.valueOf(java.util.Calendar.getInstance().get(1)));
                        }
                    } else {
                        String v7_12 = com.yunke.helper.accessibility.n.g0(v7_6);
                        com.yunke.helper.task.data.y0.Q0(v7_12.substring(0, (v7_12.length() - 1)));
                    }
                    String v5_0 = com.yunke.helper.accessibility.n.N(v5_35, com.yunke.helper.util.WechatUI.ID_FRIEND_DYNAMIC_LINEARLAYOUT);
                    if (v5_0 != null) {
                        String v7_3 = com.yunke.helper.accessibility.n.N(v5_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DAY_TEXT);
                        String v5_1 = com.yunke.helper.accessibility.n.N(v5_0, com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_MONTH_TEXT);
                        if (v7_3 != null) {
                            String v8_5;
                            String v7_4 = com.yunke.helper.accessibility.n.g0(v7_3);
                            p15.b = v7_4;
                            if (!"今天".equals(v7_4)) {
                                if (!"昨天".equals(v7_4)) {
                                    com.yunke.helper.task.data.y0.H0(v7_4);
                                    v8_5 = com.yunke.helper.accessibility.n.g0(v5_1);
                                    if ((v5_1 == null) || (android.text.TextUtils.isEmpty(v8_5))) {
                                        v8_5 = "";
                                    } else {
                                        if (v8_5.length() >= 3) {
                                            com.yunke.helper.task.data.y0.J0(v8_5.substring(0, (v8_5.length() - 1)));
                                        } else {
                                            String v5_8 = new StringBuilder();
                                            v5_8.append("0");
                                            v5_8.append(v8_5.substring(0, (v8_5.length() - 1)));
                                            com.yunke.helper.task.data.y0.J0(v5_8.toString());
                                        }
                                    }
                                } else {
                                    String v6_4;
                                    String v5_10 = java.util.Calendar.getInstance();
                                    v5_10.set(11, -24);
                                    String v8_9 = (v5_10.get(2) + 1);
                                    String v5_11 = v5_10.get(5);
                                    if (v8_9 < 10) {
                                        String v6_3 = new StringBuilder();
                                        v6_3.append("0");
                                        v6_3.append(v8_9);
                                        v6_4 = v6_3.toString();
                                    } else {
                                        v6_4 = String.valueOf(v8_9);
                                    }
                                    String v5_13;
                                    com.yunke.helper.task.data.y0.J0(v6_4);
                                    if (v5_11 < 10) {
                                        String v6_6 = new StringBuilder();
                                        v6_6.append("0");
                                        v6_6.append(v5_11);
                                        v5_13 = v6_6.toString();
                                    } else {
                                        v5_13 = String.valueOf(v5_11);
                                    }
                                    com.yunke.helper.task.data.y0.H0(v5_13);
                                }
                            } else {
                                String v5_18;
                                String v5_17 = (new java.util.Date().getMonth() + 1);
                                String v6_10 = new java.util.Date().getDate();
                                if (v5_17 < 10) {
                                    String v8_11 = new StringBuilder();
                                    v8_11.append("0");
                                    v8_11.append(v5_17);
                                    v5_18 = v8_11.toString();
                                } else {
                                    v5_18 = String.valueOf(v5_17);
                                }
                                String v5_21;
                                com.yunke.helper.task.data.y0.J0(v5_18);
                                if (v6_10 < 10) {
                                    String v5_20 = new StringBuilder();
                                    v5_20.append("0");
                                    v5_20.append(v6_10);
                                    v5_21 = v5_20.toString();
                                } else {
                                    v5_21 = String.valueOf(v6_10);
                                }
                                com.yunke.helper.task.data.y0.H0(v5_21);
                            }
                            String v5_22 = com.yunke.helper.task.data.y0.a();
                            com.yunke.helper.task.data.y0.l();
                            com.yunke.helper.task.data.y0.u();
                            if (v5_22.longValue() <= com.yunke.helper.task.data.y0.l().longValue()) {
                                if (com.yunke.helper.task.data.y0.d0(v5_22.longValue())) {
                                    String v14_4 = new StringBuilder();
                                    v14_4.append("到达了指定时间，可以去克隆了啊:  ");
                                    v14_4.append(v4);
                                    com.yunke.util.j.c("wxz", v14_4.toString());
                                    com.yunke.helper.task.data.y0.x0(v4);
                                    com.yunke.helper.w0.i();
                                    return;
                                } else {
                                    com.yunke.util.j.c("wxz", "------超出时间停止任务");
                                    com.yunke.helper.task.TaskId.stop();
                                    return;
                                }
                            } else {
                                if (!android.text.TextUtils.isEmpty(v8_5)) {
                                    String v5_25 = new StringBuilder();
                                    v5_25.append(v8_5);
                                    v5_25.append(v7_4);
                                    if (!com.yunke.helper.task.data.y0.T0(v5_25.toString())) {
                                        String v5_29 = new StringBuilder();
                                        v5_29.append(v8_5);
                                        v5_29.append(v7_4);
                                        com.yunke.helper.task.data.y0.e(v5_29.toString());
                                        String v5_32 = new StringBuilder();
                                        v5_32.append("WechatShareSnsMem.addmSetTime:  ");
                                        v5_32.append(v8_5);
                                        v5_32.append(v7_4);
                                        com.yunke.util.j.c("wxz", v5_32.toString());
                                    }
                                }
                                com.yunke.helper.w0.h(200);
                            }
                        }
                    }
                    v4++;
                }
                com.yunke.util.j.c("wxz", "当前不满足滑动一下");
                com.yunke.helper.w0.j();
                if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p15.c())) {
                    if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CLONE_LOADING) == null) {
                        com.yunke.util.j.c("wxz", "-------没有loading， 说明没数据了等待");
                        com.yunke.helper.w0.h(3000);
                    }
                    if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_SPECIAL_LINE_BLACK) == null) {
                        if (com.yunke.helper.accessibility.n.T("朋友仅展示最近") == null) {
                            if (p14 == null) {
                                com.yunke.helper.accessibility.n.l1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW));
                                com.yunke.helper.w0.h(1500);
                                this.e(1, p15);
                            } else {
                                com.yunke.util.j.c("wxz", "-------没有loading， 重试失败结束任务");
                                com.yunke.helper.task.TaskId.stop();
                                return;
                            }
                        } else {
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    } else {
                        com.yunke.util.j.c("wxz", "-------有到达底部的线，直接结束--");
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    }
                } else {
                    com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW));
                    com.yunke.helper.w0.h(1300);
                    com.yunke.util.j.c("wxz", "-------正常滑动");
                    this.e(0, p15);
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  上次是笔记  不用查找，直接接着发就行");
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.helper.w0.j();
        if (com.yunke.helper.task.data.y0.T()) {
            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  克隆完成，返回出去");
            com.yunke.helper.w0.g();
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  准备克隆朋友圈");
            String v8_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
            if (v8_2 == null) {
                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  朋友圈List= null");
                return;
            } else {
                com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  朋友圈List存在");
                if ((com.yunke.helper.task.data.y0.l().longValue() > 0) && (com.yunke.helper.task.data.y0.u().longValue() > 0)) {
                    com.yunke.util.j.c("wxz", "ActionClickPictureFromClone:  需要时间判断，首选滑动到指定的地方");
                    this.e(0, new com.yunke.util.h());
                }
                if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                    com.yunke.helper.w0.i();
                    com.yunke.helper.task.data.y0.z0(0);
                    com.yunke.helper.task.data.y0.K0(0);
                    v8_2.refresh();
                    this.b(v8_2, 0, new com.yunke.util.h());
                }
                return;
            }
        }
    }
}
