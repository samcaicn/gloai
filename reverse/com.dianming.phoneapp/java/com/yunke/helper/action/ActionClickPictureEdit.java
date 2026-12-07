package com.yunke.helper.action;
public class ActionClickPictureEdit implements com.yunke.helper.action.Action {

    public ActionClickPictureEdit()
    {
        return;
    }

    private void b(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        com.yunke.helper.accessibility.n.N0(p3);
        com.yunke.helper.w0.g();
        if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsBrowseUI")) {
            android.view.accessibility.AccessibilityNodeInfo v3_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_PHOTO_FRAMELAYOUT);
            if (v3_5 != null) {
                int v1_0 = v3_5.getChildCount();
                if (v1_0 > 0) {
                    this.b(v3_5.getChild((v1_0 - 1)));
                }
            }
            return;
        } else {
            com.yunke.helper.w0.g();
            com.yunke.helper.task.data.y0.y0(1);
            com.yunke.helper.accessibility.n.L0();
            return;
        }
    }

    private String c()
    {
        return com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_ONLY_TEXT_TIME));
    }

    private String d(boolean p3)
    {
        String v3_3;
        if (p3 == null) {
            v3_3 = java.time.LocalDate.now().minusDays(1);
        } else {
            v3_3 = java.time.LocalDate.now();
        }
        return v3_3.format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);
    }

    private boolean e()
    {
        int v0_2 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if ((v0_2 == 0) || (com.yunke.helper.accessibility.n.S(v0_2, "收藏") == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean f()
    {
        if ((!"0".equals(com.yunke.helper.task.data.y0.G())) && ((!"1".equals(com.yunke.helper.task.data.y0.G())) && (!"4".equals(com.yunke.helper.task.data.y0.G())))) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean g()
    {
        if ((!"0".equals(com.yunke.helper.task.data.y0.G())) && ((!"1".equals(com.yunke.helper.task.data.y0.G())) && (!"2".equals(com.yunke.helper.task.data.y0.G())))) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean h()
    {
        com.yunke.util.j.c("wxz", "ActionClickPictureEdit:  ffff-----333333");
        int v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_ONLY_TEXT_TIME);
        int v2 = 0;
        if (v0_6 == 0) {
            return 0;
        } else {
            int v0_1 = v0_6.getParent();
            if (v0_1 != 0) {
                while (v2 < v0_1.getChildCount()) {
                    if (!android.text.TextUtils.equals("收藏", com.yunke.helper.accessibility.n.g0(v0_1.getChild(v2)))) {
                        v2++;
                    } else {
                        com.yunke.util.j.c("wxz", "ActionClickPictureEdit:  ffff-----4444444");
                        return 1;
                    }
                }
            }
            return this.e();
        }
    }

    private boolean i()
    {
        if ((!"0".equals(com.yunke.helper.task.data.y0.G())) && ((!"1".equals(com.yunke.helper.task.data.y0.G())) && (!"3".equals(com.yunke.helper.task.data.y0.G())))) {
            return 0;
        } else {
            return 1;
        }
    }

    private void j(int p7)
    {
        com.yunke.helper.w0.i();
        int v1_1 = com.yunke.helper.accessibility.n.T("正在加载");
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") != null) || (v1_1 != 0)) {
            com.yunke.util.j.c("wxz", "ActionClickPictureEdit:  正在加载");
            String v7_1 = (p7 + 1);
            com.yunke.helper.w0.h(1000);
            if (v7_1 < 5) {
                this.j(v7_1);
                return;
            } else {
                com.yunke.util.j.c("wxz", "ActionClickPictureEdit:  count >= 5");
                String v7_3 = com.yunke.helper.accessibility.n.T("正在加载");
                if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") != null) || (v7_3 != null)) {
                    com.yunke.util.j.c("wxz", "ActionClickPictureEdit:  performBack");
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            }
        }
        return;
    }

    private void k(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        com.yunke.util.j.c("克隆", "---savePicture--");
        String v0_1 = com.yunke.helper.task.data.y0.i();
        int v2 = p9.getChildCount();
        if (v0_1 == -1) {
            com.yunke.util.j.c("克隆", "---savePicture--111");
            v0_1 = (v2 - 1);
        }
        com.yunke.util.j.c("克隆", "---savePicture--222");
        if (v0_1 >= null) {
            com.yunke.util.j.c("克隆", "---savePicture--333");
            String v9_1 = p9.getChild(v0_1);
            if ((!v9_1.isLongClickable()) && (v9_1.getChildCount() > 0)) {
                v9_1 = v9_1.getChild(0);
            }
            v9_1.isLongClickable();
            com.yunke.helper.accessibility.n.a1(v9_1, 2000);
            com.yunke.helper.w0.h(2000);
            com.yunke.helper.task.data.y0.E0(0);
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.T("编辑"));
            com.yunke.util.j.c("克隆", "---savePicture--444");
            String v0_2 = (v0_1 + -1);
            com.yunke.helper.task.data.y0.o0(v0_2);
            if (v0_2 == -1) {
                com.yunke.helper.task.data.y0.C0();
                com.yunke.helper.task.data.y0.t0(v2);
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
                com.yunke.util.j.c("克隆", "---savePicture--555");
            }
        }
        return;
    }

    private void l(String p6)
    {
        com.yunke.helper.accessibility.n.V0(com.yunke.helper.accessibility.n.I("android.widget.EditText"));
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), p6);
        String v0_1 = new StringBuilder();
        v0_1.append("-----setSnsText输入： ");
        v0_1.append(p6);
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.helper.w0.h(500);
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_COMMENTS_INPUT_TEXT_SEND_PUSH);
        com.yunke.helper.w0.h(1000);
        com.yunke.helper.task.TaskId.stop("评论完成，失败请手动输入。");
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p8)
    {
        com.yunke.util.j.c("克隆", "ActionClickPictureEdit---");
        com.yunke.helper.w0.h(1500);
        String v8_74 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        if ((v8_74 != null) && (android.text.TextUtils.equals("详情", com.yunke.helper.accessibility.n.g0(v8_74)))) {
            com.yunke.util.j.c("克隆", "详情---");
            if (((!com.yunke.helper.task.TaskId.assertTaskId(42)) && (!com.yunke.helper.task.TaskId.assertTaskId(41))) || ((!com.yunke.helper.task.data.y0.Z()) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.C())))) {
                if ((!com.yunke.helper.task.data.y0.T()) && (!com.yunke.helper.task.data.y0.Q())) {
                    com.yunke.util.j.c("克隆", "ActionClickPictureEdit---2222");
                    if (!com.yunke.helper.task.TaskId.assertTaskId(118)) {
                        String v8_68 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_PHOTO_FRAMELAYOUT);
                        if (!com.yunke.helper.task.TaskId.assertTaskId(40)) {
                            com.yunke.util.j.c("克隆", "----ssss---sss---sss");
                            if (v8_68 == null) {
                                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_VIEW) == null) {
                                    if ((!com.yunke.helper.task.TaskId.assertTaskId(41)) || (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUBLIC_VIDEO_VIEW_GROUP) == null)) {
                                        com.yunke.helper.accessibility.n.L0();
                                    } else {
                                        if (com.yunke.helper.task.TaskId.assertTaskId(41)) {
                                            com.yunke.helper.w0.i();
                                            String v8_77 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                                            if (v8_77 != null) {
                                                com.yunke.helper.task.data.y0.s0(com.yunke.helper.accessibility.n.g0(v8_77));
                                                com.yunke.helper.w0.g();
                                            }
                                            com.yunke.helper.w0.i();
                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PUBLIC_VIDEO_VIEW_GROUP);
                                        }
                                    }
                                } else {
                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_VIEW);
                                }
                            } else {
                                this.k(v8_68);
                            }
                        } else {
                            com.yunke.util.j.c("克隆", "ActionClickPictureEdit---333");
                            if (!com.yunke.helper.task.data.y0.Y()) {
                                com.yunke.util.j.c("克隆", "ActionClickPictureEdit---555");
                                if ((v8_68 == null) || (!this.g())) {
                                    if ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_VIEW) == null) || (!this.i())) {
                                        if ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUBLIC_VIDEO_VIEW_GROUP) == null) || (!this.i())) {
                                            if (!com.yunke.helper.task.data.y0.O()) {
                                                if ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK) == null) || (!this.f())) {
                                                    com.yunke.helper.w0.g();
                                                    com.yunke.helper.accessibility.n.L0();
                                                } else {
                                                    com.yunke.util.j.c("克隆", "笔记--");
                                                    String v8_13 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                                                    if (v8_13 != null) {
                                                        com.yunke.helper.task.data.y0.s0(com.yunke.helper.accessibility.n.g0(v8_13));
                                                        com.yunke.helper.w0.g();
                                                        com.yunke.helper.w0.g();
                                                    }
                                                    if (!this.h()) {
                                                        com.yunke.helper.w0.g();
                                                        com.yunke.helper.accessibility.n.L0();
                                                    } else {
                                                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK);
                                                        this.j(0);
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.c("克隆", "文本--");
                                                if (!com.yunke.helper.task.data.y0.P()) {
                                                    com.yunke.util.j.c("克隆", "不需要记录时间--111");
                                                    String v8_23 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                                                    if (v8_23 != null) {
                                                        com.yunke.util.j.c("克隆", "不需要记录时间--222");
                                                        com.yunke.helper.task.data.y0.s0(com.yunke.helper.accessibility.n.g0(v8_23));
                                                        com.yunke.helper.w0.g();
                                                        com.yunke.helper.task.data.y0.C0();
                                                        com.yunke.helper.w0.g();
                                                        com.yunke.helper.accessibility.n.L0();
                                                    }
                                                    com.yunke.util.j.c("克隆", "不需要记录时间--333");
                                                } else {
                                                    com.yunke.util.j.c("克隆", "文本--isOnlyPhoto");
                                                    String v8_27 = this.c();
                                                    if ((android.text.TextUtils.isEmpty(v8_27)) || (com.yunke.helper.task.data.y0.T0(v8_27))) {
                                                        com.yunke.util.j.c("克隆", "文本--isOnlyPhoto--222");
                                                        com.yunke.helper.task.data.y0.y0(0);
                                                        com.yunke.helper.task.data.y0.v0(0);
                                                        com.yunke.helper.w0.g();
                                                        com.yunke.helper.accessibility.n.L0();
                                                    } else {
                                                        com.yunke.util.j.c("克隆", "文本--isOnlyPhoto--111");
                                                        String v1_5 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                                                        if (v1_5 != null) {
                                                            com.yunke.helper.task.data.y0.s0(com.yunke.helper.accessibility.n.g0(v1_5));
                                                            com.yunke.helper.w0.g();
                                                            com.yunke.helper.task.data.y0.C0();
                                                            com.yunke.helper.w0.g();
                                                            com.yunke.helper.accessibility.n.L0();
                                                        }
                                                        com.yunke.helper.task.data.y0.e(v8_27);
                                                        com.yunke.helper.task.data.y0.x0(0);
                                                    }
                                                }
                                            }
                                        } else {
                                            com.yunke.util.j.c("克隆", "视频号--");
                                            String v8_33 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_ONLY_TEXT_TIME);
                                            if (v8_33 != null) {
                                                String v1_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                                                String v8_34 = com.yunke.helper.accessibility.n.g0(v8_33);
                                                String v2_0 = com.yunke.helper.accessibility.n.g0(v1_9);
                                                String v5_1 = new StringBuilder();
                                                v5_1.append("currentTime + message   ");
                                                v5_1.append(v8_34);
                                                v5_1.append(v2_0);
                                                com.yunke.util.j.c("克隆", v5_1.toString());
                                                if (!android.text.TextUtils.isEmpty(v8_34)) {
                                                    String v5_5 = new StringBuilder();
                                                    v5_5.append(v8_34);
                                                    v5_5.append(v2_0);
                                                    if (!com.yunke.helper.task.data.y0.T0(v5_5.toString())) {
                                                        com.yunke.util.j.c("克隆", "没有克隆过哦哦哦哦哦");
                                                        if (v1_9 != null) {
                                                            com.yunke.helper.task.data.y0.s0(v2_0);
                                                            com.yunke.helper.w0.g();
                                                        }
                                                        String v1_11 = new StringBuilder();
                                                        v1_11.append(v8_34);
                                                        v1_11.append(v2_0);
                                                        com.yunke.helper.task.data.y0.e(v1_11.toString());
                                                        com.yunke.helper.task.data.y0.x0(0);
                                                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PUBLIC_VIDEO_VIEW_GROUP);
                                                        com.yunke.helper.w0.g();
                                                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI");
                                                        com.yunke.util.j.c("克隆", "---底部---底部---");
                                                        return;
                                                    }
                                                }
                                                com.yunke.util.j.c("克隆", "时间存在窜在窜在");
                                                com.yunke.helper.task.data.y0.y0(0);
                                                com.yunke.helper.task.data.y0.v0(0);
                                                com.yunke.helper.w0.g();
                                                com.yunke.helper.accessibility.n.L0();
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.c("克隆", "视频--");
                                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_VIEW);
                                    }
                                } else {
                                    com.yunke.util.j.c("克隆", "图片--");
                                    this.k(v8_68);
                                }
                            } else {
                                com.yunke.util.j.c("克隆", "ActionClickPictureEdit---444");
                                com.yunke.helper.w0.g();
                                com.yunke.helper.accessibility.n.L0();
                                com.yunke.helper.task.data.y0.K0(0);
                                com.yunke.util.j.c("wxz", "ActionClickPictureEdit:  ffff-----88888");
                                return;
                            }
                        }
                        com.yunke.util.j.c("克隆", "---底部---底部---");
                        return;
                    } else {
                        com.yunke.helper.w0.i();
                        String v8_47 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_WID);
                        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_MINI_IMAGE);
                        String v1_14 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK);
                        String v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUBLIC_VIDEO_VIEW_GROUP);
                        if (v8_47 != null) {
                            com.yunke.helper.task.data.y0.s0(com.yunke.helper.accessibility.n.g0(v8_47));
                            com.yunke.helper.w0.g();
                        }
                        if (!this.h()) {
                            if (v1_14 != null) {
                                com.yunke.helper.accessibility.n.N0(v1_14);
                            }
                            if (v2_2 == null) {
                                if (v0_2 != null) {
                                    com.yunke.helper.w0.j();
                                    com.yunke.helper.w0.j();
                                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SNS_SMALL_PROGRAM_MORE);
                                    com.yunke.helper.w0.i();
                                    android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.T("分享到朋友圈");
                                    if (v0_3 == null) {
                                        com.yunke.helper.accessibility.n.L0();
                                        com.yunke.helper.task.TaskId.stop("暂不支持该类型转发");
                                        return;
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v0_3);
                                        com.yunke.helper.w0.i();
                                        String v8_55 = com.yunke.helper.accessibility.n.T("分享到朋友圈");
                                        android.view.accessibility.AccessibilityNodeInfo vtmp38 = com.yunke.helper.accessibility.n.T("发送给朋友");
                                        if ((v8_55 != null) && (vtmp38 != null)) {
                                            com.yunke.helper.task.TaskId.stop("暂不支持转发此类型");
                                            return;
                                        }
                                    }
                                }
                            } else {
                                com.yunke.helper.accessibility.n.N0(v2_2);
                                com.yunke.helper.w0.g();
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI");
                                return;
                            }
                        } else {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK);
                            this.j(0);
                            return;
                        }
                    }
                } else {
                    com.yunke.util.j.c("克隆", "WechatShareSnsMem.isSendReady() || WechatShareSnsMem.isPublicVideoSend()");
                    com.yunke.helper.w0.g();
                    com.yunke.helper.task.data.y0.z0(0);
                    com.yunke.helper.task.data.y0.K0(0);
                    com.yunke.util.j.c("wxz", "WechatShareSnsMem.isSendReady() || WechatShareSnsMem.isPublicVideoSend()");
                    com.yunke.helper.accessibility.n.L0();
                }
            } else {
                this.l(com.yunke.helper.task.data.y0.C());
                return;
            }
        }
        return;
    }
}
