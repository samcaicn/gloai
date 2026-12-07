package com.yunke.helper.accessibility;
public final class WxzAccessibilityService implements com.yunke.rpa.accessibilty.AccessibilityDelegate {
    public static final int e = 8;
    private final android.content.Context a;
    private final String b;
    private long c;
    private final java.util.List d;

    static WxzAccessibilityService()
    {
        return;
    }

    public WxzAccessibilityService(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this.a = p9;
        this.b = com.yunke.helper.accessibility.WxzAccessibilityService.getSimpleName();
        String v2 = "com.tencent.mm.plugin.fts.ui.FTSMainUI";
        String v4 = "com.tencent.mm.plugin.fts.ui.FTSMainUI";
        this.d = java.util.Arrays.asList(new String[] {"com.tencent.mm.plugin.profile.ui.ContactInfoUI", "android.widget.FrameLayout"}));
        return;
    }

    public static final synthetic void c(com.yunke.helper.accessibility.WxzAccessibilityService p0, android.view.accessibility.AccessibilityEvent p1)
    {
        p0.e(p1);
        return;
    }

    public static final synthetic android.content.Context d(com.yunke.helper.accessibility.WxzAccessibilityService p0)
    {
        return p0.a;
    }

    private final void e(android.view.accessibility.AccessibilityEvent p11)
    {
        String v0_4;
        com.yunke.util.j.c(this.b, "---associatedWeChat----");
        if (!android.text.TextUtils.isEmpty(p11.getClassName())) {
            v0_4 = String.valueOf(p11.getClassName());
        } else {
            v0_4 = "";
        }
        if (com.yunke.helper.util.g.a) {
            if ((p11.getEventType() != 8192) || (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.fts.ui.FTSMainUI"))) {
                if (p11.getEventType() == 32) {
                    com.yunke.util.j.c(this.b, "---associatedWeChat----444");
                    if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().mPhone)) {
                        int v11_47 = com.yunke.helper.task.TaskId.get().mPhone;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_47, "get().mPhone");
                        int v5_1 = (v11_47.length() - 1);
                        int v7_2 = 0;
                        String v8_2 = 0;
                        while (v7_2 <= v5_1) {
                            String v9_4;
                            if (v8_2 != null) {
                                v9_4 = v5_1;
                            } else {
                                v9_4 = v7_2;
                            }
                            String v9_7;
                            if (kotlin.jvm.internal.Intrinsics.compare(v11_47.charAt(v9_4), 32) > 0) {
                                v9_7 = 0;
                            } else {
                                v9_7 = 1;
                            }
                            if (v8_2 != null) {
                                if (v9_7 == null) {
                                    break;
                                }
                                v5_1--;
                            } else {
                                if (v9_7 != null) {
                                    v7_2++;
                                } else {
                                    v8_2 = 1;
                                }
                                return;
                            }
                        }
                        if (com.yunke.common.utils.g.i(v11_47.subSequence(v7_2, (v5_1 + 1)).toString())) {
                            if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                                if (!com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
                                    if ((!kotlin.text.StringsKt.contains$default(v0_4, "com.tencent.mm.ui.base", 0, 2, 0)) && ((!this.d.contains(v0_4)) && (!com.yunke.helper.action.WechatCurrentActivity.s(v0_4)))) {
                                        int v11_69 = this.b;
                                        StringBuilder v2_26 = new StringBuilder();
                                        v2_26.append("----别的界面需要初始化手机号了哦 ：");
                                        v2_26.append(v0_4);
                                        com.yunke.util.j.c(v11_69, v2_26.toString());
                                        com.yunke.helper.task.TaskId.get().mPhone = "";
                                        com.yunke.helper.task.TaskId.get().mBody = 0;
                                        return;
                                    } else {
                                        int v11_3 = this.b;
                                        String v1_2 = new StringBuilder();
                                        v1_2.append("----到了可以忽略的界面了   啊啊啊啊啊 ：");
                                        v1_2.append(v0_4);
                                        com.yunke.util.j.c(v11_3, v1_2.toString());
                                        return;
                                    }
                                } else {
                                    com.yunke.util.j.c(this.b, "----到了填写备注界面啦   啊啊啊啊啊 ：");
                                    int v11_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_REMARK);
                                    if ((v11_6 != 0) && (!android.text.TextUtils.equals(v11_6.getClassName(), "android.widget.EditText"))) {
                                        v11_6 = com.yunke.helper.accessibility.n.G(v11_6, "android.widget.EditText");
                                    }
                                    String v0_8 = com.yunke.helper.accessibility.n.g0(v11_6);
                                    if ((v11_6 != 0) && (!android.text.TextUtils.isEmpty(v0_8))) {
                                        int v11_9 = com.yunke.helper.task.TaskId.get().mBody;
                                        StringBuilder v2_3 = this.b;
                                        String v3_1 = new StringBuilder();
                                        v3_1.append("------nodeInfosById: ");
                                        v3_1.append(v0_8);
                                        com.yunke.util.j.c(v2_3, v3_1.toString());
                                        if (v11_9 == 0) {
                                            com.yunke.util.j.c(this.b, "------mBody == null: ");
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "nodeInfoText");
                                            v11_9 = this.f(v0_8, "", "", "");
                                        } else {
                                            ((com.yunke.common.net.request.wechat.UserInfoBody) v11_9.getTasks().get(0)).setFriendNickName(v0_8);
                                        }
                                        com.yunke.helper.task.TaskId.get().mBody = 0;
                                        com.yunke.helper.task.TaskId.get().mPhone = "";
                                        String v0_11 = this.b;
                                        String v1_4 = com.yunke.util.GsonUtils.a.d(v11_9);
                                        StringBuilder v2_10 = new StringBuilder();
                                        v2_10.append("当前mBody");
                                        v2_10.append(v1_4);
                                        com.yunke.util.j.c(v0_11, v2_10.toString());
                                        com.yunke.util.j.c(this.b, "正在清空手机好哦哦哦哦哦");
                                        this.i(v11_9);
                                        return;
                                    }
                                }
                            } else {
                                if ((com.yunke.helper.accessibility.n.T("企业信息") == null) || (com.yunke.helper.accessibility.n.T("实名") == null)) {
                                    int v11_16 = this.b;
                                    String v0_14 = com.yunke.helper.task.TaskId.get().mPhone;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "get().mPhone");
                                    String v3_6 = (v0_14.length() - 1);
                                    int v7_0 = 0;
                                    String v8_0 = 0;
                                    while (v7_0 <= v3_6) {
                                        String v9_0;
                                        if (v8_0 != null) {
                                            v9_0 = v3_6;
                                        } else {
                                            v9_0 = v7_0;
                                        }
                                        String v9_3;
                                        if (kotlin.jvm.internal.Intrinsics.compare(v0_14.charAt(v9_0), 32) > 0) {
                                            v9_3 = 0;
                                        } else {
                                            v9_3 = 1;
                                        }
                                        if (v8_0 != null) {
                                            if (v9_3 == null) {
                                                break;
                                            }
                                            v3_6--;
                                        } else {
                                            if (v9_3 != null) {
                                                v7_0++;
                                            } else {
                                                v8_0 = 1;
                                            }
                                            return;
                                        }
                                    }
                                    int v11_28;
                                    String v3_15;
                                    String v0_16 = v0_14.subSequence(v7_0, (v3_6 + 1)).toString();
                                    StringBuilder v2_13 = new StringBuilder();
                                    v2_13.append("----mPhone ：");
                                    v2_13.append(v0_16);
                                    com.yunke.util.j.c(v11_16, v2_13.toString());
                                    int v11_18 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
                                    String v0_18 = b3.e.c();
                                    StringBuilder v2_15 = this.b;
                                    String v3_10 = new StringBuilder();
                                    v3_10.append("-----gender: ");
                                    v3_10.append(v0_18);
                                    com.yunke.util.j.c(v2_15, v3_10.toString());
                                    StringBuilder v2_16 = b3.e.a();
                                    String v3_12 = this.b;
                                    String v4_3 = new StringBuilder();
                                    v4_3.append("-----region: ");
                                    v4_3.append(v2_16);
                                    com.yunke.util.j.c(v3_12, v4_3.toString());
                                    String v3_13 = com.yunke.helper.accessibility.n.g0(v11_18);
                                    if ((v11_18 == 0) || (android.text.TextUtils.isEmpty(v3_13))) {
                                        v11_28 = "";
                                        v3_15 = "";
                                    } else {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual("发消息", v3_13)) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual("添加到通讯录", v3_13)) {
                                            } else {
                                                int v11_26 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_NAME);
                                                String v3_14 = com.yunke.helper.accessibility.n.g0(v11_26);
                                                if ((v11_26 == 0) || (android.text.TextUtils.isEmpty(v3_14))) {
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "nodeNikeNameText");
                                                    int v11_30 = this.b;
                                                    String v6_3 = new StringBuilder();
                                                    v6_3.append("-----wechatNickName: ");
                                                    v6_3.append(v3_14);
                                                    com.yunke.util.j.c(v11_30, v6_3.toString());
                                                    int v11_32 = this.b;
                                                    String v4_8 = new StringBuilder();
                                                    v4_8.append("当前非好友: -----wechatNickName: ");
                                                    v4_8.append(v3_14);
                                                    com.yunke.util.j.c(v11_32, v4_8.toString());
                                                    v11_28 = v3_14;
                                                    v3_15 = "";
                                                }
                                            }
                                        } else {
                                            v11_28 = b3.e.f();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_28, "getFriendNickName()");
                                            String v3_18 = this.b;
                                            String v6_6 = new StringBuilder();
                                            v6_6.append("-----wechatNickName: ");
                                            v6_6.append(v11_28);
                                            com.yunke.util.j.c(v3_18, v6_6.toString());
                                            v3_15 = b3.e.h();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "getFriendWxid()");
                                            String v4_12 = this.b;
                                            String v6_8 = new StringBuilder();
                                            v6_8.append("-----wxId: ");
                                            v6_8.append(v3_15);
                                            com.yunke.util.j.c(v4_12, v6_8.toString());
                                            String v4_13 = this.b;
                                            String v6_11 = new StringBuilder();
                                            v6_11.append("当前是好友: -----wechatNickName: ");
                                            v6_11.append(v11_28);
                                            v6_11.append("-----wxId: ");
                                            v6_11.append(v3_15);
                                            com.yunke.util.j.c(v4_13, v6_11.toString());
                                        }
                                    }
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "gender");
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_16, "region");
                                    String v0_19 = this.f(v11_28, v3_15, v0_18, v2_16);
                                    if ((android.text.TextUtils.isEmpty(v11_28)) && (android.text.TextUtils.isEmpty(v3_15))) {
                                        com.yunke.helper.task.TaskId.get().mBody = v0_19;
                                        com.yunke.util.j.c(this.b, "------两个都为空啊，兄弟们");
                                        return;
                                    } else {
                                        com.yunke.util.j.c(this.b, "----奥力给  上传数据 清空手机号 ：");
                                        com.yunke.helper.task.TaskId.get().mPhone = "";
                                        com.yunke.helper.task.TaskId.get().mBody = 0;
                                        this.i(v0_19);
                                        return;
                                    }
                                } else {
                                    int v11_43 = this.b;
                                    StringBuilder v2_20 = new StringBuilder();
                                    v2_20.append("手动搜索........  当前手动搜索了企业微信账号： 手机号");
                                    v2_20.append(com.yunke.helper.task.TaskId.get().mPhone);
                                    v2_20.append("到达了企业微信界面，直接清空 放弃关联");
                                    com.yunke.util.j.c(v11_43, v2_20.toString());
                                    com.yunke.helper.task.TaskId.get().mPhone = "";
                                    com.yunke.helper.task.TaskId.get().mBody = 0;
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    com.yunke.util.j.c(this.b, "----手机号空的  不用进来了 ：");
                }
            } else {
                com.yunke.util.j.c(this.b, "---associatedWeChat----222");
                int v11_48 = p11.getText();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_48, "event.text");
                if (v11_48.size() <= 0) {
                    int v11_51 = com.yunke.rpa.api.By.a.q("EditText").P(10);
                    if (v11_51 != 0) {
                        int v11_52 = v11_51.Q0();
                        if (v11_52 != 0) {
                            String v0_31 = this.b;
                            String v1_9 = new StringBuilder();
                            v1_9.append("----输入的手机号或者文字，EDIT输入框：  ");
                            v1_9.append(v11_52);
                            com.yunke.util.j.c(v0_31, v1_9.toString());
                            com.yunke.helper.task.TaskId.get().mPhone = v11_52;
                            return;
                        }
                    }
                } else {
                    if (android.text.TextUtils.isEmpty(((CharSequence) v11_48.get(0)))) {
                        com.yunke.util.j.c(this.b, "手机号text异常，不去处理");
                        return;
                    } else {
                        String v0_37 = this.b;
                        String v1_11 = v11_48.get(0);
                        StringBuilder v2_23 = new StringBuilder();
                        v2_23.append("----输入的手机号或者文字：  ");
                        v2_23.append(v1_11);
                        com.yunke.util.j.c(v0_37, v2_23.toString());
                        com.yunke.helper.task.TaskId.get().mPhone = v11_48.get(0).toString();
                        return;
                    }
                }
            }
        }
        return;
    }

    private final com.yunke.common.net.request.wechat.SaveRefTaskBody f(String p9, String p10, String p11, String p12)
    {
        com.yunke.common.net.request.wechat.SaveRefTaskBody v0_1 = new com.yunke.common.net.request.wechat.SaveRefTaskBody();
        String v1_1 = com.yunke.common.i.d().getUserId();
        String v2_1 = com.yunke.common.i.d().getUserCompanyId();
        if ((android.text.TextUtils.isEmpty(v1_1)) || (android.text.TextUtils.isEmpty(v2_1))) {
            String v3_2 = com.yunke.common.utils.b0.a();
            if (android.text.TextUtils.isEmpty(v1_1)) {
                com.yunke.util.j.c(this.b, "微信上传------getUserId异常NULL");
                v1_1 = v3_2.getUserId();
            }
            if (android.text.TextUtils.isEmpty(v2_1)) {
                com.yunke.util.j.c(this.b, "微信上传------getUserCompanyId异常NULL");
                v2_1 = v3_2.getCompanyCode();
            }
            String v4_4 = this.b;
            String v5_0 = v3_2.getUserId();
            String v3_3 = v3_2.getCompanyCode();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("微信上传------appUser:  ");
            v6_1.append(v5_0);
            v6_1.append("   ");
            v6_1.append(v3_3);
            com.yunke.util.j.c(v4_4, v6_1.toString());
        }
        v0_1.setUserId(v1_1);
        v0_1.setCompanyCode(v2_1);
        String v1_4 = new java.util.ArrayList();
        String v2_3 = new com.yunke.common.net.request.wechat.UserInfoBody();
        v2_3.setFriendPhone(com.yunke.helper.task.TaskId.get().mPhone);
        v2_3.setFriendNickName(p9);
        v2_3.setFriendAlias(p10);
        v2_3.setTaskFrom("wxz-手动搜索");
        if (!android.text.TextUtils.isEmpty(p11)) {
            String v9_5;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("男", p11)) {
                v9_5 = "2";
            } else {
                v9_5 = "1";
            }
            v2_3.setGender(v9_5);
        }
        v2_3.setRegion(p12);
        v1_4.add(v2_3);
        v0_1.setTasks(v1_4);
        return v0_1;
    }

    private final void i(com.yunke.common.net.request.wechat.SaveRefTaskBody p5)
    {
        android.os.Bundle v1_4;
        android.content.Intent v0_0 = this.b;
        if (p5 == null) {
            v1_4 = "saveRefTaskBody==null";
        } else {
            v1_4 = p5.toString();
            if (v1_4 == null) {
            }
        }
        String v2_3 = new StringBuilder();
        v2_3.append("微信关联准备上传--手动搜索..........: ");
        v2_3.append(v1_4);
        com.yunke.util.j.c(v0_0, v2_3.toString());
        android.content.Intent v0_2 = new android.content.Intent(this.a, com.yunke.service.AssociateFriendsService);
        android.os.Bundle v1_3 = new android.os.Bundle();
        v1_3.putSerializable("data", p5);
        v0_2.putExtras(v1_3);
        this.a.startService(v0_2);
        return;
    }

    public void a(android.accessibilityservice.AccessibilityService p19, android.view.accessibility.AccessibilityEvent p20)
    {
        long v16;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "event");
        if ((com.yunke.helper.task.TaskId.get().mCurrentId < 0) && (!com.yunke.helper.script.Script.a.o())) {
            v16 = 1000;
        } else {
            if ((!com.yunke.common.net.PrivateDomainAddress.a.s()) || (!com.yunke.util.InjectSdkHelper.l())) {
                v16 = 1000;
                com.yunke.util.j.d("----微信通知栏没有权限");
            } else {
                if ((p20.getEventType() == 64) && (kotlin.jvm.internal.Intrinsics.areEqual(p20.getClassName(), "android.app.Notification"))) {
                    this.c = System.currentTimeMillis();
                }
                if ((p20.getEventType() != 32) || (!kotlin.jvm.internal.Intrinsics.areEqual(p20.getPackageName(), "com.android.systemui"))) {
                    v16 = 1000;
                } else {
                    String v12_5 = System.currentTimeMillis();
                    int v14_2 = this.c;
                    if ((v14_2 <= 0) || ((v12_5 - v14_2) > 1000)) {
                    } else {
                        int v14_3;
                        this.c = 0;
                        com.yunke.util.NotificationPopupHandlingState.e(2400);
                        boolean v2_134 = p20.getSource();
                        String v12_9 = com.yunke.util.NotificationPopupHandlingState.a.b();
                        if (!v2_134) {
                            v14_3 = 0;
                        } else {
                            v14_3 = 1;
                        }
                        int v15_2 = new StringBuilder();
                        v16 = 1000;
                        v15_2.append("----微信通知栏已弹出view--- handlingUntil=");
                        v15_2.append(v12_9);
                        v15_2.append(" root=");
                        v15_2.append(v14_3);
                        com.yunke.util.j.d(v15_2.toString());
                        com.yunke.helper.script.Script.a.K(new com.yunke.helper.accessibility.WxzAccessibilityService$a(v2_134));
                    }
                }
                if ((this.c > 0) && ((System.currentTimeMillis() - this.c) > v16)) {
                    this.c = 0;
                }
            }
        }
        if ((com.yunke.helper.UiApp.isNotification) && ((p20.getEventType() == 64) && (kotlin.jvm.internal.Intrinsics.areEqual(p20.getPackageName(), "com.tencent.mm")))) {
            org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.common.event.AccServiceNotificationEvent());
        }
        if (!com.yunke.common.utils.b0.b("key_usage_permissions", 0)) {
            if ((com.yunke.common.utils.d0.b) && (com.yunke.helper.task.TaskId.get().mCurrentId == 91)) {
                com.yunke.helper.task.TaskId.stop();
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && ((p20.getEventType() == 64) && (kotlin.jvm.internal.Intrinsics.areEqual(p20.getPackageName(), "com.tencent.mm")))) {
                com.yunke.helper.task.TaskId.get().notifyType = 1;
                com.yunke.helper.task.TaskId.get();
            }
            if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && (com.yunke.helper.task.TaskId.get().notifyType)) {
                String v10_0 = System.currentTimeMillis();
                boolean v2_21 = com.yunke.helper.task.TaskId.get().notifyTime;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_21, "get().notifyTime");
                if ((v10_0 - v2_21.longValue()) > 3000) {
                    com.yunke.helper.task.TaskId.get().notifyTime = Long.valueOf(System.currentTimeMillis());
                    com.yunke.helper.task.TaskId.get().notifyType = 0;
                    com.yunke.helper.task.TaskId.get();
                }
            }
            if (!android.text.TextUtils.isEmpty(p20.getPackageName())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p20.getPackageName(), "com.android.systemui")) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p20.getPackageName(), "com.tencent.wework")) {
                        com.yunke.helper.action.WechatCurrentActivity.j().i = 1;
                    }
                } else {
                    boolean v2_36 = com.yunke.common.net.PrivateDomainAddress.a;
                    CharSequence v3_2 = com.yunke.common.net.d.h();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getWxzBaseUrl()");
                    if (v2_36.w(v3_2, "jd.com")) {
                        if ((!com.yunke.helper.action.WechatCurrentActivity.w()) && (!android.text.TextUtils.isEmpty(p20.getClassName()))) {
                            this.h(String.valueOf(p20.getClassName()));
                        }
                    } else {
                        CharSequence v3_4 = com.yunke.common.net.d.h();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getWxzBaseUrl()");
                        if (v2_36.w(v3_4, "http://10.222.83.97")) {
                        }
                    }
                    if ((com.yunke.helper.task.TaskId.get().mCurrentId > 0) && ((com.yunke.helper.task.TaskId.assertTaskId(113)) && (com.yunke.helper.task.TaskId.get().mTaskToggle))) {
                        com.yunke.helper.task.TaskId.stop();
                    }
                }
            }
            if ((com.yunke.helper.a0.n().p() != null) && ((com.yunke.helper.a0.n().p().w0()) && ((p20.getClassName() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.blankj.utilcode.util.h.n(), p20.getPackageName()))))) {
                if ((kotlin.jvm.internal.Intrinsics.areEqual("com.tencent.mm", p20.getPackageName())) && ((com.yunke.helper.task.TaskId.get().mCurrentId < 0) && ((com.yunke.helper.utils.k.f()) && (!android.text.TextUtils.isEmpty(p20.getClassName()))))) {
                    com.yunke.helper.script.Script.a.K(new com.yunke.helper.accessibility.WxzAccessibilityService$b(this, p20));
                }
                if ((p20.getEventType() == 64) && ((android.text.TextUtils.equals("android.widget.Toast$TN", p20.getClassName())) && ((com.yunke.helper.action.WechatCurrentActivity.q("com.tencent.mm.ui.chatting.ChattingUI")) && (p20.getText() != null)))) {
                    boolean v2_75 = p20.getText();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_75, "event.text");
                    if ((!v2_75.isEmpty()) && ((com.yunke.helper.task.TaskId.get().mCurrentId > -1) && (com.yunke.helper.task.TaskId.assertTaskId(10)))) {
                        boolean v2_83 = ((CharSequence) p20.getText().get(0));
                        if ((!android.text.TextUtils.isEmpty(v2_83)) && (kotlin.text.StringsKt.contains$default(v2_83.toString(), "的文件未下载完成，暂不能转发，请稍后再试。", 0, 2, 0))) {
                            com.yunke.helper.task.TaskId.stop();
                        }
                    }
                }
                if (p20.getEventType() != 32) {
                    if (p20.getEventType() == 2048) {
                        return;
                    }
                } else {
                    if ((p20.getClassName() != null) && (!android.text.TextUtils.isEmpty(p20.getClassName()))) {
                        boolean v2_93 = String.valueOf(p20.getClassName());
                        if ((!android.text.TextUtils.equals("android.widget.FrameLayout", p20.getClassName())) && ((!android.text.TextUtils.equals("com.tencent.mm.ui.base.p", p20.getClassName())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_93, com.yunke.helper.action.WechatCurrentActivity.f())) || (((System.currentTimeMillis() - com.yunke.helper.action.WechatCurrentActivity.j().n()) >= v16) || (com.yunke.helper.action.WechatCurrentActivity.j().u()))))) {
                            String v4_11 = com.yunke.common.net.PrivateDomainAddress.a;
                            String v6_9 = com.yunke.common.net.d.h();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "getWxzBaseUrl()");
                            if (v4_11.w(v6_9, "jd.com")) {
                                com.yunke.helper.script.Script.a.K(new com.yunke.helper.accessibility.WxzAccessibilityService$c(this, v2_93));
                            } else {
                                String v6_11 = com.yunke.common.net.d.h();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_11, "getWxzBaseUrl()");
                                if (v4_11.w(v6_11, "http://10.222.83.97")) {
                                }
                            }
                            if (!android.text.TextUtils.equals("android.inputmethodservice.SoftInputWindow", p20.getClassName())) {
                                if (com.yunke.helper.util.g.a) {
                                    com.yunke.helper.script.Script.a.K(new com.yunke.helper.accessibility.WxzAccessibilityService$d(v2_93));
                                }
                                if (!android.text.TextUtils.equals("android.widget.LinearLayout", p20.getClassName())) {
                                    if (!android.text.TextUtils.equals("com.tencent.mm.ui.LauncherUI", p20.getClassName())) {
                                        if ((android.text.TextUtils.equals("com.tencent.mm.plugin.setting.ui.setting.SettingsModifyAliasUI", p20.getClassName())) || ((android.text.TextUtils.equals("com.tencent.mm.plugin.account.ui.LoginPasswordUI", p20.getClassName())) || ((android.text.TextUtils.equals("com.tencent.mm.plugin.account.ui.LoginSmsUI", p20.getClassName())) || ((android.text.TextUtils.equals("com.tencent.mm.plugin.account.ui.MobileInputUI", p20.getClassName())) || (android.text.TextUtils.equals("com.tencent.mm.plugin.setting.ui.setting.SettingsSwitchAccountUI", p20.getClassName())))))) {
                                            com.yunke.helper.a0.n().O(0);
                                            com.yunke.common.utils.b0.s("current_wechat_id", 0);
                                        }
                                    } else {
                                        if (com.yunke.helper.util.g.a) {
                                            boolean v2_115 = com.yunke.common.utils.b0.h("key_wechat_id_config_file_name", "");
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_115, "getString(SP.KEY_WECHAT_ID_CONFIG_FILE_NAME, \"\")");
                                            String v10_7 = com.yunke.helper.util.g.D(this.a);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_7, "getWechatVersionName(\n  …                        )");
                                            String v4_25 = com.yunke.helper.util.g.B(kotlin.text.StringsKt.replace$default(v10_7, ".", "", 0, 4, 0));
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_25, "getWechatJson(\n         …                        )");
                                            if (!kotlin.text.StringsKt.contains$default(v2_115, v4_25, 0, 2, 0)) {
                                                com.yunke.helper.script.Script.a.K(new com.yunke.helper.accessibility.WxzAccessibilityService$e(this));
                                            }
                                        } else {
                                            com.yunke.helper.action.H.getInstance().createService().tt1(p20);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if ((!com.yunke.helper.task.TaskId.get().mTaskToggle) || (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                    if (com.yunke.helper.task.TaskId.get().mCurrentId >= 0) {
                        boolean v2_128 = new StringBuilder();
                        v2_128.append("TaskId.get().mTaskToggle.toString()---");
                        v2_128.append(com.yunke.helper.task.TaskId.get().mTaskToggle);
                        com.yunke.util.j.d(v2_128.toString());
                        boolean v2_130 = new StringBuilder();
                        v2_130.append("TaskId.get().mCurrentId.toString()---");
                        v2_130.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                        com.yunke.util.j.d(v2_130.toString());
                    }
                    com.yunke.helper.task.TaskId.get();
                    com.yunke.helper.task.TaskId.get();
                } else {
                    com.yunke.helper.HandleAccessibilityEventService.a(this.a, p20);
                    return;
                }
            }
        }
        return;
    }

    public java.util.Set b()
    {
        return 0;
    }

    public final String g()
    {
        return this.b;
    }

    public String getPackageName()
    {
        return 0;
    }

    public final void h(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.util.j.c(this.b, "---removePhone----");
            if ((kotlin.jvm.internal.Intrinsics.areEqual(p3, "com.tencent.mm.plugin.fts.ui.FTSMainUI")) || (kotlin.jvm.internal.Intrinsics.areEqual(p3, "com.tencent.mm.ui.LauncherUI"))) {
                android.view.accessibility.AccessibilityNodeInfo v3_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_EDIT_TEXT);
                if ((v3_3 != null) && (!android.text.TextUtils.isEmpty(com.yunke.helper.accessibility.n.g0(v3_3)))) {
                    com.yunke.helper.accessibility.n.C1(v3_3, "");
                }
            }
        }
        return;
    }
}
