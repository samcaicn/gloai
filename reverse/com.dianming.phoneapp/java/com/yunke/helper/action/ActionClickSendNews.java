package com.yunke.helper.action;
public class ActionClickSendNews implements com.yunke.helper.action.Action {

    public ActionClickSendNews()
    {
        return;
    }

    private void b(String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new com.yunke.common.net.request.WxBackUpFriendBody().setWechatAlias(com.yunke.helper.a0.n().o()).setCustomerWechatAlias(p4).setCustomerWechatDetail(p7).setCustomerWechatNickname(p5).setCustomerWechatArea(p6).setCustomerWechatRemark(p8).setCellPhoneWxz(p9).setCustomerWechatLabels(p10));
        com.yunke.common.net.d.with().I0(v0_1).enqueue(new com.yunke.helper.action.ActionClickSendNews$2(this));
        return;
    }

    private static void c(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        com.yunke.helper.a0$i v3_9 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS), "发消息");
        if (v3_9 != null) {
            if (android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) {
                com.yunke.helper.accessibility.n.N0(v3_9);
            } else {
                com.yunke.helper.a0.n().p().O(1);
                com.yunke.helper.w0.h(1500);
                int v0_6 = new android.graphics.Rect();
                v3_9.getBoundsInScreen(v0_6);
                com.yunke.helper.a0$i v3_6 = (com.yunke.common.utils.e0.c(com.yunke.helper.a0.n().p().a()) - 20);
                com.yunke.helper.accessibility.n.S0(((float) com.yunke.helper.accessibility.n.k0((v3_6 - (v3_6 / 5)), v3_6)), ((float) com.yunke.helper.accessibility.n.k0(v0_6.top, v0_6.bottom)));
                com.yunke.helper.w0.h(500);
                com.yunke.helper.a0.n().p().O(0);
                return;
            }
        }
        return;
    }

    private void d()
    {
        com.yunke.helper.w0.j();
        if (com.yunke.helper.accessibility.n.T("语音通话") != null) {
            com.yunke.helper.w0.j();
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS), "发消息"));
            this.d();
        }
        return;
    }

    private boolean e(String p10, String p11, String p12, String p13, String p14)
    {
        if (com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getWechatFriendInformationDao().wechatFriendInfoQueryExists(com.yunke.common.i.d().getUserId(), com.yunke.helper.task.data.h0.H(), p11, p12, p13, p10, p14) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private com.yunke.repository.db.table.WechatFriendInformationModel f(String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11)
    {
        com.yunke.repository.db.table.WechatFriendInformationModel v0_1 = new com.yunke.repository.db.table.WechatFriendInformationModel();
        v0_1.setUserId(com.yunke.common.i.d().getUserId());
        v0_1.setUserWxId(p3);
        v0_1.setFriendWxId(p4);
        v0_1.setFriendDesc(p5);
        v0_1.setFriendNickName(p6);
        v0_1.setFriendArea(p7);
        v0_1.setFriendRemark(p8);
        v0_1.setFriendPhone(p9);
        v0_1.setLabelNames(p10);
        if ((p11 != null) && (!android.text.TextUtils.isEmpty(p11))) {
            Integer v3_4;
            if (!"男".equals(p11)) {
                v3_4 = 2;
            } else {
                v3_4 = 1;
            }
            v0_1.setFriendSex(Integer.valueOf(v3_4));
        }
        return v0_1;
    }

    private void g(String p2, String p3, String p4)
    {
        String v0_1 = new com.yunke.repository.db.table.AddressBookFriendModel();
        v0_1.setFriendArea(p2);
        v0_1.setFriendNickName(p3);
        v0_1.setFriendPhoneRemark(com.yunke.helper.task.data.g.d());
        if ((p4 != null) && (!android.text.TextUtils.isEmpty(p4))) {
            int v2_3;
            if (!"男".equals(p4)) {
                v2_3 = 2;
            } else {
                v2_3 = 1;
            }
            v0_1.setFriendSex(v2_3);
        }
        int v2_5 = new android.content.Intent();
        v2_5.putExtra("address", v0_1);
        v2_5.putExtra("type", 4);
        v2_5.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.WeChatFriendsOperationsService"));
        com.yunke.helper.a0.n().p().a().startService(v2_5);
        return;
    }

    private boolean h(String p5, String p6)
    {
        int v5_3 = java.util.Arrays.asList(p5.split(","));
        String[] v6_1 = p6.split("，");
        int v2 = 0;
        while (v2 < v6_1.length) {
            if (!v5_3.contains(v6_1[v2])) {
                v2++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    private boolean i()
    {
        int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_NAME);
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.A("头像");
        if ((com.yunke.helper.accessibility.n.B("朋友圈个人相册") == null) && ((v0_3 == 0) && (v1_1 == null))) {
            return 0;
        } else {
            return 1;
        }
    }

    private void j(String p3, String p4, String p5)
    {
        if ((!android.text.TextUtils.isEmpty(p3)) && (!android.text.TextUtils.isEmpty(p4))) {
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            v0_3.add(new com.yunke.common.net.request.PhoneRelateWechatBody().customerWechatNickname(p5).cellPhoneWxz(p4).wechatAlias(com.yunke.helper.a0.n().o()).customerWechatAlias(p3));
            com.yunke.common.net.d.with().Y0(v0_3).enqueue(new com.yunke.helper.action.ActionClickSendNews$1(this));
        }
        return;
    }

    private void k(com.yunke.repository.db.table.WechatFriendInformationModel p4)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.putExtra("data", p4);
        v0_1.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.WeChatFriendsOperationsService"));
        com.yunke.helper.a0.n().p().a().startService(v0_1);
        return;
    }

    private com.yunke.repository.db.table.WechatFriendInformationModel l(com.yunke.repository.db.table.WechatFriendInformationModel p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11)
    {
        p2.setUserId(com.yunke.common.i.d().getUserId());
        p2.setUserWxId(p3);
        p2.setFriendWxId(p4);
        p2.setFriendDesc(p5);
        p2.setFriendNickName(p6);
        p2.setFriendArea(p7);
        p2.setFriendRemark(p8);
        p2.setFriendPhone(p9);
        p2.setLabelNames(p10);
        if ((p11 != null) && (!android.text.TextUtils.isEmpty(p11))) {
            Integer v3_4;
            if (!"男".equals(p11)) {
                v3_4 = 2;
            } else {
                v3_4 = 1;
            }
            p2.setFriendSex(Integer.valueOf(v3_4));
        }
        return p2;
    }

    public void a(android.view.accessibility.AccessibilityEvent p35)
    {
        com.yunke.util.j.c("wxz", "到达了好友详情界面");
        com.yunke.helper.w0.h(2000);
        if ((com.yunke.helper.util.g.u(com.yunke.helper.a0.n().p().a())) && (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PERSONAL_INFORMATION_IMAGE_BACKGROUD) != null)) {
            com.yunke.helper.accessibility.n.z0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW));
            com.yunke.helper.w0.h(1300);
        }
        if (this.i()) {
            String v12_1 = 0;
            if ((!com.yunke.helper.task.TaskId.assertTaskId(30)) || (!com.yunke.helper.task.data.h0.U())) {
                if (((!com.yunke.helper.task.TaskId.assertTaskId(6)) || (!com.yunke.helper.task.data.h0.R().booleanValue())) && (((!com.yunke.helper.task.TaskId.assertTaskId(84)) && ((!com.yunke.helper.task.TaskId.assertTaskId(8)) && ((!com.yunke.helper.task.TaskId.assertTaskId(9)) && ((!com.yunke.helper.task.TaskId.assertTaskId(10)) && (!com.yunke.helper.task.TaskId.assertTaskId(67)))))) || (com.yunke.helper.task.data.h0.J()))) {
                    if (com.yunke.helper.task.TaskId.assertTaskId(157)) {
                        com.yunke.helper.task.data.r.i();
                        if (!com.yunke.helper.task.data.h0.J()) {
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        }
                    }
                    if ((com.yunke.helper.task.TaskId.assertTaskId(11)) || (com.yunke.helper.task.TaskId.assertTaskId(31))) {
                        void v0_66 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WEWORK_FRIEND_COMPANY);
                        if ((v0_66 != 0) && (v0_66.isVisibleToUser())) {
                            com.yunke.util.j.c("wxz", "---当前是企业用户，直接返回---");
                            com.yunke.helper.w0.h(1000);
                            com.yunke.helper.task.data.h0.l();
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        }
                    }
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(11)) || (com.yunke.helper.task.data.o.n() == 0)) {
                        long v18 = 500;
                        if ((!com.yunke.helper.task.TaskId.assertTaskId(11)) || (!com.yunke.helper.task.data.h0.R().booleanValue())) {
                            void v0_29;
                            int v33;
                            android.content.Context v6_0;
                            int v31;
                            int v32;
                            if (!com.yunke.helper.task.TaskId.assertTaskId(30)) {
                                if ((!com.yunke.helper.task.TaskId.assertTaskId(45)) && ((!com.yunke.helper.task.TaskId.assertTaskId(78)) && ((!com.yunke.helper.task.TaskId.assertTaskId(54)) && ((!com.yunke.helper.task.TaskId.assertTaskId(128)) && ((!com.yunke.helper.task.TaskId.assertTaskId(129)) && (!com.yunke.helper.task.TaskId.assertTaskId(125))))))) {
                                    v0_29 = this;
                                    v6_0 = "wxz";
                                    p35 = 30;
                                    v31 = 0;
                                    v32 = 6;
                                    v33 = 1;
                                } else {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(54)) {
                                        com.yunke.helper.w0.g();
                                    }
                                    boolean v1_3 = b3.e.f();
                                    boolean v2_0 = b3.e.h();
                                    String v9_0 = b3.e.a();
                                    String v3_0 = b3.e.g();
                                    String v4_0 = b3.e.d();
                                    com.yunke.rpa.capture.ScreenCaptureRequest v25_0 = b3.e.b();
                                    boolean v5_0 = b3.e.e();
                                    android.content.Context v26_0 = v9_0;
                                    String v9_1 = b3.e.c();
                                    if ((!com.yunke.helper.task.TaskId.assertTaskId(78)) || (android.text.TextUtils.isEmpty(v2_0))) {
                                        v0_29 = this;
                                    } else {
                                        v0_29 = this;
                                        String v27_0 = this.e(v1_3, v2_0, v3_0, v4_0, v5_0);
                                        if ((!com.yunke.helper.task.data.h0.q(v2_0)) || (v27_0 != null)) {
                                            com.yunke.helper.w0.i();
                                            com.yunke.helper.task.data.h0.l();
                                            com.yunke.helper.accessibility.n.L0();
                                            return;
                                        } else {
                                            com.yunke.helper.task.data.h0.b(v2_0);
                                        }
                                    }
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(45)) {
                                        p35 = 30;
                                        v31 = 0;
                                        v32 = 6;
                                        v33 = 1;
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(78)) {
                                            v6_0 = "wxz";
                                            String v10_1 = v9_1;
                                            String v9_2 = v25_0;
                                            android.content.Context v7_1 = v5_0;
                                            boolean v5_1 = v26_0;
                                            if (!com.yunke.helper.task.TaskId.assertTaskId(54)) {
                                                if ((!com.yunke.helper.task.TaskId.assertTaskId(128)) && (!com.yunke.helper.task.TaskId.assertTaskId(129))) {
                                                    if (com.yunke.helper.task.TaskId.assertTaskId(125)) {
                                                        if (android.text.TextUtils.isEmpty(v2_0)) {
                                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
                                                            return;
                                                        } else {
                                                            String v3_1 = v2_0;
                                                            boolean v1_7 = v0_29.l(new com.yunke.repository.db.table.WechatFriendInformationModel(), com.yunke.helper.task.data.g.o(), v3_1, v9_2, v1_3, v5_1, v7_1, v3_0, v4_0, v10_1);
                                                            boolean v2_2 = v3_1;
                                                            v1_7.setChannel(Integer.valueOf(2));
                                                            v0_29.k(v1_7);
                                                            boolean v1_9 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_HEARD_IMAGE);
                                                            if (v1_9) {
                                                                String v3_4 = new android.graphics.Rect();
                                                                v1_9.getBoundsInScreen(v3_4);
                                                                if (!android.text.TextUtils.isEmpty(v2_2)) {
                                                                    boolean v1_11 = com.yunke.util.LogUtils.a;
                                                                    String v4_3 = new StringBuilder();
                                                                    v4_3.append("-------------截屏222 微信 微信id");
                                                                    v4_3.append(v2_2);
                                                                    v4_3.append("rect =");
                                                                    v4_3.append(v3_4.top);
                                                                    v4_3.append(" ");
                                                                    v4_3.append(v3_4.right);
                                                                    v4_3.append(" ");
                                                                    v4_3.append(v3_4.bottom);
                                                                    v4_3.append(" ");
                                                                    v4_3.append(v3_4.left);
                                                                    v1_11.c(v4_3.toString());
                                                                    String v4_5 = com.yunke.rpa.capture.ScreenCaptureRequest.b;
                                                                    if (v4_5.a().i(com.yunke.helper.a0.n().p().a())) {
                                                                        v1_11.c("-------------截屏222 微信");
                                                                        v4_5.a().g(com.yunke.helper.a0.n().p().a(), com.yunke.common.i.d().getUserId(), com.yunke.helper.task.data.g.o(), v2_2, v3_4);
                                                                    }
                                                                    com.yunke.helper.w0.h(1500);
                                                                }
                                                            }
                                                            com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getAddressBookFriendDao().addressBookFriendDelete(com.yunke.helper.task.data.o0.c(), com.yunke.helper.task.data.o0.j());
                                                            if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                                                                return;
                                                            } else {
                                                                com.yunke.helper.accessibility.n.L0();
                                                                com.yunke.helper.task.TaskId.stop();
                                                                return;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    android.content.Context v7_2 = v5_1;
                                                    boolean v5_9 = v7_1;
                                                    if ((!v2_0) || (android.text.TextUtils.isEmpty(v2_0))) {
                                                        if (!com.yunke.helper.task.TaskId.assertTaskId(129)) {
                                                            if (com.yunke.helper.task.TaskId.assertTaskId(128)) {
                                                                com.yunke.helper.task.data.g.c();
                                                                com.yunke.helper.task.data.g.b(v1_3);
                                                                com.yunke.helper.accessibility.n.L0();
                                                                return;
                                                            }
                                                        } else {
                                                            v0_29.g(v7_2, v1_3, v10_1);
                                                            String v3_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_HEARD_IMAGE);
                                                            String v4_6 = com.yunke.helper.task.data.g.d();
                                                            if (v3_8 != null) {
                                                                boolean v5_12 = new android.graphics.Rect();
                                                                v3_8.getBoundsInScreen(v5_12);
                                                                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.g.d())) {
                                                                    String v3_11 = com.yunke.util.LogUtils.a;
                                                                    android.content.Context v6_7 = new StringBuilder();
                                                                    v6_7.append("-------------截屏222 微信 微信id");
                                                                    v6_7.append(v2_0);
                                                                    v6_7.append("rect =");
                                                                    v6_7.append(v5_12.top);
                                                                    v6_7.append(" ");
                                                                    v6_7.append(v5_12.right);
                                                                    v6_7.append(" ");
                                                                    v6_7.append(v5_12.bottom);
                                                                    v6_7.append(" ");
                                                                    v6_7.append(v5_12.left);
                                                                    v3_11.c(v6_7.toString());
                                                                    boolean v2_13 = com.yunke.rpa.capture.ScreenCaptureRequest.b;
                                                                    if (v2_13.a().i(com.yunke.helper.a0.n().p().a())) {
                                                                        v3_11.c("-------------截屏222 微信");
                                                                        v2_13.a().c(com.yunke.helper.a0.n().p().a(), v4_6, v1_3, v5_12);
                                                                    }
                                                                    com.yunke.helper.w0.h(1500);
                                                                }
                                                            }
                                                            com.yunke.helper.task.data.g.c();
                                                            if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                                                                return;
                                                            } else {
                                                                com.yunke.helper.accessibility.n.L0();
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        if (!v0_29.e(v1_3, v2_0, v3_0, v4_0, v5_9)) {
                                                            android.content.Context v6_12;
                                                            boolean v1_23 = this.f(com.yunke.helper.task.data.g.o(), v2_0, v9_2, v1_3, v7_2, v5_9, v3_0, v4_0, v10_1);
                                                            if (!com.yunke.helper.task.TaskId.assertTaskId(128)) {
                                                                v6_12 = 2;
                                                            } else {
                                                                v6_12 = 1;
                                                            }
                                                            v1_23.setChannel(Integer.valueOf(v6_12));
                                                            v1_23.setFriendPhoneRemark(com.yunke.helper.task.data.g.d());
                                                            this.k(v1_23);
                                                        }
                                                        com.yunke.helper.task.data.g.c();
                                                        boolean v1_25 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_HEARD_IMAGE);
                                                        if (v1_25) {
                                                            String v3_20 = new android.graphics.Rect();
                                                            v1_25.getBoundsInScreen(v3_20);
                                                            if (!android.text.TextUtils.isEmpty(v2_0)) {
                                                                boolean v1_27 = com.yunke.util.LogUtils.a;
                                                                String v4_9 = new StringBuilder();
                                                                v4_9.append("-------------截屏222 微信 微信id");
                                                                v4_9.append(v2_0);
                                                                v4_9.append("rect =");
                                                                v4_9.append(v3_20.top);
                                                                v4_9.append(" ");
                                                                v4_9.append(v3_20.right);
                                                                v4_9.append(" ");
                                                                v4_9.append(v3_20.bottom);
                                                                v4_9.append(" ");
                                                                v4_9.append(v3_20.left);
                                                                v1_27.c(v4_9.toString());
                                                                String v4_11 = com.yunke.rpa.capture.ScreenCaptureRequest.b;
                                                                if (v4_11.a().i(com.yunke.helper.a0.n().p().a())) {
                                                                    v1_27.c("-------------截屏222 微信");
                                                                    v4_11.a().g(com.yunke.helper.a0.n().p().a(), com.yunke.common.i.d().getUserId(), com.yunke.helper.task.data.g.o(), v2_0, v3_20);
                                                                }
                                                            }
                                                            com.yunke.helper.w0.h(1500);
                                                        }
                                                        if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                                                            return;
                                                        } else {
                                                            if ((com.yunke.helper.task.TaskId.assertTaskId(128)) && (com.yunke.helper.task.data.g.s())) {
                                                                com.yunke.helper.task.data.g.E(1);
                                                            }
                                                            com.yunke.helper.accessibility.n.L0();
                                                            return;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WEWORK_FRIEND_COMPANY) == null) {
                                                    if ((com.yunke.helper.accessibility.n.L0()) && (!android.text.TextUtils.isEmpty(v2_0))) {
                                                        com.yunke.helper.task.data.p.c = v1_3;
                                                        com.yunke.helper.task.data.p.d = v2_0;
                                                        com.yunke.helper.task.data.p.e = v5_1;
                                                        com.yunke.helper.task.data.p.f = v9_2;
                                                        com.yunke.helper.task.data.p.g = v3_0;
                                                        com.yunke.helper.task.data.p.h = v4_0;
                                                        com.yunke.helper.task.data.p.a = 1;
                                                        return;
                                                    }
                                                } else {
                                                    com.yunke.helper.accessibility.n.L0();
                                                    com.yunke.helper.w0.h(500);
                                                    com.yunke.helper.accessibility.n.L0();
                                                    com.yunke.helper.task.TaskId.stop("暂不支持企业微信好友");
                                                    return;
                                                }
                                            }
                                        } else {
                                            if ((com.yunke.common.i.d() != null) && ((android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())) && (!com.yunke.common.utils.b0.n()))) {
                                                com.yunke.helper.task.TaskId.get();
                                                int vtmp142 = com.yunke.helper.task.data.n.j();
                                                if (com.yunke.helper.task.TaskId.get().mExperienceCount <= com.yunke.helper.task.data.n.j()) {
                                                    com.yunke.helper.task.TaskId.stop("今天的免费体验次数已经达到上限，开通会员可享受更多次数");
                                                    return;
                                                }
                                            }
                                            if (!android.text.TextUtils.isEmpty(v2_0)) {
                                                boolean v1_37 = v0_29.f(com.yunke.helper.task.data.h0.H(), v2_0, v25_0, v1_3, v26_0, v5_0, v3_0, v4_0, v9_1);
                                                v1_37.setChannel(Integer.valueOf(0));
                                                v0_29 = v0_29.k(v1_37);
                                                com.yunke.helper.w0.g();
                                                boolean v1_39 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_HEARD_IMAGE);
                                                if (v1_39) {
                                                    String v3_24 = new android.graphics.Rect();
                                                    v1_39.getBoundsInScreen(v3_24);
                                                    if (!android.text.TextUtils.isEmpty(v2_0)) {
                                                        boolean v1_41 = com.yunke.util.LogUtils.a;
                                                        String v4_14 = new StringBuilder();
                                                        v4_14.append("-------------截屏222 微信 微信id");
                                                        v4_14.append(v2_0);
                                                        v4_14.append("rect =");
                                                        v4_14.append(v3_24.top);
                                                        v4_14.append(" ");
                                                        v4_14.append(v3_24.right);
                                                        v4_14.append(" ");
                                                        v4_14.append(v3_24.bottom);
                                                        v4_14.append(" ");
                                                        v4_14.append(v3_24.left);
                                                        v1_41.c(v4_14.toString());
                                                        String v4_16 = com.yunke.rpa.capture.ScreenCaptureRequest.b;
                                                        if (v4_16.a().i(com.yunke.helper.a0.n().p().a())) {
                                                            v1_41.c("-------------截屏222 微信");
                                                            v4_16.a().g(com.yunke.helper.a0.n().p().a(), com.yunke.common.i.d().getUserId(), com.yunke.helper.task.data.h0.H(), v2_0, v3_24);
                                                        }
                                                        com.yunke.helper.w0.h(1500);
                                                    }
                                                }
                                                boolean v1_45 = com.yunke.helper.task.data.h0.B();
                                                if (v1_45) {
                                                    boolean v2_16 = com.yunke.helper.a0.n().p();
                                                    String v3_26 = new StringBuilder();
                                                    v3_26.append("正在同步好友请勿操作微信！\n已成功同步");
                                                    v3_26.append(v1_45);
                                                    v3_26.append("个好友，请耐心等待");
                                                    v2_16.c0(v3_26.toString());
                                                }
                                            }
                                            com.yunke.helper.task.data.n.e();
                                            com.yunke.helper.task.data.h0.f();
                                            v6_0 = "wxz";
                                        }
                                    } else {
                                        v0_29 = v0_29.j(v2_0, v3_0, v1_3);
                                        v6_0 = "wxz";
                                        p35 = 30;
                                        v31 = 0;
                                        v32 = 6;
                                        v33 = 1;
                                    }
                                    com.yunke.helper.task.data.h0.l();
                                    if ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) && (com.yunke.helper.task.TaskId.get().mCurrentId > 0)) {
                                        com.yunke.helper.accessibility.n.L0();
                                    }
                                }
                            } else {
                                if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.E())) || (com.yunke.helper.task.data.b.k())) {
                                    if (com.yunke.helper.task.data.b.T()) {
                                        void v0_56 = b3.e.e();
                                        if ((!android.text.TextUtils.isEmpty(v0_56)) && (!com.yunke.helper.task.data.h0.m(v0_56))) {
                                            com.yunke.helper.task.data.h0.b(v0_56);
                                        }
                                        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.Z())) {
                                        } else {
                                            com.yunke.helper.accessibility.n.L0();
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                    void v0_69 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE).iterator();
                                    while (v0_69.hasNext()) {
                                        boolean v2_24 = ((android.view.accessibility.AccessibilityNodeInfo) v0_69.next());
                                        if ("设置备注和标签".equals(com.yunke.helper.accessibility.n.g0(v2_24))) {
                                            com.yunke.helper.accessibility.n.N0(v2_24);
                                            return;
                                        }
                                        return;
                                    }
                                    void v0_70 = com.yunke.helper.util.h.m();
                                    if (v0_70 == 0) {
                                        void v0_71 = com.yunke.helper.accessibility.n.T("设置备注和标签");
                                        if (v0_71 == 0) {
                                            void v0_73 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_DESPRATION);
                                            if (v0_73 != 0) {
                                                com.yunke.helper.accessibility.n.V0(v0_73);
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.accessibility.n.N0(v0_71);
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.accessibility.n.N0(v0_70);
                                        return;
                                    }
                                    return;
                                }
                            }
                            if ((!com.yunke.helper.task.TaskId.assertTaskId(45)) && ((!com.yunke.helper.task.TaskId.assertTaskId(78)) && (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")))) {
                                com.yunke.util.j.c(v6_0, "准备了---");
                                com.yunke.helper.w0.g();
                                if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_SEND_INFO) == null) {
                                    com.yunke.util.j.c(v6_0, "发消息按钮未找到---准备返回");
                                    com.yunke.helper.accessibility.n.L0();
                                    com.yunke.helper.task.data.h0.l();
                                } else {
                                    boolean v1_63 = com.yunke.helper.util.h.m();
                                    boolean v2_17 = com.yunke.helper.accessibility.n.g0(v1_63);
                                    if ((!"2".equals(com.yunke.helper.task.data.h0.r())) || ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.v())) || ((android.text.TextUtils.isEmpty(v2_17)) || (!v0_29.h(com.yunke.helper.task.data.h0.v(), v2_17))))) {
                                        if ((!com.yunke.helper.task.TaskId.assertTaskId(11)) || ((!v1_63) || ((android.text.TextUtils.isEmpty(v2_17)) || ((com.yunke.helper.task.data.h0.v() == null) || (!v0_29.h(com.yunke.helper.task.data.h0.v(), v2_17)))))) {
                                            if (com.yunke.helper.task.TaskId.assertTaskId(p35)) {
                                                com.yunke.helper.task.data.h0.p0(v33);
                                            }
                                            if (com.yunke.helper.task.TaskId.assertTaskId(v32)) {
                                                if (com.yunke.helper.task.data.h0.X()) {
                                                    com.yunke.helper.task.data.h0.v0(v33);
                                                }
                                                com.yunke.helper.task.data.o0.L(v31);
                                                com.yunke.helper.task.data.o0.N(v31);
                                            }
                                            if ((!com.yunke.helper.task.TaskId.assertTaskId(11)) && (!com.yunke.helper.task.TaskId.assertTaskId(p35))) {
                                                if (com.yunke.helper.task.TaskId.assertTaskId(9)) {
                                                    boolean v1_74 = b3.e.h();
                                                    boolean v2_18 = b3.e.f();
                                                    String v3_35 = b3.e.e();
                                                    if (((!android.text.TextUtils.isEmpty(v1_74)) && (v1_74.equals(com.yunke.helper.task.data.h0.Z()))) || (((!android.text.TextUtils.isEmpty(v2_18)) && (v2_18.equals(com.yunke.helper.task.data.h0.Z()))) || ((!android.text.TextUtils.isEmpty(v3_35)) && (v3_35.equals(com.yunke.helper.task.data.h0.Z()))))) {
                                                        com.yunke.helper.accessibility.n.L0();
                                                        com.yunke.helper.task.data.h0.l();
                                                        return;
                                                    }
                                                }
                                                com.yunke.helper.w0.i();
                                                boolean v1_84 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS), "发消息");
                                                if (!v1_84) {
                                                    com.yunke.util.j.c(v6_0, "i点击失败后 只关闭不return。然后走下面的发消息-----");
                                                } else {
                                                    com.yunke.util.j.c(v6_0, "insert send message realm...---点击成功");
                                                    if (!com.yunke.helper.task.TaskId.assertTaskId(v32)) {
                                                        com.yunke.helper.accessibility.n.N0(v1_84);
                                                    } else {
                                                        com.yunke.helper.action.ActionClickSendNews.c(v1_84);
                                                    }
                                                    if (com.yunke.helper.task.TaskId.assertTaskId(84)) {
                                                        return;
                                                    } else {
                                                        com.yunke.helper.task.data.n.e();
                                                        return;
                                                    }
                                                }
                                            }
                                            if (com.yunke.helper.accessibility.n.T("视频号") != null) {
                                                v18 = 1500;
                                            }
                                            com.yunke.helper.w0.h(v18);
                                            com.yunke.util.j.c(v6_0, "点击发消息了???????");
                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CONTACT_SEND_INFO);
                                            v0_29.d();
                                            if (!com.yunke.helper.task.TaskId.assertTaskId(11)) {
                                                com.yunke.helper.task.data.n.e();
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.accessibility.n.L0();
                                            com.yunke.helper.task.data.h0.l();
                                            return;
                                        }
                                    } else {
                                        com.yunke.helper.accessibility.n.L0();
                                        com.yunke.helper.task.data.h0.l();
                                        return;
                                    }
                                }
                            }
                        } else {
                            com.yunke.helper.w0.h(500);
                            com.yunke.helper.accessibility.n.L0();
                            return;
                        }
                    } else {
                        com.yunke.helper.task.data.o.n();
                        if (com.yunke.helper.task.data.o.n() != 1) {
                            if (com.yunke.helper.task.data.o.n() != 2) {
                            } else {
                                com.yunke.helper.accessibility.n.L0();
                                return;
                            }
                        } else {
                            if (!com.yunke.helper.task.data.o.A()) {
                                void v0_77 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
                                boolean v2_26 = com.yunke.helper.accessibility.n.S(v0_77, "描述");
                                com.yunke.helper.task.data.n.c();
                                if (v2_26) {
                                    if ((v2_26.getParent() != null) && (v2_26.getParent().getParent() != null)) {
                                        com.yunke.helper.accessibility.n.N0(v2_26.getParent().getParent());
                                        return;
                                    }
                                    return;
                                }
                                while ((v0_77 != 0) && (v12_1 < v0_77.getChildCount())) {
                                    boolean v2_31 = v0_77.getChild(v12_1);
                                    String v3_41 = com.yunke.helper.accessibility.n.D(v2_31, "android.widget.TextView");
                                    if (!v3_41.isEmpty()) {
                                        String v3_42 = v3_41.iterator();
                                        while (v3_42.hasNext()) {
                                            String v4_28 = com.yunke.helper.accessibility.n.g0(((android.view.accessibility.AccessibilityNodeInfo) v3_42.next()));
                                            if ((!android.text.TextUtils.isEmpty(v4_28)) && (("标签".equals(v4_28)) || (("描述".equals(v4_28)) || (("设置备注和标签".equals(v4_28)) || (v4_28.contains("资料")))))) {
                                                com.yunke.helper.accessibility.n.N0(v2_31);
                                                return;
                                            }
                                        }
                                    }
                                    v12_1++;
                                }
                                void v0_81 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE).iterator();
                                while (v0_81.hasNext()) {
                                    boolean v2_30 = ((android.view.accessibility.AccessibilityNodeInfo) v0_81.next());
                                    String v3_38 = com.yunke.helper.accessibility.n.g0(v2_30);
                                    if ((!android.text.TextUtils.isEmpty(v3_38)) && (("设置备注和标签".equals(v3_38)) || (v3_38.contains("资料")))) {
                                        com.yunke.helper.accessibility.n.N0(v2_30);
                                        return;
                                    }
                                }
                                com.yunke.helper.util.h.g();
                                return;
                            } else {
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                                com.yunke.helper.task.data.n.c();
                                return;
                            }
                        }
                    }
                    return;
                } else {
                    if (com.yunke.helper.task.data.h0.X()) {
                        com.yunke.helper.task.data.h0.v0(1);
                    }
                    com.yunke.helper.task.data.o0.L(0);
                    com.yunke.helper.task.data.o0.N(0);
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            } else {
                com.yunke.helper.task.data.h0.w0(0);
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        } else {
            com.yunke.util.j.c("wxz", "重复进入，直接return");
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.label.ui.ContactLabelEditUI")) {
                com.yunke.util.j.d("当前UI_LABLE_FRIEND_NAME界面");
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.label.ui.ContactLabelEditUI");
            }
            return;
        }
    }
}
