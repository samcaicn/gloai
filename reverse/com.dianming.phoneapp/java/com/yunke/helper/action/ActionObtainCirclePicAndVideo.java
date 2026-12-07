package com.yunke.helper.action;
public class ActionObtainCirclePicAndVideo implements com.yunke.helper.action.Action {

    public ActionObtainCirclePicAndVideo()
    {
        return;
    }

    private void b(boolean p3)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        if ((com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) && (v0_2 == null)) {
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PHOTOGRAPH_BUTTON);
        }
        if (v0_2 == null) {
            android.view.accessibility.AccessibilityNodeInfo v0_4 = com.yunke.helper.accessibility.n.A("拍照分享");
            if (v0_4 != null) {
                if (!p3) {
                    com.yunke.helper.accessibility.n.N0(v0_4);
                } else {
                    com.yunke.helper.accessibility.n.z1(v0_4);
                    return;
                }
            }
            return;
        } else {
            if (!p3) {
                com.yunke.helper.accessibility.n.N0(v0_2);
                return;
            } else {
                com.yunke.helper.accessibility.n.z1(v0_2);
                return;
            }
        }
    }

    private android.view.accessibility.AccessibilityNodeInfo c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        if ((com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) && (v0_2 == null)) {
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_RECYCLERVIEW_8033);
        }
        return v0_2;
    }

    private boolean d()
    {
        int v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
        if ((com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) && (v0_2 == 0)) {
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PHOTOGRAPH_BUTTON);
        }
        if (v0_2 != 0) {
            return 1;
        } else {
            if (com.yunke.rpa.api.By.a.z("拍照分享").P(-1) == null) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private void e(android.view.accessibility.AccessibilityNodeInfo p7)
    {
        if (p7.isVisibleToUser()) {
            int v0_2 = com.yunke.helper.task.data.y0.i();
            if (v0_2 == -1) {
                v0_2 = 0;
            }
            com.yunke.helper.accessibility.n.z1(p7);
            com.yunke.helper.w0.g();
            com.yunke.helper.task.data.y0.E0(0);
            android.view.accessibility.AccessibilityNodeInfo v4_0 = com.yunke.helper.accessibility.n.T("编辑");
            if (v4_0 == null) {
                com.yunke.helper.accessibility.n.W0(p7, 3000);
                com.yunke.helper.w0.g();
                v4_0 = com.yunke.helper.accessibility.n.T("编辑");
                if (v4_0 == null) {
                    com.yunke.helper.task.TaskId.stop("图片保存异常");
                    return;
                }
            }
            com.yunke.helper.accessibility.n.N0(v4_0);
            int v0_1 = (v0_2 + -1);
            com.yunke.helper.task.data.y0.o0(v0_1);
            if (v0_1 == -1) {
                com.yunke.helper.task.data.y0.C0();
                com.yunke.helper.task.data.y0.t0(1);
            }
            return;
        } else {
            com.yunke.helper.task.TaskId.stop("图片保存异常");
            return;
        }
    }

    private void f(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        if (p9.isVisibleToUser()) {
            int v0_1 = com.yunke.helper.task.data.y0.i();
            int v2 = p9.getChildCount();
            if (v0_1 == -1) {
                v0_1 = (v2 - 1);
            }
            if (v0_1 >= 0) {
                android.view.accessibility.AccessibilityNodeInfo v9_1 = p9.getChild(v0_1);
                v9_1.isLongClickable();
                if (!v9_1.isLongClickable()) {
                    if ((v9_1.getChildCount() <= 0) || (!v9_1.getChild(0).isLongClickable())) {
                        com.yunke.helper.accessibility.n.W0(v9_1, 2000);
                    } else {
                        com.yunke.helper.accessibility.n.z1(v9_1.getChild(0));
                    }
                } else {
                    com.yunke.helper.accessibility.n.z1(v9_1);
                }
                com.yunke.helper.w0.h(1500);
                com.yunke.helper.task.data.y0.E0(0);
                android.view.accessibility.AccessibilityNodeInfo v9_4 = com.yunke.helper.accessibility.n.T("编辑");
                if (v9_4 != null) {
                    com.yunke.helper.accessibility.n.N0(v9_4);
                    int v0_2 = (v0_1 + -1);
                    com.yunke.helper.task.data.y0.o0(v0_2);
                    if (v0_2 == -1) {
                        com.yunke.helper.task.data.y0.C0();
                        com.yunke.helper.task.data.y0.t0(v2);
                    }
                } else {
                    com.yunke.helper.task.TaskId.stop("图片保存异常");
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.task.TaskId.stop("图片保存异常");
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p13)
    {
        if (((!com.yunke.helper.task.TaskId.assertTaskId(42)) && (!com.yunke.helper.task.TaskId.assertTaskId(41))) || ((!com.yunke.helper.task.data.y0.Z()) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.C())))) {
            com.yunke.helper.a0.n().p().c0(0);
            StringBuilder v0_12 = this.c();
            android.view.accessibility.AccessibilityNodeInfo v5_1 = 1;
            int v6 = 0;
            if (com.yunke.helper.task.data.y0.T()) {
                if ((!this.d()) && ((com.yunke.helper.task.data.y0.t() == 0) || (!com.yunke.helper.task.data.y0.c0()))) {
                    com.yunke.helper.w0.g();
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                        StringBuilder v0_34 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SELECT_PIC_LIST_VIEW);
                        if ((!this.d()) && (v0_34 == null)) {
                            com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                            com.yunke.helper.action.H.getInstance().excuteServiceMethods(42, com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent("com.tencent.mm.plugin.sns.ui.SnsBrowseUI"));
                            return;
                        }
                    }
                }
                com.yunke.helper.w0.i();
                com.yunke.helper.task.data.y0.t();
                com.yunke.helper.task.data.y0.c0();
                if ((com.yunke.helper.task.data.y0.t() == 0) || (!com.yunke.helper.task.data.y0.c0())) {
                    this.b(0);
                    com.yunke.helper.w0.j();
                    String v13_91 = com.yunke.helper.accessibility.n.T("从相册选择");
                    if (v13_91 == null) {
                        v13_91 = com.yunke.helper.accessibility.n.T("从手机相册选择");
                    }
                    StringBuilder v0_56 = new StringBuilder();
                    v0_56.append("ActionClickSnsCameraBtn---nodeInfosByText--");
                    if (v13_91 == null) {
                        v5_1 = 0;
                    }
                    v0_56.append(v5_1);
                    com.yunke.util.j.d(v0_56.toString());
                    if (v13_91 != null) {
                        com.yunke.helper.accessibility.n.N0(v13_91);
                        com.yunke.helper.w0.j();
                        com.yunke.helper.w0.i();
                        if (com.yunke.helper.accessibility.n.T("拍照，记录生活") != null) {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON);
                        }
                    }
                }
            } else {
                StringBuilder v3_0 = "";
                if (!com.yunke.helper.task.TaskId.assertTaskId(41)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(42)) {
                        if (com.yunke.helper.task.TaskId.assertTaskId(118)) {
                            com.yunke.util.j.c("wxz", "--转发LINK_TEXT");
                            while ((v0_12 != null) && (v6 < v0_12.getChildCount())) {
                                String v13_5 = v0_12.getChild(v6);
                                String v1_2 = new android.graphics.Rect();
                                v13_5.getBoundsInScreen(v1_2);
                                boolean v2_0 = com.yunke.helper.task.data.y0.l;
                                if ((v2_0) && ((v1_2.top < v2_0) && (v1_2.bottom > v2_0))) {
                                    String v1_5 = com.yunke.helper.accessibility.n.N(v13_5, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT);
                                    if ((v1_5 == null) && (com.yunke.helper.util.g.l(com.yunke.helper.a0.n().p().a()))) {
                                        v1_5 = com.yunke.helper.accessibility.n.N(v13_5, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT_8030);
                                    }
                                    String v13_7 = com.yunke.helper.accessibility.n.N(v1_5, com.yunke.helper.util.WechatUI.ID_USER_SNS_ITEM_TEXT_OR_LINK);
                                    boolean v2_6 = com.yunke.helper.accessibility.n.N(v1_5, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                                    if ((com.yunke.helper.accessibility.n.N(v1_5, com.yunke.helper.util.WechatUI.ID_SNS_MINI_IMAGE) == null) && (v13_7 == null)) {
                                        if (!v2_6) {
                                            com.yunke.helper.task.TaskId.stop("暂不支持转发此类型");
                                        } else {
                                            String v13_8 = com.yunke.helper.accessibility.n.g0(v2_6);
                                            StringBuilder v0_3 = com.yunke.helper.accessibility.n.f0(v2_6);
                                            if (!android.text.TextUtils.isEmpty(v0_3)) {
                                                v13_8 = v0_3;
                                            }
                                            com.yunke.helper.task.data.y0.s0(v13_8);
                                            com.yunke.helper.w0.i();
                                            this.b(1);
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.task.TaskId.stop("暂不支持转发此类型");
                                        return;
                                    }
                                }
                                v6++;
                            }
                        }
                    } else {
                        com.yunke.util.j.c("wxz", "--转发图片");
                        com.yunke.helper.task.TaskId.get();
                        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                            if (!this.d()) {
                                com.yunke.helper.w0.j();
                                if (!this.d()) {
                                    com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                                    com.yunke.helper.action.H.getInstance().excuteServiceMethods(42, com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent("com.tencent.mm.plugin.sns.ui.SnsBrowseUI"));
                                    com.yunke.util.j.c("wxz", "--不是朋友圈FFFFFK");
                                    return;
                                }
                            }
                            while ((v0_12 != null) && (v6 < v0_12.getChildCount())) {
                                String v1_15 = v0_12.getChild(v6);
                                if (v1_15 != null) {
                                    boolean v2_8 = new android.graphics.Rect();
                                    v1_15.getBoundsInScreen(v2_8);
                                    String v4_0 = com.yunke.helper.task.data.y0.l;
                                    if ((v4_0 > null) && ((v2_8.top < v4_0) && (v2_8.bottom > v4_0))) {
                                        StringBuilder v0_8 = com.yunke.helper.accessibility.n.N(v1_15, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT);
                                        if ((v0_8 == null) && (com.yunke.helper.util.g.l(com.yunke.helper.a0.n().p().a()))) {
                                            v0_8 = com.yunke.helper.accessibility.n.N(v1_15, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT_8030);
                                        }
                                        boolean v2_18;
                                        if (!com.yunke.helper.util.g.l(com.yunke.helper.a0.n().p().a())) {
                                            v2_18 = com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_PHOTO_FRAMELAYOUT;
                                        } else {
                                            v2_18 = com.yunke.helper.util.WechatUI.ID_SNS_ONE_PHOTO;
                                        }
                                        boolean v2_19 = com.yunke.helper.accessibility.n.N(v0_8, v2_18);
                                        if (!v2_19) {
                                            com.yunke.util.j.c("wxz", "--转发photo单个？: ");
                                            if (!com.yunke.helper.util.g.j(com.yunke.helper.a0.n().p().a())) {
                                                break;
                                            }
                                            StringBuilder v0_17 = com.yunke.helper.accessibility.n.N(v1_15, com.yunke.helper.util.WechatUI.ID_SNS_ONE_PHOTO);
                                            if ((v0_17 == null) || (!com.yunke.helper.accessibility.n.f0(v0_17).equals("图片"))) {
                                                break;
                                            }
                                            String v13_10 = com.yunke.helper.accessibility.n.N(v1_15, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                                            if (v13_10 != null) {
                                                String v1_17 = com.yunke.helper.accessibility.n.g0(v13_10);
                                                String v13_11 = com.yunke.helper.accessibility.n.f0(v13_10);
                                                if (!android.text.TextUtils.isEmpty(v1_17)) {
                                                    com.yunke.helper.task.data.y0.s0(v1_17);
                                                }
                                                if (!android.text.TextUtils.isEmpty(v13_11)) {
                                                    com.yunke.helper.task.data.y0.s0(v13_11);
                                                }
                                                String v13_13 = new StringBuilder();
                                                v13_13.append("--转发photo单个 messageE: ");
                                                v13_13.append(com.yunke.helper.task.data.y0.o());
                                                com.yunke.util.j.c("wxz", v13_13.toString());
                                            }
                                            com.yunke.util.j.c("wxz", "--转发photo单个 SAVE: ");
                                            this.e(v0_17);
                                            com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
                                            return;
                                        } else {
                                            if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                                                String v13_22 = com.yunke.helper.accessibility.n.N(v0_8, com.yunke.helper.util.WechatUI.ID_SNS_SINGLE_LINE_TEXT);
                                                if ((v13_22 != null) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o()))) {
                                                    com.yunke.helper.accessibility.n.N0(v13_22);
                                                    com.yunke.util.j.c("wxz", "--转发文本被隐藏一行666");
                                                    return;
                                                }
                                            } else {
                                                String v13_25 = com.yunke.helper.accessibility.n.N(v0_8, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                                                String v1_25 = com.yunke.helper.accessibility.n.N(v0_8, com.yunke.helper.util.WechatUI.ID_SNS_SINGLE_LINE_TEXT);
                                                if ((v13_25 == null) && ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o())) && (v1_25 != null))) {
                                                    com.yunke.helper.accessibility.n.V0(v1_25);
                                                    com.yunke.util.j.c("wxz", "--转发文本被隐藏一行555");
                                                    return;
                                                }
                                            }
                                            if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o())) {
                                                String v13_31 = com.yunke.helper.accessibility.n.N(v0_8, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                                                if (v13_31 != null) {
                                                    StringBuilder v0_20 = com.yunke.helper.accessibility.n.g0(v13_31);
                                                    String v13_32 = com.yunke.helper.accessibility.n.f0(v13_31);
                                                    if (!android.text.TextUtils.isEmpty(v0_20)) {
                                                        v3_0 = v0_20;
                                                    }
                                                    if (android.text.TextUtils.isEmpty(v13_32)) {
                                                        v13_32 = v3_0;
                                                    }
                                                    com.yunke.helper.task.data.y0.s0(v13_32);
                                                    StringBuilder v0_24 = new StringBuilder();
                                                    v0_24.append("--转发message: ");
                                                    v0_24.append(v13_32);
                                                    com.yunke.util.j.c("wxz", v0_24.toString());
                                                }
                                            }
                                            if ((!com.yunke.helper.util.g.l(com.yunke.helper.a0.n().p().a())) || (v2_19.getChildCount() != 0)) {
                                                this.f(v2_19);
                                                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
                                                return;
                                            } else {
                                                String v13_41 = new StringBuilder();
                                                v13_41.append("--转发savePic: ");
                                                v13_41.append(v2_19.isVisibleToUser());
                                                v13_41.append("---");
                                                v13_41.append(v2_19.isLongClickable());
                                                com.yunke.util.j.c("wxz", v13_41.toString());
                                                this.e(v2_19);
                                                return;
                                            }
                                        }
                                    }
                                }
                                v6++;
                            }
                            if (com.yunke.helper.task.data.y0.i() != -1) {
                                return;
                            } else {
                                com.yunke.helper.task.TaskId.stop(42);
                                return;
                            }
                        }
                        return;
                    }
                } else {
                    com.yunke.util.j.c("wxz", "--转发视频");
                    String v13_46 = 0;
                    while ((v0_12 != null) && (v13_46 < v0_12.getChildCount())) {
                        String v1_30 = v0_12.getChild(v13_46);
                        boolean v2_25 = new android.graphics.Rect();
                        v1_30.getBoundsInScreen(v2_25);
                        String v4_3 = com.yunke.helper.task.data.y0.l;
                        if ((v4_3 > null) && ((v2_25.top < v4_3) && (v2_25.bottom > v4_3))) {
                            boolean v2_28 = com.yunke.helper.accessibility.n.N(v1_30, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT);
                            if ((!v2_28) && (com.yunke.helper.util.g.l(com.yunke.helper.a0.n().p().a()))) {
                                v2_28 = com.yunke.helper.accessibility.n.N(v1_30, com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_FRAME_LAYOUT_8030);
                            }
                            android.view.accessibility.AccessibilityNodeInfo v5_7;
                            String v1_32 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_VIEW);
                            String v4_9 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_USER_SNS_VIDEO_VIEW_LITTLE);
                            if (!com.yunke.helper.util.g.l(com.yunke.helper.a0.n().p().a())) {
                                v5_7 = com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_DETAILS_PHOTO_FRAMELAYOUT;
                            } else {
                                v5_7 = com.yunke.helper.util.WechatUI.ID_SNS_ONE_PHOTO;
                            }
                            android.view.accessibility.AccessibilityNodeInfo v5_8 = com.yunke.helper.accessibility.n.N(v2_28, v5_7);
                            android.view.accessibility.AccessibilityNodeInfo v9 = com.yunke.helper.accessibility.n.z(v2_28, "视频", 0);
                            String v10_1 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_VIDEO_PUBLIC);
                            if (v10_1 == null) {
                                if ((v1_32 != null) || ((v4_9 != null) || ((v9 != null) || ((v5_8 != null) && ("视频".equals(com.yunke.helper.accessibility.n.f0(v5_8))))))) {
                                    if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                                        String v13_52 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_SNS_SINGLE_LINE_TEXT);
                                        if ((v13_52 != null) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o()))) {
                                            com.yunke.helper.accessibility.n.N0(v13_52);
                                            com.yunke.util.j.c("wxz", "--转发文本被隐藏一行444");
                                            return;
                                        }
                                    } else {
                                        String v13_55 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                                        StringBuilder v0_38 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_SNS_SINGLE_LINE_TEXT);
                                        if ((v13_55 == null) && ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o())) && (v0_38 != null))) {
                                            com.yunke.helper.accessibility.n.V0(v0_38);
                                            com.yunke.util.j.c("wxz", "--转发文本被隐藏一行333");
                                            return;
                                        }
                                    }
                                    if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o())) {
                                        String v13_61 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                                        if (v13_61 != null) {
                                            StringBuilder v0_39 = com.yunke.helper.accessibility.n.g0(v13_61);
                                            String v13_62 = com.yunke.helper.accessibility.n.f0(v13_61);
                                            if (!android.text.TextUtils.isEmpty(v0_39)) {
                                                v3_0 = v0_39;
                                            }
                                            if (android.text.TextUtils.isEmpty(v13_62)) {
                                                v13_62 = v3_0;
                                            }
                                            com.yunke.helper.task.data.y0.s0(v13_62);
                                            StringBuilder v0_42 = new StringBuilder();
                                            v0_42.append("--转发message：");
                                            v0_42.append(v13_62);
                                            com.yunke.util.j.c("wxz", v0_42.toString());
                                        }
                                    }
                                    if (v1_32 == null) {
                                        if (v4_9 == null) {
                                            if (v9 == null) {
                                                com.yunke.helper.accessibility.n.V0(v5_8);
                                            } else {
                                                com.yunke.helper.accessibility.n.V0(v9);
                                            }
                                            com.yunke.util.j.c("wxz", "--转发 clicknode333：");
                                        } else {
                                            com.yunke.helper.accessibility.n.V0(v4_9);
                                            com.yunke.util.j.c("wxz", "--转发 clicknode2：");
                                        }
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v1_32);
                                        com.yunke.util.j.c("wxz", "--转发 clicknode：");
                                    }
                                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsOnlineVideoActivity");
                                    return;
                                }
                            } else {
                                if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                                    String v13_76 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_SNS_SINGLE_LINE_TEXT);
                                    if ((v13_76 != null) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o()))) {
                                        com.yunke.helper.accessibility.n.N0(v13_76);
                                        com.yunke.util.j.c("wxz", "--转发文本被隐藏一行222");
                                        return;
                                    }
                                } else {
                                    String v13_79 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                                    StringBuilder v0_47 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_SNS_SINGLE_LINE_TEXT);
                                    if ((v13_79 == null) && ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o())) && (v0_47 != null))) {
                                        com.yunke.util.j.c("wxz", "--转发文本被隐藏一行111");
                                        com.yunke.helper.accessibility.n.V0(v0_47);
                                        return;
                                    }
                                }
                                if (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.y0.o())) {
                                    String v13_85 = com.yunke.helper.accessibility.n.N(v2_28, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                                    if (v13_85 != null) {
                                        StringBuilder v0_48 = com.yunke.helper.accessibility.n.g0(v13_85);
                                        String v13_86 = com.yunke.helper.accessibility.n.f0(v13_85);
                                        if (!android.text.TextUtils.isEmpty(v0_48)) {
                                            v3_0 = v0_48;
                                        }
                                        if (android.text.TextUtils.isEmpty(v13_86)) {
                                            v13_86 = v3_0;
                                        }
                                        com.yunke.helper.task.data.y0.s0(v13_86);
                                        StringBuilder v0_51 = new StringBuilder();
                                        v0_51.append("--转发message：");
                                        v0_51.append(v13_86);
                                        com.yunke.util.j.c("wxz", v0_51.toString());
                                    }
                                }
                                com.yunke.helper.accessibility.n.N0(v10_1);
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI");
                                com.yunke.util.j.c("wxz", "--转发click视频号 return");
                                return;
                            }
                        }
                        v13_46++;
                    }
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            }
            return;
        } else {
            com.yunke.helper.w0.h(1000);
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                com.yunke.helper.task.data.h0.n0();
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SNS_MY_HEAD_IMAGE);
                return;
            } else {
                return;
            }
        }
    }
}
