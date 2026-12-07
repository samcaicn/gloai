package com.yunke.helper.script;
public final class WechatGetCustomerInfoScript {
    public static final com.yunke.helper.script.WechatGetCustomerInfoScript a;
    private static String b;
    private static com.yunke.common.net.entity.ShenLanWechatInfo c;
    public static final int d;

    static WechatGetCustomerInfoScript()
    {
        com.yunke.helper.script.WechatGetCustomerInfoScript.a = new com.yunke.helper.script.WechatGetCustomerInfoScript();
        com.yunke.helper.script.WechatGetCustomerInfoScript.b = "";
        com.yunke.helper.script.WechatGetCustomerInfoScript.d = 8;
        return;
    }

    private WechatGetCustomerInfoScript()
    {
        return;
    }

    public final void a()
    {
        int v0 = this.b();
        com.yunke.rpa.api.By v1_0 = com.yunke.helper.script.Script.a;
        long v2_3 = v1_0.n();
        String v3_4 = new StringBuilder();
        v3_4.append("--infoType-");
        v3_4.append(v0);
        com.yunke.util.j.c(v2_3, v3_4.toString());
        if (v0 != 0) {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在获取信息中");
            long v2_2 = b3.e.h();
            String v3_2 = b3.e.g();
            int v4_0 = b3.e.f();
            String v5 = b3.e.e();
            com.yunke.rpa.api.By v1_1 = v1_0.n();
            String v6_1 = new StringBuilder();
            v6_1.append("--friendWxid");
            v6_1.append(v2_2);
            v6_1.append("--friendPhone");
            v6_1.append(v3_2);
            v6_1.append("--friendNickName");
            v6_1.append(v4_0);
            v6_1.append("--friendName");
            v6_1.append(v5);
            com.yunke.util.j.c(v1_1, v6_1.toString());
            com.yunke.rpa.api.By v1_2 = com.yunke.helper.script.WechatGetCustomerInfoScript.c;
            if (v1_2 != null) {
                v1_2.setCustomerWechat(v2_2);
            }
            if (v1_2 != null) {
                v1_2.setCustomerWechatPhone(v3_2);
            }
            if (v1_2 != null) {
                v1_2.setCustomerWechatNickName(v4_0);
            }
            if (v1_2 != null) {
                v1_2.setCustomerWechatRemark(v5);
            }
            com.yunke.rpa.api.By v1_3 = com.yunke.rpa.api.By.a;
            v1_3.f();
            v1_3.P0(2000);
            if (v0 == 2) {
                v1_3.f();
                v1_3.P0(2000);
            }
        }
        return;
    }

