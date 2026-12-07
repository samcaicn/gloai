package com.yunke.helper.newScript.wechat;
public final class SyncTiktokSendScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int y = 8;
    private final String e;
    private final int f;
    private final String g;
    private final com.yunke.repository.db.table.AppInstanceModel h;
    private final boolean i;
    private final com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback j;
    private final String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private int r;
    private String s;
    private int t;
    private final java.util.List u;
    private volatile boolean v;
    private java.util.concurrent.Future w;
    private java.util.concurrent.ScheduledExecutorService x;

    static SyncTiktokSendScript()
    {
        return;
    }

    public SyncTiktokSendScript(String p18, int p19, String p20, com.yunke.repository.db.table.AppInstanceModel p21, boolean p22, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskConfig");
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v0_1 = ;
v0_1.e = p18;
        v0_1.f = p19;
        v0_1.g = p20;
        v0_1.h = p21;
        v0_1.i = p22;
        v0_1.j = p23;
        v0_1.k = "抖音发送任务";
        v0_1.l = "";
        v0_1.m = "";
        v0_1.n = "";
        v0_1.o = "";
        v0_1.p = "";
        v0_1.q = "";
        v0_1.r = 1;
        v0_1.s = "";
        String v5 = "拒绝";
        String v7 = "暂不公开";
        String v9 = "以后再说";
        String v11 = "知道了";
        String v13 = "仅在使用该应用时允许";
        v0_1.u = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"同意", "本次使用允许"}));
        return;
    }

    public synthetic SyncTiktokSendScript(String p8, int p9, String p10, com.yunke.repository.db.table.AppInstanceModel p11, boolean p12, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 4) != 0) {
            p10 = "";
        }
        com.yunke.repository.db.table.AppInstanceModel v4;
        if ((p14 & 8) == 0) {
            v4 = p11;
        } else {
            v4 = 0;
        }
        if ((p14 & 16) != 0) {
            p12 = 0;
        }
        com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback v6;
        if ((p14 & 32) == 0) {
            v6 = p13;
        } else {
            v6 = 0;
        }
        this(p8, p9, p10, v4, p12, v6);
        return;
    }

    private final Object A0(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b0)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b0(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b0) p9);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b0) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b0) p9).d = (v1_2 - -2147483648);
            }
        }
        Boolean v9_2;
        int v2_1;
        Boolean v9_1 = v0_3.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v9_2 = 0;
            v0_3.a = v9_2;
            v0_3.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(3000, v0_3) != v1_1) {
                v2_1 = v9_2;
                Boolean v9_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("正在导入").w0(1);
                v0_3.a = v2_1;
                v0_3.d = 2;
                v9_1 = v9_11.l0(1000, v0_3);
                if (v9_1 == v1_1) {
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_1 = v0_3.a;
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    if (((com.yunke.rpa.uni.UiObject) v9_1) != null) {
                        Boolean v9_7 = com.yunke.helper.script.Script.a.n();
                        String v6_1 = new StringBuilder();
                        v6_1.append("抖音-isLoading-index-------");
                        v6_1.append(v2_1);
                        com.yunke.util.j.a(v9_7, v6_1.toString());
                        v9_2 = (v2_1 + 1);
                        if (v9_2 < 10) {
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            }
        }
        return v1_1;
    }

    private final boolean B0(String p1)
    {
        return 1;
    }

    private final Object C0(kotlin.coroutines.Continuation p11)
    {
        String v0_8;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c0)) {
            v0_8 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c0(this, p11);
        } else {
            v0_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c0) p11);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c0) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c0) p11).d = (v1_2 - -2147483648);
            }
        }
        void v2_3;
        void v2_7;
        String v0_1;
        com.yunke.helper.newScript.core.StepResult$Success v11_1 = v0_8.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        void v2_0 = v0_8.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (this.h == null) {
                com.yunke.helper.newScript.core.StepResult$Success v11_19 = kotlinx.coroutines.Dispatchers.getMain();
                void v2_2 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$d0(0);
                v0_8.a = this;
                v0_8.d = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v11_19, v2_2, v0_8) == v1_1) {
                    return v1_1;
                }
            }
            v2_3 = this;
            com.yunke.helper.utils.WindowConsoleLogUtils v6_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "mContext");
            com.yunke.helper.newScript.core.StepResult$Success v11_22 = com.yunke.helper.utils.AppUtils.a.i(v6_1);
            StringBuilder v8_3 = new StringBuilder();
            v8_3.append("appVersion:");
            v8_3.append(v11_22);
            com.yunke.util.LogUtils.a.c(v8_3.toString());
            com.yunke.helper.utils.WindowConsoleLogUtils v6_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v8_6 = new StringBuilder();
            v8_6.append("已装版本：抖音V");
            v8_6.append(v11_22);
            v6_4.f(v8_6.toString());
            v0_8.a = v2_3;
            v0_8.d = 2;
            if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v0_8) != v1_1) {
                if (!v2_3.m0()) {
                    v2_7 = v2_3.L0();
                    v0_8.a = v2_7;
                    v0_8.d = 3;
                    if (kotlinx.coroutines.DelayKt.delay(5000, v0_8) != v1_1) {
                        if (!v2_7.m0()) {
                            v0_8.a = v2_7;
                            v0_8.d = 4;
                            v11_1 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_8);
                            if (v11_1 != v1_1) {
                                v0_1 = v2_7;
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v0_8.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 == 3) {
                        v2_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v0_8.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v0_8.a);
                            kotlin.ResultKt.throwOnFailure(v11_1);
                        }
                    }
                }
            }
        }
        if (((Boolean) v11_1).booleanValue()) {
            if (!v0_1.m0()) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
        }
    }

    private final void D0(String p22, com.yunke.repository.db.table.AppInstanceModel p23, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p24)
    {
        if (p24 != null) {
            p24.a(0, "", 1);
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v1_3 = com.yunke.helper.script.Script.a.n();
        android.app.Application v3_0 = com.yunke.util.TaskAutoManager.a;
        android.content.Intent v4_0 = v3_0.k();
        com.yunke.util.GsonUtils v5_1 = new StringBuilder();
        v5_1.append("提交记录");
        v5_1.append(v4_0);
        v5_1.append(p22);
        com.yunke.util.j.c(v1_3, v5_1.toString());
        if ((!this.i) && ((v3_0.k()) && (!android.text.TextUtils.isEmpty(p22)))) {
            android.content.Intent v4_4 = new android.content.Intent();
            v4_4.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v6_3 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v6_3.setType("publish_tiktok_work");
            v6_3.setDuration(0);
            v6_3.setTarget("");
            v6_3.setContent(p22);
            v6_3.setAssId("");
            if (p23 != null) {
                v6_3.setThirdUserId(p23.getAccount());
                v6_3.setThirdUserId(p23.getName());
            }
            v4_4.putExtra("body", com.yunke.util.GsonUtils.a.d(v6_3));
            v4_4.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v4_4);
            return;
        } else {
            return;
        }
    }

    static synthetic void E0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.helper.script.growup.TiktokGrowUpScript$TaskCallback p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.D0(p2, p3, p4);
        return;
    }

    private final Object F0(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$f0)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$f0(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$f0) p12);
            com.yunke.helper.newScript.wechat.SyncTiktokSendScript v1_11 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$f0) p12).d;
            if ((v1_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$f0) p12).d = (v1_11 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$f0 v4 = v0_4;
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v10;
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v1_1;
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v1_4;
        com.yunke.helper.newScript.core.StepResult$Failed v12_10 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_10);
                com.yunke.helper.newScript.core.StepResult$Failed v12_20 = com.yunke.rpa.api.By.a.q("TextView").n0("发布");
                v4.a = this;
                v4.d = 1;
                v12_10 = v12_20.l0(2000, v4);
                if (v12_10 != v0_2) {
                    v10 = this;
                    com.yunke.helper.newScript.wechat.SyncTiktokSendScript v1_16 = ((com.yunke.rpa.uni.UiObject) v12_10);
                    if (v1_16 == null) {
                        com.yunke.helper.newScript.core.StepResult$Failed v12_23 = com.yunke.rpa.api.By.a.q("TextView").n0("发作品");
                        v4.a = v10;
                        v4.d = 5;
                        v12_10 = v12_23.l0(2000, v4);
                        if (v12_10 != v0_2) {
                            com.yunke.helper.newScript.wechat.SyncTiktokSendScript v1_20 = ((com.yunke.rpa.uni.UiObject) v12_10);
                            if (v1_20 == null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------发布111");
                                return new com.yunke.helper.newScript.core.StepResult$Failed("未找到发布按钮");
                            } else {
                                v4.a = v10;
                                v4.d = 6;
                                if (com.yunke.rpa.uni.UiObject.B(v1_20, 0, 0, v4, 2, 0) != v0_2) {
                                    v1_4 = v10;
                                    v4.a = v1_4;
                                    v4.d = 7;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------发布AutoTaskQueueService111");
                                        v4.a = 0;
                                        v4.d = 8;
                                        if (v1_4.K0(v4) != v0_2) {
                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                        } else {
                                            return v0_2;
                                        }
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return v0_2;
                        }
                    } else {
                        v4.a = v10;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_16, 0, 0, v4, 2, 0) != v0_2) {
                            v1_1 = v10;
                            v4.a = v1_1;
                            v4.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_2) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------发布");
                                v4.a = 0;
                                v4.d = 4;
                                if (v1_1.K0(v4) != v0_2) {
                                } else {
                                    return v0_2;
                                }
                            } else {
                                return v0_2;
                            }
                        } else {
                            return v0_2;
                        }
                    }
                } else {
                    return v0_2;
                }
            case 1:
                com.yunke.helper.newScript.wechat.SyncTiktokSendScript v1_12 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                v10 = v1_12;
                break;
            case 2:
                v1_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 3:
                v1_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 5:
                com.yunke.helper.newScript.wechat.SyncTiktokSendScript v1_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                v10 = v1_7;
                break;
            case 6:
                v1_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 7:
                v1_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_10);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v12_10);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final void G0(String p4, boolean p5)
    {
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$pushResult$1 v5_3;
        if (!this.m0()) {
            v5_3 = 3;
        } else {
            v5_3 = -1;
        }
        com.yunke.common.net.request.TaskCompleteBody v0_1 = new com.yunke.common.net.request.TaskCompleteBody();
        v0_1.setUserId(com.yunke.common.i.d().getUserId());
        v0_1.setTaskKey(p4);
        v0_1.setDoStatus(v5_3);
        try {
            retrofit2.Call v4_3 = com.yunke.common.net.d.with().O0(v0_1).execute();
            com.yunke.helper.newScript.wechat.SyncTiktokSendScript$pushResult$1 v5_2 = com.yunke.helper.script.Script.a.n();
            retrofit2.Call v4_5 = com.yunke.util.GsonUtils.a.d(v4_3.body());
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("上传数据---");
            v1_3.append(v4_5);
            com.yunke.util.j.c(v5_2, v1_3.toString());
            return;
        } catch (retrofit2.Call v4_7) {
            com.yunke.helper.newScript.wechat.SyncTiktokSendScript$pushResult$1 v5_5 = com.yunke.helper.script.Script.a.n();
            retrofit2.Call v4_8 = v4_7.getMessage();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("taskComplete同步上报异常，改异步重试: ");
            v1_5.append(v4_8);
            com.yunke.util.j.c(v5_5, v1_5.toString());
            com.yunke.common.net.d.with().O0(v0_1).enqueue(new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$pushResult$1());
            return;
        }
    }

    private final void H0()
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

    private final Object I0(kotlin.coroutines.Continuation p4)
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private final Object J0(kotlin.coroutines.Continuation p12)
    {
        String v0_8;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$g0)) {
            v0_8 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$g0(this, p12);
        } else {
            v0_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$g0) p12);
            int v1_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$g0) p12).d;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$g0) p12).d = (v1_4 - -2147483648);
            }
        }
        int v10;
        int v1_11;
        String v0_1;
        int v1_13;
        int v1_9;
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$g0 v4 = v0_8;
        com.yunke.helper.newScript.core.StepResult$Failed v12_12 = v4.b;
        String v0_6 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = v4.d;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_12);
            if (!this.B0(this.o)) {
                v0_1 = this;
            } else {
                com.yunke.helper.newScript.core.StepResult$Failed v12_17 = com.yunke.rpa.api.By.a.q("Button").n0("视频");
                v4.a = this;
                v4.d = 1;
                v12_12 = v12_17.l0(2000, v4);
                if (v12_12 != v0_6) {
                    v10 = this;
                    int v1_8 = ((com.yunke.rpa.uni.UiObject) v12_12);
                    if (v1_8 == 0) {
                        com.yunke.helper.newScript.core.StepResult$Failed v12_19 = com.yunke.helper.accessibility.n.C("android.widget.Button", "视频");
                        v1_9 = 0;
                        if (v12_19 == null) {
                            if (v1_9 != 0) {
                                v1_13 = v10;
                                v4.a = v1_13;
                                v4.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_6) {
                                    v0_1 = v1_13;
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------点击视频");
                                } else {
                                    return v0_6;
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("未找到视频按钮");
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "二次查找视频节点");
                            com.yunke.helper.newScript.core.StepResult$Failed v12_20 = com.yunke.rpa.api.By.a.y(v12_19);
                            if (v12_20 == null) {
                            } else {
                                v4.a = v10;
                                v4.d = 3;
                                if (com.yunke.rpa.uni.UiObject.B(v12_20, 0, 0, v4, 2, 0) != v0_6) {
                                    v1_11 = v10;
                                    v10 = v1_11;
                                    v1_9 = kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    } else {
                        v4.a = v10;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_6) {
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                int v1_6 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_12);
                v10 = v1_6;
            } else {
                if (v1_2 == 2) {
                    v1_13 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_12);
                } else {
                    if (v1_2 == 3) {
                        v1_11 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_12);
                    } else {
                        if (v1_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                            kotlin.ResultKt.throwOnFailure(v12_12);
                        }
                    }
                }
            }
        }
        if (!v0_1.m0()) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
        }
    }

    private final void L0()
    {
        this.v = 0;
        if (this.x == null) {
            this.x = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        }
        this.n0();
        return;
    }

    private final void M0()
    {
        this.v = 1;
        String v1_1 = this.x;
        if (v1_1 != null) {
            v1_1.shutdownNow();
        }
        this.x = 0;
        String v1_3 = this.w;
        if (v1_3 != null) {
            v1_3.cancel(1);
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------停止弹窗");
        return;
    }

    public static synthetic void O(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0)
    {
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript.o0(p0);
        return;
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i0(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l0(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.p0(p1);
    }

    public static final synthetic Object U(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.q0(p1);
    }

    public static final synthetic Object V(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.r0(p1);
    }

    public static final synthetic Object W(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.s0(p1);
    }

    public static final synthetic Object X(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    public static final synthetic Object Y(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u0(p1);
    }

    public static final synthetic Object Z(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    public static final synthetic Object a0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x0(p1);
    }

    public static final synthetic Object b0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y0(p1);
    }

    public static final synthetic Object c0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.z0(p1);
    }

    public static final synthetic Object d0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.A0(p1);
    }

    public static final synthetic Object e0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C0(p1);
    }

    public static final synthetic Object f0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.F0(p1);
    }

    public static final synthetic Object g0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I0(p1);
    }

    public static final synthetic Object h0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.J0(p1);
    }

    private final Object i0(kotlin.coroutines.Continuation p11)
    {
        String v0_8;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a)) {
            v0_8 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a(this, p11);
        } else {
            v0_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a) p11);
            com.yunke.helper.newScript.core.StepResult$Failed v1_11 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a) p11).f;
            if ((v1_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a) p11).f = (v1_11 - -2147483648);
            }
        }
        Object v3_3;
        com.yunke.helper.newScript.core.StepResult$Failed v1_4;
        String v11_1;
        String v0_3;
        int v5_1;
        com.yunke.helper.newScript.core.StepResult$Failed v1_1;
        int v2_2;
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a v4 = v0_8;
        String v11_3 = v4.d;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.core.StepResult$Failed v1_7 = v4.f;
        if (v1_7 == null) {
            kotlin.ResultKt.throwOnFailure(v11_3);
            String v11_15 = com.yunke.helper.script.Script.a.n();
            com.yunke.helper.newScript.core.StepResult$Failed v1_8 = this.l;
            String v6_1 = this.m;
            String v8_2 = new StringBuilder();
            v8_2.append("抖音---------");
            v8_2.append(v1_8);
            v8_2.append("---");
            v8_2.append(v6_1);
            com.yunke.util.j.a(v11_15, v8_2.toString());
            if ((android.text.TextUtils.isEmpty(this.l)) && (android.text.TextUtils.isEmpty(this.m))) {
                v0_3 = this;
            } else {
                String v11_21 = com.yunke.rpa.api.By.a.q("EditText");
                v4.a = this;
                v4.f = 1;
                v11_3 = v11_21.l0(3000, v4);
                if (v11_3 != v0_2) {
                    v5_1 = this;
                    com.yunke.helper.newScript.core.StepResult$Failed v1_20;
                    String v11_22 = ((com.yunke.rpa.uni.UiObject) v11_3);
                    String v6_2 = "";
                    if ((!android.text.TextUtils.isEmpty(v5_1.m)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", v5_1.m))) {
                        com.yunke.helper.newScript.core.StepResult$Failed v1_19 = v5_1.l;
                        if (v1_19 == null) {
                            v1_19 = "";
                        }
                        String v8_4 = v5_1.m;
                        if (v8_4 != null) {
                            v6_2 = v8_4;
                        }
                        String v8_6 = new StringBuilder();
                        v8_6.append(v1_19);
                        v8_6.append(v6_2);
                        v1_20 = v8_6.toString();
                    } else {
                        com.yunke.helper.newScript.core.StepResult$Failed v1_21 = v5_1.l;
                        if (v1_21 != null) {
                            v6_2 = v1_21;
                        }
                        v1_20 = v6_2;
                    }
                    v4.a = v5_1;
                    v4.b = v11_22;
                    v4.c = v1_20;
                    v4.f = 2;
                    if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_2) {
                        v1_1 = v11_22;
                        v11_1 = v1_20;
                        String v8_0 = v5_1;
                        if (v1_1 != null) {
                            v4.a = v8_0;
                            v4.b = v1_1;
                            v4.c = v11_1;
                            v4.f = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_1, 0, 0, v4, 2, 0) != v0_2) {
                                v2_2 = v1_1;
                                v3_3 = v8_0;
                                v1_4 = v11_1;
                                v2_2.K0(v1_4, 0);
                                v4.a = v3_3;
                                v4.b = 0;
                                v4.c = 0;
                                v4.f = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                                    v0_3 = v3_3;
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到编辑框");
                        }
                    }
                }
            }
        } else {
            if (v1_7 == 1) {
                com.yunke.helper.newScript.core.StepResult$Failed v1_14 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                v5_1 = v1_14;
            } else {
                if (v1_7 == 2) {
                    com.yunke.helper.newScript.core.StepResult$Failed v1_3 = ((String) v4.c);
                    Object v3_1 = ((com.yunke.rpa.uni.UiObject) v4.b);
                    v5_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v11_3);
                    v11_1 = v1_3;
                    v1_1 = v3_1;
                } else {
                    if (v1_7 == 3) {
                        v1_4 = ((String) v4.c);
                        v2_2 = ((com.yunke.rpa.uni.UiObject) v4.b);
                        v3_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v11_3);
                    } else {
                        if (v1_7 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                            kotlin.ResultKt.throwOnFailure(v11_3);
                        }
                    }
                }
            }
        }
        if (!v0_3.m0()) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
        }
    }

    private final Object j0(kotlin.coroutines.Continuation p15)
    {
        String v0_8;
        if (!(p15 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b)) {
            v0_8 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b(this, p15);
        } else {
            v0_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b) p15);
            Object v1_19 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b) p15).e;
            if ((v1_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b) p15).e = (v1_19 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$b v4 = v0_8;
        Object v1_5;
        int v2_5;
        Object v15_4;
        com.yunke.helper.newScript.core.StepResult$Success v11_1;
        Object v1_11;
        String v0_3;
        Object v1_21;
        Object v15_1 = v4.c;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.core.StepResult$Success v11_0 = 1;
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                if ((this.p.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.p, "1"))) {
                    v0_3 = this;
                    if (!v0_3.m0()) {
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                    }
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                } else {
                    Object v15_30 = com.yunke.rpa.api.By.a.q("Button").v("你在哪里");
                    v4.a = this;
                    v4.e = 1;
                    v15_1 = v15_30.l0(500, v4);
                    if (v15_1 != v0_1) {
                        v1_21 = this;
                        Object v15_31 = ((com.yunke.rpa.uni.UiObject) v15_1);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------位置按钮");
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入位置选择页...");
                        if (v15_31 != null) {
                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v15_31, 0, 0, 2, 0));
                        }
                        v4.a = v1_21;
                        v4.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(6000, v4) != v0_1) {
                            int v3_0;
                            v15_4 = v1_21;
                            Object v1_1 = com.yunke.rpa.api.By.a.q("com.lynx.tasm.behavior.ui.LynxFlattenUI").F(2000);
                            if (v1_1 == null) {
                                v3_0 = 0;
                            } else {
                                v3_0 = v1_1.size();
                            }
                            int v5_0 = 0;
                            int v6_0 = 0;
                            while (v5_0 < v3_0) {
                                int v12_0;
                                if (v1_1 == null) {
                                    v12_0 = 0;
                                } else {
                                    v12_0 = ((com.yunke.rpa.uni.UiObject) v1_1.get(v5_0));
                                }
                                int v13_0;
                                if (v12_0 == 0) {
                                    v13_0 = 0;
                                } else {
                                    v13_0 = v12_0.getText();
                                }
                                if (String.valueOf(v13_0).length() > 0) {
                                    v6_0++;
                                    if (v6_0 > 1) {
                                        if (v12_0 != 0) {
                                            v4.a = v15_4;
                                            v4.e = 3;
                                            if (com.yunke.rpa.uni.UiObject.B(v12_0, 0, 0, v4, 2, 0) == v0_1) {
                                            }
                                        }
                                        v1_5 = v15_4;
                                        v4.a = v1_5;
                                        v4.e = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                            v15_4 = v1_5;
                                            if (v11_0 == null) {
                                                Object v1_7 = com.yunke.rpa.api.By.a.q("com.bytedance.ies.xelement.input.LynxInputView");
                                                v4.a = v15_4;
                                                v4.e = 5;
                                                Object v1_8 = com.yunke.rpa.uni.BySelector.m0(v1_7, 0, v4, 1, 0);
                                                if (v1_8 != v0_1) {
                                                    v11_1 = v15_4;
                                                    v15_1 = v1_8;
                                                    Object v15_5 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                                    if (v15_5 != null) {
                                                        Object v15_6 = v15_5.u0();
                                                        if (v15_6 != null) {
                                                            v1_11 = v15_6.o(8);
                                                            if (v1_11 != null) {
                                                                v4.a = v11_1;
                                                                v4.b = v1_11;
                                                                v4.e = 6;
                                                                if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 2, 0) != v0_1) {
                                                                    v2_5 = v11_1;
                                                                    Object v15_10 = com.yunke.helper.script.Script.a.n();
                                                                    Object v1_12 = v1_11.getText();
                                                                    int v3_4 = new StringBuilder();
                                                                    v3_4.append("抖音---------位置按钮");
                                                                    v3_4.append(v1_12);
                                                                    com.yunke.util.j.a(v15_10, v3_4.toString());
                                                                    v4.a = v2_5;
                                                                    v4.b = 0;
                                                                    v4.e = 7;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                                                        v0_3 = v2_5;
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                            }
                                                        }
                                                    }
                                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                } else {
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------位置按钮111");
                                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                                            }
                                        } else {
                                        }
                                    }
                                }
                                v5_0++;
                            }
                            v11_0 = 0;
                        } else {
                        }
                    } else {
                    }
                }
            case 1:
                v1_21 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                v1_21 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 3:
                v1_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                v1_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 5:
                Object v1_16 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v11_1 = v1_16;
                break;
            case 6:
                v1_11 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v2_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 7:
                v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object k0(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$c) p5).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.c = 1;
            v5_1 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_3);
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
        if (((Boolean) v5_1).booleanValue()) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("返回首页失败");
        }
    }

    private final Object l0(kotlin.coroutines.Continuation p2)
    {
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装抖音");
        }
    }

    private final boolean m0()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = this.t;
            if (v2_1 == null) {
                this.t = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                this.G0(this.s, 1);
            }
        }
        return v1;
    }

    private final void n0()
    {
        int v0_1;
        int v0_0 = this.x;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.submit(new com.yunke.helper.newScript.wechat.b(this));
        }
        this.w = v0_1;
        return;
    }

    private static final void o0(com.yunke.helper.newScript.wechat.SyncTiktokSendScript p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        while ((!p5.v) && ((!p5.m0()) && (!p5.v))) {
            java.util.Iterator v0_1 = p5.u.iterator();
            while (v0_1.hasNext()) {
                if ((!p5.m0()) && (!p5.v)) {
                    try {
                        String v1_3 = p5.v0(((String) v0_1.next()));
                    } catch (Exception) {
                        p5 = p5.M0();
                    }
                    if (v1_3 != null) {
                        com.yunke.rpa.uni.UiObject.u(v1_3, 0, 0, 2, 0);
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------关闭弹窗");
                        Thread.sleep(50);
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------弹窗循环");
                }
            }
        }
        return;
    }

    private final Object p0(kotlin.coroutines.Continuation p20)
    {
        com.yunke.rpa.api.By v2_1;
        if (!(p20 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$d)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$d(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$d) p20);
            int v3_78 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$d) p20).h;
            if ((v3_78 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$d) p20).h = (v3_78 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$d v6_0 = v2_1;
        int v3_33;
        int v9_4;
        int v10_0;
        int v3_1;
        int v3_56;
        int v3_3;
        int v4_7;
        int v3_5;
        String v7_1;
        Object v11_1;
        int v3_41;
        Object v11_2;
        Object v5_7;
        String v7_3;
        long v13_0;
        int v3_8;
        int v3_29;
        int v3_47;
        com.yunke.rpa.api.By v2_2;
        int v9_0;
        int v1_7 = v6_0.f;
        com.yunke.rpa.api.By v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                if (this.q.length() <= 0) {
                    v2_2 = this;
                    if (!v2_2.m0()) {
                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                    }
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入封面选择页...");
                    int v1_8 = com.yunke.rpa.api.By.a.q("TextView").n0("选封面");
                    v6_0.a = this;
                    v6_0.h = 1;
                    v1_7 = v1_8.l0(2000, v6_0);
                    if (v1_7 != v2_3) {
                        v10_0 = this;
                        int v3_17 = ((com.yunke.rpa.uni.UiObject) v1_7);
                        if (v3_17 != 0) {
                            v6_0.a = v10_0;
                            v6_0.h = 2;
                            v13_0 = 1000;
                            if (com.yunke.rpa.uni.UiObject.B(v3_17, 0, 0, v6_0, 2, 0) != v2_3) {
                                v3_8 = v10_0;
                                v6_0.a = v3_8;
                                v6_0.h = 3;
                                if (kotlinx.coroutines.DelayKt.delay(v13_0, v6_0) != v2_3) {
                                    int v1_15 = com.yunke.rpa.api.By.a.q("TextView").n0("相册");
                                    v6_0.a = v3_8;
                                    v6_0.h = 4;
                                    v1_7 = v1_15.l0(v13_0, v6_0);
                                    if (v1_7 != v2_3) {
                                        v7_3 = v3_8;
                                        int v1_16 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                        int v3_21 = com.yunke.rpa.api.By.a.q("TextView").v("相册");
                                        v6_0.a = v7_3;
                                        v6_0.b = v1_16;
                                        v6_0.h = 5;
                                        int v3_22 = v3_21.l0(v13_0, v6_0);
                                        if (v3_22 != v2_3) {
                                            v3_5 = v1_16;
                                            v1_7 = v3_22;
                                            int v1_17 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                            int v4_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                                            v6_0.a = v7_3;
                                            v6_0.b = v3_5;
                                            v6_0.c = v1_17;
                                            v6_0.h = 6;
                                            int v4_5 = v4_4.l0(v13_0, v6_0);
                                            if (v4_5 != v2_3) {
                                                v9_0 = v7_3;
                                                v7_1 = v3_5;
                                                v3_3 = v1_17;
                                                v1_7 = v4_5;
                                                int v1_19;
                                                int v1_18 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                v4_7 = (com.blankj.utilcode.util.g1.i() + -150);
                                                Object v5_2 = com.blankj.utilcode.util.g1.g();
                                                if (v1_18 == 0) {
                                                    v1_19 = (v5_2 + -200);
                                                } else {
                                                    v4_7 = (v1_18.l().width() + 150);
                                                    v1_19 = (v1_18.l().top + 80);
                                                }
                                                if (!v9_0.m0()) {
                                                    if (v7_1 == null) {
                                                        if (v3_3 == 0) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音--------没有找到");
                                                            int v3_27 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").V("com.ss.android.ugc.aweme:id/ci_");
                                                            v6_0.a = v9_0;
                                                            v6_0.b = 0;
                                                            v6_0.c = 0;
                                                            v6_0.d = v4_7;
                                                            v6_0.e = v1_19;
                                                            v6_0.h = 9;
                                                            int v3_28 = v3_27.l0(v13_0, v6_0);
                                                            if (v3_28 != v2_3) {
                                                                v5_7 = v1_19;
                                                                v1_7 = v3_28;
                                                                v3_29 = v9_0;
                                                                int v1_22 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                if (v1_22 != 0) {
                                                                    int v9_2 = v3_29;
                                                                    v6_0.a = v9_2;
                                                                    v6_0.h = 11;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v1_22, 0, 0, v6_0, 2, 0) != v2_3) {
                                                                        v3_1 = v9_2;
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音--------没有找到2");
                                                                        v6_0.a = v3_1;
                                                                        v6_0.h = 12;
                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_3) {
                                                                            int v1_40 = com.yunke.rpa.api.By.a.q("TextView").n0("所有照片");
                                                                            v6_0.a = v3_1;
                                                                            v6_0.h = 13;
                                                                            v1_7 = v1_40.l0(v13_0, v6_0);
                                                                            if (v1_7 != v2_3) {
                                                                                v9_4 = v3_1;
                                                                                int v3_42 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                                if (v3_42 == 0) {
                                                                                    if (!v9_4.m0()) {
                                                                                        int v3_50 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager");
                                                                                        v6_0.a = v9_4;
                                                                                        v6_0.h = 19;
                                                                                        v1_7 = com.yunke.rpa.uni.BySelector.m0(v3_50, 0, v6_0, 1, 0);
                                                                                        if (v1_7 != v2_3) {
                                                                                            int v1_54 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                                            if (v1_54 != 0) {
                                                                                                int v1_55 = v1_54.N(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView"));
                                                                                                if (v1_55 != 0) {
                                                                                                    int v3_55 = v1_55.o(0);
                                                                                                    if (v3_55 != 0) {
                                                                                                        v6_0.a = v9_4;
                                                                                                        v6_0.h = 20;
                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_55, 0, 0, v6_0, 2, 0) != v2_3) {
                                                                                                            v3_56 = v9_4;
                                                                                                            v6_0.a = v3_56;
                                                                                                            v6_0.h = 21;
                                                                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_3) {
                                                                                                                int v1_60 = v3_56;
                                                                                                                int v3_60 = com.yunke.rpa.api.By.a.q("TextView").n0("下一步");
                                                                                                                v6_0.a = v1_60;
                                                                                                                v6_0.h = 22;
                                                                                                                int v3_61 = com.yunke.rpa.uni.BySelector.m0(v3_60, 0, v6_0, 1, 0);
                                                                                                                if (v3_61 != v2_3) {
                                                                                                                    v11_2 = v1_60;
                                                                                                                    v1_7 = v3_61;
                                                                                                                    int v3_63 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                                                                    if (v3_63 == 0) {
                                                                                                                        int v4_29 = (com.blankj.utilcode.util.g1.i() - 100);
                                                                                                                        v6_0.a = v11_2;
                                                                                                                        v6_0.h = 24;
                                                                                                                        int v8_12 = v6_0;
                                                                                                                        v6_0 = v8_12;
                                                                                                                        if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_29, 150, 0, 0, v8_12, 8, 0) == v2_3) {
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        v6_0.a = v11_2;
                                                                                                                        v6_0.h = 23;
                                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_63, 0, 0, v6_0, 2, 0) == v2_3) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v3_41 = v11_2;
                                                                                                                    v6_0.a = v3_41;
                                                                                                                    v6_0.h = 25;
                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v2_3) {
                                                                                                                        int v1_68 = v3_41;
                                                                                                                        if (!v1_68.m0()) {
                                                                                                                            int v3_70 = com.yunke.rpa.api.By.a.q("TextView").n0("保存封面");
                                                                                                                            v6_0.a = v1_68;
                                                                                                                            v6_0.h = 26;
                                                                                                                            int v3_72 = com.yunke.rpa.uni.BySelector.m0(v3_70, 0, v6_0, 1, 0);
                                                                                                                            if (v3_72 != v2_3) {
                                                                                                                                v11_1 = v1_68;
                                                                                                                                v1_7 = v3_72;
                                                                                                                                int v3_74 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                                                                                if (v3_74 == 0) {
                                                                                                                                    int v4_35 = (com.blankj.utilcode.util.g1.i() - 100);
                                                                                                                                    v6_0.a = v11_1;
                                                                                                                                    v6_0.h = 28;
                                                                                                                                    int v8_15 = v6_0;
                                                                                                                                    v6_0 = v8_15;
                                                                                                                                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_35, 150, 0, 0, v8_15, 8, 0) == v2_3) {
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    v6_0.a = v11_1;
                                                                                                                                    v6_0.h = 27;
                                                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_74, 0, 0, v6_0, 2, 0) == v2_3) {
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v3_33 = v11_1;
                                                                                                                                v6_0.a = v3_33;
                                                                                                                                v6_0.h = 29;
                                                                                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_3) {
                                                                                                                                    v2_2 = v3_33;
                                                                                                                                } else {
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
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
                                                                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                                                                                    }
                                                                                } else {
                                                                                    int v1_41 = v3_42;
                                                                                    int v3_43 = v1_41.u0();
                                                                                    if (v3_43 == 0) {
                                                                                        v6_0.a = v9_4;
                                                                                        v6_0.h = 15;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v1_41, 0, 0, v6_0, 2, 0) == v2_3) {
                                                                                        }
                                                                                    } else {
                                                                                        v6_0.a = v9_4;
                                                                                        v6_0.h = 14;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_43, 0, 0, v6_0, 2, 0) == v2_3) {
                                                                                        }
                                                                                    }
                                                                                    v3_47 = v9_4;
                                                                                    v6_0.a = v3_47;
                                                                                    v6_0.h = 16;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(500, v6_0) != v2_3) {
                                                                                        v6_0.a = v3_47;
                                                                                        v6_0.h = 17;
                                                                                        if (v3_47.y0(v6_0) != v2_3) {
                                                                                            v6_0.a = v3_47;
                                                                                            v6_0.h = 18;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(v13_0, v6_0) != v2_3) {
                                                                                                v9_4 = v3_47;
                                                                                            } else {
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
                                                                    v6_0.a = v3_29;
                                                                    v6_0.h = 10;
                                                                    int v8_4 = v6_0;
                                                                    v6_0 = v8_4;
                                                                    if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_7, v5_7, 0, 0, v8_4, 8, 0) != v2_3) {
                                                                        v3_1 = v3_29;
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音--------没有找到1");
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            v6_0.a = v9_0;
                                                            v6_0.b = 0;
                                                            v6_0.c = 0;
                                                            v6_0.h = 8;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_3, 0, 0, v6_0, 2, 0) != v2_3) {
                                                                v3_1 = v9_0;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        v6_0.a = v9_0;
                                                        v6_0.b = 0;
                                                        v6_0.c = 0;
                                                        v6_0.h = 7;
                                                        if (com.yunke.rpa.uni.UiObject.B(v7_1, 0, 0, v6_0, 2, 0) != v2_3) {
                                                            v3_1 = v9_0;
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册1111}");
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                    return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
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
                            }
                        } else {
                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                        }
                    } else {
                    }
                }
            case 1:
                int v3_12 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v10_0 = v3_12;
                break;
            case 2:
                v3_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 3:
                v3_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 4:
                v3_8 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 5:
                v3_5 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v7_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 6:
                v3_3 = ((com.yunke.rpa.uni.UiObject) v6_0.c);
                v7_1 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                int v8_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                v9_0 = v8_1;
                break;
            case 7:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 8:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 9:
                int v3_85 = v6_0.e;
                String v7_24 = v6_0.d;
                int v8_18 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                v4_7 = v7_24;
                v5_7 = v3_85;
                v3_29 = v8_18;
                break;
            case 10:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 11:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 12:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 13:
                v3_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 14:
            case 15:
                v3_47 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 16:
                v3_47 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 17:
                v3_47 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_0 = 1000;
                break;
            case 18:
                v3_47 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 19:
                int v3_71 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v9_4 = v3_71;
                break;
            case 20:
                v3_56 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 21:
                v3_56 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 22:
                int v3_51 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v11_2 = v3_51;
                break;
            case 23:
            case 24:
                v3_41 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 25:
                v3_41 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 26:
                int v3_37 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v11_1 = v3_37;
                break;
            case 27:
            case 28:
                v3_33 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 29:
                v2_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_3;
    }

    private final Object q0(kotlin.coroutines.Continuation p26)
    {
        String v2_1;
        if (!(p26 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e)) {
            v2_1 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e) p26);
            int v3_59 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e) p26).h;
            if ((v3_59 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e) p26).h = (v3_59 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e v6 = v2_1;
        com.yunke.rpa.uni.UiObject v5_7;
        int v3_1;
        String v16;
        com.yunke.helper.newScript.core.StepResult$Failed v4_16;
        int v3_7;
        Object v1_13;
        Object v12_0;
        int v3_9;
        Object v12_1;
        com.yunke.rpa.uni.UiObject v5_1;
        com.yunke.helper.newScript.core.StepResult$Success v8_7;
        int v3_30;
        Object v12_3;
        Object v1_35;
        com.yunke.rpa.uni.UiObject v5_20;
        com.yunke.rpa.uni.UiObject v5_21;
        com.yunke.rpa.uni.UiObject v5_22;
        com.yunke.rpa.uni.UiObject v7_11;
        int v3_34;
        int v14_0;
        Object v1_2;
        Object v1_1 = v6.f;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = new kotlin.jvm.internal.Ref$IntRef();
                v1_2.element = this.r;
                int v3_17 = com.yunke.helper.script.Script.a.n();
                com.yunke.rpa.uni.UiObject v5_13 = v1_2.element;
                com.yunke.rpa.uni.UiObject v7_1 = new StringBuilder();
                v7_1.append("抖音---------相册选择");
                v7_1.append(v5_13);
                com.yunke.util.j.a(v3_17, v7_1.toString());
                v6.a = this;
                v6.b = v1_2;
                v6.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(3000, v6) != v2_2) {
                    v12_1 = this;
                    int v3_22 = com.yunke.rpa.api.By.a.q("TextView").n0("多选");
                    v6.a = v12_1;
                    v6.b = v1_2;
                    v6.h = 2;
                    v16 = "抖音---------相册选择";
                    v14_0 = 1000;
                    int v3_23 = com.yunke.rpa.uni.BySelector.m0(v3_22, 0, v6, 1, 0);
                    if (v3_23 != v2_2) {
                        v12_0 = v1_2;
                        v1_1 = v3_23;
                        v3_7 = v12_1;
                        Object v1_4 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_4 == null) {
                            if (!v3_7.m0()) {
                                Object v1_11 = com.yunke.rpa.api.By.a.q("TextView").n0("所有照片");
                                v6.a = v3_7;
                                v6.b = v12_0;
                                v6.h = 5;
                                v1_1 = v1_11.l0(v14_0, v6);
                                if (v1_1 != v2_2) {
                                    Object v1_12 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                    if (v1_12 == null) {
                                        v1_13 = v3_7;
                                        int v3_32 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager");
                                        v6.a = v1_13;
                                        v6.b = v12_0;
                                        v6.h = 12;
                                        int v3_33 = com.yunke.rpa.uni.BySelector.m0(v3_32, 0, v6, 1, 0);
                                        if (v3_33 != v2_2) {
                                            v5_21 = v1_13;
                                            v1_1 = v3_33;
                                            v3_34 = v12_0;
                                            Object v1_24 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                            if (v1_24 != null) {
                                                Object v1_25 = v1_24.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView"));
                                                if (v1_25 != null) {
                                                    v1_25.size();
                                                    com.yunke.rpa.uni.UiObject v7 = 1;
                                                    Object v1_27 = ((com.yunke.rpa.uni.UiObject) v1_25.get(0));
                                                    v4_16 = v1_27.p();
                                                    v7_11 = v1_27;
                                                    v8_7 = v3_34;
                                                    v12_3 = v5_21;
                                                    v5_22 = 0;
                                                    if (v5_22 >= v4_16) {
                                                        return new com.yunke.helper.newScript.core.StepResult$Failed("相册选择失败");
                                                    } else {
                                                        if (!v12_3.m0()) {
                                                            int v18_0;
                                                            Object v1_31 = v7_11.o(v5_22);
                                                            if (v1_31 == null) {
                                                                v18_0 = 0;
                                                            } else {
                                                                v18_0 = v1_31.N(com.yunke.rpa.api.By.a.q("TextView").w("未选中"));
                                                            }
                                                            Object v1_34 = com.yunke.helper.script.Script.a.n();
                                                            int v3_39 = new StringBuilder();
                                                            v3_39.append("抖音---------相册个数");
                                                            v3_39.append(v4_16);
                                                            com.yunke.util.j.a(v1_34, v3_39.toString());
                                                            if (v18_0 == 0) {
                                                                v1_35 = v4_16;
                                                                int v3 = 2000;
                                                                int v18_1;
                                                                int v15_7 = v7_11.o(v5_22);
                                                                if (v15_7 == 0) {
                                                                    v18_1 = 0;
                                                                } else {
                                                                    v18_1 = v15_7.N(com.yunke.rpa.api.By.a.q("TextView").w("未选中"));
                                                                }
                                                                if (v18_1 == 0) {
                                                                    int v14 = 1000;
                                                                    v4_16 = v1_35;
                                                                    if (v8_7.element > 0) {
                                                                        Object v1_48 = com.yunke.helper.script.Script.a.n();
                                                                        int v3_50 = new StringBuilder();
                                                                        v3_50.append(v16);
                                                                        v3_50.append(v5_22);
                                                                        com.yunke.util.j.a(v1_48, v3_50.toString());
                                                                        v5_22++;
                                                                    } else {
                                                                        Object v1_51 = com.yunke.rpa.api.By.a.q("TextView").r0("下一步");
                                                                        v6.a = 0;
                                                                        v6.b = 0;
                                                                        v6.c = 0;
                                                                        v6.h = 17;
                                                                        v1_1 = v1_51.l0(5000, v6);
                                                                        if (v1_1 != v2_2) {
                                                                            int v3_58 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                            if (v3_58 != 0) {
                                                                                v6.h = 18;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_58, 0, 0, v6, 2, 0) != v2_2) {
                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册选择成功");
                                                                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                                return new com.yunke.helper.newScript.core.StepResult$Failed("未找到下一步按钮");
                                                                            }
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                    v6.a = v12_3;
                                                                    v6.b = v8_7;
                                                                    v6.c = v7_11;
                                                                    v6.d = v1_35;
                                                                    v6.e = v5_22;
                                                                    v6.h = 15;
                                                                    com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e v21_1 = v6;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v18_1, 0, 0, v21_1, 2, 0) != v2_2) {
                                                                        v3_30 = v5_22;
                                                                        v6 = v21_1;
                                                                        v5_20 = v1_35;
                                                                        v6.a = v12_3;
                                                                        v6.b = v8_7;
                                                                        v6.c = v7_11;
                                                                        v6.d = v5_20;
                                                                        v6.e = v3_30;
                                                                        v6.h = 16;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                            v8_7.element = (v8_7.element - 1);
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册选择item");
                                                                            v4_16 = v5_20;
                                                                            v5_22 = v3_30;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                                Object v1_36 = v18_0.u0();
                                                                if ((v1_36 == null) || (!v1_36.y())) {
                                                                    v14 = 0;
                                                                    v6.a = v12_3;
                                                                    v6.b = v8_7;
                                                                    v6.c = v7_11;
                                                                    v6.d = v4_16;
                                                                    v6.e = v5_22;
                                                                    v6.h = 13;
                                                                    com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e v21_0 = v6;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v18_0, 0, 0, v21_0, 2, 0) != v2_2) {
                                                                        v6 = v21_0;
                                                                        v6.a = v12_3;
                                                                        v6.b = v8_7;
                                                                        v6.c = v7_11;
                                                                        v6.d = v4_16;
                                                                        v6.e = v5_22;
                                                                        v6.h = 14;
                                                                        v1_35 = v4_16;
                                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                            v8_7.element = (v8_7.element - 1);
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册选择item");
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    com.yunke.rpa.uni.UiObject.u(v1_36, 0, 0, 2, 0);
                                                                }
                                                            }
                                                        } else {
                                                            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                                                        }
                                                    }
                                                }
                                            }
                                            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到相册列表");
                                        } else {
                                        }
                                    } else {
                                        Object v1_14;
                                        com.yunke.helper.newScript.core.StepResult$Failed v4_6 = v1_12.u0();
                                        if (v4_6 == null) {
                                            v6.a = v3_7;
                                            v6.b = v12_0;
                                            v6.h = 7;
                                            v1_14 = v3_7;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_12, 0, 0, v6, 2, 0) == v2_2) {
                                            }
                                        } else {
                                            v6.a = v3_7;
                                            v6.b = v12_0;
                                            v6.h = 6;
                                            v1_14 = v3_7;
                                            if (com.yunke.rpa.uni.UiObject.B(v4_6, 0, 0, v6, 2, 0) == v2_2) {
                                            }
                                        }
                                        v5_1 = v1_14;
                                        v3_1 = v12_0;
                                        v6.a = v5_1;
                                        v6.b = v3_1;
                                        v6.h = 8;
                                        if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                            v6.a = v5_1;
                                            v6.b = v3_1;
                                            v6.h = 9;
                                            if (v5_1.y0(v6) != v2_2) {
                                                v6.a = v5_1;
                                                v6.b = v3_1;
                                                v6.h = 10;
                                                if (kotlinx.coroutines.DelayKt.delay(v14_0, v6) != v2_2) {
                                                    v6.a = v5_1;
                                                    v6.b = v3_1;
                                                    v6.h = 11;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                        v12_0 = v3_1;
                                                        v1_13 = v5_1;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                            }
                        } else {
                            v6.a = v3_7;
                            v6.b = v12_0;
                            v6.h = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v6, 2, 0) != v2_2) {
                                v5_7 = v3_7;
                                v3_9 = v12_0;
                                v6.a = v5_7;
                                v6.b = v3_9;
                                v6.h = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v14_0, v6) != v2_2) {
                                    v12_0 = v3_9;
                                    v3_7 = v5_7;
                                } else {
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                int v3_14 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                com.yunke.rpa.uni.UiObject v5_12 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v3_14;
                v12_1 = v5_12;
                break;
            case 2:
                int v3_12 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                com.yunke.rpa.uni.UiObject v5_10 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = v3_12;
                v3_7 = v5_10;
                v16 = "抖音---------相册选择";
                v14_0 = 1000;
                break;
            case 3:
                v3_9 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v5_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                v14_0 = 1000;
                break;
            case 4:
                v3_9 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v5_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                v14_0 = 1000;
                break;
            case 5:
                int v3_6 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                com.yunke.rpa.uni.UiObject v5_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12_0 = v3_6;
                v3_7 = v5_5;
                v16 = "抖音---------相册选择";
                v14_0 = 1000;
                break;
            case 6:
            case 7:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                v14_0 = 1000;
                break;
            case 8:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                v14_0 = 1000;
                break;
            case 9:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                v14_0 = 1000;
                break;
            case 10:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                break;
            case 11:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v5_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                break;
            case 12:
                v3_34 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v5_21 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                break;
            case 13:
                int v3_60 = v6.e;
                com.yunke.rpa.uni.UiObject v5_25 = v6.d;
                v7_11 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v8_7 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v12_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_16 = v5_25;
                v16 = "抖音---------相册选择";
                v5_22 = v3_60;
                v14 = 0;
                break;
            case 14:
                int v3_52 = v6.e;
                com.yunke.rpa.uni.UiObject v5_23 = v6.d;
                v7_11 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v8_7 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v12_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_35 = v5_23;
                v16 = "抖音---------相册选择";
                v5_22 = v3_52;
                break;
            case 15:
                v3_30 = v6.e;
                v5_20 = v6.d;
                v7_11 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v8_7 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v12_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                break;
            case 16:
                v3_30 = v6.e;
                v5_20 = v6.d;
                v7_11 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v8_7 = ((kotlin.jvm.internal.Ref$IntRef) v6.b);
                v12_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v16 = "抖音---------相册选择";
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册选择成功");
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object r0(kotlin.coroutines.Continuation p14)
    {
        String v0_6;
        if (!(p14 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$u)) {
            v0_6 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$u(this, p14);
        } else {
            v0_6 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$u) p14);
            com.yunke.rpa.api.By v1_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$u) p14).c;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$u) p14).c = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Failed v14_17;
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$u v4_1 = v0_6;
        com.yunke.helper.newScript.core.StepResult$Failed v14_7 = v4_1.a;
        String v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.api.By v1_3 = v4_1.c;
        int v7_1 = 0;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(v14_7);
            com.yunke.helper.newScript.core.StepResult$Failed v14_16 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("相册").w0(1);
            v4_1.c = 1;
            v14_7 = v14_16.l0(5000, v4_1);
            if (v14_7 != v0_4) {
                com.yunke.rpa.api.By v1_9 = ((com.yunke.rpa.uni.UiObject) v14_7);
                if (v1_9 == null) {
                    v14_17 = 0;
                    if (v14_17 != null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册点击");
                        v4_1.c = 5;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v4_1) == v0_4) {
                            return v0_4;
                        }
                    } else {
                        com.yunke.helper.newScript.core.StepResult$Failed v14_22 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").v("拍摄，按钮").w0(1);
                        v4_1.c = 3;
                        v14_7 = v14_22.l0(1000, v4_1);
                        if (v14_7 != v0_4) {
                            com.yunke.helper.newScript.core.StepResult$Failed v14_23 = ((com.yunke.rpa.uni.UiObject) v14_7);
                            if (v14_23 == null) {
                                if (v7_1 != 0) {
                                } else {
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到相册按钮");
                                }
                            } else {
                                int v2_4 = (v14_23.l().right + ((v14_23.l().right - v14_23.l().left) / 2));
                                int v3_8 = (v14_23.l().top + ((v14_23.l().bottom - v14_23.l().top) / 2));
                                v4_1.c = 4;
                                com.yunke.helper.newScript.wechat.SyncTiktokSendScript$u v6_0 = v4_1;
                                v4_1 = v6_0;
                                if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v2_4, v3_8, 0, 0, v6_0, 8, 0) != v0_4) {
                                    v7_1 = kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    }
                } else {
                    v4_1.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4_1, 2, 0) != v0_4) {
                        v14_17 = kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.ResultKt.throwOnFailure(v14_7);
            } else {
                if (v1_3 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_7);
                } else {
                    if (v1_3 == 3) {
                        kotlin.ResultKt.throwOnFailure(v14_7);
                    } else {
                        if (v1_3 == 4) {
                            kotlin.ResultKt.throwOnFailure(v14_7);
                        } else {
                            if (v1_3 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_7);
                            }
                        }
                    }
                }
            }
        }
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入选择页...");
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object s0(kotlin.coroutines.Continuation p10)
    {
        String v0_3;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$v)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$v(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$v) p10);
            com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$v) p10).d;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$v) p10).d = (v1_7 - -2147483648);
            }
        }
        String v0_4;
        String v8;
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$v v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v10_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.rpa.uni.UiObject v1_3 = com.yunke.rpa.api.By.a.R0("下一步");
            v4.a = this;
            v4.d = 1;
            v10_1 = com.yunke.rpa.uni.BySelector.m0(v1_3, 0, v4, 1, 0);
            if (v10_1 != v0_1) {
                v8 = this;
                com.yunke.rpa.uni.UiObject v1_8 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v1_8 != null) {
                    v4.a = v8;
                    v4.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_1) {
                        v0_4 = v8;
                        v8 = v0_4;
                    } else {
                        return v0_1;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                v8 = v1_5;
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if (!v8.m0()) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
        }
    }

    private final Object t0(kotlin.coroutines.Continuation p10)
    {
        String v0_5;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$w)) {
            v0_5 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$w(this, p10);
        } else {
            v0_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$w) p10);
            Object v1_6 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$w) p10).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$w) p10).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$w v4 = v0_5;
        Object v1_3;
        com.yunke.helper.newScript.core.StepResult$Failed v10_23;
        com.yunke.helper.newScript.core.StepResult$Failed v10_12 = v4.b;
        String v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v10_12);
                if (!this.m0()) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------相册选择完成");
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入预览页...");
                    v4.a = this;
                    v4.d = 1;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_3) {
                        v1_3 = this;
                        if (!v1_3.m0()) {
                            com.yunke.helper.newScript.core.StepResult$Failed v10_22 = com.yunke.rpa.api.By.a.R0("下一步");
                            v4.a = v1_3;
                            v4.d = 2;
                            v10_12 = v10_22.l0(60000, v4);
                            if (v10_12 != v0_3) {
                                v10_23 = ((com.yunke.rpa.uni.UiObject) v10_12);
                                if (v10_23 != null) {
                                    Object v1_9 = v10_23;
                                    v4.a = 0;
                                    v4.d = 5;
                                    if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 2, 0) != v0_3) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入发布页...");
                                        v4.d = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_3) {
                                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    v4.a = 0;
                                    v4.d = 3;
                                    if (v1_3.A0(v4) != v0_3) {
                                        com.yunke.helper.newScript.core.StepResult$Failed v10_27 = com.yunke.rpa.api.By.a.R0("下一步");
                                        v4.d = 4;
                                        v10_12 = v10_27.l0(5000, v4);
                                        if (v10_12 != v0_3) {
                                            v10_23 = ((com.yunke.rpa.uni.UiObject) v10_12);
                                            if (v10_23 != null) {
                                            } else {
                                                return new com.yunke.helper.newScript.core.StepResult$Failed("未找到下一步按钮");
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                        }
                    } else {
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                }
            case 1:
                v1_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 2:
                v1_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v10_12);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v10_12);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_3;
    }

    private final Object u0(kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v0_2;
        if (!(p7 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$x)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$x(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$x) p7);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$x) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$x) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v2_5;
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v0_3;
        boolean v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            boolean v7_5 = com.yunke.rpa.api.By.a.x0("com.ss.android.ugc.aweme").m("ImageView").v("拍摄，按钮");
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = v7_5.l0(2000, v0_2);
            if (v7_1 != v1_1) {
                v2_5 = this;
                boolean v7_6 = ((com.yunke.rpa.uni.UiObject) v7_1);
                if (v7_6) {
                    boolean v7_7 = v7_6.u0();
                    if (v7_7) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v7_7, 0, 0, 2, 0));
                    }
                }
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "抖音---------点击拍摄");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入发布页...");
                v0_2.a = v2_5;
                v0_2.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(2500, v0_2) != v1_1) {
                    v0_3 = v2_5;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        if (!v0_3.m0()) {
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
        }
    }

    private final com.yunke.rpa.uni.UiObject v0(String p8)
    {
        try {
            com.yunke.rpa.api.By v3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v4_0 = v3.q("Button").n0(p8).P(50);
        } catch (Exception) {
            return 0;
        }
        if (v4_0 != null) {
            return v4_0;
        } else {
            int v1_3 = v3.q("Button").v(p8).P(50);
            if (v1_3 == 0) {
                v1_3 = v3.q("TextView").n0(p8).P(50);
                if (v1_3 == 0) {
                    int v0_3 = v3.q("TextView").v(p8).P(50);
                    if (v0_3 != 0) {
                        return v0_3;
                    } else {
                        com.yunke.rpa.uni.UiObject v8_2 = v3.q("ImageView").v(p8).P(50);
                        if ((v8_2 == null) || ((v8_2.l().left <= 100) || (v8_2.l().top <= 100))) {
                            return 0;
                        } else {
                            return v8_2;
                        }
                    }
                }
            }
            return v1_3;
        }
    }

    private final Object w0(kotlin.coroutines.Continuation p5)
    {
        void v0_4;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$y)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$y(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$y) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$y) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$y) p5).d = (v1_2 - -2147483648);
            }
        }
        void v0_2;
        com.yunke.helper.newScript.core.StepResult$Success v5_1 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_4.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_4.a = this;
            v0_4.d = 1;
            if (this.x0(v0_4) != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        if (!v0_2.m0()) {
            v0_2.M0();
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
        }
    }

    private final Object x0(kotlin.coroutines.Continuation p21)
    {
        com.yunke.repository.model.TiktokSendActionModel v1_1;
        if (!(p21 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$z)) {
            v1_1 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$z(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$z) p21);
            com.yunke.helper.newScript.wechat.SyncTiktokSendScript v2_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$z) p21).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$z) p21).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$z v6 = v1_1;
        com.yunke.repository.model.TiktokSendActionModel v3_2;
        Object v14_1;
        Object v0_2 = v6.b;
        com.yunke.repository.model.TiktokSendActionModel v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
                v14_1 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                Object v0_32 = com.yunke.rpa.api.By.a.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme").m("TextView");
                v6.a = v14_1;
                v6.d = 1;
                v0_2 = v0_32.l0(200, v6);
                if (v0_2 != v1_2) {
                    com.yunke.repository.model.TiktokSendActionModel v3_15 = ((com.yunke.rpa.uni.UiObject) v0_2);
                    if (v3_15 != null) {
                        v6.a = v14_1;
                        v6.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v3_15, 0, 0, v6, 2, 0) == v1_2) {
                        }
                    }
                    v3_2 = v14_1;
                    v6.a = v3_2;
                    v6.d = 3;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                        Object v0_1 = com.yunke.rpa.api.By.a.q("TextView").r0("抖音号：");
                        v6.a = v3_2;
                        v6.d = 4;
                        v0_2 = v0_1.l0(200, v6);
                        if (v0_2 != v1_2) {
                            Object v14_0;
                            Object v0_3 = ((com.yunke.rpa.uni.UiObject) v0_2);
                            Object v4_1 = "";
                            if (v0_3 == null) {
                                v14_0 = "";
                            } else {
                                Object v0_4 = v0_3.getText();
                                if (v0_4 == null) {
                                } else {
                                    Object v0_5 = v0_4.toString();
                                    if (v0_5 == null) {
                                    } else {
                                        Object v0_7 = kotlin.text.StringsKt.trim(v0_5).toString();
                                        if (v0_7 != null) {
                                            v14_0 = v0_7;
                                        }
                                    }
                                }
                            }
                            Object v0_11 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v14_0, new String[] {"："}), 0, 0, 6, 0)));
                            if (v0_11 != null) {
                                Object v0_12 = v0_11.toString();
                                if (v0_12 != null) {
                                    v4_1 = v0_12;
                                }
                            }
                            v3_2.setId(v4_1);
                            Object v0_15 = com.yunke.rpa.api.By.a.q("ImageView").v("切换账号");
                            v6.a = v3_2;
                            v6.d = 5;
                            v0_2 = v0_15.l0(500, v6);
                            if (v0_2 != v1_2) {
                                Object v0_18;
                                Object v0_16 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                Object v4_6 = 0;
                                if (v0_16 == null) {
                                    v0_18 = 0;
                                } else {
                                    Object v0_17 = v0_16.u0();
                                    if (v0_17 == null) {
                                    } else {
                                        v0_18 = v0_17.N(com.yunke.rpa.api.By.a.q("TextView"));
                                    }
                                }
                                if (v0_18 != null) {
                                    v4_6 = v0_18.getText();
                                }
                                v3_2.setName(String.valueOf(v4_6));
                                Object v0_21 = com.yunke.helper.script.Script.a.n();
                                Object v4_7 = v3_2.getId();
                                String v5_2 = v3_2.getName();
                                StringBuilder v7_1 = new StringBuilder();
                                v7_1.append("抖音---------id");
                                v7_1.append(v4_7);
                                v7_1.append("-----name");
                                v7_1.append(v5_2);
                                com.yunke.util.j.a(v0_21, v7_1.toString());
                                v6.a = v3_2;
                                v6.d = 6;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v1_2) {
                                    return v3_2;
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                com.yunke.repository.model.TiktokSendActionModel v3_7 = ((com.yunke.repository.model.TiktokSendActionModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_1 = v3_7;
                break;
            case 2:
                v3_2 = ((com.yunke.repository.model.TiktokSendActionModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                v3_2 = ((com.yunke.repository.model.TiktokSendActionModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 4:
                v3_2 = ((com.yunke.repository.model.TiktokSendActionModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 5:
                v3_2 = ((com.yunke.repository.model.TiktokSendActionModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 6:
                com.yunke.repository.model.TiktokSendActionModel v1_5 = ((com.yunke.repository.model.TiktokSendActionModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                return v1_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    private final Object y0(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript v2_0;
        int v1_1;
        if (!(p19 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a0)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a0(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a0) p19);
            com.yunke.helper.newScript.wechat.SyncTiktokSendScript v2_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a0) p19).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$a0) p19).e = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v4_2;
        Object v12_1;
        Object v4_1;
        int v0_8;
        int v0_7 = v1_1.c;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v4_0 = v1_1.e;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_7);
            v0_8 = 0;
            v4_1 = v2_0;
            if (v0_8 < 5) {
                int v13_2 = com.yunke.common.b.b();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_2, "getSaveDownFile()");
                Object v12_8 = com.yunke.rpa.api.By.a.R0(v13_2).m("TextView").w0(1);
                v1_1.a = v4_1;
                v1_1.b = v0_8;
                v1_1.e = 1;
                Object v12_9 = v12_8.l0(500, v1_1);
                if (v12_9 != v3_0) {
                    v4_2 = v0_8;
                    v0_7 = v12_9;
                    v12_1 = v4_1;
                    int v15_1 = v1_1;
                    int v0_9 = ((com.yunke.rpa.uni.UiObject) v0_7);
                    if (v0_9 != 0) {
                        v15_1.a = 0;
                        v15_1.e = 5;
                        if (com.yunke.rpa.uni.UiObject.B(v0_9, 0, 0, v15_1, 2, 0) == v3_0) {
                            return v3_0;
                        }
                    } else {
                        v15_1.a = v12_1;
                        v15_1.b = v4_2;
                        v15_1.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(500, v15_1) != v3_0) {
                            v1_1 = v15_1;
                            v1_1.a = v12_1;
                            v1_1.b = v4_2;
                            v1_1.e = 3;
                            if (v12_1.I0(v1_1) != v3_0) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动一次");
                                v1_1.a = v12_1;
                                v1_1.b = v4_2;
                                v1_1.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) == v3_0) {
                                    return v3_0;
                                } else {
                                    v0_8 = (v4_2 + 1);
                                    v4_1 = v12_1;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v1_1.b;
                v12_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
            } else {
                if (v4_0 == 2) {
                    v4_2 = v1_1.b;
                    v12_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_7);
                } else {
                    if (v4_0 == 3) {
                        v4_2 = v1_1.b;
                        v12_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_7);
                    } else {
                        if (v4_0 == 4) {
                            v4_2 = v1_1.b;
                            v12_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_7);
                        } else {
                            if (v4_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_7);
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object z0(kotlin.coroutines.Continuation p4)
    {
        if (this.e.length() != 0) {
            com.yunke.helper.newScript.core.StepResult$Success v4_1 = com.blankj.utilcode.util.n0.w(this.e, "remark");
            String v0_1 = "";
            if (v4_1 == null) {
                v4_1 = "";
            }
            this.l = v4_1;
            com.yunke.helper.newScript.core.StepResult$Success v4_2 = this.g;
            if ((v4_2 != null) && (!android.text.TextUtils.isEmpty(v4_2))) {
                this.l = this.g;
            }
            com.yunke.helper.newScript.core.StepResult$Success v4_7 = com.blankj.utilcode.util.n0.w(this.e, "topic");
            if (v4_7 == null) {
                v4_7 = "";
            }
            this.m = v4_7;
            com.yunke.helper.newScript.core.StepResult$Success v4_9 = com.blankj.utilcode.util.n0.w(this.e, "taskKey");
            if (v4_9 == null) {
                v4_9 = "";
            }
            this.n = v4_9;
            this.s = v4_9;
            com.yunke.helper.newScript.core.StepResult$Success v4_11 = com.blankj.utilcode.util.n0.w(this.e, "type");
            if (v4_11 == null) {
                v4_11 = "";
            }
            this.o = v4_11;
            com.yunke.helper.newScript.core.StepResult$Success v4_14 = com.blankj.utilcode.util.n0.w(this.e, "condition");
            if (v4_14 == null) {
                v4_14 = "";
            }
            StringBuilder v1_5 = com.blankj.utilcode.util.n0.w(v4_14, "location");
            if (v1_5 == null) {
                v1_5 = "";
            }
            this.p = v1_5;
            com.yunke.helper.newScript.core.StepResult$Success v4_15 = com.blankj.utilcode.util.n0.w(v4_14, "cover");
            if (v4_15 != null) {
                v0_1 = v4_15;
            }
            this.q = v0_1;
            com.yunke.helper.newScript.core.StepResult$Success v4_16 = this.f;
            if (v4_16 <= 1) {
                v4_16 = 1;
            }
            this.r = v4_16;
            String v0_3 = this.n;
            StringBuilder v1_8 = new StringBuilder();
            v1_8.append("任务配置解析完成: taskKey=");
            v1_8.append(v0_3);
            v1_8.append(", size=");
            v1_8.append(v4_16);
            this.x(v1_8.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            return new com.yunke.helper.newScript.core.StepResult$Failed("任务配置为空");
        }
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        void v0_4;
        if (!(p5 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e0)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e0(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e0) p5);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e0) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$e0) p5).d = (v1_2 - -2147483648);
            }
        }
        void v0_2;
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
                v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        v0_2.H0();
        return kotlin.Unit.INSTANCE;
    }

    public final Object K0(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.newScript.wechat.SyncTiktokSendScript$h0)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$h0(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$h0) p12);
            com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$h0) p12).c;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokSendScript$h0) p12).c = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokSendScript$h0 v4 = v0_3;
        kotlin.Unit v12_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            kotlin.Unit v12_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("无需添加并发布").w0(1);
            v4.c = 1;
            v12_1 = v12_5.l0(2000, v4);
            if (v12_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v1_5 == null) {
                    kotlin.Unit v12_10 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发布作品").w0(1);
                    v4.c = 3;
                    v12_1 = v12_10.l0(500, v4);
                    if (v12_1 != v0_1) {
                        com.yunke.rpa.uni.UiObject v1_9 = ((com.yunke.rpa.uni.UiObject) v12_1);
                        if (v1_9 == null) {
                            return kotlin.Unit.INSTANCE;
                        } else {
                            v4.c = 4;
                            if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 2, 0) == v0_1) {
                                return v0_1;
                            }
                        }
                    }
                } else {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 2, 0) != v0_1) {
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    protected Object M(com.yunke.helper.newScript.core.ScriptStep p3, com.yunke.helper.newScript.core.PageNode p4, String p5, String p6, kotlin.coroutines.Continuation p7)
    {
        int v4_1;
        String v3_1 = p3.d();
        if (p4 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = p4.getName();
        }
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("AI Agent占位方法待实现: step=");
        v0_1.append(v3_1);
        v0_1.append(", target=");
        v0_1.append(v4_1);
        v0_1.append(", reason=");
        v0_1.append(p5);
        v0_1.append(", desc=");
        v0_1.append(p6);
        this.x(v0_1.toString());
        return 0;
    }

    protected java.util.List m()
    {
        java.util.List v1_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化数据", new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$l(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("检查应用安装", new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$m(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动抖音并导航到主页", new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$n(this, 0), 0, 0, 0, "当前步骤需要启动抖音并确保回到抖音首页。如果页面异常、弹窗遮挡或未成功回到首页，请给出是否成功、是否需要重试或恢复到首页的判断。", 12, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_4 = com.yunke.helper.newScript.nodes.TiktokNodes.a;
        com.yunke.helper.newScript.core.ScriptStep$Action v13_4 = new com.yunke.helper.newScript.core.ScriptStep$Action("获取登录信息", v2_4.e(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$o(this, 0), 0, 0, 0, "当前步骤需要在抖音首页或个人主页区域识别并读取当前登录账号信息。如果页面已在正确位置但控件识别失败，请辅助判断是否已成功进入目标页面。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v14_5 = new com.yunke.helper.newScript.core.ScriptStep$Action("进入发布页", v2_4.j(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$p(this, 0), 0, 0, 0, "当前步骤需要从抖音首页进入内容发布页。如果拍摄按钮、发布入口或页面状态异常，请判断是否已经进入发布页，或应该如何恢复后继续。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v15_4 = new com.yunke.helper.newScript.core.ScriptStep$Action("选择视频类型", v2_4.j(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$q(this, 0), 0, 0, 0, "当前步骤需要在发布页选择视频类型。如果页面上控件文案变化、入口被遮挡或布局变化，请判断是否已成功选择视频模式。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v16_5 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入相册选择页", new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$r(this, 0), 0, 0, 0, "当前步骤需要在发布流程中进入相册选择页面。如果相册入口文案变化、按钮找不到或页面弹窗干扰，请判断当前是否已进入相册页。", 12, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v17_6 = new com.yunke.helper.newScript.core.ScriptStep$Logic("选择照片或视频", new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$s(this, 0), 0, 0, 0, "当前步骤需要在相册页面选择素材并进入下一步。如果列表识别失败、选中状态异常或下一步按钮不可见，请判断页面状态并给出是否成功的建议。", 12, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v18_0 = new com.yunke.helper.newScript.core.ScriptStep$Action("进入预览页", v2_4.i(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$t(this, 0), 0, 0, 0, "当前步骤需要从素材选择后进入预览页。如果抖音导入中、按钮迟迟不出现或页面停留异常，请判断是否已经进入预览页。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v19_1 = new com.yunke.helper.newScript.core.ScriptStep$Action("进入编辑发布页", v2_4.c(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$f(this, 0), 0, 0, 0, "当前步骤需要从预览页继续进入编辑发布页。如果下一步按钮识别失败或页面结构变化，请判断是否已经成功进入编辑发布页。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v20_2 = new com.yunke.helper.newScript.core.ScriptStep$Action("添加编辑内容", v2_4.c(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$g(this, 0), 0, 0, 0, "当前步骤需要在编辑发布页填写文案内容。如果输入框找不到、页面焦点异常或布局变化，请判断当前是否仍在可编辑发布页面。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v21_4 = new com.yunke.helper.newScript.core.ScriptStep$Action("添加位置", v2_4.c(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$h(this, 0), 0, 0, 0, "当前步骤需要在编辑发布页添加位置。如果位置入口、位置列表或选择结果识别失败，请判断是否已经成功完成位置选择。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v22_4 = new com.yunke.helper.newScript.core.ScriptStep$Action("选择封面", v2_4.c(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$i(this, 0), 0, 0, 0, "当前步骤需要在编辑发布页完成封面选择。如果选封面入口、相册入口、保存封面按钮或弹窗干扰导致失败，请判断页面状态并给出处理建议。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v23_4 = new com.yunke.helper.newScript.core.ScriptStep$Action("发布作品", v2_4.c(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$j(this, 0), 0, 0, 0, "当前步骤需要在编辑发布页点击发布并判断是否发布成功。如果发布按钮文案变化、页面提示不同或已经进入发布完成状态，请判断是否应视为成功。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v24_4 = new com.yunke.helper.newScript.core.ScriptStep$Action("返回首页", v2_4.e(), new com.yunke.helper.newScript.wechat.SyncTiktokSendScript$k(this, 0), 0, 0, 0, "当前步骤需要在发布结束后返回抖音首页。如果页面层级异常、返回路径变化或存在弹窗遮挡，请判断当前是否已成功回到首页。", 24, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_3 = new com.yunke.helper.newScript.core.ScriptStep[15];
        v2_3[0] = v1_1;
        v2_3[1] = v11_1;
        v2_3[2] = v12_2;
        v2_3[3] = v13_4;
        v2_3[4] = v14_5;
        v2_3[5] = v15_4;
        v2_3[6] = v16_5;
        v2_3[7] = v17_6;
        v2_3[8] = v18_0;
        v2_3[9] = v19_1;
        v2_3[10] = v20_2;
        v2_3[11] = v21_4;
        v2_3[12] = v22_4;
        v2_3[13] = v23_4;
        v2_3[14] = v24_4;
        return kotlin.collections.CollectionsKt.listOf(v2_3);
    }

    protected com.yunke.helper.newScript.core.PageNode s(com.yunke.helper.newScript.core.ScriptStep p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "step");
        boolean v0_4 = p4.d();
        String v1_2 = v0_4.hashCode();
        if (v1_2 == -1720573343) {
            if (v0_4.equals("选择照片或视频")) {
                return com.yunke.helper.newScript.nodes.TiktokNodes.a.a();
            }
        } else {
            if (v1_2 == -1120501668) {
                if (v0_4.equals("启动抖音并导航到主页")) {
                    return com.yunke.helper.newScript.nodes.TiktokNodes.a.e();
                }
            } else {
                if ((v1_2 == 1957230519) && (v0_4.equals("进入相册选择页"))) {
                    return com.yunke.helper.newScript.nodes.TiktokNodes.a.a();
                }
            }
        }
        return super.s(p4);
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.TiktokNodes.a;
        int v1_3 = v0_0.e();
        com.yunke.helper.newScript.core.PageNode v2 = v0_0.j();
        com.yunke.helper.newScript.core.PageNode v3 = v0_0.a();
        com.yunke.helper.newScript.core.PageNode v4 = v0_0.i();
        java.util.List v0_1 = v0_0.c();
        com.yunke.helper.newScript.core.PageNode[] v5_1 = new com.yunke.helper.newScript.core.PageNode[5];
        v5_1[0] = v1_3;
        v5_1[1] = v2;
        v5_1[2] = v3;
        v5_1[3] = v4;
        v5_1[4] = v0_1;
        return kotlin.collections.CollectionsKt.listOf(v5_1);
    }

    protected String v()
    {
        return this.k;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p6, kotlin.coroutines.Continuation p7)
    {
        this.M0();
        java.util.List v7_0 = (p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Success);
        if (v7_0 == null) {
            if ((p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Failed)) {
                this.G0(this.n, 0);
            }
        } else {
            this.G0(this.n, 1);
            this.D0(this.e, this.h, this.j);
            com.yunke.helper.task.TaskId.clearNewTask(this.n);
        }
        java.util.List v7_1;
        kotlin.Unit v6_4 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v6_4.setType("171");
        v6_4.setCount(1);
        int v1_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v1_3.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDyPlatform());
        v1_3.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!this.m0()) {
            if (v7_0 == null) {
                v7_1 = 3;
            } else {
                v7_1 = 1;
            }
        } else {
            v7_1 = 2;
        }
        v1_3.setStatus(v7_1);
        java.util.List v7_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v7_3.setType(1);
        StringBuilder v0_2 = com.blankj.utilcode.util.n0.w(this.e, "remark");
        String v2_5 = "";
        if (v0_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "JsonUtils.getString(taskConfig, \"remark\") ?: \"\"");
        } else {
            v0_2 = "";
        }
        String v3_1 = this.g;
        if ((v3_1 != null) && (!android.text.TextUtils.isEmpty(v3_1))) {
            v0_2 = this.g;
        }
        String v3_4 = com.blankj.utilcode.util.n0.w(this.e, "topic");
        if (v3_4 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "JsonUtils.getString(taskConfig, \"topic\") ?: \"\"");
        } else {
            v3_4 = "";
        }
        if ((!android.text.TextUtils.isEmpty(v3_4)) && (!kotlin.jvm.internal.Intrinsics.areEqual("null", v3_4))) {
            if (v0_2 != null) {
                v2_5 = v0_2;
            }
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append(v2_5);
            v0_4.append(v3_4);
            v2_5 = v0_4.toString();
        } else {
            if (v0_2 != null) {
                v2_5 = v0_2;
            }
        }
        v7_3.setContent(v2_5);
        v1_3.setContents(kotlin.collections.CollectionsKt.listOf(v7_3));
        v6_4.setInfo(v1_3);
        com.yunke.helper.task.TaskId.putStatsCountModel(v6_4);
        return kotlin.Unit.INSTANCE;
    }
}
