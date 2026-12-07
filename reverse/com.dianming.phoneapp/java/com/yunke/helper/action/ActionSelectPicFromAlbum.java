package com.yunke.helper.action;
public class ActionSelectPicFromAlbum implements com.yunke.helper.action.Action {

    public ActionSelectPicFromAlbum()
    {
        return;
    }

    private void b()
    {
        long v0_4 = com.yunke.rpa.api.By.a.z("未选中,原图,复选框").w0(1).P(-1);
        if (v0_4 != 0) {
            v0_4.q0();
            com.yunke.helper.w0.h(500);
        }
        return;
    }

    private void c()
    {
        String v0_0 = this.e();
        if (v0_0 == null) {
            com.yunke.util.j.c("wxz", "---clickSendButton------10000000---");
            String v0_10 = com.yunke.rpa.api.By.a;
            String v2_1 = v0_10.q("android.widget.ImageButton").w("复选框").P(-1);
            if (v2_1 == null) {
                v2_1 = v0_10.q("android.widget.ImageView").w("复选框").P(-1);
            }
            if (v2_1 == null) {
                com.yunke.helper.task.TaskId.stop("发送图片失败");
                return;
            } else {
                String v0_4 = v2_1.l();
                com.yunke.util.j.c("wxz", "---clickSendButton------10000000---1111111");
                com.yunke.helper.accessibility.n.S0(((float) (com.blankj.utilcode.util.g1.i() - 100)), ((float) v0_4.centerY()));
                return;
            }
        } else {
            v0_0.refresh();
            if (!v0_0.isEnabled()) {
                com.yunke.util.j.c("wxz", "---clickSendButton------没选图片吗？不能点击---");
                return;
            } else {
                com.yunke.helper.accessibility.n.N0(v0_0);
                com.yunke.helper.w0.h(2000);
                return;
            }
        }
    }

