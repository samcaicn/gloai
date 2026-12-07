package com.yunke.helper.script.socialMedia;
public final class XhsSocialMediaSendScript {
    public static final com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript a;
    public static final int b;

    static XhsSocialMediaSendScript()
    {
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript();
        return;
    }

    private XhsSocialMediaSendScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.j(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.n(p1);
    }

    public static final synthetic Object c(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.r(p1, p3);
    }

    public static synthetic Object g(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.common.net.entity.TaskEntity p2, boolean p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.f(p1, p2, p3, p4);
    }

    public static synthetic Object i(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript p0, com.yunke.common.net.entity.TaskEntity p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.h(p1, p2, p3);
    }

    private final Object j(com.yunke.common.net.entity.TaskEntity p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$e)) {
            v0_3 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$e(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$e) p15);
            com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v1_6 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$e) p15).e;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$e) p15).e = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$e v4 = v0_3;
        long v14_2;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v1_3;
        Object v15_1 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v4.a = this;
                v4.b = p14;
                v4.e = 1;
                v15_1 = this.k(v4);
                if (v15_1 != v0_1) {
                    v1_3 = this;
                    Object v15_27 = ((String) v15_1);
                    if (v15_27 == null) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "addEditViewMsg----正常，准备下一步");
                        v4.a = v1_3;
                        v4.b = p14;
                        v4.e = 8;
                        if (v1_3.r(3000, v4) != v0_1) {
                            v4.a = v1_3;
                            v4.b = p14;
                            v4.e = 9;
                            v15_1 = com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.i(v1_3, p14, 0, v4, 2, 0);
                            if (v15_1 != v0_1) {
                                v14_2 = p14;
                                if (((Boolean) v15_1).booleanValue()) {
                                    return "";
                                } else {
                                    v4.a = 0;
                                    v4.b = 0;
                                    v4.e = 10;
                                    v15_1 = v1_3.h(v14_2, 1, v4);
                                    if (v15_1 != v0_1) {
                                        if (!((Boolean) v15_1).booleanValue()) {
                                            return "失败";
                                        } else {
                                            return "";
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        int v10_4 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v11_2 = new StringBuilder();
                        v11_2.append("getHorizontalScrollView未找到---");
                        v11_2.append(v15_27);
                        com.yunke.util.j.a(v10_4, v11_2.toString());
                        v4.a = v1_3;
                        v4.b = p14;
                        v4.e = 2;
                        if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(1000, v4) != v0_1) {
                            v4.a = v1_3;
                            v4.b = p14;
                            v4.e = 3;
                            v15_1 = com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.l(5, "android.widget.Button", "搜索", v4);
                            if (v15_1 != v0_1) {
                                if (!((Boolean) v15_1).booleanValue()) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "搜索---11---111");
                                }
                                v4.a = v1_3;
                                v4.b = p14;
                                v4.e = 4;
                                if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(1000, v4) != v0_1) {
                                    v4.a = v1_3;
                                    v4.b = p14;
                                    v4.e = 5;
                                    v15_1 = com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.k(v4);
                                    if (v15_1 != v0_1) {
                                        Object v15_9 = ((String) v15_1);
                                        if (v15_9 == null) {
                                        } else {
                                            int v3_1 = com.yunke.helper.script.Script.a.n();
                                            int v5_1 = new StringBuilder();
                                            v5_1.append("getHorizontalScrollView未找到22222---");
                                            v5_1.append(v15_9);
                                            com.yunke.util.j.a(v3_1, v5_1.toString());
                                            v4.a = v1_3;
                                            v4.b = p14;
                                            v4.e = 6;
                                            v15_1 = com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.l(3, "android.widget.TextView", "用户", v4);
                                            if (v15_1 != v0_1) {
                                                if (((Boolean) v15_1).booleanValue()) {
                                                } else {
                                                    v4.a = v1_3;
                                                    v4.b = p14;
                                                    v4.e = 7;
                                                    v15_1 = com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.l(3, "android.widget.TextView", "账号", v4);
                                                    if (v15_1 != v0_1) {
                                                        if (((Boolean) v15_1).booleanValue()) {
                                                        } else {
                                                            return "找不到用户";
                                                        }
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
                        }
                    }
                } else {
                }
            case 1:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 3:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 5:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 6:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 7:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 8:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 9:
                v14_2 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object n(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$h)) {
            v0_2 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$h(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$h) p7);
            Object v1_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$h) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$h) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v2_1;
        kotlin.Unit v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_2) != v1_1) {
                v2_1 = this;
                v0_2.a = 0;
                v0_2.d = 2;
                if (v2_1.r(2000, v0_2) != v1_1) {
                    v0_2.d = 3;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.t(v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v0_2.a);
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

    private final Object o(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object q(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.p(p1, p2, p3);
    }

    private final Object r(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$k v0_2;
        if (!(p7 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$k)) {
            v0_2 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$k(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$k) p7);
            Object v1_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$k) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$k) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object t(com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.s(p1, p2, p3);
    }

    public final Object e(kotlin.coroutines.Continuation p7)
    {
        Object v0_3;
        if (!(p7 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$a)) {
            v0_3 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$a(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$a) p7);
            int v1_3 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$a) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$a) p7).c = (v1_3 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_3.c;
        int v3_0 = 1;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (this.r(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if (v7_8 != null) {
            java.util.Iterator v7_9 = v7_8.iterator();
            if (v7_9.hasNext()) {
                Object v0_7 = v7_9.next();
                if (v7_9.hasNext()) {
                    int v1_8 = ((com.yunke.rpa.uni.UiObject) v0_7).l().bottom;
                    do {
                        boolean v2_2 = v7_9.next();
                        int v3_5 = ((com.yunke.rpa.uni.UiObject) v2_2).l().bottom;
                        if (v1_8 < v3_5) {
                            v0_7 = v2_2;
                            v1_8 = v3_5;
                        }
                    } while(v7_9.hasNext());
                    return v0_7;
                } else {
                    return v0_7;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final Object f(com.yunke.repository.db.table.AppInstanceModel p15, com.yunke.common.net.entity.TaskEntity p16, boolean p17, kotlin.coroutines.Continuation p18)
    {
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$b v1_1;
        if (!(p18 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$b)) {
            v1_1 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$b(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$b) p18);
            Object v2_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$b) p18).f;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$b) p18).f = (v2_2 - -2147483648);
            }
        }
        String v15_5;
        String v15_16;
        String v15_14;
        String v7_2;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v3_5;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v3_7;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v3_0;
        String v0_3 = v1_1.d;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                if (!p17) {
                    v15_16 = p16;
                } else {
                    String v0_11 = kotlinx.coroutines.Dispatchers.getMain();
                    com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v3_10 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$c(p15, 0);
                    v1_1.a = this;
                    v15_16 = p16;
                    v1_1.b = p16;
                    v1_1.f = 1;
                    if (kotlinx.coroutines.BuildersKt.withContext(v0_11, v3_10, v1_1) == v2_1) {
                    }
                }
                v3_7 = this;
                String v0_15 = com.yunke.rpa.api.By.a.q("EditText").r(1);
                v1_1.a = v3_7;
                v1_1.b = v15_16;
                v1_1.f = 2;
                v0_3 = v0_15.l0(5000, v1_1);
                if (v0_3 != v2_1) {
                    v3_5 = v15_16;
                    String v15_18 = v3_7;
                    String v0_16 = ((com.yunke.rpa.uni.UiObject) v0_3);
                    if (v0_16 != null) {
                        com.yunke.rpa.uni.UiObject.u(v0_16, 0, 0, 2, 0);
                        v1_1.a = v15_18;
                        v1_1.b = v3_5;
                        v1_1.c = v0_16;
                        v1_1.f = 3;
                        if (v15_18.r(1000, v1_1) != v2_1) {
                            v7_2 = v15_18;
                            v15_14 = v0_16;
                            String v0_18 = v3_5.getWaterArmyConfig().getSubjectContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "taskConfig.waterArmyConfig.subjectContent");
                            v15_14.K0(v0_18, 0);
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始查找");
                            v1_1.a = v7_2;
                            v1_1.b = v3_5;
                            v1_1.c = 0;
                            v1_1.f = 4;
                            v0_3 = v7_2.l(5, "android.widget.Button", "搜索", v1_1);
                            if (v0_3 != v2_1) {
                                v15_5 = v3_5;
                                v3_0 = v7_2;
                                if (((Boolean) v0_3).booleanValue()) {
                                    v1_1.a = v3_0;
                                    v1_1.b = v15_5;
                                    v1_1.f = 5;
                                    if (v3_0.r(1000, v1_1) != v2_1) {
                                        v1_1.a = 0;
                                        v1_1.b = 0;
                                        v1_1.f = 6;
                                        v0_3 = v3_0.j(v15_5, v1_1);
                                        if (v0_3 != v2_1) {
                                            return ((String) v0_3);
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "未找到搜索框";
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到输入框");
                        return "没找到输入框";
                    }
                } else {
                }
            case 1:
                v15_16 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v3_7 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                v15_16 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v3_7 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 3:
                v15_14 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v3_5 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v7_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 4:
                v15_5 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v3_0 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 5:
                v15_5 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v3_0 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_3);
                return ((String) v0_3);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_1;
    }

    public final Object h(com.yunke.common.net.entity.TaskEntity p20, int p21, kotlin.coroutines.Continuation p22)
    {
        String v2_2;
        if (!(p22 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$d)) {
            v2_2 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$d(this, p22);
        } else {
            v2_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$d) p22);
            com.yunke.rpa.uni.UiObject v3_17 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$d) p22).g;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$d) p22).g = (v3_17 - -2147483648);
            }
        }
        int v5_2;
        Boolean v1_9;
        int v16;
        int v4_7;
        com.yunke.rpa.uni.UiObject v3_7;
        int v8_0;
        int v14_0;
        int v14_1;
        int v7_6;
        int v5_0;
        int v8_2;
        int v4_1;
        com.yunke.rpa.uni.UiObject v3_14;
        com.yunke.rpa.uni.UiObject v3_5;
        int v8_3;
        int v13_0;
        com.yunke.rpa.uni.UiObject v3_1;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$d v6 = v2_2;
        Boolean v1_8 = v6.e;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v3_8 = v6.g;
        if (v3_8 == null) {
            kotlin.ResultKt.throwOnFailure(v1_8);
            Boolean v1_24 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(1);
            v6.a = this;
            v6.b = p20;
            v6.g = 1;
            Boolean v1_25 = v1_24.l0(3000, v6);
            if (v1_25 != v2_3) {
                v3_14 = v1_25;
                v1_9 = p20;
                v7_6 = this;
                v3_5 = ((com.yunke.rpa.uni.UiObject) v3_14);
                if (v3_5 != null) {
                    int v4_13 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup");
                    int v8_7 = v1_9.getWaterArmyConfig().getSubjectContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "taskConfig.waterArmyConfig.subjectContent");
                    int v4_16 = v3_5.N(v4_13.w(v8_7));
                    if (v4_16 == 0) {
                        p21 = 0;
                        v13_0 = 0;
                        v16 = 1;
                        v8_2 = 0;
                        v14_1 = v7_6;
                        if (v8_2 == 0) {
                            int v4_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView");
                            Boolean v1_11 = v1_9.getWaterArmyConfig().getSubjectContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "taskConfig.waterArmyConfig.subjectContent");
                            v3_7 = v3_5.N(v4_5.p0(v1_11));
                            if (v3_7 == null) {
                                v8_3 = v13_0;
                                if (v8_3 == 0) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p21);
                                }
                            } else {
                                v6.a = v14_1;
                                v6.b = v3_7;
                                v6.c = v13_0;
                                v6.g = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v6, 2, 0) != v2_3) {
                                    v4_7 = v14_1;
                                    Boolean v1_15 = com.yunke.helper.script.Script.a.n();
                                    com.yunke.rpa.uni.UiObject v3_10 = v3_7.F();
                                    int v5_7 = new StringBuilder();
                                    v5_7.append("找到账号");
                                    v5_7.append(v3_10);
                                    com.yunke.util.j.a(v1_15, v5_7.toString());
                                    v6.a = v13_0;
                                    v6.b = v13_0;
                                    v6.g = 5;
                                    if (v4_7.r(1500, v6) != v2_3) {
                                        v8_3 = kotlin.Unit.INSTANCE;
                                    } else {
                                        return v2_3;
                                    }
                                }
                            }
                        }
                    } else {
                        v6.a = v7_6;
                        v6.b = v1_9;
                        v6.c = v3_5;
                        v6.d = v4_16;
                        v6.g = 2;
                        v3_1 = v4_16;
                        p21 = 0;
                        v13_0 = 0;
                        v14_0 = 3;
                        v16 = 1;
                        if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6, 2, 0) != v2_3) {
                            v4_1 = v1_9;
                            v8_0 = v7_6;
                            v5_0 = v3_5;
                            Boolean v1_5 = com.yunke.helper.script.Script.a.n();
                            com.yunke.rpa.uni.UiObject v3_3 = v3_1.F();
                            int v7_1 = new StringBuilder();
                            v7_1.append("找到账号");
                            v7_1.append(v3_3);
                            com.yunke.util.j.a(v1_5, v7_1.toString());
                            v6.a = v8_0;
                            v6.b = v4_1;
                            v6.c = v5_0;
                            v6.d = v13_0;
                            v6.g = v14_0;
                            if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(1500, v6) != v2_3) {
                                v3_5 = v5_0;
                                v5_2 = v8_0;
                                v8_2 = kotlin.Unit.INSTANCE;
                                v1_9 = v4_1;
                                v14_1 = v5_2;
                            }
                        }
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到viewpager");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v3_8 == 1) {
                com.yunke.rpa.uni.UiObject v3_16 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                int v4_11 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v3_14 = v1_8;
                v1_9 = v3_16;
                v7_6 = v4_11;
            } else {
                if (v3_8 == 2) {
                    v3_1 = ((com.yunke.rpa.uni.UiObject) v6.d);
                    v5_0 = ((com.yunke.rpa.uni.UiObject) v6.c);
                    v4_1 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                    v8_0 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                    kotlin.ResultKt.throwOnFailure(v1_8);
                    v16 = 1;
                    p21 = 0;
                    v13_0 = 0;
                    v14_0 = 3;
                } else {
                    if (v3_8 == 3) {
                        v3_5 = ((com.yunke.rpa.uni.UiObject) v6.c);
                        v4_1 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                        v5_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                        kotlin.ResultKt.throwOnFailure(v1_8);
                        v16 = 1;
                        p21 = 0;
                        v13_0 = 0;
                    } else {
                        if (v3_8 == 4) {
                            v3_7 = ((com.yunke.rpa.uni.UiObject) v6.b);
                            v4_7 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                            kotlin.ResultKt.throwOnFailure(v1_8);
                            v16 = 1;
                            p21 = 0;
                            v13_0 = 0;
                        } else {
                            if (v3_8 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v1_8);
                                v16 = 1;
                                p21 = 0;
                            }
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
    }

    public final Object k(kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$f)) {
            v1_1 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$f(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$f) p18);
            com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v2_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$f) p18).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$f) p18).d = (v2_2 - -2147483648);
            }
        }
        String v0_6;
        String v0_14;
        int v12_1;
        int v3_11;
        int v3_2;
        String v0_1;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$f v6 = v1_1;
        String v0_9 = v6.b;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v3_4 = v6.d;
        if (v3_4 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_9);
            String v0_12 = com.yunke.rpa.api.By.a.q("android.widget.HorizontalScrollView").w0(1);
            v6.d = 1;
            v0_9 = v0_12.l0(3000, v6);
            if (v0_9 != v1_3) {
                String v0_13 = ((com.yunke.rpa.uni.UiObject) v0_9);
                if (v0_13 == null) {
                    v0_6 = 0;
                } else {
                    int v3_10 = v0_13.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("用户").w0(1));
                    if (v3_10 == 0) {
                        v12_1 = 1;
                        v3_11 = v0_13;
                        v0_14 = 0;
                        if (v0_14 != null) {
                            v0_6 = kotlin.Unit.INSTANCE;
                        } else {
                            String v0_17 = com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a;
                            int v3_0 = v3_11.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("账号").w0(v12_1));
                            if (v3_0 == 0) {
                                v0_1 = 0;
                                if (v0_1 != null) {
                                } else {
                                    return "未找到用户按钮";
                                }
                            } else {
                                v6.a = v0_17;
                                v6.d = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v3_0, 0, 0, v6, 2, 0) != v1_3) {
                                    v3_2 = v0_17;
                                    v6.a = 0;
                                    v6.d = 5;
                                    if (v3_2.r(1000, v6) != v1_3) {
                                        v0_1 = kotlin.Unit.INSTANCE;
                                    } else {
                                        return v1_3;
                                    }
                                }
                            }
                        }
                    } else {
                        v6.a = v0_13;
                        v6.d = 2;
                        v12_1 = 1;
                        if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6, 2, 0) != v1_3) {
                            v3_11 = v0_13;
                            v6.a = v3_11;
                            v6.d = 3;
                            if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(1000, v6) != v1_3) {
                                v0_14 = kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                }
            }
        } else {
            if (v3_4 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_9);
            } else {
                if (v3_4 == 2) {
                    v3_11 = ((com.yunke.rpa.uni.UiObject) v6.a);
                    kotlin.ResultKt.throwOnFailure(v0_9);
                    v12_1 = 1;
                } else {
                    if (v3_4 == 3) {
                        v3_11 = ((com.yunke.rpa.uni.UiObject) v6.a);
                        kotlin.ResultKt.throwOnFailure(v0_9);
                        v12_1 = 1;
                    } else {
                        if (v3_4 == 4) {
                            v3_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                            kotlin.ResultKt.throwOnFailure(v0_9);
                        } else {
                            if (v3_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v0_9);
                            }
                        }
                    }
                }
            }
        }
        if (v0_6 != null) {
            return 0;
        } else {
            return "未找到HorizontalScrollView";
        }
    }

    public final Object l(int p19, String p20, String p21, kotlin.coroutines.Continuation p22)
    {
        int v1_2;
        if (!(p22 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$g)) {
            v1_2 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$g(this, p22);
        } else {
            v1_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$g) p22);
            com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v2_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$g) p22).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$g) p22).g = (v2_2 - -2147483648);
            }
        }
        int v12_2;
        String v11_1;
        int v12_0;
        com.yunke.rpa.uni.UiObject v4_1;
        int v13_1;
        com.yunke.rpa.uni.UiObject v4_2;
        IllegalStateException v0_6;
        String v11_0;
        int v1_4;
        IllegalStateException v0_5 = v1_2.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_0 = v1_2.g;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            v0_6 = p19;
            v4_1 = p21;
            v11_0 = v1_2;
            v12_0 = 0;
            v1_4 = p20;
            if (v12_0 >= v0_6) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                v11_0.c = v1_4;
                v11_0.d = v4_1;
                v11_0.a = v0_6;
                v11_0.b = v12_0;
                v11_0.g = 1;
                if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(500, v11_0) != v3_0) {
                    v12_2 = v4_1;
                    v4_2 = v12_0;
                    v13_1 = v1_4;
                    v1_2 = v11_0;
                    v11_1 = v0_6;
                    IllegalStateException v0_13 = com.yunke.rpa.api.By.a.q(v13_1).n0(v12_2).w0(1);
                    v1_2.c = v13_1;
                    v1_2.d = v12_2;
                    v1_2.a = v11_1;
                    v1_2.b = v4_2;
                    v1_2.g = 2;
                    v0_5 = v0_13.l0(500, v1_2);
                    if (v0_5 == v3_0) {
                        return v3_0;
                    } else {
                        String v15 = v1_2;
                        v1_4 = v13_1;
                        IllegalStateException v0_7 = ((com.yunke.rpa.uni.UiObject) v0_5);
                        if (v0_7 == null) {
                            v4_1 = v12_2;
                            v12_0 = (v4_2 + 1);
                            v0_6 = v11_1;
                            v11_0 = v15;
                        } else {
                            v15.c = 0;
                            v15.d = 0;
                            v15.g = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v0_7, 0, 0, v15, 2, 0) == v3_0) {
                                return v3_0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = v1_2.b;
                v11_1 = v1_2.a;
                v12_2 = ((String) v1_2.d);
                v13_1 = ((String) v1_2.c);
                kotlin.ResultKt.throwOnFailure(v0_5);
            } else {
                if (v4_0 == 2) {
                    v4_2 = v1_2.b;
                    v11_1 = v1_2.a;
                    v12_2 = ((String) v1_2.d);
                    v13_1 = ((String) v1_2.c);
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

    public final Object m(String p5, String p6, kotlin.coroutines.Continuation p7)
    {
        android.content.Intent v1_3;
        android.app.Application v7_1 = new StringBuilder();
        v7_1.append("---getResult--result:");
        v7_1.append(p6);
        com.yunke.util.j.d(v7_1.toString());
        android.app.Application v0_2 = new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p5);
        if (!android.text.TextUtils.isEmpty(p6)) {
            v1_3 = -1;
        } else {
            v1_3 = 3;
        }
        android.app.Application v7_2 = com.yunke.util.GsonUtils.a.d(v0_2.doStatus(v1_3));
        android.content.Intent v1_5 = new android.content.Intent();
        v1_5.putExtra("type", 2);
        v1_5.putExtra("body", v7_2);
        v1_5.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v1_5);
        com.yunke.helper.task.TaskId.clearNewTask(p5);
        return p6;
    }

    public final Object p(com.yunke.common.net.entity.TaskEntity p10, com.yunke.repository.db.table.AppInstanceModel p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$i v0_2;
        if (!(p12 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$i)) {
            v0_2 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$i(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$i) p12);
            Object v1_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$i) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$i) p12).f = (v1_2 - -2147483648);
            }
        }
        String v10_1;
        String v11_1;
        String v11_2;
        String v2_1;
        String v10_12;
        Object v12_3 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_3);
                v0_2.a = this;
                v0_2.b = p10;
                v0_2.c = p11;
                v0_2.f = 1;
                if (this.o(v0_2) != v1_1) {
                    v2_1 = this;
                    Object v12_18 = kotlinx.coroutines.Dispatchers.getMain();
                    String v5_6 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$j(p11, 0);
                    v0_2.a = v2_1;
                    v0_2.b = p10;
                    v0_2.c = p11;
                    v0_2.f = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v12_18, v5_6, v0_2) != v1_1) {
                        v11_2 = p10;
                        v10_12 = p11;
                        String v5_7 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "mContext");
                        Object v12_21 = com.yunke.helper.utils.AppUtils.a.l(v5_7);
                        String v5_9 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v6_6 = new StringBuilder();
                        v6_6.append("appVersion:");
                        v6_6.append(v12_21);
                        com.yunke.util.j.a(v5_9, v6_6.toString());
                        String v5_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append("已装版本：小红书V");
                        v6_2.append(v12_21);
                        v5_1.f(v6_2.toString());
                        v0_2.a = v2_1;
                        v0_2.b = v11_2;
                        v0_2.c = v10_12;
                        v0_2.f = 3;
                        if (com.yunke.helper.script.util.WeworkScriptUtil.a.n(v0_2) != v1_1) {
                            v0_2.a = v2_1;
                            v0_2.b = v11_2;
                            v0_2.c = v10_12;
                            v0_2.f = 4;
                            v12_3 = com.yunke.helper.script.util.XhsScriptUtil.a.h(v0_2);
                            if (v12_3 != v1_1) {
                                if (((Boolean) v12_3).booleanValue()) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                    v0_2.a = v2_1;
                                    v0_2.b = v11_2;
                                    v0_2.c = v10_12;
                                    v0_2.f = 5;
                                    v12_3 = v2_1.f(v10_12, v11_2, 1, v0_2);
                                    if (v12_3 != v1_1) {
                                        if (android.text.TextUtils.isEmpty(((CharSequence) v12_3))) {
                                            v0_2.a = 0;
                                            v0_2.b = 0;
                                            v0_2.c = 0;
                                            v0_2.f = 7;
                                            v12_3 = v2_1.u(v11_2, v0_2);
                                            if (v12_3 != v1_1) {
                                                return ((String) v12_3);
                                            } else {
                                            }
                                        } else {
                                            v0_2.a = v2_1;
                                            v0_2.b = v11_2;
                                            v0_2.c = 0;
                                            v0_2.f = 6;
                                            v12_3 = v2_1.f(v10_12, v11_2, 1, v0_2);
                                            if (v12_3 != v1_1) {
                                                v10_1 = v11_2;
                                                v11_1 = v2_1;
                                                if (android.text.TextUtils.isEmpty(((CharSequence) v12_3))) {
                                                    v2_1 = v11_1;
                                                    v11_2 = v10_1;
                                                } else {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到对应的账号");
                                                    return "没找到对应的账号";
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                    return "未找到主界面";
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
                p11 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                p10 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 2:
                v10_12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 3:
                v10_12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 4:
                v10_12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 5:
                v10_12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 6:
                v10_1 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v11_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_3);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_3);
                return ((String) v12_3);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final Object s(String p11, com.yunke.repository.db.table.AppInstanceModel p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$l v0_2;
        if (!(p13 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$l)) {
            v0_2 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$l(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$l) p13);
            Object v1_2 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$l) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$l) p13).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v11_2;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v11_9;
        boolean v12_2;
        Object v13_3 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_2 = v0_2.e;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v13_3);
            if (!android.text.TextUtils.isEmpty(p11)) {
                com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v11_8 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p11, com.yunke.common.net.entity.TaskEntity));
                if (v11_8 != null) {
                    String v2_5 = com.yunke.helper.script.Script.a.n();
                    String v7_1 = new StringBuilder();
                    v7_1.append("实体---");
                    v7_1.append(v11_8);
                    com.yunke.util.j.a(v2_5, v7_1.toString());
                    if (v11_8.getWaterArmyConfig() != null) {
                        if (!android.text.TextUtils.isEmpty(v11_8.getWaterArmyConfig().getSubjectContent())) {
                            v0_2.a = this;
                            v0_2.b = v11_8;
                            v0_2.e = 1;
                            v13_3 = this.p(v11_8, p12, v0_2);
                            if (v13_3 != v1_1) {
                                v12_2 = v11_8;
                                v11_9 = this;
                                Object v13_8 = ((String) v13_3);
                                android.app.Application v5_1 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mContext");
                                String v7_5 = com.yunke.login.l0.C().userId;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "getNotNullAPPUser().userId");
                                String v8_2 = v12_2.getTaskKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "mTaskConfig.taskKey");
                                com.yunke.helper.autoTask.TaskWindowsManager.a.m(v5_1, v7_5, v8_2);
                                String v2_12 = v12_2.getTaskKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "mTaskConfig.taskKey");
                                v0_2.a = v12_2;
                                v0_2.b = v13_8;
                                v0_2.e = 2;
                                if (v11_9.m(v2_12, v13_8, v0_2) != v1_1) {
                                    v11_2 = v13_8;
                                    if (android.text.TextUtils.isEmpty(v11_2)) {
                                        boolean v12_3 = v12_2.getTaskKey();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "mTaskConfig.taskKey");
                                        v0_2.a = v11_2;
                                        v0_2.b = 0;
                                        v0_2.e = 3;
                                        if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a.j(v12_3, "task_water_army_xhs", "", v0_2) == v1_1) {
                                            return v1_1;
                                        }
                                    }
                                    return v11_2;
                                }
                            }
                        } else {
                            return "没有内容";
                        }
                    } else {
                        return "没有内容";
                    }
                } else {
                    return "没有内容";
                }
            } else {
                return "失败";
            }
        } else {
            if (v2_2 == 1) {
                com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v11_12 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                boolean v12_7 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_3);
                v12_2 = v11_12;
                v11_9 = v12_7;
            } else {
                if (v2_2 == 2) {
                    v11_2 = ((String) v0_2.b);
                    v12_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_3);
                } else {
                    if (v2_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v11_6 = ((String) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_3);
                        return v11_6;
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object u(com.yunke.common.net.entity.TaskEntity p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$m)) {
            v2_1 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$m(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$m) p19);
            StringBuilder v3_18 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$m) p19).h;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$m) p19).h = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$m v6 = v2_1;
        StringBuilder v3_6;
        String v4_4;
        StringBuilder v3_20;
        String v5_0;
        String v4_0;
        String v5_5;
        String v4_1;
        String v4_15;
        String v4_6;
        StringBuilder v3_9;
        StringBuilder v3_5;
        int v1_3;
        StringBuilder v3_10;
        int v1_1 = v6.f;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进入个人信息");
                int v1_32 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("TA还没有发布笔记哦~").w0(1);
                v6.a = this;
                v3_20 = p18;
                v6.b = p18;
                v6.h = 1;
                v1_1 = v1_32.l0(1000, v6);
                if (v1_1 != v2_2) {
                    v4_15 = this;
                    if (((com.yunke.rpa.uni.UiObject) v1_1) == null) {
                        v6.a = v4_15;
                        v6.b = v3_20;
                        v6.h = 2;
                        v1_1 = v4_15.e(v6);
                        if (v1_1 != v2_2) {
                            v5_0 = v4_15;
                            v4_0 = v3_20;
                            int v1_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                            if (v1_2 != 0) {
                                StringBuilder v3_2;
                                StringBuilder v3_1 = v4_0.getWaterArmyConfig().getPostIndex();
                                if (v3_1 != null) {
                                    v3_2 = v3_1.intValue();
                                } else {
                                    v3_2 = 1;
                                }
                                int v7_1 = new kotlin.jvm.internal.Ref$IntRef();
                                if (v3_2 < 1) {
                                    v3_2 = 1;
                                }
                                v7_1.element = v3_2;
                                StringBuilder v3_4 = v1_2.p();
                                if (v3_4 > null) {
                                    int v13_0 = v1_2.o(0);
                                    if ((v13_0 == 0) || (v13_0.N(com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").w0(1)) == null)) {
                                        int v13_2 = v7_1.element;
                                        v7_1.element = (v13_2 + 1);
                                        kotlin.coroutines.jvm.internal.Boxing.boxInt(v13_2);
                                    }
                                }
                                int v13_3 = v7_1.element;
                                if (v3_4 >= v13_3) {
                                    v3_5 = v1_2.o((v13_3 - 1));
                                    if (v3_5 == null) {
                                        v3_6 = v4_0;
                                        v4_1 = v5_0;
                                        v1_3 = 0;
                                        if (v1_3 != 0) {
                                            v6.a = v4_1;
                                            v6.b = v3_6;
                                            v6.h = 6;
                                            v1_1 = v4_1.x(v3_6, v6);
                                            if (v1_1 != v2_2) {
                                                int v1_12 = ((Boolean) v1_1).booleanValue();
                                                v6.a = v4_1;
                                                v6.b = v3_6;
                                                v6.d = v1_12;
                                                v6.h = 7;
                                                String v5_4 = v4_1.v(v3_6, v6);
                                                if (v5_4 != v2_2) {
                                                    v3_9 = v1_12;
                                                    v1_1 = v5_4;
                                                    v5_5 = v4_1;
                                                    v4_4 = v3_6;
                                                    int v1_14 = ((Boolean) v1_1).booleanValue();
                                                    v6.a = v5_5;
                                                    v6.b = 0;
                                                    v6.d = v3_9;
                                                    v6.e = v1_14;
                                                    v6.h = 8;
                                                    String v4_5 = v5_5.w(v4_4, v6);
                                                    if (v4_5 != v2_2) {
                                                        v3_10 = v1_14;
                                                        v1_1 = v4_5;
                                                        v4_6 = v3_9;
                                                        if ((v4_6 == null) && ((v3_10 == null) && (!android.text.TextUtils.isEmpty(((String) v1_1))))) {
                                                            int v1_17 = "失败";
                                                        } else {
                                                            v1_17 = "";
                                                        }
                                                        com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                        v6.a = v1_17;
                                                        v6.h = 9;
                                                        if (v5_5.r(1000, v6) != v2_2) {
                                                            return v1_17;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.helper.ui.windows.Windows.a.d0(1);
                                            return "没找到作品点击";
                                        }
                                    } else {
                                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                                        v6.a = v5_0;
                                        v6.b = v4_0;
                                        v6.c = v3_5;
                                        v6.h = 3;
                                        if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(1000, v6) != v2_2) {
                                            int v1_7 = v4_0;
                                            int v13_5 = v5_0;
                                            v6.a = v13_5;
                                            v6.b = v1_7;
                                            v6.c = 0;
                                            v6.h = 4;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 2, 0) != v2_2) {
                                                v3_6 = v1_7;
                                                v4_1 = v13_5;
                                                v6.a = v4_1;
                                                v6.b = v3_6;
                                                v6.h = 5;
                                                if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(1500, v6) != v2_2) {
                                                    v1_3 = kotlin.Unit.INSTANCE;
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    int v1_21 = com.yunke.helper.script.Script.a.n();
                                    String v2_6 = v7_1.element;
                                    String v4_8 = new StringBuilder();
                                    v4_8.append("from===");
                                    v4_8.append(v2_6);
                                    v4_8.append("---");
                                    v4_8.append(v3_4);
                                    com.yunke.util.j.a(v1_21, v4_8.toString());
                                    return "列表数量不够";
                                }
                            } else {
                                return "没找到列表";
                            }
                        } else {
                        }
                    } else {
                        return "列表没有作品";
                    }
                } else {
                }
            case 1:
                v3_20 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_15 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 2:
                v3_20 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_15 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_5 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v4_0 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v5_0 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_6 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_6 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_6 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v3_9 = v6.d;
                v4_4 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v5_5 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                v3_10 = v6.e;
                v4_6 = v6.d;
                v5_5 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 9:
                String v2_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v2_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object v(com.yunke.common.net.entity.TaskEntity p17, kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$n)) {
            v2_1 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$n(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$n) p18);
            String v3_9 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$n) p18).e;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$n) p18).e = (v3_9 - -2147483648);
            }
        }
        Boolean v1_1;
        String v3_7;
        String v3_10;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$n v6 = v2_1;
        Boolean v1_6 = v6.c;
        String v2_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_4 = v6.e;
        kotlin.Unit v14 = 0;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_6);
            Boolean v1_17 = p17.getWaterArmyConfig().getIsCollect();
            if ((v1_17 == null) || (v1_17.intValue() != 0)) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备收藏作品");
                Boolean v1_25 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("收藏").w0(1);
                v6.a = this;
                v6.e = 1;
                v1_6 = v1_25.l0(1500, v6);
                if (v1_6 != v2_5) {
                    v3_7 = this;
                    Boolean v1_26 = ((com.yunke.rpa.uni.UiObject) v1_6);
                    if (v1_26 == null) {
                        v1_1 = 0;
                        if (v1_1 == null) {
                            Boolean v1_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("已收藏").w0(1);
                            v6.a = 0;
                            v6.b = 0;
                            v6.e = 3;
                            v1_6 = v1_5.l0(1500, v6);
                            if (v1_6 != v2_5) {
                                Boolean v1_9 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                if (v1_9 != null) {
                                    String v2_4 = com.yunke.helper.script.Script.a.n();
                                    Boolean v1_10 = v1_9.F();
                                    String v3_3 = new StringBuilder();
                                    v3_3.append("已经收藏过作品");
                                    v3_3.append(v1_10);
                                    com.yunke.util.j.a(v2_4, v3_3.toString());
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("已经收藏过作品");
                                    v14 = kotlin.Unit.INSTANCE;
                                }
                                if (v14 == null) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                return v2_5;
                            }
                        }
                    } else {
                        v6.a = v3_7;
                        v6.b = v1_26;
                        v6.e = 2;
                        v3_10 = v1_26;
                        if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6, 2, 0) != v2_5) {
                            Boolean v1_29 = com.yunke.helper.script.Script.a.n();
                            String v3_12 = v3_10.F();
                            String v4_6 = new StringBuilder();
                            v4_6.append("收藏完成");
                            v4_6.append(v3_12);
                            com.yunke.util.j.a(v1_29, v4_6.toString());
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("收藏作品完成");
                            v1_1 = kotlin.Unit.INSTANCE;
                        }
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v3_4 == 1) {
                v3_7 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
            } else {
                if (v3_4 == 2) {
                    v3_10 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                } else {
                    if (v3_4 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v1_6);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object w(com.yunke.common.net.entity.TaskEntity p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$o)) {
            v2_1 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$o(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$o) p20);
            String v3_43 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$o) p20).f;
            if ((v3_43 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$o) p20).f = (v3_43 - -2147483648);
            }
        }
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$o v6 = v2_1;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v4_8;
        Object v1_4;
        String v3_2;
        com.yunke.common.net.entity.TaskEntity v11;
        String v3_3;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v4_1;
        String v3_9;
        String v3_23;
        String v3_14;
        Object v10_0;
        Object v1_5 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v14 = 0;
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                Object v1_34 = p19.getWaterArmyConfig().getIsComment();
                if ((v1_34 == null) || (v1_34.intValue() != 0)) {
                    if (!android.text.TextUtils.isEmpty(p19.getWaterArmyConfig().getCommentContent())) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备评论作品");
                        Object v1_2 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("评论").w0(1);
                        v6.a = this;
                        v6.b = p19;
                        v6.f = 1;
                        Object v1_3 = v1_2.l0(1500, v6);
                        if (v1_3 != v2_2) {
                            v3_2 = v1_3;
                            v1_4 = p19;
                            v4_1 = this;
                            v3_3 = ((com.yunke.rpa.uni.UiObject) v3_2);
                            if (v3_3 == null) {
                                String v3_12 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                v6.a = v4_1;
                                v6.b = v1_4;
                                v6.f = 4;
                                String v3_13 = v3_12.l0(2000, v6);
                                if (v3_13 != v2_2) {
                                    v3_14 = v1_4;
                                    v1_5 = v3_13;
                                    Object v1_6 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                    if (v1_6 == null) {
                                        v10_0 = v3_14;
                                        Object v1_7 = v4_1;
                                        String v3_19 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("评论框").w0(1);
                                        v6.a = v1_7;
                                        v6.b = v10_0;
                                        v6.f = 6;
                                        String v3_20 = v3_19.l0(2000, v6);
                                        if (v3_20 != v2_2) {
                                            v11 = v1_7;
                                            v1_5 = v3_20;
                                            String v3_22 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                            if (v3_22 != null) {
                                                v6.a = v11;
                                                v6.b = v10_0;
                                                v6.f = 7;
                                                if (com.yunke.rpa.uni.UiObject.B(v3_22, 0, 0, v6, 2, 0) == v2_2) {
                                                    return v2_2;
                                                }
                                            }
                                            v3_23 = v10_0;
                                            v4_8 = v11;
                                            v6.a = v3_23;
                                            v6.b = 0;
                                            v6.f = 8;
                                            if (v4_8.r(1000, v6) != v2_2) {
                                                Object v1_15 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                                v6.a = v3_23;
                                                v6.f = 9;
                                                v1_5 = v1_15.l0(2000, v6);
                                                if (v1_5 != v2_2) {
                                                    Object v1_16 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                    if (v1_16 == null) {
                                                    } else {
                                                        String v3_27 = v3_23.getWaterArmyConfig().getCommentContent();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_27, "taskConfig.waterArmyConfig.commentContent");
                                                        v1_16.K0(v3_27, 0);
                                                        v6.a = 0;
                                                        v6.f = 10;
                                                        if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(1500, v6) != v2_2) {
                                                            Object v1_22 = com.yunke.rpa.api.By.a.q("TextView").n0("发送").w0(1);
                                                            v6.f = 11;
                                                            v1_5 = v1_22.l0(2000, v6);
                                                            if (v1_5 != v2_2) {
                                                                String v3_35 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                                                if (v3_35 != null) {
                                                                    v6.f = 12;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_35, 0, 0, v6, 2, 0) != v2_2) {
                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论作品完成");
                                                                        v14 = kotlin.Unit.INSTANCE;
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return "没找到发送按钮";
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
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        v6.a = v4_1;
                                        v6.b = v3_14;
                                        v6.f = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v6, 2, 0) != v2_2) {
                                            v4_8 = v4_1;
                                            v3_23 = v3_14;
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                v6.a = v4_1;
                                v6.b = v1_4;
                                v6.c = v3_3;
                                v6.f = 2;
                                if (com.yunke.rpa.uni.UiObject.B(v3_3, 0, 0, v6, 2, 0) != v2_2) {
                                    int v5_4 = com.yunke.helper.script.Script.a.n();
                                    String v3_5 = v3_3.F();
                                    int v7_3 = new StringBuilder();
                                    v7_3.append("点击评论btn");
                                    v7_3.append(v3_5);
                                    com.yunke.util.j.a(v5_4, v7_3.toString());
                                    v6.a = v4_1;
                                    v6.b = v1_4;
                                    v6.c = 0;
                                    v6.f = 3;
                                    if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.r(1500, v6) != v2_2) {
                                        v3_9 = v1_4;
                                        v1_4 = v3_9;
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
                        return "没有评论内容";
                    }
                } else {
                    return "不需要评论";
                }
            case 1:
                String v3_45 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v3_2 = v1_5;
                v1_4 = v3_45;
                break;
            case 2:
                v3_3 = ((com.yunke.rpa.uni.UiObject) v6.c);
                com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v4_20 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                int v5_13 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v1_4 = v4_20;
                v4_1 = v5_13;
                break;
            case 3:
                v3_9 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 4:
                v3_14 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 5:
            case 7:
                v3_23 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                v4_8 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                String v3_38 = ((com.yunke.common.net.entity.TaskEntity) v6.b);
                com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript v4_15 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v10_0 = v3_38;
                v11 = v4_15;
                break;
            case 8:
                v3_23 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 9:
                v3_23 = ((com.yunke.common.net.entity.TaskEntity) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v14 != null) {
            return "";
        } else {
            return "没找到输入框";
        }
    }

    public final Object x(com.yunke.common.net.entity.TaskEntity p17, kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$p)) {
            v2_1 = new com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$p(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$p) p18);
            String v3_9 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$p) p18).e;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$p) p18).e = (v3_9 - -2147483648);
            }
        }
        Boolean v1_1;
        String v3_7;
        String v3_10;
        com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript$p v6 = v2_1;
        Boolean v1_6 = v6.c;
        String v2_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_4 = v6.e;
        kotlin.Unit v14 = 0;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_6);
            Boolean v1_17 = p17.getWaterArmyConfig().getIsLike();
            if ((v1_17 == null) || (v1_17.intValue() != 0)) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备点赞作品");
                Boolean v1_25 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("点赞").w0(1);
                v6.a = this;
                v6.e = 1;
                v1_6 = v1_25.l0(1500, v6);
                if (v1_6 != v2_5) {
                    v3_7 = this;
                    Boolean v1_26 = ((com.yunke.rpa.uni.UiObject) v1_6);
                    if (v1_26 == null) {
                        v1_1 = 0;
                        if (v1_1 == null) {
                            Boolean v1_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").z("已点赞").w0(1);
                            v6.a = 0;
                            v6.b = 0;
                            v6.e = 3;
                            v1_6 = v1_5.l0(1500, v6);
                            if (v1_6 != v2_5) {
                                Boolean v1_9 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                if (v1_9 != null) {
                                    String v2_4 = com.yunke.helper.script.Script.a.n();
                                    Boolean v1_10 = v1_9.F();
                                    String v3_3 = new StringBuilder();
                                    v3_3.append("已点赞过作品");
                                    v3_3.append(v1_10);
                                    com.yunke.util.j.a(v2_4, v3_3.toString());
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("已点赞过作品");
                                    v14 = kotlin.Unit.INSTANCE;
                                }
                                if (v14 == null) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                                return v2_5;
                            }
                        }
                    } else {
                        v6.a = v3_7;
                        v6.b = v1_26;
                        v6.e = 2;
                        v3_10 = v1_26;
                        if (com.yunke.rpa.uni.UiObject.B(v3_10, 0, 0, v6, 2, 0) != v2_5) {
                            Boolean v1_29 = com.yunke.helper.script.Script.a.n();
                            String v3_12 = v3_10.F();
                            String v4_6 = new StringBuilder();
                            v4_6.append("点赞完成");
                            v4_6.append(v3_12);
                            com.yunke.util.j.a(v1_29, v4_6.toString());
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("点赞作品完成");
                            v1_1 = kotlin.Unit.INSTANCE;
                        }
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v3_4 == 1) {
                v3_7 = ((com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
            } else {
                if (v3_4 == 2) {
                    v3_10 = ((com.yunke.rpa.uni.UiObject) v6.b);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                } else {
                    if (v3_4 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v1_6);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }
}
