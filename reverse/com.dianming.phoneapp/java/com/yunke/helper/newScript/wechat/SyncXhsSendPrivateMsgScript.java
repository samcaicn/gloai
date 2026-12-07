package com.yunke.helper.newScript.wechat;
public final class SyncXhsSendPrivateMsgScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int n = 8;
    private final String e;
    private final com.yunke.repository.db.table.AggregateChatModel f;
    private final com.yunke.repository.db.table.AppInstanceModel g;
    private final String h;
    private String i;
    private int j;
    private java.util.List k;
    private com.yunke.repository.model.TokerExecuteUserModel l;
    private boolean m;

    static SyncXhsSendPrivateMsgScript()
    {
        return;
    }

    public SyncXhsSendPrivateMsgScript(String p13, com.yunke.repository.db.table.AggregateChatModel p14, com.yunke.repository.db.table.AppInstanceModel p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "model");
        this.e = p13;
        this.f = p14;
        this.g = p15;
        this.h = "小红书发私信";
        this.i = "";
        this.k = new java.util.ArrayList();
        this.l = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public synthetic SyncXhsSendPrivateMsgScript(String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    private final void A0()
    {
        if (!this.m) {
            this.m = 1;
            com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.f(this.f);
            return;
        } else {
            return;
        }
    }

    private final Object B0(kotlin.coroutines.Continuation p18)
    {
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_SEND_MSG");
        this.i = this.f.getLogId();
        this.k.clear();
        com.yunke.helper.newScript.core.StepResult$Success v1_2 = this.f.getCusWxId();
        String v2_0 = "";
        if (v1_2 == null) {
            v1_2 = "";
        }
        int v3_1 = this.f.getCusNickName();
        if (v3_1 != 0) {
            v2_0 = v3_1;
        }
        int v3_3;
        if (v1_2.length() != 0) {
            v3_3 = v1_2;
        } else {
            v3_3 = v2_0;
        }
        if ((v3_3.length() != 0) && (v1_2.length() != 0)) {
            com.yunke.repository.model.TokerExecuteUserModel v5_1 = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
            v5_1.setThirdUserId(v1_2);
            v5_1.setNickName(v2_0);
            this.l = v5_1;
            com.yunke.helper.newScript.core.StepResult$Success v1_5 = com.yunke.helper.service.PrivateSendMessageUtil.a.h(this.f);
            if (v1_5 != null) {
                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.k.addAll(v1_5));
            }
            if (!this.k.isEmpty()) {
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.f(this.f);
                this.m = 1;
                return new com.yunke.helper.newScript.core.StepResult$Failed("私信内容为空");
            }
        } else {
            com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.f(this.f);
            this.m = 1;
            return new com.yunke.helper.newScript.core.StepResult$Failed("目标用户信息缺失");
        }
    }

    private final Object C0(kotlin.coroutines.Continuation p12)
    {
        String v0_5;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$q)) {
            v0_5 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$q(this, p12);
        } else {
            v0_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$q) p12);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$q) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$q) p12).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_3;
        com.yunke.helper.newScript.core.StepResult$Failed v12_1 = v0_5.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_0 = v0_5.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            if (!this.n0()) {
                com.yunke.helper.newScript.core.StepResult$Failed v12_12 = kotlinx.coroutines.Dispatchers.getMain();
                com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_2 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$r(this, 0);
                v0_5.a = this;
                v0_5.d = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v12_12, v2_2, v0_5) != v1_1) {
                    v2_3 = this;
                    com.yunke.helper.newScript.core.StepResult$Failed v12_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v12_16.a().f("启动小红书中...");
                    StringBuilder v9_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "mContext");
                    String v8_3 = com.yunke.helper.utils.AppUtils.a.l(v9_1);
                    com.yunke.helper.newScript.core.StepResult$Failed v12_17 = v12_16.a();
                    StringBuilder v9_3 = new StringBuilder();
                    v9_3.append("已装版本：小红书V");
                    v9_3.append(v8_3);
                    v12_17.f(v9_3.toString());
                    v0_5.a = v2_3;
                    v0_5.d = 2;
                    v12_1 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v0_5);
                    if (v12_1 != v1_1) {
                        if (!((Boolean) v12_1).booleanValue()) {
                            v0_5.a = v2_3;
                            v0_5.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_5) != v1_1) {
                                v0_5.a = 0;
                                v0_5.d = 4;
                                if (v2_3.y0(v0_5) != v1_1) {
                                    v0_5.d = 5;
                                    v12_1 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v0_5);
                                    if (v12_1 != v1_1) {
                                        if (!((Boolean) v12_1).booleanValue()) {
                                            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到小红书首页");
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 == 1) {
                v2_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 == 3) {
                        v2_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v2_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v12_1);
                            }
                        }
                    }
                }
            }
        }
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object D0(kotlin.coroutines.Continuation p14)
    {
        String v0_4;
        if (!(p14 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$t)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$t(this, p14);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$t) p14);
            Boolean v1_16 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$t) p14).d;
            if ((v1_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$t) p14).d = (v1_16 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$t v4 = v0_4;
        Boolean v1_8;
        Boolean v1_17;
        Boolean v1_20;
        Boolean v14_4 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_4);
                if (this.l.getNickName().length() != 0) {
                    v4.a = this;
                    v4.d = 1;
                    v14_4 = com.yunke.helper.script.XhsExtensionGuestScript.a.w0(v4);
                    if (v14_4 != v0_1) {
                        v1_20 = this;
                        if (((Boolean) v14_4).booleanValue()) {
                            Boolean v14_36 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1);
                            v4.a = v1_20;
                            v4.d = 2;
                            v14_4 = v14_36.l0(1000, v4);
                            if (v14_4 != v0_1) {
                                com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v12 = v1_20;
                                Boolean v1_23 = ((com.yunke.rpa.uni.UiObject) v14_4);
                                if (v1_23 != null) {
                                    v4.a = v12;
                                    v4.d = 3;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_23, 0, 0, v4, 2, 0) != v0_1) {
                                        v1_17 = v12;
                                        v4.a = v1_17;
                                        v4.d = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                            Boolean v14_3 = v1_17;
                                            Boolean v1_1 = com.blankj.utilcode.util.g1.d();
                                            Boolean v1_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n((v1_1 / 2), 0, v1_1, (com.blankj.utilcode.util.g1.c() / 5)).m("android.widget.ImageView"), 0, 1, 0);
                                            if ((v1_4 != null) && (!v1_4.isEmpty())) {
                                                Boolean v1_6 = ((com.yunke.rpa.uni.UiObject) v1_4.get(0));
                                                v4.a = v14_3;
                                                v4.d = 5;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 2, 0) != v0_1) {
                                                    v1_8 = v14_3;
                                                    v4.a = v1_8;
                                                    v4.d = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                                        Boolean v14_9 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                        v4.a = v1_8;
                                                        v4.d = 7;
                                                        v14_4 = v14_9.l0(2000, v4);
                                                        if (v14_4 != v0_1) {
                                                            Boolean v14_10 = ((com.yunke.rpa.uni.UiObject) v14_4);
                                                            if (v14_10 != null) {
                                                                v14_10.K0(v1_8.l.getNickName(), 0);
                                                                v4.a = v1_8;
                                                                v4.d = 8;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                                                    Boolean v14_16 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v1_8.l.getNickName()).w0(1);
                                                                    v4.a = v1_8;
                                                                    v4.d = 9;
                                                                    v14_4 = v14_16.l0(1000, v4);
                                                                    if (v14_4 != v0_1) {
                                                                        Boolean v14_17 = ((com.yunke.rpa.uni.UiObject) v14_4);
                                                                        if (v14_17 == null) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        } else {
                                                                            v4.a = 0;
                                                                            v4.d = 10;
                                                                            Boolean v14_19 = v1_8.p0(v14_17, v4);
                                                                            if (v14_19 != v0_1) {
                                                                                return v14_19;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v1_20 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 2:
                v1_20 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 3:
                v1_17 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 4:
                v1_17 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 5:
                v1_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 6:
                v1_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 7:
                v1_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 8:
                v1_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 9:
                v1_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_4);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v14_4);
                return v14_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object E0(kotlin.coroutines.Continuation p15)
    {
        String v0_3;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$u)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$u(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$u) p15);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$u) p15).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$u) p15).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v10_0;
        int v2_0;
        int v3_0;
        Object v15_9;
        int v2_1;
        int v2_8;
        com.yunke.rpa.uni.UiObject v4_4;
        Object v15_7 = v0_3.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_7);
                Object v15_32 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(1);
                v0_3.a = this;
                v0_3.f = 1;
                v15_7 = v15_32.l0(3000, v0_3);
                if (v15_7 != v1_1) {
                    v10_0 = this;
                    v2_1 = ((com.yunke.rpa.uni.UiObject) v15_7);
                    if (v2_1 != 0) {
                        v15_9 = v2_1.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                        if (!v15_9.isEmpty()) {
                            if (v15_9.isEmpty()) {
                                v15_9 = v2_1.I(com.yunke.rpa.api.By.a.q("android.widget.ScrollView").w0(1));
                            }
                            Object v15_13;
                            if (v15_9.size() != 1) {
                                if (v15_9.size() <= 1) {
                                    v15_13 = 0;
                                } else {
                                    v15_13 = ((com.yunke.rpa.uni.UiObject) v15_9.get(1));
                                }
                            } else {
                                v15_13 = ((com.yunke.rpa.uni.UiObject) v15_9.get(0));
                            }
                            if (v15_13 != null) {
                                int v2_5 = v15_13.p();
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查询好友");
                                int v3_5 = 0;
                                while (v3_5 < v2_5) {
                                    if (!v10_0.n0()) {
                                        com.yunke.rpa.uni.UiObject v4_2 = v15_13.o(v3_5);
                                        if (v4_2 != null) {
                                            int v5_3 = new java.util.ArrayList();
                                            int v11_4 = v4_2.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1)).iterator();
                                            while (v11_4.hasNext()) {
                                                v5_3.add(((com.yunke.rpa.uni.UiObject) v11_4.next()).Q0());
                                            }
                                            if (!v5_3.isEmpty()) {
                                                if ((v10_0.l.getThirdUserId().length() > 0) && (!v5_3.isEmpty())) {
                                                    int v11_10 = v5_3.iterator();
                                                    while (v11_10.hasNext()) {
                                                        if (kotlin.text.StringsKt.contains$default(((String) v11_10.next()), v10_0.l.getThirdUserId(), 0, 2, 0)) {
                                                            int v11_11 = 1;
                                                        }
                                                    }
                                                    v11_11 = 0;
                                                }
                                                if ((v10_0.l.getNickName().length() <= 0) || (!v5_3.contains(v10_0.l.getNickName()))) {
                                                    int v5_5 = 0;
                                                } else {
                                                    v5_5 = 1;
                                                }
                                                if ((v11_11 != 0) && (v5_5 != 0)) {
                                                    v0_3.a = 0;
                                                    v0_3.b = 0;
                                                    v0_3.c = 0;
                                                    v0_3.f = 9;
                                                    Object v15_18 = v10_0.p0(v4_2, v0_3);
                                                    if (v15_18 != v1_1) {
                                                        return v15_18;
                                                    } else {
                                                    }
                                                }
                                            }
                                        }
                                        v3_5++;
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                }
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            v0_3.a = v10_0;
                            v0_3.b = v2_1;
                            v0_3.f = 5;
                            if (kotlinx.coroutines.DelayKt.delay(500, v0_3) != v1_1) {
                                v2_1.refresh();
                                v0_3.a = v10_0;
                                v0_3.b = v2_1;
                                v0_3.f = 6;
                                if (kotlinx.coroutines.DelayKt.delay(500, v0_3) != v1_1) {
                                    v4_4 = v10_0;
                                    v3_0 = v2_1;
                                    v2_0 = v3_0.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                    if (!v2_0.isEmpty()) {
                                        v15_9 = v2_0;
                                        v2_1 = v3_0;
                                        v10_0 = v4_4;
                                    } else {
                                        Object v15_6 = v4_4.l.getThirdUserId();
                                        v0_3.a = v4_4;
                                        v0_3.b = v3_0;
                                        v0_3.c = v2_0;
                                        v0_3.f = 7;
                                        v15_7 = v4_4.x0(v15_6, v0_3);
                                        if (v15_7 != v1_1) {
                                            Object v15_8 = ((com.yunke.rpa.uni.UiObject) v15_7);
                                            if (v15_8 == null) {
                                            } else {
                                                v0_3.a = 0;
                                                v0_3.b = 0;
                                                v0_3.c = 0;
                                                v0_3.f = 8;
                                                Object v15_21 = v4_4.p0(v15_8, v0_3);
                                                if (v15_21 != v1_1) {
                                                    return v15_21;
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
                        }
                    } else {
                        v0_3.a = v10_0;
                        v0_3.f = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                            v2_8 = v10_0;
                            Object v15_24 = v2_8.l.getThirdUserId();
                            v0_3.a = v2_8;
                            v0_3.f = 3;
                            v15_7 = v2_8.x0(v15_24, v0_3);
                            if (v15_7 != v1_1) {
                                Object v15_25 = ((com.yunke.rpa.uni.UiObject) v15_7);
                                if (v15_25 == null) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                    v0_3.a = 0;
                                    v0_3.f = 4;
                                    Object v15_27 = v2_8.p0(v15_25, v0_3);
                                    if (v15_27 != v1_1) {
                                        return v15_27;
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
            case 1:
                int v2_16 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                v10_0 = v2_16;
                break;
            case 2:
                v2_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 3:
                v2_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_7);
                return v15_7;
            case 5:
                v2_1 = ((com.yunke.rpa.uni.UiObject) v0_3.b);
                v10_0 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 6:
                v2_1 = ((com.yunke.rpa.uni.UiObject) v0_3.b);
                int v3_11 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                v4_4 = v3_11;
                break;
            case 7:
                v2_0 = ((java.util.List) v0_3.c);
                v3_0 = ((com.yunke.rpa.uni.UiObject) v0_3.b);
                v4_4 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_7);
                return v15_7;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_7);
                return v15_7;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    private final void F0()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_3);
        v2_1.append("任务");
        v0_1.j(v2_1.toString());
        return;
    }

    private final Object G0(kotlin.coroutines.Continuation p4)
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private final Object H0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$v)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$v(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$v) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$v) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$v) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_1;
        com.yunke.helper.newScript.core.StepResult$Failed v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (!this.n0()) {
                v0_2.a = this;
                v0_2.d = 1;
                v7_1 = this.l0(v0_2);
                if (v7_1 != v1_1) {
                    v2_1 = this;
                    com.yunke.helper.newScript.core.StepResult$Failed v7_5 = ((String) v7_1);
                    if (v7_5 == null) {
                        v0_2.a = v2_1;
                        v0_2.d = 2;
                        v7_1 = v2_1.E0(v0_2);
                        if (v7_1 != v1_1) {
                            if (!((Boolean) v7_1).booleanValue()) {
                                v0_2.a = 0;
                                v0_2.d = 3;
                                v7_1 = v2_1.D0(v0_2);
                                if (v7_1 == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed(v7_5);
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        if (!((Boolean) v7_1).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到目标用户");
        } else {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object I0(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$w)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$w(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$w) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$w) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$w) p5).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Failed v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            if (!this.n0()) {
                v0_3.c = 1;
                v5_1 = this.K0(v0_3);
                if (v5_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        if (!((Boolean) v5_1).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Failed("私信发送失败");
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信发送完成");
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object J0(java.util.List p20, kotlin.coroutines.Continuation p21)
    {
        int v1_1;
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_0;
        if (!(p21 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$x)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$x(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$x) p21);
            com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$x) p21).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$x) p21).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        boolean v4_1;
        boolean v4_2;
        int v1_2;
        int v13_3;
        Object v11_1;
        int v14_0;
        java.util.List v12_8;
        Object v11_2;
        Object v0_20;
        boolean v4_0;
        Object v0_1 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v5_0 = 1000;
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_2 = kotlin.collections.CollectionsKt.toMutableList(p20);
                v11_2 = v2_0;
                v1_1.a = v11_2;
                v1_1.b = v4_2;
                v1_1.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                    if (!v4_2.isEmpty()) {
                        Object v0_46 = ((com.yunke.repository.db.model.MsgContent) v4_2.remove(0));
                        if (!android.text.TextUtils.isEmpty(v0_46.getAnswer())) {
                            java.util.List v12_2 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                            v1_1.a = v11_2;
                            v1_1.b = v4_2;
                            v1_1.c = v0_46;
                            v1_1.g = 2;
                            java.util.List v12_3 = v12_2.l0(3000, v1_1);
                            if (v12_3 != v3_0) {
                                v14_0 = v1_1;
                                v1_2 = v4_2;
                                v4_0 = v0_46;
                                v0_1 = v12_3;
                                Object v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                if (v0_2 != null) {
                                    v14_0.a = v11_2;
                                    v14_0.b = v1_2;
                                    v14_0.c = v4_0;
                                    v14_0.d = v0_2;
                                    v14_0.g = 3;
                                    Object v11_0 = v0_2;
                                    if (com.yunke.rpa.uni.UiObject.B(v11_0, 0, 0, v14_0, 2, 0) != v3_0) {
                                        v11_1 = v4_0;
                                        v4_1 = v11_0;
                                        v13_3 = v11_2;
                                        v12_8 = v1_2;
                                        v1_1 = v14_0;
                                        v1_1.a = v13_3;
                                        v1_1.b = v12_8;
                                        v1_1.c = v11_1;
                                        v1_1.d = v4_1;
                                        v1_1.g = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(v5_0, v1_1) != v3_0) {
                                            v4_1.K0(String.valueOf(v11_1.getAnswer()), 0);
                                            v1_1.a = v13_3;
                                            v1_1.b = v12_8;
                                            v1_1.c = 0;
                                            v1_1.d = 0;
                                            v1_1.g = 5;
                                            if (kotlinx.coroutines.DelayKt.delay(v5_0, v1_1) != v3_0) {
                                                v4_2 = v12_8;
                                                v11_2 = v13_3;
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                v1_1.a = v11_2;
                                                v1_1.b = v4_2;
                                                v1_1.g = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(v5_0, v1_1) != v3_0) {
                                                    Object v0_18 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1).F(2000);
                                                    if ((v0_18 != null) && (!v0_18.isEmpty())) {
                                                        if (v0_18.size() <= 1) {
                                                            v0_20 = ((com.yunke.rpa.uni.UiObject) v0_18.get(0));
                                                        } else {
                                                            Object v0_22;
                                                            int v14_4 = v0_18.iterator();
                                                            if (v14_4.hasNext()) {
                                                                v0_22 = v14_4.next();
                                                                if (v14_4.hasNext()) {
                                                                    int v15_5 = ((com.yunke.rpa.uni.UiObject) v0_22).l().bottom;
                                                                    do {
                                                                        Object v16_1 = v14_4.next();
                                                                        long v5_2 = ((com.yunke.rpa.uni.UiObject) v16_1).l().bottom;
                                                                        if (v15_5 < v5_2) {
                                                                            v15_5 = v5_2;
                                                                            v0_22 = v16_1;
                                                                        }
                                                                    } while(v14_4.hasNext());
                                                                }
                                                            } else {
                                                                v0_22 = 0;
                                                            }
                                                            v0_20 = ((com.yunke.rpa.uni.UiObject) v0_22);
                                                        }
                                                    } else {
                                                        v0_20 = 0;
                                                    }
                                                    if (v0_20 != null) {
                                                        java.util.List v12_10 = v0_20;
                                                        int v15_6 = v1_1;
                                                        if (v12_10 != null) {
                                                            if (!v11_2.n0()) {
                                                                if ((!v12_10.isClickable()) || (!v12_10.isEnabled())) {
                                                                    v15_6.a = v11_2;
                                                                    v15_6.b = v4_2;
                                                                    v15_6.g = 8;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v12_10, 0, 0, v15_6, 2, 0) == v3_0) {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.uni.UiObject.u(v12_10, 0, 0, 2, 0);
                                                                }
                                                                v1_1 = v15_6;
                                                            } else {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        Object v0_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1);
                                                        v1_1.a = v11_2;
                                                        v1_1.b = v4_2;
                                                        v1_1.g = 7;
                                                        v0_1 = v0_27.l0(2000, v1_1);
                                                        if (v0_1 != v3_0) {
                                                            v0_20 = ((com.yunke.rpa.uni.UiObject) v0_1);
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
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                return v3_0;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_2 = ((java.util.List) v1_1.b);
                v11_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_0 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                Object v11_10 = ((java.util.List) v1_1.b);
                java.util.List v12_14 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v14_0 = v1_1;
                v1_2 = v11_10;
                v11_2 = v12_14;
                break;
            case 3:
                v4_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v11_1 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v12_8 = ((java.util.List) v1_1.b);
                v13_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v11_1 = ((com.yunke.repository.db.model.MsgContent) v1_1.c);
                v12_8 = ((java.util.List) v1_1.b);
                v13_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v4_2 = ((java.util.List) v1_1.b);
                v11_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v4_2 = ((java.util.List) v1_1.b);
                v11_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                v4_2 = ((java.util.List) v1_1.b);
                v11_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                v4_2 = ((java.util.List) v1_1.b);
                v11_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v5_0 = 1000;
    }

    private final Object K0(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$y)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$y(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$y) p12);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$y) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$y) p12).e = (v1_2 - -2147483648);
            }
        }
        long v9_1;
        int v2_1;
        Object v12_7 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_7);
                v0_3.a = this;
                v0_3.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                    v9_1 = this;
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
                    Object v12_12 = v9_1.u0(v9_1.k);
                    v2_1 = (v9_1.k.size() - v12_12.size());
                    if (v12_12.isEmpty()) {
                        if (v2_1 <= 0) {
                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                            v0_3.a = 0;
                            v0_3.e = 6;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) != v1_1) {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            } else {
                            }
                        } else {
                            v0_3.a = 0;
                            v0_3.e = 4;
                            v12_7 = v9_1.L0(v2_1, v0_3);
                            if (v12_7 != v1_1) {
                                if (((Boolean) v12_7).booleanValue()) {
                                    v0_3.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(5000, v0_3) != v1_1) {
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        }
                    } else {
                        v0_3.a = v9_1;
                        v0_3.b = v2_1;
                        v0_3.e = 2;
                        v12_7 = v9_1.J0(v12_12, v0_3);
                        if (v12_7 != v1_1) {
                            if (((Boolean) v12_7).booleanValue()) {
                            } else {
                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                v0_3.a = 0;
                                v0_3.e = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v0_3) != v1_1) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                int v2_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_7);
                v9_1 = v2_3;
                break;
            case 2:
                v2_1 = v0_3.b;
                v9_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v12_7);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_7);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_7);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_7);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_7);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    private final Object L0(int p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$z)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$z(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$z) p20);
            com.yunke.rpa.api.By v3_17 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$z) p20).e;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$z) p20).e = (v3_17 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$z v8_0 = v2_1;
        int v1_22;
        int v1_27;
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v12_1;
        com.yunke.rpa.api.By v3_2;
        com.yunke.rpa.api.By v3_16;
        int v4_15;
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v16;
        long v11_0;
        int v1_33;
        int v4_2;
        int v5_4;
        int v4_8;
        int v1_4 = v8_0.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v8_0.a = this;
                v1_33 = p19;
                v8_0.b = p19;
                v8_0.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v8_0) != v2_2) {
                    v5_4 = this;
                    com.yunke.rpa.api.By v3_22 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                    v8_0.a = v5_4;
                    v8_0.b = v1_33;
                    v8_0.e = 2;
                    com.yunke.rpa.api.By v3_23 = v3_22.l0(2000, v8_0);
                    if (v3_23 != v2_2) {
                        v3_2 = v1_33;
                        v1_4 = v3_23;
                        v1_22 = ((com.yunke.rpa.uni.UiObject) v1_4);
                        if (v1_22 != 0) {
                            v12_1 = v5_4;
                            long v11_2 = v3_2;
                            int v4_14 = (((v1_22.l().right - v1_22.l().left) / 2) + v1_22.l().left);
                            int v5_12 = (v1_22.l().top - ((v1_22.l().bottom - v1_22.l().top) * 2));
                            v8_0.a = v12_1;
                            v8_0.b = v11_2;
                            v8_0.e = 8;
                            if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_14, v5_12, 0, 0, v8_0, 8, 0) != v2_2) {
                                v3_16 = v11_2;
                                v4_15 = v12_1;
                                v1_27 = 0;
                                v8_0.a = v1_27;
                                v8_0.e = 9;
                                int v1_29 = v4_15.o0(v3_16, v8_0);
                                if (v1_29 != v2_2) {
                                    return v1_29;
                                } else {
                                }
                            } else {
                            }
                        } else {
                            int v1_3 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                            v8_0.a = v5_4;
                            v8_0.b = v3_2;
                            v8_0.e = 3;
                            v1_4 = v1_3.l0(1000, v8_0);
                            if (v1_4 != v2_2) {
                                int v1_5 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                if (v1_5 == 0) {
                                    v16 = 0;
                                    com.yunke.rpa.api.By v15 = v3_2;
                                    v11_0 = 2000;
                                    v8_0.a = v5_4;
                                    v8_0.b = v3_2;
                                    v8_0.e = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(v11_0, v8_0) != v2_2) {
                                        v4_8 = v5_4;
                                        int v1_21 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册");
                                        v8_0.a = v4_8;
                                        v8_0.b = v3_2;
                                        v8_0.e = 7;
                                        v1_4 = v1_21.l0(v11_0, v8_0);
                                        if (v1_4 != v2_2) {
                                            v1_22 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                            if (v1_22 != 0) {
                                                v12_1 = v4_8;
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    int v6_3 = com.yunke.rpa.api.By.a;
                                    int v7_4 = com.yunke.rpa.uni.BySelector.G(v6_3.n(v1_5.l().right, v1_5.l().top, com.blankj.utilcode.util.g1.d(), v1_5.l().bottom).m("android.widget.ImageView"), 0, 1, 0);
                                    if ((v7_4 != 0) && (!v7_4.isEmpty())) {
                                        int v1_9 = ((com.yunke.rpa.uni.UiObject) v7_4.get((v7_4.size() - 1)));
                                        v8_0.a = v5_4;
                                        v8_0.b = v3_2;
                                        v8_0.e = 5;
                                        int v6_5 = v8_0;
                                        v8_0 = v6_5;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v6_5, 2, 0) != v2_2) {
                                            v4_2 = v5_4;
                                            v16 = 0;
                                            v11_0 = 2000;
                                            v5_4 = v4_2;
                                        } else {
                                        }
                                    } else {
                                        com.yunke.rpa.api.By v15_3 = v3_2;
                                        int v9_5 = v5_4;
                                        int v5_3 = (v1_5.l().top + ((v1_5.l().bottom - v1_5.l().top) / 2));
                                        com.yunke.rpa.api.By v3_7 = com.yunke.common.utils.e0.b(com.yunke.helper.UiApp.mContext);
                                        int v4_7 = ((v3_7 - ((v3_7 - v1_5.l().right) / 2)) - 10);
                                        v8_0.a = v9_5;
                                        v8_0.b = v15_3;
                                        v8_0.e = 4;
                                        v16 = 0;
                                        v11_0 = 2000;
                                        if (com.yunke.rpa.api.By.R(v6_3, v4_7, v5_3, 0, 0, v8_0, 8, 0) != v2_2) {
                                            v4_2 = v9_5;
                                            v3_2 = v15_3;
                                        } else {
                                        }
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                com.yunke.rpa.api.By v3_18 = v8_0.b;
                v5_4 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_33 = v3_18;
                break;
            case 2:
                v3_2 = v8_0.b;
                v5_4 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v3_2 = v8_0.b;
                v5_4 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v3_2 = v8_0.b;
                v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v16 = 0;
                v11_0 = 2000;
                break;
            case 5:
                v3_2 = v8_0.b;
                v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 6:
                v3_2 = v8_0.b;
                v4_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v16 = 0;
                v11_0 = 2000;
                break;
            case 7:
                v3_2 = v8_0.b;
                v4_8 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v16 = 0;
                break;
            case 8:
                v3_16 = v8_0.b;
                v4_15 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v8_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_27 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return v1_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.m0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.o0(p1, p2);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.p0(p1, p2);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, String p1, String p2, int p3, kotlin.coroutines.Continuation p4)
    {
        return p0.q0(p1, p2, p3, p4);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.r0(p1);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s0(p1);
    }

    public static final synthetic com.yunke.repository.db.table.AppInstanceModel V(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0)
    {
        return p0.g;
    }

    public static final synthetic Object W(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v0(p1);
    }

    public static final synthetic Object Y(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x0(p1, p2);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y0(p1);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.B0(p1);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C0(p1);
    }

    public static final synthetic Object d0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.D0(p1);
    }

    public static final synthetic Object e0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.E0(p1);
    }

    public static final synthetic Object f0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G0(p1);
    }

    public static final synthetic Object g0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H0(p1);
    }

    public static final synthetic Object h0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I0(p1);
    }

    public static final synthetic Object i0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.J0(p1, p2);
    }

    public static final synthetic Object j0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.K0(p1);
    }

    public static final synthetic Object k0(com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.L0(p1, p2);
    }

    private final Object l0(kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v0_5;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$a)) {
            v0_5 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$a(this, p12);
        } else {
            v0_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$a) p12);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$a) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$a) p12).e = (v1_2 - -2147483648);
            }
        }
        Object v2_0;
        Object v2_5;
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v5_1;
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v4_0;
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v0_1;
        Object v12_1 = v0_5.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_5.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_1);
                if (!this.n0()) {
                    Object v12_15 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                    v0_5.a = this;
                    v0_5.e = 1;
                    v12_1 = v12_15.l0(2000, v0_5);
                    if (v12_1 != v1_1) {
                        v2_5 = this;
                        Object v12_16 = ((com.yunke.rpa.uni.UiObject) v12_1);
                        if (v12_16 != null) {
                            v12_16.K0(v2_5.l.getThirdUserId(), 0);
                            v0_5.a = v2_5;
                            v0_5.e = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v0_5) != v1_1) {
                                v0_5.a = v2_5;
                                v0_5.e = 3;
                                v12_1 = v2_5.q0("android.widget.Button", "搜索", 5, v0_5);
                                if (v12_1 != v1_1) {
                                    if (((Boolean) v12_1).booleanValue()) {
                                        v0_5.a = v2_5;
                                        v0_5.e = 4;
                                        v12_1 = v2_5.t0(v0_5);
                                        if (v12_1 != v1_1) {
                                            Object v12_23 = ((String) v12_1);
                                            if (v12_23 == null) {
                                            } else {
                                                v0_5.a = v2_5;
                                                v0_5.b = v12_23;
                                                v0_5.e = 5;
                                                com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v5_0 = v2_5.q0("android.widget.Button", "搜索", 5, v0_5);
                                                if (v5_0 != v1_1) {
                                                    v2_0 = v12_23;
                                                    v12_1 = v5_0;
                                                    v5_1 = v2_5;
                                                    if (((Boolean) v12_1).booleanValue()) {
                                                        v0_5.a = v5_1;
                                                        v0_5.b = v2_0;
                                                        v0_5.e = 6;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_5) != v1_1) {
                                                            v4_0 = v5_1;
                                                            v0_5.a = v2_0;
                                                            v0_5.b = 0;
                                                            v0_5.e = 7;
                                                            v12_1 = v4_0.t0(v0_5);
                                                            if (v12_1 != v1_1) {
                                                                v0_1 = v2_0;
                                                                if (((String) v12_1) == null) {
                                                                } else {
                                                                    return v0_1;
                                                                }
                                                            } else {
                                                                return v1_1;
                                                            }
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    } else {
                                                        return "未找到搜索按钮";
                                                    }
                                                } else {
                                                    return v1_1;
                                                }
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return "未找到搜索按钮";
                                    }
                                } else {
                                    return v1_1;
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            return "暂未找到输入框";
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    return "任务被中断";
                }
            case 1:
                v2_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                v2_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 3:
                v2_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                v2_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 5:
                v2_0 = ((String) v0_5.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                v2_0 = ((String) v0_5.b);
                v4_0 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 7:
                v0_1 = ((String) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return 0;
    }

    private final Object m0(kotlin.coroutines.Continuation p3)
    {
        if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
            com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.f(this.f);
            this.m = 1;
            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装小红书");
        }
    }

    private final boolean n0()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_2 = this.j;
            if (v2_2 == null) {
                this.j = (v2_2 + 1);
                String v0_1 = v0_0.n();
                String v2_0 = this.i;
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("任务主动中断: ");
                v3_1.append(v2_0);
                com.yunke.util.j.a(v0_1, v3_1.toString());
            }
        }
        return v1;
    }

    private final Object o0(int p25, kotlin.coroutines.Continuation p26)
    {
        Boolean v2_1;
        if (!(p26 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$b)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$b(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$b) p26);
            long v3_13 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$b) p26).g;
            if ((v3_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$b) p26).g = (v3_13 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$b v6 = v2_1;
        long v3_3;
        Object v5_8;
        Boolean v2_5;
        Object v1_3;
        int v8_13;
        Object v4_11;
        int v8_5;
        Object v4_2;
        Object v7_7;
        long v3_10;
        Object v1_32;
        Object v5_6;
        int v10_0;
        int v8_2;
        Object v1_1 = v6.e;
        Boolean v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6.a = this;
                v1_32 = p25;
                v6.c = p25;
                v6.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                    v8_13 = this;
                    long v3_1 = com.yunke.rpa.api.By.a.q("TextView").n0("全部");
                    v6.a = v8_13;
                    v6.c = v1_32;
                    v6.g = 2;
                    long v3_2 = v3_1.l0(1000, v6);
                    if (v3_2 != v2_2) {
                        v3_3 = v1_32;
                        v1_1 = v3_2;
                        v4_2 = v8_13;
                        Object v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_2 == null) {
                            int v17 = v4_2;
                            v1_3 = 0;
                            v10_0 = 2000;
                            if (!v4_2.n0()) {
                                Object v5_5 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(1);
                                v6.a = v4_2;
                                v6.c = v3_3;
                                v6.g = 7;
                                v5_6 = v5_5.l0(v10_0, v6);
                                if (v5_6 != v2_2) {
                                    Object v5_7 = ((com.yunke.rpa.uni.UiObject) v5_6);
                                    if (v5_7 != null) {
                                        v5_8 = v5_7.N(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                        if (v5_8 != null) {
                                            Object v7_6 = v5_8.p();
                                            if (v7_6 != null) {
                                                if (v3_3 > v7_6) {
                                                    v3_3 = v7_6;
                                                }
                                                v7_7 = v1_3;
                                                if (v7_7 >= v3_3) {
                                                    Object v1_6 = com.yunke.rpa.api.By.a.S0("发送").w0(1);
                                                    v6.a = v4_2;
                                                    v6.b = 0;
                                                    v6.g = 10;
                                                    v1_1 = v1_6.l0(3000, v6);
                                                    if (v1_1 != v2_2) {
                                                        v3_10 = v4_2;
                                                        com.yunke.rpa.api.By v16_3 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                        if (v16_3 == null) {
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        } else {
                                                            v6.a = v3_10;
                                                            v6.g = 11;
                                                            int v19_0 = v6;
                                                            if (com.yunke.rpa.uni.UiObject.B(v16_3, 0, 0, v19_0, 2, 0) != v2_2) {
                                                                v6 = v19_0;
                                                                v6.a = v3_10;
                                                                v6.g = 12;
                                                                if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                                                                    v2_5 = v3_10;
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v2_5.n0() ^ 1));
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    int v8_4 = v5_8.o(v7_7);
                                                    if (v8_4 != 0) {
                                                        int v17_2 = (v8_4.l().right - ((v8_4.l().right - v8_4.l().left) / 25));
                                                        int v18_1 = (v8_4.l().top + ((v8_4.l().bottom - v8_4.l().top) / 25));
                                                        v6.a = v4_2;
                                                        v6.b = v5_8;
                                                        v6.c = v7_7;
                                                        v6.d = v3_3;
                                                        v6.g = 8;
                                                        if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v17_2, v18_1, 0, 0, v6, 8, 0) != v2_2) {
                                                            v8_5 = v4_2;
                                                            v4_11 = v7_7;
                                                            v6.a = v8_5;
                                                            v6.b = v5_8;
                                                            v6.c = v4_11;
                                                            v6.d = v3_3;
                                                            v6.g = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_3);
                                                    }
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_3);
                                            }
                                        }
                                    }
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_3);
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_3);
                            }
                        } else {
                            v6.a = v4_2;
                            v6.c = v3_3;
                            v6.g = 3;
                            v1_3 = 0;
                            v10_0 = 2000;
                            if (com.yunke.rpa.uni.UiObject.B(v1_2, 0, 0, v6, 2, 0) != v2_2) {
                                v8_2 = v4_2;
                                v6.a = v8_2;
                                v6.c = v3_3;
                                v6.g = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v10_0, v6) != v2_2) {
                                    v6.a = v8_2;
                                    v6.c = v3_3;
                                    v6.g = 5;
                                    if (v8_2.w0(v6) != v2_2) {
                                        v6.a = v8_2;
                                        v6.c = v3_3;
                                        v6.g = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                            v4_2 = v8_2;
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                long v3_14 = v6.c;
                v8_13 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_32 = v3_14;
                break;
            case 2:
                v3_3 = v6.c;
                v8_13 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_3 = v6.c;
                v8_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 2000;
                v1_3 = 0;
                break;
            case 4:
                v3_3 = v6.c;
                v8_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 2000;
                v1_3 = 0;
                break;
            case 5:
                v3_3 = v6.c;
                v8_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 2000;
                v1_3 = 0;
                break;
            case 6:
                v3_3 = v6.c;
                v8_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 2000;
                v1_3 = 0;
                break;
            case 7:
                v3_3 = v6.c;
                v4_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_6 = v1_1;
                v1_3 = 0;
                break;
            case 8:
                v3_3 = v6.d;
                v4_11 = v6.c;
                v5_8 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v8_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                v3_3 = v6.d;
                v4_11 = v6.c;
                v5_8 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v8_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 10:
                v3_10 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 11:
                v3_10 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 12:
                v2_5 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((v2_5.n0() ^ 1));
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v7_7 = (v4_11 + 1);
        v4_2 = v8_5;
        v1_3 = 0;
    }

    private final Object p0(com.yunke.rpa.uni.UiObject p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$c)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$c(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$c) p20);
            Object v3_17 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$c) p20).d;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$c) p20).d = (v3_17 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$c v6 = v2_1;
        Object v3_12;
        int v4_20;
        Boolean v1_7;
        int v4_12;
        int v16;
        Object v3_10;
        Object v3_1;
        int v4_5;
        Boolean v1_1 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_3 = 0;
        switch (v6.d) {
            case 0:
                Object v3_22;
                kotlin.ResultKt.throwOnFailure(v1_1);
                Boolean v1_8 = p19.u0();
                if ((p19.isClickable()) || ((v1_8 == null) || (!v1_8.isClickable()))) {
                    v3_22 = p19;
                } else {
                    v3_22 = v1_8;
                }
                v6.a = this;
                v6.d = 1;
                v1_7 = 1;
                if (com.yunke.rpa.uni.UiObject.B(v3_22, 0, 0, v6, 2, 0) != v2_2) {
                    v3_12 = this;
                    v6.a = v3_12;
                    v6.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                        int v4_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").w0(v1_7).n0("关注");
                        v6.a = v3_12;
                        v6.d = 3;
                        v4_5 = v4_4.l0(1000, v6);
                        if (v4_5 != v2_2) {
                            int v4_6 = ((com.yunke.rpa.uni.UiObject) v4_5);
                            v5_3 = 0;
                            if (v4_6 == 0) {
                                int v4_19 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(v1_7);
                                v6.a = v3_12;
                                v6.d = 7;
                                v4_20 = v4_19.l0(1000, v6);
                                if (v4_20 != v2_2) {
                                    if (((com.yunke.rpa.uni.UiObject) v4_20) == null) {
                                        v6.a = 0;
                                        v6.d = 8;
                                        v3_1 = v3_12.v0(v6);
                                        if (v3_1 != v2_2) {
                                            Object v3_2 = ((com.yunke.rpa.uni.UiObject) v3_1);
                                            if (v3_2 != null) {
                                                if ((!v3_2.isClickable()) || (!v3_2.isEnabled())) {
                                                    v6.d = 9;
                                                    v16 = v5_3;
                                                    if (com.yunke.rpa.uni.UiObject.B(v3_2, 0, 0, v6, 2, 0) != v2_2) {
                                                        v6.d = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                            Object v3_9 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(v1_7);
                                                            v6.d = 11;
                                                            v3_10 = v3_9.l0(2000, v6);
                                                            if (v3_10 != v2_2) {
                                                                int v4_28;
                                                                if (v3_10 == null) {
                                                                    v4_28 = v16;
                                                                } else {
                                                                    v4_28 = v1_7;
                                                                }
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_28);
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    com.yunke.rpa.uni.UiObject.u(v3_2, v5_3, v5_3, 2, 0);
                                                    v16 = v5_3;
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_3);
                                            }
                                        } else {
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_7);
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v4_6, 0, 0, 2, 0);
                                v6.a = v3_12;
                                v6.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                    int v4_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("不再提醒");
                                    v6.a = v3_12;
                                    v6.d = 5;
                                    v4_12 = v4_11.l0(2000, v6);
                                    if (v4_12 != v2_2) {
                                        if (((com.yunke.rpa.uni.UiObject) v4_12) == null) {
                                        } else {
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, v5_3, v5_3, 2, 0);
                                            v6.a = v3_12;
                                            v6.d = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(800, v6) != v2_2) {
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
                    }
                } else {
                }
            case 1:
                v3_12 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_7 = 1;
                break;
            case 2:
                v3_12 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_7 = 1;
                break;
            case 3:
                v3_12 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_5 = v1_1;
                v1_7 = 1;
                break;
            case 4:
                v3_12 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_7 = 1;
                break;
            case 5:
                v3_12 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_12 = v1_1;
                v1_7 = 1;
                break;
            case 6:
                v3_12 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_7 = 1;
                break;
            case 7:
                v3_12 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_20 = v1_1;
                v1_7 = 1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_1 = v1_1;
                v1_7 = 1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_7 = 1;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_7 = 1;
                v16 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_10 = v1_1;
                v1_7 = 1;
                v16 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object q0(String p22, String p23, int p24, kotlin.coroutines.Continuation p25)
    {
        int v1_2;
        if (!(p25 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$d)) {
            v1_2 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$d(this, p25);
        } else {
            v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$d) p25);
            com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$d) p25).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$d) p25).g = (v2_2 - -2147483648);
            }
        }
        String v4_1;
        IllegalStateException v0_6;
        IllegalStateException v13_1;
        int v11_0;
        String v4_2;
        int v12_2;
        int v11_1;
        int v1_4;
        int v12_0;
        IllegalStateException v0_5 = v1_2.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v1_2.g;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            v0_6 = p22;
            v4_1 = p24;
            v11_0 = v1_2;
            v12_0 = 0;
            v1_4 = p23;
            if (v12_0 >= v4_1) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                v11_0.a = v0_6;
                v11_0.b = v1_4;
                v11_0.c = v4_1;
                v11_0.d = v12_0;
                v11_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v11_0) != v3_0) {
                    v12_2 = v1_4;
                    v1_2 = v11_0;
                    v11_1 = v4_1;
                    v4_2 = v12_0;
                    v13_1 = v0_6;
                    IllegalStateException v0_12 = com.yunke.rpa.api.By.a.q(v13_1).n0(v12_2).w0(1);
                    v1_2.a = v13_1;
                    v1_2.b = v12_2;
                    v1_2.c = v11_1;
                    v1_2.d = v4_2;
                    v1_2.g = 2;
                    v0_5 = v0_12.l0(500, v1_2);
                    if (v0_5 == v3_0) {
                        return v3_0;
                    } else {
                        String v4_3 = v1_2;
                        v1_4 = v12_2;
                        com.yunke.rpa.uni.UiObject v14_1 = ((com.yunke.rpa.uni.UiObject) v0_5);
                        if (v14_1 == null) {
                            v4_1 = v11_1;
                            v11_0 = v4_3;
                            v12_0 = (v4_2 + 1);
                            v0_6 = v13_1;
                        } else {
                            v4_3.a = 0;
                            v4_3.b = 0;
                            v4_3.g = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v14_1, 0, 0, v4_3, 2, 0) == v3_0) {
                                return v3_0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v1_2.d;
                v11_1 = v1_2.c;
                v12_2 = ((String) v1_2.b);
                v13_1 = ((String) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
            } else {
                if (v4_0 == 2) {
                    v4_2 = v1_2.d;
                    v11_1 = v1_2.c;
                    v12_2 = ((String) v1_2.b);
                    v13_1 = ((String) v1_2.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v0_5);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object r0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$k)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$k(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$k) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$k) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$k) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_1;
        com.yunke.helper.newScript.core.StepResult$Failed v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (!this.n0()) {
                v0_2.a = this;
                v0_2.d = 1;
                v7_1 = this.s0(v0_2);
                if (v7_1 != v1_1) {
                    v2_1 = this;
                    if (!((Boolean) v7_1).booleanValue()) {
                        v0_2.a = v2_1;
                        v0_2.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                            v0_2.a = 0;
                            v0_2.d = 3;
                            v7_1 = v2_1.s0(v0_2);
                            if (v7_1 == v1_1) {
                                return v1_1;
                            }
                        }
                    } else {
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    }
                }
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        if (!((Boolean) v7_1).booleanValue()) {
            return new com.yunke.helper.newScript.core.StepResult$Failed("进入搜索页失败");
        } else {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }

    private final Object s0(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$l)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$l(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$l) p13);
            long v1_7 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$l) p13).c;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$l) p13).c = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$l v4 = v0_4;
        int v13_4 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10 = 0;
        switch (v4.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_4);
                int v13_13 = com.yunke.rpa.api.By.a.z("首页").m("android.view.ViewGroup").w0(1);
                v4.c = 1;
                v13_4 = v13_13.l0(1000, v4);
                if (v13_4 != v0_2) {
                    long v1_10 = ((com.yunke.rpa.uni.UiObject) v13_4);
                    if (v1_10 != 0) {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4, 2, 0) != v0_2) {
                            v4.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(800, v4) != v0_2) {
                                int v13_20 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("搜索").w0(1);
                                v4.c = 4;
                                v13_4 = v13_20.l0(2000, v4);
                                if (v13_4 != v0_2) {
                                    long v1_16 = ((com.yunke.rpa.uni.UiObject) v13_4);
                                    if (v1_16 != 0) {
                                        if ((!v1_16.isClickable()) || (!v1_16.isEnabled())) {
                                            v4.c = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_16, 0, 0, v4, 2, 0) != v0_2) {
                                                v4.c = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(800, v4) != v0_2) {
                                                    int v13_3 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                    v4.c = 7;
                                                    v13_4 = v13_3.l0(1500, v4);
                                                    if (v13_4 != v0_2) {
                                                        if (v13_4 != 0) {
                                                            v10 = 1;
                                                        }
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10);
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v1_16, 0, 0, 2, 0);
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    private final Object t0(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$m)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$m(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$m) p15);
            com.yunke.rpa.uni.UiObject v1_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$m) p15).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$m) p15).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$m v4 = v0_4;
        Object v15_3 = v4.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_3);
            Object v15_6 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(1);
            v4.c = 1;
            v15_3 = v15_6.l0(3000, v4);
            if (v15_3 != v0_2) {
                Object v15_7 = ((com.yunke.rpa.uni.UiObject) v15_3);
                if (v15_7 == null) {
                    return "未找到分类区域";
                } else {
                    com.yunke.rpa.uni.UiObject v1_4 = com.yunke.rpa.api.By.a;
                    com.yunke.rpa.uni.UiObject v12_4 = v15_7.N(v1_4.q("android.widget.TextView").n0("用户").w0(1));
                    if (v12_4 == null) {
                        com.yunke.rpa.uni.UiObject v1_8 = v15_7.N(v1_4.q("android.widget.TextView").n0("账号").w0(1));
                        if (v1_8 == null) {
                            return "未找到用户按钮";
                        } else {
                            v4.c = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_2) {
                                v4.c = 5;
                                if (kotlinx.coroutines.DelayKt.delay(800, v4) == v0_2) {
                                    return v0_2;
                                }
                            }
                        }
                    } else {
                        v4.c = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v12_4, 0, 0, v4, 2, 0) != v0_2) {
                            v4.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(800, v4) != v0_2) {
                                return 0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v15_3);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v15_3);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v15_3);
                        return 0;
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v15_3);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v15_3);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    private final java.util.List u0(java.util.List p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            com.yunke.repository.db.model.MsgContent v1_0 = ((com.yunke.repository.db.model.MsgContent) v5_1.next());
            if ((!android.text.TextUtils.isEmpty(v1_0.getAnswer())) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_0.getAnswerType(), "1"))) {
                v0_1.add(v1_0);
            }
        }
        return v0_1;
    }

    private final Object v0(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$n)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$n(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$n) p13);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$n) p13).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$n) p13).c = (v1_2 - -2147483648);
            }
        }
        Object v13_2;
        Object v13_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                Object v13_23 = com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).n0("私信");
                v0_3.c = 1;
                v13_1 = v13_23.l0(3000, v0_3);
                if (v13_1 != v1_1) {
                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v13_2 != null) {
                    } else {
                        Object v13_27 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(1).v("发消息");
                        v0_3.c = 2;
                        v13_1 = v13_27.l0(1000, v0_3);
                        if (v13_1 != v1_1) {
                            v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                            if (v13_2 != null) {
                            } else {
                                Object v13_31 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").w0(1).v("发私信");
                                v0_3.c = 3;
                                v13_1 = v13_31.l0(1000, v0_3);
                                if (v13_1 != v1_1) {
                                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                    if (v13_2 != null) {
                                    } else {
                                        Object v13_35 = com.yunke.rpa.api.By.a.q("android.widget.Button").w0(1).n0("发私信");
                                        v0_3.c = 4;
                                        v13_1 = v13_35.l0(1000, v0_3);
                                        if (v13_1 != v1_1) {
                                            v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                            if (v13_2 != null) {
                                            } else {
                                                Object v13_38 = com.yunke.rpa.api.By.a.R0("发消息").w0(1);
                                                v0_3.c = 5;
                                                v13_1 = v13_38.l0(1000, v0_3);
                                                if (v13_1 != v1_1) {
                                                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                                    if (v13_2 != null) {
                                                    } else {
                                                        Object v13_5 = com.yunke.rpa.api.By.a.R0("发私信").w0(1);
                                                        v0_3.c = 6;
                                                        v13_1 = v13_5.l0(1000, v0_3);
                                                        if (v13_1 != v1_1) {
                                                            v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                                            if (v13_2 != null) {
                                                            } else {
                                                                Object v13_8 = com.yunke.rpa.api.By.a.R0("私信").w0(1);
                                                                v0_3.c = 7;
                                                                v13_1 = v13_8.l0(1000, v0_3);
                                                                if (v13_1 != v1_1) {
                                                                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                                                    if (v13_2 != null) {
                                                                    } else {
                                                                        Object v13_11 = com.yunke.rpa.api.By.a.z("发消息").w0(1);
                                                                        v0_3.c = 8;
                                                                        v13_1 = v13_11.l0(1000, v0_3);
                                                                        if (v13_1 != v1_1) {
                                                                            v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                                                            if (v13_2 != null) {
                                                                            } else {
                                                                                Object v13_14 = com.yunke.rpa.api.By.a.z("发私信").w0(1);
                                                                                v0_3.c = 9;
                                                                                v13_1 = v13_14.l0(1000, v0_3);
                                                                                if (v13_1 != v1_1) {
                                                                                    v13_2 = ((com.yunke.rpa.uni.UiObject) v13_1);
                                                                                    if (v13_2 != null) {
                                                                                    } else {
                                                                                        Object v13_17 = com.yunke.rpa.api.By.a.z("私信").w0(1);
                                                                                        v0_3.c = 10;
                                                                                        v13_2 = v13_17.l0(1000, v0_3);
                                                                                        if (v13_2 != v1_1) {
                                                                                        } else {
                                                                                            return v1_1;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    return v1_1;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v1_1;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v1_1;
                                                                }
                                                            }
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    }
                                                } else {
                                                    return v1_1;
                                                }
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v13_1);
                return v13_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v13_2;
    }

    private final Object w0(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_0;
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$o)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$o(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$o) p19);
            com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript v2_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$o) p19).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$o) p19).f = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v12_0;
        int v4_1;
        int v13_0;
        Boolean v0_6 = v1_1.d;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.f;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_6);
            v13_0 = v2_0;
            v12_0 = 5;
            v4_1 = 0;
            if (v4_1 >= v12_0) {
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                v1_1.a = 0;
                v1_1.f = 5;
                if (kotlinx.coroutines.DelayKt.delay(500, v1_1) == v3_0) {
                    return v3_0;
                }
            } else {
                int v14_1 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_1, "getSaveDownFile()");
                Boolean v0_11 = com.yunke.rpa.api.By.a.R0(v14_1).m("TextView");
                v1_1.a = v13_0;
                v1_1.b = v12_0;
                v1_1.c = v4_1;
                v1_1.f = 1;
                v0_6 = v0_11.l0(1000, v1_1);
                if (v0_6 != v3_0) {
                    String v15_1 = v1_1;
                    Boolean v0_12 = ((com.yunke.rpa.uni.UiObject) v0_6);
                    if (v0_12 != null) {
                        v15_1.a = 0;
                        v15_1.f = 4;
                        if (com.yunke.rpa.uni.UiObject.B(v0_12, 0, 0, v15_1, 2, 0) != v3_0) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } else {
                        v15_1.a = v13_0;
                        v15_1.b = v12_0;
                        v15_1.c = v4_1;
                        v15_1.f = 2;
                        if (v13_0.G0(v15_1) != v3_0) {
                            v1_1 = v15_1;
                            v1_1.a = v13_0;
                            v1_1.b = v12_0;
                            v1_1.c = v4_1;
                            v1_1.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) == v3_0) {
                                return v3_0;
                            } else {
                                v4_1++;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_1 = v1_1.c;
                v12_0 = v1_1.b;
                v13_0 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_6);
            } else {
                if (v4_0 == 2) {
                    v4_1 = v1_1.c;
                    v12_0 = v1_1.b;
                    v13_0 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_6);
                } else {
                    if (v4_0 == 3) {
                        v4_1 = v1_1.c;
                        v12_0 = v1_1.b;
                        v13_0 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_6);
                    } else {
                        if (v4_0 == 4) {
                            kotlin.ResultKt.throwOnFailure(v0_6);
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        } else {
                            if (v4_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_6);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final Object x0(String p6, kotlin.coroutines.Continuation p7)
    {
        java.util.Iterator v7_3 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.V0("小红书号"), 0, 1, 0);
        if (v7_3 != null) {
            java.util.Iterator v7_1 = v7_3.iterator();
            while (v7_1.hasNext()) {
                com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.rpa.uni.UiObject) v7_1.next());
                if ((v1_2.Q0().length() > 0) && (kotlin.text.StringsKt.endsWith$default(v1_2.Q0(), p6, 0, 2, 0))) {
                    return v1_2;
                }
            }
        }
        return 0;
    }

    private final Object y0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$p)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$p(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$p) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$p) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$p) p7).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.c = 1;
            if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_2) != v1_1) {
                v0_2.c = 2;
                if (kotlinx.coroutines.DelayKt.delay(1200, v0_2) != v1_1) {
                    v0_2.c = 3;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v7_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void z0()
    {
        if (!this.m) {
            this.m = 1;
            com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.B(this.f);
            return;
        } else {
            return;
        }
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        String v0_4;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$s)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$s(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$s) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$s) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$s) p5).d = (v1_2 - -2147483648);
            }
        }
        String v0_2;
        kotlin.Unit v5_1 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_4.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_4.a = this;
            v0_4.d = 1;
            if (super.A(v0_4) != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v0_2.F0().e);
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$e(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("检查应用安装", new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$f(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("启动小红书并进入首页", new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$g(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("进入搜索页", new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$h(this, 0), 0, 0, 0, 0, 60, 0);
        new com.yunke.helper.newScript.core.ScriptStep$Logic("搜索目标并进入私信页", new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$i(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v6_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic;
        v6_1("发送私信内容", new com.yunke.helper.newScript.wechat.SyncXhsSendPrivateMsgScript$j(this, 0), 0, 0, 0, 0, 60, 0);
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {v1_1, v6_1}));
    }

    protected java.util.List t()
    {
        return kotlin.collections.CollectionsKt.listOf(com.yunke.helper.newScript.nodes.XhsNodes.a.d());
    }

    protected String v()
    {
        return this.h;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p1, kotlin.coroutines.Continuation p2)
    {
        if (!this.m) {
            if (!(p1 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
                if ((p1 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) {
                    this.z0();
                }
            } else {
                this.A0();
            }
        }
        if ((p1 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
            com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.p(this.f);
        }
        return kotlin.Unit.INSTANCE;
    }
}
