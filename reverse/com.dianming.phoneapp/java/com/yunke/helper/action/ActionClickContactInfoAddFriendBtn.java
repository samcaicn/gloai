package com.yunke.helper.action;
public class ActionClickContactInfoAddFriendBtn implements com.yunke.helper.action.Action {

    public ActionClickContactInfoAddFriendBtn()
    {
        return;
    }

    private static void b(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        if (p3 != null) {
            com.yunke.helper.a0.n().p().O(1);
            com.yunke.helper.w0.h(1500);
            int v0_0 = new android.graphics.Rect();
            p3.getBoundsInScreen(v0_0);
            com.yunke.helper.a0$i v3_5 = (com.yunke.common.utils.e0.c(com.yunke.helper.a0.n().p().a()) - 20);
            com.yunke.helper.accessibility.n.S0(((float) com.yunke.helper.accessibility.n.k0((v3_5 - (v3_5 / 5)), v3_5)), ((float) com.yunke.helper.accessibility.n.k0(v0_0.top, v0_0.bottom)));
            com.yunke.helper.w0.h(500);
            com.yunke.helper.a0.n().p().O(0);
        }
        return;
    }

    private static void c(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        com.yunke.util.j.c("wxz", "clickAddBtnToX  ");
        if (p3 != 0) {
            if (!"1".equals(com.yunke.helper.task.data.a.t())) {
                com.yunke.util.j.c("wxz", "clickAddBtnToX  22222");
                com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.b(p3);
            } else {
                com.yunke.util.j.c("wxz", "clickAddBtnToX  11111");
                String v0_4 = new android.graphics.Rect();
                p3.getBoundsInScreen(v0_4);
                float v3_4 = com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a());
                com.yunke.helper.accessibility.n.T0(((float) com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.f((v3_4 - (v3_4 / 8)), v3_4)), ((float) com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.f(v0_4.top, v0_4.bottom)), 100);
                return;
            }
        }
        return;
    }

    private static void d()
    {
        com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getPhoneAddressBookDao().phoneAddressBookQueryUpdate(2, com.yunke.helper.task.data.m.b().getPhone(), new java.util.Date());
        com.yunke.helper.task.data.n.q();
        com.yunke.helper.task.data.m.p();
        com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
        return;
    }

    private static com.yunke.common.net.request.wechat.SaveRefTaskBody e(String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11)
    {
        com.yunke.common.net.request.wechat.SaveRefTaskBody v0_1 = new com.yunke.common.net.request.wechat.SaveRefTaskBody();
        com.yunke.common.net.request.wechat.UserInfoBody v1_1 = new com.yunke.common.net.request.wechat.UserInfoBody();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        if ((p4) && (!android.text.TextUtils.isEmpty(p4))) {
            boolean v4_3;
            if (!"男".equals(p4)) {
                v4_3 = "2";
            } else {
                v4_3 = "1";
            }
            v1_1.setGender(v4_3);
        }
        if ((p5 != null) && (!android.text.TextUtils.isEmpty(p5))) {
            v1_1.setRegion(p5);
        }
        v1_1.setFriendNickName(p6);
        if ((p7 != null) && (!android.text.TextUtils.isEmpty(p7))) {
            v1_1.setFriendAlias(p7);
        }
        if ((p8 != null) && (!android.text.TextUtils.isEmpty(p8))) {
            v1_1.setFriendPhone(p8);
        }
        v1_1.setTaskFrom(com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.g());
        if (android.text.TextUtils.isEmpty(p10)) {
            p10 = "";
        }
        v1_1.setPin(p10);
        if (android.text.TextUtils.isEmpty(p11)) {
            p11 = "";
        }
        v1_1.setProductType(p11);
        v2_1.add(v1_1);
        if (com.yunke.common.i.d() != null) {
            boolean v4_12 = com.yunke.common.i.d().getUserId();
            String v5_3 = com.yunke.common.i.d().getUserCompanyId();
            if ((android.text.TextUtils.isEmpty(v4_12)) || (android.text.TextUtils.isEmpty(v5_3))) {
                String v6_3 = com.yunke.common.utils.b0.a();
                if (android.text.TextUtils.isEmpty(v4_12)) {
                    com.yunke.util.j.c("wxz", "微信上传------getUserId异常NULL");
                    v4_12 = v6_3.getUserId();
                }
                if (android.text.TextUtils.isEmpty(v5_3)) {
                    com.yunke.util.j.c("wxz", "微信上传------getUserCompanyId异常NULL");
                    v5_3 = v6_3.getCompanyCode();
                }
                StringBuilder v7_4 = new StringBuilder();
                v7_4.append("微信上传------appUser:  ");
                v7_4.append(v6_3.getUserId());
                v7_4.append("   ");
                v7_4.append(v6_3.getCompanyCode());
                com.yunke.util.j.c("wxz", v7_4.toString());
            }
            v0_1.setUserId(v4_12);
            v0_1.setCompanyCode(v5_3);
            if ((p9 != null) && (!android.text.TextUtils.isEmpty(p9))) {
                v0_1.setWxAlias(p9);
            }
            v0_1.setTasks(v2_1);
        }
        return v0_1;
    }

    private static int f(int p1, int p2)
    {
        return (new java.util.Random().nextInt((p2 - p1)) + p1);
    }

    private static String g()
    {
        String v0_7;
        if (!com.yunke.helper.task.TaskId.assertTaskId(58)) {
            if ((!com.yunke.helper.task.TaskId.assertTaskId(91)) && ((!com.yunke.helper.task.TaskId.assertTaskId(2)) && (!com.yunke.helper.task.TaskId.assertTaskId(111)))) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(127)) {
                    v0_7 = "";
                } else {
                    v0_7 = "wxz-关联好友任务";
                }
            } else {
                v0_7 = "wxz-挂机加人";
            }
        } else {
            v0_7 = "wxz-加人任务";
        }
        String v1_1 = new StringBuilder();
        v1_1.append("getSource  ");
        v1_1.append(v0_7);
        com.yunke.util.j.c("wxz", v1_1.toString());
        return v0_7;
    }

    private static boolean h(boolean p16, boolean p17, android.view.accessibility.AccessibilityNodeInfo p18, boolean p19)
    {
        com.yunke.util.j.c("wxz", "微信上传----8pushWeChat");
        if ((p16) && (p18 != null)) {
            String v2_34 = com.yunke.helper.accessibility.n.g0(p18);
            String v5 = "";
            if (!"添加到通讯录".equals(v2_34)) {
                if ("发消息".equals(v2_34)) {
                    com.yunke.common.net.request.wechat.SaveRefTaskBody v1_29;
                    com.yunke.util.j.c("wxz", "这个人是好友");
                    String v7_1 = b3.e.c();
                    String v8_2 = b3.e.a();
                    String v9_2 = b3.e.f();
                    int v10_2 = b3.e.h();
                    com.yunke.common.net.request.wechat.SaveRefTaskBody v1_19 = new StringBuilder();
                    v1_19.append("获取到的昵称3：");
                    v1_19.append(v9_2);
                    com.yunke.util.j.d(v1_19.toString());
                    com.yunke.common.net.request.wechat.SaveRefTaskBody v1_22 = new StringBuilder();
                    v1_22.append("获取到的地区3：");
                    v1_22.append(v8_2);
                    com.yunke.util.j.d(v1_22.toString());
                    com.yunke.common.net.request.wechat.SaveRefTaskBody v1_25 = new StringBuilder();
                    v1_25.append("获取到的微信号3：");
                    v1_25.append(v10_2);
                    com.yunke.util.j.d(v1_25.toString());
                    if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                        v1_29 = com.yunke.helper.task.data.a.u().getFriendKey();
                    } else {
                        v1_29 = com.yunke.helper.task.data.k.b;
                    }
                    String v11_2 = v1_29;
                    String v13_2;
                    if (!com.yunke.helper.task.TaskId.assertTaskId(91)) {
                        v13_2 = "";
                    } else {
                        v13_2 = com.yunke.helper.task.data.a.o();
                    }
                    if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                        v5 = com.yunke.helper.task.data.a.w();
                    }
                    com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.i(com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.e(v7_1, v8_2, v9_2, v10_2, v11_2, 0, v13_2, v5), 0);
                }
            } else {
                if ((com.yunke.helper.task.TaskId.assertTaskId(91)) || (com.yunke.helper.task.TaskId.assertTaskId(111))) {
                    com.yunke.util.j.c("wxz", "这个人非好友");
                }
                if (!com.yunke.helper.util.g.f(com.yunke.helper.a0.n().p().a())) {
                    if (((!com.yunke.helper.task.TaskId.assertTaskId(91)) && ((!com.yunke.helper.task.TaskId.assertTaskId(111)) && (!com.yunke.helper.task.TaskId.assertTaskId(113)))) || (!com.yunke.helper.util.g.M(com.yunke.helper.a0.n().p().a()))) {
                        if (p17) {
                            if (p19) {
                                com.yunke.common.net.request.wechat.SaveRefTaskBody v1_2;
                                com.yunke.util.j.c("wxz", "微信上传----已经获取数据返回回来了");
                                String v7_0 = b3.e.c();
                                String v8_0 = b3.e.a();
                                if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                                    v1_2 = com.yunke.helper.task.data.a.s();
                                } else {
                                    v1_2 = com.yunke.helper.task.data.k.n();
                                }
                                com.yunke.common.net.request.wechat.SaveRefTaskBody v1_12;
                                String v9_0 = v1_2.getFriendNickName();
                                com.yunke.common.net.request.wechat.SaveRefTaskBody v1_5 = new StringBuilder();
                                v1_5.append("获取到的昵称2：");
                                v1_5.append(v9_0);
                                com.yunke.util.j.d(v1_5.toString());
                                com.yunke.common.net.request.wechat.SaveRefTaskBody v1_8 = new StringBuilder();
                                v1_8.append("获取到的地区2：");
                                v1_8.append(v8_0);
                                com.yunke.util.j.d(v1_8.toString());
                                if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                                    v1_12 = com.yunke.helper.task.data.a.u().getFriendKey();
                                } else {
                                    v1_12 = com.yunke.helper.task.data.k.b;
                                }
                                String v11_0 = v1_12;
                                String v13_0;
                                if (!com.yunke.helper.task.TaskId.assertTaskId(91)) {
                                    v13_0 = "";
                                } else {
                                    v13_0 = com.yunke.helper.task.data.a.o();
                                }
                                if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                                    v5 = com.yunke.helper.task.data.a.w();
                                }
                                com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.i(com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.e(v7_0, v8_0, v9_0, 0, v11_0, 0, v13_0, v5), 0);
                            }
                        } else {
                            com.yunke.util.j.c("wxz", "微信上传----还未获取数据");
                            String v2_14 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE), "设置备注和标签");
                            if (v2_14 == null) {
                                com.yunke.util.j.c("wxz", "微信上传 --------获取设置备注和标签失败");
                            } else {
                                com.yunke.helper.accessibility.n.N0(v2_14);
                                com.yunke.util.j.c("wxz", "微信上传----点击了设置备注和标签");
                                if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                                    com.yunke.helper.task.data.a.a0(new com.yunke.common.net.request.wechat.UserInfoBody());
                                } else {
                                    com.yunke.helper.task.data.k.P(new com.yunke.common.net.request.wechat.UserInfoBody());
                                }
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.ModRemarkNameUI");
                                return 1;
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                    if (!p17) {
                        String v2_25;
                        String v8_1 = b3.e.c();
                        String v9_1 = b3.e.a();
                        int v10_1 = b3.e.f();
                        String v2_18 = new StringBuilder();
                        v2_18.append("获取到的昵称1：");
                        v2_18.append(v10_1);
                        com.yunke.util.j.d(v2_18.toString());
                        String v2_21 = new StringBuilder();
                        v2_21.append("获取到的地区1：");
                        v2_21.append(v9_1);
                        com.yunke.util.j.d(v2_21.toString());
                        if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                            v2_25 = com.yunke.helper.task.data.a.u().getFriendKey();
                        } else {
                            v2_25 = com.yunke.helper.task.data.k.b;
                        }
                        int v12_1 = v2_25;
                        String v14_1;
                        if (!com.yunke.helper.task.TaskId.assertTaskId(91)) {
                            v14_1 = "";
                        } else {
                            v14_1 = com.yunke.helper.task.data.a.o();
                        }
                        if (com.yunke.helper.task.TaskId.assertTaskId(91)) {
                            v5 = com.yunke.helper.task.data.a.w();
                        }
                        String v2_29 = com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.e(v8_1, v9_1, v10_1, 0, v12_1, 0, v14_1, v5);
                        String v3_6 = new StringBuilder();
                        v3_6.append("微信上传----TaskId:");
                        v3_6.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                        v3_6.append("body----- ");
                        v3_6.append(new com.google.gson.Gson().toJson(v2_29));
                        com.yunke.util.j.c("wxz", v3_6.toString());
                        com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.i(v2_29, 0);
                        com.yunke.helper.task.data.a.j0(1);
                        com.yunke.util.j.c("wxz", "微信上传----8018版本之上，直接上传不去点击设置备注和标签");
                    }
                    return 0;
                }
            }
        }
        return 0;
    }

    private static void i(com.yunke.common.net.request.wechat.SaveRefTaskBody p6, boolean p7)
    {
        com.yunke.helper.action.ActionClickContactInfoAddFriendBtn$1 v0_1 = new StringBuilder();
        v0_1.append("saveRefTaskBody:  ");
        v0_1.append(com.yunke.util.GsonUtils.a.d(p6));
        com.yunke.util.j.c("wxz", v0_1.toString());
        if ((com.yunke.helper.task.TaskId.get().mTaskKey != null) && (p7 != null)) {
            String v3_3;
            String v2_0 = 0;
            com.yunke.helper.action.ActionClickContactInfoAddFriendBtn$1 v0_7 = ((com.yunke.common.net.request.wechat.UserInfoBody) p6.getTasks().get(0)).getFriendPhone();
            if ((com.yunke.helper.task.data.v0.i() == null) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.v0.i()))) {
                v3_3 = "";
            } else {
                v3_3 = com.yunke.helper.task.data.v0.i();
            }
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("微信关联准备上传..........: friendPhone= ");
            if (v0_7 != null) {
                v2_0 = 1;
            }
            v4_1.append(v2_0);
            v4_1.append(" isMobileNO=");
            v4_1.append(com.yunke.common.utils.g.i(v0_7));
            v4_1.append(" weChatBaseUrl=");
            v4_1.append(com.yunke.common.net.d.g());
            com.yunke.util.j.c("wxz", v4_1.toString());
            if ((v0_7 == null) || (!com.yunke.common.utils.g.i(v0_7))) {
                p6.toString();
                return;
            } else {
                com.yunke.helper.action.ActionClickContactInfoAddFriendBtn$1 v0_10 = new StringBuilder();
                v0_10.append("微信关联准备上传..........: ");
                v0_10.append(p6.toString());
                com.yunke.util.j.c("wxz", v0_10.toString());
                com.yunke.common.net.d.H().f(p6).enqueue(new com.yunke.helper.action.ActionClickContactInfoAddFriendBtn$1(p7, v3_3));
                return;
            }
        } else {
            android.content.Intent v7_2 = new android.content.Intent(com.yunke.helper.a0.n().p().a(), com.yunke.service.AssociateFriendsService);
            com.yunke.helper.action.ActionClickContactInfoAddFriendBtn$1 v0_20 = new android.os.Bundle();
            v0_20.putSerializable("data", p6);
            v7_2.putExtras(v0_20);
            com.yunke.helper.a0.n().p().a().startService(v7_2);
            return;
        }
    }

    private static void j()
    {
        com.yunke.util.j.d("----successBack-----");
        return;
    }

    private static void k()
    {
        com.yunke.helper.w0.h(500);
        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fts.ui.FTSMainUI");
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p25)
    {
        com.yunke.helper.w0.h(1000);
        if ((com.yunke.helper.task.TaskId.assertTaskId(91)) || (com.yunke.helper.task.TaskId.assertTaskId(111))) {
            com.yunke.util.j.c("wxz", "-----到了ActionClickContactInfoAddFriendBtn 界面，添加到通讯录");
        }
        if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
            String v6_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
            boolean v7_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_GENDER);
            String v8_0 = com.yunke.helper.accessibility.n.g0(v6_2);
            if (!com.yunke.helper.task.TaskId.assertTaskId(1)) {
                if (!com.yunke.helper.task.TaskId.assertTaskId(106)) {
                    if (!com.yunke.helper.task.TaskId.assertTaskId(2)) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(127)) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(133)) {
                                if ((!com.yunke.helper.task.TaskId.assertTaskId(58)) && ((!com.yunke.helper.task.TaskId.assertTaskId(91)) && ((!com.yunke.helper.task.TaskId.assertTaskId(111)) && (!com.yunke.helper.task.TaskId.assertTaskId(113))))) {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(16)) {
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(13)) {
                                            if (!com.yunke.helper.task.TaskId.assertTaskId(16)) {
                                                if ((!com.yunke.helper.task.TaskId.assertTaskId(30)) || (com.yunke.helper.task.data.b.T())) {
                                                    if ((!com.yunke.helper.task.TaskId.assertTaskId(72)) && (!com.yunke.helper.task.TaskId.assertTaskId(92))) {
                                                        if (!com.yunke.helper.task.TaskId.assertTaskId(79)) {
                                                            if (!com.yunke.helper.task.TaskId.assertTaskId(100)) {
                                                                if (!com.yunke.helper.task.TaskId.assertTaskId(143)) {
                                                                    if (!com.yunke.helper.task.TaskId.assertTaskId(149)) {
                                                                        if (com.yunke.helper.task.TaskId.assertTaskId(156)) {
                                                                            com.yunke.helper.w0.h(1000);
                                                                            if (!com.yunke.helper.task.data.g0.j()) {
                                                                                if (v6_2 != null) {
                                                                                    if (!com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.h(com.yunke.helper.task.data.k.y(), 0, v6_2, 0)) {
                                                                                        if ((!"添加到通讯录".equals(v8_0)) || (com.yunke.helper.task.data.g0.i())) {
                                                                                            com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.b(v6_2);
                                                                                            return;
                                                                                        } else {
                                                                                            com.yunke.helper.task.data.g0.n(1);
                                                                                            com.yunke.helper.accessibility.n.L0();
                                                                                            return;
                                                                                        }
                                                                                    } else {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                com.yunke.helper.accessibility.n.L0();
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        com.yunke.helper.w0.j();
                                                                        if (com.yunke.helper.task.data.m.b() == null) {
                                                                            com.yunke.helper.task.data.m.q("");
                                                                            com.yunke.helper.task.data.m.a();
                                                                            com.yunke.helper.task.data.n.r();
                                                                            com.yunke.helper.accessibility.n.L0();
                                                                            return;
                                                                        } else {
                                                                            if (!com.yunke.helper.task.data.m.d().isEmpty()) {
                                                                                if ((com.yunke.helper.task.data.m.e() != 0) || (!com.yunke.helper.task.data.m.m(b3.e.e()))) {
                                                                                    if ((com.yunke.helper.task.data.m.e() == 1) && (!com.yunke.helper.task.data.m.m(b3.e.e()))) {
                                                                                        com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.d();
                                                                                        return;
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.d();
                                                                                    return;
                                                                                }
                                                                            }
                                                                            if (!com.yunke.helper.task.data.m.f().isEmpty()) {
                                                                                String v1_21 = b3.e.a().replaceAll("\\s*", "");
                                                                                if (android.text.TextUtils.isEmpty(v1_21)) {
                                                                                    com.yunke.helper.w0.j();
                                                                                    com.yunke.helper.w0.i();
                                                                                    v1_21 = b3.e.a().replaceAll("\\s*", "");
                                                                                }
                                                                                if (android.text.TextUtils.isEmpty(v1_21)) {
                                                                                    com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.d();
                                                                                    return;
                                                                                } else {
                                                                                    if (!com.yunke.helper.task.data.m.j(v1_21)) {
                                                                                        com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.d();
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (v6_2 != null) {
                                                                                if (!"添加到通讯录".equals(v8_0)) {
                                                                                    com.yunke.helper.task.data.m.q("");
                                                                                    com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getPhoneAddressBookDao().phoneAddressBookQueryUpdate(3, com.yunke.helper.task.data.m.b().getPhone(), new java.util.Date());
                                                                                    com.yunke.helper.task.data.n.q();
                                                                                    com.yunke.helper.task.data.m.p();
                                                                                    com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                                                                    return;
                                                                                } else {
                                                                                    com.yunke.helper.task.data.m.q(b3.e.e());
                                                                                    com.yunke.helper.accessibility.n.N0(v6_2);
                                                                                    return;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.w0.j();
                                                                    if (com.yunke.helper.task.data.v.r()) {
                                                                        com.yunke.helper.task.data.v.x("");
                                                                        com.yunke.helper.task.data.v.b();
                                                                        com.yunke.helper.task.data.n.r();
                                                                        com.yunke.helper.accessibility.n.L0();
                                                                        com.yunke.util.j.c("wxz", "添加好友发送完成返回出去");
                                                                        return;
                                                                    } else {
                                                                        com.yunke.util.j.c("wxz", "添加好友还没有发送验证");
                                                                        if (v6_2 != null) {
                                                                            if (!"添加到通讯录".equals(v8_0)) {
                                                                                com.yunke.helper.task.data.v.x("");
                                                                                com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getInputAddDao().inputAddPersonQueryState(3, new java.util.Date(), com.yunke.common.i.d().getUserId(), com.yunke.helper.task.data.v.j());
                                                                                com.yunke.helper.task.data.n.q();
                                                                                com.yunke.helper.accessibility.n.L0();
                                                                                return;
                                                                            } else {
                                                                                com.yunke.helper.task.data.v.x(b3.e.e());
                                                                                com.yunke.helper.accessibility.n.N0(v6_2);
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (!com.yunke.helper.task.data.k.t()) {
                                                                    com.yunke.helper.accessibility.n.L0();
                                                                    return;
                                                                } else {
                                                                    if ((v6_2 == null) || (!"添加到通讯录".equals(v8_0))) {
                                                                        boolean v0_16 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_WECHAT_PHONE);
                                                                        if (!v0_16) {
                                                                            com.yunke.helper.accessibility.n.L0();
                                                                            com.yunke.helper.task.data.k.g();
                                                                            return;
                                                                        } else {
                                                                            com.yunke.helper.accessibility.n.N0(v0_16.getParent());
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        com.yunke.helper.accessibility.n.L0();
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if ((v6_2 == null) || ((!"添加到通讯录".equals(v8_0)) || (com.yunke.helper.task.data.w0.f()))) {
                                                                com.yunke.helper.accessibility.n.L0();
                                                                com.yunke.helper.task.data.w0.i(0);
                                                                return;
                                                            } else {
                                                                com.yunke.helper.accessibility.n.N0(v6_2);
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        if ((v6_2 == null) || ((!"添加到通讯录".equals(v8_0)) || (com.yunke.helper.task.data.y0.T()))) {
                                                            com.yunke.helper.accessibility.n.L0();
                                                            com.yunke.helper.task.data.y0.D0();
                                                            return;
                                                        } else {
                                                            if (!com.yunke.helper.task.TaskId.assertTaskId(92)) {
                                                                boolean v0_23 = com.yunke.helper.task.data.y0.G();
                                                                if (!"0".equals(v0_23)) {
                                                                    com.yunke.helper.w0.j();
                                                                    com.yunke.helper.w0.i();
                                                                    String v1_40 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_GENDER);
                                                                    String v2_2 = com.yunke.helper.accessibility.n.f0(v1_40);
                                                                    if (!"1".equals(v0_23)) {
                                                                        if ("2".equals(v0_23)) {
                                                                            if ((v1_40 == null) || (!"女".equals(v2_2))) {
                                                                                com.yunke.helper.accessibility.n.L0();
                                                                                return;
                                                                            } else {
                                                                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if ((v1_40 == null) || (!"男".equals(v2_2))) {
                                                                            com.yunke.helper.accessibility.n.L0();
                                                                            return;
                                                                        } else {
                                                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
                                                                            return;
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.accessibility.n.N0(v6_2);
                                                                    return;
                                                                }
                                                            } else {
                                                                com.yunke.helper.accessibility.n.N0(v6_2);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.helper.w0.j();
                                                    String v1_43 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
                                                    if (com.yunke.helper.task.data.b.k()) {
                                                        if ((v1_43 == null) || (!"添加到通讯录".equals(com.yunke.helper.accessibility.n.g0(v1_43)))) {
                                                            if ((com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_SEND_INFO) == null) || (android.text.TextUtils.isEmpty(com.yunke.helper.task.data.h0.Z()))) {
                                                                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                                                                    com.yunke.helper.accessibility.n.L0();
                                                                    return;
                                                                }
                                                            } else {
                                                                com.yunke.helper.task.data.h0.p0(1);
                                                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CONTACT_SEND_INFO);
                                                                return;
                                                            }
                                                        } else {
                                                            com.yunke.helper.accessibility.n.N0(v1_43);
                                                            com.yunke.helper.task.data.n.e();
                                                            return;
                                                        }
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.w0.j();
                                                com.yunke.helper.accessibility.n.L0();
                                                return;
                                            }
                                        } else {
                                            if (!com.yunke.helper.task.data.k.t()) {
                                                com.yunke.helper.accessibility.n.L0();
                                                return;
                                            } else {
                                                if ((v6_2 != null) && ("添加到通讯录".equals(v8_0))) {
                                                    com.yunke.helper.accessibility.n.L0();
                                                    return;
                                                }
                                            }
                                        }
                                    } else {
                                        if (!com.yunke.helper.task.data.k.t()) {
                                            com.yunke.helper.w0.g();
                                            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                                                com.yunke.helper.accessibility.n.L0();
                                                return;
                                            }
                                        } else {
                                            if ((v6_2 != null) && (("添加到通讯录".equals(v8_0)) && (com.yunke.helper.o0.a(com.yunke.common.utils.b0.d())))) {
                                                com.yunke.helper.task.data.n.e();
                                                com.yunke.helper.accessibility.n.N0(v6_2);
                                            }
                                            com.yunke.helper.w0.j();
                                            com.yunke.helper.task.data.k.g();
                                            return;
                                        }
                                    }
                                } else {
                                    com.yunke.helper.task.data.a.k0(0);
                                    if (!com.yunke.helper.task.data.a.y()) {
                                        com.yunke.util.j.d("---添加返回回来的----");
                                        com.yunke.helper.task.data.a.j0(0);
                                        com.yunke.helper.w0.i();
                                        com.yunke.helper.accessibility.n.L0();
                                        com.yunke.util.j.d("当前是好友---返回");
                                        return;
                                    } else {
                                        com.yunke.util.j.d("---首次进入--111----");
                                        if (!com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.h(com.yunke.helper.task.data.a.E(), com.yunke.helper.task.data.a.H(), v6_2, com.yunke.helper.task.data.a.y())) {
                                            if ((v6_2 == null) || (!"添加到通讯录".equals(v8_0))) {
                                                com.yunke.util.j.c("wxz", "当前是好友");
                                                com.yunke.helper.w0.j();
                                                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                                                    if (((!com.yunke.helper.task.TaskId.assertTaskId(111)) && (!com.yunke.helper.task.TaskId.assertTaskId(58))) || ((!com.yunke.helper.task.data.a.B()) || ((v6_2 == null) || (!"发消息".equals(v8_0))))) {
                                                        if (com.yunke.helper.task.data.a.b != null) {
                                                            com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "2", com.yunke.helper.task.data.a.p().isEmpty(), b3.e.f(), com.yunke.common.utils.b0.d());
                                                        }
                                                        if (com.yunke.helper.task.TaskId.assertTaskId(58)) {
                                                            com.yunke.util.j.d("----ActionClickContactInfoAddFriendBtn---AddFriendBySearchTaskMem.getCurrent(false)");
                                                            com.yunke.helper.task.data.a.j(0);
                                                        }
                                                        com.yunke.helper.task.data.a.f();
                                                        if ((!com.yunke.helper.task.TaskId.assertTaskId(91)) || (!com.yunke.helper.task.data.a.B())) {
                                                            com.yunke.util.j.d("当前是好友---返回");
                                                            com.yunke.helper.accessibility.n.L0();
                                                        } else {
                                                            com.yunke.util.j.c("wxz", "-----JD遮挡加微信是好友点击发消息 直接停止任务");
                                                            com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.b(v6_2);
                                                            com.yunke.helper.task.data.a.c0(1);
                                                            com.yunke.helper.task.TaskId.stop();
                                                            return;
                                                        }
                                                    } else {
                                                        com.yunke.helper.task.data.a.f();
                                                        com.yunke.util.j.c("wxz", "-----遮挡加微信是好友点击发消息 直接停止任务");
                                                        com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.b(v6_2);
                                                        com.yunke.helper.task.TaskId.stop();
                                                        return;
                                                    }
                                                }
                                            } else {
                                                if (!com.yunke.helper.task.TaskId.assertTaskId(58)) {
                                                    com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.c(v6_2);
                                                    if ((com.yunke.helper.task.TaskId.assertTaskId(91)) || (com.yunke.helper.task.TaskId.assertTaskId(91))) {
                                                        com.yunke.util.j.c("wxz", "-----遮挡加微信点击了添加到通讯录");
                                                    }
                                                    if (com.yunke.helper.task.TaskId.assertTaskId(111)) {
                                                        com.yunke.util.j.c("wxz", "-----TASK_SEARCH_COVER_ADD点击了添加到通讯录");
                                                        return;
                                                    }
                                                } else {
                                                    com.yunke.util.j.c("wxz", "点击添加到通讯录");
                                                    if (com.yunke.helper.task.data.a.x() != 2) {
                                                        if (com.yunke.helper.o0.a(com.yunke.common.utils.b0.d())) {
                                                            com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.c(v6_2);
                                                            return;
                                                        }
                                                    } else {
                                                        if (com.yunke.helper.task.data.a.b != null) {
                                                            com.yunke.helper.a0.n().p().V(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a.b.getAddFriendId(), com.yunke.helper.task.data.a.b.getFriendKey(), com.yunke.helper.task.data.a.b.getSecurityFriendKey(), "9", com.yunke.helper.task.data.a.p().isEmpty(), b3.e.f(), com.yunke.common.utils.b0.d());
                                                        }
                                                        com.yunke.helper.task.data.a.j(0);
                                                        com.yunke.helper.task.data.a.f();
                                                        com.yunke.helper.w0.h(1000);
                                                        com.yunke.helper.accessibility.n.L0();
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (!com.yunke.helper.task.data.t.k()) {
                                    com.yunke.helper.w0.i();
                                    if ((v6_2 != null) && (!android.text.TextUtils.isEmpty(v8_0))) {
                                        if (!com.yunke.helper.task.data.t.i()) {
                                            com.yunke.helper.a0.n().p().M(1);
                                            String v1_58 = b3.e.f();
                                            String v2_7 = new StringBuilder();
                                            v2_7.append("------LZH-----friendNickName---$");
                                            v2_7.append(v1_58);
                                            com.yunke.util.j.c("wxz", v2_7.toString());
                                            if (android.text.TextUtils.isEmpty(v1_58)) {
                                                com.yunke.util.j.c("wxz", "------LZH-----获取昵称失败，获取姓名---");
                                                v1_58 = b3.e.e();
                                                String v2_11 = new StringBuilder();
                                                v2_11.append("------LZH-----getFriendName---$");
                                                v2_11.append(v1_58);
                                                com.yunke.util.j.c("wxz", v2_11.toString());
                                            }
                                            com.yunke.helper.task.data.t.s(v1_58);
                                            com.yunke.helper.task.data.t.q(("添加到通讯录".equals(v8_0) ^ 1));
                                            if (!"添加到通讯录".equals(v8_0)) {
                                                boolean v0_80 = b3.e.h();
                                                String v1_63 = new StringBuilder();
                                                v1_63.append("------LZH-----friendWxid---$");
                                                v1_63.append(v0_80);
                                                com.yunke.util.j.c("wxz", v1_63.toString());
                                                com.yunke.helper.task.data.t.p(v0_80);
                                            }
                                            com.yunke.helper.task.data.t.o(1);
                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_FRIEND_CONTACT_INFO_HEAD_IMAGE);
                                            return;
                                        } else {
                                            com.yunke.helper.a0.n().p().M(0);
                                            if ((!"添加到通讯录".equals(v8_0)) || (com.yunke.helper.task.data.t.j())) {
                                                com.yunke.helper.w0.g();
                                                com.yunke.helper.task.data.t.a();
                                                com.yunke.helper.accessibility.n.L0();
                                                return;
                                            } else {
                                                com.yunke.helper.accessibility.n.N0(v6_2);
                                                return;
                                            }
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.c("wxz", "------LZH-----重复进入，return---");
                                    return;
                                }
                            }
                        } else {
                            com.yunke.helper.w0.i();
                            if ((v6_2 != null) && (!android.text.TextUtils.isEmpty(v8_0))) {
                                if ((!"添加到通讯录".equals(v8_0)) || (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.v0.h()))) {
                                    boolean v0_86;
                                    if (!"添加到通讯录".equals(v8_0)) {
                                        v0_86 = b3.e.f();
                                    } else {
                                        v0_86 = com.yunke.helper.task.data.v0.h();
                                    }
                                    String v3_11 = v0_86;
                                    String v2_16 = b3.e.a();
                                    String v1_72 = b3.e.c();
                                    java.util.Date v4_7 = b3.e.h();
                                    boolean v0_88 = new StringBuilder();
                                    v0_88.append("获取到的昵称：");
                                    v0_88.append(v3_11);
                                    com.yunke.util.j.d(v0_88.toString());
                                    boolean v0_91 = new StringBuilder();
                                    v0_91.append("获取到的地区：");
                                    v0_91.append(v2_16);
                                    com.yunke.util.j.d(v0_91.toString());
                                    boolean v0_94 = new StringBuilder();
                                    v0_94.append("获取到的微信号：");
                                    v0_94.append(v4_7);
                                    com.yunke.util.j.d(v0_94.toString());
                                    com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.i(com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.e(v1_72, v2_16, v3_11, v4_7, com.yunke.helper.task.data.v0.j(), com.yunke.helper.task.data.t0.c(), "", ""), 1);
                                    com.yunke.helper.task.data.v0.n("");
                                    com.yunke.helper.accessibility.n.L0();
                                    return;
                                } else {
                                    com.yunke.helper.w0.i();
                                    com.yunke.helper.accessibility.n.N0(com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE), "设置备注和标签"));
                                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.ModRemarkNameUI");
                                    return;
                                }
                            }
                        }
                    } else {
                        if (!com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.h(com.yunke.helper.task.data.k.y(), com.yunke.helper.task.data.k.A(), v6_2, com.yunke.helper.task.data.k.t())) {
                            if (!com.yunke.helper.task.data.k.t()) {
                                com.yunke.util.j.c("wxz", "-------not isAvalible");
                                com.yunke.helper.task.data.k.U(0);
                                if (!com.yunke.helper.task.data.k.k().isEmpty()) {
                                    com.yunke.util.j.c("wxz", "-------not -111");
                                    com.yunke.helper.accessibility.n.L0();
                                    com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.k();
                                    return;
                                } else {
                                    com.yunke.util.j.c("wxz", "-------not -000");
                                    com.yunke.helper.task.TaskId.stop();
                                    return;
                                }
                            } else {
                                com.yunke.util.j.c("wxz", "-------isAvalible");
                                if ((v6_2 == null) || (!"添加到通讯录".equals(v8_0))) {
                                    com.yunke.util.j.c("wxz", "-------hh -000");
                                    com.yunke.helper.task.data.k.g();
                                    if ((!com.yunke.helper.task.data.k.x()) || ((v6_2 == null) || (!"发消息".equals(v8_0)))) {
                                        com.yunke.util.j.c("wxz", "-------hh -111");
                                        if (!com.yunke.helper.task.data.k.k().isEmpty()) {
                                            com.yunke.util.j.c("wxz", "-------发消==md---ffff---");
                                            com.yunke.helper.accessibility.n.L0();
                                            com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.k();
                                            return;
                                        } else {
                                            com.yunke.util.j.c("wxz", "-------hh -222");
                                            com.yunke.helper.task.TaskId.stop();
                                            return;
                                        }
                                    } else {
                                        com.yunke.util.j.c("wxz", "-------发消息");
                                        com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.b(v6_2);
                                        com.yunke.helper.task.TaskId.stop();
                                        return;
                                    }
                                } else {
                                    com.yunke.util.j.c("wxz", "-------添加到通讯录 addBtn");
                                    com.yunke.helper.action.ActionClickContactInfoAddFriendBtn.b(v6_2);
                                    return;
                                }
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    if ((v6_2 != null) && ("添加到通讯录".equals(v8_0))) {
                        com.yunke.helper.accessibility.n.N0(v6_2);
                        boolean v0_119 = new StringBuilder();
                        v0_119.append("添加文件传输助手完毕，请手动返回到");
                        v0_119.append(com.blankj.utilcode.util.h.l());
                        v0_119.append("继续发红包");
                        com.yunke.helper.task.TaskId.stop(v0_119.toString());
                        return;
                    }
                }
            } else {
                if ((v6_2 == null) || ((!com.yunke.helper.task.data.b.y()) || (!"添加到通讯录".equals(v8_0)))) {
                    if (!com.yunke.helper.task.data.b.y()) {
                        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.n().trim())) {
                            com.yunke.helper.a0.n().p().U(1);
                        }
                        com.yunke.helper.w0.i();
                        com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                        return;
                    } else {
                        com.yunke.helper.w0.i();
                        com.yunke.helper.task.data.b.h();
                        com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                        return;
                    }
                } else {
                    if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.l())) && (!v7_1)) {
                        com.yunke.helper.w0.j();
                        com.yunke.helper.w0.i();
                        v7_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_GENDER);
                    }
                    if (com.yunke.helper.task.data.b.r() > 0) {
                        boolean v0_133 = b3.e.a().replaceAll("\\s*", "");
                        if (android.text.TextUtils.isEmpty(v0_133)) {
                            com.yunke.helper.w0.j();
                            com.yunke.helper.w0.i();
                            v0_133 = b3.e.a().replaceAll("\\s*", "");
                        }
                        if (android.text.TextUtils.isEmpty(v0_133)) {
                            com.yunke.helper.task.data.b.h();
                            com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                            return;
                        } else {
                            if (!com.yunke.helper.task.data.b.z(v0_133)) {
                                com.yunke.helper.task.data.b.h();
                                com.yunke.helper.accessibility.n.M0("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                return;
                            }
                        }
                    }
                    if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.l())) && ((!v7_1) || (!android.text.TextUtils.equals(com.yunke.helper.task.data.b.l(), com.yunke.helper.accessibility.n.f0(v7_1))))) {
                        com.yunke.helper.task.data.b.h();
                        com.yunke.helper.task.data.b.O("");
                        com.yunke.helper.accessibility.n.L0();
                        return;
                    } else {
                        com.yunke.helper.w0.j();
                        if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.b.n().trim())) && (!com.yunke.helper.task.data.b.C())) {
                            boolean v0_146 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_TEXTVIEW_TITLE), "设置备注和标签");
                            if (v0_146) {
                                com.yunke.helper.a0.n().p().U(0);
                                com.yunke.helper.accessibility.n.N0(v0_146);
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.contact.ModRemarkNameUI");
                                return;
                            }
                        }
                        com.yunke.helper.task.data.b.O(b3.e.e());
                        if (com.yunke.helper.o0.a(com.yunke.common.utils.b0.d())) {
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
                            com.yunke.helper.w0.i();
                            com.yunke.helper.task.data.n.e();
                            com.yunke.helper.task.data.k.g();
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            com.yunke.util.j.d("当前不是添加到通讯录界面");
            return;
        }
    }
}
