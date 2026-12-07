package com.yunke.helper.script.wechat;
public final class WechatSearchFriendSendMessageTaskScript {
    public static final com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript a;
    public static final int b;

    static WechatSearchFriendSendMessageTaskScript()
    {
        com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript.a = new com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript();
        return;
    }

    private WechatSearchFriendSendMessageTaskScript()
    {
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$a)) {
            v0_4 = new com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$a(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$a) p15);
            com.yunke.rpa.uni.UiObject v1_14 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$a) p15).d;
            if ((v1_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$a) p15).d = (v1_14 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$a v4 = v0_4;
        Object v15_32;
        com.yunke.rpa.uni.UiObject v1_18;
        com.yunke.rpa.uni.UiObject v1_9;
        Object v15_16;
        com.yunke.rpa.uni.UiObject v13;
        Object v15_2 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_2);
                Object v15_31 = com.yunke.rpa.api.By.a.q("TextView").r0("查找手机/QQ号");
                v4.a = this;
                v4.d = 1;
                v15_2 = v15_31.l0(2000, v4);
                if (v15_2 != v0_1) {
                    v13 = this;
                    com.yunke.rpa.uni.UiObject v1_24 = ((com.yunke.rpa.uni.UiObject) v15_2);
                    if (v1_24 == null) {
                        v15_32 = 0;
                        if (v15_32 != null) {
                            v4.a = v13;
                            v4.d = 3;
                            if (com.yunke.helper.script.util.WechatScriptUtil.a.e(v4) != v0_1) {
                                v1_9 = v13;
                                v4.a = v1_9;
                                v4.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                    v4.a = v1_9;
                                    v4.d = 5;
                                    v15_2 = com.yunke.helper.script.util.WechatScriptUtil.a.S(v4);
                                    if (v15_2 != v0_1) {
                                        Object v15_3 = ((String) v15_2);
                                        if (v15_3 == null) {
                                            com.yunke.helper.ui.windows.Windows.a.d0(0);
                                            v4.a = v1_9;
                                            v4.d = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                                                v4.a = v1_9;
                                                v4.d = 7;
                                                v15_2 = com.yunke.helper.script.util.WechatScriptUtil.a.o(v4);
                                                if (v15_2 != v0_1) {
                                                    if (!((Boolean) v15_2).booleanValue()) {
                                                        Object v15_14 = com.yunke.rpa.api.By.a.q("TextView").n0("发消息");
                                                        v4.a = v1_9;
                                                        v4.d = 9;
                                                        v15_2 = v15_14.l0(2000, v4);
                                                        if (v15_2 != v0_1) {
                                                            Object v15_15 = ((com.yunke.rpa.uni.UiObject) v15_2);
                                                            if (v15_15 == null) {
                                                                v15_16 = 0;
                                                                if (v15_16 != null) {
                                                                    v4.a = 0;
                                                                    v4.d = 12;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                                                        return 0;
                                                                    } else {
                                                                        return v0_1;
                                                                    }
                                                                } else {
                                                                    Object v15_22 = com.yunke.rpa.api.By.a.q("TextView").n0("添加到通讯录");
                                                                    v4.a = 0;
                                                                    v4.d = 11;
                                                                    v15_2 = v15_22.l0(100, v4);
                                                                    if (v15_2 != v0_1) {
                                                                    } else {
                                                                        return v0_1;
                                                                    }
                                                                }
                                                            } else {
                                                                v4.a = v1_9;
                                                                v4.d = 10;
                                                                if (com.yunke.rpa.uni.UiObject.B(v15_15, 0, 0, v4, 3, 0) != v0_1) {
                                                                    v15_16 = kotlin.Unit.INSTANCE;
                                                                } else {
                                                                    return v0_1;
                                                                }
                                                            }
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    } else {
                                                        v4.a = v1_9;
                                                        v4.d = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    }
                                                } else {
                                                    return v0_1;
                                                }
                                            } else {
                                                return v0_1;
                                            }
                                        } else {
                                            return v15_3;
                                        }
                                    } else {
                                        return v0_1;
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            return "查找手机/QQ号按钮不存在";
                        }
                    } else {
                        v4.a = v13;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_24, 0, 0, v4, 3, 0) != v0_1) {
                            v1_18 = v13;
                            v15_32 = kotlin.Unit.INSTANCE;
                            v13 = v1_18;
                        } else {
                            return v0_1;
                        }
                    }
                } else {
                    return v0_1;
                }
            case 1:
                com.yunke.rpa.uni.UiObject v1_20 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                v13 = v1_20;
                break;
            case 2:
                v1_18 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 3:
                v1_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 4:
                v1_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 5:
                v1_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 6:
                v1_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 7:
                v1_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 8:
                v1_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 9:
                v1_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v15_2);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v15_2);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (((com.yunke.rpa.uni.UiObject) v15_2) != null) {
            return "当前非好友";
        } else {
            return "暂未找到发消息按钮";
        }
    }

    public final Object b(com.yunke.common.net.entity.TaskEntity p18, kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$b)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$b(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$b) p19);
            com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript v2_2 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$b) p19).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$b) p19).d = (v2_2 - -2147483648);
            }
        }
        String v0_10;
        Object v3_1;
        int v8_4;
        int v8_1;
        Object v3_11;
        int v6_2 = v1_1;
        String v0_1 = v6_2.b;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v3_5 = v6_2.d;
        if (v3_5 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v0_10 = 2;
            long v4_4 = p18.getContent();
            if ((v4_4 != 0) && (v4_4.length() != 0)) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "message");
                v6_2.a = p18;
                v6_2.d = 1;
                int v9_2 = v6_2;
                v8_4 = v9_2;
                if (com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v4_4, 0, 0, 0, 0, v9_2, 30, 0) == v1_3) {
                    return v1_3;
                }
            } else {
                v8_4 = v6_2;
            }
            v3_11 = p18;
            if ((v3_11.getType() == com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType()) || (v3_11.getType() == com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.getType())) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                com.yunke.helper.ui.windows.Windows.a.d0(0);
                v8_4.a = v3_11;
                v8_4.d = v0_10;
                if (kotlinx.coroutines.DelayKt.delay(500, v8_4) != v1_3) {
                    String v0_12 = v3_11;
                    v8_4.a = v0_12;
                    v8_4.d = 3;
                    int v6_0 = v8_4;
                    Object v3_0 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v6_0, 2, 0);
                    v8_1 = v6_0;
                    if (v3_0 != v1_3) {
                        v3_1 = v0_12;
                        v0_1 = v3_0;
                        if (((Boolean) v0_1).booleanValue()) {
                            v8_1.a = v3_1;
                            v8_1.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v8_1) != v1_3) {
                                int v5_1 = v3_1.getPicCount();
                                v8_1.a = 0;
                                v8_1.d = 5;
                                v0_1 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, 0, v5_1, 0, 0, v8_1, 12, 0);
                                if (v0_1 != v1_3) {
                                    String v0_9 = ((String) v0_1);
                                    if (v0_9 != null) {
                                        return v0_9;
                                    }
                                }
                            }
                        } else {
                            return "进入相册失败";
                        }
                    }
                }
            }
        } else {
            if (v3_5 == 1) {
                v3_11 = ((com.yunke.common.net.entity.TaskEntity) v6_2.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_10 = 2;
                v8_4 = v6_2;
            } else {
                if (v3_5 == 2) {
                    v3_11 = ((com.yunke.common.net.entity.TaskEntity) v6_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    v8_4 = v6_2;
                } else {
                    if (v3_5 == 3) {
                        v3_1 = ((com.yunke.common.net.entity.TaskEntity) v6_2.a);
                        kotlin.ResultKt.throwOnFailure(v0_1);
                        v8_1 = v6_2;
                    } else {
                        if (v3_5 == 4) {
                            v3_1 = ((com.yunke.common.net.entity.TaskEntity) v6_2.a);
                            kotlin.ResultKt.throwOnFailure(v0_1);
                            v8_1 = v6_2;
                        } else {
                            if (v3_5 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_1);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object c(com.yunke.common.net.entity.TaskEntity p19, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p20, kotlin.coroutines.Continuation p21)
    {
        Object v3_1;
        Object v1_0 = p19;
        if (!(p21 instanceof com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$c)) {
            v3_1 = new com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$c(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$c) p21);
            int v4_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$c) p21).f;
            if ((v4_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$c) p21).f = (v4_9 - -2147483648);
            }
        }
        int v6_1;
        int v4_11;
        int v2_6;
        Object v1_9;
        int v2_7;
        com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript v5_4;
        int v4_0;
        int v4_5;
        com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$c v10 = v3_1;
        int v2_2 = v10.d;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_3 = v10.f;
        if (v4_3 == 0) {
            kotlin.ResultKt.throwOnFailure(v2_2);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---搜索成功，准备发消息---");
            v10.a = this;
            v10.b = p19;
            v2_6 = p20;
            v10.c = p20;
            v10.f = 1;
            v4_5 = this.b(p19, v10);
            if (v4_5 != v3_2) {
                v6_1 = this;
                String v8_2 = ((String) v4_5);
                if (v8_2 == null) {
                    v4_0 = v2_6;
                    v2_7 = 0;
                    if (v2_7 == 0) {
                        int v9_0;
                        com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript v5_0 = v1_0.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "taskEntity.taskKey");
                        int v2_0 = v4_0.getId();
                        Object v1_1 = v1_0.getConditionContents();
                        if ((v1_1 != null) && (!v1_1.isEmpty())) {
                            v9_0 = 0;
                        } else {
                            v9_0 = 1;
                        }
                        v10.a = 0;
                        v10.b = 0;
                        v10.c = 0;
                        v10.f = 3;
                        if (v6_1.f(v5_0, v2_0, 3, "发送成功", v9_0, v10) == v3_2) {
                            return v3_2;
                        }
                    }
                } else {
                    int v9_2;
                    com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript v16_2;
                    int v7_1 = v1_0.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "taskEntity.taskKey");
                    int v9_1 = v2_6.getId();
                    com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript v16_0 = v1_0.getConditionContents();
                    if ((v16_0 != null) && (!v16_0.isEmpty())) {
                        v16_2 = v9_1;
                        v9_2 = 0;
                    } else {
                        v16_2 = v9_1;
                        v9_2 = 1;
                    }
                    v10.a = v6_1;
                    v10.b = v1_0;
                    v10.c = v2_6;
                    v10.f = 2;
                    if (com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript.a.f(v7_1, v16_2, 4, v8_2, v9_2, v10) != v3_2) {
                        v4_11 = v1_0;
                        v1_9 = v2_6;
                        v5_4 = v6_1;
                        v2_7 = kotlin.Unit.INSTANCE;
                        v4_0 = v1_9;
                        v1_0 = v4_11;
                        v6_1 = v5_4;
                    }
                }
            }
        } else {
            if (v4_3 == 1) {
                Object v1_8 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                int v4_7 = ((com.yunke.common.net.entity.TaskEntity) v10.b);
                v6_1 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v10.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v2_6 = v1_8;
                v1_0 = v4_7;
                v4_5 = v2_2;
            } else {
                if (v4_3 == 2) {
                    v1_9 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v10.c);
                    v4_11 = ((com.yunke.common.net.entity.TaskEntity) v10.b);
                    v5_4 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_2);
                } else {
                    if (v4_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v2_2);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object d(com.yunke.common.net.entity.TaskEntity p28, kotlin.coroutines.Continuation p29)
    {
        com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript v2_0;
        com.yunke.helper.script.util.WechatChattingManager v1_2;
        if (!(p29 instanceof com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$d)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$d(this, p29);
        } else {
            v1_2 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$d) p29);
            com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript v2_2 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$d) p29).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$d) p29).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v0_18;
        String v11_3;
        String v4_1;
        int v12_0;
        String v9_7;
        Object v13_4;
        int v12_5;
        String v4_6;
        Object v0_1;
        int v14_9;
        String v4_3;
        int v12_10;
        int v14_5;
        String v9_5;
        Object v13_11;
        com.yunke.helper.script.util.WechatChattingManager v1_1;
        Object v0_2 = v1_2.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v7_1 = 2;
        int v8_0 = 1;
        String v9_6 = 0;
        switch (v1_2.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---startSendMessage---");
                Object v0_34 = new kotlin.jvm.internal.Ref$ObjectRef();
                v0_34.element = "";
                if (!p28.getConditionContents().isEmpty()) {
                    v4_6 = v1_2;
                    v12_0 = v2_0;
                    v1_1 = v0_34;
                    v0_1 = p28;
                    Object v13_2 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_1.getConditionContents().remove(v9_6));
                    int v14_1 = com.yunke.helper.script.Script.a.n();
                    String v15_1 = com.yunke.util.GsonUtils.a.d(v13_2);
                    String v9_1 = new StringBuilder();
                    v9_1.append("---startSendMessage---removeAt:");
                    v9_1.append(v15_1);
                    com.yunke.util.j.c(v14_1, v9_1.toString());
                    String v11_1 = v13_2.getUserThirdId();
                    if (v11_1 == null) {
                        v11_1 = "";
                    }
                    String v15_2;
                    int v14_2 = v13_2.getFriendNickName();
                    if (v14_2 != 0) {
                        v15_2 = v14_2;
                    } else {
                        v15_2 = "";
                    }
                    int v14_3 = v13_2.getFriendRemark();
                    if (v14_3 == 0) {
                        v14_3 = "";
                    }
                    String v17_0;
                    String v16_0 = v13_2.getFriendPhone();
                    if (v16_0 != null) {
                        v17_0 = v16_0;
                    } else {
                        v17_0 = "";
                    }
                    v4_6.a = v12_0;
                    v4_6.b = v0_1;
                    v4_6.c = v1_1;
                    v4_6.d = v13_2;
                    v4_6.g = v8_0;
                    com.yunke.helper.script.util.WechatChattingManager v23 = v4_6;
                    String v4_0 = v12_0;
                    String v9_4 = v13_2;
                    String v11_2 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v11_1, v14_3, v15_2, "", v17_0, 0, 0, 0, 0, 0, v23, 960, 0);
                    if (v11_2 != v3_0) {
                        v11_3 = v0_1;
                        v0_2 = v11_2;
                        v14_5 = v4_0;
                        v4_1 = v9_4;
                        v9_5 = v1_1;
                        v1_2 = v23;
                        String v11_4;
                        Object v0_5;
                        if (((Boolean) v0_2).booleanValue()) {
                            v0_5 = v11_3;
                            v13_4 = v14_5;
                            v11_4 = v1_2;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "removeAt");
                            v11_4.a = v13_4;
                            v11_4.b = v0_5;
                            v11_4.c = v9_5;
                            v11_4.d = 0;
                            v11_4.g = 6;
                            if (v13_4.c(v0_5, v4_1, v11_4) == v3_0) {
                            }
                        } else {
                            if (v11_3.getSearchType() != v7_1) {
                                String v16_2;
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("暂未搜索到好友-----");
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---搜索好友失败，上传消息---");
                                int v12_4 = v11_3.getTaskKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_4, "taskEntity.taskKey");
                                Object v13_5 = v4_1.getId();
                                Object v0_11 = v11_3.getConditionContents();
                                if ((v0_11 != null) && (!v0_11.isEmpty())) {
                                    v16_2 = 0;
                                } else {
                                    v16_2 = v8_0;
                                }
                                v1_2.a = v14_5;
                                v1_2.b = v11_3;
                                v1_2.c = v9_5;
                                v1_2.d = 0;
                                v1_2.g = 5;
                                v0_5 = v11_3;
                                String v11_5 = v14_5;
                                String v17_1 = v1_2;
                                v13_4 = v11_5;
                                v11_4 = v17_1;
                                if (v11_5.f(v12_4, v13_5, 3, "未搜索到好友", v16_2, v17_1) == v3_0) {
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备点击查找搜索");
                                v1_2.a = v14_5;
                                v1_2.b = v11_3;
                                v1_2.c = v9_5;
                                v1_2.d = v4_1;
                                v1_2.g = v7_1;
                                v0_2 = v14_5.a(v1_2);
                                if (v0_2 != v3_0) {
                                    int v12_7 = v14_5;
                                    Object v0_16 = ((String) v0_2);
                                    if (v0_16 == null) {
                                        v12_5 = v11_3;
                                        v13_4 = v12_7;
                                        v0_18 = v4_1;
                                        v4_3 = v9_5;
                                        v9_7 = 0;
                                        if (v9_7 != null) {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---startSendMessage---返回首页");
                                            com.yunke.helper.ui.windows.Windows.a.d0(v8_0);
                                            v1_2.a = v13_4;
                                            v1_2.b = v12_5;
                                            v1_2.c = v4_3;
                                            v1_2.d = 0;
                                            v1_2.g = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_2) != v3_0) {
                                                v1_2.a = v13_4;
                                                v1_2.b = v12_5;
                                                v1_2.c = v4_3;
                                                v1_2.g = 8;
                                                int v19_1 = v1_2;
                                                if (com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v19_1, 2, 0) != v3_0) {
                                                    v1_1 = v4_3;
                                                    v4_6 = v19_1;
                                                    String v7_6 = v12_5.getConditionContents();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "taskEntity.conditionContents");
                                                    if ((v7_6.isEmpty()) || ((!com.yunke.helper.script.Script.a.o()) || (((CharSequence) v1_1.element).length() != 0))) {
                                                        return v1_1.element;
                                                    } else {
                                                        v0_1 = v12_5;
                                                        v12_0 = v13_4;
                                                        v7_1 = 2;
                                                        v8_0 = 1;
                                                        v9_6 = 0;
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "removeAt");
                                            v1_2.a = v13_4;
                                            v1_2.b = v12_5;
                                            v1_2.c = v4_3;
                                            v1_2.d = 0;
                                            v1_2.g = 4;
                                            if (v13_4.c(v12_5, v0_18, v1_2) != v3_0) {
                                            } else {
                                            }
                                        }
                                    } else {
                                        if (!kotlin.text.StringsKt.contains$default(v0_16, "频繁", 0, v7_1, 0)) {
                                            String v16_5;
                                            Object v13_8 = v11_3.getTaskKey();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_8, "taskEntity.taskKey");
                                            String v15_7 = v13_8;
                                            Object v13_9 = v4_1.getId();
                                            String v16_3 = v11_3.getConditionContents();
                                            if ((v16_3 != null) && (!v16_3.isEmpty())) {
                                                v16_5 = 0;
                                            } else {
                                                v16_5 = v8_0;
                                            }
                                            v1_2.a = v12_7;
                                            v1_2.b = v11_3;
                                            v1_2.c = v9_5;
                                            v1_2.d = v4_1;
                                            v1_2.g = 3;
                                            String v17_4 = v1_2;
                                            if (com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript.a.f(v15_7, v13_9, 3, "it", v16_5, v17_4) != v3_0) {
                                                v13_11 = v11_3;
                                                v14_9 = v12_7;
                                                v12_10 = v9_5;
                                                v1_2 = v17_4;
                                                v9_7 = kotlin.Unit.INSTANCE;
                                                v0_18 = v4_1;
                                                v4_3 = v12_10;
                                                v12_5 = v13_11;
                                                v13_4 = v14_9;
                                            } else {
                                            }
                                        } else {
                                            v9_5.element = v0_16;
                                            return v0_16;
                                        }
                                    }
                                } else {
                                }
                            }
                        }
                        v12_5 = v0_5;
                        v4_3 = v9_5;
                        v1_2 = v11_4;
                    } else {
                    }
                } else {
                    return v0_34.element;
                }
            case 1:
                v4_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_2.d);
                int v12_17 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                Object v13_18 = ((com.yunke.common.net.entity.TaskEntity) v1_2.b);
                v14_5 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v9_5 = v12_17;
                v11_3 = v13_18;
                break;
            case 2:
                v4_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_2.d);
                int v12_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                Object v13_16 = ((com.yunke.common.net.entity.TaskEntity) v1_2.b);
                v14_5 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v9_5 = v12_15;
                v11_3 = v13_16;
                break;
            case 3:
                v4_1 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v1_2.d);
                v12_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v13_11 = ((com.yunke.common.net.entity.TaskEntity) v1_2.b);
                v14_9 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 4:
            case 5:
            case 6:
                v4_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v12_5 = ((com.yunke.common.net.entity.TaskEntity) v1_2.b);
                v13_4 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 7:
                v4_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v12_5 = ((com.yunke.common.net.entity.TaskEntity) v1_2.b);
                v13_4 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 8:
                String v4_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_2.c);
                v12_5 = ((com.yunke.common.net.entity.TaskEntity) v1_2.b);
                v13_4 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v4_6 = v1_2;
                v1_1 = v4_5;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object e(com.yunke.common.net.entity.TaskEntity p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$e)) {
            v0_3 = new com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$e(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$e) p13);
            Object v1_5 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$e) p13).e;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$e) p13).e = (v1_5 - -2147483648);
            }
        }
        Object v1_4;
        Object v1_2;
        com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$e v4 = v0_3;
        Object v13_3 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_3 = v4.e;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(v13_3);
            if (com.yunke.helper.util.g.P()) {
                v4.a = this;
                v4.b = p12;
                v4.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_1) {
                    v1_4 = this;
                    Object v13_6 = kotlinx.coroutines.Dispatchers.getMain();
                    int v5_3 = new com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$f(0);
                    v4.a = v1_4;
                    v4.b = p12;
                    v4.e = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v13_6, v5_3, v4) != v0_1) {
                        Object v13_8 = v1_4;
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---startTask---111");
                        v4.a = v13_8;
                        v4.b = p12;
                        v4.e = 3;
                        Object v1_11 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, v4, 2, 0);
                        if (v1_11 != v0_1) {
                            v1_2 = v13_8;
                            v13_3 = v1_11;
                            if (((Boolean) v13_3).booleanValue()) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---startTask---222");
                                v4.a = v1_2;
                                v4.b = p12;
                                v4.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                    v4.a = 0;
                                    v4.b = 0;
                                    v4.e = 5;
                                    String v12_3 = v1_2.d(p12, v4);
                                    if (v12_3 != v0_1) {
                                        return v12_3;
                                    }
                                }
                            } else {
                                return "返回微信首页失败";
                            }
                        }
                    }
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v1_3 == 1) {
                p12 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_4 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
            } else {
                if (v1_3 == 2) {
                    p12 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                    v1_4 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_3);
                } else {
                    if (v1_3 == 3) {
                        p12 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                        v1_2 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_3);
                    } else {
                        if (v1_3 == 4) {
                            p12 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                            v1_2 = ((com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript) v4.a);
                            kotlin.ResultKt.throwOnFailure(v13_3);
                        } else {
                            if (v1_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v13_3);
                                return v13_3;
                            }
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public final Object f(String p3, int p4, int p5, String p6, boolean p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$updateSendStatus$2 v4_4;
        com.yunke.common.net.g v8_2 = com.yunke.helper.script.Script.a.n();
        com.yunke.common.net.request.TaskCompleteBody v0_3 = new StringBuilder();
        v0_3.append("---updateSendStatus---");
        v0_3.append(p6);
        com.yunke.util.j.c(v8_2, v0_3.toString());
        com.yunke.common.net.g v8_1 = com.yunke.common.net.d.with();
        kotlin.Unit v3_1 = new com.yunke.common.net.request.TaskCompleteBody().setId(p4).newStatus(p5).userId(com.yunke.common.i.d().getUserId()).taskKey(p3);
        if (!p7) {
            v4_4 = 2;
        } else {
            v4_4 = 3;
        }
        v8_1.O0(v3_1.doStatus(v4_4).num(1).remark(p6)).enqueue(new com.yunke.helper.script.wechat.WechatSearchFriendSendMessageTaskScript$updateSendStatus$2());
        return kotlin.Unit.INSTANCE;
    }
}
