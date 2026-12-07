package com.yunke.helper.script.wechat;
public final class WechatSettingLabelAndRemarkScript {
    public static final com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript a = None;
    private static final String b = "WEIXIN_LABEL_COVER";
    private static final String c = "WEIXIN_REMARK_SYNC";
    public static final int d;

    static WechatSettingLabelAndRemarkScript()
    {
        com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript.a = new com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript();
        return;
    }

    private WechatSettingLabelAndRemarkScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript p0, com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.e(p1, p2, p3);
    }

    public static final synthetic Object b(com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript p0, com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f(p1, p2);
    }

    private final com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity d(com.yunke.common.net.entity.TaskEntity p6)
    {
        com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity v6_1 = p6.getSalesCustomerInfo();
        if ((v6_1 != null) && (!v6_1.isEmpty())) {
            com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity v6_4;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "infoList");
            com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity v6_3 = ((com.yunke.common.net.entity.SyncLableEntity) kotlin.collections.CollectionsKt.first(v6_1));
            boolean v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = com.yunke.util.GsonUtils.a.d(v6_3);
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("---当前操作的对象---");
            v3_1.append(v2_1);
            com.yunke.util.j.c(v1_1, v3_1.toString());
            if (v6_3 == null) {
                v6_4 = 0;
            } else {
                v6_4 = v6_3.friendList;
            }
            if (v6_4 != null) {
                if (!v6_4.isEmpty()) {
                    return ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) kotlin.collections.CollectionsKt.first(v6_4));
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object e(com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p19, boolean p20, kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$b)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$b(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$b) p21);
            com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript v2_2 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$b) p21).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$b) p21).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$b v6 = v1_1;
        int v10_5;
        String v0_2;
        String v3_11;
        String v3_8;
        String v0_11;
        String v0_10 = v6.c;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_1 = 0;
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_10);
                v3_11 = p19;
                v6.a = p19;
                v10_5 = p20;
                v6.b = p20;
                v6.e = 1;
                v0_10 = com.yunke.helper.script.util.WechatScriptUtil.a.C0(v6);
                if (v0_10 != v1_3) {
                    String v0_23 = ((String) v0_10);
                    if (v0_23 == null) {
                        com.yunke.helper.utils.WindowConsoleLogUtils v11_0 = v3_11.getTags();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_0, "friend.tags");
                        v0_2 = kotlin.collections.CollectionsKt.toMutableList(kotlin.text.StringsKt.split$default(v11_0, new String[] {","}), 0, 0, 6, 0));
                        com.yunke.helper.utils.WindowConsoleLogUtils v11_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        String v3_13 = v3_11.getTags();
                        StringBuilder v12_2 = new StringBuilder();
                        v12_2.append("准备设置标签： ");
                        v12_2.append(v3_13);
                        v11_2.f(v12_2.toString());
                        if (v10_5 == 0) {
                            v6.a = 0;
                            v6.e = 4;
                            if (com.yunke.helper.script.util.WechatScriptUtil.a.d(v0_2, v6) != v1_3) {
                                v6.e = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_3) {
                                    String v0_9 = com.yunke.rpa.api.By.a.q("Button").n0("保存").C(1);
                                    v6.e = 6;
                                    v0_10 = v0_9.l0(2000, v6);
                                    if (v0_10 != v1_3) {
                                        v0_11 = ((com.yunke.rpa.uni.UiObject) v0_10);
                                        if (v0_11 != null) {
                                            String v3_5 = v0_11;
                                            if (v3_5 == null) {
                                            } else {
                                                v6.e = 8;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 3, 0) != v1_3) {
                                                    v8_1 = kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v1_3;
                                                }
                                            }
                                        } else {
                                            String v0_15 = com.yunke.rpa.api.By.a.q("Button").n0("完成").C(1);
                                            v6.e = 7;
                                            v0_10 = v0_15.l0(2000, v6);
                                            if (v0_10 != v1_3) {
                                                v0_11 = ((com.yunke.rpa.uni.UiObject) v0_10);
                                            } else {
                                                return v1_3;
                                            }
                                        }
                                    } else {
                                        return v1_3;
                                    }
                                } else {
                                    return v1_3;
                                }
                            } else {
                                return v1_3;
                            }
                        } else {
                            v6.a = v0_2;
                            v6.e = 2;
                            if (com.yunke.helper.script.util.WechatScriptUtil.w(com.yunke.helper.script.util.WechatScriptUtil.a, 0, v6, 1, 0) != v1_3) {
                                v3_8 = v0_2;
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("标签删除完毕，准备覆盖");
                                v6.a = v3_8;
                                v6.e = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_3) {
                                    v0_2 = v3_8;
                                } else {
                                    return v1_3;
                                }
                            } else {
                                return v1_3;
                            }
                        }
                    } else {
                        return v0_23;
                    }
                } else {
                    return v1_3;
                }
            case 1:
                String v3_10 = v6.b;
                int v10_4 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                v10_5 = v3_10;
                v3_11 = v10_4;
                break;
            case 2:
                v3_8 = ((java.util.List) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 3:
                v3_8 = ((java.util.List) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_10);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v8_1 != 0) {
            return "";
        } else {
            return "未找到保存按钮";
        }
    }

    private final Object f(com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p17, kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$c)) {
            v1_1 = new com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$c(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$c) p18);
            com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript v2_2 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$c) p18).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$c) p18).e = (v2_2 - -2147483648);
            }
        }
        String v0_11;
        com.yunke.rpa.uni.UiObject v3_1;
        Object v4_2;
        com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$c v6 = v1_1;
        String v0_8 = v6.c;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v3_3 = v6.e;
        if (v3_3 == null) {
            kotlin.ResultKt.throwOnFailure(v0_8);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备修改备注");
            v0_11 = p17;
            v6.a = p17;
            v6.e = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_3) {
                com.yunke.rpa.uni.UiObject v3_10 = com.yunke.rpa.api.By.a.R0("备注名").w0(1);
                v6.a = v0_11;
                v6.e = 2;
                if (v3_10.l0(2000, v6) != v1_3) {
                    com.yunke.rpa.uni.UiObject v3_18 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("EditText").w0(int v7_2), 0, 1, 0);
                    if (v3_18 != null) {
                        v3_1 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v3_18));
                        if (v3_1 != null) {
                            int v5_5 = com.yunke.helper.script.Script.a.n();
                            int v7_3 = v3_1.getViewIdResourceName();
                            int v8_3 = com.yunke.util.GsonUtils.a.d(v3_1.l());
                            StringBuilder v14_3 = new StringBuilder();
                            v14_3.append("---输入框---");
                            v14_3.append(v7_3);
                            v14_3.append("---");
                            v14_3.append(v8_3);
                            com.yunke.util.j.c(v5_5, v14_3.toString());
                            v6.a = v0_11;
                            v6.b = v3_1;
                            v6.e = 3;
                            if (com.yunke.rpa.uni.UiObject.w(v3_1, 0, 0, v6, 3, 0) != v1_3) {
                                v4_2 = v0_11;
                                v6.a = v4_2;
                                v6.b = v3_1;
                                v6.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v1_3) {
                                    String v0_3 = v4_2.getTags();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "friend.tags");
                                    v3_1.J0(v0_3);
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) == v1_3) {
                                        return v1_3;
                                    }
                                }
                                return "";
                            }
                        }
                    }
                    return "未找到备注输入框";
                }
            }
        } else {
            if (v3_3 == 1) {
                com.yunke.rpa.uni.UiObject v3_7 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_8);
                v0_11 = v3_7;
            } else {
                if (v3_3 == 2) {
                    com.yunke.rpa.uni.UiObject v3_13 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_8);
                    v0_11 = v3_13;
                } else {
                    if (v3_3 == 3) {
                        v3_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                        v4_2 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v6.a);
                        kotlin.ResultKt.throwOnFailure(v0_8);
                    } else {
                        if (v3_3 == 4) {
                            v3_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                            v4_2 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v6.a);
                            kotlin.ResultKt.throwOnFailure(v0_8);
                        } else {
                            if (v3_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_8);
                            }
                        }
                    }
                }
            }
        }
        return "";
    }

    public final Object c(String p6, String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$a v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$a)) {
            v0_2 = new com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$a(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$a) p8);
            Object v1_2 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$a) p8).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$a) p8).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil v8_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.request.TaskCompleteBody v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            com.yunke.common.net.request.TaskCompleteBody v2_2 = new com.yunke.common.net.request.TaskCompleteBody();
            v2_2.setUserId(com.yunke.login.l0.C().userId);
            v2_2.setDoStatus(3);
            v2_2.setTaskKey(p6);
            v2_2.reason = p7;
            v0_2.a = p7;
            v0_2.d = 1;
            if (com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.g(v2_2, v0_2) != v1_1) {
                return p7;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                IllegalStateException v6_5 = ((String) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                return v6_5;
            }
        }
    }

    public final Object g(com.yunke.common.net.entity.TaskEntity p28, kotlin.coroutines.Continuation p29)
    {
        Object v3_1;
        int v1_0 = p28;
        if (!(p29 instanceof com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$d)) {
            v3_1 = new com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$d(this, p29);
        } else {
            v3_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$d) p29);
            String v4_33 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$d) p29).g;
            if ((v4_33 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$d) p29).g = (v4_33 - -2147483648);
            }
        }
        com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$d v15 = v3_1;
        String v5_26;
        int v7_0;
        String v2_0;
        int v18_0;
        String v5_32;
        String v4_0;
        int v1_1;
        com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$d v21_0;
        int v10_6;
        String v2_20;
        String v5_0;
        int v7_8;
        String v9_6;
        String v2_2;
        String v5_1;
        String v0_1;
        String v5_2;
        Object v6_1;
        String v4_6;
        String v8_1;
        String v5_24;
        String v5_6;
        String v4_9;
        com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$e v20_0;
        Object v6_6;
        String v2_1 = v15.e;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v15.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                if (com.yunke.helper.util.g.P()) {
                    String v2_6;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p28.getAddScene(), "WEIXIN_REMARK_SYNC")) {
                        v2_6 = "打标签";
                    } else {
                        v2_6 = "改备注";
                    }
                    String v4_13 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    String v8_3 = new StringBuilder();
                    v8_3.append("正在执行");
                    v8_3.append(v2_6);
                    v4_13.j(v8_3.toString());
                    String v2_10 = com.yunke.helper.script.Script.a.n();
                    String v4_15 = com.yunke.util.GsonUtils.a.d(p28);
                    String v8_5 = new StringBuilder();
                    v8_5.append("---当前执行的任务---");
                    v8_5.append(v4_15);
                    com.yunke.util.j.c(v2_10, v8_5.toString());
                    v15.a = this;
                    v15.b = p28;
                    v15.g = 1;
                    if (kotlinx.coroutines.DelayKt.delay(800, v15) != v3_2) {
                        v4_9 = this;
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在启动微信，请勿操作");
                        String v2_14 = kotlinx.coroutines.Dispatchers.getMain();
                        String v8_9 = new com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript$e(0);
                        v15.a = v4_9;
                        v15.b = v1_0;
                        v15.g = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v2_14, v8_9, v15) != v3_2) {
                            String v2_16 = v4_9;
                            if (com.yunke.helper.script.util.WechatScriptUtil.j0(com.yunke.helper.script.util.WechatScriptUtil.a, 0, 0, 2, 0)) {
                                String v4_19 = v2_16.d(v1_0);
                                if (v4_19 != null) {
                                    String v8_10 = v4_19.getTags();
                                    if ((v8_10 != null) && (v8_10.length() != 0)) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索好友");
                                        Object v6_11 = v4_19.getCustomerWechatAlias();
                                        if (v6_11 == null) {
                                            v6_11 = "";
                                        }
                                        String v9_2 = v4_19.getCustomerWxRemark();
                                        if (v9_2 == null) {
                                            v9_2 = "";
                                        }
                                        int v18_1 = v4_19.getCustomerWxNickname();
                                        if (v18_1 == 0) {
                                            v18_1 = "";
                                        }
                                        v15.a = v2_16;
                                        v15.b = v1_0;
                                        v15.c = v4_19;
                                        v15.d = v6_11;
                                        v15.g = 6;
                                        v5_2 = v6_11;
                                        int v28_1 = v1_0;
                                        String v22 = v4_19;
                                        v0_1 = "taskEntity.taskKey";
                                        v1_1 = 0;
                                        v20_0 = "Button";
                                        String v19_1 = v2_16;
                                        v2_2 = "";
                                        v21_0 = "WEIXIN_REMARK_SYNC";
                                        v18_0 = 0;
                                        String v4_21 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, v5_2, v9_2, v18_1, "", "", 0, 0, 0, 0, 0, v15, 992, 0);
                                        if (v4_21 != v3_2) {
                                            v7_0 = v28_1;
                                            v6_6 = v4_21;
                                            v8_1 = v19_1;
                                            v4_6 = v22;
                                            if (!((Boolean) v6_6).booleanValue()) {
                                                if (v5_2.length() <= 0) {
                                                    String v2_17 = v7_0.getTaskKey();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_17, v0_1);
                                                    v15.a = v1_1;
                                                    v15.b = v1_1;
                                                    v15.c = v1_1;
                                                    v15.d = v1_1;
                                                    v15.g = 8;
                                                    String v0_4 = v8_1.c(v2_17, "暂未搜索到好友", v15);
                                                    if (v0_4 != v3_2) {
                                                        return v0_4;
                                                    } else {
                                                    }
                                                } else {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---使用wxid---");
                                                    String v9_5 = com.yunke.helper.UiApp.mContext;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "mContext");
                                                    com.yunke.helper.script.util.WechatScriptUtil.a.R(v9_5, v2_2, v5_2);
                                                    v15.a = v8_1;
                                                    v15.b = v7_0;
                                                    v15.c = v4_6;
                                                    v15.d = v1_1;
                                                    v15.g = 7;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v15) == v3_2) {
                                                    }
                                                }
                                            }
                                            v6_1 = v8_1;
                                            v2_0 = v4_6;
                                            v4_0 = v7_0;
                                            v15.a = v6_1;
                                            v15.b = v4_0;
                                            v15.c = v2_0;
                                            v15.d = v1_1;
                                            v15.g = 9;
                                            v5_1 = com.yunke.helper.script.util.WechatScriptUtil.a.Q(v15);
                                            if (v5_1 != v3_2) {
                                                if (((Boolean) v5_1).booleanValue()) {
                                                    v15.a = v6_1;
                                                    v15.b = v4_0;
                                                    v15.c = v2_0;
                                                    v15.g = 11;
                                                    v5_0 = com.yunke.helper.script.util.WechatScriptUtil.a.t(v15);
                                                    if (v5_0 != v3_2) {
                                                        String v5_11 = ((String) v5_0);
                                                        if (v5_11 == null) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0.getAddScene(), v21_0)) {
                                                                String v5_15 = kotlin.jvm.internal.Intrinsics.areEqual(v4_0.getAddScene(), "WEIXIN_LABEL_COVER");
                                                                v15.a = v6_1;
                                                                v15.b = v4_0;
                                                                v15.c = v1_1;
                                                                v15.g = 14;
                                                                v2_1 = v6_1.e(v2_0, v5_15, v15);
                                                                if (v2_1 != v3_2) {
                                                                    v2_20 = ((String) v2_1);
                                                                    if (!android.text.TextUtils.isEmpty(v2_20)) {
                                                                        String v4_26 = v4_0.getTaskKey();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_26, v0_1);
                                                                        v15.a = v1_1;
                                                                        v15.b = v1_1;
                                                                        v15.c = v1_1;
                                                                        v15.g = 19;
                                                                        String v0_6 = v6_1.c(v4_26, v2_20, v15);
                                                                        if (v0_6 != v3_2) {
                                                                            return v0_6;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v15.a = v6_1;
                                                                        v15.b = v4_0;
                                                                        v15.c = v2_20;
                                                                        v15.g = 15;
                                                                        v7_8 = 2000;
                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v15) != v3_2) {
                                                                            v9_6 = v20_0;
                                                                            v10_6 = 1;
                                                                            String v5_23 = com.yunke.rpa.api.By.a.q(v9_6).n0("完成").C(1);
                                                                            v15.a = v6_1;
                                                                            v15.b = v4_0;
                                                                            v15.c = v2_20;
                                                                            v15.g = 16;
                                                                            v5_24 = v5_23.l0(v7_8, v15);
                                                                            if (v5_24 != v3_2) {
                                                                                v5_26 = ((com.yunke.rpa.uni.UiObject) v5_24);
                                                                                if (v5_26 != null) {
                                                                                    int v11_3 = v4_0;
                                                                                    String v4_24 = v5_26;
                                                                                    int v12_2 = v6_1;
                                                                                    String v5_34 = com.yunke.helper.script.Script.a.n();
                                                                                    if (v4_24 != null) {
                                                                                        v10_6 = v18_0;
                                                                                    }
                                                                                    Object v6_20 = new StringBuilder();
                                                                                    v6_20.append("saveBtn==");
                                                                                    v6_20.append(v10_6);
                                                                                    com.yunke.util.j.c(v5_34, v6_20.toString());
                                                                                    if (v4_24 == null) {
                                                                                        v4_0 = v11_3;
                                                                                        v6_1 = v12_2;
                                                                                    } else {
                                                                                        v15.a = v12_2;
                                                                                        v15.b = v11_3;
                                                                                        v15.c = v2_20;
                                                                                        v15.g = 18;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v4_24, 0, 0, v15, 3, 0) != v3_2) {
                                                                                            v4_0 = v11_3;
                                                                                            v5_6 = v12_2;
                                                                                            v6_1 = v5_6;
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    String v5_30 = com.yunke.rpa.api.By.a.q(v9_6).n0("保存").C(v10_6);
                                                                                    v15.a = v6_1;
                                                                                    v15.b = v4_0;
                                                                                    v15.c = v2_20;
                                                                                    v15.g = 17;
                                                                                    v5_32 = v5_30.l0(v7_8, v15);
                                                                                    if (v5_32 != v3_2) {
                                                                                        v5_26 = ((com.yunke.rpa.uni.UiObject) v5_32);
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                v15.a = v6_1;
                                                                v15.b = v4_0;
                                                                v15.c = v1_1;
                                                                v15.g = 13;
                                                                v2_1 = v6_1.f(v2_0, v15);
                                                                if (v2_1 != v3_2) {
                                                                    v2_20 = ((String) v2_1);
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(v5_11);
                                                            String v4_27 = v4_0.getTaskKey();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_27, v0_1);
                                                            v15.a = v1_1;
                                                            v15.b = v1_1;
                                                            v15.c = v1_1;
                                                            v15.g = 12;
                                                            String v0_8 = com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript.a.c(v4_27, v5_11, v15);
                                                            if (v0_8 != v3_2) {
                                                                return v0_8;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    String v2_24 = v4_0.getTaskKey();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_24, v0_1);
                                                    v15.a = v1_1;
                                                    v15.b = v1_1;
                                                    v15.c = v1_1;
                                                    v15.g = 10;
                                                    String v0_11 = v6_1.c(v2_24, "进入客户详情页面失败", v15);
                                                    if (v0_11 != v3_2) {
                                                        return v0_11;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        String v19_2 = v2_16;
                                        String v2_25 = v1_0.getTaskKey();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_25, "taskEntity.taskKey");
                                        v15.a = 0;
                                        v15.b = 0;
                                        v15.g = 5;
                                        String v0_14 = v19_2.c(v2_25, "设置数据为空", v15);
                                        if (v0_14 != v3_2) {
                                            return v0_14;
                                        } else {
                                        }
                                    }
                                } else {
                                    int v1_19 = v1_0.getTaskKey();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "taskEntity.taskKey");
                                    v15.a = 0;
                                    v15.b = 0;
                                    v15.g = 4;
                                    int v1_20 = v2_16.c(v1_19, "设置数据为空", v15);
                                    if (v1_20 != v3_2) {
                                        return v1_20;
                                    } else {
                                    }
                                }
                            } else {
                                int v1_21 = v1_0.getTaskKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "taskEntity.taskKey");
                                v15.a = 0;
                                v15.b = 0;
                                v15.g = 3;
                                int v1_22 = v2_16.c(v1_21, "未找到主界面...", v15);
                                if (v1_22 != v3_2) {
                                    return v1_22;
                                } else {
                                }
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
                v1_0 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v4_9 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 2:
                v1_0 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v4_9 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            case 4:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            case 5:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            case 6:
                int v1_9 = ((String) v15.d);
                v4_6 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v15.c);
                Object v6_5 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v8_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v20_0 = "Button";
                v21_0 = "WEIXIN_REMARK_SYNC";
                v18_0 = 0;
                v0_1 = "taskEntity.taskKey";
                v5_2 = v1_9;
                v7_0 = v6_5;
                v1_1 = 0;
                v6_6 = v2_1;
                v2_2 = "";
                break;
            case 7:
                int v1_7 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v15.c);
                String v4_5 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v6_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v20_0 = "Button";
                v21_0 = "WEIXIN_REMARK_SYNC";
                v18_0 = 0;
                v0_1 = "taskEntity.taskKey";
                v7_0 = v4_5;
                v4_6 = v1_7;
                v1_1 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            case 9:
                int v1_5 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v15.c);
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v6_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v20_0 = "Button";
                v21_0 = "WEIXIN_REMARK_SYNC";
                v18_0 = 0;
                v0_1 = "taskEntity.taskKey";
                v5_1 = v2_1;
                v2_0 = v1_5;
                v1_1 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            case 11:
                int v1_3 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v15.c);
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v6_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v20_0 = "Button";
                v21_0 = "WEIXIN_REMARK_SYNC";
                v18_0 = 0;
                v0_1 = "taskEntity.taskKey";
                v5_0 = v2_1;
                v2_0 = v1_3;
                v1_1 = 0;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            case 13:
                int v1_31 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                String v4_38 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v6_1 = v4_38;
                v20_0 = "Button";
                v18_0 = 0;
                v0_1 = "taskEntity.taskKey";
                v4_0 = v1_31;
                v1_1 = 0;
                break;
            case 14:
                int v1_29 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                String v4_36 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v6_1 = v4_36;
                v20_0 = "Button";
                v18_0 = 0;
                v0_1 = "taskEntity.taskKey";
                v4_0 = v1_29;
                v1_1 = 0;
                break;
            case 15:
                int v1_27 = ((String) v15.c);
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v6_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_20 = v1_27;
                v20_0 = "Button";
                v18_0 = 0;
                v0_1 = "taskEntity.taskKey";
                v1_1 = 0;
                v7_8 = 2000;
                break;
            case 16:
                int v1_18 = ((String) v15.c);
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v6_1 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v9_6 = "Button";
                v18_0 = 0;
                v10_6 = 1;
                v0_1 = "taskEntity.taskKey";
                v7_8 = 2000;
                v5_24 = v2_1;
                v2_20 = v1_18;
                v1_1 = 0;
                break;
            case 17:
                int v1_15 = ((String) v15.c);
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                String v5_31 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v6_1 = v5_31;
                v18_0 = 0;
                v10_6 = 1;
                v0_1 = "taskEntity.taskKey";
                v5_32 = v2_1;
                v2_20 = v1_15;
                v1_1 = 0;
                break;
            case 18:
                int v1_13 = ((String) v15.c);
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v15.b);
                v5_6 = ((com.yunke.helper.script.wechat.WechatSettingLabelAndRemarkScript) v15.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_20 = v1_13;
                v0_1 = "taskEntity.taskKey";
                v1_1 = 0;
                break;
            case 19:
                kotlin.ResultKt.throwOnFailure(v2_1);
                return v2_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }
}
