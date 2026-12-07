package com.yunke.helper.script.socialMedia;
public final class TiktokSocialMediaSendScript {
    public static final com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript a;
    public static final int b;

    static TiktokSocialMediaSendScript()
    {
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript();
        return;
    }

    private TiktokSocialMediaSendScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k(p1);
    }

    public static final synthetic Object c(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.n(p1, p3);
    }

    public static synthetic Object g(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript p0, int p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.f(p1, p2);
    }

    private final Object h(com.yunke.rpa.uni.UiObject p22, kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$e)) {
            v2_1 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$e(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$e) p23);
            com.yunke.rpa.api.By v3_9 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$e) p23).e;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$e) p23).e = (v3_9 - -2147483648);
            }
        }
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$e v6 = v2_1;
        com.yunke.rpa.api.By v3_3;
        com.yunke.rpa.api.By v3_8;
        int v23_1;
        com.yunke.rpa.api.By v15_1;
        Object v1_7 = v6.c;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                Object v1_19 = com.yunke.rpa.api.By.a.q("HorizontalScrollView");
                v6.a = this;
                v3_8 = p22;
                v6.b = p22;
                v6.e = 1;
                v1_7 = v1_19.l0(2000, v6);
                if (v1_7 != v2_3) {
                    v15_1 = this;
                    StringBuilder v7_2;
                    Object v1_20 = ((com.yunke.rpa.uni.UiObject) v1_7);
                    long v4_8 = com.yunke.helper.script.Script.a;
                    String v5_3 = v4_8.n();
                    if (v1_20 == null) {
                        v7_2 = 0;
                    } else {
                        v7_2 = 1;
                    }
                    String v8_2 = new StringBuilder();
                    v23_1 = 0;
                    v8_2.append("findVideo hsNode!=null ");
                    v8_2.append(v7_2);
                    v8_2.append(" ");
                    com.yunke.util.j.a(v5_3, v8_2.toString());
                    if (v1_20 != null) {
                        v6.a = v15_1;
                        v6.b = 0;
                        v6.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 2, 0) != v2_3) {
                            v3_3 = v15_1;
                            Object v1_24 = com.yunke.rpa.api.By.a.q("HorizontalScrollView");
                            v6.a = v3_3;
                            v6.e = 3;
                            v1_7 = v1_24.l0(2000, v6);
                            if (v1_7 != v2_3) {
                                Object v1_25 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                if (v1_25 != null) {
                                    String v5_0;
                                    com.yunke.rpa.api.By v15_0 = com.yunke.rpa.api.By.a;
                                    Object v1_1 = v1_25.N(v15_0.R0("用户").w0(1));
                                    long v4_4 = com.yunke.helper.script.Script.a.n();
                                    if (v1_1 == null) {
                                        v5_0 = v23_1;
                                    } else {
                                        v5_0 = 1;
                                    }
                                    int v16;
                                    StringBuilder v7_1 = new StringBuilder();
                                    v7_1.append("findVideo videoNode!=null ");
                                    v7_1.append(v5_0);
                                    v7_1.append("}");
                                    com.yunke.util.j.a(v4_4, v7_1.toString());
                                    if (v1_1 == null) {
                                        v16 = 0;
                                    } else {
                                        v16 = v1_1.unwrap();
                                    }
                                    com.yunke.rpa.api.By.x(v15_0, v16, 0, 0, 4, 0);
                                    v6.a = v3_3;
                                    v6.e = 4;
                                    if (v3_3.n(5000, v6) != v2_3) {
                                        v6.a = v3_3;
                                        v6.e = 5;
                                        v1_7 = com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.g(v3_3, v23_1, v6, 1, 0);
                                        if (v1_7 != v2_3) {
                                            if (((Boolean) v1_7).booleanValue()) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            } else {
                                                v6.a = 0;
                                                v6.e = 6;
                                                Object v1_12 = v3_3.f(1, v6);
                                                if (v1_12 != v2_3) {
                                                    return v1_12;
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v23_1);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        com.yunke.util.j.a(v4_8.n(), "checkTiktokHome   222222 ");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                }
            case 1:
                v3_8 = ((com.yunke.rpa.uni.UiObject) v6.b);
                long v4_7 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v15_1 = v4_7;
                break;
            case 2:
                v3_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v23_1 = 0;
                break;
            case 3:
                v3_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v23_1 = 0;
                break;
            case 4:
                v3_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v23_1 = 0;
                break;
            case 5:
                v3_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_7);
                return v1_7;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_3;
    }

    private final Object k(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object m(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.l(p1, p2, p3);
    }

    private final Object n(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$j v0_2;
        if (!(p7 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$j)) {
            v0_2 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$j(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$j) p7);
            Object v1_2 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$j) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$j) p7).c = (v1_2 - -2147483648);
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

    public static synthetic Object p(com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.o(p1, p2, p3);
    }

    public final Object d(kotlin.coroutines.Continuation p7)
    {
        Object v0_3;
        if (!(p7 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$a)) {
            v0_3 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$a(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$a) p7);
            int v1_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$a) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$a) p7).c = (v1_3 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_3.c;
        int v3_0 = 1;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (this.n(2000, v0_3) == v1_1) {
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

    public final Object e(com.yunke.repository.db.table.AppInstanceModel p18, com.yunke.common.net.entity.TaskEntity p19, kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$b)) {
            v2_1 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$b(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$b) p20);
            Object v3_2 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$b) p20).f;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$b) p20).f = (v3_2 - -2147483648);
            }
        }
        int v7_4;
        String v4_12;
        String v4_4;
        String v5_1;
        String v4_5;
        String v4_10;
        com.yunke.rpa.api.By v11_3;
        String v1_6 = v2_1.d;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v8_0 = 0;
        switch (v2_1.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_6);
                String v1_18 = kotlinx.coroutines.Dispatchers.getMain();
                String v4_15 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$c(p18, 0);
                v2_1.a = this;
                v2_1.b = p19;
                v2_1.f = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v1_18, v4_15, v2_1) != v3_1) {
                    v4_12 = p19;
                    v11_3 = this;
                    String v1_22 = com.yunke.rpa.api.By.a.q("EditText").r(1);
                    v2_1.a = v11_3;
                    v2_1.b = v4_12;
                    v2_1.f = 2;
                    v1_6 = v1_22.l0(5000, v2_1);
                    if (v1_6 != v3_1) {
                        String v1_23 = ((com.yunke.rpa.uni.UiObject) v1_6);
                        if (v1_23 != null) {
                            com.yunke.rpa.uni.UiObject.u(v1_23, 0, 0, 2, 0);
                            v2_1.a = v11_3;
                            v2_1.b = v4_12;
                            v2_1.c = v1_23;
                            v2_1.f = 3;
                            if (v11_3.n(1000, v2_1) != v3_1) {
                                v7_4 = v4_12;
                                v4_10 = v1_23;
                                String v1_25 = v7_4.getWaterArmyConfig().getSubjectContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "taskConfig.waterArmyConfig.subjectContent");
                                v4_10.K0(v1_25, 0);
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始查找");
                                String v1_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("搜索").w0(1);
                                v2_1.a = v11_3;
                                v2_1.b = 0;
                                v2_1.c = 0;
                                v2_1.f = 4;
                                v1_6 = v1_5.l0(3000, v2_1);
                                if (v1_6 != v3_1) {
                                    v4_4 = v11_3;
                                    String v1_7 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                    int v7_0 = com.yunke.helper.script.Script.a;
                                    com.yunke.rpa.api.By v11_0 = v7_0.n();
                                    if (v1_7 == null) {
                                        v8_0 = 1;
                                    }
                                    StringBuilder v9_1 = new StringBuilder();
                                    v9_1.append("checkTiktokHome   searchTvNode!=null ");
                                    v9_1.append(v8_0);
                                    v9_1.append(" ");
                                    com.yunke.util.j.a(v11_0, v9_1.toString());
                                    if (v1_7 != null) {
                                        com.yunke.rpa.api.By.x(com.yunke.rpa.api.By.a, v1_7.unwrap(), 0, 0, 4, 0);
                                        v2_1.a = v4_4;
                                        v2_1.b = v1_7;
                                        v2_1.f = 5;
                                        if (v4_4.n(1000, v2_1) != v3_1) {
                                            v5_1 = v4_4;
                                            v4_5 = v1_7;
                                            v2_1.a = 0;
                                            v2_1.b = 0;
                                            v2_1.f = 6;
                                            v1_6 = v5_1.h(v4_5, v2_1);
                                            if (v1_6 != v3_1) {
                                                if (!((Boolean) v1_6).booleanValue()) {
                                                    return "失败";
                                                } else {
                                                    return "";
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        com.yunke.util.j.a(v7_0.n(), "没找到搜索按钮");
                                        return "没找到搜索按钮";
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
                } else {
                }
            case 1:
                v4_12 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v11_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 2:
                v4_12 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v11_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 3:
                v4_10 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v7_4 = ((com.yunke.common.net.entity.TaskEntity) v2_1.b);
                v11_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 4:
                v4_4 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 5:
                v4_5 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v5_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_6);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object f(int p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$d)) {
            v2_1 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$d(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$d) p19);
            com.yunke.rpa.uni.UiObject v3_8 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$d) p19).e;
            if ((v3_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$d) p19).e = (v3_8 - -2147483648);
            }
        }
        Boolean v10_0;
        com.yunke.rpa.uni.UiObject v3_2;
        Boolean v10_3;
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$d v6 = v2_1;
        Boolean v1_1 = v6.c;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v3_1 = v6.e;
        if (v3_1 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            Boolean v1_23 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager");
            v6.a = this;
            v3_2 = p18;
            v6.b = p18;
            v6.e = 1;
            v1_1 = v1_23.l0(3000, v6);
            if (v1_1 != v2_3) {
                v10_3 = this;
                int v14_0;
                Boolean v1_24 = ((com.yunke.rpa.uni.UiObject) v1_1);
                String v11_1 = com.yunke.helper.script.Script.a;
                int v12_0 = v11_1.n();
                if (v1_24 == null) {
                    v14_0 = 0;
                } else {
                    v14_0 = 1;
                }
                int v15_3 = new StringBuilder();
                v15_3.append("findVideo vpNode ");
                v15_3.append(v14_0);
                com.yunke.util.j.a(v12_0, v15_3.toString());
                if (v1_24 != null) {
                    Boolean v1_27;
                    Boolean v1_25 = v1_24.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                    Object v4_13 = v11_1.n();
                    int v12_2 = v1_25.size();
                    int v14_2 = new StringBuilder();
                    v14_2.append("findVideo rvArray ");
                    v14_2.append(v12_2);
                    com.yunke.util.j.a(v4_13, v14_2.toString());
                    Object v4_15 = v1_25.size();
                    if (v4_15 == 1) {
                        v1_27 = ((com.yunke.rpa.uni.UiObject) v1_25.get(0));
                    } else {
                        if (v4_15 == 2) {
                            v1_27 = ((com.yunke.rpa.uni.UiObject) v1_25.get(1));
                        } else {
                            v1_27 = 0;
                        }
                    }
                    int v12_4;
                    Object v4_16 = v11_1.n();
                    if (v1_27 == null) {
                        v12_4 = 0;
                    } else {
                        v12_4 = 1;
                    }
                    int v14_3;
                    if (v1_27 == null) {
                        v14_3 = 0;
                    } else {
                        v14_3 = v1_27.l();
                    }
                    int v15_0;
                    if (v1_27 == null) {
                        v15_0 = 0;
                    } else {
                        v15_0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_27.F0());
                    }
                    Integer v13_0;
                    int v18_1;
                    if (v1_27 == null) {
                        v18_1 = 0;
                        v13_0 = 0;
                    } else {
                        Integer v16_0 = v1_27.q();
                        if (v16_0 == null) {
                        } else {
                            v18_1 = 0;
                            v13_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v16_0.size());
                        }
                    }
                    String v5_1 = new StringBuilder();
                    v5_1.append("findVideo videoRvNode ");
                    v5_1.append(v12_4);
                    v5_1.append(" bounds=");
                    v5_1.append(v14_3);
                    v5_1.append(" scrollable=");
                    v5_1.append(v15_0);
                    v5_1.append(" size=");
                    v5_1.append(v13_0);
                    com.yunke.util.j.a(v4_16, v5_1.toString());
                    if (v1_27 != null) {
                        Object v4_0 = v11_1.n();
                        String v5_4 = v1_27.q().size();
                        StringBuilder v8_5 = new StringBuilder();
                        v8_5.append("videoRvNode==");
                        v8_5.append(v5_4);
                        com.yunke.util.j.a(v4_0, v8_5.toString());
                        if (v1_27.q().isEmpty()) {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
                        } else {
                            v6.a = v1_27;
                            v6.b = v3_2;
                            v6.e = 2;
                            if (v10_3.n(2000, v6) != v2_3) {
                                v10_0 = v1_27;
                                if ((v3_2 != 1) || (v10_0.q().size() < 2)) {
                                    com.yunke.rpa.uni.UiObject v3_4 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v10_0.q()));
                                    if (v3_4 != null) {
                                        v6.a = 0;
                                        v6.e = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_4, 0, 0, v6, 2, 0) == v2_3) {
                                            return v2_3;
                                        }
                                    }
                                } else {
                                    com.yunke.rpa.uni.UiObject v3_5 = v10_0.o(1);
                                    if (v3_5 != null) {
                                        v6.a = 0;
                                        v6.e = 3;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 2, 0) == v2_3) {
                                            return v2_3;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        com.yunke.util.j.a(v11_1.n(), "videoRvNode为null");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
                    }
                } else {
                    com.yunke.util.j.a(v11_1.n(), "第一个名称没找到，直接退出");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v3_1 == 1) {
                v3_2 = v6.b;
                v10_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            } else {
                if (v3_1 == 2) {
                    v3_2 = v6.b;
                    v10_0 = ((com.yunke.rpa.uni.UiObject) v6.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if ((v3_1 != 3) && (v3_1 != 4)) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v1_1);
                    }
                }
            }
        }
        Boolean v1_20 = com.yunke.helper.script.Script.a.n();
        String v2_8 = new StringBuilder();
        v2_8.append("findVideo videoRvNode click=");
        v2_8.append(1);
        com.yunke.util.j.a(v1_20, v2_8.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final Object i(kotlin.coroutines.Continuation p20)
    {
        String v1_1;
        if (!(p20 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$f)) {
            v1_1 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$f(this, p20);
        } else {
            v1_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$f) p20);
            com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript v2_2 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$f) p20).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$f) p20).c = (v2_2 - -2147483648);
            }
        }
        kotlin.Unit v0_1 = v1_1.a;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.c;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v1_1.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                int v9 = (com.blankj.utilcode.util.g1.d() / 10);
                int v10 = ((com.blankj.utilcode.util.g1.c() / 10) * 9);
                com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, v9, v10, (v9 * 8), v10, 1500, 0, 0, 64, 0);
                v1_1.c = 2;
                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) == v3_0) {
                    return v3_0;
                }
            }
        } else {
            if (v4_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v0_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object j(String p23, String p24, String p25, kotlin.coroutines.Continuation p26)
    {
        Object v2_1;
        if (!(p26 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$g)) {
            v2_1 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$g(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$g) p26);
            String v3_4 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$g) p26).f;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$g) p26).f = (v3_4 - -2147483648);
            }
        }
        String v3_2;
        String v4_2;
        String v1_5;
        String v1_1 = v2_1.d;
        String v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_1 = v2_1.f;
        if (v4_1 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p23))) {
                v1_5 = p23;
                v2_1.a = p23;
                v4_2 = p24;
                v2_1.b = p24;
                v2_1.c = p25;
                v2_1.f = 1;
                if (this.n(1000, v2_1) != v3_1) {
                    v3_2 = p25;
                } else {
                    return v3_1;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v3_2 = ((String) v2_1.c);
                v4_2 = ((String) v2_1.b);
                Object v2_7 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_5 = v2_7;
            }
        }
        android.content.Intent v5_2 = new android.content.Intent();
        v5_2.putExtra("type", 66);
        long v7_3 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        v7_3.setType(v4_2);
        v7_3.setAssId(v1_5);
        String v1_9 = k3.d.A(System.currentTimeMillis());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "timestampToLocalizedDate…stem.currentTimeMillis())");
        v7_3.setStartTime(v1_9);
        String v1_10 = k3.d.A(System.currentTimeMillis());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "timestampToLocalizedDate…stem.currentTimeMillis())");
        v7_3.setEndTime(v1_10);
        v7_3.setContent(v3_2);
        v5_2.putExtra("body", com.yunke.util.GsonUtils.a.d(v7_3));
        v5_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v5_2);
        return kotlin.Unit.INSTANCE;
    }

    public final Object l(com.yunke.common.net.entity.TaskEntity p8, com.yunke.repository.db.table.AppInstanceModel p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$h v0_2;
        if (!(p10 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$h)) {
            v0_2 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$h(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$h) p10);
            Object v1_2 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$h) p10).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$h) p10).f = (v1_2 - -2147483648);
            }
        }
        String v9_2;
        String v9_1;
        String v8_12;
        String v2_0;
        String v8_1;
        Object v10_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v10_1);
                v0_2.a = this;
                v0_2.b = p8;
                v0_2.c = p9;
                v0_2.f = 1;
                if (this.k(v0_2) != v1_1) {
                    v2_0 = this;
                    Object v10_15 = kotlinx.coroutines.Dispatchers.getMain();
                    String v4_2 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$i(p9, 0);
                    v0_2.a = v2_0;
                    v0_2.b = p8;
                    v0_2.c = p9;
                    v0_2.f = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v10_15, v4_2, v0_2) != v1_1) {
                        v9_2 = p8;
                        v8_12 = p9;
                        v0_2.a = v2_0;
                        v0_2.b = v9_2;
                        v0_2.c = v8_12;
                        v0_2.f = 3;
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v0_2) != v1_1) {
                            v0_2.a = v2_0;
                            v0_2.b = v9_2;
                            v0_2.c = v8_12;
                            v0_2.f = 4;
                            v10_1 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_2);
                            if (v10_1 != v1_1) {
                                if (((Boolean) v10_1).booleanValue()) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                    v0_2.a = v2_0;
                                    v0_2.b = v9_2;
                                    v0_2.c = v8_12;
                                    v0_2.f = 5;
                                    v10_1 = v2_0.e(v8_12, v9_2, v0_2);
                                    if (v10_1 != v1_1) {
                                        if (android.text.TextUtils.isEmpty(((CharSequence) v10_1))) {
                                            v0_2.a = 0;
                                            v0_2.b = 0;
                                            v0_2.c = 0;
                                            v0_2.f = 7;
                                            v10_1 = v2_0.q(v9_2, v0_2);
                                            if (v10_1 != v1_1) {
                                                return ((String) v10_1);
                                            } else {
                                            }
                                        } else {
                                            v0_2.a = v2_0;
                                            v0_2.b = v9_2;
                                            v0_2.c = 0;
                                            v0_2.f = 6;
                                            v10_1 = v2_0.e(v8_12, v9_2, v0_2);
                                            if (v10_1 != v1_1) {
                                                v8_1 = v9_2;
                                                v9_1 = v2_0;
                                                if (android.text.TextUtils.isEmpty(((CharSequence) v10_1))) {
                                                    v2_0 = v9_1;
                                                    v9_2 = v8_1;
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
                p9 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                p8 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_0 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                break;
            case 2:
                v8_12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v9_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_0 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                break;
            case 3:
                v8_12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v9_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_0 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                break;
            case 4:
                v8_12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v9_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_0 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                break;
            case 5:
                v8_12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v9_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_0 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                break;
            case 6:
                v8_1 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v9_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v10_1);
                return ((String) v10_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final Object o(String p11, com.yunke.repository.db.table.AppInstanceModel p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$k v0_2;
        if (!(p13 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$k)) {
            v0_2 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$k(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$k) p13);
            Object v1_2 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$k) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$k) p13).f = (v1_2 - -2147483648);
            }
        }
        Object v11_2;
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript v2_1;
        String v12_2;
        Object v13_4 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript v2_2 = v0_2.f;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v13_4);
            if (!android.text.TextUtils.isEmpty(p11)) {
                Object v13_10 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p11, com.yunke.common.net.entity.TaskEntity));
                if (v13_10 != null) {
                    String v7_1 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v8_1 = new StringBuilder();
                    v8_1.append("实体---");
                    v8_1.append(p11);
                    com.yunke.util.j.a(v7_1, v8_1.toString());
                    if (v13_10.getWaterArmyConfig() != null) {
                        if (!android.text.TextUtils.isEmpty(v13_10.getWaterArmyConfig().getSubjectContent())) {
                            v0_2.a = this;
                            v0_2.b = v13_10;
                            v0_2.f = 1;
                            Object v11_12 = this.l(v13_10, p12, v0_2);
                            if (v11_12 != v1_1) {
                                v2_1 = this;
                                v12_2 = v13_10;
                                v13_4 = v11_12;
                                v11_2 = ((String) v13_4);
                                String v5_1 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mContext");
                                String v7_4 = com.yunke.login.l0.C().userId;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "getNotNullAPPUser().userId");
                                StringBuilder v8_3 = v12_2.getTaskKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "mTaskConfig.taskKey");
                                com.yunke.helper.autoTask.TaskWindowsManager.a.m(v5_1, v7_4, v8_3);
                                String v5_2 = v12_2.getTaskKey();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "mTaskConfig.taskKey");
                                v0_2.a = v2_1;
                                v0_2.b = v12_2;
                                v0_2.c = v11_2;
                                v0_2.f = 2;
                                if (com.yunke.helper.script.socialMedia.XhsSocialMediaSendScript.a.m(v5_2, v11_2, v0_2) != v1_1) {
                                    if (android.text.TextUtils.isEmpty(v11_2)) {
                                        String v12_3 = v12_2.getTaskKey();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_3, "mTaskConfig.taskKey");
                                        v0_2.a = v11_2;
                                        v0_2.b = 0;
                                        v0_2.c = 0;
                                        v0_2.f = 3;
                                        if (v2_1.j(v12_3, "task_water_army_tiktok", "", v0_2) == v1_1) {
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
                Object v11_15 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                String v12_7 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                v2_1 = v12_7;
                v12_2 = v11_15;
            } else {
                if (v2_2 == 2) {
                    v11_2 = ((String) v0_2.c);
                    v12_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                    v2_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_4);
                } else {
                    if (v2_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        Object v11_6 = ((String) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_4);
                        return v11_6;
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object q(com.yunke.common.net.entity.TaskEntity p14, kotlin.coroutines.Continuation p15)
    {
        String v0_5;
        if (!(p15 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$l)) {
            v0_5 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$l(this, p15);
        } else {
            v0_5 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$l) p15);
            Object v1_13 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$l) p15).h;
            if ((v1_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$l) p15).h = (v1_13 - -2147483648);
            }
        }
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$l v4 = v0_5;
        Object v2_7;
        Object v1_18;
        String v14_7;
        String v0_3;
        int v15_5;
        Object v1_10;
        String v14_8;
        Object v1_3;
        Object v1_1;
        Object v2_0;
        String v14_9;
        Object v1_7;
        String v14_10;
        Object v1_8;
        int v15_1 = v4.f;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进入个人信息");
                v4.a = this;
                v4.b = p14;
                v4.h = 1;
                if (this.i(v4) != v0_1) {
                    v1_18 = this;
                    int v15_28 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("暂无作品").w0(1);
                    v4.a = v1_18;
                    v4.b = p14;
                    v4.h = 2;
                    v15_1 = v15_28.l0(1000, v4);
                    if (v15_1 != v0_1) {
                        if (((com.yunke.rpa.uni.UiObject) v15_1) == null) {
                            v4.a = v1_18;
                            v4.b = p14;
                            v4.h = 3;
                            v15_1 = v1_18.d(v4);
                            if (v15_1 != v0_1) {
                                v2_0 = v1_18;
                                v1_1 = p14;
                                int v15_4 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                if (v15_4 != 0) {
                                    int v3_4;
                                    String v14_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                    int v3_1 = p14.getWaterArmyConfig().getPostIndex();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "taskConfig.waterArmyConfig.postIndex");
                                    if (v3_1.intValue() >= 1) {
                                        v3_4 = p14.getWaterArmyConfig().getPostIndex();
                                    } else {
                                        v3_4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
                                    }
                                    v14_2.element = v3_4;
                                    Integer v5_1 = v15_4.o(0);
                                    if ((v5_1 != null) && (v5_1.N(com.yunke.rpa.api.By.a.q("android.view.ViewGroup").w0(1)) != null)) {
                                        v14_2.element = kotlin.coroutines.jvm.internal.Boxing.boxInt((((Integer) v14_2.element).intValue() + 1));
                                    }
                                    Integer v5_8 = v15_4.p();
                                    int v6_3 = v14_2.element;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "from");
                                    if (v5_8 >= ((Number) v6_3).intValue()) {
                                        v14_7 = v15_4.o((((Number) v14_2.element).intValue() - 1));
                                        if (v14_7 == null) {
                                            v14_8 = p14;
                                            v1_3 = v2_0;
                                            v15_5 = 0;
                                            if (v15_5 != 0) {
                                                v4.a = v1_3;
                                                v4.b = v14_8;
                                                v4.h = 7;
                                                v15_1 = v1_3.t(v14_8, v4);
                                                if (v15_1 != v0_1) {
                                                    int v15_15 = ((Boolean) v15_1).booleanValue();
                                                    v4.a = v1_3;
                                                    v4.b = v14_8;
                                                    v4.d = v15_15;
                                                    v4.h = 8;
                                                    Object v2_6 = v1_3.r(v14_8, v4);
                                                    if (v2_6 != v0_1) {
                                                        v1_7 = v14_8;
                                                        v14_10 = v15_15;
                                                        v15_1 = v2_6;
                                                        v2_7 = v1_3;
                                                        int v15_17 = ((Boolean) v15_1).booleanValue();
                                                        v4.a = v2_7;
                                                        v4.b = 0;
                                                        v4.d = v14_10;
                                                        v4.e = v15_17;
                                                        v4.h = 9;
                                                        Object v1_9 = v2_7.s(v1_7, v4);
                                                        if (v1_9 != v0_1) {
                                                            v1_10 = v14_10;
                                                            v14_9 = v15_17;
                                                            v15_1 = v1_9;
                                                            int v15_18 = ((String) v15_1);
                                                            com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                            v4.a = v15_18;
                                                            v4.d = v1_10;
                                                            v4.e = v14_9;
                                                            v4.h = 10;
                                                            if (v2_7.n(1000, v4) != v0_1) {
                                                                v0_3 = v1_10;
                                                                v1_8 = v15_18;
                                                                if ((v0_3 == null) && ((v14_9 == null) && (!android.text.TextUtils.isEmpty(v1_8)))) {
                                                                    return "失败";
                                                                } else {
                                                                    return "";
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
                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                return "没找到作品点击";
                                            }
                                        } else {
                                            com.yunke.helper.ui.windows.Windows.a.d0(0);
                                            v4.a = v2_0;
                                            v4.b = p14;
                                            v4.c = v14_7;
                                            v4.h = 4;
                                            if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a.n(1000, v4) != v0_1) {
                                                Object v1_4 = v14_7;
                                                v14_8 = v1_1;
                                                int v15_10 = v2_0;
                                                v4.a = v15_10;
                                                v4.b = v14_8;
                                                v4.c = 0;
                                                v4.h = 5;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 2, 0) != v0_1) {
                                                    v1_3 = v15_10;
                                                    v4.a = v1_3;
                                                    v4.b = v14_8;
                                                    v4.h = 6;
                                                    if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a.n(1500, v4) != v0_1) {
                                                        v15_5 = kotlin.Unit.INSTANCE;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        String v14_16 = v14_2.element;
                                        int v15_20 = new StringBuilder();
                                        v15_20.append("列表数量不够from===");
                                        v15_20.append(v14_16);
                                        v15_20.append("---");
                                        v15_20.append(v5_8);
                                        return v15_20.toString();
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
                } else {
                }
            case 1:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_18 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_18 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 3:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_18 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                v14_7 = ((com.yunke.rpa.uni.UiObject) v4.c);
                v1_1 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v2_0 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 5:
                v14_8 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 6:
                v14_8 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 7:
                v14_8 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 8:
                v14_10 = v4.d;
                v1_7 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v2_7 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 9:
                v14_9 = v4.e;
                v1_10 = v4.d;
                v2_7 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 10:
                v14_9 = v4.e;
                v0_3 = v4.d;
                v1_8 = ((String) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object r(com.yunke.common.net.entity.TaskEntity p17, kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$m)) {
            v2_1 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$m(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$m) p18);
            String v3_9 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$m) p18).e;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$m) p18).e = (v3_9 - -2147483648);
            }
        }
        String v3_10;
        Boolean v1_1;
        String v3_7;
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$m v6 = v2_1;
        Boolean v1_6 = v6.c;
        String v2_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_4 = v6.e;
        kotlin.Unit v14 = 0;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_6);
            Boolean v1_17 = p17.getWaterArmyConfig().getIsCollect();
            if ((v1_17 == null) || (v1_17.intValue() != 0)) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备收藏作品");
                Boolean v1_25 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("未选中，收藏").w0(1);
                v6.a = this;
                v6.e = 1;
                v1_6 = v1_25.l0(1500, v6);
                if (v1_6 != v2_5) {
                    v3_7 = this;
                    Boolean v1_26 = ((com.yunke.rpa.uni.UiObject) v1_6);
                    if (v1_26 == null) {
                        v1_1 = 0;
                        if (v1_1 == null) {
                            Boolean v1_5 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("已选中，收藏").w0(1);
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
                v3_7 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v6.a);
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

    public final Object s(com.yunke.common.net.entity.TaskEntity p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$n)) {
            v0_3 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$n(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$n) p15);
            com.yunke.rpa.uni.UiObject v1_12 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$n) p15).e;
            if ((v1_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$n) p15).e = (v1_12 - -2147483648);
            }
        }
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$n v4 = v0_3;
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript v12;
        com.yunke.rpa.uni.UiObject v1_9;
        Object v15_4 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v8 = 0;
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                Object v15_13 = p14.getWaterArmyConfig().getIsComment();
                if ((v15_13 == null) || (v15_13.intValue() != 0)) {
                    if (!android.text.TextUtils.isEmpty(p14.getWaterArmyConfig().getCommentContent())) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备评论作品");
                        Object v15_22 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                        v4.a = this;
                        v4.b = p14;
                        v4.e = 1;
                        v15_4 = v15_22.l0(2000, v4);
                        if (v15_4 != v0_1) {
                            v12 = this;
                            com.yunke.rpa.uni.UiObject v1_15 = ((com.yunke.rpa.uni.UiObject) v15_4);
                            if (v1_15 == null) {
                                v4.a = p14;
                                v4.b = 0;
                                v4.e = 3;
                                if (v12.n(1000, v4) != v0_1) {
                                    Object v15_3 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                    v4.a = p14;
                                    v4.e = 4;
                                    v15_4 = v15_3.l0(2000, v4);
                                    if (v15_4 != v0_1) {
                                        Object v15_5 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                        if (v15_5 == null) {
                                        } else {
                                            String v14_2 = p14.getWaterArmyConfig().getCommentContent();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_2, "taskConfig.waterArmyConfig.commentContent");
                                            v15_5.K0(v14_2, 0);
                                            v4.a = 0;
                                            v4.e = 5;
                                            if (com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript.a.n(1500, v4) != v0_1) {
                                                String v14_8 = com.yunke.rpa.api.By.a.q("TextView").n0("发送").w0(1);
                                                v4.e = 6;
                                                v15_4 = v14_8.l0(2000, v4);
                                                if (v15_4 != v0_1) {
                                                    com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                                    if (v1_6 != null) {
                                                        v4.e = 7;
                                                        if (com.yunke.rpa.uni.UiObject.B(v1_6, 0, 0, v4, 2, 0) != v0_1) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论作品完成");
                                                            v8 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    } else {
                                                        return "没找到发送按钮";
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
                                } else {
                                    return v0_1;
                                }
                            } else {
                                v4.a = v12;
                                v4.b = p14;
                                v4.e = 2;
                                if (com.yunke.rpa.uni.UiObject.B(v1_15, 0, 0, v4, 2, 0) != v0_1) {
                                    v1_9 = v12;
                                    v12 = v1_9;
                                } else {
                                    return v0_1;
                                }
                            }
                        } else {
                            return v0_1;
                        }
                    } else {
                        return "没有评论内容";
                    }
                } else {
                    return "不需要评论";
                }
            case 1:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                com.yunke.rpa.uni.UiObject v1_11 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                v12 = v1_11;
                break;
            case 2:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.b);
                v1_9 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 4:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v8 != null) {
            return "";
        } else {
            return "没找到输入框";
        }
    }

    public final Object t(com.yunke.common.net.entity.TaskEntity p17, kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$o)) {
            v2_1 = new com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$o(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$o) p18);
            String v3_9 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$o) p18).e;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$o) p18).e = (v3_9 - -2147483648);
            }
        }
        Boolean v1_1;
        String v3_10;
        String v3_7;
        com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript$o v6 = v2_1;
        Boolean v1_6 = v6.c;
        String v2_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_4 = v6.e;
        kotlin.Unit v14 = 0;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v1_6);
            Boolean v1_17 = p17.getWaterArmyConfig().getIsLike();
            if ((v1_17 == null) || (v1_17.intValue() != 0)) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备点赞作品");
                Boolean v1_25 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("未点赞").w0(1);
                v6.a = this;
                v6.e = 1;
                v1_6 = v1_25.l0(1500, v6);
                if (v1_6 != v2_5) {
                    v3_7 = this;
                    Boolean v1_26 = ((com.yunke.rpa.uni.UiObject) v1_6);
                    if (v1_26 == null) {
                        v1_1 = 0;
                        if (v1_1 == null) {
                            Boolean v1_5 = com.yunke.rpa.api.By.a.q("android.widget.LinearLayout").z("已点赞，喜欢").w0(1);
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
                v3_7 = ((com.yunke.helper.script.socialMedia.TiktokSocialMediaSendScript) v6.a);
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
