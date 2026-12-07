package com.yunke.helper.script.tiktok;
public final class TokerTiktokVideoScript extends com.yunke.helper.newScript.core.BaseScript {
    public static final int m = 8;
    private final com.yunke.repository.model.TiktokTaskConfigModel e;
    private final String f;
    private final boolean g;
    private final boolean h;
    private final com.yunke.repository.db.table.AppInstanceModel i;
    private final String j;
    private final com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState k;
    private final java.util.List l;

    static TokerTiktokVideoScript()
    {
        return;
    }

    public TokerTiktokVideoScript(com.yunke.repository.model.TiktokTaskConfigModel p47, String p48, boolean p49, boolean p50, com.yunke.repository.db.table.AppInstanceModel p51)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "taskKey");
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v0_1 = ;
v0_1.e = p47;
        v0_1.f = p48;
        v0_1.g = p49;
        v0_1.h = p50;
        v0_1.i = p51;
        v0_1.j = "抖音视频拓客";
        v0_1.k = new com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 31, 0);
        String v5 = "拒绝";
        String v7 = "暂不公开";
        String v9 = "以后再说";
        String v11 = "知道了";
        String v13 = "仅在使用该应用时允许";
        v0_1.l = kotlin.collections.CollectionsKt.listOf(new String[] {"同意", "本次使用允许"}));
        return;
    }

    public synthetic TokerTiktokVideoScript(com.yunke.repository.model.TiktokTaskConfigModel p7, String p8, boolean p9, boolean p10, com.yunke.repository.db.table.AppInstanceModel p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 2) != 0) {
            p8 = "";
        }
        boolean v3;
        if ((p12 & 4) == 0) {
            v3 = p9;
        } else {
            v3 = 0;
        }
        boolean v4;
        if ((p12 & 8) == 0) {
            v4 = p10;
        } else {
            v4 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        this(p7, p8, v3, v4, p11);
        return;
    }

    private final boolean A0(int p5, String p6)
    {
        if (p5 != -1) {
            if (p6.length() != 0) {
                long v1_1 = com.blankj.utilcode.util.p1.Y(com.blankj.utilcode.util.p1.M(), p6, 86400000);
                if (p5 <= 5) {
                    if (p5 != 0) {
                        if (p5 != 1) {
                            if (p5 != 2) {
                                if (p5 != 3) {
                                    return 1;
                                } else {
                                    if (v1_1 >= 91) {
                                        return 0;
                                    } else {
                                        return 1;
                                    }
                                }
                            } else {
                                if (v1_1 >= 31) {
                                    return 0;
                                } else {
                                    return 1;
                                }
                            }
                        } else {
                            if (v1_1 >= 16) {
                                return 0;
                            } else {
                                return 1;
                            }
                        }
                    } else {
                        if (v1_1 >= 8) {
                            return 0;
                        } else {
                            return 1;
                        }
                    }
                } else {
                    if (v1_1 >= ((long) p5)) {
                        return 0;
                    } else {
                        return 1;
                    }
                }
            } else {
                if (p5 != -1) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            return 1;
        }
    }

    private final Object B0(com.yunke.repository.model.TokerExecuteVideoModel p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e)) {
            v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e) p19);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v3_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e) p19).f;
            if ((v3_25 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e) p19).f = (v3_25 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e v6 = v2_1;
        String v16;
        int v7_0;
        int v4_9;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v3_23;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v3_10;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v3_1;
        void v11_5;
        int v7_8;
        Object v1_2 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v16 = "";
                this.k.c1(System.currentTimeMillis());
                Object v1_54 = com.yunke.rpa.api.By.a.S0("直播间").w0(1);
                v6.a = this;
                v3_23 = p18;
                v6.b = p18;
                v6.f = 1;
                v1_2 = v1_54.l0(1500, v6);
                if (v1_2 != v2_2) {
                    v11_5 = this;
                    if (((com.yunke.rpa.uni.UiObject) v1_2) == null) {
                        Object v1_60 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1);
                        v6.a = v11_5;
                        v6.b = v3_23;
                        v6.f = 3;
                        v1_2 = v1_60.l0(1500, v6);
                        if (v1_2 != v2_2) {
                            v7_8 = v11_5;
                            Object v1_61 = ((com.yunke.rpa.uni.UiObject) v1_2);
                            if (v1_61 != null) {
                                Object v1_1 = v1_61.Q0();
                                if (kotlin.text.StringsKt.contains$default(v1_1, "@", 0, 2, 0)) {
                                    v1_1 = v1_1.substring(1);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "this as java.lang.String).substring(startIndex)");
                                }
                                int v4_2 = new StringBuilder();
                                v4_2.append("进入");
                                v4_2.append(v1_1);
                                v4_2.append("的视频");
                                v7_0 = v7_8.d1(v4_2.toString());
                                v3_23.setAuthor(v1_1);
                                int v4_7 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/desc").m("TextView").w0(1);
                                v6.a = v7_0;
                                v6.b = v3_23;
                                v6.c = v1_1;
                                v6.f = 5;
                                int v4_8 = v4_7.l0(1000, v6);
                                if (v4_8 != v2_2) {
                                    v3_1 = v1_1;
                                    v1_2 = v4_8;
                                    v4_9 = v3_23;
                                    Object v1_4;
                                    void v11_2 = v7_0;
                                    Object v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                    if (v1_3 == null) {
                                        v1_4 = v16;
                                    } else {
                                        v1_4 = v1_3.Q0();
                                        if (v1_4 == null) {
                                        }
                                    }
                                    if (!kotlin.text.StringsKt.contains$default(v1_4, "广告", 0, 2, 0)) {
                                        if (v1_4.length() == 0) {
                                            v1_4 = "暂无标题内容";
                                        }
                                        v4_9.setTitle(v1_4);
                                        int v4_11 = new StringBuilder();
                                        v4_11.append(v3_1);
                                        v4_11.append(v1_4);
                                        Object v1_5 = v4_11.toString();
                                        v11_2.k.b1(v3_1);
                                        if (!v11_2.k.m0().contains(v1_5)) {
                                            v11_2.k.c(v1_5);
                                            v11_2.k.X0(v1_5);
                                            v11_2.k.U0(0);
                                            com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v3_9 = com.yunke.rpa.api.By.a.q("TextView").z("发布时间：").w0(1);
                                            v6.a = v11_2;
                                            v6.b = 0;
                                            v6.c = 0;
                                            v6.f = 8;
                                            v1_2 = com.yunke.rpa.uni.BySelector.m0(v3_9, 0, v6, 1, 0);
                                            if (v1_2 != v2_2) {
                                                v3_10 = v11_2;
                                                Object v1_12;
                                                Object v1_11 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                if (v1_11 == null) {
                                                    v1_12 = v16;
                                                } else {
                                                    v1_12 = v1_11.Q0();
                                                    if (v1_12 == null) {
                                                    }
                                                }
                                                String v12_0;
                                                if (!kotlin.text.StringsKt.contains$default(v1_12, " · ", 0, 2, 0)) {
                                                    v12_0 = v16;
                                                } else {
                                                    Object v1_13 = v1_12.substring(3);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "this as java.lang.String).substring(startIndex)");
                                                    v12_0 = com.yunke.common.util.DateUtils.a.b(v1_13);
                                                }
                                                if ((v12_0.length() != 0) || (v3_10.e.getPublicationDay() == -1)) {
                                                    if (v3_10.A0(v3_10.e.getPublicationDay(), v12_0)) {
                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                    } else {
                                                        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v3_11 = v3_10.d1("视频时间不匹配，准备匹配下一条视频");
                                                        v6.a = 0;
                                                        v6.f = 10;
                                                        if (v3_11.i1(v6) != v2_2) {
                                                            return new com.yunke.helper.newScript.core.StepResult$Skip("时间不匹配");
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    v6.a = 0;
                                                    v6.f = 9;
                                                    if (v3_10.i1(v6) != v2_2) {
                                                        return new com.yunke.helper.newScript.core.StepResult$Skip("无法获取发布时间");
                                                    } else {
                                                        return v2_2;
                                                    }
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_5, v11_2.k.e0())) {
                                                v11_2.k.U0(0);
                                            } else {
                                                com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v3_16 = v11_2.k;
                                                v3_16.U0((v3_16.b0() + 1));
                                                if (v11_2.k.b0() > 10) {
                                                    v11_2.k.J0(1);
                                                    return new com.yunke.helper.newScript.core.StepResult$Failed("连续遇到相同视频");
                                                }
                                            }
                                            v11_2.k.X0(v1_5);
                                            v6.a = 0;
                                            v6.b = 0;
                                            v6.c = 0;
                                            v6.f = 7;
                                            if (v11_2.i1(v6) != v2_2) {
                                                return new com.yunke.helper.newScript.core.StepResult$Skip("已浏览过的视频");
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        void v11_3 = v11_2.d1("出现广告准备匹配下一条视频");
                                        v6.a = 0;
                                        v6.b = 0;
                                        v6.c = 0;
                                        v6.f = 6;
                                        if (v11_3.i1(v6) != v2_2) {
                                            return new com.yunke.helper.newScript.core.StepResult$Skip("跳过广告视频");
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                v6.a = 0;
                                v6.b = 0;
                                v6.f = 4;
                                if (v7_8.i1(v6) != v2_2) {
                                    return new com.yunke.helper.newScript.core.StepResult$Skip("未找到视频标题");
                                } else {
                                    return v2_2;
                                }
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        void v11_4 = v11_5.d1("出现直播间准备匹配下一条视频");
                        v6.a = 0;
                        v6.b = 0;
                        v6.f = 2;
                        if (v11_4.i1(v6) != v2_2) {
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_23 = ((com.yunke.repository.model.TokerExecuteVideoModel) v6.b);
                int v14_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v16 = "";
                v11_5 = v14_2;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_23 = ((com.yunke.repository.model.TokerExecuteVideoModel) v6.b);
                v7_8 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v16 = "";
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return new com.yunke.helper.newScript.core.StepResult$Skip("未找到视频标题");
            case 5:
                v3_1 = ((String) v6.c);
                v4_9 = ((com.yunke.repository.model.TokerExecuteVideoModel) v6.b);
                v7_0 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v16 = "";
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return new com.yunke.helper.newScript.core.StepResult$Skip("跳过广告视频");
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return new com.yunke.helper.newScript.core.StepResult$Skip("已浏览过的视频");
            case 8:
                v3_10 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v16 = "";
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return new com.yunke.helper.newScript.core.StepResult$Skip("无法获取发布时间");
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return new com.yunke.helper.newScript.core.StepResult$Skip("时间不匹配");
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return new com.yunke.helper.newScript.core.StepResult$Skip("跳过直播间");
    }

    private final Object C0(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$q)) {
            v0_2 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$q(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$q) p11);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$q) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$q) p11).f = (v1_2 - -2147483648);
            }
        }
        Boolean v11_7;
        int v2_3;
        Boolean v7_0;
        Boolean v7_1;
        int v2_1;
        void v8_1;
        Boolean v11_2 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.f;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            Boolean v11_4 = com.yunke.helper.script.tiktok.TokerTiktokNodes.a.g();
            v0_2.a = this;
            v0_2.f = 1;
            v11_2 = v11_4.b(v0_2);
            if (v11_2 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v11_2).booleanValue()) {
                    v11_7 = 5;
                    v7_0 = 0;
                    if (v7_0 >= v11_7) {
                        v2_1.d1("未能恢复到视频播放页");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        com.yunke.rpa.api.By.a.f();
                        v0_2.a = v2_1;
                        v0_2.b = v11_7;
                        v0_2.c = v7_0;
                        v0_2.f = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1200, v0_2) != v1_1) {
                            v8_1 = v2_1;
                            v2_3 = v7_0;
                            v7_1 = v11_7;
                            Boolean v11_17 = com.yunke.helper.script.tiktok.TokerTiktokNodes.a.g();
                            v0_2.a = v8_1;
                            v0_2.b = v7_1;
                            v0_2.c = v2_3;
                            v0_2.f = 3;
                            v11_2 = v11_17.b(v0_2);
                            if (v11_2 == v1_1) {
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v2_0 == 2) {
                    v2_3 = v0_2.c;
                    v7_1 = v0_2.b;
                    v8_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_2);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_3 = v0_2.c;
                        v7_1 = v0_2.b;
                        v8_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v11_2);
                        if (!((Boolean) v11_2).booleanValue()) {
                            v7_0 = (v2_3 + 1);
                            v11_7 = v7_1;
                            v2_1 = v8_1;
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object D0(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$r)) {
            v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$r(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$r) p18);
            com.yunke.helper.newScript.core.StepResult$Failed v3_11 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$r) p18).e;
            if ((v3_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$r) p18).e = (v3_11 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Failed v3_1;
        com.yunke.helper.newScript.core.StepResult$Failed v3_9;
        String v2_4;
        Object v1_5;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$r v6 = v2_1;
        Object v1_10 = v6.c;
        String v2_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.core.StepResult$Failed v3_7 = v6.e;
        if (v3_7 == null) {
            kotlin.ResultKt.throwOnFailure(v1_10);
            Object v1_15 = com.yunke.rpa.api.By.a.q("HorizontalScrollView");
            v6.a = this;
            v6.e = 1;
            v1_10 = v1_15.l0(2000, v6);
            if (v1_10 != v2_7) {
                v3_9 = this;
                Object v1_16 = ((com.yunke.rpa.uni.UiObject) v1_10);
                if (v1_16 != null) {
                    Object v1_17 = v1_16.N(com.yunke.rpa.api.By.a.R0("视频"));
                    if (v1_17 != null) {
                        Object v1_18 = v1_17.u0();
                        if (v1_18 != null) {
                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v1_18, 0, 0, 2, 0));
                        }
                    }
                    v6.a = v3_9;
                    v6.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(5000, v6) != v2_7) {
                        if (!v3_9.y0()) {
                            Object v1_25 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager");
                            v6.a = v3_9;
                            v6.e = 3;
                            v1_10 = v1_25.l0(3000, v6);
                            if (v1_10 != v2_7) {
                                Object v1_28 = ((com.yunke.rpa.uni.UiObject) v1_10);
                                if (v1_28 != null) {
                                    Object v1_3;
                                    Object v1_1 = v1_28.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                    int v9_1 = v1_1.size();
                                    if (v9_1 == 1) {
                                        v1_3 = ((com.yunke.rpa.uni.UiObject) v1_1.get(0));
                                    } else {
                                        if (v9_1 == 2) {
                                            v1_3 = ((com.yunke.rpa.uni.UiObject) v1_1.get(1));
                                        } else {
                                            v1_3 = 0;
                                        }
                                    }
                                    if (v1_3 != null) {
                                        if (v1_3.q().size() > 0) {
                                            v6.a = v3_9;
                                            v6.b = v1_3;
                                            v6.e = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_7) {
                                                v3_1 = v1_3;
                                                v1_5 = v3_9;
                                                com.yunke.helper.newScript.core.StepResult$Failed v3_5 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v3_1.q()));
                                                if (v3_5 == null) {
                                                    v1_5.x("点击第一个视频");
                                                } else {
                                                    v6.a = v1_5;
                                                    v6.b = 0;
                                                    v6.e = 5;
                                                    if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 3, 0) != v2_7) {
                                                        v2_4 = v1_5;
                                                        v1_5 = v2_4;
                                                    } else {
                                                        return v2_7;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        return new com.yunke.helper.newScript.core.StepResult$Failed("未找到视频列表容器");
                                    }
                                } else {
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到视频列表");
                                }
                            }
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                        }
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到导航栏");
                }
            }
        } else {
            if (v3_7 == 1) {
                v3_9 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
            } else {
                if (v3_7 == 2) {
                    v3_9 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                    kotlin.ResultKt.throwOnFailure(v1_10);
                } else {
                    if (v3_7 == 3) {
                        v3_9 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                        kotlin.ResultKt.throwOnFailure(v1_10);
                    } else {
                        if (v3_7 == 4) {
                            v3_1 = ((com.yunke.rpa.uni.UiObject) v6.b);
                            Object v4_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                            kotlin.ResultKt.throwOnFailure(v1_10);
                            v1_5 = v4_2;
                        } else {
                            if (v3_7 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v2_4 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                                kotlin.ResultKt.throwOnFailure(v1_10);
                            }
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object E0(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$s)) {
            v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$s(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$s) p18);
            int v3_27 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$s) p18).g;
            if ((v3_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$s) p18).g = (v3_27 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$s v6_0 = v2_1;
        int v3_19;
        int v4_11;
        int v3_2;
        int v5_10;
        int v3_25;
        int v1_27;
        int v5_2;
        int v9_0;
        int v3_31;
        int v3_14;
        int v1_8 = v6_0.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_8);
                v6_0.a = this;
                v6_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                    v3_31 = this;
                    v3_25 = v3_31.d1("正在进入搜索频道，请稍等...");
                    com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
                    if (v3_25.i != null) {
                        v6_0.a = v3_25;
                        v6_0.g = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", v3_25.i.getIndex());
                            v6_0.a = v3_25;
                            v6_0.g = 4;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                if (!v3_25.y0()) {
                                    int v1_7 = com.yunke.rpa.api.By.a.q("EditText").r(1);
                                    v6_0.a = v3_25;
                                    v6_0.g = 5;
                                    v1_8 = v1_7.l0(5000, v6_0);
                                    if (v1_8 != v2_2) {
                                        v5_2 = v3_25;
                                        v3_2 = ((com.yunke.rpa.uni.UiObject) v1_8);
                                        if (v3_2 != 0) {
                                            v3_2.s();
                                            v6_0.a = v5_2;
                                            v6_0.b = v3_2;
                                            v6_0.g = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                v3_2.K0(v5_2.e.getIndustry(), 0);
                                                int v1_14 = v5_2.e.getIndustry();
                                                int v3_4 = new StringBuilder();
                                                v3_4.append("开始查找");
                                                v3_4.append(v1_14);
                                                v3_4.append("相关视频，请稍等...");
                                                int v5_3 = v5_2.d1(v3_4.toString());
                                                int v1_20 = com.yunke.rpa.api.By.a.q("TextView").n0("搜索").w0(1);
                                                v6_0.a = v5_3;
                                                v6_0.b = 0;
                                                v6_0.g = 7;
                                                v1_8 = v1_20.l0(3000, v6_0);
                                                if (v1_8 != v2_2) {
                                                    v9_0 = v5_3;
                                                    int v1_21 = ((com.yunke.rpa.uni.UiObject) v1_8);
                                                    if (v1_21 != 0) {
                                                        int v10_0 = (v1_21.l().left + ((v1_21.l().right - v1_21.l().left) / 2));
                                                        v3_14 = (v1_21.l().top + ((v1_21.l().bottom - v1_21.l().top) / 2));
                                                        int v1_23 = com.yunke.rpa.api.By.a.y(v1_21.unwrap());
                                                        if (v1_23 == 0) {
                                                            v4_11 = v10_0;
                                                            v6_0.a = v9_0;
                                                            v6_0.c = v4_11;
                                                            v6_0.d = v3_14;
                                                            v6_0.g = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                v1_27 = v9_0;
                                                                int v5_11 = v3_14;
                                                                v6_0.a = v1_27;
                                                                v6_0.g = 10;
                                                                int v8_1 = v6_0;
                                                                v6_0 = v8_1;
                                                                if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_11, v5_11, 0, 0, v8_1, 8, 0) != v2_2) {
                                                                    v3_19 = v1_27;
                                                                    v3_19.x("点击了搜索按钮");
                                                                    v3_19.d1("准备查找相关视频");
                                                                    v6_0.a = 0;
                                                                    v6_0.g = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(5000, v6_0) != v2_2) {
                                                                        return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                    } else {
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            v6_0.a = v9_0;
                                                            v6_0.c = v10_0;
                                                            v6_0.d = v3_14;
                                                            v6_0.g = 8;
                                                            if (com.yunke.rpa.uni.UiObject.B(v1_23, 0, 0, v6_0, 3, 0) != v2_2) {
                                                                v5_10 = v9_0;
                                                                v4_11 = v10_0;
                                                                v9_0 = v5_10;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        return new com.yunke.helper.newScript.core.StepResult$Failed("未找到搜索按钮");
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return new com.yunke.helper.newScript.core.StepResult$Failed("未找到搜索输入框");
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
                        v6_0.a = v3_25;
                        v6_0.g = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                            com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", 0);
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v3_31 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 2:
                v3_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 3:
                v3_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 4:
                v3_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 5:
                v3_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 6:
                v3_2 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v5_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 7:
                int v3_22 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v9_0 = v3_22;
                break;
            case 8:
                v3_14 = v6_0.d;
                v4_11 = v6_0.c;
                v5_10 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 9:
                v3_14 = v6_0.d;
                v4_11 = v6_0.c;
                int v5_13 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v1_27 = v5_13;
                break;
            case 10:
                v3_19 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_8);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    private final Object F0(com.yunke.rpa.uni.UiObject p23, String p24, com.yunke.repository.model.TokerExecuteUserModel p25, kotlin.coroutines.Continuation p26)
    {
        int v3_1;
        if (!(p26 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$t)) {
            v3_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$t(this, p26);
        } else {
            v3_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$t) p26);
            String v4_13 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$t) p26).i;
            if ((v4_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$t) p26).i = (v4_13 - -2147483648);
            }
        }
        IllegalStateException v5_2;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v7_1;
        int v3_2;
        void v11_4;
        java.util.List v1_4;
        java.util.List v1_25;
        com.yunke.repository.model.TokerExecuteUserModel v6_0;
        IllegalStateException v5_4;
        String v4_0;
        void v11_1;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_2;
        IllegalStateException v5_0;
        String v12_0;
        String v13_2;
        com.yunke.repository.model.TokerExecuteUserModel v6_2;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v7_0;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_6 = v3_1.g;
        String v4_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        IllegalStateException v5_3 = v3_1.i;
        if (v5_3 == null) {
            kotlin.ResultKt.throwOnFailure(v2_6);
            okhttp3.MediaType v14_3 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
            v14_3.setTiktokId(p24);
            v14_3.setCreateTime(new java.util.Date());
            void v0_1 = this.n1(0);
            v3_1.a = v0_1;
            v3_1.b = p23;
            v3_1.c = p24;
            v5_4 = p25;
            v3_1.d = p25;
            v3_1.e = v14_3;
            v3_1.i = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, v3_1) != v4_3) {
                v13_2 = v0_1;
                v11_4 = p24;
                v12_0 = p23;
                v1_25 = v14_3;
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_38 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v2_38);
                v3_1.a = v13_2;
                v3_1.b = v12_0;
                v3_1.c = v11_4;
                v3_1.d = v5_4;
                v3_1.e = v1_25;
                v3_1.f = v2_38;
                v3_1.i = 2;
                if (kotlinx.coroutines.DelayKt.delay(1500, v3_1) != v4_3) {
                    v6_2 = v5_4;
                    v7_0 = v11_4;
                    v11_1 = v13_2;
                    v5_2 = v1_25;
                    v1_4 = v2_38;
                    v2_2 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v1_4);
                    if (v2_2 == null) {
                        v3_1.a = v11_1;
                        v3_1.b = v12_0;
                        v3_1.c = v7_0;
                        v3_1.d = v6_2;
                        v3_1.e = v5_2;
                        v3_1.f = v1_4;
                        v3_1.i = 3;
                        if (kotlinx.coroutines.DelayKt.delay(3500, v3_1) != v4_3) {
                            v4_0 = v5_2;
                            v5_0 = v6_2;
                            v6_0 = v7_0;
                            v3_2 = v11_1;
                            v7_1 = v12_0;
                            v2_2 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v1_4);
                            v11_1 = v3_2;
                            v12_0 = v7_1;
                            v7_0 = v6_0;
                            v6_2 = v5_0;
                            v5_2 = v4_0;
                        } else {
                            return v4_3;
                        }
                    }
                }
            }
        } else {
            if (v5_3 == 1) {
                v1_25 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v3_1.e);
                v5_4 = ((com.yunke.repository.model.TokerExecuteUserModel) v3_1.d);
                v11_4 = ((String) v3_1.c);
                v12_0 = ((com.yunke.rpa.uni.UiObject) v3_1.b);
                v13_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_6);
            } else {
                if (v5_3 == 2) {
                    v1_4 = ((java.io.File) v3_1.f);
                    v5_2 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v3_1.e);
                    v6_2 = ((com.yunke.repository.model.TokerExecuteUserModel) v3_1.d);
                    v7_0 = ((String) v3_1.c);
                    String v9_1 = ((com.yunke.rpa.uni.UiObject) v3_1.b);
                    v11_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_6);
                    v12_0 = v9_1;
                } else {
                    if (v5_3 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_4 = ((java.io.File) v3_1.f);
                        v4_0 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v3_1.e);
                        v5_0 = ((com.yunke.repository.model.TokerExecuteUserModel) v3_1.d);
                        v6_0 = ((String) v3_1.c);
                        v7_1 = ((com.yunke.rpa.uni.UiObject) v3_1.b);
                        v3_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v3_1.a);
                        kotlin.ResultKt.throwOnFailure(v2_6);
                    }
                }
            }
        }
        void v11_2 = v11_1.n1(1);
        if ((v2_2 != null) && (v5_2.getTiktokId().length() > 0)) {
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_10;
            java.util.List v1_8 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
            String v4_5 = new StringBuilder();
            v4_5.append(v1_8);
            v4_5.append(java.io.File.separator);
            v4_5.append("tiktok");
            java.util.List v1_10 = v4_5.toString();
            com.blankj.utilcode.util.h0.l(v1_10);
            String v4_7 = new StringBuilder();
            v4_7.append(v7_0);
            v4_7.append(".webp");
            int v3_7 = new java.io.File(v1_10, v4_7.toString());
            java.util.List v1_14 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v2_2, v12_0.l().left, v12_0.l().top, v12_0.l().width(), v12_0.l().height()));
            if (android.os.Build$VERSION.SDK_INT < 30) {
                v2_10 = android.graphics.Bitmap$CompressFormat.WEBP;
            } else {
                v2_10 = com.yunke.helper.script.i.a();
            }
            if (com.blankj.utilcode.util.l0.u0(v1_14, v3_7, v2_10)) {
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_26;
                java.util.List v1_16 = v3_7.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "avatarFile.absolutePath");
                v5_2.setImgPath(v1_16);
                java.util.List v1_17 = com.yunke.repository.db.AppDB.Companion;
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_12 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "mContext");
                v1_17.get(v2_12).getAppAvatarDao().insertAvatar(v5_2);
                v11_2.k.l0().add(v5_2);
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_23 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v3_7.getName(), okhttp3.RequestBody.Companion.create(v3_7, okhttp3.MediaType.Companion.parse("*/*")))).execute().body());
                if (v2_23 == null) {
                    v2_26 = 0;
                } else {
                    com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_25 = ((com.yunke.common.net.entity.FileEntity) v2_23.getData());
                    if (v2_25 == null) {
                    } else {
                        v2_26 = v2_25.getFilePath();
                    }
                }
                if (v2_26 == null) {
                    v2_26 = "";
                }
                if (v2_26.length() > 0) {
                    v6_2.setAvatar(v2_26);
                    v5_2.setUrl(v2_26);
                    v5_2.setUploadTime(new java.util.Date());
                    com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u v2_29 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_29, "mContext");
                    v1_17.get(v2_29).getAppAvatarDao().updateAvatar(v5_2);
                    kotlin.collections.CollectionsKt.removeAll(v11_2.k.l0(), new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$u(v7_0));
                    v11_2.k.l0().add(v5_2);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object G0(com.yunke.repository.model.TokerContactsModel p21, kotlin.coroutines.Continuation p22)
    {
        com.yunke.rpa.uni.BySelector v1_1;
        if (!(p22 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$v)) {
            v1_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$v(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$v) p22);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript v2_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$v) p22).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$v) p22).g = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$v v6 = v1_1;
        Object v3_7;
        com.yunke.rpa.uni.BySelector v1_3;
        Object v3_21;
        int v5_10;
        Object v3_8;
        int v5_11;
        Object v3_9;
        com.yunke.rpa.uni.UiObject v10_2;
        com.yunke.rpa.uni.BySelector v4_7;
        Object v0_17;
        Object v3_6;
        int v7_1;
        Object v0_1 = v6.e;
        com.yunke.rpa.uni.BySelector v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v9 = "女";
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                Object v3_23 = com.yunke.rpa.api.By.a.q("TextView").n0("获赞");
                v0_17 = p21;
                v6.a = p21;
                v6.g = 1;
                v3_21 = com.yunke.rpa.uni.BySelector.m0(v3_23, 0, v6, 1, 0);
                if (v3_21 != v1_2) {
                    Object v3_1;
                    Object v3_24 = ((com.yunke.rpa.uni.UiObject) v3_21);
                    if (v3_24 == null) {
                        v3_1 = 0;
                    } else {
                        Object v3_25 = v3_24.u0();
                        if (v3_25 == null) {
                        } else {
                            Object v3_0 = v3_25.u0();
                            if (v3_0 == null) {
                            } else {
                                v3_1 = v3_0.I(com.yunke.rpa.api.By.a.q("TextView"));
                            }
                        }
                    }
                    if ((v3_1 != null) && (v3_1.size() == 6)) {
                        int v5_1 = v3_1.size();
                        int v7_0 = 0;
                        while (v7_0 < v5_1) {
                            String v8_2 = ((com.yunke.rpa.uni.UiObject) v3_1.get(v7_0)).Q0();
                            if (v7_0 == 0) {
                                if (android.text.TextUtils.isEmpty(v8_2)) {
                                    v8_2 = "0";
                                }
                                v0_17.setLike(v8_2);
                            } else {
                                if (v7_0 == 2) {
                                    if (android.text.TextUtils.isEmpty(v8_2)) {
                                        v8_2 = "0";
                                    }
                                    v0_17.setFollowing(v8_2);
                                } else {
                                    if (v7_0 == 4) {
                                        if (android.text.TextUtils.isEmpty(v8_2)) {
                                            v8_2 = "0";
                                        }
                                        v0_17.setFollower(v8_2);
                                    }
                                }
                            }
                            v7_0++;
                        }
                    }
                    Object v3_4 = com.yunke.rpa.api.By.a.q("TextView").w("男男");
                    v6.a = v0_17;
                    v6.g = 2;
                    v7_1 = 1000;
                    Object v3_5 = v3_4.l0(1000, v6);
                    if (v3_5 != v1_2) {
                        v3_6 = v0_17;
                        v0_1 = v3_5;
                        Object v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        com.yunke.rpa.uni.BySelector v4_5 = com.yunke.rpa.api.By.a.q("TextView").w("女女");
                        v6.a = v3_6;
                        v6.b = v0_2;
                        v6.g = 3;
                        com.yunke.rpa.uni.BySelector v4_6 = v4_5.l0(v7_1, v6);
                        if (v4_6 != v1_2) {
                            v3_7 = v0_2;
                            v0_1 = v4_6;
                            v4_7 = v3_6;
                            Object v0_3 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            int v5_8 = com.yunke.rpa.api.By.a.q("TextView").z("男").x("岁");
                            v6.a = v4_7;
                            v6.b = v3_7;
                            v6.c = v0_3;
                            v6.g = 4;
                            int v5_9 = v5_8.l0(v7_1, v6);
                            if (v5_9 != v1_2) {
                                v3_8 = v0_3;
                                v0_1 = v5_9;
                                v5_10 = v3_7;
                                Object v0_4 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                com.yunke.rpa.uni.UiObject v10_0 = com.yunke.rpa.api.By.a.q("TextView").z("女").x("岁");
                                v6.a = v4_7;
                                v6.b = v5_10;
                                v6.c = v3_8;
                                v6.d = v0_4;
                                v6.g = 5;
                                com.yunke.rpa.uni.UiObject v10_1 = v10_0.l0(v7_1, v6);
                                if (v10_1 != v1_2) {
                                    v3_9 = v0_4;
                                    v0_1 = v10_1;
                                    v10_2 = v5_10;
                                    v5_11 = v3_8;
                                    if ((v5_11 == 0) && (((com.yunke.rpa.uni.UiObject) v0_1) == null)) {
                                        if ((v10_2 == null) && (v3_9 == null)) {
                                            v9 = "";
                                        } else {
                                            v9 = "男";
                                        }
                                    }
                                    if (v9.length() > 0) {
                                        v4_7.setLabels(v9);
                                    }
                                    Object v0_9 = com.yunke.rpa.api.By.a.q("TextView").r0("IP：");
                                    v6.a = v4_7;
                                    v6.b = 0;
                                    v6.c = 0;
                                    v6.d = 0;
                                    v6.g = 6;
                                    v0_1 = v0_9.l0(v7_1, v6);
                                    if (v0_1 != v1_2) {
                                        v1_3 = v4_7;
                                        Object v0_10 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                        if (v0_10 != null) {
                                            Object v0_12 = String.valueOf(v0_10.getText());
                                            Object v3_12 = v1_3.getLabels();
                                            com.yunke.rpa.uni.BySelector v4_9 = new StringBuilder();
                                            v4_9.append(v3_12);
                                            v4_9.append(",");
                                            v4_9.append(v0_12);
                                            v1_3.setLabels(v4_9.toString());
                                        }
                                        return kotlin.Unit.INSTANCE;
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
                }
            case 1:
                Object v3_20 = ((com.yunke.repository.model.TokerContactsModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_21 = v0_1;
                v0_17 = v3_20;
                break;
            case 2:
                v3_6 = ((com.yunke.repository.model.TokerContactsModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v7_1 = 1000;
                break;
            case 3:
                v3_7 = ((com.yunke.rpa.uni.UiObject) v6.b);
                int v7_7 = ((com.yunke.repository.model.TokerContactsModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_7 = v7_7;
                v7_1 = 1000;
                break;
            case 4:
                v3_8 = ((com.yunke.rpa.uni.UiObject) v6.c);
                int v7_5 = ((com.yunke.rpa.uni.UiObject) v6.b);
                String v8_6 = ((com.yunke.repository.model.TokerContactsModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_10 = v7_5;
                v4_7 = v8_6;
                v7_1 = 1000;
                break;
            case 5:
                v3_9 = ((com.yunke.rpa.uni.UiObject) v6.d);
                int v7_3 = ((com.yunke.rpa.uni.UiObject) v6.c);
                String v8_4 = ((com.yunke.rpa.uni.UiObject) v6.b);
                com.yunke.rpa.uni.UiObject v10_5 = ((com.yunke.repository.model.TokerContactsModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_11 = v7_3;
                v4_7 = v10_5;
                v10_2 = v8_4;
                v7_1 = 1000;
                break;
            case 6:
                v1_3 = ((com.yunke.repository.model.TokerContactsModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    private final Object H0(com.yunke.repository.model.TokerExecuteUserModel p13, kotlin.coroutines.Continuation p14)
    {
        int v0_14;
        if (!(p14 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$w)) {
            v0_14 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$w(this, p14);
        } else {
            v0_14 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$w) p14);
            int v1_18 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$w) p14).g;
            if ((v1_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$w) p14).g = (v1_18 - -2147483648);
            }
        }
        IllegalStateException v8_1;
        com.yunke.repository.model.TokerExecuteUserModel v2_2;
        String v13_19;
        String v13_1;
        String v13_21;
        int v0_1;
        com.yunke.repository.model.TokerExecuteUserModel v11;
        int v1_4;
        int v4_0 = v0_14;
        int v14_1 = v4_0.e;
        int v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_12 = v4_0.g;
        if (v1_12 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            int v1_17 = com.yunke.rpa.api.By.a.q("TextView").n0("获赞");
            v4_0.a = p13;
            v4_0.g = 1;
            v14_1 = com.yunke.rpa.uni.BySelector.m0(v1_17, 0, v4_0, 1, 0);
            if (v14_1 != v0_3) {
                int v14_9 = ((com.yunke.rpa.uni.UiObject) v14_1);
                int v1_21 = com.yunke.rpa.api.By.a.q("TextView").n0("朋友");
                v4_0.a = p13;
                v4_0.b = v14_9;
                v4_0.g = 2;
                int v1_22 = com.yunke.rpa.uni.BySelector.m0(v1_21, 0, v4_0, 1, 0);
                if (v1_22 != v0_3) {
                    v11 = p13;
                    v13_19 = v14_9;
                    v14_1 = v1_22;
                    int v14_10 = ((com.yunke.rpa.uni.UiObject) v14_1);
                    int v1_27 = com.yunke.rpa.api.By.a.q("TextView").n0("关注");
                    v4_0.a = v11;
                    v4_0.b = v13_19;
                    v4_0.c = v14_10;
                    v4_0.g = 3;
                    int v1_28 = com.yunke.rpa.uni.BySelector.m0(v1_27, 0, v4_0, 1, 0);
                    if (v1_28 != v0_3) {
                        v8_1 = v13_19;
                        v13_21 = v14_10;
                        v14_1 = v1_28;
                        int v14_11 = ((com.yunke.rpa.uni.UiObject) v14_1);
                        int v1_2 = com.yunke.rpa.api.By.a.q("TextView").n0("粉丝");
                        v4_0.a = v11;
                        v4_0.b = v8_1;
                        v4_0.c = v13_21;
                        v4_0.d = v14_11;
                        v4_0.g = 4;
                        int v1_3 = com.yunke.rpa.uni.BySelector.m0(v1_2, 0, v4_0, 1, 0);
                        if (v1_3 != v0_3) {
                            v0_1 = v13_21;
                            v13_1 = v14_11;
                            v14_1 = v1_3;
                            v1_4 = v8_1;
                            v2_2 = v11;
                        } else {
                            return v0_3;
                        }
                    }
                }
            }
        } else {
            if (v1_12 == 1) {
                p13 = ((com.yunke.repository.model.TokerExecuteUserModel) v4_0.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v1_12 == 2) {
                    v13_19 = ((com.yunke.rpa.uni.UiObject) v4_0.b);
                    int v1_24 = ((com.yunke.repository.model.TokerExecuteUserModel) v4_0.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                    v11 = v1_24;
                } else {
                    if (v1_12 == 3) {
                        v13_21 = ((com.yunke.rpa.uni.UiObject) v4_0.c);
                        int v1_30 = ((com.yunke.rpa.uni.UiObject) v4_0.b);
                        com.yunke.repository.model.TokerExecuteUserModel v2_12 = ((com.yunke.repository.model.TokerExecuteUserModel) v4_0.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                        v8_1 = v1_30;
                        v11 = v2_12;
                    } else {
                        if (v1_12 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v13_1 = ((com.yunke.rpa.uni.UiObject) v4_0.d);
                            v0_1 = ((com.yunke.rpa.uni.UiObject) v4_0.c);
                            v1_4 = ((com.yunke.rpa.uni.UiObject) v4_0.b);
                            v2_2 = ((com.yunke.repository.model.TokerExecuteUserModel) v4_0.a);
                            kotlin.ResultKt.throwOnFailure(v14_1);
                        }
                    }
                }
            }
        }
        int v14_3 = ((com.yunke.rpa.uni.UiObject) v14_1);
        if (v1_4 != 0) {
            int v1_6 = v1_4.u0();
            if (v1_6 != 0) {
                int v1_7 = v1_6.I(com.yunke.rpa.api.By.a.q("TextView"));
                if ((v1_7 != 0) && (v1_7.size() == 2)) {
                    v2_2.setLike(String.valueOf(((com.yunke.rpa.uni.UiObject) v1_7.get(0)).getText()));
                }
            }
        }
        if (v0_1 != 0) {
            int v0_4 = v0_1.u0();
            if (v0_4 != 0) {
                int v0_5 = v0_4.I(com.yunke.rpa.api.By.a.q("TextView"));
                if ((v0_5 != 0) && (v0_5.size() == 2)) {
                    v2_2.setFriends(String.valueOf(((com.yunke.rpa.uni.UiObject) v0_5.get(0)).getText()));
                }
            }
        }
        if (v13_1 != null) {
            String v13_5 = v13_1.u0();
            if (v13_5 != null) {
                String v13_6 = v13_5.I(com.yunke.rpa.api.By.a.q("TextView"));
                if ((v13_6 != null) && (v13_6.size() == 2)) {
                    v2_2.setFollowing(String.valueOf(((com.yunke.rpa.uni.UiObject) v13_6.get(0)).getText()));
                }
            }
        }
        if (v14_3 != 0) {
            String v13_11 = v14_3.u0();
            if (v13_11 != null) {
                String v13_12 = v13_11.I(com.yunke.rpa.api.By.a.q("TextView"));
                if ((v13_12 != null) && (v13_12.size() == 2)) {
                    v2_2.setFollower(String.valueOf(((com.yunke.rpa.uni.UiObject) v13_12.get(0)).getText()));
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final boolean I0()
    {
        return 1;
    }

    private final Object J0(com.yunke.repository.model.TokerContactsModel p14, kotlin.coroutines.Continuation p15)
    {
        void v0_9;
        if (!(p15 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$x)) {
            v0_9 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$x(this, p15);
        } else {
            v0_9 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$x) p15);
            String v1_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$x) p15).f;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$x) p15).f = (v1_6 - -2147483648);
            }
        }
        String v1_7;
        void v0_3;
        String v1_9;
        void v0_2;
        void v0_1;
        void v10_0;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$x v4 = v0_9;
        String v15_1 = v4.d;
        void v0_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_4 = v4.f;
        if (v1_4 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            String v15_16 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("关注").r(1);
            v4.a = this;
            v4.b = p14;
            v4.f = 1;
            v15_1 = v15_16.l0(1000, v4);
            if (v15_1 != v0_5) {
                v1_7 = this;
                String v15_17 = ((com.yunke.rpa.uni.UiObject) v15_1);
                int v5_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("回关").r(1);
                v4.a = v1_7;
                v4.b = p14;
                v4.c = v15_17;
                v4.f = 2;
                int v2_4 = v5_5.l0(1000, v4);
                if (v2_4 != v0_5) {
                    v10_0 = v1_7;
                    v1_9 = v15_17;
                    v15_1 = v2_4;
                    String v15_18 = ((com.yunke.rpa.uni.UiObject) v15_1);
                    if (v1_9 == null) {
                        if (v15_18 == null) {
                            String v1_14 = com.yunke.rpa.api.By.a.q("TextView").o0("已关注").r(1);
                            v4.a = v10_0;
                            v4.b = p14;
                            v4.c = 0;
                            v4.f = 5;
                            v15_1 = com.yunke.rpa.uni.BySelector.m0(v1_14, 0, v4, 1, 0);
                            if (v15_1 != v0_5) {
                                v0_1 = v10_0;
                            } else {
                                return v0_5;
                            }
                        } else {
                            if ((!v15_18.isClickable()) || (!v15_18.isEnabled())) {
                                v4.a = v10_0;
                                v4.b = p14;
                                v4.c = 0;
                                v4.f = 4;
                                if (com.yunke.rpa.uni.UiObject.B(v15_18, 0, 0, v4, 3, 0) != v0_5) {
                                    v0_2 = v10_0;
                                    v10_0 = v0_2;
                                    v10_0.d1("已回关联系人");
                                    p14.setFollow(1);
                                    String v15_9 = com.blankj.utilcode.util.p1.M();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_9, "getNowString()");
                                    p14.setFollowTime(v15_9);
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            } else {
                                v15_18.s();
                                v10_0.d1("已回关联系人");
                                p14.setFollow(1);
                                v15_9 = com.blankj.utilcode.util.p1.M();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_9, "getNowString()");
                                p14.setFollowTime(v15_9);
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        }
                    } else {
                        if ((!v1_9.isClickable()) || (!v1_9.isEnabled())) {
                            v4.a = v10_0;
                            v4.b = p14;
                            v4.c = 0;
                            v4.f = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 3, 0) != v0_5) {
                                v0_3 = v10_0;
                                v10_0 = v0_3;
                                v10_0.d1("关注联系人");
                                p14.setFollow(1);
                                String v15_7 = com.blankj.utilcode.util.p1.M();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_7, "getNowString()");
                                p14.setFollowTime(v15_7);
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        } else {
                            v1_9.s();
                            v10_0.d1("关注联系人");
                            p14.setFollow(1);
                            v15_7 = com.blankj.utilcode.util.p1.M();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_7, "getNowString()");
                            p14.setFollowTime(v15_7);
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    }
                }
            }
        } else {
            if (v1_4 == 1) {
                p14 = ((com.yunke.repository.model.TokerContactsModel) v4.b);
                v1_7 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v1_4 == 2) {
                    Boolean v14_13 = ((com.yunke.rpa.uni.UiObject) v4.c);
                    String v1_11 = ((com.yunke.repository.model.TokerContactsModel) v4.b);
                    int v2_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                    v1_9 = v14_13;
                    p14 = v1_11;
                    v10_0 = v2_6;
                } else {
                    if (v1_4 == 3) {
                        p14 = ((com.yunke.repository.model.TokerContactsModel) v4.b);
                        v0_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v15_1);
                    } else {
                        if (v1_4 == 4) {
                            p14 = ((com.yunke.repository.model.TokerContactsModel) v4.b);
                            v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v4.a);
                            kotlin.ResultKt.throwOnFailure(v15_1);
                        } else {
                            if (v1_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                p14 = ((com.yunke.repository.model.TokerContactsModel) v4.b);
                                v0_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v4.a);
                                kotlin.ResultKt.throwOnFailure(v15_1);
                            }
                        }
                    }
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v15_1) == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            v0_1.d1("已关注联系人");
            p14.setFollow(1);
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final int K0(String p15, String p16)
    {
        if (!android.text.TextUtils.isEmpty(p15)) {
            String v8 = kotlin.text.StringsKt.replace$default(p15, p16, "", 0, 4, 0);
            if (!android.text.TextUtils.isEmpty(v8)) {
                try {
                    return Integer.parseInt(kotlin.text.StringsKt.replace$default(v8, "岁", "", 0, 4, 0));
                } catch (Exception) {
                    return -1;
                }
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private final void L0(String p3)
    {
        com.yunke.common.net.d.witchNewWxz().q0(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("executeId", p3))).enqueue(new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$getAiReply$1(this));
        return;
    }

    private final void M0(String p18, String p19)
    {
        this.k.Z0("");
        this.k.a1(0);
        retrofit2.Call v1_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$getCommentContent$2 v2_1 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v2_1.setAnalysisType("5");
        v2_1.setExecuteId(this.e.getId());
        v2_1.setContent(p19);
        v2_1.setTitle(p18);
        v1_3.b(v2_1).enqueue(new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$getCommentContent$2(this));
        return;
    }

    private final Object N0(String p21, String p22, boolean p23, kotlin.coroutines.Continuation p24)
    {
        String v3_1;
        void v0_0 = this;
        String v1_0 = p23;
        if (!(p24 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$y)) {
            v3_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$y(this, p24);
        } else {
            v3_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$y) p24);
            boolean v4_13 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$y) p24).j;
            if ((v4_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$y) p24).j = (v4_13 - -2147483648);
            }
        }
        String v5_3;
        String v2_8;
        String v5_13;
        void v9_0;
        void v9_5;
        long v14_1;
        String v10_3;
        long v12;
        String v2_17 = v3_1.h;
        boolean v4_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_4 = v3_1.j;
        String v8_1 = "";
        if (v5_4 == null) {
            kotlin.ResultKt.throwOnFailure(v2_17);
            if (((this.e.getDirectMsgAiSwitch() == 1) || (this.e.getCommentAiSwitch() == 1)) && ((!this.k.i0().isEmpty()) && (this.k.Q().isEmpty()))) {
                this.k.Q().addAll(this.k.i0());
                String v2_55 = this.k.Q().size();
                String v5_19 = new StringBuilder();
                v5_19.append("getReplyContent 从预拉取 AI 列表填充 aiTextList.size=");
                v5_19.append(v2_55);
                v0_0 = this.h1(v5_19.toString());
            }
            if ((v0_0.e.getDirectMsgSwitch() != 1) || ((v0_0.e.getDirectMsgAiSwitch() != 0) || (v0_0.e.getDirectMsgs().isEmpty()))) {
                if ((v0_0.e.getCommentSwitch() != 1) || ((v0_0.e.getCommentAiSwitch() != 0) || (v0_0.e.getComments().isEmpty()))) {
                    if (((v0_0.e.getDirectMsgAiSwitch() != 1) && (v0_0.e.getCommentAiSwitch() != 1)) || (v0_0.k.Q().isEmpty())) {
                        if ((v0_0.e.getDirectMsgSwitch() != 1) && (v0_0.e.getCommentSwitch() != 1)) {
                            v2_8 = "无开关(不生成)";
                        } else {
                            if (!p23) {
                                v9_0 = v0_0;
                                v2_8 = "接口实时生成评论";
                                if (v9_0.k.h0()) {
                                    v8_1 = v9_0.k.g0();
                                }
                                if ((v8_1.length() != 0) || (v1_0 != null)) {
                                    if ((v8_1.length() == 0) && (v1_0 != null)) {
                                        String v3_8 = v9_0.p1(v8_1);
                                        boolean v4_9 = v9_0.k.h0();
                                        String v5_11 = new StringBuilder();
                                        v5_11.append("getReplyContent 首次5s后仍无异步结果 ");
                                        v5_11.append(v3_8);
                                        v5_11.append(" replyBackContentType=");
                                        v5_11.append(v4_9);
                                        v9_0 = v9_0.h1(v5_11.toString());
                                    }
                                } else {
                                    String v10_2 = System.currentTimeMillis();
                                    v9_5 = v9_0.h1("getReplyContent 轮询异步回复 最长30s");
                                    v12 = 30000;
                                    v14_1 = v10_2;
                                    v10_3 = 500;
                                    v5_13 = v2_8;
                                    while ((System.currentTimeMillis() - v14_1) < v12) {
                                        if (!v9_5.y0()) {
                                            if (!v9_5.k.h0()) {
                                                v3_1.a = v9_5;
                                                v3_1.b = v8_1;
                                                v3_1.c = v5_13;
                                                v3_1.d = v1_0;
                                                v3_1.e = v14_1;
                                                v3_1.f = v12;
                                                v3_1.g = v10_3;
                                                v3_1.j = 2;
                                                if (kotlinx.coroutines.DelayKt.delay(v10_3, v3_1) == v4_4) {
                                                    return v4_4;
                                                }
                                            } else {
                                                v8_1 = v9_5.k.g0();
                                                break;
                                            }
                                        } else {
                                            v9_5 = v9_5.h1("getReplyContent 轮询被中断");
                                            break;
                                        }
                                    }
                                    String v2_40 = (System.currentTimeMillis() - v14_1);
                                    boolean v4_10 = v9_5.p1(v8_1);
                                    String v10_5 = new StringBuilder();
                                    v10_5.append("getReplyContent 轮询结束 waitedMs=");
                                    v10_5.append(v2_40);
                                    v10_5.append(" ");
                                    v10_5.append(v4_10);
                                    v9_0 = v9_5.h1(v10_5.toString());
                                    v2_8 = v5_13;
                                }
                                if ((v2_8.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_8, "接口实时生成评论"))) {
                                    String v3_14 = v9_0.p1(v8_1);
                                    boolean v4_12 = new StringBuilder();
                                    v4_12.append("getReplyContent branch=");
                                    v4_12.append(v2_8);
                                    v4_12.append(" isRefresh=");
                                    v4_12.append(v1_0);
                                    v4_12.append(" ");
                                    v4_12.append(v3_14);
                                    v9_0.h1(v4_12.toString());
                                }
                                return v8_1;
                            } else {
                                String v2_10 = v0_0.e.getId();
                                String v5_1 = new StringBuilder();
                                v5_1.append("getReplyContent 请求 getCommentContent isRefresh=true executeId=");
                                v5_1.append(v2_10);
                                void v0_2 = v0_0.h1(v5_1.toString()).M0(p22, p21);
                                v3_1.a = v0_2;
                                v3_1.b = "接口实时生成评论";
                                v3_1.d = p23;
                                v3_1.j = 1;
                                if (kotlinx.coroutines.DelayKt.delay(5000, v3_1) != v4_4) {
                                    v9_0 = v0_2;
                                    v5_3 = "接口实时生成评论";
                                    v2_8 = v5_3;
                                }
                            }
                        }
                    } else {
                        v8_1 = ((String) v0_0.k.Q().get(0));
                        v0_0.k.Q().remove(0);
                        v2_8 = "预拉取AI列表取一条";
                    }
                } else {
                    v8_1 = ((String) v0_0.e.getComments().get(kotlin.random.Random.Default.nextInt(v0_0.e.getComments().size())));
                    v2_8 = "固定评论话术";
                }
            } else {
                v8_1 = ((String) v0_0.e.getDirectMsgs().get(kotlin.random.Random.Default.nextInt(v0_0.e.getDirectMsgs().size())));
                v2_8 = "固定私信话术";
            }
            v9_0 = v0_0;
        } else {
            if (v5_4 == 1) {
                v1_0 = v3_1.d;
                v5_3 = ((String) v3_1.b);
                v9_0 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_17);
            } else {
                if (v5_4 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_3 = v3_1.g;
                    v12 = v3_1.f;
                    v14_1 = v3_1.e;
                    v1_0 = v3_1.d;
                    v5_13 = ((String) v3_1.c);
                    v8_1 = ((String) v3_1.b);
                    v9_5 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_17);
                }
            }
        }
    }

    public static final synthetic Object O(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    private final Object O0(kotlin.coroutines.Continuation p29)
    {
        int v2_1;
        if (!(p29 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$z)) {
            v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$z(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$z) p29);
            com.yunke.rpa.uni.BySelector v3_13 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$z) p29).j;
            if ((v3_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$z) p29).j = (v3_13 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$z v6 = v2_1;
        long v4_6;
        int v1_10;
        long v4_7;
        com.yunke.rpa.uni.BySelector v8_2;
        long v4_9;
        com.yunke.rpa.uni.BySelector v3_9;
        com.yunke.rpa.uni.BySelector v8_4;
        com.yunke.rpa.uni.BySelector v8_5;
        long v12_0;
        com.yunke.rpa.uni.BySelector v3_11;
        String v7_11;
        boolean v9_0;
        int v17_1;
        String v5_14;
        com.yunke.rpa.uni.BySelector v13_0;
        String v0_13;
        int v1_20;
        long v10_7;
        int v18_1;
        long v4_1;
        com.yunke.rpa.uni.BySelector v13_4;
        com.yunke.rpa.uni.BySelector v3_1;
        String v0_1;
        int v1_2 = v6.h;
        int v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v14_0 = "com.ss.android.ugc.aweme";
        switch (v6.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                int v1_1 = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
                com.yunke.rpa.uni.BySelector v3_6 = com.yunke.rpa.api.By.a.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme");
                v6.a = this;
                v6.b = v1_1;
                v6.j = 1;
                v9_0 = "";
                v12_0 = 1;
                v13_0 = 2;
                com.yunke.rpa.uni.BySelector v3_7 = com.yunke.rpa.uni.BySelector.m0(v3_6, 0, v6, 1, 0);
                if (v3_7 != v2_2) {
                    v3_1 = v1_1;
                    v1_2 = v3_7;
                    v4_1 = this;
                    com.yunke.rpa.uni.BySelector v8_1;
                    int v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                    if (v1_3 == 0) {
                        v8_1 = 0;
                    } else {
                        v8_1 = v12_0;
                    }
                    String v5_1 = new StringBuilder();
                    v5_1.append("mineNode != null: ");
                    v5_1.append(v8_1);
                    v4_1.x(v5_1.toString());
                    if (v1_3 != 0) {
                        int v1_4 = v1_3.u0();
                        if (v1_4 != 0) {
                            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v1_4, 0, 0, v13_0, 0));
                        }
                    }
                    v6.a = v4_1;
                    v6.b = v3_1;
                    v6.j = v13_0;
                    if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v2_2) {
                        v4_6 = v4_1.Q0();
                        int v1_9 = com.yunke.rpa.api.By.a.q("ImageView").w("用户头像");
                        v6.a = v4_6;
                        v6.b = v3_1;
                        v6.g = v12_0;
                        v6.j = 3;
                        v1_2 = v1_9.l0(3000, v6);
                        if (v1_2 != v2_2) {
                            v8_2 = v12_0;
                            v1_10 = ((com.yunke.rpa.uni.UiObject) v1_2);
                            if (v1_10 != 0) {
                                if (v1_10 != 0) {
                                    String v5_8 = com.yunke.rpa.api.By.a;
                                    String v7_10 = com.yunke.rpa.uni.BySelector.G(v5_8.n(v1_10.l().right, v1_10.l().top, com.blankj.utilcode.util.g1.d(), v1_10.l().bottom).m("TextView"), 0, v12_0, 0);
                                    if ((v7_10 != null) && (!v7_10.isEmpty())) {
                                        long v10_5 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        v10_5.element = v9_0;
                                        String v5_12 = v5_8.q("TextView").r0("抖音号：").w0(v12_0);
                                        v6.a = v4_6;
                                        v6.b = v3_1;
                                        v6.c = v1_10;
                                        v6.d = v7_10;
                                        v6.e = v9_0;
                                        v6.f = v10_5;
                                        v6.g = v8_2;
                                        v6.j = 5;
                                        String v5_13 = v5_12.l0(2000, v6);
                                        if (v5_13 != v2_2) {
                                            v5_14 = v1_10;
                                            v1_2 = v5_13;
                                            v10_7 = v4_6;
                                            v4_7 = v10_5;
                                            v13_4 = v3_1;
                                            v3_9 = v8_2;
                                            v8_4 = v7_10;
                                            v7_11 = v9_0;
                                            int v16_2;
                                            int v1_14 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                            if (v1_14 == 0) {
                                                v16_2 = v7_11;
                                                v17_1 = "TextView";
                                            } else {
                                                String v0_3;
                                                int v1_15 = v1_14.Q0();
                                                v4_7.element = v1_15;
                                                if (((CharSequence) v1_15).length() <= 0) {
                                                    v16_2 = v7_11;
                                                    v17_1 = "TextView";
                                                    v0_3 = v9_0;
                                                } else {
                                                    v16_2 = v7_11;
                                                    v17_1 = "TextView";
                                                    if (!kotlin.text.StringsKt.startsWith$default(((String) v4_7.element), "抖音号", 0, 2, 0)) {
                                                    } else {
                                                        String v0_6 = ((String) v4_7.element).substring(4);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "this as java.lang.String).substring(startIndex)");
                                                        v0_3 = kotlin.text.StringsKt.trim(v0_6).toString();
                                                    }
                                                }
                                                v4_7.element = v0_3;
                                            }
                                            String v0_8 = v8_4.size();
                                            String v7_13 = v16_2;
                                            int v1_23 = 0;
                                            while (v1_23 < v0_8) {
                                                if (!v10_7.y0()) {
                                                    int v18_2;
                                                    int v19_2;
                                                    int v16_3;
                                                    if (v1_23 == 0) {
                                                        v16_3 = v0_8;
                                                        v19_2 = v2_2;
                                                        v18_2 = v14_0;
                                                        v7_13 = ((com.yunke.rpa.uni.UiObject) v8_4.get(v1_23)).Q0();
                                                    } else {
                                                        if ((v1_23 != 1) || (!android.text.TextUtils.isEmpty(((CharSequence) v4_7.element)))) {
                                                            v16_3 = v0_8;
                                                            v19_2 = v2_2;
                                                            v18_2 = v14_0;
                                                        } else {
                                                            boolean v15_14 = ((com.yunke.rpa.uni.UiObject) v8_4.get(v1_23)).Q0();
                                                            v4_7.element = v15_14;
                                                            if (((CharSequence) v15_14).length() <= 0) {
                                                                v16_3 = v0_8;
                                                                v19_2 = v2_2;
                                                                v18_2 = v14_0;
                                                            } else {
                                                                v16_3 = v0_8;
                                                                v19_2 = v2_2;
                                                                v18_2 = v14_0;
                                                                if (kotlin.text.StringsKt.startsWith$default(((String) v4_7.element), "抖音号", 0, 2, 0)) {
                                                                    String v0_41 = ((String) v4_7.element).substring(4);
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_41, "this as java.lang.String).substring(startIndex)");
                                                                    v4_7.element = kotlin.text.StringsKt.trim(v0_41).toString();
                                                                    v1_23++;
                                                                    v0_8 = v16_3;
                                                                    v14_0 = v18_2;
                                                                    v2_2 = v19_2;
                                                                }
                                                            }
                                                            v4_7.element = v9_0;
                                                        }
                                                    }
                                                } else {
                                                    return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                                                }
                                            }
                                            int v19_1 = v2_2;
                                            v18_1 = v14_0;
                                            v13_4.setNickName(v7_13);
                                            v13_4.setThirdUserId(((String) v4_7.element));
                                            v6.a = v10_7;
                                            v6.b = v13_4;
                                            v6.c = v5_14;
                                            v6.d = v4_7;
                                            v6.e = 0;
                                            v6.f = 0;
                                            v6.g = v3_9;
                                            v6.j = 6;
                                            v1_20 = v19_1;
                                            if (v10_7.H0(v13_4, v6) != v1_20) {
                                                v0_13 = v4_7;
                                                v4_9 = v10_7;
                                                v8_5 = v13_4;
                                                int v2_6 = v4_9.k.l0().iterator();
                                                while (v2_6.hasNext()) {
                                                    String v7_15 = v2_6.next();
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v7_15).getTiktokId(), v0_13.element)) {
                                                    }
                                                    String v7_16 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v7_15);
                                                    if ((v7_16 != null) || (v3_9 == null)) {
                                                        if (v7_16 == null) {
                                                            v4_9.k.r0().setExecuteUser(v8_5);
                                                            v4_9.k.K0(v8_5);
                                                            com.yunke.rpa.uni.BySelector v3_12 = com.yunke.rpa.api.By.a.R0("首页").d0(v18_1).m(v17_1);
                                                            v6.a = 0;
                                                            v6.b = 0;
                                                            v6.c = 0;
                                                            v6.d = 0;
                                                            v6.j = 9;
                                                            v0_1 = com.yunke.rpa.uni.BySelector.m0(v3_12, 0, v6, 1, 0);
                                                            if (v0_1 != v1_20) {
                                                                String v0_29 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                if (v0_29 != null) {
                                                                    String v0_30 = v0_29.u0();
                                                                    if (v0_30 != null) {
                                                                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.u(v0_30, 0, 0, 2, 0));
                                                                    }
                                                                }
                                                                v6.j = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(2500, v6) != v1_20) {
                                                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            if (v7_16.getUrl().length() != 0) {
                                                                v8_5.setAvatar(v7_16.getUrl());
                                                            } else {
                                                                v6.a = v4_9;
                                                                v6.b = v8_5;
                                                                v6.c = 0;
                                                                v6.d = 0;
                                                                v6.j = 8;
                                                                if (v4_9.q1(v7_16, v8_5, v6) == v1_20) {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        String v0_20 = ((String) v0_13.element);
                                                        v6.a = v4_9;
                                                        v6.b = v8_5;
                                                        v6.c = 0;
                                                        v6.d = 0;
                                                        v6.j = 7;
                                                        if (v4_9.F0(v5_14, v0_20, v8_5, v6) == v1_20) {
                                                        }
                                                    }
                                                    v3_11 = v8_5;
                                                    v8_5 = v3_11;
                                                }
                                                v7_15 = 0;
                                            } else {
                                            }
                                        } else {
                                            v1_20 = v2_2;
                                        }
                                    } else {
                                        return new com.yunke.helper.newScript.core.StepResult$Failed("未找到用户信息");
                                    }
                                } else {
                                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到用户头像节点");
                                }
                            } else {
                                int v1_13 = com.yunke.rpa.api.By.a.q("ImageView").v("添加头像");
                                v6.a = v4_6;
                                v6.b = v3_1;
                                v6.j = 4;
                                v1_2 = v1_13.l0(3000, v6);
                                if (v1_2 != v2_2) {
                                    v1_10 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                    v8_2 = 0;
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
                v3_1 = ((com.yunke.repository.model.TokerExecuteUserModel) v6.b);
                v4_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = "";
                v12_0 = 1;
                v13_0 = 2;
                break;
            case 2:
                v3_1 = ((com.yunke.repository.model.TokerExecuteUserModel) v6.b);
                v4_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = "";
                v12_0 = 1;
                break;
            case 3:
                com.yunke.rpa.uni.BySelector v3_15 = v6.g;
                long v4_18 = ((com.yunke.repository.model.TokerExecuteUserModel) v6.b);
                String v7_22 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = "";
                v12_0 = 1;
                v8_2 = v3_15;
                v3_1 = v4_18;
                v4_6 = v7_22;
                break;
            case 4:
                v3_1 = ((com.yunke.repository.model.TokerExecuteUserModel) v6.b);
                v4_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v9_0 = "";
                v12_0 = 1;
                break;
            case 5:
                v3_9 = v6.g;
                int v11_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.f);
                long v4_14 = ((String) v6.e);
                String v7_20 = ((java.util.List) v6.d);
                long v12_4 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v13_4 = ((com.yunke.repository.model.TokerExecuteUserModel) v6.b);
                boolean v9_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v8_4 = v7_20;
                v10_7 = v9_6;
                v7_11 = v4_14;
                v9_0 = "";
                v4_7 = v11_10;
                v5_14 = v12_4;
                break;
            case 6:
                v3_9 = v6.g;
                long v4_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v6.d);
                v5_14 = ((com.yunke.rpa.uni.UiObject) v6.c);
                v8_5 = ((com.yunke.repository.model.TokerExecuteUserModel) v6.b);
                int v11_8 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_20 = v2_2;
                v0_13 = v4_11;
                v4_9 = v11_8;
                v18_1 = "com.ss.android.ugc.aweme";
                v17_1 = "TextView";
                break;
            case 7:
            case 8:
                v3_11 = ((com.yunke.repository.model.TokerExecuteUserModel) v6.b);
                v4_9 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_20 = v2_2;
                v18_1 = "com.ss.android.ugc.aweme";
                v17_1 = "TextView";
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_1 = v1_2;
                v1_20 = v2_2;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_20;
    }

    public static final synthetic Object P(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerContactsModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.u0(p1, p2);
    }

    private final Object P0(kotlin.coroutines.Continuation p27)
    {
        java.util.List v2_1;
        if (!(p27 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a0)) {
            v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a0(this, p27);
        } else {
            v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a0) p27);
            Integer v3_16 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a0) p27).f;
            if ((v3_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a0) p27).f = (v3_16 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.LoopBatch v10_1;
        com.yunke.helper.newScript.core.LoopBatch v10_3;
        int v4_4;
        int v4_0;
        com.yunke.helper.newScript.core.LoopBatch v1_6;
        com.yunke.helper.newScript.core.LoopBatch v11_1;
        com.yunke.helper.newScript.core.LoopBatch v1_8 = v2_1.d;
        Integer v3_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.f;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_8);
            if (!this.y0()) {
                if ((!this.k.u0()) && (!this.k.w0())) {
                    if (this.k.j0().size() < this.e.getFollowMax()) {
                        v2_1.a = this;
                        v2_1.f = 1;
                        v1_8 = this.C0(v2_1);
                        if (v1_8 != v3_4) {
                            v4_4 = this;
                            if (((Boolean) v1_8).booleanValue()) {
                                v1_6 = v4_4;
                                v4_0 = 0;
                                if ((v4_0 >= 20) || (v1_6.y0())) {
                                    v1_6.k.J0(1);
                                    return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_6.d1("未找到符合条件的视频，结束任务").k.Z()));
                                } else {
                                    com.yunke.helper.newScript.core.LoopBatch v11_3 = new com.yunke.repository.model.TokerExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                                    v2_1.a = v1_6;
                                    v2_1.b = v11_3;
                                    v2_1.c = v4_0;
                                    v2_1.f = 2;
                                    com.yunke.helper.newScript.core.LoopBatch v10_7 = v1_6.B0(v11_3, v2_1);
                                    if (v10_7 != v3_4) {
                                        v11_1 = v1_6;
                                        v1_8 = v10_7;
                                        v10_1 = v11_3;
                                        com.yunke.helper.newScript.core.LoopBatch v1_12 = ((com.yunke.helper.newScript.core.StepResult) v1_8);
                                        if (!(v1_12 instanceof com.yunke.helper.newScript.core.StepResult$Success)) {
                                            com.yunke.helper.newScript.core.LoopBatch v10_9;
                                            if (!(v1_12 instanceof com.yunke.helper.newScript.core.StepResult$Skip)) {
                                                v10_9 = (v1_12 instanceof com.yunke.helper.newScript.core.StepResult$FailedSkip);
                                            } else {
                                                v10_9 = 1;
                                            }
                                            com.yunke.helper.newScript.core.LoopBatch v10_10;
                                            if (v10_9 == null) {
                                                v10_10 = (v1_12 instanceof com.yunke.helper.newScript.core.StepResult$Retry);
                                            } else {
                                                v10_10 = 1;
                                            }
                                            if (v10_10 == null) {
                                                if (!(v1_12 instanceof com.yunke.helper.newScript.core.StepResult$NeedRecover)) {
                                                    if ((v1_12 instanceof com.yunke.helper.newScript.core.StepResult$Failed)) {
                                                        return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v11_1.k.Z()));
                                                    }
                                                } else {
                                                    v4_0++;
                                                    v2_1.a = v11_1;
                                                    v2_1.b = 0;
                                                    v2_1.c = v4_0;
                                                    v2_1.f = 4;
                                                    v1_8 = v11_1.C0(v2_1);
                                                    if (v1_8 != v3_4) {
                                                        v10_3 = v11_1;
                                                        if (((Boolean) v1_8).booleanValue()) {
                                                            v1_6 = v10_3;
                                                        } else {
                                                            return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v10_3.k.Z()));
                                                        }
                                                        return v3_4;
                                                    }
                                                }
                                            } else {
                                                v4_0++;
                                                v2_1.a = v11_1;
                                                v2_1.b = 0;
                                                v2_1.c = v4_0;
                                                v2_1.f = 3;
                                                if (kotlinx.coroutines.DelayKt.delay(800, v2_1) == v3_4) {
                                                    return v3_4;
                                                }
                                            }
                                            v1_6 = v11_1;
                                        } else {
                                            v11_1.k.I0(v10_1);
                                            v11_1.k.r0().getVideos().add(v10_1);
                                            return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.listOf(v10_1), 1, kotlin.coroutines.jvm.internal.Boxing.boxInt(v11_1.e.getTodayFollowMax()));
                                        }
                                    }
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v4_4.k.Z()));
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(this.d1("超过设定评论碰撞数").k.j0().size()));
                    }
                } else {
                    return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(this.k.Z()));
                }
            } else {
                return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(this.k.Z()));
            }
        } else {
            if (v4_1 == 1) {
                v4_4 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
            } else {
                if (v4_1 == 2) {
                    v4_0 = v2_1.c;
                    v10_1 = ((com.yunke.repository.model.TokerExecuteVideoModel) v2_1.b);
                    v11_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_8);
                } else {
                    if (v4_1 == 3) {
                        v4_0 = v2_1.c;
                        v10_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_8);
                    } else {
                        if (v4_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v4_0 = v2_1.c;
                            v10_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v1_8);
                        }
                    }
                }
            }
        }
        return v3_4;
    }

    public static final synthetic Object Q(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.v0(p1);
    }

    private final void Q0()
    {
        int v0 = 0;
        while (!this.y0()) {
            v0++;
            this.j1();
            if (v0 >= 5) {
                break;
            }
        }
        return;
    }

    public static final synthetic Object R(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerContactsModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x0(p1, p2);
    }

    private final Object R0(kotlin.coroutines.Continuation p2)
    {
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_EXTENSION_GUEST");
        if ((!this.h) && (this.f.length() > 0)) {
            com.yunke.helper.newScript.core.StepResult$Success v2_2 = (this.e.getFollowMax() - this.e.getTodayMatch());
            com.yunke.repository.model.TiktokTaskConfigModel v0_4 = this.k.p0();
            if (v0_4 != null) {
                v0_4.setFollowMax(v2_2);
            }
        }
        this.V0();
        if ((this.e.getCommentAiSwitch() == 1) || (this.e.getDirectMsgAiSwitch() == 1)) {
            this.L0(this.e.getId());
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    public static final synthetic Object S(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerContactsModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.z0(p1, p2);
    }

    private final void S0()
    {
        this.k.C0();
        this.k.d1(this.e);
        this.k.e1(this.f);
        this.k.E0(this.g);
        if (this.g) {
            this.k.F0(System.currentTimeMillis());
        }
        this.k.r0().setExecuteId(this.e.getId());
        String v0_7 = com.blankj.utilcode.util.k0.v(this.e);
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("开始任务 taskConfig=");
        v1_4.append(v0_7);
        this.x(v1_4.toString());
        return;
    }

    public static final synthetic Object T(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerExecuteVideoModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.B0(p1, p2);
    }

    private final boolean T0(String p4)
    {
        if (p4.length() != 0) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, "刚刚")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, "昨天")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, "前天")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, "一天前")) && ((!new kotlin.text.Regex("\\d+周前").matches(p4)) && ((!new kotlin.text.Regex("\\d+小时前").matches(p4)) && ((!new kotlin.text.Regex("\\d+时前").matches(p4)) && ((!new kotlin.text.Regex("\\d+分前").matches(p4)) && ((!new kotlin.text.Regex("\\d+分钟前").matches(p4)) && ((!new kotlin.text.Regex("\\d+天前").matches(p4)) && ((!new kotlin.text.Regex("昨天\\d{2}:\\d{2}").matches(p4)) && ((!new kotlin.text.Regex("\\d{2}-\\d{2}").matches(p4)) && ((!new kotlin.text.Regex("\\d{4}-\\d{2}-\\d{2}").matches(p4)) && ((!new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日").matches(p4)) && ((!new kotlin.text.Regex("\\d{4}年\\d{2}月\\d{2}日").matches(p4)) && (!new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)").matches(p4))))))))))))))))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static final synthetic Object U(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C0(p1);
    }

    private final Object U0(kotlin.coroutines.Continuation p11)
    {
        String v0_4;
        if (!(p11 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b0)) {
            v0_4 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b0(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b0) p11);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b0) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b0) p11).d = (v1_2 - -2147483648);
            }
        }
        long v2_3;
        Object v11_7 = v0_4.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_4.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_7);
            if (!this.y0()) {
                if (this.i == null) {
                    Object v11_10 = kotlinx.coroutines.Dispatchers.getMain();
                    long v2_2 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$c0(this, 0);
                    v0_4.a = this;
                    v0_4.d = 1;
                    if (kotlinx.coroutines.BuildersKt.withContext(v11_10, v2_2, v0_4) == v1_1) {
                        return v1_1;
                    }
                }
                v2_3 = this;
                v0_4.a = v2_3;
                v0_4.d = 2;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_4) != v1_1) {
                    if (!v2_3.y0()) {
                        v0_4.a = v2_3;
                        v0_4.d = 3;
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v0_4) != v1_1) {
                            if (!v2_3.y0()) {
                                v0_4.a = v2_3;
                                v0_4.d = 4;
                                v11_7 = com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_4);
                                if (v11_7 != v1_1) {
                                    if (((Boolean) v11_7).booleanValue()) {
                                        v2_3.d1("进入首页...");
                                        v0_4.a = 0;
                                        v0_4.d = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(5000, v0_4) == v1_1) {
                                            return v1_1;
                                        }
                                    } else {
                                        v2_3.d1("未找到主界面...");
                                        return new com.yunke.helper.newScript.core.StepResult$Failed("未找到主界面");
                                    }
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
                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
            }
        } else {
            if (v2_0 == 1) {
                v2_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_7);
            } else {
                if (v2_0 == 2) {
                    v2_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_4.a);
                    kotlin.ResultKt.throwOnFailure(v11_7);
                } else {
                    if (v2_0 == 3) {
                        v2_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_4.a);
                        kotlin.ResultKt.throwOnFailure(v11_7);
                    } else {
                        if (v2_0 == 4) {
                            v2_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_4.a);
                            kotlin.ResultKt.throwOnFailure(v11_7);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v11_7);
                            }
                        }
                    }
                }
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    public static final synthetic Object V(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.D0(p1);
    }

    private final void V0()
    {
        if (this.e.getFilterExecutedSwitch() == 1) {
            java.util.Iterator v0_18 = com.yunke.repository.db.AppDB.Companion;
            java.util.ArrayList v5_15 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_15, "mContext");
            java.util.ArrayList v5_2 = v0_18.get(v5_15).getTiktokLocalityLookHistoryDao().getAllLookHistory();
            if ((v5_2 == null) || (v5_2.size() >= 500)) {
                if ((v5_2 != null) && (v5_2.size() >= 500)) {
                    java.util.ArrayList v5_4 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "mContext");
                    v0_18.get(v5_4).getTiktokLocalityLookHistoryDao().delAll();
                }
            } else {
                java.util.Iterator v0_10 = this.k.m0();
                int v6_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_2, 10));
                java.util.ArrayList v5_5 = v5_2.iterator();
                while (v5_5.hasNext()) {
                    v6_2.add(((com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel) v5_5.next()).getKey());
                }
                v0_10.addAll(v6_2);
            }
        }
        java.util.Iterator v0_12 = com.yunke.common.utils.b0.h("KEY_TIKTOK_LOOK_PERSON_HISTORY", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "json");
        if (v0_12.length() > 0) {
            java.util.Iterator v0_14 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_12, new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$loadHistoryData$historyList$1().getType()));
            if ((v0_14 != null) && ((!v0_14.isEmpty()) && (v0_14.size() < 1000))) {
                this.k.X().addAll(v0_14);
            }
        }
        if (this.e.getFilterExecutedSwitch() == 1) {
            java.util.List v4_1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
            java.util.Iterator v0_21 = com.yunke.repository.db.AppDB.Companion.get(v4_1).getTiktokSendPrivateHistoryDao().getAllLookHistory();
            if ((v0_21 != null) && (!v0_21.isEmpty())) {
                java.util.List v4_4 = this.k.k0();
                java.util.ArrayList v5_17 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_21, 10));
                java.util.Iterator v0_1 = v0_21.iterator();
                while (v0_1.hasNext()) {
                    v5_17.add(((com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel) v0_1.next()).getKey());
                }
                v4_4.addAll(v5_17);
            }
        }
        String v1_4 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "mContext");
        java.util.Iterator v0_5 = com.yunke.repository.db.AppDB.Companion.get(v1_4).getAppAvatarDao().queryAvatarPathByTiktokId();
        if ((v0_5 != null) && ((!v0_5.isEmpty()) && (v0_5.size() < 500))) {
            this.k.l0().addAll(v0_5);
        }
        return;
    }

    public static final synthetic Object W(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.E0(p1);
    }

    private final boolean W0()
    {
        return 1;
    }

    public static final synthetic Object X(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.rpa.uni.UiObject p1, String p2, com.yunke.repository.model.TokerExecuteUserModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.F0(p1, p2, p3, p4);
    }

    private final com.yunke.repository.model.TokerContactsModel X0(String p28)
    {
        if ((p28.length() != 0) && (kotlin.text.StringsKt.contains$default(p28, ",", 0, 2, 0))) {
            com.yunke.repository.model.TokerContactsModel v11_1 = new com.yunke.repository.model.TokerContactsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
            java.util.List v1_1 = kotlin.text.StringsKt.split$default(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(p28, ",回复 按钮,", "", 0, 4, 0)).toString(), new String[] {","}), 0, 0, 6, 0);
            if (!v1_1.isEmpty()) {
                String vtmp11 = kotlin.text.StringsKt.trim(((String) v1_1.get(0))).toString();
                int v6_3 = new char[17];
                v6_3 = {46, 12290, 44, -244, 33, -255, 63, -225, 59, -229, 58, -230, 45, 8212, 95, 126, -162};
                v11_1.setNickName(kotlin.text.StringsKt.trimEnd(vtmp11, v6_3));
                int v5_8 = v1_1.size();
                int v6_4 = 0;
                while (v6_4 < v5_8) {
                    if (!this.T0(kotlin.text.StringsKt.trim(((String) v1_1.get(v6_4))).toString())) {
                        v6_4++;
                    }
                    if (v6_4 != -1) {
                        v11_1.setCommentTime(kotlin.text.StringsKt.trim(((String) v1_1.get(v6_4))).toString());
                    }
                    java.util.ArrayList v12_3 = new java.util.ArrayList();
                    int v5_14 = v1_1.size();
                    int v7_1 = 1;
                    while (v7_1 < v5_14) {
                        if (v7_1 != v6_4) {
                            String v8_3 = kotlin.text.StringsKt.trim(((String) v1_1.get(v7_1))).toString();
                            if ((v8_3.length() > 0) && (!kotlin.text.StringsKt.startsWith$default(v8_3, "·", 0, 2, 0))) {
                                v12_3.add(v8_3);
                            }
                        }
                        v7_1++;
                    }
                    v11_1.setComment(kotlin.text.StringsKt.trim(kotlin.collections.CollectionsKt.joinToString$default(v12_3, ",", 0, 0, 0, 0, 0, 62, 0)).toString());
                    return v11_1;
                }
                v6_4 = -1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static final synthetic Object Y(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerContactsModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.G0(p1, p2);
    }

    private final Object Y0(kotlin.coroutines.Continuation p21)
    {
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v2_2;
        if (!(p21 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f0)) {
            v2_2 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f0(this, p21);
        } else {
            v2_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f0) p21);
            android.content.Intent v3_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f0) p21).d;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f0) p21).d = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v2_5;
        Object v1_1 = v2_2.b;
        android.content.Intent v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v4_2 = v2_2.d;
        if (v4_2 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            if (this.k.t0()) {
                if (this.e.getId().length() != 0) {
                    if (((double) (System.currentTimeMillis() - this.k.R())) >= 4684393973593145344) {
                        v2_2.a = this;
                        v2_2.d = 1;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_2) != v3_1) {
                            v2_5 = this;
                        } else {
                            return v3_1;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v4_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_5 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_2.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
            }
        }
        android.content.Intent v3_4 = new android.content.Intent();
        v3_4.putExtra("type", 66);
        Class v5_6 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        v5_6.setType("expansion_tiktok");
        v5_6.setDuration(0);
        v5_6.setTarget("");
        v5_6.setContent("");
        v5_6.setAssId(v2_5.e.getId());
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v2_8 = v2_5.i;
        if (v2_8 != null) {
            v5_6.setThirdUserId(v2_8.getAccount());
        }
        v3_4.putExtra("body", com.yunke.util.GsonUtils.a.d(v5_6));
        v3_4.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v3_4);
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object Z(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerExecuteUserModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.H0(p1, p2);
    }

    private final Object Z0(com.yunke.repository.model.TokerExecuteVideoModel p24, kotlin.coroutines.Continuation p25)
    {
        String v2_1;
        if (!(p25 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$g0)) {
            v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$g0(this, p25);
        } else {
            v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$g0) p25);
            Object v3_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$g0) p25).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$g0) p25).i = (v3_2 - -2147483648);
            }
        }
        int v4_4;
        int v8_0;
        int v11_0;
        com.yunke.repository.model.TokerContactsModel v9_1;
        int v4_2;
        int v8_2;
        void v12_0;
        int v7_0;
        com.yunke.helper.newScript.core.StepResult$Failed v10_2;
        Object v1_6 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v2_1.i;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_6);
            Object v1_11 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
            v2_1.a = this;
            v4_2 = p24;
            v2_1.b = p24;
            v2_1.i = 1;
            v1_6 = v1_11.l0(1000, v2_1);
            if (v1_6 != v3_1) {
                v8_2 = this;
                Object v1_12 = ((com.yunke.rpa.uni.UiObject) v1_6);
                if (v1_12 != null) {
                    Object v1_13 = v1_12.I(com.yunke.rpa.api.By.a.q("FrameLayout").j(v1_12.l()).w0(1));
                    if (!v1_13.isEmpty()) {
                        v10_2 = v1_13;
                        v11_0 = v4_2;
                        v12_0 = v8_2;
                        v4_4 = v1_13.size();
                        v8_0 = 0;
                        if (v8_0 >= v4_4) {
                            return com.yunke.helper.newScript.core.StepResult$Success.b;
                        } else {
                            if (!v12_0.y0()) {
                                Object v1_5 = ((com.yunke.rpa.uni.UiObject) v10_2.get(v8_0));
                                com.yunke.repository.model.TokerContactsModel v9_0 = v1_5.F();
                                if (v9_0 == null) {
                                    v9_0 = "";
                                }
                                v12_0.k.D0(v9_0, v12_0.e.getFollowMax());
                                if (!v12_0.k.w0()) {
                                    v9_1 = v12_0.X0(v9_0);
                                    if ((v9_1 != null) && (v12_0.A0(v12_0.e.getCommentDay(), com.yunke.common.util.DateUtils.a.b(v9_1.getCommentTime())))) {
                                        if (v12_0.m1()) {
                                            int v13_8 = v12_0.e.getKeywords();
                                            java.util.ArrayList v14_5 = new java.util.ArrayList();
                                            int v13_9 = v13_8.iterator();
                                            while (v13_9.hasNext()) {
                                                int v24_1;
                                                String v15_3 = v13_9.next();
                                                int v7_9 = ((String) v15_3);
                                                if (v7_9.length() <= 0) {
                                                    v24_1 = v13_9;
                                                } else {
                                                    v24_1 = v13_9;
                                                    if (kotlin.text.StringsKt.contains$default(v9_1.getComment(), v7_9, 0, 2, 0)) {
                                                        v14_5.add(v15_3);
                                                    }
                                                }
                                                v13_9 = v24_1;
                                            }
                                            if (!v14_5.isEmpty()) {
                                                v9_1.setKeywords(kotlin.collections.CollectionsKt.joinToString$default(v14_5, ",", 0, 0, 0, 0, 0, 62, 0));
                                            } else {
                                                v7_0 = 1;
                                                v8_0 += v7_0;
                                            }
                                        }
                                        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v0_7 = v9_1.getNickName();
                                        int v7_2 = new StringBuilder();
                                        v7_2.append("匹配到联系人: ");
                                        v7_2.append(v0_7);
                                        v12_0 = v12_0.d1(v7_2.toString());
                                        if ((v12_0.e.getSkipAuthorSwitch() != 1) || (!kotlin.jvm.internal.Intrinsics.areEqual(v12_0.k.n0(), v9_1.getNickName()))) {
                                            if ((v12_0.e.getFilterExecutedSwitch() != 1) || (!v12_0.k.X().contains(v9_1.getNickName()))) {
                                                com.yunke.helper.script.tiktok.TokerTiktokVideoScript v0_19 = v11_0.getTitle();
                                                v2_1.a = v12_0;
                                                v2_1.b = v11_0;
                                                v2_1.c = v10_2;
                                                v2_1.d = v9_1;
                                                v2_1.e = v8_0;
                                                v2_1.f = v4_4;
                                                v2_1.i = 2;
                                                v1_6 = v12_0.b1(v1_5, v9_1, v0_19, v2_1);
                                                if (v1_6 == v3_1) {
                                                    return v3_1;
                                                } else {
                                                    if (((Boolean) v1_6).booleanValue()) {
                                                        v11_0.getCustomers().add(v9_1);
                                                        v11_0.setLookCommentNumber(v12_0.k.j0().size());
                                                        v12_0.k.H0(v9_1);
                                                        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v0_3 = v12_0.k;
                                                        v7_0 = 1;
                                                        v0_3.S0((v0_3.Z() + 1));
                                                    }
                                                }
                                            } else {
                                                v12_0 = v12_0.d1("过滤当前用户");
                                            }
                                        } else {
                                            v12_0 = v12_0.d1("跳过视频作者");
                                        }
                                    }
                                } else {
                                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("任务被中断");
                            }
                        }
                    } else {
                        return new com.yunke.helper.newScript.core.StepResult$Failed("评论列表为空");
                    }
                } else {
                    return new com.yunke.helper.newScript.core.StepResult$Failed("未找到评论列表");
                }
            }
        } else {
            if (v4_0 == 1) {
                v4_2 = ((com.yunke.repository.model.TokerExecuteVideoModel) v2_1.b);
                v8_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_6);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v4_4 = v2_1.f;
                    v8_0 = v2_1.e;
                    v9_1 = ((com.yunke.repository.model.TokerContactsModel) v2_1.d);
                    v10_2 = ((java.util.List) v2_1.c);
                    v11_0 = ((com.yunke.repository.model.TokerExecuteVideoModel) v2_1.b);
                    v12_0 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                }
            }
        }
    }

    public static final synthetic Object a0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerContactsModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.J0(p1, p2);
    }

    private final Object a1(com.yunke.repository.model.TokerExecuteVideoModel p22, kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$h0)) {
            v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$h0(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$h0) p23);
            com.yunke.repository.model.TokerExecuteVideoModel v3_19 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$h0) p23).e;
            if ((v3_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$h0) p23).e = (v3_19 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$h0 v6 = v2_1;
        com.yunke.helper.newScript.core.StepResult v11_0;
        com.yunke.repository.model.TokerExecuteVideoModel v3_1;
        com.yunke.repository.model.TokerExecuteVideoModel v13;
        void v4_3;
        void v14_1;
        com.yunke.repository.model.TokerExecuteVideoModel v3_9;
        void v1_8 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_8);
                void v1_23 = com.yunke.rpa.api.By.a.q("LinearLayout").r(1).w("评论").w0(1);
                v6.a = this;
                v13 = p22;
                v6.b = p22;
                v6.e = 1;
                v1_8 = com.yunke.rpa.uni.BySelector.m0(v1_23, 0, v6, 1, 0);
                if (v1_8 != v2_2) {
                    v14_1 = this;
                    int v15;
                    com.yunke.repository.model.TokerExecuteVideoModel v3_22 = ((com.yunke.rpa.uni.UiObject) v1_8);
                    void v1_1 = "";
                    if (v3_22 == null) {
                        v15 = "";
                    } else {
                        void v4_15 = v3_22.F();
                        if (v4_15 != 0) {
                            v15 = v4_15;
                        }
                    }
                    if ((v15.length() > 0) && ((v15.length() > 2) && (kotlin.text.StringsKt.endsWith$default(v15, "，按钮", 0, 2, 0)))) {
                        void v4_1 = v15.substring(2, kotlin.text.StringsKt.indexOf$default(v15, "，按钮", 0, 0, 6, 0));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "this as java.lang.String…ing(startIndex, endIndex)");
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "写评论")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1, "评论"))) {
                            v1_1 = v4_1;
                        }
                    }
                    if (v1_1.length() != 0) {
                        void v14_0 = v14_1.d1("准备筛选评论");
                        if (v3_22 != null) {
                            v6.a = v14_0;
                            v6.b = v13;
                            v6.e = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v3_22, 0, 0, v6, 3, 0) == v2_2) {
                            }
                        }
                        v3_1 = v13;
                        v4_3 = v14_0;
                        v6.a = v4_3;
                        v6.b = v3_1;
                        v6.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                            v6.a = 0;
                            v6.b = 0;
                            v6.e = 4;
                            v1_8 = v4_3.Z0(v3_1, v6);
                            if (v1_8 != v2_2) {
                                void v1_9 = ((com.yunke.helper.newScript.core.StepResult) v1_8);
                                com.yunke.repository.model.TokerExecuteVideoModel v3_4 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("关闭");
                                v6.a = v1_9;
                                v6.e = 5;
                                com.yunke.repository.model.TokerExecuteVideoModel v3_5 = com.yunke.rpa.uni.BySelector.m0(v3_4, 0, v6, 1, 0);
                                if (v3_5 != v2_2) {
                                    v11_0 = v1_9;
                                    v1_8 = v3_5;
                                    com.yunke.repository.model.TokerExecuteVideoModel v3_7 = ((com.yunke.rpa.uni.UiObject) v1_8);
                                    if (v3_7 == null) {
                                        v6.a = v11_0;
                                        v6.e = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                            return v11_0;
                                        } else {
                                        }
                                    } else {
                                        v6.a = v11_0;
                                        v6.e = 6;
                                        if (com.yunke.rpa.uni.UiObject.B(v3_7, 0, 0, v6, 3, 0) != v2_2) {
                                            v3_9 = v11_0;
                                            v11_0 = v3_9;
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
                        v14_1.d1("视频没有评论，准备匹配下一条视频");
                        return new com.yunke.helper.newScript.core.StepResult$Skip("无评论");
                    }
                } else {
                }
            case 1:
                com.yunke.repository.model.TokerExecuteVideoModel v3_16 = ((com.yunke.repository.model.TokerExecuteVideoModel) v6.b);
                void v4_12 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v13 = v3_16;
                v14_1 = v4_12;
                break;
            case 2:
                v3_1 = ((com.yunke.repository.model.TokerExecuteVideoModel) v6.b);
                v4_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 3:
                v3_1 = ((com.yunke.repository.model.TokerExecuteVideoModel) v6.b);
                v4_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 5:
                com.yunke.repository.model.TokerExecuteVideoModel v3_12 = ((com.yunke.helper.newScript.core.StepResult) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v11_0 = v3_12;
                break;
            case 6:
                v3_9 = ((com.yunke.helper.newScript.core.StepResult) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 7:
                String v2_7 = ((com.yunke.helper.newScript.core.StepResult) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                return v2_7;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic Object b0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, String p1, String p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        return p0.N0(p1, p2, p3, p4);
    }

    private final Object b1(com.yunke.rpa.uni.UiObject p28, com.yunke.repository.model.TokerContactsModel p29, String p30, kotlin.coroutines.Continuation p31)
    {
        StringBuilder v4_1;
        StringBuilder v1_0 = p28;
        if (!(p31 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$i0)) {
            v4_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$i0(this, p31);
        } else {
            v4_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$i0) p31);
            void v5_79 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$i0) p31).h;
            if ((v5_79 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$i0) p31).h = (v5_79 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$i0 v8 = v4_1;
        void v13_0;
        void v5_76;
        StringBuilder v1_6;
        String v16_0;
        void v6_6;
        void v5_22;
        void v2_26;
        void v11_0;
        void v2_8;
        void v6_25;
        void v13_1;
        void v12_0;
        StringBuilder v4_3;
        void v12_1;
        StringBuilder v1_81;
        StringBuilder v7_2;
        StringBuilder v9_0;
        String v3_12;
        StringBuilder v1_27;
        void v5_8;
        StringBuilder v7_3;
        StringBuilder v1_64;
        void v6_10;
        void v12_3;
        StringBuilder v1_83;
        StringBuilder v7_4;
        void v11_4;
        void v2_30;
        void v5_27;
        StringBuilder v7_5;
        void v5_11;
        void v2_32;
        StringBuilder v7_6;
        void v11_6;
        String v3_16;
        int v18_6;
        void v6_13;
        void v5_29;
        StringBuilder v9_23;
        int v19_0;
        StringBuilder v7_43;
        void v2_34;
        void v11_8;
        void v5_49;
        void v5_14;
        StringBuilder v1_70;
        StringBuilder v7_45;
        void v11_10;
        void v6_35;
        void v2_0;
        void v6_17;
        StringBuilder v7_46;
        StringBuilder v1_72;
        String v3_3;
        long v14_5;
        void v2_38;
        void v6_0;
        void v6_19;
        long v14_6;
        void v5_0;
        StringBuilder v7_13;
        void v6_2;
        int v25;
        void v5_2;
        void v6_22;
        void v5_75;
        String v3_11 = v8.f;
        StringBuilder v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8.h) {
            case 0:
                v18_6 = 0;
                kotlin.ResultKt.throwOnFailure(v3_11);
                String v3_13 = com.yunke.rpa.api.By.a;
                void v5_36 = p28.N(v3_13.B("的头像").w0(1));
                if (v5_36 == 0) {
                    v5_36 = p28.N(v3_13.B("用户头像").w0(1));
                }
                if (v5_36 != 0) {
                    void v11_11 = p29.getNickName();
                    void v12_5 = kotlin.text.StringsKt.take(p30, 40);
                    StringBuilder v7_8 = new StringBuilder();
                    v7_8.append("processContact 开始 nick=");
                    v7_8.append(v11_11);
                    v7_8.append(" videoTitle=");
                    v7_8.append(v12_5);
                    void v0_1 = this.h1(v7_8.toString());
                    com.yunke.rpa.api.By.x(v3_13, v5_36.unwrap(), 0, 0, 4, 0);
                    v8.a = v0_1;
                    v8.b = p28;
                    v8.c = p29;
                    v8.d = p30;
                    v8.h = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v8) != v4_2) {
                        v3_12 = p30;
                        v2_30 = p29;
                        v11_10 = v0_1;
                        void v5_44 = com.yunke.rpa.api.By.a.q("ImageView").v("更多").r(1);
                        v8.a = v11_10;
                        v8.b = v1_0;
                        v8.c = v2_30;
                        v8.d = v3_12;
                        v8.e = "无";
                        v8.h = 2;
                        void v5_45 = v5_44.l0(3000, v8);
                        if (v5_45 != v4_2) {
                            v5_29 = v2_30;
                            v2_26 = v3_12;
                            v3_11 = v5_45;
                            v12_3 = v11_10;
                            v11_8 = v1_0;
                            v1_64 = "无";
                            v3_16 = ((com.yunke.rpa.uni.UiObject) v3_11);
                            if (v3_16 != null) {
                                v1_64 = "ImageView.desc更多";
                            }
                            if (v3_16 != null) {
                                v13_1 = v12_3;
                                v12_1 = v11_8;
                                v11_4 = v5_29;
                                if (v3_16 != null) {
                                    v7_13 = v3_16;
                                    v6_22 = 2;
                                    v3_3 = " nick=";
                                    v5_22 = 4;
                                    v16_0 = "TextView";
                                    v14_6 = 1000;
                                    StringBuilder v9_3;
                                    if (v7_13 == null) {
                                        v9_3 = 0;
                                    } else {
                                        v9_3 = com.yunke.rpa.uni.UiObject.u(v7_13, v18_6, v18_6, v6_22, 0);
                                    }
                                    int v10_11;
                                    if (v7_13 == null) {
                                        v10_11 = 0;
                                    } else {
                                        v10_11 = 1;
                                    }
                                    StringBuilder v7_15 = new StringBuilder();
                                    v7_15.append("个人页「更多」节点 moreFrom=");
                                    v7_15.append(v1_64);
                                    v7_15.append(" found=");
                                    v7_15.append(v10_11);
                                    v7_15.append(" click=");
                                    v7_15.append(v9_3);
                                    void v13_3 = v13_1.h1(v7_15.toString());
                                    v8.a = v13_3;
                                    v8.b = v12_1;
                                    v8.c = v11_4;
                                    v8.d = v2_26;
                                    v8.e = 0;
                                    v8.h = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(v14_6, v8) != v4_2) {
                                        v1_27 = v2_26;
                                        v2_8 = v11_4;
                                        v6_13 = v13_3;
                                        v11_0 = v16_0;
                                        StringBuilder v7_18 = com.yunke.rpa.api.By.a.q(v11_0).r0("抖音号");
                                        v8.a = v6_13;
                                        v8.b = v12_1;
                                        v8.c = v2_8;
                                        v8.d = v1_27;
                                        v8.h = 6;
                                        v7_6 = v7_18.l0(3000, v8);
                                        if (v7_6 != v4_2) {
                                            StringBuilder v7_19 = ((com.yunke.rpa.uni.UiObject) v7_6);
                                            if (v7_19 != null) {
                                                void v5_51;
                                                StringBuilder v7_20 = v7_19.Q0();
                                                if (v7_20.length() <= v5_22) {
                                                    v5_51 = "";
                                                } else {
                                                    void v5_53 = v7_20.substring(v5_22);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_53, "this as java.lang.String).substring(startIndex)");
                                                    v5_51 = kotlin.text.StringsKt.trim(v5_53).toString();
                                                }
                                                v2_8.setThirdUserId(v5_51);
                                                if (v2_8.getThirdUserId().length() != 0) {
                                                    void v5_57 = v2_8.getThirdUserId();
                                                    StringBuilder v7_21 = kotlin.text.StringsKt.take(v7_20, 60);
                                                    StringBuilder v9_12 = new StringBuilder();
                                                    v9_12.append("已读抖音号 uid=");
                                                    v9_12.append(v5_57);
                                                    v9_12.append(" raw=");
                                                    v9_12.append(v7_21);
                                                    v6_10 = v6_13.h1(v9_12.toString());
                                                    com.yunke.rpa.api.By.a.f();
                                                    v8.a = v6_10;
                                                    v8.b = v12_1;
                                                    v8.c = v2_8;
                                                    v8.d = v1_27;
                                                    v8.h = 9;
                                                    if (kotlinx.coroutines.DelayKt.delay(v14_6, v8) != v4_2) {
                                                        v5_14 = v12_1;
                                                        v8.a = v6_10;
                                                        v8.b = v5_14;
                                                        v8.c = v2_8;
                                                        v8.d = v1_27;
                                                        v8.h = 10;
                                                        if (v6_10.G0(v2_8, v8) != v4_2) {
                                                            StringBuilder v7_24 = v2_8.getLike();
                                                            StringBuilder v9_13 = v2_8.getFollowing();
                                                            int v10_14 = v2_8.getFollower();
                                                            void v12_9 = kotlin.text.StringsKt.take(v2_8.getLabels(), 80);
                                                            void v13_6 = new StringBuilder();
                                                            v13_6.append("个人页统计 like=");
                                                            v13_6.append(v7_24);
                                                            v13_6.append(" following=");
                                                            v13_6.append(v9_13);
                                                            v13_6.append(" follower=");
                                                            v13_6.append(v10_14);
                                                            v9_0 = " labels=";
                                                            v13_6.append(" labels=");
                                                            v13_6.append(v12_9);
                                                            v6_6 = v6_10.h1(v13_6.toString());
                                                            if ((v6_6.e.getFollowerMinSwitch() != 1) || (v6_6.w0(v2_8))) {
                                                                if (v6_6.e.getSex() == 0) {
                                                                    if (v6_6.e.getAgeGroupSwitch() != 1) {
                                                                        if (v6_6.e.getLocations().isEmpty()) {
                                                                            v12_0 = v5_14;
                                                                            v13_0 = v6_6;
                                                                            void v5_66 = com.yunke.rpa.api.By.a.R0("私密账号").m(v11_0);
                                                                            v8.a = v13_0;
                                                                            v8.b = v12_0;
                                                                            v8.c = v2_8;
                                                                            v8.d = v1_27;
                                                                            v8.h = 18;
                                                                            v14_5 = 2;
                                                                            v5_11 = com.yunke.rpa.uni.BySelector.m0(v5_66, 0, v8, 1, 0);
                                                                            if (v5_11 != v4_2) {
                                                                                if (((com.yunke.rpa.uni.UiObject) v5_11) == null) {
                                                                                    void v5_70 = com.yunke.rpa.api.By.a.R0("账号已经注销").m(v11_0);
                                                                                    v8.a = v13_0;
                                                                                    v8.b = v12_0;
                                                                                    v8.c = v2_8;
                                                                                    v8.d = v1_27;
                                                                                    v8.h = 20;
                                                                                    v5_8 = com.yunke.rpa.uni.BySelector.m0(v5_70, 0, v8, 1, 0);
                                                                                    if (v5_8 != v4_2) {
                                                                                        v6_2 = v13_0;
                                                                                        if (((com.yunke.rpa.uni.UiObject) v5_8) == null) {
                                                                                            StringBuilder v7_44 = v2_8.getComment();
                                                                                            v8.a = v6_2;
                                                                                            v8.b = v12_0;
                                                                                            v8.c = v2_8;
                                                                                            v8.d = v1_27;
                                                                                            v8.h = 22;
                                                                                            v7_2 = v6_2.N0(v7_44, v1_27, 1, v8);
                                                                                            if (v7_2 != v4_2) {
                                                                                                v5_0 = v2_8;
                                                                                                v2_0 = v1_27;
                                                                                                v1_6 = v6_2;
                                                                                                v6_0 = v12_0;
                                                                                                v7_45 = ((String) v7_2);
                                                                                                StringBuilder v9_17 = v1_6.p1(v7_45);
                                                                                                int v10_22 = v1_6.e.getDirectMsgSwitch();
                                                                                                void v11_16 = v1_6.e.getCommentSwitch();
                                                                                                void v12_13 = new StringBuilder();
                                                                                                v12_13.append("getReplyContent(1st) ");
                                                                                                v12_13.append(v9_17);
                                                                                                v12_13.append(" dmSwitch=");
                                                                                                v12_13.append(v10_22);
                                                                                                v12_13.append(" commentSwitch=");
                                                                                                v12_13.append(v11_16);
                                                                                                StringBuilder v1_82 = v1_6.h1(v12_13.toString());
                                                                                                if (!v1_82.I0()) {
                                                                                                    v5_75 = v1_82;
                                                                                                    v1_81 = v5_0;
                                                                                                    if (v7_45.length() != 0) {
                                                                                                        v6_25 = v5_75;
                                                                                                        v5_49 = v6_0;
                                                                                                        v2_34 = v1_81;
                                                                                                        v1_72 = v7_45;
                                                                                                        if ((!v6_25.W0()) || (v1_72.length() <= 0)) {
                                                                                                            if ((!v6_25.W0()) || (v1_72.length() != 0)) {
                                                                                                                if ((!v6_25.f1()) || (v1_72.length() <= 0)) {
                                                                                                                    if ((!v6_25.f1()) || (v1_72.length() != 0)) {
                                                                                                                        v6_25.k.a(v2_34.getNickName());
                                                                                                                        StringBuilder v1_93 = v2_34.getThirdUserId();
                                                                                                                        void v2_45 = v2_34.getNickName();
                                                                                                                        StringBuilder v4_14 = new StringBuilder();
                                                                                                                        v4_14.append("processContact 成功 uid=");
                                                                                                                        v4_14.append(v1_93);
                                                                                                                        v4_14.append(v3_3);
                                                                                                                        v4_14.append(v2_45);
                                                                                                                        v6_25.h1(v4_14.toString());
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                    } else {
                                                                                                                        StringBuilder v1_87 = v6_25.e.getCommentSwitch();
                                                                                                                        StringBuilder v4_8 = new StringBuilder();
                                                                                                                        v4_8.append("跳过评论回复：回复文案为空 commentSwitch=");
                                                                                                                        v4_8.append(v1_87);
                                                                                                                        v6_25 = v6_25.h1(v4_8.toString());
                                                                                                                        v6_25.k.a(v2_34.getNickName());
                                                                                                                        v1_93 = v2_34.getThirdUserId();
                                                                                                                        v2_45 = v2_34.getNickName();
                                                                                                                        v4_14 = new StringBuilder();
                                                                                                                        v4_14.append("processContact 成功 uid=");
                                                                                                                        v4_14.append(v1_93);
                                                                                                                        v4_14.append(v3_3);
                                                                                                                        v4_14.append(v2_45);
                                                                                                                        v6_25.h1(v4_14.toString());
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    v8.a = v6_25;
                                                                                                                    v8.b = v2_34;
                                                                                                                    v8.c = 0;
                                                                                                                    v8.d = 0;
                                                                                                                    v8.e = 0;
                                                                                                                    v8.h = 28;
                                                                                                                    StringBuilder v1_90 = v6_25.k1(v5_49, v2_34, v1_72, v8);
                                                                                                                    if (v1_90 != v4_2) {
                                                                                                                        v4_3 = v1_90;
                                                                                                                        v1_70 = v2_34;
                                                                                                                        v2_32 = v6_25;
                                                                                                                        StringBuilder v4_10 = ((Boolean) v4_3).booleanValue();
                                                                                                                        void v5_82 = v1_70.getNickName();
                                                                                                                        void v6_39 = new StringBuilder();
                                                                                                                        v6_39.append("sendCommentReply result=");
                                                                                                                        v6_39.append(v4_10);
                                                                                                                        v6_39.append(v3_3);
                                                                                                                        v6_39.append(v5_82);
                                                                                                                        v6_25 = v2_32.h1(v6_39.toString());
                                                                                                                        v2_34 = v1_70;
                                                                                                                        v6_25.k.a(v2_34.getNickName());
                                                                                                                        v1_93 = v2_34.getThirdUserId();
                                                                                                                        v2_45 = v2_34.getNickName();
                                                                                                                        v4_14 = new StringBuilder();
                                                                                                                        v4_14.append("processContact 成功 uid=");
                                                                                                                        v4_14.append(v1_93);
                                                                                                                        v4_14.append(v3_3);
                                                                                                                        v4_14.append(v2_45);
                                                                                                                        v6_25.h1(v4_14.toString());
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                    } else {
                                                                                                                        return v4_2;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                StringBuilder v7_57 = v6_25.e.getDirectMsgSwitch();
                                                                                                                StringBuilder v9_33 = new StringBuilder();
                                                                                                                v9_33.append("跳过私信：回复文案为空 directMsgSwitch=");
                                                                                                                v9_33.append(v7_57);
                                                                                                                v6_25 = v6_25.h1(v9_33.toString());
                                                                                                            }
                                                                                                        } else {
                                                                                                            v8.a = v6_25;
                                                                                                            v8.b = v5_49;
                                                                                                            v8.c = v2_34;
                                                                                                            v8.d = v1_72;
                                                                                                            v8.e = 0;
                                                                                                            v8.h = 25;
                                                                                                            v7_43 = v6_25.l1(v1_72, v2_34, v8);
                                                                                                            if (v7_43 != v4_2) {
                                                                                                                if (((Boolean) v7_43).booleanValue()) {
                                                                                                                } else {
                                                                                                                    StringBuilder v7_62 = v2_34.getThirdUserId();
                                                                                                                    StringBuilder v9_35 = new StringBuilder();
                                                                                                                    v9_35.append("sendPrivateMessage 失败，执行 back 恢复 uid=");
                                                                                                                    v9_35.append(v7_62);
                                                                                                                    v6_25 = v6_25.h1(v9_35.toString());
                                                                                                                    v8.a = v6_25;
                                                                                                                    v8.b = v5_49;
                                                                                                                    v8.c = v2_34;
                                                                                                                    v8.d = v1_72;
                                                                                                                    v8.h = 26;
                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                                                                                                        com.yunke.rpa.api.By.a.f();
                                                                                                                        v8.a = v6_25;
                                                                                                                        v8.b = v5_49;
                                                                                                                        v8.c = v2_34;
                                                                                                                        v8.d = v1_72;
                                                                                                                        v8.h = 27;
                                                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                                                                                                        } else {
                                                                                                                            return v4_2;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return v4_2;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                return v4_2;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        void v5_77 = v5_75.h1("回复文案仍为空，二次 getReplyContent(isRefresh=false) 并轮询异步");
                                                                                                        StringBuilder v7_49 = v1_81.getComment();
                                                                                                        v8.a = v5_77;
                                                                                                        v8.b = v6_0;
                                                                                                        v8.c = v1_81;
                                                                                                        v8.d = 0;
                                                                                                        v8.e = 0;
                                                                                                        v8.h = 24;
                                                                                                        void v2_40 = v5_77.N0(v7_49, v2_0, 0, v8);
                                                                                                        if (v2_40 != v4_2) {
                                                                                                            v5_76 = v2_40;
                                                                                                            v2_38 = v6_0;
                                                                                                            v6_35 = v5_77;
                                                                                                            void v5_78 = ((String) v5_76);
                                                                                                            StringBuilder v7_50 = v6_35.p1(v5_78);
                                                                                                            StringBuilder v9_31 = new StringBuilder();
                                                                                                            v9_31.append("getReplyContent(2nd) ");
                                                                                                            v9_31.append(v7_50);
                                                                                                            v6_25 = v6_35.h1(v9_31.toString());
                                                                                                            v2_34 = v1_81;
                                                                                                            v1_72 = v5_78;
                                                                                                            v5_49 = v2_38;
                                                                                                        } else {
                                                                                                            return v4_2;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    v8.a = v1_82;
                                                                                                    v8.b = v6_0;
                                                                                                    v8.c = v5_0;
                                                                                                    v8.d = v2_0;
                                                                                                    v8.e = v7_45;
                                                                                                    v8.h = 23;
                                                                                                    v9_23 = v1_82.J0(v5_0, v8);
                                                                                                    if (v9_23 != v4_2) {
                                                                                                        v7_46 = v1_82;
                                                                                                        v1_83 = v7_45;
                                                                                                        StringBuilder v9_25 = ((Boolean) v9_23).booleanValue();
                                                                                                        int v10_23 = v5_0.getNickName();
                                                                                                        void v11_18 = new StringBuilder();
                                                                                                        v11_18.append("followUser result=");
                                                                                                        v11_18.append(v9_25);
                                                                                                        v11_18.append(v3_3);
                                                                                                        v11_18.append(v10_23);
                                                                                                        v7_45 = v1_83;
                                                                                                        v1_81 = v5_0;
                                                                                                        v5_75 = v7_46.h1(v11_18.toString());
                                                                                                    } else {
                                                                                                        return v4_2;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                return v4_2;
                                                                                            }
                                                                                        } else {
                                                                                            v2_8.setCustomerType(v14_5);
                                                                                            StringBuilder v1_96 = v2_8.getThirdUserId();
                                                                                            void v2_47 = new StringBuilder();
                                                                                            v2_47.append("命中已注销账号 uid=");
                                                                                            v2_47.append(v1_96);
                                                                                            v6_2.h1(v2_47.toString());
                                                                                            com.yunke.rpa.api.By.a.f();
                                                                                            v8.a = 0;
                                                                                            v8.b = 0;
                                                                                            v8.c = 0;
                                                                                            v8.d = 0;
                                                                                            v8.h = 21;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                                                                                v5_2 = 1;
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_2);
                                                                                            } else {
                                                                                                return v4_2;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        return v4_2;
                                                                                    }
                                                                                } else {
                                                                                    v2_8.setCustomerType(1);
                                                                                    StringBuilder v1_102 = v2_8.getThirdUserId();
                                                                                    void v2_48 = v2_8.getNickName();
                                                                                    void v5_88 = new StringBuilder();
                                                                                    v5_88.append("命中私密账号 uid=");
                                                                                    v5_88.append(v1_102);
                                                                                    v5_88.append(v3_3);
                                                                                    v5_88.append(v2_48);
                                                                                    v13_0.h1(v5_88.toString());
                                                                                    com.yunke.rpa.api.By.a.f();
                                                                                    v8.a = 0;
                                                                                    v8.b = 0;
                                                                                    v8.c = 0;
                                                                                    v8.d = 0;
                                                                                    v8.h = 19;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                                                                        v19_0 = 1;
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19_0);
                                                                                    } else {
                                                                                        return v4_2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v4_2;
                                                                            }
                                                                        } else {
                                                                            v8.a = v6_6;
                                                                            v8.b = v5_14;
                                                                            v8.c = v2_8;
                                                                            v8.d = v1_27;
                                                                            v8.h = 16;
                                                                            v7_3 = v6_6.z0(v2_8, v8);
                                                                            if (v7_3 != v4_2) {
                                                                                if (((Boolean) v7_3).booleanValue()) {
                                                                                } else {
                                                                                    StringBuilder v1_8 = v6_6.e.getLocations();
                                                                                    void v2_2 = new StringBuilder();
                                                                                    v2_2.append("地区筛选未通过 locations=");
                                                                                    v2_2.append(v1_8);
                                                                                    v6_6.h1(v2_2.toString());
                                                                                    com.yunke.rpa.api.By.a.f();
                                                                                    v8.a = 0;
                                                                                    v8.b = 0;
                                                                                    v8.c = 0;
                                                                                    v8.d = 0;
                                                                                    v8.h = 17;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                    } else {
                                                                                        return v4_2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v4_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v8.a = v6_6;
                                                                        v8.b = v5_14;
                                                                        v8.c = v2_8;
                                                                        v8.d = v1_27;
                                                                        v8.h = 14;
                                                                        v7_4 = v6_6.u0(v2_8, v8);
                                                                        if (v7_4 != v4_2) {
                                                                            if (((Boolean) v7_4).booleanValue()) {
                                                                            } else {
                                                                                StringBuilder v1_15 = v6_6.e.getAgeGroupMin();
                                                                                void v2_4 = v6_6.e.getAgeGroupMax();
                                                                                String v3_2 = new StringBuilder();
                                                                                v3_2.append("年龄筛选未通过 range=");
                                                                                v3_2.append(v1_15);
                                                                                v3_2.append("-");
                                                                                v3_2.append(v2_4);
                                                                                v6_6.h1(v3_2.toString());
                                                                                com.yunke.rpa.api.By.a.f();
                                                                                v8.a = 0;
                                                                                v8.b = 0;
                                                                                v8.c = 0;
                                                                                v8.d = 0;
                                                                                v8.h = 15;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                } else {
                                                                                    return v4_2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v4_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    v8.a = v6_6;
                                                                    v8.b = v5_14;
                                                                    v8.c = v2_8;
                                                                    v8.d = v1_27;
                                                                    v8.h = 12;
                                                                    v7_5 = v6_6.x0(v2_8, v8);
                                                                    if (v7_5 != v4_2) {
                                                                        if (((Boolean) v7_5).booleanValue()) {
                                                                        } else {
                                                                            StringBuilder v1_23 = v6_6.e.getSex();
                                                                            void v2_5 = v2_8.getLabels();
                                                                            String v3_5 = new StringBuilder();
                                                                            v3_5.append("性别筛选未通过 configSex=");
                                                                            v3_5.append(v1_23);
                                                                            v3_5.append(v9_0);
                                                                            v3_5.append(v2_5);
                                                                            v6_6.h1(v3_5.toString());
                                                                            com.yunke.rpa.api.By.a.f();
                                                                            v8.a = 0;
                                                                            v8.b = 0;
                                                                            v8.c = 0;
                                                                            v8.d = 0;
                                                                            v8.h = 13;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                            } else {
                                                                                return v4_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v4_2;
                                                                    }
                                                                }
                                                            } else {
                                                                StringBuilder v1_32 = v6_6.e.getFollowerMin();
                                                                void v2_7 = v2_8.getFollower();
                                                                String v3_7 = new StringBuilder();
                                                                v3_7.append("粉丝数未达标 min=");
                                                                v3_7.append(v1_32);
                                                                v3_7.append(" follower=");
                                                                v3_7.append(v2_7);
                                                                v6_6.h1(v3_7.toString());
                                                                com.yunke.rpa.api.By.a.f();
                                                                v8.a = 0;
                                                                v8.b = 0;
                                                                v8.c = 0;
                                                                v8.d = 0;
                                                                v8.h = 11;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v4_2) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                } else {
                                                                    return v4_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v4_2;
                                                        }
                                                    } else {
                                                        return v4_2;
                                                    }
                                                } else {
                                                    StringBuilder v1_38 = kotlin.text.StringsKt.take(v7_20, 80);
                                                    void v2_10 = new StringBuilder();
                                                    v2_10.append("解析抖音号为空 raw=");
                                                    v2_10.append(v1_38);
                                                    v6_13.h1(v2_10.toString());
                                                    com.yunke.rpa.api.By.a.f();
                                                    v8.a = 0;
                                                    v8.b = 0;
                                                    v8.c = 0;
                                                    v8.d = 0;
                                                    v8.h = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(v14_6, v8) != v4_2) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    } else {
                                                        return v4_2;
                                                    }
                                                }
                                            } else {
                                                StringBuilder v1_44 = v2_8.getNickName();
                                                void v2_12 = new StringBuilder();
                                                v2_12.append("未找到抖音号 TextView，返回评论列表 nick=");
                                                v2_12.append(v1_44);
                                                v6_13.h1(v2_12.toString());
                                                com.yunke.rpa.api.By.a.f();
                                                v8.a = 0;
                                                v8.b = 0;
                                                v8.c = 0;
                                                v8.d = 0;
                                                v8.h = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(v14_6, v8) != v4_2) {
                                                } else {
                                                    return v4_2;
                                                }
                                            }
                                        } else {
                                            return v4_2;
                                        }
                                    } else {
                                        return v4_2;
                                    }
                                } else {
                                    void v5_48 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/jg2").w0(1);
                                    v8.a = v13_1;
                                    v8.b = v12_1;
                                    v8.c = v11_4;
                                    v8.d = v2_26;
                                    v8.e = v1_64;
                                    v8.h = 4;
                                    v25 = 4;
                                    v3_3 = " nick=";
                                    v16_0 = "TextView";
                                    v14_6 = 1000;
                                    v5_27 = com.yunke.rpa.uni.BySelector.m0(v5_48, 0, v8, 1, 0);
                                    if (v5_27 != v4_2) {
                                        v6_17 = v12_1;
                                        void v5_50 = ((com.yunke.rpa.uni.UiObject) v5_27);
                                        if (v5_50 != 0) {
                                            v1_64 = "id_jg2";
                                        }
                                        v7_13 = v5_50;
                                        v12_1 = v6_17;
                                        v5_22 = v25;
                                        v6_22 = 2;
                                    } else {
                                        return v4_2;
                                    }
                                }
                            } else {
                                String v3_20 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").v("更多").r(1);
                                v8.a = v12_3;
                                v8.b = v11_8;
                                v8.c = v5_29;
                                v8.d = v2_26;
                                v8.e = v1_64;
                                v8.h = 3;
                                v3_11 = v3_20.l0(2000, v8);
                                if (v3_11 != v4_2) {
                                    v6_19 = v11_8;
                                    v11_6 = v12_3;
                                    v3_16 = ((com.yunke.rpa.uni.UiObject) v3_11);
                                    if (v3_16 != null) {
                                        v1_64 = "ViewGroup.desc更多";
                                    }
                                    v12_1 = v6_19;
                                    v13_1 = v11_6;
                                } else {
                                    return v4_2;
                                }
                            }
                        } else {
                            return v4_2;
                        }
                    } else {
                        return v4_2;
                    }
                } else {
                    StringBuilder v1_50 = p29.getNickName();
                    void v2_14 = new StringBuilder();
                    v2_14.append("processContact 未找到头像节点 nick=");
                    v2_14.append(v1_50);
                    this.h1(v2_14.toString());
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            case 1:
                v18_6 = 0;
                StringBuilder v1_68 = ((String) v8.d);
                v2_30 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                void v5_32 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v11_10 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v3_12 = v1_68;
                v1_0 = v5_32;
                break;
            case 2:
                v18_6 = 0;
                v1_64 = ((String) v8.e);
                v2_26 = ((String) v8.d);
                v5_29 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v11_8 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v12_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                break;
            case 3:
                v18_6 = 0;
                v1_64 = ((String) v8.e);
                v2_26 = ((String) v8.d);
                v5_29 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v6_19 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v11_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                break;
            case 4:
                v1_64 = ((String) v8.e);
                v2_26 = ((String) v8.d);
                void v5_26 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v6_17 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v18_6 = 0;
                void v11_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v13_1 = v11_3;
                v25 = 4;
                v11_4 = v5_26;
                v5_27 = v3_11;
                v3_3 = " nick=";
                v16_0 = "TextView";
                v14_6 = 1000;
                break;
            case 5:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                void v5_24 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_13 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v12_1 = v5_24;
                v3_3 = " nick=";
                v5_22 = 4;
                v16_0 = "TextView";
                v14_6 = 1000;
                break;
            case 6:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                void v5_21 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_13 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v7_6 = v3_11;
                v12_1 = v5_21;
                v11_0 = "TextView";
                v3_3 = " nick=";
                v5_22 = 4;
                v14_6 = 1000;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v3_11);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v3_11);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 9:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v5_14 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_10 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v11_0 = "TextView";
                v3_3 = " nick=";
                break;
            case 10:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v5_14 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_10 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v11_0 = "TextView";
                v3_3 = " nick=";
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v3_11);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 12:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v5_14 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v9_0 = " labels=";
                v7_5 = v3_11;
                v11_0 = "TextView";
                v3_3 = " nick=";
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v3_11);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 14:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v5_14 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v7_4 = v3_11;
                v11_0 = "TextView";
                v3_3 = " nick=";
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v3_11);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 16:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v5_14 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v7_3 = v3_11;
                v11_0 = "TextView";
                v3_3 = " nick=";
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v3_11);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 18:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                void v5_10 = ((com.yunke.rpa.uni.UiObject) v8.b);
                void v6_4 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v12_0 = v5_10;
                v13_0 = v6_4;
                v14_5 = 2;
                v11_0 = "TextView";
                v5_11 = v3_11;
                v3_3 = " nick=";
                break;
            case 19:
                kotlin.ResultKt.throwOnFailure(v3_11);
                v19_0 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19_0);
            case 20:
                v1_27 = ((String) v8.d);
                v2_8 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                void v5_6 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v12_0 = v5_6;
                v14_5 = 2;
                v5_8 = v3_11;
                v3_3 = " nick=";
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v3_11);
                v5_2 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_2);
            case 22:
                StringBuilder v1_91 = ((String) v8.d);
                void v2_44 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                void v5_85 = ((com.yunke.rpa.uni.UiObject) v8.b);
                void v6_41 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v2_0 = v1_91;
                v1_6 = v6_41;
                v6_0 = v5_85;
                v5_0 = v2_44;
                v7_2 = v3_11;
                v3_3 = " nick=";
                break;
            case 23:
                v1_83 = ((String) v8.e);
                v2_0 = ((String) v8.d);
                v5_0 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v6_0 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v7_46 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v9_23 = v3_11;
                v3_3 = " nick=";
                break;
            case 24:
                v1_81 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v2_38 = ((com.yunke.rpa.uni.UiObject) v8.b);
                void v5_74 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v6_35 = v5_74;
                v5_76 = v3_11;
                v3_3 = " nick=";
                break;
            case 25:
                v1_72 = ((String) v8.d);
                v2_34 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v5_49 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v7_43 = v3_11;
                v3_3 = " nick=";
                break;
            case 26:
                v1_72 = ((String) v8.d);
                v2_34 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v5_49 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v3_3 = " nick=";
                break;
            case 27:
                v1_72 = ((String) v8.d);
                v2_34 = ((com.yunke.repository.model.TokerContactsModel) v8.c);
                v5_49 = ((com.yunke.rpa.uni.UiObject) v8.b);
                v6_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v3_3 = " nick=";
                break;
            case 28:
                v1_70 = ((com.yunke.repository.model.TokerContactsModel) v8.b);
                v2_32 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v3_11);
                v4_3 = v3_11;
                v3_3 = " nick=";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final synthetic com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState c0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0)
    {
        return p0.k;
    }

    private final void c1(String p4, boolean p5)
    {
        android.app.Application v5_3;
        Class v1_0 = 3;
        if ((!this.y0()) && (p5 != null)) {
            v5_3 = 3;
        } else {
            v5_3 = -1;
        }
        if (!this.k.B0()) {
            v1_0 = v5_3;
        }
        android.app.Application v4_3 = com.yunke.util.GsonUtils.a.d(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(v1_0));
        android.content.Intent v0_5 = new android.content.Intent();
        v0_5.putExtra("type", 2);
        v0_5.putExtra("body", v4_3);
        v0_5.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_5);
        return;
    }

    public static final synthetic Object d0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.O0(p1);
    }

    private final void d1(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - this.k.d0()) > 1000) {
            this.k.W0(v0_0);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    public static final synthetic Object e0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.P0(p1);
    }

    private final void e1()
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

    public static final synthetic Object f0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.R0(p1);
    }

    private final boolean f1()
    {
        return 1;
    }

    public static final synthetic Object g0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.U0(p1);
    }

    private final void g1(com.yunke.helper.newScript.core.ScriptResult p7)
    {
        if (!this.k.m0().isEmpty()) {
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$j0(this, 0), 3, 0);
        }
        if (!this.k.X().isEmpty()) {
            com.yunke.common.utils.b0.s("KEY_TIKTOK_LOOK_PERSON_HISTORY", com.blankj.utilcode.util.k0.v(this.k.X()));
        }
        return;
    }

    public static final synthetic void h0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, String p1)
    {
        p0.x(p1);
        return;
    }

    private final void h1(String p1)
    {
        this.x(p1);
        return;
    }

    public static final synthetic Object i0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y0(p1);
    }

    private final Object i1(kotlin.coroutines.Continuation p8)
    {
        com.yunke.rpa.api.By.a.G0((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() + -300), (com.blankj.utilcode.util.g1.d() / 2), ((com.blankj.utilcode.util.g1.c() / 2) + -300), 1500);
        com.yunke.helper.newScript.core.StepResult$Success v8_2 = this.k;
        v8_2.g1((v8_2.s0() + 1));
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    public static final synthetic Object j0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerExecuteVideoModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Z0(p1, p2);
    }

    private final void j1()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.K0(v0, 0, 0, 2, 0);
        v0.P0(1500);
        return;
    }

    public static final synthetic Object k0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.model.TokerExecuteVideoModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.a1(p1, p2);
    }

    private final Object k1(com.yunke.rpa.uni.UiObject p25, com.yunke.repository.model.TokerContactsModel p26, String p27, kotlin.coroutines.Continuation p28)
    {
        Object v3_1;
        if (!(p28 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$k0)) {
            v3_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$k0(this, p28);
        } else {
            v3_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$k0) p28);
            int v4_47 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$k0) p28).i;
            if ((v4_47 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$k0) p28).i = (v4_47 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$k0 v7_0 = v3_1;
        int v6_10;
        void v8_4;
        Object v12_8;
        int v9_1;
        Object v2_4;
        Object v12_9;
        Object v12_10;
        Object v1_4;
        Object v5_31;
        void v8_25;
        Object v1_2;
        Object v1_11;
        int v4_30;
        int v16;
        int v4_13;
        int v10_3;
        Object v1_20;
        int v6_16;
        long v13_0;
        Object v5_0;
        Object v5_17;
        int v6_0;
        Object v5_1;
        int v9_9;
        Object v5_2;
        int v19;
        int v11_2;
        Object v1_15;
        void v8_32;
        int v4_0;
        Object v5_3;
        void v14_1;
        int v4_19;
        int v6_3;
        Object v2_0;
        int v4_20;
        Object v12_1;
        int v4_2;
        long v17_0;
        int v4_22;
        Object v1_13;
        int v4_5;
        void v8_1;
        int v4_24;
        Object v5_26;
        void v8_20;
        Object v2_1;
        int v9_17;
        Object v2_20;
        Object v2_2 = v7_0.g;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10_0 = 1000;
        switch (v7_0.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_2);
                if (this.e.getCommentSwitch() == 1) {
                    void v0_1 = this.d1("准备回复评论");
                    Object v2_9 = p26.getNickName();
                    int v4_14 = v0_1.p1(p27);
                    int v6_12 = new StringBuilder();
                    v6_12.append("sendCommentReply 开始 nick=");
                    v6_12.append(v2_9);
                    v6_12.append(" ");
                    v6_12.append(v4_14);
                    void v0_2 = v0_1.h1(v6_12.toString());
                    com.yunke.helper.ui.windows.Windows.a.d0(0);
                    v7_0.a = v0_2;
                    v2_4 = p25;
                    v7_0.b = p25;
                    v7_0.c = p26;
                    v7_0.d = p27;
                    v7_0.i = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v3_2) {
                        v4_13 = p27;
                        v1_11 = p26;
                        v6_10 = v0_2;
                        void v8_10 = (v2_4.l().right - 5);
                        int v9_5 = (v2_4.l().top + ((v2_4.l().bottom - v2_4.l().top) / 2));
                        v7_0.a = v6_10;
                        v7_0.b = v1_11;
                        v7_0.c = v4_13;
                        v7_0.d = 0;
                        v7_0.i = 2;
                        int v9_6 = v7_0;
                        v17_0 = "TextView";
                        v2_1 = 0;
                        v13_0 = 2000;
                        v7_0 = v9_6;
                        if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v8_10, v9_5, 0, 0, v9_6, 8, 0) != v3_2) {
                            v4_5 = v1_11;
                            v6_3 = v6_10;
                            v1_4 = v4_13;
                            v7_0.a = v6_3;
                            v7_0.b = v4_5;
                            v7_0.c = v1_4;
                            v7_0.i = 3;
                            if (kotlinx.coroutines.DelayKt.delay(v13_0, v7_0) != v3_2) {
                                Object v5_16 = com.yunke.rpa.api.By.a.q("android.widget.EditText").r0("回复").w0(1);
                                v7_0.a = v6_3;
                                v7_0.b = v4_5;
                                v7_0.c = v1_4;
                                v7_0.i = 4;
                                v10_0 = 1000;
                                v5_3 = v5_16.l0(1000, v7_0);
                                if (v5_3 != v3_2) {
                                    v5_17 = ((com.yunke.rpa.uni.UiObject) v5_3);
                                    if (v5_17 != null) {
                                        if (v5_17 != null) {
                                            v5_17.K0(v1_4, v2_1);
                                            v7_0.a = v6_3;
                                            v7_0.b = v4_5;
                                            v7_0.c = v1_4;
                                            v7_0.i = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(v10_0, v7_0) != v3_2) {
                                                Object v5_24 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                v5_24.element = "发送";
                                                int v9_8 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                v19 = v2_1;
                                                v2_0 = v17_0;
                                                void v8_18 = com.yunke.rpa.api.By.a.q(v2_0).n0("发送").w0(1);
                                                v7_0.a = v6_3;
                                                v7_0.b = v4_5;
                                                v7_0.c = v1_4;
                                                v7_0.d = v5_24;
                                                v7_0.e = v9_8;
                                                v7_0.f = v9_8;
                                                v7_0.i = 7;
                                                v8_4 = v8_18.l0(v13_0, v7_0);
                                                if (v8_4 != v3_2) {
                                                    v12_1 = v6_3;
                                                    v6_0 = v5_24;
                                                    v5_1 = v1_4;
                                                    v1_2 = v9_8;
                                                    v9_1 = v4_5;
                                                    v4_2 = v1_2;
                                                    v1_2.element = v8_4;
                                                    if (v4_2.element != null) {
                                                        v1_15 = v4_2;
                                                        v4_20 = v6_0;
                                                        v6_16 = v12_1;
                                                        v12_8 = v5_1;
                                                        Object v5_27 = v9_1;
                                                        if (v1_15.element != null) {
                                                            v10_3 = 0;
                                                            v9_9 = v12_8;
                                                            v12_9 = v5_27;
                                                            v8_25 = v4_20;
                                                            if (v1_15.element != null) {
                                                                v14_1 = v6_16;
                                                                v2_20 = v8_25;
                                                                v11_2 = v9_9;
                                                                int v4_34 = v1_15.element;
                                                                if (v4_34 != 0) {
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_34);
                                                                    if (((com.yunke.rpa.uni.UiObject) v4_34).isClickable()) {
                                                                        int v4_37 = v1_15.element;
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_37);
                                                                        if (((com.yunke.rpa.uni.UiObject) v4_37).isEnabled()) {
                                                                            Object v1_33 = v1_15.element;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_33);
                                                                            ((com.yunke.rpa.uni.UiObject) v1_33).s();
                                                                            com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                            void v14_3 = v14_1.d1("回复评论成功");
                                                                            v12_9.setReply(v11_2);
                                                                            Object v1_37 = com.blankj.utilcode.util.p1.M();
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_37, "getNowString()");
                                                                            v12_9.setReplyTime(v1_37);
                                                                            Object v1_38 = v2_20.element;
                                                                            Object v2_21 = v12_9.getNickName();
                                                                            int v4_45 = new StringBuilder();
                                                                            v4_45.append("sendCommentReply 成功 sendBtn=");
                                                                            v4_45.append(v1_38);
                                                                            v4_45.append(" nick=");
                                                                            v4_45.append(v2_21);
                                                                            v14_3.h1(v4_45.toString());
                                                                            v7_0.a = v10_3;
                                                                            v7_0.b = v10_3;
                                                                            v7_0.c = v10_3;
                                                                            v7_0.d = v10_3;
                                                                            v7_0.e = v10_3;
                                                                            v7_0.f = v10_3;
                                                                            v7_0.i = 13;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v3_2) {
                                                                                v16 = 1;
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                    Object v1_29 = v1_15.element;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_29);
                                                                    int v4_41 = ((com.yunke.rpa.uni.UiObject) v1_29);
                                                                    v7_0.a = v14_1;
                                                                    v7_0.b = v12_9;
                                                                    v7_0.c = v11_2;
                                                                    v7_0.d = v2_20;
                                                                    v7_0.e = v10_3;
                                                                    v7_0.f = v10_3;
                                                                    v7_0.i = 12;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v4_41, 0, 0, v7_0, 3, 0) != v3_2) {
                                                                        v1_13 = v2_20;
                                                                        v4_19 = v11_2;
                                                                        v5_26 = v12_9;
                                                                        v8_20 = v14_1;
                                                                        v2_20 = v1_13;
                                                                        v11_2 = v4_19;
                                                                        v12_9 = v5_26;
                                                                        v14_1 = v8_20;
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v14_1.h1("sendCommentReply 未找到发送/回复按钮");
                                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                    com.yunke.rpa.api.By.a.f();
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19);
                                                                }
                                                            } else {
                                                                Object v2_19 = com.yunke.rpa.api.By.a.q(v2_0).n0("回复").w0(1);
                                                                v7_0.a = v6_16;
                                                                v7_0.b = v12_9;
                                                                v7_0.c = v9_9;
                                                                v7_0.d = v8_25;
                                                                v7_0.e = v1_15;
                                                                v7_0.f = v1_15;
                                                                v7_0.i = 11;
                                                                v2_2 = v2_19.l0(v13_0, v7_0);
                                                                if (v2_2 != v3_2) {
                                                                    v4_22 = v1_15;
                                                                    v14_1 = v6_16;
                                                                    v1_15.element = v2_2;
                                                                    if (v4_22.element != null) {
                                                                        v8_25.element = "TextView回复";
                                                                    }
                                                                    v1_15 = v4_22;
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            void v8_29 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("插入图片").w0(1);
                                                            v7_0.a = v6_16;
                                                            v7_0.b = v5_27;
                                                            v7_0.c = v12_8;
                                                            v7_0.d = v4_20;
                                                            v7_0.e = v1_15;
                                                            v7_0.f = 0;
                                                            v7_0.i = 9;
                                                            long v17_2 = v5_27;
                                                            Object v20_1 = v4_20;
                                                            void v21 = v6_16;
                                                            v10_3 = 0;
                                                            v4_24 = com.yunke.rpa.uni.BySelector.m0(v8_29, 0, v7_0, 1, 0);
                                                            if (v4_24 != v3_2) {
                                                                v8_32 = v12_8;
                                                                v9_17 = v17_2;
                                                                v12_10 = v20_1;
                                                                v6_16 = v21;
                                                                if (((com.yunke.rpa.uni.UiObject) v4_24) == null) {
                                                                    v9_9 = v8_32;
                                                                    v8_25 = v12_10;
                                                                    v12_9 = v9_17;
                                                                } else {
                                                                    int v4_29 = com.yunke.rpa.api.By.a.q(v2_0).n0("回复").w0(1);
                                                                    v7_0.a = v6_16;
                                                                    v7_0.b = v9_17;
                                                                    v7_0.c = v8_32;
                                                                    v7_0.d = v12_10;
                                                                    v7_0.e = v1_15;
                                                                    v7_0.f = v1_15;
                                                                    v7_0.i = 10;
                                                                    v4_30 = v4_29.l0(v13_0, v7_0);
                                                                    if (v4_30 != v3_2) {
                                                                        v5_31 = v1_15;
                                                                        v1_15.element = v4_30;
                                                                        if (v5_31.element != null) {
                                                                            v12_10.element = "插入图片后回复";
                                                                        }
                                                                        v9_9 = v8_32;
                                                                        v8_25 = v12_10;
                                                                        v12_9 = v9_17;
                                                                        v1_15 = v5_31;
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                        Object v1_18 = com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/d_8").w0(1);
                                                        v7_0.a = v12_1;
                                                        v7_0.b = v9_1;
                                                        v7_0.c = v5_1;
                                                        v7_0.d = v6_0;
                                                        v7_0.e = v4_2;
                                                        v7_0.f = v4_2;
                                                        v7_0.i = 8;
                                                        Object v1_19 = v1_18.l0(v13_0, v7_0);
                                                        if (v1_19 != v3_2) {
                                                            v8_1 = v5_1;
                                                            v5_0 = v4_2;
                                                            v4_0 = v1_19;
                                                            v1_20 = v5_0;
                                                            v1_20.element = v4_0;
                                                            if (v5_0.element != null) {
                                                                v6_0.element = "id_d_8";
                                                            }
                                                            v1_15 = v5_0;
                                                            v4_20 = v6_0;
                                                            v6_16 = v12_1;
                                                            v12_8 = v8_1;
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            v6_3.h1("sendCommentReply 未找到回复输入框");
                                            com.yunke.helper.ui.windows.Windows.a.d0(1);
                                            com.yunke.rpa.api.By.a.f();
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_1);
                                        }
                                    } else {
                                        Object v5_20 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                        v7_0.a = v6_3;
                                        v7_0.b = v4_5;
                                        v7_0.c = v1_4;
                                        v7_0.i = 5;
                                        v5_2 = v5_20.l0(v10_0, v7_0);
                                        if (v5_2 != v3_2) {
                                            v5_17 = ((com.yunke.rpa.uni.UiObject) v5_2);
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
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            case 1:
                Object v1_10 = ((String) v7_0.d);
                int v4_11 = ((com.yunke.repository.model.TokerContactsModel) v7_0.c);
                int v6_9 = ((com.yunke.rpa.uni.UiObject) v7_0.b);
                void v8_6 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v4_13 = v1_10;
                v1_11 = v4_11;
                v2_4 = v6_9;
                v6_10 = v8_6;
                break;
            case 2:
                v1_4 = ((String) v7_0.c);
                v4_5 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v6_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v2_1 = 0;
                v17_0 = "TextView";
                v13_0 = 2000;
                break;
            case 3:
                v1_4 = ((String) v7_0.c);
                v4_5 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v6_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v2_1 = 0;
                v17_0 = "TextView";
                v13_0 = 2000;
                break;
            case 4:
                v1_4 = ((String) v7_0.c);
                v4_5 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v6_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_3 = v2_2;
                v2_1 = 0;
                v17_0 = "TextView";
                v13_0 = 2000;
                break;
            case 5:
                v1_4 = ((String) v7_0.c);
                v4_5 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v6_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v5_2 = v2_2;
                v2_1 = 0;
                v17_0 = "TextView";
                v13_0 = 2000;
                break;
            case 6:
                v1_4 = ((String) v7_0.c);
                v4_5 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v6_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v2_1 = 0;
                v17_0 = "TextView";
                v13_0 = 2000;
                break;
            case 7:
                v1_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.f);
                v4_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.e);
                v6_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.d);
                void v8_3 = ((String) v7_0.c);
                v9_1 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v12_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v19 = 0;
                v5_1 = v8_3;
                v8_4 = v2_2;
                v2_0 = "TextView";
                v13_0 = 2000;
                break;
            case 8:
                v1_20 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.f);
                int v4_51 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.e);
                v6_0 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.d);
                v8_1 = ((String) v7_0.c);
                v9_1 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v12_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v19 = 0;
                v5_0 = v4_51;
                v4_0 = v2_2;
                v2_0 = "TextView";
                v13_0 = 2000;
                break;
            case 9:
                v1_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.e);
                int v4_49 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.d);
                int v6_20 = ((String) v7_0.c);
                void v8_39 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                int v9_22 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v8_32 = v6_20;
                v6_16 = v9_22;
                v9_17 = v8_39;
                v12_10 = v4_49;
                v19 = 0;
                v10_3 = 0;
                v4_24 = v2_2;
                v2_0 = "TextView";
                v13_0 = 2000;
                break;
            case 10:
                v1_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.f);
                int v4_46 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.e);
                v12_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.d);
                v8_32 = ((String) v7_0.c);
                v9_17 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v6_16 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v19 = 0;
                v10_3 = 0;
                v5_31 = v4_46;
                v4_30 = v2_2;
                v2_0 = "TextView";
                v13_0 = 2000;
                break;
            case 11:
                v1_15 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.f);
                v4_22 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.e);
                v8_25 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.d);
                v9_9 = ((String) v7_0.c);
                v12_9 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v14_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v19 = 0;
                v10_3 = 0;
                break;
            case 12:
                v1_13 = ((kotlin.jvm.internal.Ref$ObjectRef) v7_0.d);
                v4_19 = ((String) v7_0.c);
                v5_26 = ((com.yunke.repository.model.TokerContactsModel) v7_0.b);
                v8_20 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v10_3 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v2_2);
                v16 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    public static final synthetic Object l0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.model.TokerContactsModel p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.b1(p1, p2, p3, p4);
    }

    private final Object l1(String p19, com.yunke.repository.model.TokerContactsModel p20, kotlin.coroutines.Continuation p21)
    {
        StringBuilder v2_1;
        if (!(p21 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$l0)) {
            v2_1 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$l0(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$l0) p21);
            long v3_25 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$l0) p21).g;
            if ((v3_25 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$l0) p21).g = (v3_25 - -2147483648);
            }
        }
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$l0 v6 = v2_1;
        long v3_13;
        void v5_1;
        void v4_3;
        int v21_1;
        void v10_0;
        int v8_7;
        void v10_1;
        int v14;
        int v8_8;
        void v5_22;
        long v3_17;
        void v11_1;
        void v4_7;
        long v3_1;
        void v4_8;
        int v13_1;
        void v4_11;
        Object v1_13;
        long v9_3;
        int v8_1;
        void v5_15;
        long v3_11;
        Object v1_1;
        long v3_12;
        void v5_17;
        long v9_6;
        Object v1_7 = v6.e;
        StringBuilder v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                v21_1 = 0;
                kotlin.ResultKt.throwOnFailure(v1_7);
                if (this.e.getDirectMsgSwitch() == 1) {
                    Object v1_4 = p20.getThirdUserId();
                    long v3_4 = p20.getNickName();
                    void v5_5 = new StringBuilder();
                    v5_5.append(v1_4);
                    v5_5.append(v3_4);
                    Object v1_5 = v5_5.toString();
                    if (!this.k.k0().contains(v1_5)) {
                        this.k.b(v1_5, p20.getNickName(), p20.getThirdUserId());
                        Object v1_6 = p20.getThirdUserId();
                        long v3_9 = this.p1(p19);
                        void v5_8 = new StringBuilder();
                        v5_8.append("sendPrivateMessage 进入私信 uid=");
                        v5_8.append(v1_6);
                        v5_8.append(" ");
                        v5_8.append(v3_9);
                        void v0_1 = this.h1(v5_8.toString());
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.w()) {
                            v6.a = v0_1;
                            v1_1 = p19;
                            v6.b = p19;
                            v3_1 = p20;
                            v6.c = p20;
                            v6.g = 1;
                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                v8_1 = v0_1;
                                void v5_13 = com.yunke.rpa.api.By.a.q("EditText").r(1).w0(1);
                                v6.a = v8_1;
                                v6.b = v1_1;
                                v6.c = v3_1;
                                v6.g = 2;
                                void v5_14 = v5_13.l0(2000, v6);
                                if (v5_14 != v2_2) {
                                    v5_1 = v1_1;
                                    v1_7 = v5_14;
                                    Object v1_12 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                    if (v1_12 != null) {
                                        v3_11 = v1_12;
                                        v1_13 = v3_1;
                                        v9_3 = v5_1;
                                        v10_0 = v8_1;
                                        if (v3_11 != 0) {
                                            v6.a = v10_0;
                                            v6.b = v9_3;
                                            v6.c = v1_13;
                                            v6.d = v3_11;
                                            v6.g = 4;
                                            v13_1 = v21_1;
                                            v14 = 1;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6, 3, 0) != v2_2) {
                                                v4_7 = v1_13;
                                                v8_7 = v9_3;
                                                v5_17 = v10_0;
                                                v6.a = v5_17;
                                                v6.b = v8_7;
                                                v6.c = v4_7;
                                                v6.d = v3_11;
                                                v6.g = 5;
                                                if (kotlinx.coroutines.DelayKt.delay(800, v6) != v2_2) {
                                                    v3_11.K0(v8_7, v13_1);
                                                    v6.a = v5_17;
                                                    v6.b = v8_7;
                                                    v6.c = v4_7;
                                                    v6.d = 0;
                                                    v6.g = 6;
                                                    if (kotlinx.coroutines.DelayKt.delay(800, v6) != v2_2) {
                                                        v3_12 = v4_7;
                                                        v4_8 = v8_7;
                                                        v8_8 = v5_17;
                                                        com.yunke.rpa.api.By.a.f();
                                                        v6.a = v8_8;
                                                        v6.b = v4_8;
                                                        v6.c = v3_12;
                                                        v6.g = 7;
                                                        if (kotlinx.coroutines.DelayKt.delay(800, v6) != v2_2) {
                                                            Object v1_29 = com.yunke.rpa.api.By.a.q("ImageView").v("发送").r(v14);
                                                            v6.a = v8_8;
                                                            v6.b = v4_8;
                                                            v6.c = v3_12;
                                                            v6.g = 8;
                                                            v1_7 = v1_29.l0(2000, v6);
                                                            if (v1_7 != v2_2) {
                                                                v9_6 = v3_12;
                                                                v10_1 = v4_8;
                                                                v11_1 = v8_8;
                                                                long v3_15 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                if (v3_15 != 0) {
                                                                    if ((!v3_15.isClickable()) || (!v3_15.isEnabled())) {
                                                                        v6.a = v11_1;
                                                                        v6.b = v10_1;
                                                                        v6.c = v9_6;
                                                                        v6.g = 9;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_15, 0, 0, v6, 3, 0) != v2_2) {
                                                                            v3_17 = v9_6;
                                                                            v4_11 = v10_1;
                                                                            v5_22 = v11_1;
                                                                            v9_6 = v3_17;
                                                                            v10_1 = v4_11;
                                                                            v11_1 = v5_22;
                                                                            void v11_2 = v11_1.d1("发送私信成功");
                                                                            v9_6.setDirectMsg(v10_1);
                                                                            Object v1_35 = com.blankj.utilcode.util.p1.M();
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_35, "getNowString()");
                                                                            v9_6.setDirectMsgTime(v1_35);
                                                                            Object v1_36 = v9_6.getThirdUserId();
                                                                            long v3_20 = new StringBuilder();
                                                                            v3_20.append("sendPrivateMessage 成功 uid=");
                                                                            v3_20.append(v1_36);
                                                                            v11_2.h1(v3_20.toString());
                                                                            com.yunke.rpa.api.By.a.f();
                                                                            v6.a = 0;
                                                                            v6.b = 0;
                                                                            v6.c = 0;
                                                                            v6.g = 10;
                                                                            v3_13 = 1000;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                                com.yunke.rpa.api.By.a.f();
                                                                                v6.g = 11;
                                                                                if (kotlinx.coroutines.DelayKt.delay(v3_13, v6) != v2_2) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14);
                                                                                } else {
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v3_15.s();
                                                                    }
                                                                } else {
                                                                    v11_1.h1("sendPrivateMessage 未找到发送按钮 ImageView.desc发送");
                                                                    com.yunke.rpa.api.By.a.f();
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_1);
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
                                            v10_0.h1("sendPrivateMessage 未找到输入框 EditText");
                                            com.yunke.rpa.api.By.a.f();
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_1);
                                        }
                                    } else {
                                        Object v1_17 = com.yunke.rpa.api.By.a.q("EditText").r0("输入你的问题").r(1);
                                        v6.a = v8_1;
                                        v6.b = v5_1;
                                        v6.c = v3_1;
                                        v6.g = 3;
                                        v1_7 = v1_17.l0(2000, v6);
                                        if (v1_7 != v2_2) {
                                            v4_3 = v5_1;
                                            v5_15 = v8_1;
                                            v3_11 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                            v1_13 = v3_1;
                                            v9_3 = v4_3;
                                            v10_0 = v5_15;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            v0_1.h1("sendPrivateMessage toSendMgsPage 失败");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        Object v1_53 = kotlin.text.StringsKt.take(v1_5, 32);
                        StringBuilder v2_6 = new StringBuilder();
                        v2_6.append("私信跳过：历史已发 key=");
                        v2_6.append(v1_53);
                        v2_6.append("…");
                        this.h1(v2_6.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            case 1:
                v21_1 = 0;
                v3_1 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                void v5_3 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v1_1 = v5_3;
                break;
            case 2:
                v21_1 = 0;
                v3_1 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                v5_1 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                v21_1 = 0;
                v3_1 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                v4_3 = ((String) v6.b);
                v5_15 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 4:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6.d);
                v4_7 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                void v5_27 = ((String) v6.b);
                int v8_15 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v8_7 = v5_27;
                v5_17 = v8_15;
                v13_1 = 0;
                v14 = 1;
                break;
            case 5:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6.d);
                v4_7 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                v8_7 = ((String) v6.b);
                v5_17 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v13_1 = 0;
                v14 = 1;
                break;
            case 6:
                v3_12 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                v4_8 = ((String) v6.b);
                v8_8 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14 = 1;
                v13_1 = 0;
                break;
            case 7:
                v3_12 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                v4_8 = ((String) v6.b);
                v8_8 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14 = 1;
                v13_1 = 0;
                break;
            case 8:
                v3_12 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                v4_8 = ((String) v6.b);
                v8_8 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14 = 1;
                v13_1 = 0;
                break;
            case 9:
                v3_17 = ((com.yunke.repository.model.TokerContactsModel) v6.c);
                v4_11 = ((String) v6.b);
                v5_22 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14 = 1;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14 = 1;
                v3_13 = 1000;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public static final synthetic void m0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, String p1)
    {
        p0.d1(p1);
        return;
    }

    private final boolean m1()
    {
        if (this.e.getCommentFilterSwitch() != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public static final synthetic void n0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, String p1)
    {
        p0.h1(p1);
        return;
    }

    private final void n1(boolean p2)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p2);
        v0.d0(p2);
        return;
    }

    public static final synthetic Object o0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i1(p1);
    }

    private final void o1(com.yunke.helper.newScript.core.ScriptResult p7)
    {
        com.yunke.util.ActivityUtil v0_2;
        if (this.e.getFollowMax() >= this.k.j0().size()) {
            v0_2 = this.k.j0().size();
        } else {
            v0_2 = this.e.getFollowMax();
        }
        android.app.Application v1_2;
        if (this.k.Z() < this.e.getTodayFollowMax()) {
            v1_2 = "";
        } else {
            v1_2 = "今日关注人数已达上限\n";
        }
        String v2_4;
        if (!this.k.u0()) {
            v2_4 = "";
        } else {
            v2_4 = "搜索视频已浏览完\n";
        }
        int v4_1 = this.k.Z();
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append(v1_2);
        v5_1.append(v2_4);
        v5_1.append("本次执行");
        v5_1.append(v0_2);
        v5_1.append("次，关注");
        v5_1.append(v4_1);
        v5_1.append("人");
        com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), v5_1.toString(), 0, "", -1);
        if ((p7 instanceof com.yunke.helper.newScript.core.ScriptResult$Success)) {
            android.content.Intent v7_3 = new android.content.Intent();
            v7_3.setClassName(com.yunke.helper.a0.n().p().a(), "com.yunke.helper.ui.tiktok.TokerRecordActivity");
            android.app.Application v1_9 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "mContext");
            com.yunke.util.ActivityUtil.a.a(v1_9, v7_3);
        }
        return;
    }

    public static final synthetic Object p0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.rpa.uni.UiObject p1, com.yunke.repository.model.TokerContactsModel p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.k1(p1, p2, p3, p4);
    }

    private final String p1(String p5)
    {
        if (p5.length() != 0) {
            String v5_1;
            String v0_2 = p5.length();
            String v2 = kotlin.text.StringsKt.take(p5, 48);
            if (p5.length() <= 48) {
                v5_1 = "";
            } else {
                v5_1 = "…";
            }
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("len=");
            v1_1.append(v0_2);
            v1_1.append(" preview=");
            v1_1.append(v2);
            v1_1.append(v5_1);
            return v1_1.toString();
        } else {
            return "空";
        }
    }

    public static final synthetic Object q0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, String p1, com.yunke.repository.model.TokerContactsModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.l1(p1, p2, p3);
    }

    private final Object q1(com.yunke.repository.db.table.TokerTiktokAvatarModel p9, com.yunke.repository.model.TokerExecuteUserModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$m0 v11_10;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$m0 v11_2 = new java.io.File(p9.getImgPath());
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript$m0 v11_7 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v11_2.getName(), okhttp3.RequestBody.Companion.create(v11_2, okhttp3.MediaType.Companion.parse("*/*")))).execute().body());
        if (v11_7 == null) {
            v11_10 = 0;
        } else {
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript$m0 v11_9 = ((com.yunke.common.net.entity.FileEntity) v11_7.getData());
            if (v11_9 == null) {
            } else {
                v11_10 = v11_9.getFilePath();
            }
        }
        if (v11_10 == null) {
            v11_10 = "";
        }
        if (v11_10.length() > 0) {
            p10.setAvatar(v11_10);
            p9.setUrl(v11_10);
            p9.setUploadTime(new java.util.Date());
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript$m0 v11_11 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_11, "mContext");
            com.yunke.repository.db.AppDB.Companion.get(v11_11).getAppAvatarDao().updateAvatar(p9);
            kotlin.collections.CollectionsKt.removeAll(this.k.l0(), new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$m0(p9));
            this.k.l0().add(p9);
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic String r0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, String p1)
    {
        return p0.p1(p1);
    }

    public static final synthetic Object s0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p0, com.yunke.repository.db.table.TokerTiktokAvatarModel p1, com.yunke.repository.model.TokerExecuteUserModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.q1(p1, p2, p3);
    }

    private final Object t0(kotlin.coroutines.Continuation p5)
    {
        String v0_3;
        if (!(p5 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a)) {
            v0_3 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a(this, p5);
        } else {
            v0_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a) p5);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a) p5).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$a) p5).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Success v5_1 = v0_3.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_3.c = 1;
            if (com.yunke.helper.script.util.TiktokScriptUtil.a.s(v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        return com.yunke.helper.newScript.core.StepResult$Success.b;
    }

    private final Object u0(com.yunke.repository.model.TokerContactsModel p13, kotlin.coroutines.Continuation p14)
    {
        void v0_2;
        if (!(p14 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b)) {
            v0_2 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b) p14);
            IllegalStateException v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b) p14).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$b) p14).f = (v1_2 - -2147483648);
            }
        }
        StringBuilder v2_1;
        void v0_4;
        IllegalStateException v1_3;
        Boolean v13_6;
        int v14_6 = v0_2.d;
        IllegalStateException v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_6);
            int v14_10 = com.yunke.rpa.api.By.a.q("TextView").z("男").x("岁");
            v0_2.a = this;
            v0_2.b = p13;
            v0_2.f = 1;
            v14_6 = v14_10.l0(1000, v0_2);
            if (v14_6 != v1_1) {
                v2_1 = this;
                int v14_11 = ((com.yunke.rpa.uni.UiObject) v14_6);
                com.yunke.rpa.uni.BySelector v7_3 = com.yunke.rpa.api.By.a.q("TextView").z("女").x("岁");
                v0_2.a = v2_1;
                v0_2.b = p13;
                v0_2.c = v14_11;
                v0_2.f = 2;
                void v0_3 = v7_3.l0(1000, v0_2);
                if (v0_3 != v1_1) {
                    v1_3 = p13;
                    v13_6 = v14_11;
                    v14_6 = v0_3;
                    v0_4 = v2_1;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                p13 = ((com.yunke.repository.model.TokerContactsModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v13_6 = ((com.yunke.rpa.uni.UiObject) v0_2.c);
                    v1_3 = ((com.yunke.repository.model.TokerContactsModel) v0_2.b);
                    v0_4 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_6);
                }
            }
        }
        Boolean v13_10;
        int v14_13 = ((com.yunke.rpa.uni.UiObject) v14_6);
        if (v13_6 == null) {
            if (v14_13 == 0) {
                v13_10 = -1;
            } else {
                v13_10 = v0_4.K0(String.valueOf(v14_13.F()), "女");
            }
        } else {
            v13_10 = v0_4.K0(String.valueOf(v13_6.F()), "男");
        }
        if (v13_10 > null) {
            int v14_14 = v1_3.getLabels();
            StringBuilder v2_5 = new StringBuilder();
            v2_5.append(v14_14);
            v2_5.append(",");
            v2_5.append(v13_10);
            v2_5.append("岁");
            v1_3.setLabels(v2_5.toString());
        }
        if ((v13_10 <= null) || ((v0_4.e.getAgeGroupMin() < v13_10) && (v0_4.e.getAgeGroupMax() > v13_10))) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            v0_4.d1("年龄不符合");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object v0(kotlin.coroutines.Continuation p3)
    {
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            StringBuilder v0_6 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "mContext");
            com.yunke.helper.newScript.core.StepResult$Success v3_8 = com.yunke.helper.utils.AppUtils.a.i(v0_6);
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append("appVersion: ");
            v0_1.append(v3_8);
            this.x(v0_1.toString());
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("已装版本：抖音V");
            v0_4.append(v3_8);
            this.d1(v0_4.toString());
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        } else {
            this.d1("未安装抖音...");
            return new com.yunke.helper.newScript.core.StepResult$Failed("未安装抖音");
        }
    }

    private final boolean w0(com.yunke.repository.model.TokerContactsModel p11)
    {
        if (!kotlin.text.StringsKt.contains$default(p11.getFollower(), "万+", 0, 2, 0)) {
            if (!kotlin.text.StringsKt.contains$default(p11.getFollower(), "万", 0, 2, 0)) {
                if (Integer.parseInt(p11.getFollower()) < this.e.getFollowerMin()) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if (this.e.getFollowerMin() > 10000) {
                    if ((Double.parseDouble(kotlin.text.StringsKt.replace$default(p11.getFollower(), "万", "", 0, 4, 0)) * ((double) 10000)) < ((double) this.e.getFollowerMin())) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
        } else {
            return 1;
        }
    }

    private final Object x0(com.yunke.repository.model.TokerContactsModel p18, kotlin.coroutines.Continuation p19)
    {
        void v2_2;
        if (!(p19 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$c)) {
            v2_2 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$c(this, p19);
        } else {
            v2_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$c) p19);
            com.yunke.rpa.uni.UiObject v3_4 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$c) p19).g;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$c) p19).g = (v3_4 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v4_1;
        int v7_3;
        com.yunke.rpa.uni.UiObject v4_7;
        int v5_1;
        void v2_3;
        com.yunke.rpa.uni.UiObject v3_0;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v13_0;
        Boolean v1_1 = v2_2.e;
        com.yunke.rpa.uni.UiObject v3_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v4_2 = v2_2.g;
        if (v4_2 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            Boolean v1_14 = com.yunke.rpa.api.By.a.q("TextView").w("男男");
            v2_2.a = this;
            v2_2.g = 1;
            v1_1 = v1_14.l0(1000, v2_2);
            if (v1_1 != v3_3) {
                v13_0 = this;
                v4_7 = ((com.yunke.rpa.uni.UiObject) v1_1);
                Boolean v1_17 = com.yunke.rpa.api.By.a.q("TextView").w("女女");
                v2_2.a = v13_0;
                v2_2.b = v4_7;
                v2_2.g = 2;
                v1_1 = v1_17.l0(1000, v2_2);
                if (v1_1 != v3_3) {
                    Boolean v1_18 = ((com.yunke.rpa.uni.UiObject) v1_1);
                    String v14_4 = com.yunke.rpa.api.By.a.q("TextView").z("男").x("岁");
                    v2_2.a = v13_0;
                    v2_2.b = v4_7;
                    v2_2.c = v1_18;
                    v2_2.g = 3;
                    int v7_2 = v14_4.l0(1000, v2_2);
                    if (v7_2 != v3_3) {
                        v4_1 = v1_18;
                        v1_1 = v7_2;
                        v7_3 = v4_7;
                        Boolean v1_19 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        int v5_0 = com.yunke.rpa.api.By.a.q("TextView").z("女").x("岁");
                        v2_2.a = v13_0;
                        v2_2.b = v7_3;
                        v2_2.c = v4_1;
                        v2_2.d = v1_19;
                        v2_2.g = 4;
                        void v2_1 = v5_0.l0(1000, v2_2);
                        if (v2_1 != v3_3) {
                            v3_0 = v1_19;
                            v1_1 = v2_1;
                            v5_1 = v7_3;
                            v2_3 = v13_0;
                        } else {
                            return v3_3;
                        }
                    }
                }
            }
        } else {
            if (v4_2 == 1) {
                com.yunke.rpa.uni.UiObject v4_5 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_2.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v13_0 = v4_5;
            } else {
                if (v4_2 == 2) {
                    v4_7 = ((com.yunke.rpa.uni.UiObject) v2_2.b);
                    v13_0 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_2.a);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v4_2 == 3) {
                        v4_1 = ((com.yunke.rpa.uni.UiObject) v2_2.c);
                        v7_3 = ((com.yunke.rpa.uni.UiObject) v2_2.b);
                        v13_0 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_2.a);
                        kotlin.ResultKt.throwOnFailure(v1_1);
                    } else {
                        if (v4_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v3_0 = ((com.yunke.rpa.uni.UiObject) v2_2.d);
                            v4_1 = ((com.yunke.rpa.uni.UiObject) v2_2.c);
                            v5_1 = ((com.yunke.rpa.uni.UiObject) v2_2.b);
                            v2_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v2_2.a);
                            kotlin.ResultKt.throwOnFailure(v1_1);
                        }
                    }
                }
            }
        }
        Boolean v1_4 = ((com.yunke.rpa.uni.UiObject) v1_1);
        if ((v2_3.e.getSex() != 1) || ((v4_1 == null) && (v1_4 == null))) {
            if ((v2_3.e.getSex() != 2) || ((v5_1 == 0) && (v3_0 == null))) {
                if ((v5_1 != 0) || ((v3_0 != null) || ((v4_1 != null) || (v1_4 != null)))) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                } else {
                    v2_3.d1("性别不符合条件");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                v2_3.d1("性别为{男}不符合条件");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            v2_3.d1("性别为{女}不符合条件");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final boolean y0()
    {
        if (!this.k.y0()) {
            if (!this.k.A0()) {
                if (!this.k.B0()) {
                    if (this.k.t0()) {
                        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v2_1 = (System.currentTimeMillis() / ((long) 60000));
                        if ((com.yunke.util.TaskAutoManager.a.n("key_auto_task_queue_wx")) || ((v2_1 - (this.k.R() / ((long) 60000))) > 40)) {
                            this.x("自动任务到时间中断");
                            this.k.f1(1);
                            return 1;
                        }
                    }
                    int v0_12;
                    int v0_10 = com.yunke.helper.script.Script.a;
                    if ((!v0_10.h()) && (v0_10.o())) {
                        v0_12 = 0;
                    } else {
                        v0_12 = 1;
                    }
                    if ((v0_12 != 0) && (this.k.f0() == 0)) {
                        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v2_6 = this.k;
                        v2_6.Y0((v2_6.f0() + 1));
                        this.x("任务主动中断");
                    }
                    return v0_12;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final Object z0(com.yunke.repository.model.TokerContactsModel p10, kotlin.coroutines.Continuation p11)
    {
        Boolean v10_2;
        if (!(p11 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d)) {
            v10_2 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d(this, p11);
        } else {
            v10_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d) p11);
            String v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d) p11).d;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d) p11).d = (v0_2 - -2147483648);
            }
        }
        Boolean v10_3;
        boolean v11_1 = v10_2.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = v10_2.d;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            boolean v11_4 = com.yunke.rpa.api.By.a.q("TextView").r0("IP：");
            v10_2.a = this;
            v10_2.d = 1;
            v11_1 = v11_4.l0(1000, v10_2);
            if (v11_1 != v0_1) {
                v10_3 = this;
            } else {
                return v0_1;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v10_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v10_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            }
        }
        boolean v11_6 = ((com.yunke.rpa.uni.UiObject) v11_1);
        if (v11_6) {
            boolean v11_8 = kotlin.text.StringsKt.replace$default(v11_6.Q0().toString(), "IP：", "", 0, 4, 0);
            if (v11_8.length() != 0) {
                java.util.Iterator v3_4 = v10_3.e.getLocations();
                java.util.ArrayList v4_2 = new java.util.ArrayList();
                java.util.Iterator v3_5 = v3_4.iterator();
                while (v3_5.hasNext()) {
                    Object v5_2 = v3_5.next();
                    if (kotlin.text.StringsKt.contains$default(v11_8, ((String) v5_2), 0, 2, 0)) {
                        v4_2.add(v5_2);
                    }
                }
                if (!v4_2.isEmpty()) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                } else {
                    v10_3.d1("地址不符合");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                v10_3.d1("地址不符合");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            v10_3.d1("地址不符合");
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    protected Object A(kotlin.coroutines.Continuation p5)
    {
        void v0_4;
        if (!(p5 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e0)) {
            v0_4 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e0(this, p5);
        } else {
            v0_4 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e0) p5);
            Object v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e0) p5).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$e0) p5).d = (v1_2 - -2147483648);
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
                v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        v0_2.e1().S0();
        return kotlin.Unit.INSTANCE;
    }

    protected java.util.List m()
    {
        java.util.List v1_8 = new com.yunke.helper.newScript.core.ScriptStep$Logic("初始化任务配置", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$h(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v11_1 = new com.yunke.helper.newScript.core.ScriptStep$Logic("检查应用安装", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$i(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v12_2 = new com.yunke.helper.newScript.core.ScriptStep$Logic("启动抖音并进入首页", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$j(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v13_4 = new com.yunke.helper.newScript.core.ScriptStep$Logic("获取登录账号信息", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$k(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v14_5 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入搜索页面并搜索关键词", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$l(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v15_5 = new com.yunke.helper.newScript.core.ScriptStep$Logic("进入第一个视频", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$m(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep$Loop v16_4 = new com.yunke.helper.newScript.core.ScriptStep$Loop("处理视频列表", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$n(this, 0), com.yunke.helper.script.tiktok.TokerTiktokVideoScript$o.a, new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$p(this, 0), com.yunke.helper.newScript.core.LoopErrorStrategy.a, new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$f(this, 0), 0, 2, 0, 0, 832, 0);
        com.yunke.helper.newScript.core.ScriptStep$Logic v17_5 = new com.yunke.helper.newScript.core.ScriptStep$Logic("返回首页并清理", new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$g(this, 0), 0, 0, 0, 0, 60, 0);
        com.yunke.helper.newScript.core.ScriptStep[] v2_10 = new com.yunke.helper.newScript.core.ScriptStep[8];
        v2_10[0] = v1_8;
        v2_10[1] = v11_1;
        v2_10[2] = v12_2;
        v2_10[3] = v13_4;
        v2_10[4] = v14_5;
        v2_10[5] = v15_5;
        v2_10[6] = v16_4;
        v2_10[7] = v17_5;
        return kotlin.collections.CollectionsKt.listOf(v2_10);
    }

    protected java.util.List t()
    {
        return com.yunke.helper.script.tiktok.TokerTiktokNodes.a.a();
    }

    protected String v()
    {
        return this.j;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p5, kotlin.coroutines.Continuation p6)
    {
        void v0_3;
        if (!(p6 instanceof com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d0)) {
            v0_3 = new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d0(this, p6);
        } else {
            v0_3 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d0) p6);
            boolean v1_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d0) p6).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$d0) p6).e = (v1_2 - -2147483648);
            }
        }
        void v0_2;
        String v6_1 = v0_3.c;
        boolean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            this.g1(p5);
            v0_3.a = this;
            v0_3.b = p5;
            v0_3.e = 1;
            if (this.Y0(v0_3) != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p5 = ((com.yunke.helper.newScript.core.ScriptResult) v0_3.b);
                v0_2 = ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        if (v0_2.f.length() > 0) {
            v0_2 = v0_2.c1(v0_2.f, (p5 instanceof com.yunke.helper.newScript.core.ScriptResult$Success));
        }
        v0_2.o1(p5);
        return kotlin.Unit.INSTANCE;
    }
}
