package com.yunke.helper.script.wechat;
public final class WechatLabelSyncingScript {
    public static final com.yunke.helper.script.wechat.WechatLabelSyncingScript a;
    private static com.yunke.repository.model.TiktokSendActionModel b;
    private static int c;
    private static com.yunke.common.net.entity.TaskEntity d;
    public static final int e;

    static WechatLabelSyncingScript()
    {
        com.yunke.helper.script.wechat.WechatLabelSyncingScript.a = new com.yunke.helper.script.wechat.WechatLabelSyncingScript();
        com.yunke.helper.script.wechat.WechatLabelSyncingScript.e = 8;
        return;
    }

    private WechatLabelSyncingScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wechat.WechatLabelSyncingScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g(p1);
    }

    public static final synthetic Object b(com.yunke.helper.script.wechat.WechatLabelSyncingScript p0, int p1, int p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.h(p1, p2, p3, p4);
    }

    public static synthetic Object e(com.yunke.helper.script.wechat.WechatLabelSyncingScript p0, java.util.List p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.d(p1, p2, p3);
    }

    private final Object g(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.wechat.WechatLabelSyncingScript$e)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatLabelSyncingScript$e(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$e) p5);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$e) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$e) p5).c = (v1_2 - -2147483648);
            }
        }
        Boolean v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.c = 1;
            v5_1 = com.yunke.helper.script.util.WechatScriptUtil.a.K(v0_3);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        Boolean v5_5 = ((com.yunke.repository.model.TiktokSendActionModel) v5_1);
        com.yunke.helper.script.wechat.WechatLabelSyncingScript.b = v5_5;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v5_5 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((android.text.TextUtils.isEmpty(v5_5.getId()) ^ 1));
    }

    private final Object h(int p11, int p12, String p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.wechat.WechatLabelSyncingScript$f v0_2;
        if (!(p14 instanceof com.yunke.helper.script.wechat.WechatLabelSyncingScript$f)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatLabelSyncingScript$f(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$f) p14);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$f) p14).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$f) p14).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatScriptUtil v14_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.TaskCompleteBody v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            com.yunke.helper.script.util.WechatScriptUtil v14_3 = com.yunke.helper.script.Script.a.n();
            com.yunke.common.net.request.TaskCompleteBody v2_1 = com.yunke.helper.script.wechat.WechatLabelSyncingScript.d;
            com.yunke.common.net.entity.TaskEntity v4 = 0;
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
                v2_1 = 0;
            }
            com.yunke.common.net.request.TaskCompleteBody v2_4;
            int v7 = 2;
            if (v2_1.getConditionContents().size() != com.yunke.helper.script.wechat.WechatLabelSyncingScript.c) {
                v2_4 = 2;
            } else {
                v2_4 = 3;
            }
            StringBuilder v6_2 = new StringBuilder();
            v6_2.append("提交---");
            v6_2.append(v2_4);
            com.yunke.util.j.a(v14_3, v6_2.toString());
            com.yunke.common.net.request.TaskCompleteBody v2_7 = new com.yunke.common.net.request.TaskCompleteBody();
            v2_7.setId(p11);
            v2_7.status = p12;
            v2_7.reason = p13;
            Object v11_1 = com.yunke.helper.script.wechat.WechatLabelSyncingScript.d;
            if (v11_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
                v11_1 = 0;
            }
            if (v11_1.getConditionContents().size() == com.yunke.helper.script.wechat.WechatLabelSyncingScript.c) {
                v7 = 3;
            }
            v2_7.setDoStatus(v7);
            Object v11_4 = com.yunke.helper.script.wechat.WechatLabelSyncingScript.d;
            if (v11_4 != null) {
                v4 = v11_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getTaskEntity");
            }
            v2_7.setTaskKey(v4.getTaskKey());
            v0_2.a = p13;
            v0_2.d = 1;
            if (com.yunke.helper.script.util.WechatScriptUtil.a.m0(v2_7, v0_2) != v1_1) {
                return p13;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                Object v11_10 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
                return v11_10;
            }
        }
    }

    public final Object c(com.yunke.common.net.entity.WhatsAppFriendInfoEntity p24, kotlin.coroutines.Continuation p25)
    {
        String v2_1;
        if (!(p25 instanceof com.yunke.helper.script.wechat.WechatLabelSyncingScript$a)) {
            v2_1 = new com.yunke.helper.script.wechat.WechatLabelSyncingScript$a(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$a) p25);
            Object v3_21 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$a) p25).g;
            if ((v3_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$a) p25).g = (v3_21 - -2147483648);
            }
        }
        java.util.List v6_0 = v2_1;
        String[] v17_0;
        int v13_0;
        Object v3_10;
        com.yunke.helper.script.wechat.WechatLabelSyncingScript v4_12;
        String v5_4;
        String v12_5;
        Object v3_11;
        String v5_2;
        Object v1_1;
        Object v8_1;
        String v5_11;
        Object v3_1;
        int v7_0;
        Object v3_12;
        Object v3_13;
        String v5_12;
        Object v3_4;
        Object v8_12;
        String v5_8;
        int v7_3;
        Object v1_3 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v6_0.a = this;
                v3_4 = p24;
                v6_0.b = p24;
                v6_0.g = 1;
                v1_3 = com.yunke.helper.script.util.WechatScriptUtil.a.Q(v6_0);
                if (v1_3 != v2_2) {
                    v5_4 = this;
                    if (((Boolean) v1_3).booleanValue()) {
                        v6_0.a = v5_4;
                        v6_0.b = v3_4;
                        v6_0.g = 2;
                        v1_3 = com.yunke.helper.script.util.WechatScriptUtil.a.t(v6_0);
                        if (v1_3 != v2_2) {
                            Object v1_7 = ((String) v1_3);
                            if (v1_7 == null) {
                                v6_0.a = v5_4;
                                v6_0.b = v3_4;
                                v6_0.g = 4;
                                v1_3 = com.yunke.helper.script.util.WechatScriptUtil.a.C0(v6_0);
                                if (v1_3 != v2_2) {
                                    Object v1_9 = ((String) v1_3);
                                    if (v1_9 == null) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---进入了标签页----");
                                        Object v1_13 = new kotlin.jvm.internal.Ref$BooleanRef();
                                        v1_13.element = 1;
                                        v6_0.a = v5_4;
                                        v6_0.b = v3_4;
                                        v6_0.c = v1_13;
                                        v6_0.d = 1;
                                        v6_0.g = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                                            v7_3 = v5_4;
                                            v5_2 = v3_4;
                                            v3_1 = v1_13;
                                            v1_1 = 1;
                                            Object v8_4 = v5_2.getDelLabels();
                                            if ((v8_4 != null) && (v8_4.length() != 0)) {
                                                Object v8_7 = com.yunke.helper.script.Script.a.n();
                                                int v9_0 = v5_2.getDelLabels();
                                                com.yunke.helper.script.wechat.WechatLabelSyncingScript v4_1 = new StringBuilder();
                                                v4_1.append("----当前有要删除的标签---");
                                                v4_1.append(v9_0);
                                                com.yunke.util.j.c(v8_7, v4_1.toString());
                                                Object v8_8 = v5_2.getDelLabels();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_8, "infoEntity.delLabels");
                                                Object v8_9 = kotlin.text.StringsKt.split$default(v8_8, new String[] {","}), 0, 0, 6, 0);
                                                v6_0.a = v7_3;
                                                v6_0.b = v5_2;
                                                v6_0.c = v3_1;
                                                v6_0.d = v1_1;
                                                v6_0.g = 7;
                                                v7_0 = v6_0;
                                                v17_0 = v5_2;
                                                v13_0 = 0;
                                                if (com.yunke.helper.script.util.WechatScriptUtil.z0(com.yunke.helper.script.util.WechatScriptUtil.a, v8_9, 0, 0, v7_0, 4, 0) != v2_2) {
                                                    v3_10 = v1_1;
                                                    v8_1 = v7_3;
                                                    v5_8 = v3_1;
                                                    v1_1 = v3_10;
                                                    v3_11 = v5_8;
                                                    String v5_9 = v17_0;
                                                    com.yunke.helper.script.wechat.WechatLabelSyncingScript v4_6 = v5_9.getAddLabels();
                                                    if ((v4_6 != null) && (v4_6.length() != 0)) {
                                                        com.yunke.helper.script.wechat.WechatLabelSyncingScript v4_9 = com.yunke.helper.script.Script.a.n();
                                                        java.util.List v6_2 = v5_9.getAddLabels();
                                                        int v9_6 = new StringBuilder();
                                                        v9_6.append("----当前有要添加的标签---");
                                                        v9_6.append(v6_2);
                                                        com.yunke.util.j.c(v4_9, v9_6.toString());
                                                        java.util.List v6_4 = v5_9.getAddLabels();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "infoEntity.addLabels");
                                                        java.util.List v6_5 = kotlin.text.StringsKt.split$default(v6_4, new String[] {","}), 0, 0, 6, 0);
                                                        v7_0.a = v8_1;
                                                        v7_0.b = v5_9;
                                                        v7_0.c = v3_11;
                                                        v7_0.d = v1_1;
                                                        v7_0.g = 8;
                                                        com.yunke.helper.script.wechat.WechatLabelSyncingScript v4_11 = com.yunke.helper.script.util.WechatScriptUtil.a.d(v6_5, v7_0);
                                                        if (v4_11 != v2_2) {
                                                            v3_13 = v1_1;
                                                            v1_3 = v4_11;
                                                            v4_12 = v5_9;
                                                            v5_11 = v3_11;
                                                            if (((String) v1_3) == null) {
                                                                v7_0.a = v8_1;
                                                                v7_0.b = v4_12;
                                                                v7_0.c = v5_11;
                                                                v7_0.d = v3_13;
                                                                v7_0.g = 10;
                                                                if (com.yunke.helper.script.util.WechatScriptUtil.a.A0(v7_0) != v2_2) {
                                                                    Object v1_24 = com.yunke.rpa.api.By.a.q("Button").n0("完成").C(1);
                                                                    v7_0.a = v8_1;
                                                                    v7_0.b = v4_12;
                                                                    v7_0.c = v5_11;
                                                                    v7_0.d = v3_13;
                                                                    v7_0.g = 11;
                                                                    v1_3 = v1_24.l0(2000, v7_0);
                                                                    if (v1_3 != v2_2) {
                                                                        v12_5 = v4_12;
                                                                        Object v1_26;
                                                                        int v9_9 = v3_13;
                                                                        com.yunke.helper.script.wechat.WechatLabelSyncingScript v11_2 = v5_11;
                                                                        Object v3_14 = v8_1;
                                                                        Object v1_25 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                        if (v1_25 == null) {
                                                                            v1_26 = v3_14;
                                                                        } else {
                                                                            v7_0.a = v3_14;
                                                                            v7_0.b = v12_5;
                                                                            v7_0.c = v11_2;
                                                                            v7_0.d = v9_9;
                                                                            v7_0.g = 12;
                                                                            java.util.List v6_12 = v7_0;
                                                                            v1_26 = v3_14;
                                                                            v7_0 = v6_12;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v1_25, 0, 0, v6_12, 3, 0) == v2_2) {
                                                                            }
                                                                        }
                                                                        v8_12 = v1_26;
                                                                        v3_12 = v9_9;
                                                                        v5_12 = v11_2;
                                                                        v7_0.a = v8_12;
                                                                        v7_0.b = v12_5;
                                                                        v7_0.c = v5_12;
                                                                        v7_0.d = v3_12;
                                                                        v7_0.g = 13;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v2_2) {
                                                                            int v10_2;
                                                                            com.yunke.helper.script.wechat.WechatLabelSyncingScript v4_16 = v5_12.element;
                                                                            if ((v4_16 == null) || (v3_12 == null)) {
                                                                                if ((v4_16 != null) || (v3_12 != null)) {
                                                                                    if (v3_12 != null) {
                                                                                        if (v4_16 != null) {
                                                                                            v10_2 = 0;
                                                                                        } else {
                                                                                            v10_2 = 4;
                                                                                        }
                                                                                    } else {
                                                                                        v10_2 = 3;
                                                                                    }
                                                                                } else {
                                                                                    v10_2 = 2;
                                                                                }
                                                                            } else {
                                                                                v10_2 = 1;
                                                                            }
                                                                            Object v1_28 = v12_5.getId();
                                                                            v7_0.a = v13_0;
                                                                            v7_0.b = v13_0;
                                                                            v7_0.c = v13_0;
                                                                            v7_0.g = 14;
                                                                            if (v8_12.h(v1_28, v10_2, "", v7_0) != v2_2) {
                                                                                return v13_0;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----标签新增失败---");
                                                                v7_0.a = v8_1;
                                                                v7_0.b = v4_12;
                                                                v7_0.c = v5_11;
                                                                v7_0.d = v3_13;
                                                                v7_0.g = 9;
                                                                if (com.yunke.helper.script.util.WechatScriptUtil.a.z(v7_0) != v2_2) {
                                                                    v5_11.element = 0;
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        v4_12 = v5_9;
                                                        v5_11 = v3_11;
                                                        v3_13 = v1_1;
                                                    }
                                                } else {
                                                }
                                            } else {
                                                v13_0 = 0;
                                                v17_0 = v5_2;
                                                v7_0 = v6_0;
                                                v8_1 = v7_3;
                                                v3_11 = v3_1;
                                            }
                                        } else {
                                        }
                                    } else {
                                        Object v3_19 = v3_4.getId();
                                        v6_0.a = 0;
                                        v6_0.b = 0;
                                        v6_0.g = 5;
                                        Object v1_30 = com.yunke.helper.script.wechat.WechatLabelSyncingScript.a.h(v3_19, 2, v1_9, v6_0);
                                        if (v1_30 != v2_2) {
                                            return v1_30;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                Object v3_20 = v3_4.getId();
                                v6_0.a = 0;
                                v6_0.b = 0;
                                v6_0.g = 3;
                                Object v1_31 = com.yunke.helper.script.wechat.WechatLabelSyncingScript.a.h(v3_20, 2, v1_7, v6_0);
                                if (v1_31 != v2_2) {
                                    return v1_31;
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        return "进入客户详情页面失败";
                    }
                } else {
                }
            case 1:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v5_4 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 2:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v5_4 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return v1_3;
            case 4:
                v3_4 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v5_4 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return v1_3;
            case 6:
                Object v3_0 = v6_0.d;
                String v5_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                int v7_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                Object v8_3 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = v3_0;
                v3_1 = v5_1;
                v5_2 = v7_2;
                v7_3 = v8_3;
                break;
            case 7:
                v3_10 = v6_0.d;
                v5_8 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                int v7_22 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 0;
                v17_0 = v7_22;
                v7_0 = v6_0;
                break;
            case 8:
                v3_13 = v6_0.d;
                v5_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                int v7_20 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 0;
                v4_12 = v7_20;
                v7_0 = v6_0;
                break;
            case 9:
                v3_13 = v6_0.d;
                v5_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                int v7_18 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 0;
                v4_12 = v7_18;
                v7_0 = v6_0;
                break;
            case 10:
                v3_13 = v6_0.d;
                v5_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                int v7_16 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 0;
                v4_12 = v7_16;
                v7_0 = v6_0;
                break;
            case 11:
                v3_13 = v6_0.d;
                v5_11 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                int v7_14 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 0;
                v12_5 = v7_14;
                v7_0 = v6_0;
                break;
            case 12:
                v3_12 = v6_0.d;
                v5_12 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                int v7_12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v8_12 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 0;
                v12_5 = v7_12;
                v7_0 = v6_0;
                break;
            case 13:
                v3_12 = v6_0.d;
                v5_12 = ((kotlin.jvm.internal.Ref$BooleanRef) v6_0.c);
                int v7_9 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v6_0.b);
                v8_12 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 0;
                v12_5 = v7_9;
                v7_0 = v6_0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v13_0 = 0;
                return v13_0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object d(java.util.List p29, int p30, kotlin.coroutines.Continuation p31)
    {
        com.yunke.helper.script.wechat.WechatLabelSyncingScript v2_0;
        String v1_1;
        if (!(p31 instanceof com.yunke.helper.script.wechat.WechatLabelSyncingScript$b)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wechat.WechatLabelSyncingScript$b(this, p31);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$b) p31);
            com.yunke.helper.script.wechat.WechatLabelSyncingScript v2_2 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$b) p31).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$b) p31).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        String v1_3;
        kotlin.Unit v12_4;
        int v10_0;
        java.util.List v14_3;
        kotlin.Unit v13_2;
        kotlin.Unit v12_3;
        String v4_3;
        String v4_1;
        com.yunke.helper.script.wechat.WechatLabelSyncingScript v0_8;
        kotlin.Unit v12_2;
        kotlin.Unit v13_1;
        com.yunke.helper.script.wechat.WechatLabelSyncingScript v0_1 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_2 = v1_1.g;
        Object v9_7 = 2;
        int v10_1 = 1;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v0_8 = p29;
            v4_3 = v1_1;
            v12_4 = v2_0;
            v1_3 = p30;
            if ((v0_8 != null) && (!v0_8.isEmpty())) {
                kotlin.Unit v13_11 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_8.remove(0));
                com.yunke.helper.script.wechat.WechatLabelSyncingScript.c = (com.yunke.helper.script.wechat.WechatLabelSyncingScript.c + v10_1);
                String v15_0 = v13_11.getFriendThirdId();
                if (v15_0 == null) {
                    v15_0 = "";
                }
                String v16_0 = v13_11.getFriendRemark();
                if (v16_0 == null) {
                    v16_0 = "";
                }
                String v17_0 = v13_11.getFriendNickName();
                if (v17_0 == null) {
                    v17_0 = "";
                }
                int v18_0 = v13_11.getFriendPhone();
                v4_3.a = v12_4;
                v4_3.b = v0_8;
                v4_3.c = v13_11;
                v4_3.d = v1_3;
                v4_3.g = v10_1;
                com.yunke.helper.script.wechat.WechatLabelSyncingScript v26 = v13_11;
                String v23_1 = v4_3;
                String v4_0 = v12_4;
                kotlin.Unit v12_1 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v15_0, v16_0, v17_0, "", v18_0, 0, 0, 0, 0, 0, v23_1, 992, 0);
                if (v12_1 != v3_0) {
                    v13_1 = v0_8;
                    v14_3 = v4_0;
                    v0_1 = v12_1;
                    v12_2 = v26;
                    v4_1 = v1_3;
                    v1_1 = v23_1;
                    if (!((Boolean) v0_1).booleanValue()) {
                        Object v9_0 = v12_2.getId();
                        v1_1.a = v14_3;
                        v1_1.b = v13_1;
                        v1_1.c = 0;
                        v1_1.d = v4_1;
                        v1_1.g = 4;
                        v10_0 = 2;
                        if (v14_3.h(v9_0, 2, "", v1_1) != v3_0) {
                            v12_3 = v13_1;
                            v13_2 = v14_3;
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----客户搜索失败");
                            v1_1.a = v13_2;
                            v1_1.b = v12_3;
                            v1_1.d = v4_1;
                            v1_1.g = 5;
                            int v18_2 = v1_1;
                            String v16_2 = v4_1;
                            if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v16_2, 0, v18_2, 2, 0) != v3_0) {
                                v1_3 = v16_2;
                                v4_3 = v18_2;
                                if ((!v12_3.isEmpty()) && (com.yunke.helper.script.Script.a.v())) {
                                    v9_7 = v10_0;
                                    v0_8 = v12_3;
                                    v12_4 = v13_2;
                                    v10_1 = 1;
                                } else {
                                    return kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----搜索成功---准备去设置标签");
                        v1_1.a = v14_3;
                        v1_1.b = v13_1;
                        v1_1.c = v12_2;
                        v1_1.d = v4_1;
                        v1_1.g = v9_7;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                            v1_1.a = v14_3;
                            v1_1.b = v13_1;
                            v1_1.c = 0;
                            v1_1.d = v4_1;
                            v1_1.g = 3;
                            if (v14_3.c(v12_2, v1_1) != v3_0) {
                                v12_3 = v13_1;
                                v13_2 = v14_3;
                                v10_0 = 2;
                            }
                        }
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_2 == 1) {
                v4_1 = v1_1.d;
                v12_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_1.c);
                v13_1 = ((java.util.List) v1_1.b);
                v14_3 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_2 == 2) {
                    v4_1 = v1_1.d;
                    v12_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_1.c);
                    v13_1 = ((java.util.List) v1_1.b);
                    v14_3 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_2 == 3) {
                        v4_1 = v1_1.d;
                        v12_3 = ((java.util.List) v1_1.b);
                        v13_2 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    } else {
                        if (v4_2 == 4) {
                            v4_1 = v1_1.d;
                            v12_3 = ((java.util.List) v1_1.b);
                            v13_2 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_1);
                            v10_0 = 2;
                        } else {
                            if (v4_2 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                String v4_5 = v1_1.d;
                                v12_3 = ((java.util.List) v1_1.b);
                                v13_2 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v1_1.a);
                                kotlin.ResultKt.throwOnFailure(v0_1);
                                v4_3 = v1_1;
                                v1_3 = v4_5;
                                v10_0 = 2;
                            }
                        }
                    }
                }
            }
        }
        return v3_0;
    }

    public final Object f(com.yunke.common.net.entity.TaskEntity p18, kotlin.coroutines.Continuation p19)
    {
        String v3_2;
        int v1_0 = p18;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatLabelSyncingScript$c)) {
            v3_2 = new com.yunke.helper.script.wechat.WechatLabelSyncingScript$c(this, p19);
        } else {
            v3_2 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$c) p19);
            int v4_4 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$c) p19).i;
            if ((v4_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatLabelSyncingScript$c) p19).i = (v4_4 - -2147483648);
            }
        }
        String v3_1;
        String v2_4;
        int v1_2;
        int v1_1;
        int v4_2;
        Object v12_0;
        String v5_1;
        String v3_4;
        String v5_0;
        Object v13_12;
        Object v11_5;
        String v10_2;
        String v10_1;
        Object v11_4;
        Object v12_5;
        String v2_5;
        String v10_0;
        String v5_8;
        String v2_1 = v3_2.g;
        int v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v3_2.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                if (com.yunke.helper.util.g.P()) {
                    com.yunke.helper.script.wechat.WechatLabelSyncingScript.c = 0;
                    com.yunke.helper.script.wechat.WechatLabelSyncingScript.d = p18;
                    v3_2.a = this;
                    v3_2.b = p18;
                    v3_2.i = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v3_2) != v4_1) {
                        v5_0 = this;
                        v3_2.a = v5_0;
                        v3_2.b = v1_0;
                        v3_2.i = 2;
                        v2_1 = com.yunke.helper.script.util.WechatScriptUtil.a.O(v3_2);
                        if (v2_1 != v4_1) {
                            String v2_3 = ((Number) v2_1).intValue();
                            if (v2_3 == null) {
                                v2_3 = 1;
                            }
                            v12_0 = v5_0;
                            v10_0 = 0;
                            v5_1 = v3_2;
                            v3_1 = v2_3;
                            v2_4 = v1_0;
                            v1_1 = v3_1;
                            if (v10_0 >= v1_1) {
                            } else {
                                Object v11_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                Object v13_0 = (v10_0 + 1);
                                int v14_1 = new StringBuilder();
                                v14_1.append("打开第");
                                v14_1.append(v13_0);
                                v14_1.append("个微信");
                                v11_1.f(v14_1.toString());
                                Object v11_2 = kotlinx.coroutines.Dispatchers.getMain();
                                Object v13_4 = new com.yunke.helper.script.wechat.WechatLabelSyncingScript$d(v10_0, 0);
                                v5_1.a = v12_0;
                                v5_1.b = v2_4;
                                v5_1.d = v3_1;
                                v5_1.e = v10_0;
                                v5_1.f = v1_1;
                                v5_1.i = 3;
                                if (kotlinx.coroutines.BuildersKt.withContext(v11_2, v13_4, v5_1) != v4_1) {
                                    v11_4 = v2_4;
                                    v2_5 = v1_1;
                                    v1_2 = v10_0;
                                    v10_1 = v3_1;
                                    v3_2 = v5_1;
                                    String v5_2 = com.yunke.helper.script.util.WechatScriptUtil.a;
                                    if (v5_2.Z()) {
                                        if (com.yunke.helper.script.util.WechatScriptUtil.j0(v5_2, v1_2, 0, 2, 0)) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                            v3_2.a = v12_0;
                                            v3_2.b = v11_4;
                                            v3_2.d = v10_1;
                                            v3_2.e = v1_2;
                                            v3_2.f = v2_5;
                                            v3_2.i = 5;
                                            String v5_7 = v12_0.g(v3_2);
                                            if (v5_7 != v4_1) {
                                                v5_8 = v1_2;
                                                v1_1 = v2_5;
                                                v2_1 = v5_7;
                                                if (((Boolean) v2_1).booleanValue()) {
                                                    String v2_11 = v11_4;
                                                    v11_5 = v12_0;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备开始查询");
                                                    Object v13_8 = com.yunke.helper.script.wechat.WechatLabelSyncingScript.b;
                                                    if (v13_8 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                        v13_8 = 0;
                                                    }
                                                    Object v13_10 = v13_8.getId();
                                                    int v14_3 = v2_11.getConditionContents();
                                                    v3_2.a = v11_5;
                                                    v3_2.b = v2_11;
                                                    v3_2.c = v11_5;
                                                    v3_2.d = v10_1;
                                                    v3_2.e = v5_8;
                                                    v3_2.f = v1_1;
                                                    v3_2.i = 7;
                                                    Object v12_4 = com.yunke.helper.script.util.WechatScriptUtil.a.P(v13_10, v14_3, v3_2);
                                                    if (v12_4 != v4_1) {
                                                        v12_5 = v2_11;
                                                        v2_1 = v12_4;
                                                        v13_12 = v11_5;
                                                        String v2_13 = ((java.util.List) v2_1);
                                                        v3_2.a = v13_12;
                                                        v3_2.b = v12_5;
                                                        v3_2.c = 0;
                                                        v3_2.d = v10_1;
                                                        v3_2.e = v5_8;
                                                        v3_2.f = v1_1;
                                                        v3_2.i = 8;
                                                        if (v11_5.d(v2_13, v5_8, v3_2) != v4_1) {
                                                            v10_2 = v3_2;
                                                            v3_1 = v10_1;
                                                            v2_4 = v12_5;
                                                            v12_0 = v13_12;
                                                            v10_0 = (v5_8 + 1);
                                                            v5_1 = v10_2;
                                                        } else {
                                                            return v4_1;
                                                        }
                                                    } else {
                                                        return v4_1;
                                                    }
                                                } else {
                                                    v3_2.a = v12_0;
                                                    v3_2.b = v11_4;
                                                    v3_2.d = v10_1;
                                                    v3_2.e = v5_8;
                                                    v3_2.f = v1_1;
                                                    v3_2.i = 6;
                                                    v2_1 = v12_0.g(v3_2);
                                                    if (v2_1 != v4_1) {
                                                        if (((Boolean) v2_1).booleanValue()) {
                                                        } else {
                                                            if (v5_8 != (v10_1 - 1)) {
                                                                v2_4 = v11_4;
                                                            } else {
                                                                return "未进入首页";
                                                            }
                                                        }
                                                    } else {
                                                        return v4_1;
                                                    }
                                                }
                                            } else {
                                                return v4_1;
                                            }
                                        } else {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                            if (v1_2 != (v10_1 - 1)) {
                                            } else {
                                                return "未找到主界面";
                                            }
                                        }
                                    } else {
                                        com.yunke.rpa.api.By.a.U();
                                        v3_2.a = v11_4;
                                        v3_2.b = 0;
                                        v3_2.d = v10_1;
                                        v3_2.e = v1_2;
                                        v3_2.i = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_2) != v4_1) {
                                            v4_2 = v10_1;
                                            v3_4 = v11_4;
                                            if (v1_2 != (v4_2 - 1)) {
                                                v2_4 = v3_4;
                                            } else {
                                                return "未登录";
                                            }
                                        } else {
                                            return v4_1;
                                        }
                                    }
                                } else {
                                    return v4_1;
                                }
                            }
                        } else {
                            return v4_1;
                        }
                    } else {
                        return v4_1;
                    }
                } else {
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                v1_0 = ((com.yunke.common.net.entity.TaskEntity) v3_2.b);
                v5_0 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 2:
                v1_0 = ((com.yunke.common.net.entity.TaskEntity) v3_2.b);
                v5_0 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 3:
                int v1_12 = v3_2.f;
                String v5_12 = v3_2.e;
                v10_1 = v3_2.d;
                v11_4 = ((com.yunke.common.net.entity.TaskEntity) v3_2.b);
                v12_0 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_5 = v1_12;
                v1_2 = v5_12;
                break;
            case 4:
                v1_2 = v3_2.e;
                v4_2 = v3_2.d;
                v3_4 = ((com.yunke.common.net.entity.TaskEntity) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 5:
                v1_1 = v3_2.f;
                v5_8 = v3_2.e;
                v10_1 = v3_2.d;
                v11_4 = ((com.yunke.common.net.entity.TaskEntity) v3_2.b);
                v12_0 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 6:
                v1_1 = v3_2.f;
                v5_8 = v3_2.e;
                v10_1 = v3_2.d;
                v11_4 = ((com.yunke.common.net.entity.TaskEntity) v3_2.b);
                v12_0 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 7:
                v1_1 = v3_2.f;
                v5_8 = v3_2.e;
                v10_1 = v3_2.d;
                v11_5 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v3_2.c);
                v12_5 = ((com.yunke.common.net.entity.TaskEntity) v3_2.b);
                v13_12 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 8:
                v1_1 = v3_2.f;
                v5_8 = v3_2.e;
                String v10_5 = v3_2.d;
                Object v11_7 = ((com.yunke.common.net.entity.TaskEntity) v3_2.b);
                v12_0 = ((com.yunke.helper.script.wechat.WechatLabelSyncingScript) v3_2.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_2 = v3_2;
                v3_1 = v10_5;
                v2_4 = v11_7;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (com.yunke.helper.script.wechat.WechatLabelSyncingScript.c == v2_4.getConditionContents().size()) {
            return "";
        } else {
            return "还没完成";
        }
    }
}
