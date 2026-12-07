package com.yunke.helper.script;
public final class FriendInfoScript {
    public static final com.yunke.helper.script.FriendInfoScript a;
    public static final int b;

    static FriendInfoScript()
    {
        com.yunke.helper.script.FriendInfoScript.a = new com.yunke.helper.script.FriendInfoScript();
        return;
    }

    private FriendInfoScript()
    {
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p15)
    {
        String v0_5;
        if (!(p15 instanceof com.yunke.helper.script.FriendInfoScript$a)) {
            v0_5 = new com.yunke.helper.script.FriendInfoScript$a(this, p15);
        } else {
            v0_5 = ((com.yunke.helper.script.FriendInfoScript$a) p15);
            long v1_6 = ((com.yunke.helper.script.FriendInfoScript$a) p15).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.FriendInfoScript$a) p15).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.FriendInfoScript$a v4 = v0_5;
        Object v15_8 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_8);
                v4.a = this;
                v4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                    Object v15_22 = com.yunke.rpa.api.By.a;
                    long v1_10 = v15_22.z("聊天信息").m("ImageView").P(-1);
                    if (v1_10 == 0) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----000");
                        long v1_13 = com.yunke.helper.util.WechatUI.ID_CHATTING_MORE;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "ID_CHATTING_MORE");
                        v1_10 = v15_22.X(v1_13).m("ImageView").P(100);
                    }
                    if (v1_10 == 0) {
                    } else {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----111");
                        v4.a = 0;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 3, 0) != v0_1) {
                            v4.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                Object v15_33 = com.yunke.helper.accessibility.n.P(com.yunke.helper.util.WechatUI.ID_GROUP_ITEM_IMAGE, 0);
                                if (v15_33 == null) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----查找添加成员失败");
                                    v4.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                        long v1_1 = com.yunke.rpa.api.By.a.q("ImageView").P(-1);
                                        if (v1_1 == 0) {
                                        } else {
                                            Object v15_5 = com.yunke.helper.script.Script.a.n();
                                            int v2_0 = v1_1.R();
                                            int v3_1 = new StringBuilder();
                                            v3_1.append("准备点击更多----22222---");
                                            v3_1.append(v2_0);
                                            com.yunke.util.j.c(v15_5, v3_1.toString());
                                            v4.d = 7;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_1, 0, 0, v4, 3, 0) != v0_1) {
                                                v4.d = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                } else {
                                                    return v0_1;
                                                }
                                            } else {
                                                return v0_1;
                                            }
                                        }
                                    } else {
                                        return v0_1;
                                    }
                                } else {
                                    long v1_3 = com.yunke.rpa.api.By.a.y(v15_33);
                                    if (v1_3 == 0) {
                                        v4.d = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----222");
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        } else {
                                            return v0_1;
                                        }
                                    } else {
                                        v4.d = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_3, 0, 0, v4, 3, 0) != v0_1) {
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            return v0_1;
                        }
                    }
                } else {
                    return v0_1;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_8);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击更多----222");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_8);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object b(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.FriendInfoScript$b)) {
            v0_2 = new com.yunke.helper.script.FriendInfoScript$b(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.FriendInfoScript$b) p8);
            Object v1_2 = ((com.yunke.helper.script.FriendInfoScript$b) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.FriendInfoScript$b) p8).d = (v1_2 - -2147483648);
            }
        }
        String v0_4;
        String v8_5;
        String v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.d = 1;
            v8_1 = this.a(v0_2);
            if (v8_1 != v1_1) {
                if (!((Boolean) v8_1).booleanValue()) {
                    return "";
                } else {
                    v8_5 = b3.e.h();
                    long v2_2 = com.yunke.helper.script.Script.a.n();
                    String v5_2 = new StringBuilder();
                    v5_2.append("当前获取到的wxid: ");
                    v5_2.append(v8_5);
                    com.yunke.util.j.c(v2_2, v5_2.toString());
                    com.yunke.rpa.api.By.a.f();
                    v0_2.a = v8_5;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                        com.yunke.rpa.api.By.a.f();
                        v0_2.a = v8_5;
                        v0_2.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                            v0_4 = v8_5;
                        } else {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 == 2) {
                    long v2_7 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v8_1);
                    v8_5 = v2_7;
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_4 = ((String) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v8_1);
                    }
                }
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "friendWxid");
        return v0_4;
    }

    public final Object c(com.yunke.common.net.entity.LanTuInfoEntity p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.FriendInfoScript$c v0_2;
        if (!(p7 instanceof com.yunke.helper.script.FriendInfoScript$c)) {
            v0_2 = new com.yunke.helper.script.FriendInfoScript$c(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.FriendInfoScript$c) p7);
            Object v1_2 = ((com.yunke.helper.script.FriendInfoScript$c) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.FriendInfoScript$c) p7).d = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.MainCoroutineDispatcher v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.FriendInfoScript$d v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = p6;
            v0_2.d = 1;
            v7_1 = this.b(v0_2);
            if (v7_1 != v1_1) {
                kotlinx.coroutines.MainCoroutineDispatcher v7_2 = ((String) v7_1);
                if (v7_2.length() != 0) {
                    p6.setFriendWxAlias(v7_2);
                    kotlinx.coroutines.MainCoroutineDispatcher v7_3 = kotlinx.coroutines.Dispatchers.getMain();
                    com.yunke.helper.script.FriendInfoScript$d v2_3 = new com.yunke.helper.script.FriendInfoScript$d(p6, 0);
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v7_3, v2_3, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return "获取客户信息失败";
                }
            }
        } else {
            if (v2_0 == 1) {
                p6 = ((com.yunke.common.net.entity.LanTuInfoEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return "";
    }
}