    public final int b()
    {
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--goToCustomerInfo--");
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("前往客户信息界面");
        String v0_10 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.B("头像").m("ImageView").w0(1), 0, 1, 0);
        if (v0_10 != null) {
            String v0_11 = v0_10.iterator();
            while (v0_11.hasNext()) {
                String v3_1 = ((com.yunke.rpa.uni.UiObject) v0_11.next());
                if (v3_1.l().left < 300) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), " 头像在左面，是客户的头像");
                    v3_1.q0();
                    com.yunke.rpa.api.By.a.P0(2000);
                    return 1;
                }
            }
        }
        String v0_12 = com.yunke.rpa.api.By.a;
        String v2_4 = v0_12.z("聊天信息").m("ImageView").P(2000);
        if (v2_4 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000");
            String v2_7 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "ID_CHATTING_MORE");
            v2_4 = v0_12.X(v2_7).m("ImageView").P(100);
        }
        if (v2_4 != null) {
            String v3_6 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.c(v3_6.n(), "点击更多----111");
            v2_4.q0();
            v0_12.P0(2000);
            String v2_11 = com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_GROUP_ITEM_IMAGE, 0);
            if (v2_11 == null) {
                com.yunke.util.j.c(v3_6.n(), "点击更多----查找添加成员失败");
                String v1_7 = v0_12.q("ImageView").P(1000);
                if (v1_7 != null) {
                    String v2_13 = v3_6.n();
                    String v3_7 = v1_7.R();
                    StringBuilder v4_2 = new StringBuilder();
                    v4_2.append("准备点击更多----22222---");
                    v4_2.append(v3_7);
                    com.yunke.util.j.c(v2_13, v4_2.toString());
                    v1_7.q0();
                    v0_12.P0(2000);
                    return 2;
                }
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "findNodeInfosById(WechatUI.ID_GROUP_ITEM_IMAGE, 0)");
                String v1_0 = v0_12.y(v2_11);
                if (v1_0 != null) {
                    v1_0.q0();
                }
                v0_12.P0(2000);
                com.yunke.util.j.c(v3_6.n(), "点击更多----222");
                return 2;
            }
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----查找更多失败");
        return 0;
    }

    public final Object c(String p18, kotlin.coroutines.Continuation p19)
    {
        Object v3_1;
        kotlin.Unit v1_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.WechatGetCustomerInfoScript$a)) {
            v3_1 = new com.yunke.helper.script.WechatGetCustomerInfoScript$a(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.WechatGetCustomerInfoScript$a) p19);
            Object v4_9 = ((com.yunke.helper.script.WechatGetCustomerInfoScript$a) p19).f;
            if ((v4_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.WechatGetCustomerInfoScript$a) p19).f = (v4_9 - -2147483648);
            }
        }
        Object v4_7;
        kotlin.Unit v1_2;
        Object v4_0;
        String v2_9;
        String v5_1;
        com.yunke.helper.script.WechatGetCustomerInfoScript$a v7 = v3_1;
        String v2_3 = v7.d;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v4_3 = v7.f;
        kotlin.Unit v14 = 0;
        if (v4_3 == null) {
            kotlin.ResultKt.throwOnFailure(v2_3);
            String v2_6 = com.yunke.helper.script.Script.a.n();
            Object v4_5 = new StringBuilder();
            v4_5.append("--setEditViewText---");
            v4_5.append(p18);
            v4_5.append("-");
            com.yunke.util.j.c(v2_6, v4_5.toString());
            String v2_8 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
            v7.a = this;
            v7.b = p18;
            v7.f = 1;
            v2_3 = v2_8.l0(2000, v7);
            if (v2_3 != v3_2) {
                v4_7 = this;
                v2_9 = ((com.yunke.rpa.uni.UiObject) v2_3);
                if (v2_9 != null) {
                    Object v4_11 = v2_9;
                    String v2_12 = v4_7;
                    if (v4_11 != null) {
                        v7.a = v2_12;
                        v7.b = v1_0;
                        v7.c = v4_11;
                        v7.f = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v4_11, 0, 0, v7, 3, 0) != v3_2) {
                            v4_0 = v1_0;
                            v1_2 = v4_11;
                            v5_1 = v2_12;
                            v7.a = v5_1;
                            v7.b = v4_0;
                            v7.c = v1_2;
                            v7.f = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2500, v7) != v3_2) {
                                v1_2.H0(v4_0);
                                v7.a = v5_1;
                                v7.b = 0;
                                v7.c = 0;
                                v7.f = 5;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v7) != v3_2) {
                                    v14 = kotlin.Unit.INSTANCE;
                                } else {
                                    return v3_2;
                                }
                            }
                        }
                    }
                } else {
                    String v2_11 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                    v7.a = v4_7;
                    v7.b = v1_0;
                    v7.f = 2;
                    v2_3 = v2_11.l0(2000, v7);
                    if (v2_3 != v3_2) {
                        v2_9 = ((com.yunke.rpa.uni.UiObject) v2_3);
                    }
                }
            }
        } else {
            if (v4_3 == 1) {
                v1_0 = ((String) v7.b);
                v4_7 = ((com.yunke.helper.script.WechatGetCustomerInfoScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
            } else {
                if (v4_3 == 2) {
                    v1_0 = ((String) v7.b);
                    v4_7 = ((com.yunke.helper.script.WechatGetCustomerInfoScript) v7.a);
                    kotlin.ResultKt.throwOnFailure(v2_3);
                } else {
                    if (v4_3 == 3) {
                        v1_2 = ((com.yunke.rpa.uni.UiObject) v7.c);
                        v4_0 = ((String) v7.b);
                        v5_1 = ((com.yunke.helper.script.WechatGetCustomerInfoScript) v7.a);
                        kotlin.ResultKt.throwOnFailure(v2_3);
                    } else {
                        if (v4_3 == 4) {
                            v1_2 = ((com.yunke.rpa.uni.UiObject) v7.c);
                            v4_0 = ((String) v7.b);
                            v5_1 = ((com.yunke.helper.script.WechatGetCustomerInfoScript) v7.a);
                            kotlin.ResultKt.throwOnFailure(v2_3);
                        } else {
                            if (v4_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v2_3);
                            }
                        }
                    }
                }
            }
        }
        if (v14 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--找不到输入框----");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final String d(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "code");
        if (com.yunke.helper.util.g.P()) {
            android.app.Application v2_5;
            com.yunke.rpa.api.By.a.P0(1500);
            com.yunke.helper.script.WechatGetCustomerInfoScript.c = new com.yunke.common.net.entity.ShenLanWechatInfo();
            this.a();
            android.app.Application v2_3 = com.yunke.helper.script.Script.a.n();
            com.yunke.util.GsonUtils v3_0 = com.yunke.util.GsonUtils.a;
            android.content.Intent v4_1 = v3_0.d(com.yunke.helper.script.WechatGetCustomerInfoScript.c);
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("---wxInfoEntity-");
            v5_1.append(v4_1);
            com.yunke.util.j.c(v2_3, v5_1.toString());
            android.app.Application v2_4 = com.yunke.helper.script.WechatGetCustomerInfoScript.c;
            if (v2_4 == null) {
                v2_5 = 0;
            } else {
                v2_5 = v2_4.getCustomerWechat();
            }
            if (!android.text.TextUtils.isEmpty(v2_5)) {
                android.content.Intent v4_4 = new android.content.Intent();
                v4_4.putExtra("url", p8);
                v4_4.putExtra("code", p9);
                v4_4.putExtra("wxInfoEntity", v3_0.d(com.yunke.helper.script.WechatGetCustomerInfoScript.c));
                v4_4.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.ShenLanRefreshService);
                com.yunke.helper.UiApp.mContext.startService(v4_4);
                return "";
            } else {
                return "获取客户信息失败";
            }
        } else {
            com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
            return "当前系统不适配，请联系管理员";
        }
    }
}
