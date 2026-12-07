package com.yunke.helper.script.wework;
public final class WeWorkSendMessageFromSearchScript {
    public static final com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript a;
    public static final int b;

    static WeWorkSendMessageFromSearchScript()
    {
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a = new com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript();
        return;
    }

    private WeWorkSendMessageFromSearchScript()
    {
        return;
    }

    public static synthetic Object d(com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.common.net.entity.TaskMassFriendsEntity p2, com.yunke.repository.db.table.AppInstanceModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.c(p1, p2, p3, p4);
    }

    public final Object a(String p6, String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$a v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$a)) {
            v0_2 = new com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$a(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$a) p8);
            Object v1_2 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$a) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$a) p8).d = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.CoroutineDispatcher v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$b v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if ((p7 != null) && (p7.length() != 0)) {
                kotlinx.coroutines.CoroutineDispatcher v8_8;
                com.yunke.common.net.request.TaskCompleteBody vtmp7 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.login.l0.C().userId).taskKey(p7);
                if ((p6 != null) && (p6.length() != 0)) {
                    v8_8 = -1;
                } else {
                    v8_8 = 3;
                }
                Object v7_2 = vtmp7.doStatus(v8_8);
                kotlinx.coroutines.CoroutineDispatcher v8_9 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$b v2_6 = new com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$b(v7_2, 0);
                v0_2.a = p6;
                v0_2.d = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v8_9, v2_6, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p6 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        if (p6 == null) {
            p6 = "";
        }
        return p6;
    }

    public final Object b(com.yunke.common.net.entity.TaskEntity p20, com.yunke.common.net.entity.TaskMassFriendsEntity p21, kotlin.coroutines.Continuation p22)
    {
        String v1_1;
        if (!(p22 instanceof com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$c)) {
            v1_1 = new com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$c(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$c) p22);
            com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v2_2 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$c) p22).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$c) p22).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$c v6 = v1_1;
        int v11_1;
        StringBuilder v5_4;
        String v3_0;
        StringBuilder v5_8;
        String v3_8;
        String v3_11;
        Object v17_0;
        Object v0_26;
        Object v0_17 = v6.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_17);
                Object v0_29 = com.yunke.rpa.api.By.a.R0("发消息").m("android.widget.TextView");
                v6.a = p20;
                v6.b = p21;
                v6.e = 1;
                Object v0_30 = v0_29.l0(2000, v6);
                if (v0_30 != v1_2) {
                    v5_8 = v0_30;
                    v0_26 = p20;
                    v3_11 = p21;
                    StringBuilder v5_10 = ((com.yunke.rpa.uni.UiObject) v5_8);
                    if (v5_10 == null) {
                        v17_0 = v3_11;
                        v11_1 = 0;
                        v3_0 = v0_26;
                        if (v3_0.getType() != 2) {
                            if (v3_0.getType() == 3) {
                                Object v0_6 = v3_0.getVideos();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "taskEntity.videos");
                                if (!v0_6.isEmpty()) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送图片/视频");
                                    v6.a = v3_0;
                                    v6.b = v11_1;
                                    v6.e = 4;
                                    v0_17 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow("图片", v6);
                                    if (v0_17 != v1_2) {
                                        if (!((Boolean) v0_17).booleanValue()) {
                                        } else {
                                            int v4_5;
                                            if (v3_0.getType() != 2) {
                                                v4_5 = v3_0.getVideos();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "taskEntity.videos");
                                            } else {
                                                v4_5 = v3_0.getPics();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "taskEntity.pics");
                                            }
                                            int v4_6 = v4_5.size();
                                            String v3_4;
                                            if (v3_0.getType() != 3) {
                                                v3_4 = 0;
                                            } else {
                                                v3_4 = 1;
                                            }
                                            v6.a = v11_1;
                                            v6.e = 5;
                                            if (com.yunke.helper.script.util.WeworkScriptUtil.a.h(0, v4_6, v3_4, v6) != v1_2) {
                                            } else {
                                                return v1_2;
                                            }
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                }
                            }
                            Object v0_8 = v3_0.getContent();
                            if ((v0_8 != null) && (v0_8.length() != 0)) {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送文字内容");
                                int v4_1 = v17_0.getUserAdditionalField1();
                                if (v4_1 == 0) {
                                    v4_1 = "";
                                }
                                String v3_1 = v3_0.getContent();
                                StringBuilder v5_1 = new StringBuilder();
                                v5_1.append(v4_1);
                                v5_1.append(v3_1);
                                String v3_2 = v5_1.toString();
                                v6.a = v11_1;
                                v6.b = v11_1;
                                v6.e = 6;
                                if (com.yunke.helper.script.util.WeworkScriptUtil.a.k0(v3_2, v6) != v1_2) {
                                }
                            } else {
                                return "消息素材异常，请核对消息是否存在";
                            }
                        } else {
                            Object v0_3 = v3_0.getPics();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "taskEntity.pics");
                            if (v0_3.isEmpty()) {
                            }
                        }
                    } else {
                        v6.a = v0_26;
                        v6.b = v3_11;
                        v6.e = 2;
                        v11_1 = 0;
                        if (com.yunke.rpa.uni.UiObject.w(v5_10, 0, 0, v6, 3, 0) != v1_2) {
                            v5_4 = v0_26;
                            v3_8 = v3_11;
                            v6.a = v5_4;
                            v6.b = v3_8;
                            v6.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                v17_0 = v3_8;
                                v3_0 = v5_4;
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
            case 1:
                v3_11 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v6.b);
                StringBuilder v5_7 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_17);
                v5_8 = v0_17;
                v0_26 = v5_7;
                break;
            case 2:
                v3_8 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v6.b);
                v5_4 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_17);
                v11_1 = 0;
                break;
            case 3:
                v3_8 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v6.b);
                v5_4 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_17);
                v11_1 = 0;
                break;
            case 4:
                v3_0 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_17);
                v11_1 = 0;
                break;
            case 5:
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_17);
                v11_1 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v11_1;
    }

    public final Object c(com.yunke.common.net.entity.TaskEntity p12, com.yunke.common.net.entity.TaskMassFriendsEntity p13, com.yunke.repository.db.table.AppInstanceModel p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$d v0_2;
        if (!(p15 instanceof com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$d)) {
            v0_2 = new com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$d(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$d) p15);
            Object v1_2 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$d) p15).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$d) p15).g = (v1_2 - -2147483648);
            }
        }
        Object v13_2;
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_4;
        Object v13_3;
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_5;
        Object v13_8;
        int v2_1;
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_15;
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_3;
        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_11;
        com.yunke.helper.script.util.WeworkScriptUtil v14_9;
        com.yunke.helper.script.util.WeworkScriptUtil v14_5;
        Object v13_6;
        Object v15_3 = v0_2.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_3);
                Object v15_2 = com.yunke.helper.script.Script.a.n();
                int v2_2 = com.blankj.utilcode.util.k0.v(p12);
                int v8_1 = new StringBuilder();
                v8_1.append("------taskEntity--");
                v8_1.append(v2_2);
                com.yunke.util.j.c(v15_2, v8_1.toString());
                v0_2.a = this;
                v0_2.b = p12;
                v0_2.c = p13;
                v0_2.d = p14;
                v0_2.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                    v2_1 = this;
                    if (p14 != null) {
                        v0_2.a = v2_1;
                        v0_2.b = p12;
                        v0_2.c = p13;
                        v0_2.d = 0;
                        v0_2.g = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                            v13_3 = p12;
                            v12_4 = p13;
                            v14_9 = v2_1;
                            int v2_6 = com.yunke.helper.UiApp.mContext;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "mContext");
                            Object v15_8 = com.yunke.helper.utils.AppUtils.a.k(v2_6);
                            int v2_8 = com.yunke.helper.script.Script.a.n();
                            int v8_6 = new StringBuilder();
                            v8_6.append("已装版本：企业微信V");
                            v8_6.append(v15_8);
                            com.yunke.util.j.c(v2_8, v8_6.toString());
                            v0_2.a = v14_9;
                            v0_2.b = v13_3;
                            v0_2.c = v12_4;
                            v0_2.g = 4;
                            v15_3 = com.yunke.helper.script.util.WeworkScriptUtil.c0(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, v0_2, 1, 0);
                            if (v15_3 != v1_1) {
                                if (((Boolean) v15_3).booleanValue()) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在前往搜索界面");
                                    v0_2.a = v14_9;
                                    v0_2.b = v13_3;
                                    v0_2.c = v12_4;
                                    v0_2.g = 6;
                                    v15_3 = com.yunke.helper.script.util.WeworkScriptUtil.a.p(v0_2);
                                    if (v15_3 != v1_1) {
                                        if (((Boolean) v15_3).booleanValue()) {
                                            v0_2.a = v14_9;
                                            v0_2.b = v13_3;
                                            v0_2.c = v12_4;
                                            v0_2.g = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                                int v2_12 = v12_4.getPhone();
                                                if (v2_12 == 0) {
                                                    v2_12 = "";
                                                }
                                                int v3_1 = v12_4.getNickName();
                                                if (v3_1 == 0) {
                                                    v3_1 = "";
                                                }
                                                v0_2.a = v14_9;
                                                v0_2.b = v13_3;
                                                v0_2.c = v12_4;
                                                v0_2.g = 9;
                                                v15_3 = com.yunke.helper.script.util.WeworkScriptUtil.a.i0(v2_12, v3_1, 1, v0_2);
                                                if (v15_3 != v1_1) {
                                                    Object v13_4 = v12_4;
                                                    v12_5 = v13_3;
                                                    Object v15_21 = ((String) v15_3);
                                                    if (v15_21 == null) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("搜索好友成功，准备发消息");
                                                        Object v15_25 = com.yunke.helper.script.Script.a.n();
                                                        int v2_14 = v12_5.getContent();
                                                        int v3_3 = new StringBuilder();
                                                        v3_3.append("------content--");
                                                        v3_3.append(v2_14);
                                                        com.yunke.util.j.c(v15_25, v3_3.toString());
                                                        v0_2.a = v14_9;
                                                        v0_2.b = v12_5;
                                                        v0_2.c = 0;
                                                        v0_2.g = 19;
                                                        v15_3 = v14_9.b(v12_5, v13_4, v0_2);
                                                        if (v15_3 != v1_1) {
                                                            v13_6 = v14_9;
                                                            Object v15_27 = ((String) v15_3);
                                                            if (v15_27 == null) {
                                                                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_7 = v12_5.getTaskKey();
                                                                v0_2.a = 0;
                                                                v0_2.b = 0;
                                                                v0_2.g = 21;
                                                                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_8 = v13_6.a("", v12_7, v0_2);
                                                                if (v12_8 != v1_1) {
                                                                    return v12_8;
                                                                } else {
                                                                }
                                                            } else {
                                                                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_9 = v12_5.getTaskKey();
                                                                v0_2.a = 0;
                                                                v0_2.b = 0;
                                                                v0_2.g = 20;
                                                                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_10 = com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a(v15_27, v12_9, v0_2);
                                                                if (v12_10 != v1_1) {
                                                                    return v12_10;
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v15_21, "用户重复，不做发送消息")) {
                                                            if (v13_4.isAddFriend()) {
                                                                com.yunke.helper.script.util.WeworkScriptUtil v14_15 = v13_4.getPhone();
                                                                if ((v14_15 != null) && (v14_15.length() != 0)) {
                                                                    Object v15_28 = v13_4.getPhone();
                                                                    if (v15_28 == null) {
                                                                        v15_28 = "";
                                                                    }
                                                                    v0_2.a = v12_5;
                                                                    v0_2.b = v13_4;
                                                                    v0_2.c = 0;
                                                                    v0_2.g = 11;
                                                                    v15_3 = com.yunke.helper.script.util.WeworkScriptUtil.a.v(v15_28, v0_2);
                                                                    if (v15_3 != v1_1) {
                                                                        v13_8 = v12_5;
                                                                        v12_11 = v13_4;
                                                                        Object v15_29 = ((String) v15_3);
                                                                        if ((v15_29 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v15_29, "发消息"))) {
                                                                            Object v13_9 = v13_8.getTaskKey();
                                                                            v0_2.a = 0;
                                                                            v0_2.b = 0;
                                                                            v0_2.g = 12;
                                                                            com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_14 = com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a(v15_29, v13_9, v0_2);
                                                                            if (v12_14 != v1_1) {
                                                                                return v12_14;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            Object v15_30 = v12_11.getRemark();
                                                                            if (v15_30 == null) {
                                                                                v15_30 = "";
                                                                            }
                                                                            int v2_18 = new java.util.ArrayList();
                                                                            com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_16 = v12_11.getMessage();
                                                                            if (v12_16 == null) {
                                                                                v12_16 = "";
                                                                            }
                                                                            v0_2.a = v13_8;
                                                                            v0_2.b = 0;
                                                                            v0_2.g = 13;
                                                                            v15_3 = com.yunke.helper.script.util.WeworkScriptUtil.a.c(v15_30, v2_18, v12_16, v0_2);
                                                                            if (v15_3 != v1_1) {
                                                                                v12_15 = v13_8;
                                                                                Object v15_31 = ((String) v15_3);
                                                                                if (v15_31.length() <= 0) {
                                                                                    v0_2.a = v12_15;
                                                                                    v0_2.g = 15;
                                                                                    if (com.yunke.helper.script.util.WeworkScriptUtil.c0(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, v0_2, 1, 0) != v1_1) {
                                                                                        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_17 = v12_15.getTaskKey();
                                                                                        v0_2.a = 0;
                                                                                        v0_2.g = 16;
                                                                                        com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_18 = com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a("", v12_17, v0_2);
                                                                                        if (v12_18 != v1_1) {
                                                                                            return v12_18;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_19 = v12_15.getTaskKey();
                                                                                    v0_2.a = 0;
                                                                                    v0_2.g = 14;
                                                                                    com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_21 = com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a(v15_31, v12_19, v0_2);
                                                                                    if (v12_21 != v1_1) {
                                                                                        return v12_21;
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v15_21, "未搜索到数据")) {
                                                                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_22 = v12_5.getTaskKey();
                                                                v0_2.a = 0;
                                                                v0_2.b = 0;
                                                                v0_2.c = 0;
                                                                v0_2.g = 18;
                                                                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_23 = com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a(v15_21, v12_22, v0_2);
                                                                if (v12_23 != v1_1) {
                                                                    return v12_23;
                                                                } else {
                                                                }
                                                            } else {
                                                                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_24 = v12_5.getTaskKey();
                                                                v0_2.a = v15_21;
                                                                v0_2.b = 0;
                                                                v0_2.c = 0;
                                                                v0_2.g = 17;
                                                                if (com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a("", v12_24, v0_2) == v1_1) {
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_26 = v12_5.getTaskKey();
                                                            v0_2.a = v15_21;
                                                            v0_2.b = 0;
                                                            v0_2.c = 0;
                                                            v0_2.g = 10;
                                                            if (com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a("", v12_26, v0_2) == v1_1) {
                                                            }
                                                        }
                                                        return v15_21;
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            v0_2.a = 0;
                                            v0_2.b = 0;
                                            v0_2.c = 0;
                                            v0_2.g = 7;
                                            com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_30 = v14_9.a("前往搜索界面失败", 0, v0_2);
                                            if (v12_30 != v1_1) {
                                                return v12_30;
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    v0_2.a = 0;
                                    v0_2.b = 0;
                                    v0_2.c = 0;
                                    v0_2.g = 5;
                                    com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_34 = v14_9.a("返回企业微信首页失败", 0, v0_2);
                                    if (v12_34 != v1_1) {
                                        return v12_34;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.script.util.WeworkScriptUtil v14_2 = kotlinx.coroutines.Dispatchers.getMain();
                        Object v15_6 = new com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript$e(0);
                        v0_2.a = v2_1;
                        v0_2.b = p12;
                        v0_2.c = p13;
                        v0_2.d = 0;
                        v0_2.g = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v14_2, v15_6, v0_2) != v1_1) {
                            v13_2 = p12;
                            v12_3 = p13;
                            v14_5 = v2_1;
                            p13 = v12_3;
                            p12 = v13_2;
                            v2_1 = v14_5;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.d);
                p13 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v0_2.c);
                p12 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_1 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 2:
                v12_3 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v0_2.c);
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v14_5 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 3:
                v12_4 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v0_2.c);
                v13_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v14_9 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 4:
                v12_4 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v0_2.c);
                v13_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v14_9 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v15_3;
            case 6:
                v12_4 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v0_2.c);
                v13_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v14_9 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v15_3;
            case 8:
                v12_4 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v0_2.c);
                v13_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v14_9 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 9:
                v12_4 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v0_2.c);
                v13_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v14_9 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 10:
            case 17:
                com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript v12_38 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v12_38;
            case 11:
                v12_11 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v0_2.b);
                v13_8 = ((com.yunke.common.net.entity.TaskEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v15_3;
            case 13:
                v12_15 = ((com.yunke.common.net.entity.TaskEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v15_3;
            case 15:
                v12_15 = ((com.yunke.common.net.entity.TaskEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v15_3;
            case 18:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v15_3;
            case 19:
                v12_5 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v13_6 = ((com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v15_3;
            case 21:
                kotlin.ResultKt.throwOnFailure(v15_3);
                return v15_3;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }
}
