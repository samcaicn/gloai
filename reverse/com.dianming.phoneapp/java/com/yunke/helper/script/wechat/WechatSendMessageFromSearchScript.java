package com.yunke.helper.script.wechat;
public final class WechatSendMessageFromSearchScript {
    public static final com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript a;
    public static final int b;

    static WechatSendMessageFromSearchScript()
    {
        com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript.a = new com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript();
        return;
    }

    private WechatSendMessageFromSearchScript()
    {
        return;
    }

    public static synthetic Object e(com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.common.net.entity.TaskMassFriendsEntity p2, com.yunke.repository.db.table.AppInstanceModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.d(p1, p2, p3, p4);
    }

    public final Object a(String p6, String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$a v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$a)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$a(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$a) p8);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$a) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$a) p8).d = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.CoroutineDispatcher v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$b v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlinx.coroutines.CoroutineDispatcher v8_7;
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.common.net.request.TaskCompleteBody vtmp6 = new com.yunke.common.net.request.TaskCompleteBody().setHosting(com.yunke.util.TaskAutoManager.a.k()).userId(com.yunke.login.l0.C().userId).taskKey(p7);
            if ((p6 != null) && (p6.length() != 0)) {
                v8_7 = -1;
            } else {
                v8_7 = 3;
            }
            Object v7_2 = vtmp6.doStatus(v8_7);
            kotlinx.coroutines.CoroutineDispatcher v8_8 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$b v2_6 = new com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$b(v7_2, 0);
            v0_2.a = p6;
            v0_2.d = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v8_8, v2_6, v0_2) == v1_1) {
                return v1_1;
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

    public final Object b(com.yunke.common.net.entity.TaskMassFriendsEntity p18, kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$c)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$c(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$c) p19);
            com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript v2_2 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$c) p19).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$c) p19).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$c v14 = v1_1;
        Object v0_1 = v14.a;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatChattingManager v3_0 = v14.c;
        if (v3_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            Object v0_2 = p18.getWechat();
            if (v0_2 == null) {
                v0_2 = "";
            }
            String v6 = p18.getNickName();
            if (v6 == null) {
                v6 = "";
            }
            String v8;
            String v7_0 = p18.getPhone();
            if (v7_0 != null) {
                v8 = v7_0;
            } else {
                v8 = "";
            }
            v14.c = 1;
            v0_1 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v0_2, "", v6, "", v8, 0, 0, 0, 0, 0, v14, 960, 0);
            if (v0_1 == v1_2) {
                return v1_2;
            }
        } else {
            if (v3_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v0_1);
            }
        }
        if (((Boolean) v0_1).booleanValue()) {
            return 0;
        } else {
            return "搜索客户信息失败";
        }
    }

    public final Object c(com.yunke.common.net.entity.TaskEntity p18, String p19, kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$d)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$d(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$d) p20);
            com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript v2_2 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$d) p20).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$d) p20).d = (v2_2 - -2147483648);
            }
        }
        long v3_8;
        int v9;
        com.yunke.common.net.entity.TaskEntity v10_1;
        long v3_1;
        Object v0_14;
        int v6_0 = v1_1;
        Object v0_5 = v6_0.b;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v3_4 = v6_0.d;
        if (v3_4 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            Object v0_10 = p18.getContent();
            if ((v0_10 != null) && (v0_10.length() != 0)) {
                Object v0_12 = p18.getContent();
                int v7_1 = new StringBuilder();
                v7_1.append(p19);
                v7_1.append(v0_12);
                Object v0_13 = v7_1.toString();
                v6_0.a = p18;
                v6_0.d = 1;
                v9 = v6_0;
                v0_14 = 2;
                if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v0_13, 0, 0, 0, 0, v9, 30, 0) != v1_3) {
                    v3_8 = p18;
                    v10_1 = v3_8;
                    if ((v10_1.getType() == v0_14) || (v10_1.getType() == 3)) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送图片/视频");
                        v9.a = v10_1;
                        v9.d = v0_14;
                        v0_5 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v9, 2, 0);
                        if (v0_5 != v1_3) {
                            v3_1 = v10_1;
                            if (((Boolean) v0_5).booleanValue()) {
                                v9.a = v3_1;
                                v9.d = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v9) != v1_3) {
                                    long v3_2 = v3_1.getPicCount();
                                    v9.a = 0;
                                    v9.d = 4;
                                    v0_5 = com.yunke.helper.script.util.WechatChattingManager.a.n(0, v3_2, v9);
                                    if (v0_5 != v1_3) {
                                        Object v0_6 = ((String) v0_5);
                                        if (v0_6 == null) {
                                            v9.d = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v9) == v1_3) {
                                                return v1_3;
                                            }
                                        } else {
                                            return v0_6;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                v0_14 = 2;
                v9 = v6_0;
                v10_1 = p18;
            }
        } else {
            if (v3_4 == 1) {
                v3_8 = ((com.yunke.common.net.entity.TaskEntity) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_14 = 2;
                v9 = v6_0;
            } else {
                if (v3_4 == 2) {
                    v3_1 = ((com.yunke.common.net.entity.TaskEntity) v6_0.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                    v9 = v6_0;
                } else {
                    if (v3_4 == 3) {
                        v3_1 = ((com.yunke.common.net.entity.TaskEntity) v6_0.a);
                        kotlin.ResultKt.throwOnFailure(v0_5);
                        v9 = v6_0;
                    } else {
                        if (v3_4 == 4) {
                            kotlin.ResultKt.throwOnFailure(v0_5);
                            v9 = v6_0;
                        } else {
                            if (v3_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_5);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object d(com.yunke.common.net.entity.TaskEntity p19, com.yunke.common.net.entity.TaskMassFriendsEntity p20, com.yunke.repository.db.table.AppInstanceModel p21, kotlin.coroutines.Continuation p22)
    {
        Object v3_1;
        Object v1_0 = p21;
        if (!(p22 instanceof com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$e)) {
            v3_1 = new com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$e(this, p22);
        } else {
            v3_1 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$e) p22);
            com.yunke.common.net.entity.TaskEntity v4_21 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$e) p22).g;
            if ((v4_21 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$e) p22).g = (v4_21 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$e v7 = v3_1;
        String v6_11;
        com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript v8_7;
        String v6_12;
        int v12_0;
        com.yunke.common.net.entity.TaskEntity v4_10;
        com.yunke.common.net.entity.TaskEntity v4_1;
        Object v2_0;
        com.yunke.common.net.entity.TaskEntity v4_12;
        String v6_1;
        com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript v8_1;
        Object v2_3 = v7.e;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v16 = 0;
        switch (v7.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_3);
                if (com.yunke.helper.util.g.P()) {
                    com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript v8_3;
                    com.yunke.common.net.entity.TaskEntity v4_3 = p19.getType();
                    if (p21 != null) {
                        v8_3 = 0;
                    } else {
                        v8_3 = 1;
                    }
                    int v9_1 = new StringBuilder();
                    v9_1.append("---taskEntity.type--");
                    v9_1.append(v4_3);
                    v9_1.append("----model==null-");
                    v9_1.append(v8_3);
                    com.yunke.util.LogUtils.a.c(v9_1.toString());
                    v7.a = this;
                    v2_0 = p19;
                    v7.b = p19;
                    v4_1 = p20;
                    v7.c = p20;
                    v7.d = p21;
                    v7.g = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                        v8_1 = this;
                        if (v1_0 == null) {
                            String v6_6 = kotlinx.coroutines.Dispatchers.getMain();
                            int v9_3 = new com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript$f(0);
                            v7.a = v8_1;
                            v7.b = v2_0;
                            v7.c = v4_1;
                            v7.d = v1_0;
                            v7.g = 2;
                            if (kotlinx.coroutines.BuildersKt.withContext(v6_6, v9_3, v7) == v3_2) {
                            }
                        }
                        v6_1 = v2_0;
                        v7.a = v8_1;
                        v7.b = v6_1;
                        v7.c = v4_1;
                        v7.d = v1_0;
                        v7.g = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v3_2) {
                            Object v2_6 = v4_1;
                            String v10_2 = v6_1;
                            com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript v11 = v8_1;
                            String v6_8;
                            if (v1_0 == null) {
                                v6_8 = 0;
                            } else {
                                v6_8 = v1_0.getIndex();
                            }
                            v7.a = v11;
                            v7.b = v10_2;
                            v7.c = v2_6;
                            v7.d = v1_0;
                            v7.g = 4;
                            v12_0 = 0;
                            com.yunke.common.net.entity.TaskEntity v4_9 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v6_8, 0, v7, 2, 0);
                            if (v4_9 != v3_2) {
                                v4_10 = v2_6;
                                v2_3 = v4_9;
                                v6_11 = v10_2;
                                v8_7 = v11;
                                if (((Boolean) v2_3).booleanValue()) {
                                    v7.a = v8_7;
                                    v7.b = v6_11;
                                    v7.c = v4_10;
                                    v7.d = v1_0;
                                    v7.g = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(500, v7) != v3_2) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("搜索好友信息中，请勿操作屏幕");
                                        v7.a = v8_7;
                                        v7.b = v6_11;
                                        v7.c = v4_10;
                                        v7.d = v1_0;
                                        v7.g = 6;
                                        v2_3 = v8_7.b(v4_10, v7);
                                        if (v2_3 != v3_2) {
                                            Object v2_15 = ((String) v2_3);
                                            if (v2_15 == null) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发消息，请勿操作屏幕");
                                                v7.a = v8_7;
                                                v7.b = v6_11;
                                                v7.c = v4_10;
                                                v7.d = v1_0;
                                                v7.g = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v3_2) {
                                                    Object v2_20 = v4_10.getUserAdditionalField1();
                                                    if (v2_20 == null) {
                                                        v2_20 = "";
                                                    }
                                                    v7.a = v8_7;
                                                    v7.b = v6_11;
                                                    v7.c = v1_0;
                                                    v7.d = v12_0;
                                                    v7.g = 9;
                                                    v2_3 = v8_7.c(v6_11, v2_20, v7);
                                                    if (v2_3 != v3_2) {
                                                        v4_12 = v6_11;
                                                        v6_12 = v8_7;
                                                        Object v2_21 = ((String) v2_3);
                                                        if (v2_21 == null) {
                                                            v7.a = v6_12;
                                                            v7.b = v4_12;
                                                            v7.c = v1_0;
                                                            v7.g = 11;
                                                            if (kotlinx.coroutines.DelayKt.delay(500, v7) != v3_2) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送完成，即将返回首页");
                                                                Object v2_26 = v4_12.getTaskKey();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_26, "taskEntity.taskKey");
                                                                v7.a = v1_0;
                                                                v7.b = v12_0;
                                                                v7.c = v12_0;
                                                                v7.g = 12;
                                                                if (v6_12.a("", v2_26, v7) != v3_2) {
                                                                    if (v1_0 != null) {
                                                                        v16 = v1_0.getIndex();
                                                                    }
                                                                    int v5_5 = v16;
                                                                    v7.a = v12_0;
                                                                    v7.g = 13;
                                                                    if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v5_5, 0, v7, 2, 0) != v3_2) {
                                                                        return "";
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            com.yunke.common.net.entity.TaskEntity v4_15 = v4_12.getTaskKey();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_15, "taskEntity.taskKey");
                                                            v7.a = v12_0;
                                                            v7.b = v12_0;
                                                            v7.c = v12_0;
                                                            v7.g = 10;
                                                            Object v1_8 = com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript.a.a(v2_21, v4_15, v7);
                                                            if (v1_8 != v3_2) {
                                                                return v1_8;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.common.net.entity.TaskEntity v4_16 = v6_11.getTaskKey();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_16, "taskEntity.taskKey");
                                                v7.a = v12_0;
                                                v7.b = v12_0;
                                                v7.c = v12_0;
                                                v7.d = v12_0;
                                                v7.g = 7;
                                                Object v1_10 = com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript.a.a(v2_15, v4_16, v7);
                                                if (v1_10 != v3_2) {
                                                    return v1_10;
                                                } else {
                                                }
                                            }
                                        } else {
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
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.d);
                v4_1 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v7.c);
                String v6_3 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_0 = v6_3;
                break;
            case 2:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.d);
                v4_1 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v7.c);
                v6_1 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 3:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.d);
                v4_1 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v7.c);
                v6_1 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 4:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.d);
                v4_10 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v7.c);
                v6_11 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v8_7 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_0 = 0;
                break;
            case 5:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.d);
                v4_10 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v7.c);
                v6_11 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v8_7 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_0 = 0;
                break;
            case 6:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.d);
                v4_10 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v7.c);
                v6_11 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v8_7 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_0 = 0;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return v2_3;
            case 8:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.d);
                v4_10 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v7.c);
                v6_11 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v8_7 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_0 = 0;
                break;
            case 9:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.c);
                v4_12 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v6_12 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_0 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return v2_3;
            case 11:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.c);
                v4_12 = ((com.yunke.common.net.entity.TaskEntity) v7.b);
                v6_12 = ((com.yunke.helper.script.wechat.WechatSendMessageFromSearchScript) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_0 = 0;
                break;
            case 12:
                v1_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7.a);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v12_0 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }
}
