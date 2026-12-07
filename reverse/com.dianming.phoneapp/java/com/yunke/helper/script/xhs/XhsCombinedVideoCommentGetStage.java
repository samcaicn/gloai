package com.yunke.helper.script.xhs;
public final class XhsCombinedVideoCommentGetStage {
    public static final com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage a = None;
    private static java.util.List b = None;
    private static boolean c = False;
    private static java.util.List d = None;
    private static com.yunke.repository.model.TiktokSendActionModel e = None;
    private static com.yunke.repository.model.TiktokSendActionModel f = None;
    private static com.yunke.repository.model.WechatVideoCommentTaskModel g = None;
    public static final int h = 3;
    private static int i;
    private static boolean j;
    private static int k;
    private static String l;
    private static String m;
    private static String n;
    private static int o;
    private static boolean p;
    public static final int q;

    static XhsCombinedVideoCommentGetStage()
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.a = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b = new java.util.ArrayList();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d = new java.util.ArrayList();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.i = 50;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.l = "";
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.m = "";
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.n = "";
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.q = 8;
        return;
    }

    private XhsCombinedVideoCommentGetStage()
    {
        return;
    }

    public static final synthetic Object A(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p2, String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        return p0.u0(p1, p2, p3, p4, p5);
    }

    public static final synthetic Object B(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w0(p1);
    }

    public static final synthetic Object C(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x0(p1, p2);
    }

    private final Object D(String p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d.add(p1);
        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d.size() > 1000) {
            kotlin.Unit v1_6 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d;
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.drop(v1_6, (v1_6.size() / 2)));
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object E(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.o;
            if (v1_1 == null) {
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.o = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object F(String p6, kotlin.coroutines.Continuation p7)
    {
        int v7_0 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
        if (v7_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v7_0 = 0;
        }
        int v7_2 = v7_0.getTimeFilterDays();
        int v0_2 = com.yunke.helper.script.Script.a.n();
        long v1_1 = new StringBuilder();
        v1_1.append("当前获取的时间");
        v1_1.append(p6);
        v1_1.append("---");
        v1_1.append(v7_2);
        com.yunke.util.j.a(v0_2, v1_1.toString());
        int v0_0 = 0;
        if (v7_2 > 0) {
            Integer v6_2 = ((int) ((System.currentTimeMillis() - com.blankj.utilcode.util.p1.X0(p6)) / ((long) 86400000)));
            if (v6_2 >= null) {
                if (v6_2 >= v7_2) {
                    v0_0 = 2;
                }
            } else {
                v0_0 = 1;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
        }
    }

    private final Object G(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$a)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$a) p7);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$a) p7).c = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            Boolean v7_5 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("图片,第").w0(1);
            v0_2.c = 1;
            v7_1 = v7_5.l0(1000, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v7_1) == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object H(kotlin.coroutines.Continuation p7)
    {
        int v0_3;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$b)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$b(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$b) p7);
            int v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$b) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$b) p7).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (this.o0(1000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            com.yunke.rpa.uni.UiObject v7_10;
            int v1_4 = v7_8.size();
            if (v1_4 == 1) {
                v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
            } else {
                if (v1_4 == 2) {
                    v7_10 = ((com.yunke.rpa.uni.UiObject) v7_8.get(0));
                } else {
                    v7_10 = 0;
                }
            }
            if (v7_10 != null) {
                return v7_10;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object J(kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.j = 0;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d.clear();
        int v4_10 = com.yunke.common.utils.b0.h("key_xhs_combined_video_comment_history", "");
        if (!android.text.TextUtils.isEmpty(v4_10)) {
            int v4_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v4_10, new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$getHistory$fromJson$1().getType()));
            if ((v4_2 != 0) && (!v4_2.isEmpty())) {
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d.addAll(v4_2);
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.j = 1;
            }
            int v4_6 = com.yunke.helper.script.Script.a.n();
            java.util.List v0_5 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d);
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("记录---");
            v1_5.append(v0_5);
            com.yunke.util.j.a(v4_6, v1_5.toString());
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object K(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$c)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$c(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$c) p7);
            boolean v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$c) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$c) p7).c = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.a;
        boolean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            String v7_5 = com.yunke.rpa.api.By.a.q("android.widget.FrameLayout").z("图片,第").w0(1);
            v0_2.c = 1;
            v7_1 = v7_5.l0(1000, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        String v7_8 = ((com.yunke.rpa.uni.UiObject) v7_1);
        if (v7_8 != null) {
            String v7_13 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(0, v7_8.l().bottom, com.blankj.utilcode.util.g1.d(), com.blankj.utilcode.util.g1.c()).m("TextView"), 0, 1, 0);
            if ((v7_13 != null) && (!v7_13.isEmpty())) {
                String v7_16 = ((com.yunke.rpa.uni.UiObject) v7_13.get(0)).getText();
                if (!android.text.TextUtils.isEmpty(v7_16)) {
                    return String.valueOf(v7_16);
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private final Object L(kotlin.coroutines.Continuation p40)
    {
        String v2_1;
        if (!(p40 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$d)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$d(this, p40);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$d) p40);
            Object v3_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$d) p40).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$d) p40).h = (v3_2 - -2147483648);
            }
        }
        Object v14_2;
        com.yunke.repository.model.TiktokSendActionModel v13_2;
        int v4_10;
        Object v8_2;
        int v4_6;
        int v1_8;
        int v10_2;
        Object v5_4;
        String v7_7;
        int v4_0;
        int v1_5 = v2_1.f;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_1 = v2_1.h;
        int v10_0 = 1;
        if (v4_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_5);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
            int v1_32 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
            if ((v1_32 != 0) && (v1_32.length() != 0)) {
                int v1_34 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
                if (v1_34 != 0) {
                    return v1_34;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    return 0;
                }
            } else {
                v2_1.a = this;
                v2_1.h = 1;
                if (this.o0(2500, v2_1) != v3_1) {
                    v4_10 = this;
                    int v1_37 = com.yunke.rpa.api.By.a.D("头像,");
                    v2_1.a = v4_10;
                    v2_1.h = 2;
                    v1_5 = v1_37.l0(3000, v2_1);
                    if (v1_5 != v3_1) {
                        String v15_0;
                        int v1_1 = ((com.yunke.rpa.uni.UiObject) v1_5);
                        Object v8_0 = com.yunke.helper.script.Script.a;
                        com.yunke.repository.model.TiktokSendActionModel v13_0 = v8_0.n();
                        if (v1_1 == 0) {
                            v15_0 = 0;
                        } else {
                            v15_0 = 1;
                        }
                        Object v9_0;
                        if (v1_1 == 0) {
                            v9_0 = 0;
                        } else {
                            v9_0 = v1_1.l();
                        }
                        int v6_1 = new StringBuilder();
                        v6_1.append("userAvatarNode!=null ");
                        v6_1.append(v15_0);
                        v6_1.append(" bounds=");
                        v6_1.append(v9_0);
                        com.yunke.util.j.a(v13_0, v6_1.toString());
                        if (v1_1 != 0) {
                            int v1_7 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(v1_1.l().right, v1_1.l().top, com.blankj.utilcode.util.g1.d(), v1_1.l().bottom).m("TextView"), 0, 1, 0);
                            int v6_4 = v8_0.n();
                            if (v1_7 == 0) {
                                v10_0 = 0;
                            }
                            String v7_5 = new StringBuilder();
                            v7_5.append("tvArray!=null ");
                            v7_5.append(v10_0);
                            com.yunke.util.j.a(v6_4, v7_5.toString());
                            if ((v1_7 != 0) && (!v1_7.isEmpty())) {
                                v7_7 = "";
                                v13_2 = v1_7;
                                v1_8 = v4_10;
                                v4_0 = v1_7.size();
                                v8_2 = 0;
                                if (v8_2 >= v4_0) {
                                    int v4_4 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号：");
                                    v2_1.a = v1_8;
                                    v2_1.b = v7_7;
                                    v2_1.c = 0;
                                    v2_1.h = 4;
                                    int v4_5 = v4_4.l0(2000, v2_1);
                                    if (v4_5 != v3_1) {
                                        v5_4 = v1_8;
                                        v1_5 = v4_5;
                                        v4_6 = v7_7;
                                        int v1_22;
                                        int v1_19 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                        if (v1_19 == 0) {
                                            v1_22 = 0;
                                        } else {
                                            int v1_20 = v1_19.Q0();
                                            if (v1_20 == 0) {
                                            } else {
                                                int v1_21 = v1_20.substring(5);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "this as java.lang.String).substring(startIndex)");
                                                if (v1_21 == 0) {
                                                } else {
                                                    v1_22 = kotlin.text.StringsKt.trim(v1_21).toString();
                                                }
                                            }
                                        }
                                        int v1_25 = String.valueOf(v1_22);
                                        int v6_11 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
                                        if (v6_11 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                            v6_11 = 0;
                                        }
                                        v6_11.setId(v1_25);
                                        int v1_26 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
                                        if (v1_26 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                            v1_26 = 0;
                                        }
                                        v1_26.setName(v4_6);
                                        v2_1.a = 0;
                                        v2_1.b = 0;
                                        v2_1.h = 5;
                                        if (v5_4.o0(1000, v2_1) == v3_1) {
                                            return v3_1;
                                        }
                                    }
                                } else {
                                    v2_1.a = v1_8;
                                    v2_1.b = v13_2;
                                    v2_1.c = v7_7;
                                    v2_1.d = v8_2;
                                    v2_1.e = v4_0;
                                    v2_1.h = 3;
                                    Object v9_6 = v1_8.E(v2_1);
                                    if (v9_6 != v3_1) {
                                        v14_2 = v1_8;
                                        v10_2 = v7_7;
                                        v1_5 = v9_6;
                                        if (!((Boolean) v1_5).booleanValue()) {
                                            int v1_14 = com.yunke.helper.script.Script.a.n();
                                            String v7_10 = ((com.yunke.rpa.uni.UiObject) v13_2.get(v8_2)).Q0();
                                            Object v9_4 = new StringBuilder();
                                            v9_4.append("tvArray[");
                                            v9_4.append(v8_2);
                                            v9_4.append("] ");
                                            v9_4.append(v7_10);
                                            v9_4.append(" ");
                                            com.yunke.util.j.a(v1_14, v9_4.toString());
                                            if (v8_2 != null) {
                                                v7_7 = v10_2;
                                            } else {
                                                v7_7 = ((com.yunke.rpa.uni.UiObject) v13_2.get(v8_2)).Q0();
                                            }
                                            v8_2++;
                                            v1_8 = v14_2;
                                        } else {
                                            int v1_18 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
                                            if (v1_18 != 0) {
                                                return v1_18;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                return 0;
                                            }
                                        }
                                    }
                                }
                            } else {
                                int v1_9 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
                                if (v1_9 != 0) {
                                    return v1_9;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                    return 0;
                                }
                            }
                        } else {
                            int v1_10 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
                            if (v1_10 != 0) {
                                return v1_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                return 0;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_1 == 1) {
                v4_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
            } else {
                if (v4_1 == 2) {
                    v4_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_5);
                } else {
                    if (v4_1 == 3) {
                        v4_0 = v2_1.e;
                        v8_2 = v2_1.d;
                        v10_2 = ((String) v2_1.c);
                        v13_2 = ((java.util.List) v2_1.b);
                        v14_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v1_5);
                    } else {
                        if (v4_1 == 4) {
                            v4_6 = ((String) v2_1.b);
                            v5_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v1_5);
                        } else {
                            if (v4_1 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v1_5);
                            }
                        }
                    }
                }
            }
        }
        int v1_31 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
        if (v1_31 != 0) {
            return v1_31;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            return 0;
        }
    }

    private final Object N(String p11, String p12, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p13, kotlin.coroutines.Continuation p14)
    {
        Object v11_8;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$e)) {
            v11_8 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$e(this, p14);
        } else {
            v11_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$e) p14);
            Object v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$e) p14).f;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$e) p14).f = (v0_2 - -2147483648);
            }
        }
        String v13_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v1_1;
        int v12_11;
        String v14_2 = v11_8.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v1_0 = v11_8.f;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_2);
            p13.setComment(p12);
            v11_8.a = this;
            v11_8.b = p12;
            v11_8.c = p13;
            v11_8.f = 1;
            v14_2 = this.E(v11_8);
            if (v14_2 != v0_1) {
                v1_1 = this;
                if (!((Boolean) v14_2).booleanValue()) {
                    String v14_10 = p13.getThirdUserNickName();
                    v11_8.a = v1_1;
                    v11_8.b = p12;
                    v11_8.c = p13;
                    v11_8.f = 2;
                    v14_2 = v1_1.S(v14_10, p13, v11_8);
                    if (v14_2 != v0_1) {
                        v13_2 = p12;
                        v12_11 = p13;
                        StringBuilder v6_4;
                        String v14_11 = ((String) v14_2);
                        StringBuilder v4_3 = com.yunke.helper.script.Script.a;
                        StringBuilder v6_2 = v4_3.n();
                        String v7_4 = new StringBuilder();
                        v7_4.append("videoName===");
                        v7_4.append(v14_11);
                        com.yunke.util.j.a(v6_2, v7_4.toString());
                        if (!android.text.TextUtils.isEmpty(v14_11)) {
                            v6_4 = String.valueOf(v14_11);
                        } else {
                            v6_4 = "";
                        }
                        v12_11.setVideoName(v6_4);
                        StringBuilder v6_5 = v12_11.getThirdFriendNickName();
                        String v7_6 = v12_11.getVideoName();
                        StringBuilder v8_2 = new StringBuilder();
                        v8_2.append(v6_5);
                        v8_2.append(v13_2);
                        v8_2.append(v7_6);
                        String v13_4 = v8_2.toString();
                        StringBuilder v6_7 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d.contains(v13_4);
                        if ((!com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d.isEmpty()) && (v6_7 != null)) {
                            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k = (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k + 1);
                        } else {
                            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k = 0;
                            if (v14_11 == null) {
                                String v14_1 = v4_3.n();
                                String v2_0 = v12_11.getThirdFriendNickName();
                                int v12_1 = v12_11.getComment();
                                StringBuilder v4_1 = new StringBuilder();
                                v4_1.append(v2_0);
                                v4_1.append("--");
                                v4_1.append(v12_1);
                                v4_1.append("不是作者发的视频");
                                com.yunke.util.j.a(v14_1, v4_1.toString());
                            } else {
                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b.add(v12_11);
                                String v14_4 = v4_3.n();
                                String v2_3 = com.yunke.util.GsonUtils.a.d(v12_11);
                                StringBuilder v6_1 = new StringBuilder();
                                v6_1.append("获取内容实体---");
                                v6_1.append(v2_3);
                                com.yunke.util.j.a(v14_4, v6_1.toString());
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取评论完成");
                                String v14_7 = v4_3.n();
                                int v12_4 = v12_11.getThirdFriendNickName();
                                String v2_7 = new StringBuilder();
                                v2_7.append(v12_4);
                                v2_7.append("获取消息完成");
                                com.yunke.util.j.a(v14_7, v2_7.toString());
                            }
                            v11_8.a = 0;
                            v11_8.b = 0;
                            v11_8.c = 0;
                            v11_8.f = 3;
                            if (v1_1.D(v13_4, v11_8) == v0_1) {
                                return v0_1;
                            }
                        }
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v1_0 == 1) {
                p13 = ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) v11_8.c);
                p12 = ((String) v11_8.b);
                v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v11_8.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
            } else {
                if (v1_0 == 2) {
                    v12_11 = ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) v11_8.c);
                    v13_2 = ((String) v11_8.b);
                    v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v11_8.a);
                    kotlin.ResultKt.throwOnFailure(v14_2);
                } else {
                    if (v1_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v14_2);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object S(String p17, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p18, kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$f v3_1;
        if (!(p19 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$f)) {
            v3_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$f(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$f) p19);
            Object v4_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$f) p19).f;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$f) p19).f = (v4_2 - -2147483648);
            }
        }
        IllegalStateException v1_3;
        IllegalStateException v1_5;
        IllegalStateException v1_8;
        String v5_1;
        IllegalStateException v8_0;
        String v5_3;
        String v2_2 = v3_1.d;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_4 = v3_1.f;
        int v11 = 0;
        if (v5_4 == null) {
            int v14;
            kotlin.ResultKt.throwOnFailure(v2_2);
            String v2_5 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/nickNameTV");
            String v5_6 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/moreOperateIV");
            long v13_2 = com.yunke.helper.script.Script.a.n();
            if (v2_5 != null) {
                v14 = 0;
            } else {
                v14 = 1;
            }
            int v15;
            if (v5_6 != null) {
                v15 = 0;
            } else {
                v15 = 1;
            }
            int v6_4 = new StringBuilder();
            v6_4.append("getVideoName----");
            v6_4.append(v14);
            v6_4.append("--====--");
            v6_4.append(v15);
            com.yunke.util.j.a(v13_2, v6_4.toString());
            if ((v2_5 != null) || (v5_6 != null)) {
                if (v2_5 == null) {
                    return 0;
                } else {
                    p18.setVideoOwnerNickName(v2_5.getText().toString());
                    v3_1.a = this;
                    v3_1.f = 3;
                    if (this.U(v3_1) != v4_1) {
                        v1_5 = this;
                        v3_1.a = v1_5;
                        v3_1.b = 0;
                        v3_1.c = v11;
                        v3_1.f = 4;
                        v5_1 = v1_5.K(v3_1);
                        if (v5_1 != v4_1) {
                            v8_0 = v1_5;
                            v1_3 = v11;
                            v5_3 = ((String) v5_1);
                            if (android.text.TextUtils.isEmpty(v5_3)) {
                                v3_1.a = v8_0;
                                v3_1.b = v5_3;
                                v3_1.c = v1_3;
                                v3_1.f = 5;
                                if (v8_0.o0(500, v3_1) == v4_1) {
                                }
                            } else {
                                return v5_3;
                            }
                        }
                    }
                }
            } else {
                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                v3_1.a = this;
                v3_1.f = 1;
                v2_2 = this.T(p17, p18, v3_1);
                if (v2_2 != v4_1) {
                    v1_8 = this;
                    String v2_10 = ((String) v2_2);
                    v3_1.a = v2_10;
                    v3_1.f = 2;
                    if (v1_8.X(v3_1) != v4_1) {
                        return v2_10;
                    }
                }
            }
        } else {
            if (v5_4 == 1) {
                v1_8 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v3_1.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
            } else {
                if (v5_4 == 2) {
                    IllegalStateException v1_12 = ((String) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_2);
                    return v1_12;
                } else {
                    if (v5_4 == 3) {
                        v1_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v3_1.a);
                        kotlin.ResultKt.throwOnFailure(v2_2);
                    } else {
                        if (v5_4 == 4) {
                            v1_3 = v3_1.c;
                            String v5_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v3_1.a);
                            kotlin.ResultKt.throwOnFailure(v2_2);
                            v8_0 = v5_0;
                            v5_1 = v2_2;
                        } else {
                            if (v5_4 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v1_3 = v3_1.c;
                                v5_3 = ((String) v3_1.b);
                                v8_0 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v3_1.a);
                                kotlin.ResultKt.throwOnFailure(v2_2);
                                v11 = (v1_3 + 1);
                                if ((v11 != 1) || (!android.text.TextUtils.isEmpty(v5_3))) {
                                    if (v11 < 2) {
                                        v1_5 = v8_0;
                                    }
                                } else {
                                    return "";
                                }
                            }
                        }
                    }
                }
            }
        }
        return v4_1;
    }

    private final Object T(String p19, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p20, kotlin.coroutines.Continuation p21)
    {
        com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v1_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_0;
        if (!(p21 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$g)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$g(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$g) p21);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$g) p21).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$g) p21).i = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        int v12_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v11_1;
        kotlin.jvm.internal.Ref$IntRef v14_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v15_3;
        IllegalStateException v6_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v11_2;
        IllegalStateException v4_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v13_0;
        IllegalStateException v4_12;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v11_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v13_1;
        IllegalStateException v4_13;
        IllegalStateException v4_0;
        com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v1_2;
        int v12_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v11_0;
        int v7_6;
        Object v0_16;
        Object v0_5 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        IllegalStateException v4_9 = v1_1.i;
        long v5_3 = 1000;
        int v8_2 = 2;
        if (v4_9 == null) {
            kotlin.ResultKt.throwOnFailure(v0_5);
            v11_3 = new kotlin.jvm.internal.Ref$IntRef();
            v4_13 = v1_1;
            v13_1 = v2_0;
            v0_16 = p19;
            v1_2 = p20;
            v4_13.a = v13_1;
            v4_13.b = v0_16;
            v4_13.c = v1_2;
            v4_13.d = v11_3;
            v4_13.e = 0;
            v4_13.f = 0;
            v4_13.i = 1;
            if (v13_1.o0(2500, v4_13) != v3_0) {
                v11_0 = v1_2;
                v1_1 = v4_13;
                v4_0 = v11_3;
                v12_2 = v0_16;
                v4_0.element = (v4_0.element + 1);
                Object v0_4 = new kotlin.jvm.internal.Ref$BooleanRef();
                kotlin.jvm.internal.Ref$IntRef v14_2 = com.yunke.rpa.api.By.a.q("android.widget.Button");
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v15_2 = new StringBuilder();
                v15_2.append("作者");
                v15_2.append(v12_2);
                int v7_2 = v14_2.z(v15_2.toString());
                v1_1.a = v13_1;
                v1_1.b = v12_2;
                v1_1.c = v11_0;
                v1_1.d = v4_0;
                v1_1.e = v0_4;
                v1_1.f = v0_4;
                v1_1.i = v8_2;
                int v7_3 = v7_2.l0(v5_3, v1_1);
                if (v7_3 != v3_0) {
                    v14_3 = v12_2;
                    v15_3 = v13_1;
                    v12_3 = v4_0;
                    v13_0 = v11_0;
                    v4_1 = v0_4;
                    v11_1 = v4_1;
                    v0_5 = v7_3;
                    Object v0_6;
                    if (v0_5 == null) {
                        v0_6 = 0;
                    } else {
                        v0_6 = 1;
                    }
                    v4_1.element = v0_6;
                    Object v0_7 = com.yunke.helper.script.Script.a;
                    IllegalStateException v4_2 = v0_7.n();
                    int v7_4 = v11_1.element;
                    int v8_1 = new StringBuilder();
                    v8_1.append("getVideoTitle----type===");
                    v8_1.append(v7_4);
                    com.yunke.util.j.a(v4_2, v8_1.toString());
                    if (!v11_1.element) {
                        IllegalStateException v4_5 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/matrixNickNameView");
                        if (v4_5 != null) {
                            v11_1.element = 1;
                            v13_0.setVideoOwnerNickName(v4_5.getText().toString());
                            Object v0_8 = v0_7.n();
                            IllegalStateException v4_8 = v11_1.element;
                            long v5_2 = v13_0.getVideoOwnerNickName();
                            IllegalStateException v6_1 = new StringBuilder();
                            v6_1.append("getVideoTitle----type2222===");
                            v6_1.append(v4_8);
                            v6_1.append("---");
                            v6_1.append(v5_2);
                            com.yunke.util.j.a(v0_8, v6_1.toString());
                        }
                    }
                    if (!v11_1.element) {
                        v4_12 = 1000;
                        v7_6 = 2;
                        v6_2 = v1_1;
                        v1_2 = v13_0;
                        v13_1 = v15_3;
                        v11_3 = v12_3;
                        v0_16 = v14_3;
                        if (v11_3.element < 3) {
                            v4_13 = v6_2;
                            v5_3 = v4_12;
                            v8_2 = v7_6;
                        } else {
                            return 0;
                        }
                    } else {
                        v1_1.a = v15_3;
                        v1_1.b = v14_3;
                        v1_1.c = v13_0;
                        v1_1.d = v12_3;
                        v1_1.e = 0;
                        v1_1.f = 0;
                        v1_1.i = 3;
                        v4_12 = 1000;
                        if (v15_3.o0(1000, v1_1) != v3_0) {
                            v11_2 = v13_0;
                            v13_1 = v15_3;
                            Object v0_20 = com.yunke.helper.accessibility.n.O("com.xingin.xhs:id/noteContentText");
                            if (v0_20 == null) {
                                v7_6 = 2;
                                if (v12_3.element != 2) {
                                    v6_2 = v1_1;
                                    v1_2 = v11_2;
                                } else {
                                    return "";
                                }
                            } else {
                                Object v0_12 = v0_20.getText();
                                if (!android.text.TextUtils.isEmpty(v0_12)) {
                                    return v0_12.toString();
                                } else {
                                    return "";
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_9 == 1) {
                v4_0 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.d);
                v11_0 = ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) v1_1.c);
                v12_2 = ((String) v1_1.b);
                v13_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
            } else {
                if (v4_9 == 2) {
                    v4_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.f);
                    v11_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.e);
                    v12_3 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.d);
                    v13_0 = ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) v1_1.c);
                    v14_3 = ((String) v1_1.b);
                    v15_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_5);
                } else {
                    if (v4_9 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        IllegalStateException v4_17 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.d);
                        v11_2 = ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) v1_1.c);
                        int v12_7 = ((String) v1_1.b);
                        v13_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_5);
                        v14_3 = v12_7;
                        v12_3 = v4_17;
                        v4_12 = 1000;
                    }
                }
            }
        }
        return v3_0;
    }

    private final Object V(kotlin.coroutines.Continuation p4)
    {
        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k <= 2) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            Boolean v4_6 = com.yunke.helper.script.Script.a.n();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("重复次数超过了");
            v1_1.append(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k);
            com.yunke.util.j.a(v4_6, v1_1.toString());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object X(kotlin.coroutines.Continuation p4)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.l, "motorola")) {
            if (kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 100), kotlin.random.Random.Default) >= 30) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过随机操作");
                return kotlin.Unit.INSTANCE;
            } else {
                kotlin.Unit v4_4 = this.h0(p4);
                if (v4_4 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v4_4;
                }
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object Y(kotlin.coroutines.Continuation p37)
    {
        String v2_1;
        if (!(p37 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$i)) {
            v2_1 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$i(this, p37);
        } else {
            v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$i) p37);
            Object v3_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$i) p37).d;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$i) p37).d = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v4_5;
        Object v1_7 = v2_1.b;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_7);
                if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.l, "motorola")) {
                    if (kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 100), kotlin.random.Random.Default) >= 40) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过随机操作");
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                        v2_1.a = this;
                        v2_1.d = 1;
                        if (this.o0(1500, v2_1) != v3_1) {
                            v4_5 = this;
                            String v8_3 = ((String) kotlin.collections.CollectionsKt.random(kotlin.collections.CollectionsKt.listOf(new String[] {"我", "首页"})), kotlin.random.Random.Default));
                            long v9_2 = com.yunke.helper.script.Script.a.n();
                            String v10_1 = new StringBuilder();
                            v10_1.append("执行随机操作: ");
                            v10_1.append(v8_3);
                            com.yunke.util.j.a(v9_2, v10_1.toString());
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_3, "我")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_3, "首页")) {
                                    v2_1.a = 0;
                                    v2_1.d = 6;
                                    v1_7 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v2_1);
                                    if (v1_7 != v3_1) {
                                        if (((Boolean) v1_7).booleanValue()) {
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "首页", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
                                    v2_1.a = v4_5;
                                    v2_1.d = 4;
                                    if (v4_5.o0(2000, v2_1) != v3_1) {
                                        v2_1.a = 0;
                                        v2_1.d = 5;
                                        if (v4_5.h0(v2_1) != v3_1) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了首页");
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                                com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1990654, 0);
                                v2_1.a = v4_5;
                                v2_1.d = 2;
                                if (v4_5.o0(2000, v2_1) != v3_1) {
                                    v2_1.a = 0;
                                    v2_1.d = 3;
                                    if (v4_5.h0(v2_1) != v3_1) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击了我");
                                    } else {
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            case 1:
                v4_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 2:
                v4_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 4:
                v4_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    private final Object Z(com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.p(p1));
    }

    public static final synthetic Object a(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.D(p1, p2);
    }

    private final Object a0(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$j)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$j(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$j) p14);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$j) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$j) p14).e = (v1_2 - -2147483648);
            }
        }
        int v10_4;
        Boolean v14_8;
        int v2_1;
        Boolean v14_2 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_3.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_2);
                v14_8 = this;
                v2_1 = 0;
                v0_3.a = v14_8;
                v0_3.b = v2_1;
                v0_3.e = 1;
                if (v14_8.o0(1000, v0_3) != v1_1) {
                    v10_4 = v14_8;
                    v0_3.a = v10_4;
                    v0_3.b = v2_1;
                    v0_3.e = 2;
                    v14_2 = v10_4.E(v0_3);
                    if (v14_2 != v1_1) {
                        if (!((Boolean) v14_2).booleanValue()) {
                            Boolean v14_19 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                            v0_3.a = v10_4;
                            v0_3.b = v2_1;
                            v0_3.e = 3;
                            v14_2 = v14_19.l0(500, v0_3);
                            if (v14_2 != v1_1) {
                                if (((com.yunke.rpa.uni.UiObject) v14_2) == null) {
                                    v2_1++;
                                    v0_3.a = v10_4;
                                    v0_3.b = v2_1;
                                    v0_3.e = 5;
                                    v14_2 = com.yunke.helper.script.util.XhsScriptUtil.a.f(v0_3);
                                    if (v14_2 != v1_1) {
                                        if (!((Boolean) v14_2).booleanValue()) {
                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                            v0_3.a = v10_4;
                                            v0_3.b = v2_1;
                                            v0_3.e = 6;
                                            if (v10_4.o0(1000, v0_3) != v1_1) {
                                                v14_8 = v10_4;
                                                int v10_1 = com.yunke.helper.script.Script.a.n();
                                                String v11_3 = new StringBuilder();
                                                v11_3.append("返回次数");
                                                v11_3.append(v2_1);
                                                com.yunke.util.j.a(v10_1, v11_3.toString());
                                                if (v2_1 < 10) {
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
                                    Boolean v14_24 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("收到的评论和@").w0(1);
                                    v0_3.a = v10_4;
                                    v0_3.b = v2_1;
                                    v0_3.e = 4;
                                    v14_2 = v14_24.l0(500, v0_3);
                                    if (v14_2 != v1_1) {
                                        if (((com.yunke.rpa.uni.UiObject) v14_2) == null) {
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        }
                                    } else {
                                    }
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
            case 1:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 2:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 3:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 4:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 5:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            case 6:
                v2_1 = v0_3.b;
                v10_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object b(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.E(p1);
    }

    private final boolean b0(String p9)
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        java.util.Iterator v0_1 = kotlin.text.StringsKt.split$default(v0_0.getReplyCommentKeywords(), new String[] {",", "，"}), 0, 0, 6, 0);
        boolean v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_1, 10));
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            v2_1.add(kotlin.text.StringsKt.trim(((String) v0_2.next())).toString());
        }
        java.util.Iterator v0_4 = new java.util.ArrayList();
        boolean v2_2 = v2_1.iterator();
        while (v2_2.hasNext()) {
            int v3_6 = v2_2.next();
            if (((String) v3_6).length() > 0) {
                v0_4.add(v3_6);
            }
        }
        if (!v0_4.isEmpty()) {
            if (!v0_4.isEmpty()) {
                java.util.Iterator v0_6 = v0_4.iterator();
                while (v0_6.hasNext()) {
                    if (kotlin.text.StringsKt.contains$default(p9, ((String) v0_6.next()), 0, 2, 0)) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public static final synthetic Object c(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.F(p1, p2);
    }

    private final Object c0(java.util.List p4, kotlin.coroutines.Continuation p5)
    {
        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.n.length() > 0) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_5 = p4.iterator();
            while (v5_5.hasNext()) {
                ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) v5_5.next()).setTaskType(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.n);
            }
        }
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_1 = com.yunke.helper.script.Script.a.n();
        com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v0_1 = com.yunke.util.GsonUtils.a.d(p4);
        String v1_1 = new StringBuilder();
        v1_1.append("发送内容实体---");
        v1_1.append(v0_1);
        com.yunke.util.j.a(v5_1, v1_1.toString());
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.p = 1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.c = 1;
        com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.D(p4);
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object d(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.G(p1);
    }

    private final Object d0(com.yunke.repository.db.table.AppInstanceModel p44, kotlin.coroutines.Continuation p45)
    {
        int v2_0;
        int v1_2;
        if (!(p45 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$k)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$k(this, p45);
        } else {
            v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$k) p45);
            int v2_27 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$k) p45).q;
            if ((v2_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$k) p45).q = (v2_27 - -2147483648);
                v2_0 = this;
            }
        }
        Object v0_50;
        int v14_2;
        int v11_7;
        int v14_3;
        Object v0_125;
        int v4_32;
        int v14_5;
        int v11_10;
        int v7_0;
        int v14_6;
        int v11_11;
        int v24_0;
        int v5_17;
        int v11_12;
        Object v0_128;
        Object v0_202;
        Object v0_203;
        int v4_37;
        int v7_4;
        int v7_5;
        Object v0_60;
        int v7_6;
        int v7_7;
        boolean v21_1;
        int v2_1;
        int v2_2;
        int v4_42;
        int v8_29;
        int v2_3;
        Object v0_66;
        int v5_29;
        int v14_18;
        String v22_0;
        int v11_24;
        int v4_48;
        int v1_1;
        int v7_16;
        Object v0_142;
        boolean v23_0;
        int v7_17;
        Object v0_72;
        int v1_3;
        int v7_19;
        int v1_5;
        Object v0_1;
        int v11_30;
        int v4_53;
        Object v0_75;
        int v9_12;
        Object v0_4;
        int v4_56;
        int v1_9;
        int v2_17;
        Object v0_5;
        int v15_1;
        int v24_6;
        int v1_10;
        int v1_11;
        int v7_26;
        int v15_3;
        Object v0_82;
        int v10_0;
        int v15_4;
        Object v0_154;
        int v5_45;
        int v15_5;
        Object v0_11;
        int v12_0;
        Object v0_156;
        int v10_3;
        Object v0_12;
        int v25_4;
        int v7_31;
        int v15_8;
        int v2_25;
        int v12_2;
        Object v0_13;
        int v15_9;
        int v12_3;
        Object v0_159;
        int v15_10;
        int v10_6;
        int v9_24;
        int v12_5;
        Object v0_90;
        int v12_6;
        Object v0_162;
        int v10_9;
        int v5_54;
        int v10_10;
        int v7_38;
        int v4_0;
        int v5_55;
        Object v0_165;
        int v7_39;
        int v15_16;
        int v10_12;
        int v4_1;
        boolean v21_0;
        Object v0_167;
        int v4_4;
        int v10_16;
        Object v0_98;
        int v4_6;
        int v12_15;
        Object v0_171;
        int v7_46;
        int v15_24;
        int v4_10;
        int v10_21;
        int v12_19;
        Object v0_30;
        int v12_20;
        int v12_21;
        int v4_13;
        int v4_17;
        int v10_28;
        int v4_19;
        int v4_20;
        int v4_21;
        int v4_22;
        Object v0_43;
        int v4_24;
        boolean v13_0;
        Object v0_44;
        int v11_1;
        int v17_0;
        int v11_2;
        int v4_25;
        boolean v13_2;
        int v4_27;
        int v6_25;
        int v14_0;
        Object v0_21 = v1_2.o;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_53 = "---y==";
        int v6_24 = "点击列表坐标---index---x==";
        int v8_27 = "mTaskConfig";
        int v9_22 = "android.widget.TextView";
        boolean v13_1 = "";
        int v45_1 = 20;
        int v16_3 = 0;
        switch (v1_2.q) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_21);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入评论列表");
                v0_98 = p44;
                v4_25 = v2_0;
                v1_2.a = v4_25;
                v1_2.b = v0_98;
                v1_2.q = 1;
                int v7_41 = v4_25.E(v1_2);
                if (v7_41 != v3_0) {
                    v1_11 = v0_98;
                    v0_171 = v7_41;
                    v7_39 = v4_25;
                    v4_53 = v1_2;
                    if (!((Boolean) v0_171).booleanValue()) {
                        v4_53.a = v7_39;
                        v4_53.b = v1_11;
                        v4_53.q = 2;
                        if (v7_39.o0(1000, v4_53) != v3_0) {
                            v0_167 = v1_11;
                            v1_2 = v4_53;
                            v4_48 = v7_39;
                            v1_2.a = v4_48;
                            v1_2.b = v0_167;
                            v1_2.q = 3;
                            if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.A0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a, v16_3, v1_2, 1, 0) != v3_0) {
                                v1_2.a = v4_48;
                                v1_2.b = v0_167;
                                v1_2.q = 4;
                                int v7_45 = v4_48.k0(v1_2);
                                if (v7_45 != v3_0) {
                                    v1_10 = v0_167;
                                    v0_165 = v7_45;
                                    v7_38 = v4_48;
                                    v4_42 = v1_2;
                                    if (!((Boolean) v0_165).booleanValue()) {
                                        v4_42.a = v7_38;
                                        v4_42.b = v1_10;
                                        v4_42.q = 5;
                                        v0_162 = v7_38.V(v4_42);
                                        if (v0_162 != v3_0) {
                                            if (!((Boolean) v0_162).booleanValue()) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入");
                                                v4_42.a = v7_38;
                                                v4_42.b = v1_10;
                                                v4_42.q = 6;
                                                v0_159 = v7_38.H(v4_42);
                                                if (v0_159 != v3_0) {
                                                    v0_30 = ((com.yunke.rpa.uni.UiObject) v0_159);
                                                    if (v0_30 != null) {
                                                        v10_10 = v0_30.p();
                                                        int v11_33 = com.yunke.helper.script.Script.a.n();
                                                        int v12_24 = new StringBuilder();
                                                        v12_24.append("进入消息列表---");
                                                        v12_24.append(v10_10);
                                                        com.yunke.util.j.a(v11_33, v12_24.toString());
                                                        if (v10_10 != 0) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读评论");
                                                            v4_17 = v1_10;
                                                            v1_2 = v4_42;
                                                            v11_12 = v7_38;
                                                            v7_16 = 0;
                                                            if (v7_16 >= v10_10) {
                                                                v2_1 = v5_53;
                                                                v17_0 = v8_27;
                                                                v23_0 = v9_22;
                                                                v21_0 = v13_1;
                                                                v5_45 = v45_1;
                                                                v13_0 = v6_24;
                                                                v1_2.a = v11_12;
                                                                v1_2.b = v4_17;
                                                                v1_2.c = 0;
                                                                v1_2.d = 0;
                                                                v1_2.e = 0;
                                                                v1_2.f = 0;
                                                                v1_2.g = 0;
                                                                v1_2.q = 33;
                                                                v0_21 = v11_12.E(v1_2);
                                                                if (v0_21 != v3_0) {
                                                                    v15_16 = v11_12;
                                                                    if (!((Boolean) v0_21).booleanValue()) {
                                                                        v16_3 = 0;
                                                                        v1_2.a = v15_16;
                                                                        v1_2.b = v4_17;
                                                                        v1_2.q = 34;
                                                                        if (v15_16.o0(1000, v1_2) != v3_0) {
                                                                            v0_98 = v4_17;
                                                                            v4_25 = v15_16;
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                                            v45_1 = v5_45;
                                                                            v6_24 = v13_0;
                                                                            v8_27 = v17_0;
                                                                            v13_1 = v21_0;
                                                                            v9_22 = v23_0;
                                                                            v5_53 = v2_1;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                                v1_2.a = v11_12;
                                                                v1_2.b = v4_17;
                                                                v1_2.c = v0_30;
                                                                v1_2.d = 0;
                                                                v1_2.e = 0;
                                                                v1_2.f = 0;
                                                                v1_2.g = 0;
                                                                v1_2.j = v10_10;
                                                                v1_2.k = v7_16;
                                                                v1_2.q = 7;
                                                                int v12_29 = v11_12.E(v1_2);
                                                                if (v12_29 != v3_0) {
                                                                    v10_28 = v0_30;
                                                                    v0_156 = v12_29;
                                                                    v12_21 = v11_12;
                                                                    v11_30 = v4_17;
                                                                    v4_37 = v10_10;
                                                                    if (!((Boolean) v0_156).booleanValue()) {
                                                                        v1_2.a = v12_21;
                                                                        v1_2.b = v11_30;
                                                                        v1_2.c = v10_28;
                                                                        v1_2.j = v4_37;
                                                                        v1_2.k = v7_16;
                                                                        v1_2.q = 8;
                                                                        v0_154 = v12_21.V(v1_2);
                                                                        if (v0_154 != v3_0) {
                                                                            v12_20 = v10_28;
                                                                            v10_21 = v11_30;
                                                                            v11_12 = v12_21;
                                                                            if (!((Boolean) v0_154).booleanValue()) {
                                                                                Object v0_191 = v12_20.o(v7_16);
                                                                                if (v0_191 != null) {
                                                                                    if (v0_191.isVisibleToUser()) {
                                                                                        int v15_27 = com.yunke.rpa.api.By.a;
                                                                                        boolean v20_29 = v0_191.N(v15_27.q(v9_22).n0("查看历史消息").w0(1));
                                                                                        if (!v20_29) {
                                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表继续");
                                                                                            int v2_34 = v0_191.I(v15_27.q(v9_22));
                                                                                            if ((v2_34 != 0) && ((!v2_34.isEmpty()) && (v2_34.size() >= 3))) {
                                                                                                v14_18 = new java.util.ArrayList();
                                                                                                int v2_35 = v2_34.iterator();
                                                                                                while (v2_35.hasNext()) {
                                                                                                    int v15_14 = ((com.yunke.rpa.uni.UiObject) v2_35.next()).Q0();
                                                                                                    if (!android.text.TextUtils.isEmpty(v15_14)) {
                                                                                                        v14_18.add(v15_14);
                                                                                                    }
                                                                                                }
                                                                                                if ((!v14_18.isEmpty()) && (v14_18.size() >= 3)) {
                                                                                                    int v17_2 = ((String) v14_18.get(0));
                                                                                                    int v2_39 = v14_18.size();
                                                                                                    v15_24 = 0;
                                                                                                    while (v15_24 < v2_39) {
                                                                                                        Object v0_193 = ((String) v14_18.get(v15_24));
                                                                                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_193, "评论了你的笔记")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_193, "回复了你的评论"))) {
                                                                                                            v15_24++;
                                                                                                        }
                                                                                                        if (v15_24 == -1) {
                                                                                                            v2_1 = v5_53;
                                                                                                            v17_0 = v8_27;
                                                                                                            v23_0 = v9_22;
                                                                                                            v21_0 = v13_1;
                                                                                                            v5_45 = v45_1;
                                                                                                            v13_0 = v6_24;
                                                                                                            if (v7_16 == (v4_37 - 1)) {
                                                                                                                v1_2.a = v11_12;
                                                                                                                v1_2.b = v10_21;
                                                                                                                v1_2.c = 0;
                                                                                                                v1_2.q = 17;
                                                                                                                v0_128 = v11_12.i0(v12_20, v1_2);
                                                                                                                if (v0_128 != v3_0) {
                                                                                                                    v4_21 = v11_12;
                                                                                                                    if (((Boolean) v0_128).booleanValue()) {
                                                                                                                        v11_12 = v4_21;
                                                                                                                        v4_17 = v10_21;
                                                                                                                    } else {
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            v7_46 = (v15_24 + 1);
                                                                                                            v0_202 = v14_18.size();
                                                                                                            v2_25 = v17_2;
                                                                                                            v17_0 = v8_27;
                                                                                                            v8_29 = v7_16;
                                                                                                            v21_1 = v5_53;
                                                                                                            v22_0 = v6_24;
                                                                                                            v23_0 = v9_22;
                                                                                                            v6_25 = v13_1;
                                                                                                            v9_24 = v6_25;
                                                                                                            v5_55 = v4_37;
                                                                                                            v4_56 = v1_2;
                                                                                                            v1_9 = v0_191;
                                                                                                            if (v7_46 >= v0_202) {
                                                                                                                v25_4 = v13_1;
                                                                                                                v0_203 = v1_9;
                                                                                                                v1_2 = v4_56;
                                                                                                                int v4_57 = (v15_24 + 1);
                                                                                                                if (v4_57 < v14_18.size()) {
                                                                                                                    v9_24 = ((String) v14_18.get(v4_57));
                                                                                                                }
                                                                                                                int v15_32 = (v15_24 + 2);
                                                                                                                if (v15_32 < v14_18.size()) {
                                                                                                                    v6_25 = ((String) v14_18.get(v15_32));
                                                                                                                }
                                                                                                                if (v6_25.length() <= 0) {
                                                                                                                    v13_1 = v25_4;
                                                                                                                } else {
                                                                                                                    v13_1 = v25_4;
                                                                                                                    v6_25 = kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\[视频\\]").replace(new kotlin.text.Regex("\\[表情\\]").replace(new kotlin.text.Regex("\\[图片\\]").replace(v6_25, v13_1), v13_1), v13_1)).toString();
                                                                                                                }
                                                                                                                int v4_69 = com.yunke.helper.script.Script.a.n();
                                                                                                                int v7_52 = new StringBuilder();
                                                                                                                v7_52.append("id===-----");
                                                                                                                v7_52.append(v2_25);
                                                                                                                v7_52.append("=====");
                                                                                                                v7_52.append(v9_24);
                                                                                                                v7_52.append("=====");
                                                                                                                v7_52.append(v6_25);
                                                                                                                com.yunke.util.j.a(v4_69, v7_52.toString());
                                                                                                                v1_2.a = v11_12;
                                                                                                                v1_2.b = v10_21;
                                                                                                                v1_2.c = v12_20;
                                                                                                                v1_2.d = v0_203;
                                                                                                                v1_2.e = v2_25;
                                                                                                                v1_2.f = v9_24;
                                                                                                                v1_2.g = v6_25;
                                                                                                                v1_2.h = 0;
                                                                                                                v1_2.i = 0;
                                                                                                                v1_2.j = v5_55;
                                                                                                                v1_2.k = v8_29;
                                                                                                                v1_2.q = 18;
                                                                                                                int v4_72 = v11_12.E(v1_2);
                                                                                                                if (v4_72 != v3_0) {
                                                                                                                    v7_26 = v6_25;
                                                                                                                    v15_9 = v10_21;
                                                                                                                    v14_6 = v12_20;
                                                                                                                    v12_15 = v0_203;
                                                                                                                    v0_125 = v4_72;
                                                                                                                    v4_27 = v5_55;
                                                                                                                    v10_16 = v9_24;
                                                                                                                    if (!((Boolean) v0_125).booleanValue()) {
                                                                                                                        Object v0_210 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
                                                                                                                        if (v0_210 == null) {
                                                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v17_0);
                                                                                                                            v0_210 = 0;
                                                                                                                        }
                                                                                                                        if (v0_210.getFilterEnabled() != 1) {
                                                                                                                            v0_4 = v8_29;
                                                                                                                            if ((!android.text.TextUtils.isEmpty(v2_25)) && ((!android.text.TextUtils.isEmpty(v7_26)) && (!kotlin.text.StringsKt.contains$default(v7_26, "原评论已删除", 0, 2, 0)))) {
                                                                                                                                int v5_6 = com.yunke.helper.script.Script.a;
                                                                                                                                int v6_1 = v5_6.n();
                                                                                                                                int v8_2 = new StringBuilder();
                                                                                                                                v8_2.append("进入消息列表---index---");
                                                                                                                                v8_2.append(v0_4);
                                                                                                                                v8_2.append("---");
                                                                                                                                v8_2.append(v4_27);
                                                                                                                                v8_2.append("---");
                                                                                                                                v8_2.append(v2_25);
                                                                                                                                v8_2.append("---");
                                                                                                                                v8_2.append(v10_16);
                                                                                                                                int v44_1 = v5_6;
                                                                                                                                v8_2.append("--");
                                                                                                                                v8_2.append(v7_26);
                                                                                                                                com.yunke.util.j.a(v6_1, v8_2.toString());
                                                                                                                                int v5_9 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
                                                                                                                                if (v5_9 == 0) {
                                                                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v17_0);
                                                                                                                                    v5_9 = 0;
                                                                                                                                }
                                                                                                                                if (v5_9.getReplyCommentConditionType() == 1) {
                                                                                                                                    int v5_11 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
                                                                                                                                    if (v5_11 == 0) {
                                                                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v17_0);
                                                                                                                                        v5_11 = 0;
                                                                                                                                    }
                                                                                                                                    if ((!kotlin.text.StringsKt.isBlank(v5_11.getReplyCommentKeywords())) && (!v11_12.b0(v7_26))) {
                                                                                                                                        int v5_47 = new StringBuilder();
                                                                                                                                        v5_47.append(v2_25);
                                                                                                                                        v5_47.append(v7_26);
                                                                                                                                        int v5_48 = v5_47.toString();
                                                                                                                                        if (!com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d.contains(v5_48)) {
                                                                                                                                            int v6_20 = v44_1.n();
                                                                                                                                            int v8_26 = new StringBuilder();
                                                                                                                                            v8_26.append("评论未命中承接关键词，忽略---");
                                                                                                                                            v8_26.append(v2_25);
                                                                                                                                            v8_26.append("---");
                                                                                                                                            v8_26.append(v7_26);
                                                                                                                                            com.yunke.util.j.a(v6_20, v8_26.toString());
                                                                                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论未命中承接关键词，忽略");
                                                                                                                                            v1_2.a = v11_12;
                                                                                                                                            v1_2.b = v15_9;
                                                                                                                                            v1_2.c = v14_6;
                                                                                                                                            v1_2.d = 0;
                                                                                                                                            v1_2.e = 0;
                                                                                                                                            v1_2.f = 0;
                                                                                                                                            v1_2.g = 0;
                                                                                                                                            v1_2.j = v4_27;
                                                                                                                                            v1_2.k = v0_4;
                                                                                                                                            v1_2.q = 21;
                                                                                                                                            if (v11_12.D(v5_48, v1_2) != v3_0) {
                                                                                                                                                v7_17 = v14_6;
                                                                                                                                                v10_12 = v15_9;
                                                                                                                                                v14_6 = v7_17;
                                                                                                                                                v7_16 = v0_4;
                                                                                                                                                v0_43 = v10_12;
                                                                                                                                                if (v7_16 != (v4_27 - 1)) {
                                                                                                                                                    v5_45 = v45_1;
                                                                                                                                                    v10_10 = v4_27;
                                                                                                                                                    v2_1 = v21_1;
                                                                                                                                                    int v19 = 1;
                                                                                                                                                    v4_17 = v0_43;
                                                                                                                                                    v21_0 = v13_1;
                                                                                                                                                    v0_30 = v14_6;
                                                                                                                                                    v13_0 = v22_0;
                                                                                                                                                    v7_16++;
                                                                                                                                                    v45_1 = v5_45;
                                                                                                                                                    v6_24 = v13_0;
                                                                                                                                                    v8_27 = v17_0;
                                                                                                                                                    v13_1 = v21_0;
                                                                                                                                                    v9_22 = v23_0;
                                                                                                                                                    v5_53 = v2_1;
                                                                                                                                                } else {
                                                                                                                                                    v1_2.a = v11_12;
                                                                                                                                                    v1_2.b = v0_43;
                                                                                                                                                    v1_2.c = 0;
                                                                                                                                                    v1_2.d = 0;
                                                                                                                                                    v1_2.e = 0;
                                                                                                                                                    v1_2.f = 0;
                                                                                                                                                    v1_2.g = 0;
                                                                                                                                                    v1_2.q = 22;
                                                                                                                                                    int v2_16 = v11_12.i0(v14_6, v1_2);
                                                                                                                                                    if (v2_16 != v3_0) {
                                                                                                                                                        v1_5 = v0_43;
                                                                                                                                                        v0_44 = v2_16;
                                                                                                                                                        v2_17 = v1_2;
                                                                                                                                                        v4_19 = v11_12;
                                                                                                                                                        if (((Boolean) v0_44).booleanValue()) {
                                                                                                                                                            v5_45 = v45_1;
                                                                                                                                                            v11_12 = v4_19;
                                                                                                                                                            v19 = 1;
                                                                                                                                                            v4_17 = v1_5;
                                                                                                                                                            v1_2 = v2_17;
                                                                                                                                                            v2_1 = v21_1;
                                                                                                                                                            v21_0 = v13_1;
                                                                                                                                                            v13_0 = v22_0;
                                                                                                                                                        } else {
                                                                                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k = (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k + 1);
                                                                                                                                            int v5_51 = v44_1.n();
                                                                                                                                            int v6_23 = new StringBuilder();
                                                                                                                                            v6_23.append("评论未命中关键词且已忽略过---");
                                                                                                                                            v6_23.append(v2_25);
                                                                                                                                            com.yunke.util.j.a(v5_51, v6_23.toString());
                                                                                                                                            v7_16 = v0_4;
                                                                                                                                            v0_43 = v15_9;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v1_2.a = v11_12;
                                                                                                                                v1_2.b = v15_9;
                                                                                                                                v1_2.c = v14_6;
                                                                                                                                v1_2.d = v12_15;
                                                                                                                                v1_2.e = v2_25;
                                                                                                                                v1_2.f = v10_16;
                                                                                                                                v1_2.g = v7_26;
                                                                                                                                v1_2.j = v4_27;
                                                                                                                                v1_2.k = v0_4;
                                                                                                                                v1_2.q = 23;
                                                                                                                                int v5_16 = v11_12.E(v1_2);
                                                                                                                                if (v5_16 != v3_0) {
                                                                                                                                    v1_1 = v0_4;
                                                                                                                                    v0_5 = v5_16;
                                                                                                                                    v5_17 = v2_25;
                                                                                                                                    v2_2 = v1_2;
                                                                                                                                    if (!((Boolean) v0_5).booleanValue()) {
                                                                                                                                        com.yunke.helper.ui.windows.Windows.a.d0(0);
                                                                                                                                        v2_2.a = v11_12;
                                                                                                                                        v2_2.b = v15_9;
                                                                                                                                        v2_2.c = v14_6;
                                                                                                                                        v2_2.d = v12_15;
                                                                                                                                        v2_2.e = v5_17;
                                                                                                                                        v2_2.f = v10_16;
                                                                                                                                        v2_2.g = v7_26;
                                                                                                                                        v2_2.j = v4_27;
                                                                                                                                        v2_2.k = v1_1;
                                                                                                                                        v2_2.q = 24;
                                                                                                                                        if (v11_12.o0(1000, v2_2) != v3_0) {
                                                                                                                                            v0_11 = v11_12;
                                                                                                                                            v11_2 = v12_15;
                                                                                                                                            v12_0 = v7_26;
                                                                                                                                            v7_0 = v2_2;
                                                                                                                                            v2_3 = v4_27;
                                                                                                                                            v4_1 = v14_6;
                                                                                                                                            v14_0 = v5_17;
                                                                                                                                            if (android.text.TextUtils.isEmpty(v10_16)) {
                                                                                                                                                int v10_1 = v4_1;
                                                                                                                                                int v6 = v22_0;
                                                                                                                                                int v5_21 = (v11_2.l().right - ((v11_2.l().right - v11_2.l().left) / 20));
                                                                                                                                                int v8_11 = (v11_2.l().top + ((v11_2.l().bottom - v11_2.l().top) / 2));
                                                                                                                                                v7_0.a = v0_11;
                                                                                                                                                v7_0.b = v15_9;
                                                                                                                                                v7_0.c = v10_1;
                                                                                                                                                v7_0.d = v14_0;
                                                                                                                                                v7_0.e = v12_0;
                                                                                                                                                v7_0.f = 0;
                                                                                                                                                v7_0.g = 0;
                                                                                                                                                v7_0.j = v2_3;
                                                                                                                                                v7_0.k = v1_1;
                                                                                                                                                v7_0.l = v5_21;
                                                                                                                                                v7_0.m = v8_11;
                                                                                                                                                v7_0.q = 27;
                                                                                                                                                int v9_11 = v7_0;
                                                                                                                                                int v6_3 = v8_11;
                                                                                                                                                v24_0 = v10_1;
                                                                                                                                                v2_1 = v21_1;
                                                                                                                                                v21_0 = v13_1;
                                                                                                                                                v13_0 = v22_0;
                                                                                                                                                if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v5_21, v6_3, 0, 0, v9_11, 8, 0) != v3_0) {
                                                                                                                                                    v10_3 = v1_1;
                                                                                                                                                    v4_4 = v6_3;
                                                                                                                                                    v1_2 = v9_11;
                                                                                                                                                    v11_7 = v2_3;
                                                                                                                                                    v7_4 = v5_21;
                                                                                                                                                    int v5_23 = com.yunke.helper.script.Script.a.n();
                                                                                                                                                    int v6_5 = new StringBuilder();
                                                                                                                                                    v6_5.append(v13_0);
                                                                                                                                                    v6_5.append(v7_4);
                                                                                                                                                    v6_5.append(v2_1);
                                                                                                                                                    v6_5.append(v4_4);
                                                                                                                                                    com.yunke.util.j.a(v5_23, v6_5.toString());
                                                                                                                                                    v7_6 = v10_3;
                                                                                                                                                    v10_0 = v11_7;
                                                                                                                                                    v11_1 = v12_0;
                                                                                                                                                    v12_2 = v14_0;
                                                                                                                                                    v14_2 = v15_9;
                                                                                                                                                    v15_3 = v24_0;
                                                                                                                                                    v1_2.a = v0_11;
                                                                                                                                                    v1_2.b = v14_2;
                                                                                                                                                    v1_2.c = v15_3;
                                                                                                                                                    v1_2.d = v12_2;
                                                                                                                                                    v1_2.e = v11_1;
                                                                                                                                                    v1_2.f = 0;
                                                                                                                                                    v1_2.g = 0;
                                                                                                                                                    v1_2.j = v10_0;
                                                                                                                                                    v1_2.k = v7_6;
                                                                                                                                                    v1_2.q = 28;
                                                                                                                                                    if (v0_11.o0(1000, v1_2) != v3_0) {
                                                                                                                                                        v4_0 = v7_6;
                                                                                                                                                        v7_5 = v0_11;
                                                                                                                                                        boolean v28 = v11_1;
                                                                                                                                                        String v27 = v12_2;
                                                                                                                                                        v11_10 = v15_3;
                                                                                                                                                        com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                                                                        Object v0_20 = new com.yunke.repository.model.WechatVideoCommentSimpleRecordModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                                                                                                                                                        v0_20.setTaskKey(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.m);
                                                                                                                                                        v0_20.setPlatform("xhs");
                                                                                                                                                        int v5_39 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
                                                                                                                                                        if (v5_39 == 0) {
                                                                                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                                                                            v5_39 = 0;
                                                                                                                                                        }
                                                                                                                                                        v0_20.setThirdUserId(v5_39.getId());
                                                                                                                                                        int v5_41 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f;
                                                                                                                                                        if (v5_41 == 0) {
                                                                                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                                                                                                            v5_41 = 0;
                                                                                                                                                        }
                                                                                                                                                        v0_20.setThirdUserNickName(v5_41.getName());
                                                                                                                                                        v1_2.a = v7_5;
                                                                                                                                                        v1_2.b = v14_2;
                                                                                                                                                        v1_2.c = v11_10;
                                                                                                                                                        v1_2.d = 0;
                                                                                                                                                        v1_2.e = 0;
                                                                                                                                                        v1_2.j = v10_0;
                                                                                                                                                        v1_2.k = v4_0;
                                                                                                                                                        v1_2.q = 29;
                                                                                                                                                        Object v29_2 = v1_2;
                                                                                                                                                        int v24_3 = v7_5;
                                                                                                                                                        int v25_1 = v14_2;
                                                                                                                                                        v0_21 = v24_3.u0(v25_1, v0_20, v27, v28, v29_2);
                                                                                                                                                        if (v0_21 != v3_0) {
                                                                                                                                                            v15_1 = v24_3;
                                                                                                                                                            v12_5 = v25_1;
                                                                                                                                                            v1_2 = v29_2;
                                                                                                                                                            if (((Boolean) v0_21).booleanValue()) {
                                                                                                                                                                v1_2.a = v15_1;
                                                                                                                                                                v1_2.b = v12_5;
                                                                                                                                                                v1_2.c = v11_10;
                                                                                                                                                                v1_2.j = v10_0;
                                                                                                                                                                v1_2.k = v4_0;
                                                                                                                                                                v1_2.q = 30;
                                                                                                                                                                v0_21 = v15_1.E(v1_2);
                                                                                                                                                                if (v0_21 != v3_0) {
                                                                                                                                                                    int v5_44 = v10_0;
                                                                                                                                                                    v10_9 = v11_10;
                                                                                                                                                                    if (!((Boolean) v0_21).booleanValue()) {
                                                                                                                                                                        v1_2.a = v15_1;
                                                                                                                                                                        v1_2.b = v12_5;
                                                                                                                                                                        v1_2.c = v10_9;
                                                                                                                                                                        v1_2.j = v5_44;
                                                                                                                                                                        v1_2.k = v4_0;
                                                                                                                                                                        v1_2.q = 31;
                                                                                                                                                                        if (v15_1.a0(v1_2) != v3_0) {
                                                                                                                                                                            v11_11 = v12_5;
                                                                                                                                                                            v12_6 = v15_1;
                                                                                                                                                                            v15_8 = v5_44;
                                                                                                                                                                            if (v4_0 != (v15_8 - 1)) {
                                                                                                                                                                                v5_45 = v45_1;
                                                                                                                                                                                v7_16 = v4_0;
                                                                                                                                                                                v0_30 = v10_9;
                                                                                                                                                                                v4_17 = v11_11;
                                                                                                                                                                                v11_12 = v12_6;
                                                                                                                                                                                v10_10 = v15_8;
                                                                                                                                                                            } else {
                                                                                                                                                                                v1_2.a = v12_6;
                                                                                                                                                                                v1_2.b = v11_11;
                                                                                                                                                                                v1_2.c = 0;
                                                                                                                                                                                v1_2.q = 32;
                                                                                                                                                                                v0_21 = v12_6.i0(v10_9, v1_2);
                                                                                                                                                                                if (v0_21 != v3_0) {
                                                                                                                                                                                    v4_17 = v11_11;
                                                                                                                                                                                    v15_10 = v12_6;
                                                                                                                                                                                    if (((Boolean) v0_21).booleanValue()) {
                                                                                                                                                                                        Object v0_34 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k;
                                                                                                                                                                                        if (v0_34 >= 2) {
                                                                                                                                                                                            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k = (v0_34 - 1);
                                                                                                                                                                                        }
                                                                                                                                                                                        v5_45 = v45_1;
                                                                                                                                                                                        v11_12 = v15_10;
                                                                                                                                                                                    } else {
                                                                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "限制了，下次再进");
                                                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                int v6_6 = v23_0;
                                                                                                                                                int v5_28 = v11_2.N(com.yunke.rpa.api.By.a.q(v6_6).o0(v10_16).w0(1));
                                                                                                                                                if (v5_28 == 0) {
                                                                                                                                                    v23_0 = v6_6;
                                                                                                                                                    v9_12 = v7_0;
                                                                                                                                                    v4_6 = v15_9;
                                                                                                                                                    v5_29 = 0;
                                                                                                                                                    v15_3 = v4_1;
                                                                                                                                                    if (v5_29 != 0) {
                                                                                                                                                        v7_6 = v1_1;
                                                                                                                                                        v10_0 = v2_3;
                                                                                                                                                        v1_2 = v9_12;
                                                                                                                                                        v11_1 = v12_0;
                                                                                                                                                        v12_2 = v14_0;
                                                                                                                                                        v2_1 = v21_1;
                                                                                                                                                        v14_2 = v4_6;
                                                                                                                                                        v21_0 = v13_1;
                                                                                                                                                        v13_0 = v22_0;
                                                                                                                                                    } else {
                                                                                                                                                        int v5_33 = (v11_2.l().right - ((v11_2.l().right - v11_2.l().left) / 20));
                                                                                                                                                        int v6_14 = (v11_2.l().top + ((v11_2.l().bottom - v11_2.l().top) / 2));
                                                                                                                                                        v9_12.a = v0_11;
                                                                                                                                                        v9_12.b = v4_6;
                                                                                                                                                        v9_12.c = v15_3;
                                                                                                                                                        v9_12.d = v14_0;
                                                                                                                                                        v9_12.e = v12_0;
                                                                                                                                                        v9_12.f = 0;
                                                                                                                                                        v9_12.g = 0;
                                                                                                                                                        v9_12.j = v2_3;
                                                                                                                                                        v9_12.k = v1_1;
                                                                                                                                                        v9_12.l = v5_33;
                                                                                                                                                        v9_12.m = v6_14;
                                                                                                                                                        v9_12.q = 26;
                                                                                                                                                        if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v5_33, v6_14, 0, 0, v9_12, 8, 0) != v3_0) {
                                                                                                                                                            v7_6 = v1_1;
                                                                                                                                                            v10_0 = v2_3;
                                                                                                                                                            v4_13 = v5_33;
                                                                                                                                                            v11_1 = v12_0;
                                                                                                                                                            v12_2 = v14_0;
                                                                                                                                                            v14_5 = v15_3;
                                                                                                                                                            v15_5 = v4_6;
                                                                                                                                                            v1_3 = v0_11;
                                                                                                                                                            v0_13 = v6_14;
                                                                                                                                                            int v2_7 = com.yunke.helper.script.Script.a.n();
                                                                                                                                                            int v5_35 = new StringBuilder();
                                                                                                                                                            int v6_15 = v22_0;
                                                                                                                                                            v5_35.append(v6_15);
                                                                                                                                                            v5_35.append(v4_13);
                                                                                                                                                            int v4_14 = v21_1;
                                                                                                                                                            v5_35.append(v4_14);
                                                                                                                                                            v5_35.append(v0_13);
                                                                                                                                                            com.yunke.util.j.a(v2_7, v5_35.toString());
                                                                                                                                                            v15_3 = v14_5;
                                                                                                                                                            v14_2 = v15_5;
                                                                                                                                                            v0_11 = v1_3;
                                                                                                                                                            v2_1 = v4_14;
                                                                                                                                                            v1_2 = v9_12;
                                                                                                                                                            v21_0 = v13_1;
                                                                                                                                                            v13_0 = v6_15;
                                                                                                                                                        } else {
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    v7_0.a = v0_11;
                                                                                                                                                    v7_0.b = v15_9;
                                                                                                                                                    v7_0.c = v4_1;
                                                                                                                                                    v7_0.d = v11_2;
                                                                                                                                                    v7_0.e = v14_0;
                                                                                                                                                    v7_0.f = v12_0;
                                                                                                                                                    v7_0.g = 0;
                                                                                                                                                    v7_0.j = v2_3;
                                                                                                                                                    v7_0.k = v1_1;
                                                                                                                                                    v7_0.q = 25;
                                                                                                                                                    v23_0 = v6_6;
                                                                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v5_28, 0, 0, v7_0, 2, 0) != v3_0) {
                                                                                                                                                        v15_4 = v0_11;
                                                                                                                                                        v0_12 = v1_1;
                                                                                                                                                        v1_2 = v7_0;
                                                                                                                                                        v7_7 = v12_0;
                                                                                                                                                        v12_3 = v4_1;
                                                                                                                                                        v10_6 = v14_0;
                                                                                                                                                        v14_3 = v15_9;
                                                                                                                                                        v4_10 = v2_3;
                                                                                                                                                        v9_12 = v1_2;
                                                                                                                                                        v5_29 = kotlin.Unit.INSTANCE;
                                                                                                                                                        v2_3 = v4_10;
                                                                                                                                                        v4_6 = v14_3;
                                                                                                                                                        v1_1 = v0_12;
                                                                                                                                                        v14_0 = v10_6;
                                                                                                                                                        v0_11 = v15_4;
                                                                                                                                                        v15_3 = v12_3;
                                                                                                                                                        v12_0 = v7_7;
                                                                                                                                                    } else {
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                v2_1 = v21_1;
                                                                                                                                v21_0 = v13_1;
                                                                                                                                v13_0 = v22_0;
                                                                                                                                if (v0_4 != (v4_27 - 1)) {
                                                                                                                                    v5_45 = v45_1;
                                                                                                                                    v7_16 = v0_4;
                                                                                                                                    v10_10 = v4_27;
                                                                                                                                    v0_30 = v14_6;
                                                                                                                                    v4_17 = v15_9;
                                                                                                                                } else {
                                                                                                                                    v1_2.a = v11_12;
                                                                                                                                    v1_2.b = v15_9;
                                                                                                                                    v1_2.c = 0;
                                                                                                                                    v1_2.d = 0;
                                                                                                                                    v1_2.e = 0;
                                                                                                                                    v1_2.f = 0;
                                                                                                                                    v1_2.g = 0;
                                                                                                                                    v5_45 = v45_1;
                                                                                                                                    v1_2.q = v5_45;
                                                                                                                                    v0_50 = v11_12.i0(v14_6, v1_2);
                                                                                                                                    if (v0_50 != v3_0) {
                                                                                                                                        v4_20 = v11_12;
                                                                                                                                        if (((Boolean) v0_50).booleanValue()) {
                                                                                                                                            v11_12 = v4_20;
                                                                                                                                            v4_17 = v15_9;
                                                                                                                                        } else {
                                                                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            Object v0_213 = com.yunke.common.util.DateUtils.a.b(v10_16);
                                                                                                                            v1_2.a = v11_12;
                                                                                                                            v1_2.b = v15_9;
                                                                                                                            v1_2.c = v14_6;
                                                                                                                            v1_2.d = v12_15;
                                                                                                                            v1_2.e = v2_25;
                                                                                                                            v1_2.f = v10_16;
                                                                                                                            v1_2.g = v7_26;
                                                                                                                            v1_2.j = v4_27;
                                                                                                                            v1_2.k = v8_29;
                                                                                                                            v1_2.q = 19;
                                                                                                                            v0_1 = v11_12.F(v0_213, v1_2);
                                                                                                                            if (v0_1 != v3_0) {
                                                                                                                                if (((Number) v0_1).intValue() < 1) {
                                                                                                                                } else {
                                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "时间不符");
                                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                }
                                                                                                            } else {
                                                                                                                v25_4 = v13_1;
                                                                                                                boolean v13_4 = ((String) v14_18.get(v7_46));
                                                                                                                v4_56.a = v11_12;
                                                                                                                v4_56.b = v10_21;
                                                                                                                v4_56.c = v12_20;
                                                                                                                v4_56.d = v1_9;
                                                                                                                v4_56.e = v14_18;
                                                                                                                v4_56.f = v2_25;
                                                                                                                v4_56.g = v9_24;
                                                                                                                v4_56.h = v6_25;
                                                                                                                v4_56.i = v13_4;
                                                                                                                v4_56.j = v5_55;
                                                                                                                v4_56.k = v8_29;
                                                                                                                v4_56.l = v15_24;
                                                                                                                v4_56.m = v7_46;
                                                                                                                v4_56.n = v0_202;
                                                                                                                v24_6 = v0_202;
                                                                                                                v4_56.q = 16;
                                                                                                                v0_142 = v11_12.W(v13_4, v4_56);
                                                                                                                if (v0_142 != v3_0) {
                                                                                                                    v5_54 = v4_56;
                                                                                                                    v4_32 = v7_46;
                                                                                                                    v7_31 = v11_12;
                                                                                                                    v11_24 = v5_55;
                                                                                                                    v13_2 = v12_20;
                                                                                                                    v12_19 = v13_4;
                                                                                                                    if (!((Boolean) v0_142).booleanValue()) {
                                                                                                                        v4_56 = v5_54;
                                                                                                                        v5_55 = v11_24;
                                                                                                                        v12_20 = v13_2;
                                                                                                                        v13_1 = v25_4;
                                                                                                                        v11_12 = v7_31;
                                                                                                                        v7_46 = (v4_32 + 1);
                                                                                                                        v0_202 = v24_6;
                                                                                                                    } else {
                                                                                                                        v0_203 = v1_9;
                                                                                                                        v1_2 = v5_54;
                                                                                                                        v5_55 = v11_24;
                                                                                                                        v9_24 = v12_19;
                                                                                                                        v12_20 = v13_2;
                                                                                                                        v11_12 = v7_31;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    v15_24 = -1;
                                                                                                } else {
                                                                                                    v2_1 = v5_53;
                                                                                                    v17_0 = v8_27;
                                                                                                    v23_0 = v9_22;
                                                                                                    v21_0 = v13_1;
                                                                                                    v5_45 = v45_1;
                                                                                                    v13_0 = v6_24;
                                                                                                    if (v7_16 == (v4_37 - 1)) {
                                                                                                        v1_2.a = v11_12;
                                                                                                        v1_2.b = v10_21;
                                                                                                        v1_2.c = 0;
                                                                                                        v1_2.q = 15;
                                                                                                        v0_60 = v11_12.i0(v12_20, v1_2);
                                                                                                        if (v0_60 != v3_0) {
                                                                                                            v4_21 = v11_12;
                                                                                                            if (((Boolean) v0_60).booleanValue()) {
                                                                                                            } else {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                            }
                                                                                                        } else {
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                v2_1 = v5_53;
                                                                                                v17_0 = v8_27;
                                                                                                v23_0 = v9_22;
                                                                                                v21_0 = v13_1;
                                                                                                v5_45 = v45_1;
                                                                                                v13_0 = v6_24;
                                                                                                if (v7_16 == (v4_37 - 1)) {
                                                                                                    v1_2.a = v11_12;
                                                                                                    v1_2.b = v10_21;
                                                                                                    v1_2.c = 0;
                                                                                                    v1_2.q = 14;
                                                                                                    v0_66 = v11_12.i0(v12_20, v1_2);
                                                                                                    if (v0_66 != v3_0) {
                                                                                                        v4_22 = v11_12;
                                                                                                        if (((Boolean) v0_66).booleanValue()) {
                                                                                                            v11_12 = v4_22;
                                                                                                            v4_17 = v10_21;
                                                                                                        } else {
                                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            v1_2.a = v11_12;
                                                                                            v1_2.b = v10_21;
                                                                                            v1_2.c = v12_20;
                                                                                            v1_2.j = v4_37;
                                                                                            v1_2.k = v7_16;
                                                                                            v1_2.q = 11;
                                                                                            if (com.yunke.rpa.uni.UiObject.B(v20_29, 0, 0, v1_2, 2, 0) != v3_0) {
                                                                                                v0_72 = v7_16;
                                                                                                v7_19 = v12_20;
                                                                                                v1_2.a = v11_12;
                                                                                                v1_2.b = v10_21;
                                                                                                v1_2.c = v7_19;
                                                                                                v1_2.j = v4_37;
                                                                                                v1_2.k = v0_72;
                                                                                                v1_2.q = 12;
                                                                                                if (v11_12.o0(1500, v1_2) != v3_0) {
                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表点击查看历史消息");
                                                                                                    if (v0_72 != (v4_37 - 1)) {
                                                                                                        v7_16 = v0_72;
                                                                                                        v0_30 = v7_19;
                                                                                                        v10_10 = v4_37;
                                                                                                        v4_17 = v10_21;
                                                                                                        v2_1 = v5_53;
                                                                                                        v17_0 = v8_27;
                                                                                                        v23_0 = v9_22;
                                                                                                        v21_0 = v13_1;
                                                                                                        v5_45 = v45_1;
                                                                                                        v13_0 = v6_24;
                                                                                                    } else {
                                                                                                        v1_2.a = v11_12;
                                                                                                        v1_2.b = v10_21;
                                                                                                        v1_2.c = 0;
                                                                                                        v1_2.q = 13;
                                                                                                        v0_75 = v11_12.i0(v7_19, v1_2);
                                                                                                        if (v0_75 != v3_0) {
                                                                                                            v4_24 = v11_12;
                                                                                                            if (((Boolean) v0_75).booleanValue()) {
                                                                                                                v11_12 = v4_24;
                                                                                                                v2_1 = v5_53;
                                                                                                                v17_0 = v8_27;
                                                                                                                v23_0 = v9_22;
                                                                                                                v4_17 = v10_21;
                                                                                                            } else {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                                                                        if (v7_16 != (v4_37 - 1)) {
                                                                                            v2_1 = v5_53;
                                                                                            v17_0 = v8_27;
                                                                                            v23_0 = v9_22;
                                                                                            v21_0 = v13_1;
                                                                                            v5_45 = v45_1;
                                                                                            v13_0 = v6_24;
                                                                                        } else {
                                                                                            v1_2.a = v11_12;
                                                                                            v1_2.b = v10_21;
                                                                                            v1_2.c = 0;
                                                                                            v1_2.q = 10;
                                                                                            v0_82 = v11_12.i0(v12_20, v1_2);
                                                                                            if (v0_82 != v3_0) {
                                                                                                v4_24 = v11_12;
                                                                                                if (((Boolean) v0_82).booleanValue()) {
                                                                                                } else {
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if (v7_16 != (v4_37 - 1)) {
                                                                                    } else {
                                                                                        v1_2.a = v11_12;
                                                                                        v1_2.b = v10_21;
                                                                                        v1_2.c = 0;
                                                                                        v1_2.q = 9;
                                                                                        v0_90 = v11_12.i0(v12_20, v1_2);
                                                                                        if (v0_90 != v3_0) {
                                                                                            v4_24 = v11_12;
                                                                                            if (((Boolean) v0_90).booleanValue()) {
                                                                                            } else {
                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                v10_10 = v4_37;
                                                                                v4_17 = v10_21;
                                                                                v0_30 = v12_20;
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                    }
                                                                } else {
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            }
                                        } else {
                                        }
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v16_3);
                    }
                } else {
                }
            case 1:
                boolean v20_27 = v0_21;
                Object v0_170 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v4_52 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_27);
                v7_39 = v4_52;
                v4_53 = v1_2;
                v1_11 = v0_170;
                v0_171 = v20_27;
                break;
            case 2:
                v0_167 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_48 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                break;
            case 3:
                v0_167 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_48 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                break;
            case 4:
                boolean v20_24 = v0_21;
                Object v0_164 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v4_46 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_24);
                v7_38 = v4_46;
                v4_42 = v1_2;
                v1_10 = v0_164;
                v0_165 = v20_24;
                break;
            case 5:
                boolean v20_23 = v0_21;
                Object v0_161 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v4_44 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_23);
                v7_38 = v4_44;
                v4_42 = v1_2;
                v1_10 = v0_161;
                v0_162 = v20_23;
                break;
            case 6:
                boolean v20_22 = v0_21;
                Object v0_158 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v4_41 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_22);
                v7_38 = v4_41;
                v4_42 = v1_2;
                v1_10 = v0_158;
                v0_159 = v20_22;
                break;
            case 7:
                boolean v20_21 = v0_21;
                Object v0_155 = v1_2.k;
                v4_37 = v1_2.j;
                int v7_37 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v10_27 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v11_29 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_21);
                v12_21 = v11_29;
                v11_30 = v10_27;
                v10_28 = v7_37;
                v7_16 = v0_155;
                v0_156 = v20_21;
                break;
            case 8:
                boolean v20_20 = v0_21;
                Object v0_153 = v1_2.k;
                v4_37 = v1_2.j;
                int v7_35 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v10_21 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v11_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_20);
                v12_20 = v7_35;
                v7_16 = v0_153;
                v0_154 = v20_20;
                break;
            case 9:
                boolean v20_19 = v0_21;
                Object v0_152 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_24 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_19);
                v10_21 = v0_152;
                v0_90 = v20_19;
                break;
            case 10:
                boolean v20_18 = v0_21;
                Object v0_150 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_24 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_18);
                v10_21 = v0_150;
                v0_82 = v20_18;
                break;
            case 11:
                v0_72 = v1_2.k;
                v4_37 = v1_2.j;
                v7_19 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v10_21 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v11_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                break;
            case 12:
                v0_72 = v1_2.k;
                v4_37 = v1_2.j;
                v7_19 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v10_21 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v11_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                break;
            case 13:
                boolean v20_15 = v0_21;
                Object v0_148 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_24 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_15);
                v10_21 = v0_148;
                v0_75 = v20_15;
                break;
            case 14:
                boolean v20_14 = v0_21;
                Object v0_146 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_22 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_14);
                v10_21 = v0_146;
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v0_66 = v20_14;
                v5_45 = 20;
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 15:
                boolean v20_13 = v0_21;
                Object v0_144 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_21 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_13);
                v10_21 = v0_144;
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v0_60 = v20_13;
                v5_45 = 20;
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 16:
                boolean v20_12 = v0_21;
                v4_32 = v1_2.m;
                int v7_30 = v1_2.l;
                int v10_22 = v1_2.k;
                v11_24 = v1_2.j;
                v12_19 = ((String) v1_2.i);
                int v14_17 = ((String) v1_2.h);
                int v15_23 = ((String) v1_2.g);
                int v44_8 = v1_2.n;
                boolean v21_3 = ((String) v1_2.f);
                String v22_2 = ((java.util.List) v1_2.e);
                boolean v23_2 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                int v24_5 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v25_3 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                Object v0_141 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_12);
                v22_0 = "点击列表坐标---index---x==";
                v6_25 = v14_17;
                v14_18 = v22_2;
                v17_0 = "mTaskConfig";
                v8_29 = v10_22;
                v2_25 = v21_3;
                v10_21 = v25_3;
                v21_1 = "---y==";
                v25_4 = "";
                v13_2 = v24_5;
                v24_6 = v44_8;
                v5_54 = v1_2;
                v1_9 = v23_2;
                v23_0 = "android.widget.TextView";
                v9_24 = v15_23;
                v15_24 = v7_30;
                v7_31 = v0_141;
                v0_142 = v20_12;
                break;
            case 17:
                boolean v20_11 = v0_21;
                Object v0_127 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_21 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_11);
                v10_21 = v0_127;
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v0_128 = v20_11;
                v5_45 = 20;
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 18:
                boolean v20_10 = v0_21;
                v4_27 = v1_2.j;
                v7_26 = ((String) v1_2.g);
                v10_16 = ((String) v1_2.f);
                int v11_23 = ((String) v1_2.e);
                v12_15 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_6 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v15_9 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v44_7 = v1_2.k;
                Object v0_124 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_10);
                v21_1 = "---y==";
                v22_0 = "点击列表坐标---index---x==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v2_25 = v11_23;
                v8_29 = v44_7;
                v11_12 = v0_124;
                v0_125 = v20_10;
                break;
            case 19:
                boolean v20_9 = v0_21;
                v4_27 = v1_2.j;
                v7_26 = ((String) v1_2.g);
                v10_16 = ((String) v1_2.f);
                int v11_21 = ((String) v1_2.e);
                v12_15 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_6 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v15_9 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v44_6 = v1_2.k;
                Object v0_121 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_9);
                v21_1 = "---y==";
                v22_0 = "点击列表坐标---index---x==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v2_25 = v11_21;
                v8_29 = v44_6;
                v11_12 = v0_121;
                v0_1 = v20_9;
                break;
            case 20:
                boolean v20_8 = v0_21;
                Object v0_118 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_20 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_8);
                v15_9 = v0_118;
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v0_50 = v20_8;
                v5_45 = 20;
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 21:
                v0_4 = v1_2.k;
                v4_27 = v1_2.j;
                v7_17 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v10_12 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v11_12 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v21_1 = "---y==";
                v22_0 = "点击列表坐标---index---x==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                break;
            case 22:
                boolean v20_6 = v0_21;
                Object v0_116 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v4_19 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_6);
                v2_17 = v1_2;
                v21_1 = "---y==";
                v22_0 = "点击列表坐标---index---x==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v1_5 = v0_116;
                v0_44 = v20_6;
                break;
            case 23:
                boolean v20_5 = v0_21;
                v4_27 = v1_2.j;
                v7_26 = ((String) v1_2.g);
                v10_16 = ((String) v1_2.f);
                int v11_18 = ((String) v1_2.e);
                v12_15 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v14_6 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v15_9 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v44_5 = v1_2.k;
                Object v0_114 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v20_5);
                v2_2 = v1_2;
                v21_1 = "---y==";
                v22_0 = "点击列表坐标---index---x==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v5_17 = v11_18;
                v1_1 = v44_5;
                v11_12 = v0_114;
                v0_5 = v20_5;
                break;
            case 24:
                int v4_26 = v1_2.j;
                int v7_24 = ((String) v1_2.g);
                v10_16 = ((String) v1_2.f);
                int v11_16 = ((String) v1_2.e);
                int v12_13 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                int v14_12 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v15_9 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v44_4 = v1_2.k;
                v0_11 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_3 = v4_26;
                v21_1 = "---y==";
                v22_0 = "点击列表坐标---index---x==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v4_1 = v14_12;
                v14_0 = v11_16;
                v11_2 = v12_13;
                v12_0 = v7_24;
                v7_0 = v1_2;
                v1_1 = v44_4;
                break;
            case 25:
                v0_12 = v1_2.k;
                v4_10 = v1_2.j;
                v7_7 = ((String) v1_2.f);
                v10_6 = ((String) v1_2.e);
                v11_2 = ((com.yunke.rpa.uni.UiObject) v1_2.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_3 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v15_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v21_1 = "---y==";
                v22_0 = "点击列表坐标---index---x==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                break;
            case 26:
                v4_13 = v1_2.l;
                v7_6 = v1_2.k;
                v10_0 = v1_2.j;
                v11_1 = ((String) v1_2.e);
                v12_2 = ((String) v1_2.d);
                v14_5 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v15_5 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                int v44_3 = v1_2.m;
                Object v0_49 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v21_1 = "---y==";
                v22_0 = "点击列表坐标---index---x==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v9_12 = v1_2;
                v1_3 = v0_49;
                v0_13 = v44_3;
                break;
            case 27:
                v4_4 = v1_2.m;
                v7_4 = v1_2.l;
                v10_3 = v1_2.k;
                v11_7 = v1_2.j;
                v12_0 = ((String) v1_2.e);
                v14_0 = ((String) v1_2.d);
                int v15_7 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                int v44_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v0_11 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v24_0 = v15_7;
                v15_9 = v44_2;
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 28:
                v4_0 = v1_2.k;
                v10_0 = v1_2.j;
                v11_1 = ((String) v1_2.e);
                v12_2 = ((String) v1_2.d);
                v15_3 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v7_5 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 29:
                v4_0 = v1_2.k;
                v10_0 = v1_2.j;
                v11_10 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v12_5 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v15_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 30:
                v4_0 = v1_2.k;
                v10_0 = v1_2.j;
                v11_10 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v12_5 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v15_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 31:
                v4_0 = v1_2.k;
                v15_8 = v1_2.j;
                v10_9 = ((com.yunke.rpa.uni.UiObject) v1_2.c);
                v11_11 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v12_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 32:
                v4_17 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v15_10 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 33:
                v4_17 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v15_16 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                v19 = 1;
                v5_45 = 20;
                v13_0 = "点击列表坐标---index---x==";
                break;
            case 34:
                v4_17 = ((com.yunke.repository.db.table.AppInstanceModel) v1_2.b);
                v15_16 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v1_2.a);
                kotlin.ResultKt.throwOnFailure(v0_21);
                v2_1 = "---y==";
                v17_0 = "mTaskConfig";
                v23_0 = "android.widget.TextView";
                v21_0 = "";
                int v10 = 1000;
                v5_45 = 20;
                v13_0 = "点击列表坐标---index---x==";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public static final synthetic Object e(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H(p1);
    }

    static synthetic Object e0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.d0(p1, p2);
    }

    public static final synthetic Object f(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.J(p1);
    }

    private final Object f0(String p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p1);
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object g(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.K(p1);
    }

    private final Object g0(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object h(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.L(p1);
    }

    private final Object h0(kotlin.coroutines.Continuation p13)
    {
        String v0_2;
        if (!(p13 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$l)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$l(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$l) p13);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$l) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$l) p13).f = (v1_2 - -2147483648);
            }
        }
        Object v13_2;
        Object v7_1;
        String v2_0;
        String v6_3;
        String v2_6;
        Object v13_4 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_2.f;
        if (v2_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_4);
            v13_2 = kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(1, 5), kotlin.random.Random.Default);
            String v2_5 = com.yunke.helper.script.Script.a.n();
            String v6_1 = new StringBuilder();
            v6_1.append("随机滑动次数: ");
            v6_1.append(v13_2);
            com.yunke.util.j.a(v2_5, v6_1.toString());
            v2_6 = 0;
            if (v2_6 >= v13_2) {
                return kotlin.Unit.INSTANCE;
            } else {
                v0_2.a = v13_2;
                v0_2.b = v2_6;
                v0_2.c = v2_6;
                v0_2.f = 1;
                String v6_6 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.a.E(v0_2);
                if (v6_6 != v1_1) {
                    v7_1 = v13_2;
                    v13_4 = v6_6;
                    v6_3 = v2_6;
                    if (!((Boolean) v13_4).booleanValue()) {
                        com.yunke.helper.accessibility.n.k1(500, (com.blankj.utilcode.util.g1.g() + -400), 300, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
                        Object v13_15 = com.yunke.helper.script.Script.a.n();
                        String v2_8 = (v2_6 + 1);
                        long v8_3 = new StringBuilder();
                        v8_3.append("完成第 ");
                        v8_3.append(v2_8);
                        v8_3.append(" 次滑动");
                        com.yunke.util.j.a(v13_15, v8_3.toString());
                        v0_2.a = v7_1;
                        v0_2.b = v6_3;
                        v0_2.f = 2;
                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.a.o0(2000, v0_2) != v1_1) {
                            v2_0 = v6_3;
                            v13_2 = v7_1;
                            v2_6 = (v2_0 + 1);
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v2_1 == 1) {
                v2_6 = v0_2.c;
                v6_3 = v0_2.b;
                v7_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v13_4);
            } else {
                if (v2_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_0 = v0_2.b;
                    String v6_4 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v13_4);
                    v13_2 = v6_4;
                }
            }
        }
        return v1_1;
    }

    public static final synthetic Object i(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, String p1, String p2, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.N(p1, p2, p3, p4);
    }

    private final Object i0(com.yunke.rpa.uni.UiObject p3, kotlin.coroutines.Continuation p4)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.uni.UiObject.E0(p3, 0, 0, 2, 0));
    }

    public static final synthetic Object j(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, String p1, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.S(p1, p2, p3);
    }

    public static final synthetic Object k(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, String p1, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.T(p1, p2, p3);
    }

    private final Object k0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$n)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$n(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$n) p7);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$n) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$n) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_4;
        Boolean v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b.isEmpty()) || (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b.size() < com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.i)) {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            } else {
                Boolean v7_8 = new java.util.ArrayList();
                v7_8.addAll(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b);
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b.clear();
                v0_2.a = this;
                v0_2.d = 1;
                if (this.c0(v7_8, v0_2) != v1_1) {
                    v2_4 = this;
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_4.o0(3000, v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final synthetic Object l(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.V(p1);
    }

    public static final synthetic Object m(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.X(p1);
    }

    public static final synthetic Object n(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.Y(p1);
    }

    public static final synthetic Object o(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Z(p1, p2);
    }

    private final Object o0(long p4, kotlin.coroutines.Continuation p6)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.DelayKt.delay(kotlin.ranges.RangesKt.coerceAtLeast((p4 + ((long) kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(0, 2000), kotlin.random.Random.Default))), 500), p6);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public static final synthetic Object p(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.a0(p1);
    }

    public static final synthetic Object q(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.c0(p1, p2);
    }

    public static synthetic Object q0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.TiktokSendActionModel p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        return p1.p0(p2, p3, p4, p5);
    }

    public static final synthetic Object r(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.d0(p1, p2);
    }

    private final Object r0(com.yunke.repository.db.table.AppInstanceModel p9, com.yunke.repository.model.TiktokSendActionModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$p v0_2;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$p)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$p(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$p) p11);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$p) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$p) p11).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v9_7;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v9_3;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v10_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v9_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v10_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v10_3;
        Object v11_2 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_2);
                v0_2.a = this;
                v0_2.b = p9;
                v0_2.c = p10;
                v0_2.f = 1;
                if (this.g0(v0_2) != v1_1) {
                    v2_1 = this;
                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b.clear();
                    v0_2.a = v2_1;
                    v0_2.b = p9;
                    v0_2.c = p10;
                    v0_2.f = 2;
                    v11_2 = v2_1.E(v0_2);
                    if (v11_2 != v1_1) {
                        v10_1 = p9;
                        v9_1 = p10;
                        if (!((Boolean) v11_2).booleanValue()) {
                            v0_2.a = v2_1;
                            v0_2.b = v10_1;
                            v0_2.c = v9_1;
                            v0_2.f = 3;
                            v11_2 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v0_2);
                            if (v11_2 != v1_1) {
                                if (((Boolean) v11_2).booleanValue()) {
                                    v0_2.a = v2_1;
                                    v0_2.b = v10_1;
                                    v0_2.c = v9_1;
                                    v0_2.f = 4;
                                    v11_2 = v2_1.E(v0_2);
                                    if (v11_2 != v1_1) {
                                        if (!((Boolean) v11_2).booleanValue()) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                            if (v9_1 != null) {
                                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.f = v9_1;
                                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.e = v9_1;
                                                if (!android.text.TextUtils.isEmpty(v9_1.getId())) {
                                                    v0_2.a = v2_1;
                                                    v0_2.b = v10_1;
                                                    v0_2.c = 0;
                                                    v0_2.f = 6;
                                                    v11_2 = v2_1.E(v0_2);
                                                    if (v11_2 != v1_1) {
                                                        v9_7 = v10_1;
                                                        v10_3 = v2_1;
                                                        if (!((Boolean) v11_2).booleanValue()) {
                                                            v0_2.a = v10_3;
                                                            v0_2.b = v9_7;
                                                            v0_2.f = 7;
                                                            v11_2 = v10_3.w0(v0_2);
                                                            if (v11_2 != v1_1) {
                                                                if (((Boolean) v11_2).booleanValue()) {
                                                                    v0_2.a = v10_3;
                                                                    v0_2.b = v9_7;
                                                                    v0_2.f = 9;
                                                                    v11_2 = v10_3.E(v0_2);
                                                                    if (v11_2 != v1_1) {
                                                                        if (!((Boolean) v11_2).booleanValue()) {
                                                                            v0_2.a = v10_3;
                                                                            v0_2.b = v9_7;
                                                                            v0_2.f = 10;
                                                                            v11_2 = v10_3.t0(v0_2);
                                                                            if (v11_2 != v1_1) {
                                                                                if (((Boolean) v11_2).booleanValue()) {
                                                                                    v0_2.a = v10_3;
                                                                                    v0_2.b = v9_7;
                                                                                    v0_2.f = 11;
                                                                                    v11_2 = v10_3.E(v0_2);
                                                                                    if (v11_2 != v1_1) {
                                                                                        if (!((Boolean) v11_2).booleanValue()) {
                                                                                            v0_2.a = v10_3;
                                                                                            v0_2.b = v9_7;
                                                                                            v0_2.f = 12;
                                                                                            v11_2 = v10_3.k0(v0_2);
                                                                                            if (v11_2 != v1_1) {
                                                                                                if (!((Boolean) v11_2).booleanValue()) {
                                                                                                    v0_2.a = 0;
                                                                                                    v0_2.b = 0;
                                                                                                    v0_2.f = 13;
                                                                                                    if (v10_3.d0(v9_7, v0_2) != v1_1) {
                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                    } else {
                                                                                                    }
                                                                                                } else {
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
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
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    v0_2.a = v10_3;
                                                                    v0_2.b = v9_7;
                                                                    v0_2.f = 8;
                                                                    v11_2 = v10_3.w0(v0_2);
                                                                    if (v11_2 != v1_1) {
                                                                        if (((Boolean) v11_2).booleanValue()) {
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                    }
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
                                                v0_2.a = v2_1;
                                                v0_2.b = v10_1;
                                                v0_2.c = 0;
                                                v0_2.f = 5;
                                                v11_2 = v2_1.L(v0_2);
                                                if (v11_2 != v1_1) {
                                                    v9_3 = v10_1;
                                                    v10_2 = v2_1;
                                                    v2_1 = v10_2;
                                                    v10_1 = v9_3;
                                                    v9_1 = ((com.yunke.repository.model.TiktokSendActionModel) v11_2);
                                                } else {
                                                }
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
                    } else {
                    }
                } else {
                }
            case 1:
                p10 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                p9 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 2:
                v9_1 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                v10_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 3:
                v9_1 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                v10_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 4:
                v9_1 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                v10_1 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 5:
                v9_3 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 6:
                v9_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 7:
                v9_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 8:
                v9_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 9:
                v9_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 10:
                v9_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 11:
                v9_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 12:
                v9_7 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v11_2);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public static final synthetic Object s(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f0(p1, p2);
    }

    static synthetic Object s0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokSendActionModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        return p1.r0(p2, p3, p4);
    }

    public static final synthetic Object t(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.g0(p1);
    }

    private final Object t0(kotlin.coroutines.Continuation p14)
    {
        String v0_6;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$q)) {
            v0_6 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$q(this, p14);
        } else {
            v0_6 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$q) p14);
            long v1_18 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$q) p14).e;
            if ((v1_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$q) p14).e = (v1_18 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$q v4 = v0_6;
        Object v14_4;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_1;
        long v1_13;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v12;
        long v1_15;
        Object v14_7 = v4.c;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v14_7);
                v4.a = this;
                v4.e = 1;
                if (this.o0(1500, v4) != v0_1) {
                    v1_15 = this;
                    Object v14_30 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v4.a = v1_15;
                    v4.e = 2;
                    v14_7 = v14_30.l0(1000, v4);
                    if (v14_7 != v0_1) {
                        Object v14_31 = ((com.yunke.rpa.uni.UiObject) v14_7);
                        if (v14_31 != null) {
                            v4.a = v1_15;
                            v4.e = 3;
                            if (v1_15.x0(v14_31, v4) != v0_1) {
                                Object v14_35 = com.yunke.rpa.api.By.a.q("android.widget.RelativeLayout").z("评论和@");
                                v4.a = v1_15;
                                v4.e = 4;
                                v14_7 = v14_35.l0(3000, v4);
                                if (v14_7 != v0_1) {
                                    v12 = v1_15;
                                    v1_13 = ((com.yunke.rpa.uni.UiObject) v14_7);
                                    if (v1_13 == 0) {
                                        v14_4 = 0;
                                        if (v14_4 != null) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了评论和@按钮页面");
                                            v4.a = 0;
                                            v4.b = 0;
                                            v4.e = 6;
                                            if (v12.o0(2000, v4) != v0_1) {
                                                Object v14_13 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("查看历史消息").w0(1);
                                                v4.e = 7;
                                                v14_7 = v14_13.l0(1000, v4);
                                                if (v14_7 != v0_1) {
                                                    long v1_9 = ((com.yunke.rpa.uni.UiObject) v14_7);
                                                    if (v1_9 == 0) {
                                                    } else {
                                                        v4.e = 8;
                                                        if (com.yunke.rpa.uni.UiObject.B(v1_9, 0, 0, v4, 2, 0) != v0_1) {
                                                            v4.e = 9;
                                                            if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.a.o0(1000, v4) != v0_1) {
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
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到评论和@按钮");
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        if ((!v1_13.isClickable()) || (!v1_13.isEnabled())) {
                                            v4.a = v12;
                                            v4.b = v1_13;
                                            v4.e = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_13, 0, 0, v4, 2, 0) != v0_1) {
                                                v2_1 = v12;
                                                v12 = v2_1;
                                                Object v14_3 = com.yunke.helper.script.Script.a.n();
                                                long v1_1 = v1_13.F();
                                                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_3 = new StringBuilder();
                                                v2_3.append("点击评论和@按钮---");
                                                v2_3.append(v1_1);
                                                com.yunke.util.j.a(v14_3, v2_3.toString());
                                                v14_4 = kotlin.Unit.INSTANCE;
                                            } else {
                                                return v0_1;
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v1_13, 0, 0, 2, 0);
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到列表01");
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v0_1;
                    }
                } else {
                    return v0_1;
                }
            case 1:
                v1_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 2:
                v1_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 3:
                v1_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 4:
                v1_15 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 5:
                v1_13 = ((com.yunke.rpa.uni.UiObject) v4.b);
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v14_7);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object u(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.h0(p1);
    }

    private final Object u0(com.yunke.repository.db.table.AppInstanceModel p11, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p12, String p13, String p14, kotlin.coroutines.Continuation p15)
    {
        Object v11_2;
        if (!(p15 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$r)) {
            v11_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$r(this, p15);
        } else {
            v11_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$r) p15);
            Object v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$r) p15).f;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$r) p15).f = (v0_2 - -2147483648);
            }
        }
        String v13_2;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v14_1;
        com.yunke.repository.model.WechatVideoCommentSimpleRecordModel v12_3;
        String v13_5;
        String v15_1 = v11_2.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = v11_2.f;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            String v15_3 = com.yunke.helper.script.Script.a.n();
            String v1_2 = new StringBuilder();
            v1_2.append("进入详情页---");
            v1_2.append(p13);
            com.yunke.util.j.a(v15_3, v1_2.toString());
            p12.setThirdFriendNickName(p13);
            v11_2.a = this;
            v11_2.b = p12;
            v11_2.c = p14;
            v11_2.f = 1;
            if (this.o0(3500, v11_2) != v0_1) {
                v13_2 = p14;
                v14_1 = this;
                v11_2.a = v14_1;
                v11_2.b = p12;
                v11_2.c = v13_2;
                v11_2.f = 2;
                v15_1 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.A0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a, 0, v11_2, 1, 0);
                if (v15_1 != v0_1) {
                    v13_5 = p12;
                    v12_3 = v13_2;
                    if (!((Boolean) v15_1).booleanValue()) {
                        v11_2.a = 0;
                        v11_2.b = 0;
                        v11_2.c = 0;
                        v11_2.f = 3;
                        if (v14_1.N("", v12_3, v13_5, v11_2) == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            }
        } else {
            if (v1_0 == 1) {
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v14_3 = ((String) v11_2.c);
                p12 = ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) v11_2.b);
                String v13_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v11_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v14_1 = v13_4;
                v13_2 = v14_3;
            } else {
                if (v1_0 == 2) {
                    v12_3 = ((String) v11_2.c);
                    v13_5 = ((com.yunke.repository.model.WechatVideoCommentSimpleRecordModel) v11_2.b);
                    v14_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v11_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                } else {
                    if (v1_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v15_1);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object v(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i0(p1, p2);
    }

    static synthetic Object v0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.model.WechatVideoCommentSimpleRecordModel p2, String p3, String p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = 0;
        }
        return p0.u0(p1, p2, p3, p4, p5);
    }

    public static final synthetic Object w(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.k0(p1);
    }

    private final Object w0(kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$s)) {
            v0_3 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$s(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$s) p14);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v1_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$s) p14).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$s) p14).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v1_9;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v1_4;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$s v4 = v0_3;
        Object v14_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
            v4.a = this;
            v4.d = 1;
            if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.A0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.a, 0, v4, 1, 0) != v0_1) {
                v1_4 = this;
                Object v14_11 = com.yunke.rpa.api.By.a.q("android.view.ViewGroup").z("消息").w0(1);
                v4.a = v1_4;
                v4.d = 2;
                v14_1 = v14_11.l0(1000, v4);
                if (v14_1 != v0_1) {
                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v12 = v1_4;
                    com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v1_8 = ((com.yunke.rpa.uni.UiObject) v14_1);
                    if (v1_8 != null) {
                        v4.a = v12;
                        v4.d = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 2, 0) != v0_1) {
                            v1_9 = v12;
                            v4.a = 0;
                            v4.d = 4;
                            if (v1_9.o0(1000, v4) == v0_1) {
                                return v0_1;
                            }
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v1_1 == 2) {
                    v1_4 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v4.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v1_1 == 3) {
                        v1_9 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v4.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v14_1);
                        }
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object x(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.o0(p1, p3);
    }

    private final Object x0(com.yunke.rpa.uni.UiObject p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$t v0_2;
        if (!(p11 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$t)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$t(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$t) p11);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$t) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$t) p11).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v2_3;
        Boolean v10_4;
        Object v11_2;
        int v5_1;
        Boolean v10_1;
        com.yunke.rpa.uni.UiObject v2_1;
        Object v11_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v11_2 = 0;
            v2_1 = this;
            v0_2.a = v2_1;
            v0_2.b = p10;
            v0_2.c = v11_2;
            v0_2.f = 1;
            int v5_4 = v2_1.Z(p10, v0_2);
            if (v5_4 != v1_1) {
                v2_3 = p10;
                v10_1 = v11_2;
                v11_1 = v5_4;
                v5_1 = v2_1;
                if (((Boolean) v11_1).booleanValue()) {
                    v10_4 = (v10_1 + 1);
                    v0_2.a = v5_1;
                    v0_2.b = v2_3;
                    v0_2.c = v10_4;
                    v0_2.f = 2;
                    if (v5_1.o0(500, v0_2) == v1_1) {
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                v10_1 = v0_2.c;
                v2_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_4 = v0_2.c;
                    v2_3 = ((com.yunke.rpa.uni.UiObject) v0_2.b);
                    v5_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    v11_2 = v10_4;
                    p10 = v2_3;
                    v2_1 = v5_1;
                    if (v11_2 < 10) {
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            }
        }
        return v1_1;
    }

    public static final synthetic Object y(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.model.TiktokSendActionModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.r0(p1, p2, p3);
    }

    public static final synthetic Object z(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t0(p1);
    }

    public final String I()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.l;
    }

    public final boolean M()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.p;
    }

    public final boolean O()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.c;
    }

    public final com.yunke.repository.model.TiktokSendActionModel P()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.e;
    }

    public final String Q()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.m;
    }

    public final String R()
    {
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.n;
    }

    public final Object U(kotlin.coroutines.Continuation p12)
    {
        String v0_2;
        if (!(p12 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$h)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$h(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$h) p12);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$h) p12).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$h) p12).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v7_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v12_3;
        int v2_1;
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v12_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v2_1 = 0;
            v12_3 = this;
            v0_2.a = v12_3;
            v0_2.b = v2_1;
            v0_2.e = 1;
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v7_5 = v12_3.E(v0_2);
            if (v7_5 != v1_1) {
                v7_1 = v12_3;
                v12_1 = v7_5;
                if (!((Boolean) v12_1).booleanValue()) {
                    v2_1++;
                    v0_2.a = v7_1;
                    v0_2.b = v2_1;
                    v0_2.e = 2;
                    if (v7_1.j0(v0_2) != v1_1) {
                        v0_2.a = v7_1;
                        v0_2.b = v2_1;
                        v0_2.e = 3;
                        if (v7_1.o0(700, v0_2) != v1_1) {
                            v0_2.a = v7_1;
                            v0_2.b = v2_1;
                            v0_2.e = 4;
                            v12_1 = v7_1.G(v0_2);
                            if (v12_1 == v1_1) {
                                return v1_1;
                            } else {
                                if (!((Boolean) v12_1).booleanValue()) {
                                    if (v2_1 < 8) {
                                        v12_3 = v7_1;
                                    }
                                } else {
                                    return kotlin.Unit.INSTANCE;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.b;
                v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.b;
                    v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v2_0 == 3) {
                        v2_1 = v0_2.b;
                        v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v2_1 = v0_2.b;
                            v7_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object W(String p10, kotlin.coroutines.Continuation p11)
    {
        int v0 = 0;
        if (!kotlin.text.StringsKt.isBlank(p10)) {
            boolean v1_6 = new kotlin.text.Regex("\\d{4}年\\d{1,2}月\\d{1,2}日");
            new kotlin.text.Regex("(昨天|前天|今天)\\s+\\d{1,2}:\\d{2}");
            new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}");
            new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)(?!\\s*\\d{1,2}:\\d{2})");
            new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日");
            new kotlin.text.Regex("\\d+(小时|分钟|天|时|分)前");
            new kotlin.text.Regex("\\d+秒前");
            java.util.Iterator v11_8 = kotlin.collections.CollectionsKt.listOf(new kotlin.text.Regex[] {v1_6, new kotlin.text.Regex("刚刚")}));
            if ((v11_8 == null) || (!v11_8.isEmpty())) {
                java.util.Iterator v11_9 = v11_8.iterator();
                while (v11_9.hasNext()) {
                    if (((kotlin.text.Regex) v11_9.next()).matches(p10)) {
                        v0 = 1;
                        break;
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object j0(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$m)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$m(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$m) p7);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$m) p7).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$m) p7).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_1;
        Object v7_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_2.a = this;
            v0_2.d = 1;
            v7_1 = this.E(v0_2);
            if (v7_1 != v1_1) {
                v2_1 = this;
                if (!((Boolean) v7_1).booleanValue()) {
                    com.yunke.rpa.api.By.K0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                    v0_2.a = 0;
                    v0_2.d = 2;
                    if (v2_1.o0(1500, v0_2) == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v7_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void l0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.l = p2;
        return;
    }

    public final void m0(boolean p1)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.p = p1;
        return;
    }

    public final void n0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.m = p2;
        return;
    }

    public final Object p0(String p11, com.yunke.repository.db.table.AppInstanceModel p12, com.yunke.repository.model.TiktokSendActionModel p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$o v0_2;
        if (!(p14 instanceof com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$o)) {
            v0_2 = new com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$o(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$o) p14);
            Object v1_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$o) p14).h;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage$o) p14).h = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.utils.WindowConsoleLogUtils v11_5;
        String v12_2;
        com.yunke.helper.utils.WindowConsoleLogUtils v11_3;
        String v14_1 = v0_2.f;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.h;
        int v7 = 1;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.c = 0;
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.e = 0;
            com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.o = 0;
            if (!android.text.TextUtils.isEmpty(p11)) {
                com.yunke.helper.utils.WindowConsoleLogUtils v11_14 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p11, com.yunke.common.net.entity.TaskEntity));
                if (v11_14 != null) {
                    if (v11_14.getInteractConfig() == null) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        String v14_10 = v11_14.getInteractConfig();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_10, "it.interactConfig");
                        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g = v14_10;
                        String v14_11 = v11_14.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_11, "it.taskKey");
                        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.m = v14_11;
                        com.yunke.helper.utils.WindowConsoleLogUtils v11_16 = v11_14.getTaskType();
                        if (v11_16 != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_16, "it.taskType ?: \"\"");
                        } else {
                            v11_16 = "";
                        }
                        com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.n = v11_16;
                    }
                }
                com.yunke.helper.utils.WindowConsoleLogUtils v11_17 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
                if (v11_17 != null) {
                    if (v11_17 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v11_17 = 0;
                    }
                    v11_17.setFilterEnabled(1);
                    com.yunke.helper.utils.WindowConsoleLogUtils v11_18 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
                    if (v11_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v11_18 = 0;
                    }
                    v11_18.setTimeFilterDays(3);
                    com.yunke.helper.utils.WindowConsoleLogUtils v11_19 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
                    if (v11_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v11_19 = 0;
                    }
                    v11_19.setLikeEnabled(0);
                    com.yunke.helper.utils.WindowConsoleLogUtils v11_20 = com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.g;
                    if (v11_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v11_20 = 0;
                    }
                    v11_20.setFollowEnabled(0);
                }
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.k = 0;
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.p = 0;
                com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b.clear();
                v0_2.a = this;
                v0_2.b = p12;
                v0_2.c = p13;
                v0_2.h = 1;
                if (this.J(v0_2) != v1_1) {
                    v11_3 = this;
                    v0_2.a = v11_3;
                    v0_2.b = 0;
                    v0_2.c = 0;
                    v0_2.h = 2;
                    v14_1 = v11_3.r0(p12, p13, v0_2);
                    if (v14_1 != v1_1) {
                        v12_2 = v11_3;
                        v11_5 = ((Boolean) v14_1).booleanValue();
                        if (!com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d.isEmpty()) {
                            com.yunke.common.utils.b0.s("key_xhs_combined_video_comment_history", com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.d));
                        }
                        if (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b.isEmpty()) {
                            v0_2.a = 0;
                            v0_2.d = v11_5;
                            v0_2.h = 4;
                            v14_1 = v12_2.V(v0_2);
                            if (v14_1 != v1_1) {
                                if ((!((Boolean) v14_1).booleanValue()) || (!com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b.isEmpty())) {
                                    if ((!com.yunke.util.TaskAutoManager.a.k()) && (com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.p)) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("评论获取完成，等待生成回复中");
                                        v11_5 = 1;
                                    }
                                } else {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("没有获取到新评论");
                                }
                                v0_2.e = v11_5;
                                v0_2.h = 5;
                                if (com.yunke.helper.script.xhs.XhsCombinedGuestStage.a.V1(v0_2) == v1_1) {
                                    return v1_1;
                                }
                            }
                        } else {
                            v0_2.a = v12_2;
                            v0_2.d = v11_5;
                            v0_2.h = 3;
                            if (v12_2.c0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage.b, v0_2) != v1_1) {
                            }
                        }
                    }
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v2_0 == 1) {
                p13 = ((com.yunke.repository.model.TiktokSendActionModel) v0_2.c);
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v11_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_1);
            } else {
                if (v2_0 == 2) {
                    v11_3 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } else {
                    if (v2_0 == 3) {
                        v11_5 = v0_2.d;
                        v12_2 = ((com.yunke.helper.script.xhs.XhsCombinedVideoCommentGetStage) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v14_1);
                    } else {
                        if (v2_0 == 4) {
                            v11_5 = v0_2.d;
                            kotlin.ResultKt.throwOnFailure(v14_1);
                        } else {
                            if (v2_0 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v11_5 = v0_2.e;
                                kotlin.ResultKt.throwOnFailure(v14_1);
                            }
                        }
                    }
                }
            }
        }
        if (v11_5 == null) {
            v7 = 0;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }
}