    private void d(int p6)
    {
        com.yunke.util.j.d("---findPhotoPath---");
        com.yunke.helper.w0.j();
        long v0_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TEXT);
        if (v0_8 == 0) {
            com.yunke.util.j.d("---findPhotoPath---222");
            com.yunke.helper.task.TaskId.stop("相册路径查找失败，请重新执行任务");
            return;
        } else {
            com.yunke.util.j.d("---findPhotoPath---111");
            com.yunke.helper.accessibility.n.N0(v0_8);
            com.yunke.helper.w0.h(2000);
            long v0_3 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
            if (v0_3 == 0) {
                com.yunke.util.j.d("---findPhotoPath---444");
                com.yunke.helper.task.TaskId.stop("相册列表查找失败，请重新执行任务");
                return;
            } else {
                com.yunke.util.j.d("---findPhotoPath---333");
                int v1_2 = 0;
                while (v1_2 < v0_3.getChildCount()) {
                    android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v0_3.getChild(v1_2), com.yunke.helper.util.WechatUI.ID_PHOTO_WINDOW_UP_TEXT);
                    if ((v2_2 == null) || (!android.text.TextUtils.equals(com.yunke.common.b.b(), com.yunke.helper.accessibility.n.g0(v2_2)))) {
                        v1_2++;
                    } else {
                        com.yunke.helper.w0.j();
                        com.yunke.util.j.d("---findPhotoPath---555");
                        com.yunke.helper.accessibility.n.N0(v2_2);
                        com.yunke.helper.w0.h(1500);
                        return;
                    }
                }
                if (p6 > 3) {
                    com.yunke.util.j.d("---findPhotoPath---777");
                    com.yunke.helper.accessibility.n.L0();
                    com.yunke.helper.task.TaskId.stop("图片下载异常，请重新执行任务");
                    com.yunke.helper.w0.h(1000);
                    return;
                } else {
                    com.yunke.helper.accessibility.n.z0(v0_3);
                    String v6_5 = (p6 + 1);
                    com.yunke.util.j.d("---findPhotoPath---666");
                    com.yunke.helper.w0.h(1300);
                    this.d(v6_5);
                    return;
                }
            }
        }
    }

    private android.view.accessibility.AccessibilityNodeInfo e()
    {
        com.yunke.helper.w0.h(1000);
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
        if (v0_1 == null) {
            com.yunke.util.j.c("wxz", "---clickSendButton------112222---");
            v0_1 = com.yunke.helper.accessibility.n.M("android.widget.Button", "发送(");
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.M("android.widget.Button", "完成(");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("发送");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.T("完成");
            }
            if (v0_1 == null) {
                v0_1 = com.yunke.helper.accessibility.n.M("android.widget.Button", "完成");
            }
        }
        return v0_1;
    }

    public static void f(android.view.accessibility.AccessibilityNodeInfo p7, int p8, int p9, boolean p10, int p11)
    {
        long v0_1 = new StringBuilder();
        v0_1.append("---selectVideo---maxCount");
        v0_1.append(p8);
        v0_1.append("---current:");
        v0_1.append(p9);
        com.yunke.util.j.c("wxz", v0_1.toString());
        if ((p7 != null) && (p7.getChildCount() > 0)) {
            int v2_1 = p9;
            while ((p9 < p7.getChildCount()) && (v2_1 < p8)) {
                int v3_4 = new StringBuilder();
                v3_4.append("---i---");
                v3_4.append(p9);
                com.yunke.util.j.d(v3_4.toString());
                int v3_6 = p7.getChild(p9);
                String v4_2 = new StringBuilder();
                v4_2.append("child.getChildCount()---");
                v4_2.append(v3_6.getChildCount());
                com.yunke.util.j.c("wxz", v4_2.toString());
                if (v3_6.getChildCount() <= 0) {
                    com.yunke.util.j.c("wxz", "---当前child下面没内容--下一个");
                } else {
                    int v6_1;
                    String v4_6 = com.yunke.helper.accessibility.n.N(v3_6, com.yunke.helper.util.WechatUI.ID_VIDEO_DURATION);
                    int v3_8 = com.yunke.helper.accessibility.n.N(v3_6, com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW_ITEM_CHECK_BOX);
                    String v5_4 = new StringBuilder();
                    v5_4.append("---videoDuration---");
                    if (v4_6 == null) {
                        v6_1 = 0;
                    } else {
                        v6_1 = 1;
                    }
                    v5_4.append(v6_1);
                    com.yunke.util.j.c("wxz", v5_4.toString());
                    if (v3_8 != 0) {
                        if ((!p10) || (v4_6 != null)) {
                            if (v3_8.isChecked()) {
                                com.yunke.util.j.c("wxz", "---当前已被选中---");
                            } else {
                                com.yunke.util.j.c("wxz", "---没有被check 才去check");
                                com.yunke.helper.accessibility.n.N0(v3_8);
                                v2_1++;
                                if (com.yunke.helper.task.TaskId.assertTaskId(4)) {
                                    com.yunke.helper.task.data.o0.M(1);
                                    com.yunke.helper.task.data.o0.P();
                                    if (com.yunke.helper.task.data.o0.e() <= 0) {
                                        com.yunke.helper.task.data.x.F(1);
                                    }
                                }
                            }
                        } else {
                            com.yunke.helper.task.TaskId.stop("素材异常，请联系管理员");
                            return;
                        }
                    } else {
                        com.yunke.helper.task.TaskId.stop("素材异常，无法被选中");
                        return;
                    }
                }
                p9++;
            }
            p9 = v2_1;
        }
        if ((p9 >= p8) || (p11 > 5)) {
            String v7_4 = new StringBuilder();
            v7_4.append("currenty:  ");
            v7_4.append(p9);
            com.yunke.util.j.c("wxz", v7_4.toString());
            return;
        } else {
            com.yunke.helper.accessibility.n.z0(p7);
            int v11_1 = (p11 + 1);
            com.yunke.helper.w0.h(1300);
            com.yunke.helper.action.ActionSelectPicFromAlbum.f(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW), p8, p9, p10, v11_1);
            return;
        }
    }

    private void g(android.view.accessibility.AccessibilityNodeInfo p4, int p5, int p6)
    {
        if ((p4 != null) && (p4.getChildCount() > 0)) {
            int v0_1 = 0;
            if (p4.getChild(0).getChildCount() <= 0) {
                p5++;
            }
            while ((v0_1 < p4.getChildCount()) && (p6 > 0)) {
                android.view.accessibility.AccessibilityNodeInfo v1_2 = p4.getChild((p5 + v0_1));
                if (v1_2.getChildCount() > 0) {
                    android.view.accessibility.AccessibilityNodeInfo v1_3 = com.yunke.helper.accessibility.n.N(v1_2, com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW_ITEM_CHECK_BOX);
                    if (v1_3 != null) {
                        if (!v1_3.isChecked()) {
                            com.yunke.helper.accessibility.n.N0(v1_3);
                            p6--;
                        }
                    } else {
                        com.yunke.helper.task.TaskId.stop("素材异常，无法被选中");
                        return;
                    }
                }
                v0_1++;
            }
        }
        return;
    }

    private void h()
    {
        com.yunke.util.j.d("---waiting----");
        com.yunke.helper.w0.h(2000);
        com.yunke.rpa.uni.UiObject v2_3 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v4_1 = v2_3.q("TextView").r0("分别发送给").P(-1);
        com.yunke.rpa.uni.UiObject v3_2 = v2_3.q("TextView").r0("发送给").P(-1);
        com.yunke.rpa.uni.UiObject v2_2 = v2_3.q("Button").n0("发送").P(-1);
        if (((v4_1 == null) && (v3_2 == null)) || (v2_2 == null)) {
            String v0_3 = com.yunke.helper.accessibility.n.I("android.widget.ProgressBar");
            if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) && ((v0_3 != null) || ((com.yunke.helper.accessibility.n.T("请稍候...") != null) || ((com.yunke.helper.accessibility.n.T("正在发送...") != null) || ((com.yunke.helper.accessibility.n.T("正在发送中") != null) || ((com.yunke.helper.accessibility.n.T("正在发送") != null) || (com.yunke.helper.action.WechatCurrentActivity.r()))))))) {
                com.yunke.helper.w0.h(3000);
                this.h();
            }
            if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI")) {
                if ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_OK_BUTTON) == null) && ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TEXT) == null) && (this.e() == null))) {
                    if (com.yunke.helper.action.WechatCurrentActivity.r()) {
                        com.yunke.util.j.d("-------WechatCurrentActivity.isDialogActivity()------");
                    }
                    return;
                } else {
                    com.yunke.util.j.d("--------到了相册界面-----");
                    return;
                }
            } else {
                com.yunke.util.j.d("--------到了群发助手界面-----");
                return;
            }
        } else {
            v2_2.q0();
            com.yunke.helper.w0.h(2000);
            this.h();
            return;
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p11)
    {
        com.yunke.helper.task.data.k.n = 3;
        com.yunke.helper.w0.g();
        int v5 = 0;
        if ((!com.yunke.helper.task.TaskId.assertTaskId(43)) && ((!com.yunke.helper.task.TaskId.assertTaskId(4)) && ((!com.yunke.helper.task.TaskId.assertTaskId(156)) && ((!com.yunke.helper.task.TaskId.assertTaskId(157)) && ((!com.yunke.helper.task.TaskId.assertTaskId(158)) && (!com.yunke.helper.task.TaskId.assertTaskId(35))))))) {
            if ((com.yunke.helper.task.TaskId.assertTaskId(6)) || (com.yunke.helper.task.TaskId.assertTaskId(5))) {
                this.b();
            }
            if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                android.view.accessibility.AccessibilityNodeInfo v6_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW);
                if (!com.yunke.helper.task.TaskId.assertTaskId(4)) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(157)) && (!com.yunke.helper.task.TaskId.assertTaskId(158))) {
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(35)) && ((!com.yunke.helper.task.TaskId.assertTaskId(41)) && ((!com.yunke.helper.task.TaskId.assertTaskId(40)) || (com.yunke.helper.task.data.y0.t() != 0)))) {
                            if (((!com.yunke.helper.task.TaskId.assertTaskId(5)) && (!com.yunke.helper.task.TaskId.assertTaskId(6))) || ((v6_6 == null) || (v6_6.getChildCount() <= 0))) {
                                if (!com.yunke.helper.task.TaskId.assertTaskId(68)) {
                                    if ((!com.yunke.helper.task.TaskId.assertTaskId(84)) && (!com.yunke.helper.task.TaskId.assertTaskId(85))) {
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(120)) {
                                            if (!com.yunke.helper.task.TaskId.assertTaskId(156)) {
                                                if ((v6_6 != null) && (v6_6.getChildCount() >= com.yunke.helper.task.data.y0.t())) {
                                                    com.yunke.helper.task.data.y0.t();
                                                    while (v5 < v6_6.getChildCount()) {
                                                        com.yunke.helper.action.WechatCurrentActivity v11_6 = v6_6.getChild(v5);
                                                        if ((v11_6 != null) && (v11_6.getChildCount() > 0)) {
                                                            com.yunke.helper.action.WechatCurrentActivity v11_7 = com.yunke.helper.accessibility.n.N(v11_6, com.yunke.helper.util.WechatUI.ID_ALBUM_GIRD_VIEW_ITEM_CHECK_BOX);
                                                            if (v11_7 != null) {
                                                                if (!v11_7.isChecked()) {
                                                                    com.yunke.helper.accessibility.n.N0(v11_7);
                                                                    if (!com.yunke.helper.task.data.y0.f()) {
                                                                        com.yunke.helper.w0.h(500);
                                                                    } else {
                                                                        this.c();
                                                                        com.yunke.helper.w0.i();
                                                                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                                                                        return;
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.helper.task.TaskId.stop("素材异常，无法被选中");
                                                                return;
                                                            }
                                                        }
                                                        v5++;
                                                    }
                                                }
                                            } else {
                                                if (v6_6 != null) {
                                                    this.g(v6_6, 0, com.yunke.helper.task.data.g0.g());
                                                    com.yunke.helper.w0.h(500);
                                                    this.c();
                                                    com.yunke.helper.task.data.g0.n(1);
                                                    this.h();
                                                    return;
                                                }
                                            }
                                        } else {
                                            this.g(v6_6, 0, com.yunke.helper.task.data.y0.t());
                                            this.c();
                                            com.yunke.helper.w0.i();
                                            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsUploadUI");
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.action.WechatCurrentActivity v11_15 = com.yunke.helper.task.data.w.m();
                                        if (v11_15 != null) {
                                            this.g(v6_6, v11_15.h(), v11_15.g());
                                            this.c();
                                        }
                                    }
                                } else {
                                    com.yunke.helper.action.ActionSelectPicFromAlbum.f(v6_6, 1, 0, 0, 0);
                                    com.yunke.helper.w0.h(500);
                                    this.c();
                                    com.yunke.helper.task.data.n.e();
                                    this.h();
                                    if ("2".equals(com.yunke.helper.action.LabelSettingMem.l())) {
                                        com.yunke.helper.w0.h(1000);
                                        int v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_LONG_CLICK_COMPLETE);
                                        if (v0_6 != 0) {
                                            com.yunke.helper.accessibility.n.N0(v0_6);
                                            this.h();
                                        }
                                    }
                                    com.yunke.helper.task.TaskId.stop(68);
                                    return;
                                }
                            } else {
                                this.b();
                                com.yunke.helper.action.ActionSelectPicFromAlbum.f(v6_6, com.yunke.helper.task.data.o0.k(), 0, 0, 0);
                                com.yunke.helper.w0.h(500);
                                this.c();
                                if (com.yunke.helper.task.data.o0.k() >= 10) {
                                    com.yunke.helper.w0.h(1500);
                                }
                                this.h();
                                com.yunke.helper.task.data.o0.L(1);
                                return;
                            }
                        } else {
                            com.yunke.helper.action.ActionSelectPicFromAlbum.f(v6_6, 1, 0, com.yunke.helper.task.TaskId.assertTaskId(35), 0);
                            this.c();
                            this.h();
                            return;
                        }
                    } else {
                        com.yunke.helper.action.WechatCurrentActivity v11_22 = com.yunke.helper.task.data.r.e();
                        com.yunke.helper.task.data.r.f();
                        this.g(v6_6, com.yunke.helper.task.data.r.f(), v11_22);
                        com.yunke.helper.task.data.r.a(v11_22);
                        com.yunke.helper.task.data.r.b(v11_22);
                        this.c();
                        this.h();
                        return;
                    }
                } else {
                    if ((v6_6 == null) || (v6_6.getChildCount() <= 0)) {
                        com.yunke.util.j.c("wxz", "SelectPicFromAlbum: nodeInfosById?NUll ...");
                        return;
                    } else {
                        com.yunke.helper.task.data.o0.k();
                        com.yunke.helper.task.data.o0.k();
                        com.yunke.helper.action.ActionSelectPicFromAlbum.f(v6_6, com.yunke.helper.task.data.o0.k(), 0, 0, 0);
                        com.yunke.helper.w0.h(500);
                        this.c();
                        this.h();
                        return;
                    }
                }
            }
        } else {
            this.d(0);
            com.yunke.helper.w0.g();
            if (com.yunke.helper.task.TaskId.get().mCurrentId != -1) {
                this.h();
                this.b();
            }
        }
        return;
    }
}
