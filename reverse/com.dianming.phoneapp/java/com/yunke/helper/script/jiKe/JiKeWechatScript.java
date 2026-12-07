package com.yunke.helper.script.jiKe;
public final class JiKeWechatScript {
    public static final com.yunke.helper.script.jiKe.JiKeWechatScript a;
    public static final int b;

    static JiKeWechatScript()
    {
        com.yunke.helper.script.jiKe.JiKeWechatScript.a = new com.yunke.helper.script.jiKe.JiKeWechatScript();
        return;
    }

    private JiKeWechatScript()
    {
        return;
    }

    public final Object a(com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest p1, kotlin.coroutines.Continuation p2)
    {
        return "";
    }

    public final Object b(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p12, String p13, kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$a)) {
            v0_4 = new com.yunke.helper.script.jiKe.JiKeWechatScript$a(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$a) p14);
            long v1_11 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$a) p14).e;
            if ((v1_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$a) p14).e = (v1_11 - -2147483648);
            }
        }
        com.yunke.helper.script.jiKe.JiKeWechatScript$a v4 = v0_4;
        com.yunke.rpa.uni.BySelector v13_14;
        Object v14_1 = v4.c;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_1);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----addFriend----");
                v4.a = this;
                v4.b = p12;
                v4.e = 1;
                if (com.yunke.helper.script.WechatGetCustomerInfoScript.a.c(p13, v4) != v0_1) {
                    v13_14 = this;
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在查找手机号");
                    v4.a = v13_14;
                    v4.b = p12;
                    v4.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                        v4.a = v13_14;
                        v4.b = p12;
                        v4.e = 3;
                        v14_1 = com.yunke.helper.script.util.WechatScriptUtil.a.s(v4);
                        if (v14_1 != v0_1) {
                            Object v14_2 = ((String) v14_1);
                            if (v14_2 == null) {
                                v4.a = v13_14;
                                v4.b = p12;
                                v4.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                    if (!v13_14.d()) {
                                        v4.a = v13_14;
                                        v4.b = p12;
                                        v4.e = 6;
                                        v14_1 = v13_14.h(v4);
                                        if (v14_1 != v0_1) {
                                            Object v14_9 = ((kotlin.Pair) v14_1);
                                            if (((Number) v14_9.getFirst()).intValue() <= 0) {
                                                v4.a = v13_14;
                                                v4.b = p12;
                                                v4.e = 7;
                                                v14_1 = v13_14.j(v4);
                                                if (v14_1 != v0_1) {
                                                    Object v14_11 = ((String) v14_1);
                                                    if (v14_11 == null) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查看好友状态...");
                                                        v4.a = v13_14;
                                                        v4.b = p12;
                                                        v4.e = 8;
                                                        v14_1 = v13_14.f(v4);
                                                        if (v14_1 != v0_1) {
                                                            Object v14_15 = ((String) v14_1);
                                                            if ((v14_15 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v14_15, "发消息"))) {
                                                                v4.a = 0;
                                                                v4.b = 0;
                                                                v4.e = 13;
                                                                v14_1 = v13_14.i(p12, v4);
                                                                if (v14_1 != v0_1) {
                                                                    Object v14_18 = ((String) v14_1);
                                                                    if (v14_18 == null) {
                                                                        return "";
                                                                    } else {
                                                                        return v14_18;
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                com.yunke.rpa.uni.BySelector v13_3 = com.yunke.rpa.api.By.a.R0("发消息").w0(1);
                                                                v4.a = p12;
                                                                v4.b = 0;
                                                                v4.e = 9;
                                                                v14_1 = v13_3.l0(3000, v4);
                                                                if (v14_1 != v0_1) {
                                                                    long v1_10 = ((com.yunke.rpa.uni.UiObject) v14_1);
                                                                    if (v1_10 == 0) {
                                                                        v4.a = p12;
                                                                        v4.e = 11;
                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                                            String v12_1 = p12.m();
                                                                            v4.a = 0;
                                                                            v4.e = 12;
                                                                            if (com.yunke.helper.script.jiKe.JiKeWechatScript.a.m(v12_1, v4) != v0_1) {
                                                                                return "";
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v4.a = p12;
                                                                        v4.e = 10;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 3, 0) != v0_1) {
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return v14_11;
                                                    }
                                                } else {
                                                }
                                            } else {
                                                String v12_4 = ((String) v14_9.getSecond());
                                                com.yunke.rpa.uni.BySelector v13_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                Object v14_22 = new StringBuilder();
                                                v14_22.append("查找好友异常: ");
                                                v14_22.append(v12_4);
                                                v13_10.f(v14_22.toString());
                                                return v12_4;
                                            }
                                        } else {
                                        }
                                    } else {
                                        v4.a = v13_14;
                                        v4.b = p12;
                                        v4.e = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----addFriend----1111");
                                return v14_2;
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.b);
                v13_14 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 2:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.b);
                v13_14 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 3:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.b);
                v13_14 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 4:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.b);
                v13_14 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 5:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.b);
                v13_14 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 6:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.b);
                v13_14 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 7:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.b);
                v13_14 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 8:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.b);
                v13_14 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 9:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 10:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 11:
                p12 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v14_1);
                return "";
            case 13:
                kotlin.ResultKt.throwOnFailure(v14_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object c(java.util.List p26, kotlin.coroutines.Continuation p27)
    {
        Object v3_1;
        int v1_0 = p26;
        if (!(p27 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$b)) {
            v3_1 = new com.yunke.helper.script.jiKe.JiKeWechatScript$b(this, p27);
        } else {
            v3_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$b) p27);
            String v4_26 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$b) p27).f;
            if ((v4_26 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$b) p27).f = (v4_26 - -2147483648);
            }
        }
        com.yunke.helper.script.jiKe.JiKeWechatScript$b v7_0 = v3_1;
        int v1_34;
        String v4_22;
        int v1_8;
        int v10_0;
        String v4_1;
        Object v2_53;
        Object v2_44;
        int v1_9;
        String v4_7;
        Object v2_13;
        int v1_2;
        int v5_0;
        Object v2_2 = v7_0.d;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_2);
                Object v2_1 = com.yunke.helper.script.Script.a.n();
                String v4_10 = new StringBuilder();
                v4_10.append("-----addLabels---");
                v4_10.append(p26);
                com.yunke.util.j.c(v2_1, v4_10.toString());
                Object v2_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_TEXTVIEW);
                if (v2_4 == null) {
                    v2_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_VIEWGROUP);
                }
                if (v2_4 != null) {
                    String v4_13 = com.yunke.rpa.api.By.a.y(v2_4);
                    if (v4_13 == null) {
                        v10_0 = 2000;
                    } else {
                        v7_0.a = this;
                        v7_0.b = p26;
                        v7_0.f = 1;
                        v10_0 = 2000;
                        if (com.yunke.rpa.uni.UiObject.B(v4_13, 0, 0, v7_0, 3, 0) == v3_2) {
                        }
                    }
                    v4_7 = this;
                    v7_0.a = v4_7;
                    v7_0.b = v1_0;
                    v7_0.f = 2;
                    if (kotlinx.coroutines.DelayKt.delay(v10_0, v7_0) != v3_2) {
                        v1_8 = v1_0.iterator();
                        v4_1 = v1_8;
                        v1_9 = v4_7;
                        if (!v4_1.hasNext()) {
                            int v1_12 = com.yunke.rpa.api.By.a.R0("完成").w0(1);
                            v7_0.a = 0;
                            v7_0.b = 0;
                            v7_0.c = 0;
                            v7_0.f = 16;
                            v2_2 = v1_12.l0(v10_0, v7_0);
                            if (v2_2 != v3_2) {
                                String v4_16 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                if (v4_16 == null) {
                                    v2_13 = 0;
                                    if (v2_13 != null) {
                                        return 0;
                                    } else {
                                        return "未找到完成按钮";
                                    }
                                } else {
                                    if (!v4_16.H()) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前未选择，准备点击取消返回---");
                                        int v1_18 = com.yunke.rpa.api.By.a.R0("取消").w0(1);
                                        v7_0.f = 18;
                                        v2_2 = v1_18.l0(1000, v7_0);
                                        if (v2_2 != v3_2) {
                                            String v4_18 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                            if (v4_18 == null) {
                                                v7_0.f = 20;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v3_2) {
                                                    v2_13 = kotlin.Unit.INSTANCE;
                                                } else {
                                                }
                                            } else {
                                                v7_0.f = 19;
                                                if (com.yunke.rpa.uni.UiObject.w(v4_18, 0, 0, v7_0, 3, 0) != v3_2) {
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前完成按钮可以选中---");
                                        v7_0.f = 17;
                                        if (com.yunke.rpa.uni.UiObject.w(v4_16, 0, 0, v7_0, 3, 0) != v3_2) {
                                        } else {
                                        }
                                    }
                                }
                            } else {
                            }
                        } else {
                            Object v2_20 = ((String) v4_1.next());
                            int v5_7 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                            v7_0.a = v1_9;
                            v7_0.b = v4_1;
                            v7_0.c = v2_20;
                            v7_0.f = 3;
                            int v5_8 = v5_7.l0(3000, v7_0);
                            if (v5_8 != v3_2) {
                                v5_0 = v1_9;
                                v1_2 = v2_20;
                                v2_2 = v5_8;
                                Object v2_21 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                if (v2_21 != null) {
                                    String v6_6 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    StringBuilder v8_7 = new StringBuilder();
                                    v8_7.append("正在搜索标签：");
                                    v8_7.append(v1_2);
                                    v6_6.f(v8_7.toString());
                                    v7_0.a = v5_0;
                                    v7_0.b = v4_1;
                                    v7_0.c = v1_2;
                                    v7_0.f = 4;
                                    if (v2_21.N0(v1_2, v7_0) != v3_2) {
                                        v7_0.a = v5_0;
                                        v7_0.b = v4_1;
                                        v7_0.c = v1_2;
                                        v7_0.f = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(v10_0, v7_0) != v3_2) {
                                            Object v2_27 = com.yunke.rpa.api.By.a.V0("没有找到").w0(1);
                                            v7_0.a = v5_0;
                                            v7_0.b = v4_1;
                                            v7_0.c = v1_2;
                                            v7_0.f = 6;
                                            v2_2 = v2_27.l0(v10_0, v7_0);
                                            if (v2_2 != v3_2) {
                                                if (((com.yunke.rpa.uni.UiObject) v2_2) == null) {
                                                    int v1_30 = com.yunke.rpa.api.By.a.R0(v1_2).w0(1);
                                                    v7_0.a = v5_0;
                                                    v7_0.b = v4_1;
                                                    v7_0.c = 0;
                                                    v7_0.f = 13;
                                                    v2_2 = v1_30.l0(v10_0, v7_0);
                                                    if (v2_2 != v3_2) {
                                                        v1_8 = v4_1;
                                                        v4_7 = v5_0;
                                                        int v18_2 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                                        if (v18_2 == 0) {
                                                            v4_1 = v1_8;
                                                            v1_9 = v4_7;
                                                        } else {
                                                            Object v2_32 = v18_2.F();
                                                            if (v2_32 == null) {
                                                                v2_32 = "";
                                                            }
                                                            String v6_10 = "未选中";
                                                            Object v2_33 = kotlin.text.StringsKt.contains$default(v2_32, "未选中", 0, 2, 0);
                                                            int v5_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                            if (v2_33 == null) {
                                                                v6_10 = "已选中";
                                                            }
                                                            StringBuilder v8_11 = new StringBuilder();
                                                            v8_11.append("成功搜索到标签，当前状态：");
                                                            v8_11.append(v6_10);
                                                            v5_11.f(v8_11.toString());
                                                            if (v2_33 == null) {
                                                            } else {
                                                                v7_0.a = v4_7;
                                                                v7_0.b = v1_8;
                                                                v7_0.f = 14;
                                                                com.yunke.helper.script.jiKe.JiKeWechatScript$b v21_1 = v7_0;
                                                                if (com.yunke.rpa.uni.UiObject.w(v18_2, 0, 0, v21_1, 3, 0) != v3_2) {
                                                                    v7_0 = v21_1;
                                                                    v7_0.a = v4_7;
                                                                    v7_0.b = v1_8;
                                                                    v7_0.f = 15;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v3_2) {
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未搜索到标签，准备新建标签");
                                                    Object v2_43 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("新建标签").w0(1);
                                                    v7_0.a = v5_0;
                                                    v7_0.b = v4_1;
                                                    v7_0.c = v1_2;
                                                    v7_0.f = 7;
                                                    v2_2 = v2_43.l0(1000, v7_0);
                                                    if (v2_2 != v3_2) {
                                                        int v18_4 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                                        if (v18_4 == 0) {
                                                            v2_44 = 0;
                                                            if (v2_44 != null) {
                                                                v7_0.a = v5_0;
                                                                v7_0.b = v4_1;
                                                                v7_0.c = v1_2;
                                                                v7_0.f = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v3_2) {
                                                                    Object v2_51 = com.yunke.rpa.api.By.a.R0("确定").w0(1);
                                                                    v7_0.a = v5_0;
                                                                    v7_0.b = v4_1;
                                                                    v7_0.c = v1_2;
                                                                    v7_0.f = 10;
                                                                    v2_2 = v2_51.l0(3000, v7_0);
                                                                    if (v2_2 != v3_2) {
                                                                        int v18_6 = ((com.yunke.rpa.uni.UiObject) v2_2);
                                                                        if (v18_6 == 0) {
                                                                            v4_22 = v1_2;
                                                                            v1_34 = v4_1;
                                                                            v2_53 = 0;
                                                                            if (v2_53 != null) {
                                                                                v7_0.a = v5_0;
                                                                                v7_0.b = v1_34;
                                                                                v7_0.c = v4_22;
                                                                                v7_0.f = 12;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v7_0) != v3_2) {
                                                                                    v4_1 = v1_34;
                                                                                    v1_9 = v5_0;
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                return "未找到确定按钮";
                                                                            }
                                                                        } else {
                                                                            v7_0.a = v5_0;
                                                                            v7_0.b = v4_1;
                                                                            v7_0.c = v1_2;
                                                                            v7_0.f = 11;
                                                                            com.yunke.helper.script.jiKe.JiKeWechatScript$b v21_3 = v7_0;
                                                                            if (com.yunke.rpa.uni.UiObject.w(v18_6, 0, 0, v21_3, 3, 0) != v3_2) {
                                                                                v7_0 = v21_3;
                                                                                v2_53 = kotlin.Unit.INSTANCE;
                                                                                v4_22 = v1_2;
                                                                                v1_34 = v4_1;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return "未找到新建标签";
                                                            }
                                                        } else {
                                                            v7_0.a = v5_0;
                                                            v7_0.b = v4_1;
                                                            v7_0.c = v1_2;
                                                            v7_0.f = 8;
                                                            com.yunke.helper.script.jiKe.JiKeWechatScript$b v21_2 = v7_0;
                                                            if (com.yunke.rpa.uni.UiObject.w(v18_4, 0, 0, v21_2, 3, 0) != v3_2) {
                                                                v7_0 = v21_2;
                                                                v2_44 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "未找到标签输入框";
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                    return "未找到设置标签入口";
                }
            case 1:
                v1_0 = ((java.util.List) v7_0.b);
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v10_0 = 2000;
                break;
            case 2:
                v1_0 = ((java.util.List) v7_0.b);
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v10_0 = 2000;
                break;
            case 3:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_8 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_8;
                v10_0 = 2000;
                break;
            case 4:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_6 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_6;
                v10_0 = 2000;
                break;
            case 5:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_4 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_4;
                v10_0 = 2000;
                break;
            case 6:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_2;
                v10_0 = 2000;
                break;
            case 7:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_0 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_0;
                v10_0 = 2000;
                break;
            case 8:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_17 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_17;
                v10_0 = 2000;
                break;
            case 9:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_15 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_15;
                v10_0 = 2000;
                break;
            case 10:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_13 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_13;
                v10_0 = 2000;
                break;
            case 11:
                v1_2 = ((String) v7_0.c);
                v4_1 = ((java.util.Iterator) v7_0.b);
                com.yunke.helper.script.jiKe.JiKeWechatScript v11_11 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_0 = v11_11;
                v10_0 = 2000;
                break;
            case 12:
                int v1_36 = ((java.util.Iterator) v7_0.b);
                String v4_24 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v4_1 = v1_36;
                v1_9 = v4_24;
                v10_0 = 2000;
                break;
            case 13:
                v1_8 = ((java.util.Iterator) v7_0.b);
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v10_0 = 2000;
                break;
            case 14:
                v1_8 = ((java.util.Iterator) v7_0.b);
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v10_0 = 2000;
                break;
            case 15:
                v1_8 = ((java.util.Iterator) v7_0.b);
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v10_0 = 2000;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 17:
            case 19:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v2_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final boolean d()
    {
        int v0_1 = com.yunke.helper.accessibility.n.T("个人");
        if (v0_1 == 0) {
            int v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SEARCH_FRIEND_ITEM);
            if (v0_3 == 0) {
                return 0;
            } else {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----DDDDDDDD----");
                com.yunke.helper.accessibility.n.d1(v0_3);
                return 1;
            }
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----特殊数据啊啊啊----");
            com.yunke.helper.accessibility.n.d1(v0_1);
            return 1;
        }
    }

    public final Object e(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$c)) {
            v1_1 = new com.yunke.helper.script.jiKe.JiKeWechatScript$c(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$c) p17);
            com.yunke.helper.script.jiKe.JiKeWechatScript v2_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$c) p17).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$c) p17).g = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.jiKe.JiKeWechatScript$c v6 = v1_1;
        int v5_4;
        int v7_5;
        int v3_14;
        int v8_2;
        int v3_10;
        int v7_3;
        int v5_8;
        Object v0_1 = v6.e;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_8 = com.yunke.helper.accessibility.n.T("对方拒绝接收你的消息");
                v3_14 = com.yunke.helper.accessibility.n.T("朋友请求已过期，请主动添加对方");
                Object v0_34 = com.yunke.rpa.api.By.a.S0("对方拒绝");
                v6.a = v5_8;
                v6.b = v3_14;
                v6.g = 1;
                v0_1 = v0_34.l0(500, v6);
                if (v0_1 != v1_2) {
                    Object v0_35 = ((com.yunke.rpa.uni.UiObject) v0_1);
                    int v7_11 = com.yunke.rpa.api.By.a.S0("对方账号违反了");
                    v6.a = v5_8;
                    v6.b = v3_14;
                    v6.c = v0_35;
                    v6.g = 2;
                    int v7_12 = v7_11.l0(100, v6);
                    if (v7_12 != v1_2) {
                        v8_2 = v5_8;
                        v5_4 = v0_35;
                        v0_1 = v7_12;
                        v7_5 = v3_14;
                        v3_10 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        Object v0_37 = com.yunke.rpa.api.By.a.S0("请求已过期");
                        v6.a = v8_2;
                        v6.b = v7_5;
                        v6.c = v5_4;
                        v6.d = v3_10;
                        v6.g = 3;
                        v0_1 = v0_37.l0(100, v6);
                        if (v0_1 != v1_2) {
                            if ((v8_2 == 0) && ((v7_5 == 0) && ((v5_4 == 0) && ((v3_10 == 0) && (((com.yunke.rpa.uni.UiObject) v0_1) == null))))) {
                                if (com.yunke.helper.accessibility.n.T("建议确认对方身份后再添加") == null) {
                                    if (com.yunke.helper.accessibility.n.T("操作过于频繁，请稍后再试。") == null) {
                                        Object v0_14 = com.yunke.rpa.api.By.a;
                                        if (v0_14.S0("操作过于频繁").P(-1) == null) {
                                            int v3_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_NOT_ADDED_POP);
                                            if (v3_6 == 0) {
                                            } else {
                                                com.yunke.util.j.c("JdAddFriendScript", "添加好友，有弹窗----");
                                                int v3_7 = com.yunke.helper.accessibility.n.g0(v3_6);
                                                if (android.text.TextUtils.isEmpty(v3_7)) {
                                                } else {
                                                    boolean v4_6 = new StringBuilder();
                                                    v4_6.append("添加好友，弹窗内容----");
                                                    v4_6.append(v3_7);
                                                    com.yunke.util.j.c("JdAddFriendScript", v4_6.toString());
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "nodeInfoText");
                                                    if (!kotlin.text.StringsKt.contains$default(v3_7, "由于对方的隐私设置，你无法", 0, 2, 0)) {
                                                        com.yunke.util.j.c("JdAddFriendScript", "添加好友发送验证消息, ---222----2222");
                                                        v0_14.f();
                                                        return v3_7;
                                                    } else {
                                                        com.yunke.util.j.c("JdAddFriendScript", "添加好友发送验证消息, 由于对方的隐私设置，你无法添加");
                                                        com.yunke.helper.accessibility.n.d1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_POP_WINDOW_OK_BUTTON));
                                                        v6.a = 0;
                                                        v6.b = 0;
                                                        v6.c = 0;
                                                        v6.d = 0;
                                                        v6.g = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(500, v6) != v1_2) {
                                                            com.yunke.rpa.api.By.a.f();
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return "操作过于频繁";
                                } else {
                                    com.yunke.util.j.c("JdAddFriendScript", "---继续添加------");
                                    Object v0_7 = com.yunke.rpa.api.By.a.R0("继续添加");
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.c = 0;
                                    v6.d = 0;
                                    v6.g = 7;
                                    v0_1 = v0_7.l0(100, v6);
                                    if (v0_1 != v1_2) {
                                        int v3_3 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                        if (v3_3 == 0) {
                                            v6.g = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v6) != v1_2) {
                                            } else {
                                                return v1_2;
                                            }
                                        } else {
                                            v6.g = 8;
                                            if (com.yunke.rpa.uni.UiObject.w(v3_3, 0, 0, v6, 3, 0) != v1_2) {
                                            } else {
                                                return v1_2;
                                            }
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                }
                            } else {
                                com.yunke.util.j.d("---byText2!=null || byText3!=null---- || uiObject!=null || uiObject2!=null");
                                v6.a = 0;
                                v6.b = 0;
                                v6.c = 0;
                                v6.d = 0;
                                v6.g = 4;
                                v7_3 = 1000;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                                    com.yunke.rpa.api.By.a.f();
                                    v6.g = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(v7_3, v6) != v1_2) {
                                        com.yunke.rpa.api.By.a.f();
                                        v6.g = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(v7_3, v6) != v1_2) {
                                            return "对方拒绝接收你的消息";
                                        } else {
                                            return v1_2;
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                v3_14 = ((android.view.accessibility.AccessibilityNodeInfo) v6.b);
                v5_8 = ((android.view.accessibility.AccessibilityNodeInfo) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                int v3_12 = ((com.yunke.rpa.uni.UiObject) v6.c);
                int v5_6 = ((android.view.accessibility.AccessibilityNodeInfo) v6.b);
                int v7_7 = ((android.view.accessibility.AccessibilityNodeInfo) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v8_2 = v7_7;
                v7_5 = v5_6;
                v5_4 = v3_12;
                break;
            case 3:
                v3_10 = ((com.yunke.rpa.uni.UiObject) v6.d);
                v5_4 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v7_5 = ((android.view.accessibility.AccessibilityNodeInfo) v6.b);
                v8_2 = ((android.view.accessibility.AccessibilityNodeInfo) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v7_3 = 1000;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v7_3 = 1000;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return "对方拒绝接收你的消息";
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    public final Object f(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$d)) {
            v0_3 = new com.yunke.helper.script.jiKe.JiKeWechatScript$d(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$d) p9);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$d) p9).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$d) p9).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.jiKe.JiKeWechatScript$d v4 = v0_3;
        Object v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PP_DETAIL_ADD2CONTACTS);
            if (v9_3 != null) {
                com.yunke.rpa.uni.UiObject v1_2 = com.yunke.helper.accessibility.n.g0(v9_3);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2, "添加到通讯录")) {
                    return v1_2;
                } else {
                    com.yunke.rpa.uni.UiObject v1_4 = com.yunke.rpa.api.By.a.y(v9_3);
                    if (v1_4 == null) {
                        v4.c = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v4) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        v4.c = 1;
                        if (com.yunke.rpa.uni.UiObject.w(v1_4, 0, 0, v4, 3, 0) != v0_1) {
                        }
                    }
                }
            } else {
                return "找不到添加到通讯录按钮";
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return 0;
    }

    public final Object g(kotlin.coroutines.Continuation p9)
    {
        String v0_4;
        if (!(p9 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$e)) {
            v0_4 = new com.yunke.helper.script.jiKe.JiKeWechatScript$e(this, p9);
        } else {
            v0_4 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$e) p9);
            long v1_5 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$e) p9).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$e) p9).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.jiKe.JiKeWechatScript$e v4 = v0_4;
        Object v9_14;
        Object v9_26;
        Object v9_8 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v9_8);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickRemarkCloseInput---");
                Object v9_13 = com.yunke.rpa.api.By.a.R0("发送添加朋友申请").w0(1);
                v4.c = 1;
                v9_8 = v9_13.l0(500, v4);
                if (v9_8 != v0_2) {
                    v9_14 = ((com.yunke.rpa.uni.UiObject) v9_8);
                    if (v9_14 != null) {
                        if (v9_14 != null) {
                            long v1_13 = v9_14;
                            if (v1_13 == 0) {
                                v9_26 = 0;
                                if (v9_26 != null) {
                                    v4.c = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                v4.c = 5;
                                if (com.yunke.rpa.uni.UiObject.w(v1_13, 0, 0, v4, 3, 0) != v0_2) {
                                    v9_26 = kotlin.Unit.INSTANCE;
                                } else {
                                }
                            }
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickRemarkCloseInput---1111");
                            Object v9_22 = com.yunke.rpa.api.By.a.R0("打招呼内容").w0(1);
                            v4.c = 3;
                            v9_8 = v9_22.l0(500, v4);
                            if (v9_8 != v0_2) {
                                v9_14 = ((com.yunke.rpa.uni.UiObject) v9_8);
                                if (v9_14 != null) {
                                } else {
                                    Object v9_25 = com.yunke.rpa.api.By.a.R0("备注").w0(1);
                                    v4.c = 4;
                                    v9_8 = v9_25.l0(500, v4);
                                    if (v9_8 != v0_2) {
                                        v9_14 = ((com.yunke.rpa.uni.UiObject) v9_8);
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                        Object v9_17 = com.yunke.rpa.api.By.a.R0("设置备注").w0(1);
                        v4.c = 2;
                        v9_8 = v9_17.l0(500, v4);
                        if (v9_8 != v0_2) {
                            v9_14 = ((com.yunke.rpa.uni.UiObject) v9_8);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v9_8);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v9_8);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v9_8);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v9_8);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v9_8);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v9_8);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public final Object h(kotlin.coroutines.Continuation p6)
    {
        kotlin.Pair v6_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.c(v6_0.n(), "coverAddDialog");
        Integer v0_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FRIEND_ERROR_TEXT);
        if (v0_4 == null) {
            return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxInt(0), "");
        } else {
            Integer v0_1 = com.yunke.helper.accessibility.n.g0(v0_4);
            String v2_0 = v6_0.n();
            int v3_1 = new StringBuilder();
            v3_1.append("有Text:");
            v3_1.append(v0_1);
            com.yunke.util.j.c(v2_0, v3_1.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "nodeInfoText");
            if (!kotlin.text.StringsKt.contains$default(v0_1, "用户不存在", 0, 2, 0)) {
                if ((!kotlin.text.StringsKt.contains$default(v0_1, "操作过于频繁", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v0_1, "请稍后再试", 0, 2, 0))) {
                    if (!kotlin.text.StringsKt.contains$default(v0_1, "对方帐号因涉及违规暂不能被加好友", 0, 2, 0)) {
                        com.yunke.util.j.c(v6_0.n(), "不满足，暂时返回2");
                        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxInt(2), v0_1);
                    } else {
                        return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxInt(2), v0_1);
                    }
                } else {
                    return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxInt(-1), v0_1);
                }
            } else {
                return new kotlin.Pair(kotlin.coroutines.jvm.internal.Boxing.boxInt(1), v0_1);
            }
        }
    }

    public final Object i(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$f)) {
            v2_1 = new com.yunke.helper.script.jiKe.JiKeWechatScript$f(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$f) p19);
            Object v3_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$f) p19).e;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$f) p19).e = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.jiKe.JiKeWechatScript v4_0;
        com.yunke.helper.script.jiKe.JiKeWechatScript v4_7;
        com.yunke.helper.script.jiKe.JiKeWechatScript v4_5;
        com.yunke.helper.script.jiKe.JiKeWechatScript v11_1;
        Object v1_3 = v2_1.c;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessageAndAdd---");
                if (p18.r().length() <= 0) {
                    v4_0 = p18;
                    v11_1 = this;
                    if (v4_0.s().length() <= 0) {
                        if (v4_0.p().length() <= 0) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备点击发送按钮...");
                            v2_1.a = v11_1;
                            v2_1.b = v4_0;
                            v2_1.e = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                v2_1.a = v11_1;
                                v2_1.b = v4_0;
                                v2_1.e = 5;
                                v1_3 = v11_1.g(v2_1);
                                if (v1_3 != v3_1) {
                                    if (((Boolean) v1_3).booleanValue()) {
                                        com.yunke.helper.script.jiKe.JiKeWechatScript v4_6 = com.yunke.helper.accessibility.n.T("允许对方看到你的朋友圈、状态、微信运动等。");
                                        if (v4_6 == null) {
                                            v4_7 = v11_1;
                                            v2_1.a = v4_7;
                                            v2_1.b = 0;
                                            v2_1.e = 9;
                                            v1_3 = v4_7.k(v2_1);
                                            if (v1_3 != v3_1) {
                                                if (((String) v1_3) == null) {
                                                    v2_1.a = v4_7;
                                                    v2_1.e = 10;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                        v2_1.a = v4_7;
                                                        v2_1.e = 11;
                                                        if (v4_7.p(v2_1) != v3_1) {
                                                            Object v1_43 = com.yunke.rpa.api.By.a.R0("前往验证");
                                                            v2_1.a = v4_7;
                                                            v2_1.e = 12;
                                                            v1_3 = v1_43.l0(3000, v2_1);
                                                            if (v1_3 != v3_1) {
                                                                if (((com.yunke.rpa.uni.UiObject) v1_3) == null) {
                                                                    v2_1.a = 0;
                                                                    v2_1.e = 16;
                                                                    v1_3 = v4_7.e(v2_1);
                                                                    if (v1_3 != v3_1) {
                                                                        Object v1_54 = ((String) v1_3);
                                                                        if (v1_54 == null) {
                                                                            return 0;
                                                                        } else {
                                                                            return v1_54;
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---有前往验证，准备点击---");
                                                                    v2_1.a = v4_7;
                                                                    v2_1.e = 13;
                                                                    if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                                                        v2_1.a = v4_7;
                                                                        v2_1.e = 14;
                                                                        v1_3 = com.yunke.helper.script.jiKe.JiKeWechatScript.a.k(v2_1);
                                                                        if (v1_3 != v3_1) {
                                                                            if (((String) v1_3) == null) {
                                                                                v2_1.a = v4_7;
                                                                                v2_1.e = 15;
                                                                                if (com.yunke.helper.script.jiKe.JiKeWechatScript.a.p(v2_1) != v3_1) {
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                return "点击发送按钮失败";
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return "点击发送按钮失败";
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.helper.script.Script v12_9 = com.yunke.helper.script.Script.a;
                                            com.yunke.util.j.c(v12_9.n(), "---允许对方看到你的朋友圈");
                                            com.yunke.helper.accessibility.n.d1(v4_6);
                                            com.yunke.util.j.c(v12_9.n(), "允许对方看到你的朋友圈、状态、微信运动等。");
                                            v2_1.a = v11_1;
                                            v2_1.b = 0;
                                            v2_1.e = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                                v4_7 = v11_1;
                                                com.yunke.helper.accessibility.n.G1(com.yunke.helper.accessibility.n.O("android.widget.ScrollView"));
                                                v2_1.a = v4_7;
                                                v2_1.e = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v3_1) {
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        Object v1_24 = com.yunke.helper.script.Script.a;
                                        com.yunke.util.j.c(v1_24.n(), "---点击关闭输入法失败--");
                                        if ((v4_0.s().length() <= 0) && (v4_0.p().length() <= 0)) {
                                        } else {
                                            com.yunke.util.j.c(v1_24.n(), "---手动返回一下--");
                                            com.yunke.rpa.api.By.a.f();
                                            v2_1.a = v11_1;
                                            v2_1.b = 0;
                                            v2_1.e = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                v4_5 = v11_1;
                                                v11_1 = v4_5;
                                            } else {
                                            }
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在设置好友备注...");
                            Object v1_15 = v4_0.p();
                            v2_1.a = v11_1;
                            v2_1.b = v4_0;
                            v2_1.e = 3;
                            if (v11_1.o(v1_15, v2_1) != v3_1) {
                            } else {
                            }
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在设置验证消息内容...");
                        Object v1_9 = v4_0.s();
                        v2_1.a = v11_1;
                        v2_1.b = v4_0;
                        v2_1.e = 2;
                        if (v11_1.n(v1_9, v2_1) != v3_1) {
                        } else {
                        }
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置标签内容...");
                    Object v1_2 = kotlin.collections.CollectionsKt.toMutableList(kotlin.text.StringsKt.split$default(p18.r(), new String[] {","}), 0, 0, 6, 0));
                    v2_1.a = this;
                    v4_0 = p18;
                    v2_1.b = p18;
                    v2_1.e = 1;
                    v1_3 = this.c(v1_2, v2_1);
                    if (v1_3 != v3_1) {
                        v11_1 = this;
                        Object v1_4 = ((String) v1_3);
                        if (v1_4 == null) {
                        } else {
                            return v1_4;
                        }
                    } else {
                    }
                }
            case 1:
                v4_0 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v2_1.b);
                v11_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 2:
                v4_0 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v2_1.b);
                v11_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v4_0 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v2_1.b);
                v11_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                v4_0 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v2_1.b);
                v11_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                v4_0 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v2_1.b);
                v11_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 6:
                v4_5 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 7:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 8:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 9:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 10:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 11:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 12:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 13:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 14:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 15:
                v4_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object j(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$g)) {
            v1_1 = new com.yunke.helper.script.jiKe.JiKeWechatScript$g(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$g) p18);
            com.yunke.helper.script.jiKe.JiKeWechatScript v2_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$g) p18).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$g) p18).h = (v2_2 - -2147483648);
            }
        }
        Object v7_4;
        Object v7_0;
        com.yunke.rpa.uni.UiObject v14_4;
        int v10_4;
        com.yunke.rpa.uni.UiObject v15_1;
        int v10_0;
        com.yunke.rpa.uni.UiObject v14_5;
        int v10_1;
        int v4_1;
        int v0_1 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.h;
        int v8_2 = 3;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v4_1 = 0;
            v7_4 = 5;
            if (v4_1 >= v7_4) {
                return "到达个人信息界面失败";
            } else {
                int v0_14 = com.yunke.rpa.api.By.a.z("更多信息").w0(1);
                v1_1.a = v7_4;
                v1_1.b = v4_1;
                v1_1.h = 1;
                v0_1 = v0_14.l0(500, v1_1);
                if (v0_1 != v3_0) {
                    v10_4 = ((com.yunke.rpa.uni.UiObject) v0_1);
                    int v0_17 = com.yunke.rpa.api.By.a.R0("更多信息").w0(1);
                    v1_1.c = v10_4;
                    v1_1.a = v7_4;
                    v1_1.b = v4_1;
                    v1_1.h = 2;
                    v0_1 = v0_17.l0(500, v1_1);
                    if (v0_1 != v3_0) {
                        int v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        com.yunke.rpa.uni.UiObject v14_2 = com.yunke.rpa.api.By.a.z("头像").w0(1);
                        v1_1.c = v10_4;
                        v1_1.d = v0_2;
                        v1_1.a = v7_4;
                        v1_1.b = v4_1;
                        v1_1.h = v8_2;
                        com.yunke.rpa.uni.UiObject v14_3 = v14_2.l0(500, v1_1);
                        if (v14_3 != v3_0) {
                            v14_4 = v0_2;
                            v0_1 = v14_3;
                            v10_0 = v7_4;
                            v7_0 = v10_4;
                            v15_1 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            int v0_5 = com.yunke.rpa.api.By.a.R0("头像").w0(1);
                            v1_1.c = v7_0;
                            v1_1.d = v14_4;
                            v1_1.e = v15_1;
                            v1_1.a = v10_0;
                            v1_1.b = v4_1;
                            v1_1.h = 4;
                            v0_1 = v0_5.l0(500, v1_1);
                            if (v0_1 != v3_0) {
                                v14_5 = v10_0;
                                v10_1 = v14_4;
                                if (((v7_0 == null) && (v10_1 == 0)) || ((v15_1 == null) && (((com.yunke.rpa.uni.UiObject) v0_1) == null))) {
                                    v1_1.c = 0;
                                    v1_1.d = 0;
                                    v1_1.e = 0;
                                    v1_1.a = v14_5;
                                    v1_1.b = v4_1;
                                    v1_1.h = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) == v3_0) {
                                    }
                                } else {
                                    return 0;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_1.b;
                v7_4 = v1_1.a;
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_0 == 2) {
                    v4_1 = v1_1.b;
                    v7_4 = v1_1.a;
                    v10_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_0 == 3) {
                        v4_1 = v1_1.b;
                        Object v7_5 = v1_1.a;
                        int v10_6 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                        com.yunke.rpa.uni.UiObject v14_7 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                        kotlin.ResultKt.throwOnFailure(v0_1);
                        v10_0 = v7_5;
                        v7_0 = v14_7;
                        v14_4 = v10_6;
                    } else {
                        if (v4_0 == 4) {
                            v4_1 = v1_1.b;
                            v14_5 = v1_1.a;
                            v15_1 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                            v10_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                            v7_0 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                            kotlin.ResultKt.throwOnFailure(v0_1);
                        } else {
                            if (v4_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v4_1 = v1_1.b;
                                v14_5 = v1_1.a;
                                kotlin.ResultKt.throwOnFailure(v0_1);
                                v7_4 = v14_5;
                                v4_1++;
                                v8_2 = 3;
                            }
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object k(kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.jiKe.JiKeWechatScript$h v0_2;
        if (!(p13 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$h)) {
            v0_2 = new com.yunke.helper.script.jiKe.JiKeWechatScript$h(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$h) p13);
            Object v1_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$h) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$h) p13).e = (v1_2 - -2147483648);
            }
        }
        int v2_2;
        String v6_0;
        Object v13_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---scrollClickBtn---");
            v2_2 = 0;
            v6_0 = 5;
            if (v2_2 >= v6_0) {
                return "未找到加好友发送按钮";
            } else {
                int v7_1 = com.yunke.helper.util.WechatUI.ID_ADD_FIREND_BTN;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "ID_ADD_FIREND_BTN");
                Object v13_12 = com.yunke.rpa.api.By.a.X(v7_1).w0(1);
                v0_2.a = v6_0;
                v0_2.b = v2_2;
                v0_2.e = 1;
                v13_1 = v13_12.l0(2000, v0_2);
                if (v13_1 == v1_1) {
                    return v1_1;
                } else {
                    com.yunke.helper.script.jiKe.JiKeWechatScript$h v9 = v0_2;
                    Object v13_5 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v13_5 != null) {
                        v9.e = 2;
                        if (com.yunke.rpa.uni.UiObject.w(v13_5, 0, 0, v9, 3, 0) != v1_1) {
                            v0_2 = v9;
                            v0_2.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---scrollClickBtn---不可见，滑动重新查找---");
                        v2_2++;
                        v0_2 = v9;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = v0_2.b;
                v6_0 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v13_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v13_1);
                    }
                }
            }
        }
        return 0;
    }

    public final Object l(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p21, String p22, kotlin.coroutines.Continuation p23)
    {
        Object v3_1;
        Object v1_0 = p21;
        if (!(p23 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$i)) {
            v3_1 = new com.yunke.helper.script.jiKe.JiKeWechatScript$i(this, p23);
        } else {
            v3_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$i) p23);
            int v4_21 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$i) p23).f;
            if ((v4_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$i) p23).f = (v4_21 - -2147483648);
            }
        }
        com.yunke.helper.script.jiKe.JiKeWechatScript$i v15 = v3_1;
        Object v1_3;
        int v4_6;
        int v5_0;
        int v4_2;
        int v5_5;
        int v2_9;
        int v4_8;
        int v2_14;
        Object v1_1;
        Object v1_2;
        Object v9_1;
        Object v6_6;
        int v2_3 = v15.d;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v15.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_3);
                if (com.yunke.helper.util.g.P()) {
                    if (com.yunke.helper.util.g.I()) {
                        int v2_18 = com.yunke.helper.script.Script.a.n();
                        int v4_23 = com.yunke.util.GsonUtils.a.d(p21);
                        int v5_15 = new StringBuilder();
                        v5_15.append("---searchFriendSendMessage---");
                        v5_15.append(v4_23);
                        com.yunke.util.j.c(v2_18, v5_15.toString());
                        v15.a = this;
                        v15.b = p21;
                        v2_14 = p22;
                        v15.c = p22;
                        v15.f = 1;
                        if (kotlinx.coroutines.DelayKt.delay(400, v15) != v3_2) {
                            v5_0 = this;
                            int v4_0 = kotlinx.coroutines.Dispatchers.getMain();
                            Object v6_1 = new com.yunke.helper.script.jiKe.JiKeWechatScript$j(0);
                            v15.a = v5_0;
                            v15.b = v1_0;
                            v15.c = v2_14;
                            v15.f = 2;
                            if (kotlinx.coroutines.BuildersKt.withContext(v4_0, v6_1, v15) != v3_2) {
                                v4_2 = v1_0;
                                v1_1 = v2_14;
                                v15.a = v5_0;
                                v15.b = v4_2;
                                v15.c = v1_1;
                                v15.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v15) != v3_2) {
                                    int v2_2 = v4_2;
                                    int v11_0 = v5_0;
                                    v15.a = v11_0;
                                    v15.b = v2_2;
                                    v15.c = v1_1;
                                    v15.f = 4;
                                    int v4_5 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v15, 2, 0);
                                    if (v4_5 != v3_2) {
                                        v9_1 = v1_1;
                                        v1_2 = v2_2;
                                        v2_3 = v4_5;
                                        v4_6 = v11_0;
                                        if (((Boolean) v2_3).booleanValue()) {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---WechatAggregateChat--goToChatting--返回首页成功，准备搜索");
                                            int v5_4 = v1_2.t();
                                            v15.a = v4_6;
                                            v15.b = v1_2;
                                            v15.c = v9_1;
                                            v15.f = 5;
                                            v2_9 = 0;
                                            Object v18_1 = v4_6;
                                            v4_8 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v5_4, "", "", "", v9_1, 0, 0, 0, 0, 0, v15, 992, 0);
                                            if (v4_8 != v3_2) {
                                                v5_5 = v1_2;
                                                v1_3 = v9_1;
                                                v6_6 = v18_1;
                                                if (((Boolean) v4_8).booleanValue()) {
                                                    Object v1_4 = v5_5.m();
                                                    v15.a = v2_9;
                                                    v15.b = v2_9;
                                                    v15.c = v2_9;
                                                    v15.f = 7;
                                                    if (v6_6.m(v1_4, v15) != v3_2) {
                                                        return "";
                                                    } else {
                                                    }
                                                } else {
                                                    if (v5_5.n()) {
                                                        v15.a = v2_9;
                                                        v15.b = v2_9;
                                                        v15.c = v2_9;
                                                        v15.f = 6;
                                                        Object v1_7 = v6_6.b(v5_5, v1_3, v15);
                                                        if (v1_7 != v3_2) {
                                                            return v1_7;
                                                        } else {
                                                        }
                                                    } else {
                                                        return "暂未搜索到好友";
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "返回微信首页失败";
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return "微信未安装";
                    }
                } else {
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                Object v1_20 = ((String) v15.c);
                int v4_20 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v15.b);
                v5_0 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_14 = v1_20;
                v1_0 = v4_20;
                break;
            case 2:
                v1_1 = ((String) v15.c);
                v4_2 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v15.b);
                v5_0 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 3:
                v1_1 = ((String) v15.c);
                v4_2 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v15.b);
                v5_0 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 4:
                Object v1_16 = ((String) v15.c);
                int v4_16 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v15.b);
                int v5_9 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v9_1 = v1_16;
                v1_2 = v4_16;
                v4_6 = v5_9;
                break;
            case 5:
                v1_3 = ((String) v15.c);
                int v4_14 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v15.b);
                int v5_7 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v6_6 = v5_7;
                v5_5 = v4_14;
                v4_8 = v2_3;
                v2_9 = 0;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return v2_3;
            case 7:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public final Object m(java.util.List p34, kotlin.coroutines.Continuation p35)
    {
        int v1_1;
        if (!(p35 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$k)) {
            v1_1 = new com.yunke.helper.script.jiKe.JiKeWechatScript$k(this, p35);
        } else {
            v1_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$k) p35);
            com.yunke.helper.script.jiKe.JiKeWechatScript v2_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$k) p35).j;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$k) p35).j = (v2_2 - -2147483648);
            }
        }
        int v13_12;
        StringBuilder v4_1;
        boolean v11_5;
        Object v7_13;
        String v12_12;
        int v20_0;
        StringBuilder v4_3;
        boolean v11_7;
        StringBuilder v4_4;
        boolean v11_8;
        boolean v14_10;
        int v13_0;
        String v12_0;
        int v13_3;
        String v12_2;
        Object v7_4;
        String v12_3;
        String v12_4;
        long v9_0;
        String v12_5;
        String v12_6;
        boolean v11_0;
        boolean v11_1;
        int v13_9;
        int v0_1;
        boolean v11_2;
        int v13_10;
        boolean v11_3;
        StringBuilder v4_0;
        String v12_10;
        boolean v11_4;
        int v0_3 = v1_1.h;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v8_0 = 1500;
        switch (v1_1.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_1 = p34;
                v4_0 = 0;
                v11_1 = 0;
                v12_3 = 1;
                while (v11_1 < v0_1.size()) {
                    long v8_5;
                    Object v7_11;
                    v13_3 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v0_1.get(v11_1));
                    boolean v14_2 = v13_3.h();
                    switch (v14_2.hashCode()) {
                        case 3143036:
                            v8_5 = v1_1;
                            v7_11 = v11_1;
                            if (v14_2.equals("file")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                v8_5.a = v0_1;
                                v8_5.b = v13_3;
                                v8_5.c = v7_11;
                                v8_5.d = v4_0;
                                v8_5.e = v12_3;
                                v8_5.j = 7;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v8_5) != v3_0) {
                                    v11_8 = v4_0;
                                    v1_1 = v8_5;
                                    v4_4 = v12_3;
                                    v12_10 = v7_11;
                                    v1_1.a = v0_1;
                                    v1_1.b = v13_3;
                                    v1_1.c = v12_10;
                                    v1_1.d = v11_8;
                                    v1_1.e = v4_4;
                                    v1_1.j = 8;
                                    Object v17_3 = v1_1;
                                    int v1_11 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v17_3, 2, 0);
                                    if (v1_11 != v3_0) {
                                        v7_13 = v4_4;
                                        v4_0 = v11_8;
                                        v11_7 = v12_10;
                                        v12_12 = v13_3;
                                        v13_12 = v0_1;
                                        v0_3 = v1_11;
                                        v1_1 = v17_3;
                                        if (!((Boolean) v0_3).booleanValue()) {
                                            v9_0 = 1500;
                                            v12_3 = v7_13;
                                            v20_0 = 1;
                                            v11_1 = (v11_7 + 1);
                                            v0_1 = v13_12;
                                            long v8_6;
                                            Object v7_15 = com.yunke.helper.script.Script.a.n();
                                            if (v12_3 == null) {
                                                v8_6 = 0;
                                            } else {
                                                v8_6 = v20_0;
                                            }
                                            int v13_16 = new StringBuilder();
                                            v13_16.append("---发送success状态---");
                                            v13_16.append(v8_6);
                                            com.yunke.util.j.c(v7_15, v13_16.toString());
                                            v8_0 = v9_0;
                                        } else {
                                            v1_1.a = v13_12;
                                            v1_1.b = v12_12;
                                            v1_1.c = v11_7;
                                            v1_1.d = v4_0;
                                            v1_1.j = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                String v24_1 = v12_12.g();
                                                v1_1.a = v13_12;
                                                v1_1.b = 0;
                                                v1_1.c = v11_7;
                                                v1_1.d = v4_0;
                                                v1_1.j = 10;
                                                Object v29 = v1_1;
                                                v0_3 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v24_1, 0, 0, 0, 0, v29, 30, 0);
                                                if (v0_3 != v3_0) {
                                                    v1_1 = v29;
                                                    v12_6 = v11_7;
                                                    v11_5 = v4_0;
                                                    v4_3 = ((Boolean) v0_3).booleanValue();
                                                    v1_1.a = v13_12;
                                                    v1_1.c = v12_6;
                                                    v1_1.d = v11_5;
                                                    v1_1.g = v4_3;
                                                    v1_1.j = 11;
                                                    v9_0 = 1500;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                        v12_3 = v4_3;
                                                        v4_0 = v11_5;
                                                        v11_7 = v12_6;
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    return v3_0;
                                }
                            } else {
                            }
                        case 3556653:
                            if (v14_2.equals("text")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                String v12_8 = v13_3.f();
                                v1_1.a = v0_1;
                                v1_1.b = 0;
                                v1_1.c = v11_1;
                                v1_1.d = v4_0;
                                v1_1.j = 1;
                                Object v7_10 = v11_1;
                                Object v17_2 = v1_1;
                                int v1_3 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v12_8, 0, 0, 0, 0, v17_2, 30, 0);
                                if (v1_3 != v3_0) {
                                    v12_2 = v0_1;
                                    v0_3 = v1_3;
                                    v11_0 = v7_10;
                                    v1_1 = v17_2;
                                    v11_1 = (v11_0 + 1);
                                    v12_3 = ((Boolean) v0_3).booleanValue();
                                    v0_1 = v12_2;
                                    v9_0 = 1500;
                                    v20_0 = 1;
                                } else {
                                    return v3_0;
                                }
                            } else {
                                v8_5 = v1_1;
                                v7_11 = v11_1;
                            }
                        case 100313435:
                            if (v14_2.equals("image")) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                int v13_8 = 1;
                                while(true) {
                                    boolean v14_4 = (v11_1 + v13_8);
                                    if ((v14_4 >= v0_1.size()) || (v13_8 >= 5)) {
                                        break;
                                    }
                                    boolean v14_6 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v0_1.get(v14_4));
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v14_6.h(), "image")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v14_6.h(), "video"))) {
                                        break;
                                    }
                                    v13_8++;
                                }
                                v1_1.a = v0_1;
                                v1_1.b = 0;
                                v1_1.c = v11_1;
                                v1_1.d = v4_0;
                                v1_1.e = v12_3;
                                v1_1.f = v13_8;
                                v1_1.j = 2;
                                if (kotlinx.coroutines.DelayKt.delay(v8_0, v1_1) != v3_0) {
                                    v12_0 = v4_0;
                                    v4_1 = v13_8;
                                    v13_0 = v11_1;
                                    v11_2 = v12_3;
                                    v1_1.a = v0_1;
                                    v1_1.c = v13_0;
                                    v1_1.d = v12_0;
                                    v1_1.e = v11_2;
                                    v1_1.f = v4_1;
                                    v1_1.j = 3;
                                    Object v17_0 = v1_1;
                                    int v1_2 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v17_0, 2, 0);
                                    if (v1_2 != v3_0) {
                                        v7_4 = v11_2;
                                        v11_3 = v12_0;
                                        v12_4 = v13_0;
                                        v13_9 = v0_1;
                                        v0_3 = v1_2;
                                        v1_1 = v17_0;
                                        if (!((Boolean) v0_3).booleanValue()) {
                                            v4_0 = (v4_1 + v11_3);
                                            v11_1 = (v12_4 + v4_1);
                                            v0_1 = v13_9;
                                            v9_0 = 1500;
                                            v20_0 = 1;
                                            v12_3 = v7_4;
                                        } else {
                                            v1_1.a = v13_9;
                                            v1_1.c = v12_4;
                                            v1_1.d = v11_3;
                                            v1_1.e = v4_1;
                                            v1_1.j = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(v8_0, v1_1) != v3_0) {
                                                v1_1.a = v13_9;
                                                v1_1.c = v12_4;
                                                v1_1.d = v11_3;
                                                v1_1.e = v4_1;
                                                v1_1.j = 5;
                                                int v26_0 = v1_1;
                                                com.yunke.helper.script.util.WechatChattingManager v23_0 = v4_1;
                                                int v22 = v11_3;
                                                v0_3 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v22, v23_0, 0, 0, v26_0, 12, 0);
                                                if (v0_3 != v3_0) {
                                                    v14_10 = v13_9;
                                                    v4_1 = v23_0;
                                                    v1_1 = v26_0;
                                                    v13_10 = v12_4;
                                                    v12_5 = v22;
                                                    if (v0_3 != 0) {
                                                        v11_4 = 0;
                                                    } else {
                                                        v11_4 = 1;
                                                    }
                                                    v1_1.a = v14_10;
                                                    v1_1.c = v13_10;
                                                    v1_1.d = v12_5;
                                                    v1_1.e = v11_4;
                                                    v1_1.f = v4_1;
                                                    v1_1.j = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                        v7_4 = v11_4;
                                                        v11_3 = v12_5;
                                                        v12_4 = v13_10;
                                                        v13_9 = v14_10;
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    return v3_0;
                                }
                            }
                        case 112202875:
                            if (v14_2.equals("video")) {
                            }
                            break;
                        default:
                    }
                    v11_1 = (v7_11 + 1);
                    v1_1 = v8_5;
                }
                return "";
            case 1:
                v4_0 = v1_1.d;
                v11_0 = v1_1.c;
                v12_2 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v4_1 = v1_1.f;
                v11_2 = v1_1.e;
                v12_0 = v1_1.d;
                v13_0 = v1_1.c;
                boolean v14_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_1 = v14_1;
                break;
            case 3:
                v4_1 = v1_1.f;
                boolean v11_11 = v1_1.e;
                String v12_16 = v1_1.d;
                int v13_23 = v1_1.c;
                boolean v14_20 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v7_4 = v11_11;
                v11_3 = v12_16;
                v12_4 = v13_23;
                v13_9 = v14_20;
                break;
            case 4:
                v4_1 = v1_1.e;
                v11_3 = v1_1.d;
                v12_4 = v1_1.c;
                v13_9 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 5:
                v4_1 = v1_1.e;
                boolean v11_10 = v1_1.d;
                String v12_15 = v1_1.c;
                int v13_21 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v14_10 = v13_21;
                v13_10 = v12_15;
                v12_5 = v11_10;
                break;
            case 6:
                v4_1 = v1_1.f;
                v11_4 = v1_1.e;
                v12_5 = v1_1.d;
                v13_10 = v1_1.c;
                v14_10 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 7:
                v4_4 = v1_1.e;
                v11_8 = v1_1.d;
                v12_10 = v1_1.c;
                v13_3 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                boolean v14_17 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v0_1 = v14_17;
                break;
            case 8:
                StringBuilder v4_5 = v1_1.e;
                boolean v11_9 = v1_1.d;
                String v12_14 = v1_1.c;
                int v13_18 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                boolean v14_15 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v7_13 = v4_5;
                v4_0 = v11_9;
                v11_7 = v12_14;
                v12_12 = v13_18;
                v13_12 = v14_15;
                break;
            case 9:
                v4_0 = v1_1.d;
                v11_7 = v1_1.c;
                v12_12 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                v13_12 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 10:
                v4_0 = v1_1.d;
                v11_7 = v1_1.c;
                String v12_11 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v13_12 = v12_11;
                break;
            case 11:
                v4_3 = v1_1.g;
                v11_5 = v1_1.d;
                v12_6 = v1_1.c;
                v13_12 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v9_0 = 1500;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    public final Object n(String p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.script.jiKe.JiKeWechatScript$l v0_2;
        if (!(p12 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$l)) {
            v0_2 = new com.yunke.helper.script.jiKe.JiKeWechatScript$l(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$l) p12);
            Object v1_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$l) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$l) p12).e = (v1_2 - -2147483648);
            }
        }
        Object v2_5;
        Object v12_3;
        Object v11_2;
        Object v12_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v12_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_MESSAGE);
            if (v12_3 != null) {
                if ((v12_3 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v12_3.getClassName(), "android.widget.EditText"))) {
                    v12_3 = com.yunke.helper.accessibility.n.G(v12_3, "android.widget.EditText");
                }
                if (v12_3 != null) {
                    com.yunke.helper.accessibility.n.V0(v12_3);
                    v0_2.a = p11;
                    v0_2.b = v12_3;
                    v0_2.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1200, v0_2) != v1_1) {
                        v2_5 = p11;
                        v11_2 = v12_3;
                        Object v11_5 = com.yunke.rpa.api.By.a.y(v11_2);
                        if (v11_5 == null) {
                            v0_2.a = 0;
                            v0_2.b = 0;
                            v0_2.e = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                                return v1_1;
                            }
                        } else {
                            v0_2.a = 0;
                            v0_2.b = 0;
                            v0_2.e = 3;
                            if (v11_5.N0(v2_5, v0_2) != v1_1) {
                            }
                        }
                    }
                } else {
                    return "未找到验证消息输入框";
                }
            } else {
                v0_2.a = p11;
                v0_2.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                    v12_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_MESSAGE);
                }
            }
        } else {
            if (v2_0 == 1) {
                p11 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v11_2 = ((android.view.accessibility.AccessibilityNodeInfo) v0_2.b);
                    v2_5 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object o(String p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.jiKe.JiKeWechatScript$m v0_2;
        if (!(p13 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$m)) {
            v0_2 = new com.yunke.helper.script.jiKe.JiKeWechatScript$m(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$m) p13);
            Object v1_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$m) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$m) p13).e = (v1_2 - -2147483648);
            }
        }
        Object v2_8;
        Object v13_4;
        Object v12_4;
        Object v13_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            v13_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_REMARK);
            if (v13_4 != null) {
                if ((v13_4 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v13_4.getClassName(), "android.widget.EditText"))) {
                    v13_4 = com.yunke.helper.accessibility.n.G(v13_4, "android.widget.EditText");
                }
                if (v13_4 != null) {
                    Object v2_4 = com.yunke.helper.accessibility.n.j0(v13_4);
                    com.yunke.helper.accessibility.n.S0(((float) (v2_4.left + (v2_4.width() / 5))), ((float) v2_4.centerY()));
                    v0_2.a = p12;
                    v0_2.b = v13_4;
                    v0_2.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1200, v0_2) != v1_1) {
                        v2_8 = p12;
                        v12_4 = v13_4;
                        Object v12_7 = com.yunke.rpa.api.By.a.y(v12_4);
                        if (v12_7 == null) {
                            v0_2.a = 0;
                            v0_2.b = 0;
                            v0_2.e = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                                return v1_1;
                            }
                        } else {
                            v0_2.a = 0;
                            v0_2.b = 0;
                            v0_2.e = 3;
                            if (v12_7.N0(v2_8, v0_2) != v1_1) {
                            }
                        }
                    }
                } else {
                    return "未找到备注输入框";
                }
            } else {
                v0_2.a = p12;
                v0_2.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                    v13_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ADD_FIREND_VERIFY_REMARK);
                }
            }
        } else {
            if (v2_0 == 1) {
                p12 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_0 == 2) {
                    v12_4 = ((android.view.accessibility.AccessibilityNodeInfo) v0_2.b);
                    v2_8 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v13_2);
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object p(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.jiKe.JiKeWechatScript$n)) {
            v0_2 = new com.yunke.helper.script.jiKe.JiKeWechatScript$n(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$n) p11);
            Object v1_2 = ((com.yunke.helper.script.jiKe.JiKeWechatScript$n) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWechatScript$n) p11).d = (v1_2 - -2147483648);
            }
        }
        long v2_1;
        Object v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            com.yunke.util.j.c("Script.getScriptTag()", "ActionImagePreviewPerformBack------34444444");
            v0_2.a = this;
            v0_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) != v1_1) {
                v2_1 = this;
                if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && ((com.yunke.helper.accessibility.n.T("正在发送") == null) && (com.yunke.helper.accessibility.n.T("正在发送...") == null))) {
                    v0_2.a = 0;
                    v0_2.d = 4;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    com.yunke.util.j.c("Script.getScriptTag()", "请稍候...");
                    v0_2.a = v2_1;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) != v1_1) {
                        v0_2.a = 0;
                        v0_2.d = 3;
                        if (v2_1.p(v0_2) != v1_1) {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.jiKe.JiKeWechatScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                        return kotlin.Unit.INSTANCE;
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v11_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
