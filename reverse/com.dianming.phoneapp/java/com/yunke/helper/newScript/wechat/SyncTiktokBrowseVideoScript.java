package com.yunke.helper.newScript.wechat;
public final class SyncTiktokBrowseVideoScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int i;
    private final String e;
    private final int f;
    private final long g;
    private final String h;

    static SyncTiktokBrowseVideoScript()
    {
        return;
    }

    public SyncTiktokBrowseVideoScript(String p2, int p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyword");
        this.e = p2;
        this.f = p3;
        this.g = p4;
        this.h = "抖音视频浏览";
        return;
    }

    public synthetic SyncTiktokBrowseVideoScript(String p1, int p2, long p3, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 3;
        }
        if ((p5 & 4) != 0) {
            p3 = 10000;
        }
        this(p1, p2, p3);
        return;
    }

    public static final synthetic Object O(com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.U(p1);
    }

    public static final synthetic Object P(com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.V(p1);
    }

    public static final synthetic Object Q(com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.W(p1);
    }

    public static final synthetic Object R(com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.X(p1);
    }

    public static final synthetic Object S(com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y(p1);
    }

    public static final synthetic Object T(com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a0(p1);
    }

    private final Object U(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$a)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$a(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$a) p13);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$a) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$a) p13).f = (v1_2 - -2147483648);
            }
        }
        int v2_2;
        int v6_1;
        int v5_0;
        int v5_1;
        Object v13_2;
        int v2_1;
        Object v13_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.f;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v13_2 = this.f;
            if (1 > v13_2) {
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            } else {
                v5_0 = this;
                v2_1 = 1;
                int v6_4 = com.yunke.helper.script.Script.a.n();
                long v7_0 = v5_0.f;
                long v8 = v5_0.g;
                StringBuilder v10_1 = new StringBuilder();
                v10_1.append("正在浏览第 ");
                v10_1.append(v2_1);
                v10_1.append("/");
                v10_1.append(v7_0);
                v10_1.append(" 个视频，停留 ");
                v10_1.append(v8);
                v10_1.append("ms");
                com.yunke.util.j.a(v6_4, v10_1.toString());
                int v6_5 = v5_0.g;
                v0_2.a = v5_0;
                v0_2.b = v2_1;
                v0_2.c = v13_2;
                v0_2.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(v6_5, v0_2) != v1_1) {
                    v6_1 = v5_0;
                    v5_1 = v2_1;
                    v2_2 = v13_2;
                    if (v5_1 < v6_1.f) {
                        v6_1 = v6_1.Z();
                        v0_2.a = v6_1;
                        v0_2.b = v5_1;
                        v0_2.c = v2_2;
                        v0_2.f = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) == v1_1) {
                        }
                    } else {
                        v13_2 = v2_2;
                        if (v5_1 == v13_2) {
                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                        } else {
                            v2_1 = (v5_1 + 1);
                            v5_0 = v6_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = v0_2.c;
                v5_1 = v0_2.b;
                v6_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_2 = v0_2.c;
                    v5_1 = v0_2.b;
                    v6_1 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_1);
                }
            }
        }
        return v1_1;
    }

    private final Object V(kotlin.coroutines.Continuation p4)
    {
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            com.yunke.helper.utils.WindowConsoleLogUtils v0_5 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "mContext");
            com.yunke.helper.newScript.core.StepResult$Success v4_9 = com.yunke.helper.utils.AppUtils.a.i(v0_5);
            com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.script.Script.a.n();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("已装版本：抖音V");
            v1_1.append(v4_9);
            com.yunke.util.j.a(v0_1, v1_1.toString());
            com.yunke.helper.utils.WindowConsoleLogUtils v0_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("已装版本：抖音V");
            v1_4.append(v4_9);
            v0_3.f(v1_4.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装抖音");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装抖音");
        }
    }

    private final Object W(kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.newScript.core.StepResult$Success v7_1 = com.yunke.helper.script.Script.a.n();
        String v0_3 = this.e;
        int v1 = this.f;
        long v2 = this.g;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("抖音视频浏览启动：keyword=");
        v4_1.append(v0_3);
        v4_1.append(", browseCount=");
        v4_1.append(v1);
        v4_1.append(", stayMs=");
        v4_1.append(v2);
        com.yunke.util.j.a(v7_1, v4_1.toString());
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object X(kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.newScript.core.PageNode v0_4;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$j)) {
            v0_4 = new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$j(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$j) p11);
            String v1_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$j) p11).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$j) p11).d = (v1_5 - -2147483648);
            }
        }
        String v1_3;
        com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$j v4 = v0_4;
        com.yunke.helper.newScript.core.StepResult$Success v11_4 = v4.b;
        com.yunke.helper.newScript.core.PageNode v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_4);
            com.yunke.helper.newScript.core.StepResult$Success v11_6 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/et_search_kw");
            v4.a = this;
            v4.d = 1;
            v11_4 = v11_6.l0(2000, v4);
            if (v11_4 != v0_2) {
                v1_3 = this;
                com.yunke.helper.newScript.core.StepResult$Success v11_7 = ((com.yunke.rpa.uni.UiObject) v11_4);
                if (v11_7 != null) {
                    v11_7.K0(v1_3.e, 0);
                    v4.a = 0;
                    v4.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(500, v4) != v0_2) {
                        com.yunke.helper.newScript.core.StepResult$Success v11_14 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("搜索");
                        v4.d = 3;
                        v11_4 = v11_14.l0(2000, v4);
                        if (v11_4 != v0_2) {
                            String v1_11 = ((com.yunke.rpa.uni.UiObject) v11_4);
                            if (v1_11 != null) {
                                v4.d = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v1_11, 0, 0, v4, 2, 0) != v0_2) {
                                    v4.d = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2500, v4) == v0_2) {
                                        return v0_2;
                                    }
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.TiktokNodes.a.k(), "未找到搜索按钮");
                            }
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.TiktokNodes.a.k(), "未找到搜索输入框");
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_4);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v11_4);
                } else {
                    if (v1_1 == 3) {
                        kotlin.ResultKt.throwOnFailure(v11_4);
                    } else {
                        if (v1_1 == 4) {
                            kotlin.ResultKt.throwOnFailure(v11_4);
                        } else {
                            if (v1_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v11_4);
                            }
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object Y(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$k)) {
            v0_2 = new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$k(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$k) p10);
            Object v1_2 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$k) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$k) p10).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v10_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$l v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.helper.newScript.core.StepResult$Success v10_2 = kotlinx.coroutines.Dispatchers.getMain();
            com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$l v2_2 = new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$l(0);
            v0_2.c = 1;
            if (kotlinx.coroutines.BuildersKt.withContext(v10_2, v2_2, v0_2) != v1_1) {
                v0_2.c = 2;
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v0_2) != v1_1) {
                    if (!com.yunke.helper.script.Script.a.h()) {
                        v0_2.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(5000, v0_2) != v1_1) {
                            if (!com.yunke.helper.script.Script.a.h()) {
                                v0_2.c = 4;
                                v10_1 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_2);
                                if (v10_1 == v1_1) {
                                    return v1_1;
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 == 3) {
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v10_1);
                        }
                    }
                }
            }
        }
        if (((Boolean) v10_1).booleanValue()) {
            if (!com.yunke.helper.script.Script.a.h()) {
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

    private final void Z()
    {
        com.yunke.rpa.api.By.a.G0(540, 1800, 540, 400, 500);
        return;
    }

    private final Object a0(kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$m)) {
            v0_3 = new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$m(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$m) p11);
            String v1_5 = ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$m) p11).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$m) p11).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$m v4 = v0_3;
        com.yunke.helper.newScript.core.StepResult$Success v11_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            com.yunke.helper.newScript.core.StepResult$Success v11_4 = com.yunke.rpa.api.By.a.R0("视频").r(1);
            v4.c = 1;
            v11_1 = v11_4.l0(2000, v4);
            if (v11_1 != v0_1) {
                String v1_4 = ((com.yunke.rpa.uni.UiObject) v11_1);
                if (v1_4 != null) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 2, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$NeedRecover(com.yunke.helper.newScript.nodes.TiktokNodes.a.l(), "未找到可点击的视频 tab");
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    protected java.util.List m()
    {
        java.util.List v1_7 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化参数", new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$b(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("检查应用安装", new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$c(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动抖音并导航到主页", new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$d(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_2 = com.yunke.helper.newScript.nodes.TiktokNodes.a;
        com.yunke.helper.newScript.core.ScriptStep$Action v13_4 = new com.yunke.helper.newScript.core.ScriptStep$Action("进入搜索页", v2_2.k(), new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$e(0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v14_5 = new com.yunke.helper.newScript.core.ScriptStep$Action("输入关键词并点击搜索", v2_2.k(), new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$f(this, 0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v15_4 = new com.yunke.helper.newScript.core.ScriptStep$Action("切换到视频 tab", v2_2.l(), new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$g(this, 0), 0, 0, 0, 0, 120, 0);
        com.yunke.helper.newScript.core.ScriptStep$Action v16_5 = new com.yunke.helper.newScript.core.ScriptStep$Action("点击第一个视频进入详情页", v2_2.m(), new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$h(0), 0, 0, 0, 0, 120, 0);
        int v3_11 = this.f;
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append("连续浏览 ");
        v4_2.append(v3_11);
        v4_2.append(" 个视频");
        com.yunke.helper.newScript.core.ScriptStep$Action v17_0 = new com.yunke.helper.newScript.core.ScriptStep$Action(v4_2.toString(), v2_2.m(), new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$i(this, 0), 0, 2, 0, 0, 104, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_1 = new com.yunke.helper.newScript.core.ScriptStep[8];
        v2_1[0] = v1_7;
        v2_1[1] = v11_1;
        v2_1[2] = v12_2;
        v2_1[3] = v13_4;
        v2_1[4] = v14_5;
        v2_1[5] = v15_4;
        v2_1[6] = v16_5;
        v2_1[7] = v17_0;
        return kotlin.collections.CollectionsKt.listOf(v2_1);
    }

    protected java.util.List t()
    {
        java.util.List v0_0 = com.yunke.helper.newScript.nodes.TiktokNodes.a;
        int v1_3 = v0_0.e();
        com.yunke.helper.newScript.core.PageNode v2 = v0_0.k();
        com.yunke.helper.newScript.core.PageNode v3 = v0_0.l();
        java.util.List v0_2 = v0_0.m();
        com.yunke.helper.newScript.core.PageNode[] v4_0 = new com.yunke.helper.newScript.core.PageNode[4];
        v4_0[0] = v1_3;
        v4_0[1] = v2;
        v4_0[2] = v3;
        v4_0[3] = v0_2;
        return kotlin.collections.CollectionsKt.listOf(v4_0);
    }

    protected String v()
    {
        return this.h;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p6, kotlin.coroutines.Continuation p7)
    {
        int v6_2;
        int v6_1 = (p6 instanceof com.yunke.helper.newScript.core.ScriptResult$Success);
        com.yunke.common.net.entity.AppTaskHistoryModel v7_1 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v7_1.setType("tiktok_browse_video");
        v7_1.setCount(1);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v1_1 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v1_1.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDyPlatform());
        v1_1.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.Script.a.h()) {
            if (v6_1 == 0) {
                v6_2 = 3;
            } else {
                v6_2 = 1;
            }
        } else {
            v6_2 = 2;
        }
        v1_1.setStatus(v6_2);
        int v6_4 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v6_4.setType(1);
        String v0_0 = this.e;
        int v2_4 = this.f;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("搜索[");
        v3_1.append(v0_0);
        v3_1.append("] 浏览[");
        v3_1.append(v2_4);
        v3_1.append("]个");
        v6_4.setContent(v3_1.toString());
        v1_1.setContents(kotlin.collections.CollectionsKt.listOf(v6_4));
        v7_1.setInfo(v1_1);
        com.yunke.helper.task.TaskId.putStatsCountModel(v7_1);
        return kotlin.Unit.INSTANCE;
    }
}
