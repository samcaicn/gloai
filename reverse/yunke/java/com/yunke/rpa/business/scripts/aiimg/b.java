package com.yunke.rpa.business.scripts.aiimg;
public final class b {
    public static final com.yunke.rpa.business.scripts.aiimg.b a;
    public static final kotlinx.coroutines.sync.a b;
    public static final boolean c;

    static b()
    {
        com.yunke.rpa.business.scripts.aiimg.b.a = new com.yunke.rpa.business.scripts.aiimg.b();
        com.yunke.rpa.business.scripts.aiimg.b.b = kotlinx.coroutines.sync.MutexKt.b(0, 1, 0);
        com.yunke.rpa.business.scripts.aiimg.b.c = 1;
        return;
    }

    public b()
    {
        return;
    }

    public static com.yunke.rpa.util.BySelector a(String p5, String p6, boolean p7, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p8)
    {
        kotlin.NoWhenBranchMatchedException v5_3 = com.yunke.rpa.util.By.a.c(p5);
        if (p7 == 0) {
            int v7_1 = com.yunke.rpa.business.scripts.aiimg.a.c[p8.ordinal()];
            if (v7_1 == 1) {
                return v5_3.i(p6);
            } else {
                if (v7_1 == 2) {
                    return v5_3.j(p6);
                } else {
                    if (v7_1 == 3) {
                        return v5_3.m(p6);
                    } else {
                        if (v7_1 == 4) {
                            return v5_3.k(p6);
                        } else {
                            if (v7_1 != 5) {
                                throw new kotlin.NoWhenBranchMatchedException();
                            } else {
                                return v5_3.l(p6);
                            }
                        }
                    }
                }
            }
        } else {
            int v7_3 = com.yunke.rpa.business.scripts.aiimg.a.c[p8.ordinal()];
            if (v7_3 == 1) {
                return v5_3.F(p6);
            } else {
                if (v7_3 == 2) {
                    return v5_3.G(p6);
                } else {
                    if (v7_3 == 3) {
                        return v5_3.K(p6);
                    } else {
                        if (v7_3 == 4) {
                            return v5_3.H(p6);
                        } else {
                            if (v7_3 != 5) {
                                throw new kotlin.NoWhenBranchMatchedException();
                            } else {
                                return v5_3.J(p6);
                            }
                        }
                    }
                }
            }
        }
    }

    public static boolean i(java.util.List p12, com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy p13)
    {
        if ((p12 != null) && (!p12.isEmpty())) {
            float v3_0;
            kotlin.NoWhenBranchMatchedException v12_19 = ((com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel) p12.get(0));
            String v2_3 = 0;
            if (v12_19 == null) {
                v3_0 = 0;
            } else {
                v3_0 = v12_19.getBbox();
            }
            if ((v3_0 != 0) && (v12_19.getBbox().size() >= 4)) {
                kotlin.Pair v4_0;
                String v2_7 = ((Number) v12_19.getBbox().get(0)).floatValue();
                float v3_6 = ((Number) v12_19.getBbox().get(1)).floatValue();
                float v6_3 = ((Number) v12_19.getBbox().get(2)).floatValue();
                kotlin.NoWhenBranchMatchedException v12_17 = ((Number) v12_19.getBbox().get(3)).floatValue();
                timber.log.Timber$b v9_2 = com.yunke.rpa.business.scripts.aiimg.a.b[p13.ordinal()];
                if (v9_2 == 1) {
                    v4_0 = new kotlin.Pair(Float.valueOf(((v2_7 + v6_3) / ((float) 2))), Float.valueOf(((v3_6 + v12_17) / ((float) 2))));
                } else {
                    if (v9_2 == 2) {
                        v4_0 = new kotlin.Pair(Float.valueOf(v2_7), Float.valueOf(v3_6));
                    } else {
                        if (v9_2 == 3) {
                            v4_0 = new kotlin.Pair(Float.valueOf(v6_3), Float.valueOf(v12_17));
                        } else {
                            if (v9_2 == 4) {
                                v4_0 = new kotlin.Pair(Float.valueOf(((v2_7 + v6_3) / ((float) 2))), Float.valueOf(v3_6));
                            } else {
                                if (v9_2 != 5) {
                                    throw new kotlin.NoWhenBranchMatchedException();
                                } else {
                                    v4_0 = new kotlin.Pair(Float.valueOf(((v2_7 + v6_3) / ((float) 2))), Float.valueOf(v12_17));
                                }
                            }
                        }
                    }
                }
                Float v7_3 = ((Number) v4_0.component1()).floatValue();
                kotlin.Pair v4_3 = ((Number) v4_0.component2()).floatValue();
                Float v8_2 = timber.log.Timber.a;
                timber.log.Timber$b v9_0 = v8_2.v("脚本执行");
                timber.log.Timber$b v13_1 = p13.getDescription();
                StringBuilder v10_1 = new StringBuilder();
                v10_1.append("矩形区域[");
                v10_1.append(v2_7);
                v10_1.append(", ");
                v10_1.append(v3_6);
                v10_1.append(", ");
                v10_1.append(v6_3);
                v10_1.append(", ");
                v10_1.append(v12_17);
                v10_1.append("], ");
                v10_1.append(v13_1);
                v10_1.append("点击坐标[");
                v10_1.append(v7_3);
                v10_1.append(", ");
                v10_1.append(v4_3);
                v10_1.append("]");
                timber.log.Timber$b v13_2 = new Object[0];
                v9_0.a(v10_1.toString(), v13_2);
                try {
                    com.yunke.rpa.util.a.a(v7_3, v4_3);
                    String v2_1 = new Object[0];
                    v8_2.v("脚本执行").a("点击执行成功", v2_1);
                    return 1;
                } catch (kotlin.NoWhenBranchMatchedException v12_6) {
                    timber.log.Timber$b v13_5 = timber.log.Timber.a.v("脚本执行");
                    kotlin.NoWhenBranchMatchedException v12_7 = v12_6.getMessage();
                    Object[] v0_2 = new StringBuilder();
                    v0_2.append("点击执行失败: ");
                    v0_2.append(v12_7);
                    Object[] v0_3 = new Object[0];
                    v13_5.r(v0_2.toString(), v0_3);
                    return 0;
                }
            } else {
                timber.log.Timber$b v13_7 = timber.log.Timber.a.v("脚本执行");
                if (v12_19 != null) {
                    v2_3 = v12_19.getBbox();
                }
                kotlin.NoWhenBranchMatchedException v12_10 = new StringBuilder();
                v12_10.append("坐标数据格式错误: ");
                v12_10.append(v2_3);
                Object[] v0_5 = new Object[0];
                v13_7.r(v12_10.toString(), v0_5);
                return 0;
            }
        } else {
            timber.log.Timber$b v13_8 = new Object[0];
            timber.log.Timber.a.v("脚本执行").a("AI识别结果为空，无法执行点击", v13_8);
            return 0;
        }
    }

    public final Object b(android.content.Context p17, String p18, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p19, boolean p20, boolean p21, String p22, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p23, kotlin.coroutines.jvm.internal.ContinuationImpl p24)
    {
        String v1_4;
        String v2_0 = p18;
        if (!(p24 instanceof com.yunke.rpa.business.scripts.aiimg.ByAi$findTextInScreenSync$1)) {
            v1_4 = new com.yunke.rpa.business.scripts.aiimg.ByAi$findTextInScreenSync$1(this, p24);
        } else {
            v1_4 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextInScreenSync$1) p24);
            android.content.Context v3_19 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextInScreenSync$1) p24).label;
            if ((v3_19 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextInScreenSync$1) p24).label = (v3_19 - -2147483648);
            }
        }
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextInScreenSync$1 v11 = v1_4;
        try {
            android.content.Context v15;
            String v1_13;
            Object v0_1;
            Object v0_0 = v11.result;
            Object v12 = kotlin.coroutines.intrinsics.a.e();
            v15 = 0;
            switch (v11.label) {
                case 0:
                    kotlin.e.b(v0_0);
                    Object v0_16;
                    Object v0_15 = com.yunke.base.data.d.a.l();
                    if (v0_15 == null) {
                        v0_16 = "";
                    } else {
                        v0_16 = v0_15.getCompany();
                        if (v0_16 == null) {
                        }
                    }
                    int v10 = v0_16;
                    Object v0_18 = timber.log.Timber.a.v("脚本执行");
                    String v1_32 = new StringBuilder();
                    v1_32.append("获取公司代码：");
                    v1_32.append(v10);
                    android.content.Context v3_21 = new Object[0];
                    v0_18.a(v1_32.toString(), v3_21);
                    Object v0_20 = com.yunke.rpa.business.scripts.aiimg.a.a[p19.ordinal()];
                    if (v0_20 == 1) {
                        v15 = p19;
                        v11.L$0 = p18;
                        v11.L$1 = p19;
                        v11.label = 1;
                        v0_0 = com.yunke.rpa.business.scripts.aiimg.d.a.d("", p18, p17, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.FULL_SCREEN, p20, p22, p21, "ai图像识别", p23, v10, v11);
                        if (v0_0 != v12) {
                            v2_0 = p18;
                            v0_1 = ((java.util.List) v0_0);
                            if ((v0_1 == null) || (v0_1.isEmpty())) {
                                String v1_16 = timber.log.Timber.a.v("脚本执行");
                                android.content.Context v3_9 = v15.getDescription();
                                com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v4_6 = new StringBuilder();
                                v4_6.append("在");
                                v4_6.append(v3_9);
                                v4_6.append("未找到指定文字：");
                                v4_6.append(v2_0);
                                com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v4_7 = new Object[0];
                                v1_16.a(v4_6.toString(), v4_7);
                                return v0_1;
                            } else {
                                String v2_3 = ((com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel) v0_1.get(0));
                                if (v2_3 != null) {
                                    String v1_19 = timber.log.Timber.a.v("脚本执行");
                                    android.content.Context v3_12 = v15.getDescription();
                                    com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v4_8 = v2_3.getContent();
                                    String v2_4 = v2_3.getBbox();
                                    boolean v5_6 = new StringBuilder();
                                    v5_6.append("在");
                                    v5_6.append(v3_12);
                                    v5_6.append("找到文字：");
                                    v5_6.append(v4_8);
                                    v5_6.append("，坐标：");
                                    v5_6.append(v2_4);
                                    com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v4_9 = new Object[0];
                                    v1_19.a(v5_6.toString(), v4_9);
                                }
                                return v0_1;
                            }
                        }
                    } else {
                        if (v0_20 == 2) {
                            v15 = p19;
                            v11.L$0 = p18;
                            v11.L$1 = p19;
                            v11.label = 2;
                            v0_0 = com.yunke.rpa.business.scripts.aiimg.d.a.d("", p18, p17, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.TOP_HALF, p20, p22, p21, "ai图像识别", p23, v10, v11);
                            if (v0_0 != v12) {
                                v0_1 = ((java.util.List) v0_0);
                            } else {
                            }
                        } else {
                            if (v0_20 == 3) {
                                v15 = p19;
                                v11.L$0 = p18;
                                v11.L$1 = p19;
                                v11.label = 3;
                                v0_0 = com.yunke.rpa.business.scripts.aiimg.d.a.d("", p18, p17, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.BOTTOM_HALF, p20, p22, p21, "ai图像识别", p23, v10, v11);
                                if (v0_0 != v12) {
                                    v0_1 = ((java.util.List) v0_0);
                                } else {
                                }
                            } else {
                                if (v0_20 == 4) {
                                    v15 = p19;
                                    v11.L$0 = p18;
                                    v11.L$1 = p19;
                                    v11.label = 4;
                                    v0_0 = com.yunke.rpa.business.scripts.aiimg.d.a.d("", p18, p17, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.LEFT_HALF, p20, p22, p21, "ai图像识别", p23, v10, v11);
                                    if (v0_0 != v12) {
                                        v0_1 = ((java.util.List) v0_0);
                                    } else {
                                    }
                                } else {
                                    if (v0_20 == 5) {
                                        v11.L$0 = p18;
                                        v11.L$1 = p19;
                                        v11.label = 5;
                                        v15 = p19;
                                        android.content.Context v3_6 = p17;
                                        v0_0 = com.yunke.rpa.business.scripts.aiimg.d.a.d("", p18, p17, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.RIGHT_HALF, p20, p22, p21, "ai图像识别", p23, v10, v11);
                                        if (v0_0 != v12) {
                                            v0_1 = ((java.util.List) v0_0);
                                        } else {
                                            return v12;
                                        }
                                    } else {
                                        try {
                                            v11.L$0 = p18;
                                            v11.L$1 = p19;
                                            v11.label = 6;
                                            v0_0 = com.yunke.rpa.business.scripts.aiimg.d.a.d("", p18, p17, p19, p20, p22, p21, "ai图像识别", p23, v10, v11);
                                        } catch (Object v0_6) {
                                            v3_6 = p19;
                                        }
                                        if (v0_0 != v12) {
                                            v1_13 = p19;
                                            v0_1 = ((java.util.List) v0_0);
                                            v15 = v1_13;
                                        }
                                        return v12;
                                    }
                                    v15 = v3_6;
                                }
                            }
                        }
                    }
                    return v12;
                case 1:
                    v1_13 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11.L$1);
                    v2_0 = ((String) v11.L$0);
                    kotlin.e.b(v0_0);
                    v15 = v1_13;
                    break;
                case 2:
                    v1_13 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11.L$1);
                    v2_0 = ((String) v11.L$0);
                    kotlin.e.b(v0_0);
                    v15 = v1_13;
                    break;
                case 3:
                    v1_13 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11.L$1);
                    v2_0 = ((String) v11.L$0);
                    kotlin.e.b(v0_0);
                    v15 = v1_13;
                    break;
                case 4:
                    v1_13 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11.L$1);
                    v2_0 = ((String) v11.L$0);
                    kotlin.e.b(v0_0);
                    v15 = v1_13;
                    break;
                case 5:
                    v1_13 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11.L$1);
                    v2_0 = ((String) v11.L$0);
                    kotlin.e.b(v0_0);
                    v15 = v1_13;
                    break;
                case 6:
                    v1_13 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11.L$1);
                    v2_0 = ((String) v11.L$0);
                    kotlin.e.b(v0_0);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_6) {
            v15 = v1_13;
        }
        String v1_22 = timber.log.Timber.a.v("脚本执行");
        String v2_6 = v15.getDescription();
        Object v0_9 = v0_6.getMessage();
        android.content.Context v3_17 = new StringBuilder();
        v3_17.append("在");
        v3_17.append(v2_6);
        v3_17.append("查找文字异常：");
        v3_17.append(v0_9);
        String v2_9 = new Object[0];
        v1_22.r(v3_17.toString(), v2_9);
        return 0;
    }

    public final Object c(com.yunke.base.YKAppContext p28, String p29, String p30, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p31, boolean p32, long p33, boolean p35, boolean p36, boolean p37, boolean p38, boolean p39, boolean p40, String p41, com.yunke.rpa.model.UiObject p42, boolean p43, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p44, kotlin.coroutines.jvm.internal.ContinuationImpl p45)
    {
        Object[] v5_2;
        int v1_0 = p29;
        if (!(p45 instanceof com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2)) {
            v5_2 = new com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2(this, p45);
        } else {
            v5_2 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2) p45);
            com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v7_10 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2) p45).label;
            if ((v7_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2) p45).label = (v7_10 - -2147483648);
            }
        }
        timber.log.Timber$b v24;
        boolean v19_0;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_23;
        com.yunke.rpa.model.UiObject v13_3;
        boolean v6_4;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v8_0;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v31_1;
        Object[] v5_5;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v20_0;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v15_3;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_7;
        Object[] v3_18;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v8_3;
        boolean v6_7;
        Object[] v5_8;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v8_4;
        timber.log.Timber$b v14_0;
        Object[] v3_2;
        boolean v12_0;
        boolean v33_1;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v7_0;
        com.yunke.rpa.model.UiObject v22_0;
        timber.log.Timber$b v0_40;
        Object[] v3_5;
        boolean v9_0;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_14;
        timber.log.Timber$b v0_6;
        Object[] v5_0;
        boolean v9_1;
        timber.log.Timber$b v0_25;
        boolean v12_5;
        String v18_0;
        com.yunke.rpa.model.UiObject v2_16;
        boolean v9_5;
        com.yunke.rpa.model.UiObject v10_1;
        com.yunke.rpa.model.UiObject v2_1;
        boolean v6_0;
        timber.log.Timber$b v14_10;
        timber.log.Timber$b v0_30;
        Object[] v3_12;
        com.yunke.rpa.model.UiObject v10_3;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_2;
        int v1_1;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v15_0;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_22;
        boolean v6_3;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v11_1 = v5_2;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_5 = v11_1.result;
        Object[] v5_6 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v7_3 = v11_1.label;
        v10_3 = "脚本执行";
        Object v21_0 = v4_5;
        try {
            if (v7_3 == null) {
                int v16 = 4;
                kotlin.e.b(v21_0);
                com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v7_5;
                if (android.text.TextUtils.isEmpty(p41)) {
                    v7_5 = "";
                } else {
                    v7_5 = p41;
                }
                com.yunke.rpa.model.UiObject v22_1;
                com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_15 = timber.log.Timber.a;
                Object v21_2 = v5_6;
                Object[] v5_9 = v4_15.v("脚本执行");
                if (p32 == null) {
                    v22_1 = "desc";
                } else {
                    v22_1 = "text";
                }
                com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v8_5 = v22_1;
                com.yunke.rpa.business.scripts.aiimg.TextMatchMode v15_7;
                if (p35 == null) {
                    v15_7 = "关闭";
                } else {
                    v15_7 = "开启";
                }
                timber.log.Timber$b v14_7;
                if (p37 == null) {
                    v14_7 = "关闭";
                } else {
                    v14_7 = "开启";
                }
                boolean v6_9;
                if (!p40) {
                    v6_9 = "关闭";
                } else {
                    v6_9 = "开启";
                }
                com.yunke.rpa.model.UiObject v13_7;
                if (p36 == null) {
                    v13_7 = "关闭";
                } else {
                    v13_7 = "开启";
                }
                boolean v12_9;
                if (p38 == null) {
                    v12_9 = "关闭";
                } else {
                    v12_9 = "开启";
                }
                Object[] v3_27;
                if (!p39) {
                    v3_27 = "关闭";
                } else {
                    v3_27 = "开启";
                }
                timber.log.Timber$b v0_47;
                if (!p43) {
                    v0_47 = "关闭";
                } else {
                    v0_47 = "开启";
                }
                com.yunke.rpa.model.UiObject v22_3 = v11_1;
                com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v11_3 = new StringBuilder();
                Object v41_1 = v4_15;
                v11_3.append("开始查找文字：");
                v11_3.append(p29);
                v11_3.append("，类名：");
                v11_3.append(p30);
                v11_3.append("，使用");
                v11_3.append(v8_5);
                v11_3.append("属性，验证模式：");
                v11_3.append(v15_7);
                v11_3.append("，传统查找：");
                v11_3.append(v14_7);
                v11_3.append("，AI图像识别：");
                v11_3.append(v6_9);
                v11_3.append("，弹窗检测：");
                v11_3.append(v13_7);
                v11_3.append("，点击模式：");
                v11_3.append(v12_9);
                v11_3.append("，弹窗优先：");
                v11_3.append(v3_27);
                v11_3.append("，点击父控件：");
                v11_3.append(v0_47);
                v11_3.append("，文本匹配：");
                v11_3.append(p44);
                v11_3.append("，AI描述：");
                v11_3.append(v7_5);
                com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_0 = new Object[0];
                v5_9.a(v11_3.toString(), v4_0);
                if (p37 == null) {
                    v15_0 = p35;
                    com.yunke.rpa.model.UiObject v13_0 = v7_5;
                    v1_0 = "脚本执行";
                    v14_0 = v21_2;
                    v11_1 = v22_3;
                    Object[] v3_1 = new Object[0];
                    v41_1.v("脚本执行").a("跳过第一步传统元素查找，直接使用AI图像识别", v3_1);
                    v5_0 = p31;
                    v6_0 = p32;
                    v31_1 = p36;
                    v7_0 = p38;
                    v10_1 = p40;
                    v2_1 = p42;
                    v8_0 = p43;
                    v9_0 = p44;
                    v18_0 = "跳过传统元素查找";
                    v22_0 = v13_0;
                    v12_0 = p33;
                    v33_1 = p39;
                    v3_2 = p29;
                    v4_2 = p30;
                    v0_6 = this;
                    v0_6.getClass();
                    if ((v10_1 == null) || (!com.yunke.rpa.business.scripts.aiimg.b.c)) {
                        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_13 = new Object[0];
                        timber.log.Timber.a.v(v1_0).a("跳过第二步AI图像识别", v4_13);
                        return v18_0;
                    } else {
                        v11_1.L$0 = v0_6;
                        v11_1.L$1 = v3_2;
                        v11_1.L$2 = v4_2;
                        v11_1.L$3 = v5_0;
                        v11_1.L$4 = v2_1;
                        v11_1.L$5 = v9_0;
                        v11_1.L$6 = 0;
                        v11_1.L$7 = 0;
                        v11_1.Z$0 = v6_0;
                        v11_1.J$0 = v12_0;
                        v11_1.Z$1 = v15_0;
                        v11_1.Z$2 = v7_0;
                        v11_1.Z$3 = v8_0;
                        v11_1.label = 3;
                        timber.log.Timber$b v27_2 = v0_6;
                        int v28_2 = v3_2;
                        Object[] v30_3 = v5_0;
                        Object[] v32_2 = v7_0;
                        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v35_1 = v9_0;
                        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v36_1 = v11_1;
                        timber.log.Timber$b v0_29 = v27_2.d(v28_2, p28, v30_3, v31_1, v32_2, v33_1, v22_0, v35_1, v36_1);
                        v11_1 = v36_1;
                        if (v0_29 != v14_0) {
                            v10_3 = v27_2;
                            v5_8 = v28_2;
                            v4_14 = v0_29;
                            v0_30 = v8_0;
                            v8_4 = v6_0;
                            v6_4 = v12_0;
                            v12_5 = v30_3;
                            v13_3 = v4_2;
                            v3_12 = v32_2;
                            v9_5 = v35_1;
                            com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_21 = ((String) v4_14);
                            v10_3.getClass();
                            if (v4_21.length() != 0) {
                                timber.log.Timber$b v0_35 = timber.log.Timber.a.v(v1_0);
                                com.yunke.rpa.model.UiObject v2_13 = new StringBuilder();
                                v2_13.append("AI图像识别失败：");
                                v2_13.append(v4_21);
                                Object[] v5_11 = new Object[0];
                                v0_35.a(v2_13.toString(), v5_11);
                                return v4_21;
                            } else {
                                timber.log.Timber$b v27_3 = v15_0;
                                com.yunke.rpa.business.scripts.aiimg.TextMatchMode v15_6 = timber.log.Timber.a;
                                Object v21_3 = v14_0;
                                Exception v17_1 = v0_30;
                                String v18_1 = v3_12;
                                boolean v19_2 = v6_4;
                                boolean v6_5 = new Object[0];
                                v15_6.v(v1_0).a("AI图像识别成功", v6_5);
                                if (v27_3 == null) {
                                    Object[] v5_12 = new Object[0];
                                    v15_6.v(v1_0).a("AI成功，跳过验证步骤", v5_12);
                                    return v4_21;
                                } else {
                                    com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v7_7 = new Object[0];
                                    v15_6.v(v1_0).a("AI图像识别成功，开始验证点击效果...", v7_7);
                                    v11_1.L$0 = v10_3;
                                    v11_1.L$1 = v5_8;
                                    v11_1.L$2 = v13_3;
                                    v11_1.L$3 = v12_5;
                                    v11_1.L$4 = v2_1;
                                    v11_1.L$5 = v9_5;
                                    v11_1.L$6 = v4_21;
                                    v11_1.Z$0 = v8_4;
                                    v6_7 = v19_2;
                                    v11_1.J$0 = v6_7;
                                    v3_18 = v18_1;
                                    v11_1.Z$1 = v3_18;
                                    timber.log.Timber$b v0_39 = v17_1;
                                    v11_1.Z$2 = v0_39;
                                    v11_1.label = 4;
                                    v15_3 = v21_3;
                                    if (kotlinx.coroutines.DelayKt.b(1500, v11_1) != v15_3) {
                                        v2_16 = v0_39;
                                        v0_40 = v4_21;
                                        v4_22 = v2_1;
                                        v14_10 = v5_8;
                                        v10_3.getClass();
                                        v11_1.L$0 = v0_40;
                                        v11_1.L$1 = 0;
                                        v11_1.L$2 = 0;
                                        v11_1.L$3 = 0;
                                        v11_1.L$4 = 0;
                                        v11_1.L$5 = 0;
                                        v11_1.L$6 = 0;
                                        v11_1.label = 5;
                                        v4_23 = v10_3.j(v14_10, v13_3, v8_4, v6_7, v3_18, v4_22, v2_16, v9_5, v12_5, v11_1);
                                        if (v4_23 != v15_3) {
                                            com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_24 = ((String) v4_23);
                                            com.yunke.rpa.model.UiObject v2_18 = timber.log.Timber.a.v(v1_0);
                                            Object[] v3_21 = new StringBuilder();
                                            v3_21.append("验证结果：");
                                            v3_21.append(v4_24);
                                            Object[] v5_17 = new Object[0];
                                            v2_18.a(v3_21.toString(), v5_17);
                                            return v0_40;
                                        } else {
                                            return v15_3;
                                        }
                                    } else {
                                        return v15_3;
                                    }
                                }
                            }
                        } else {
                            v15_3 = v14_0;
                            return v15_3;
                        }
                    }
                } else {
                    Object[] v5_3 = new Object[0];
                    v41_1.v("脚本执行").a("第一步：尝试使用 By.clazz 进行元素查找", v5_3);
                    v11_1 = v22_3;
                    v11_1.L$0 = this;
                    v11_1.L$1 = p28;
                    v11_1.L$2 = p29;
                    v11_1.L$3 = p30;
                    v11_1.L$4 = p31;
                    v11_1.L$5 = p42;
                    v11_1.L$6 = p44;
                    v11_1.L$7 = v7_5;
                    v11_1.Z$0 = p32;
                    v11_1.J$0 = p33;
                    v15_0 = p35;
                    v11_1.Z$1 = p35;
                    v11_1.Z$2 = p36;
                    v11_1.Z$3 = p38;
                    v11_1.Z$4 = p39;
                    v11_1.Z$5 = p40;
                    v11_1.Z$6 = p43;
                    v11_1.label = 1;
                    v24 = "脚本执行";
                    v14_0 = v21_2;
                    com.yunke.rpa.model.UiObject v13_2 = v7_5;
                    boolean v12_4 = this.g(p29, p30, p32, p33, p38, p42, p43, p44, p31, v11_1);
                    if (v12_4 != v14_0) {
                        v1_1 = p28;
                        v3_5 = p30;
                        v4_7 = p31;
                        v5_5 = p32;
                        v8_3 = p36;
                        v7_0 = p38;
                        v6_3 = p39;
                        v9_1 = p40;
                        v10_3 = p42;
                        v19_0 = p43;
                        v20_0 = p44;
                        v21_0 = v12_4;
                        v22_0 = v13_2;
                        v12_0 = p33;
                        v0_25 = ((String) v21_0);
                        if (v0_25.length() != 0) {
                            p28 = v1_1;
                            v1_0 = v24;
                            com.yunke.rpa.model.UiObject v2_7 = timber.log.Timber.a.v(v1_0);
                            Object[] v30_2 = v3_5;
                            Object[] v3_8 = new StringBuilder();
                            com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v31_2 = v4_7;
                            v3_8.append("第一步失败：");
                            v3_8.append(v0_25);
                            v3_8.append("，继续执行AI图像识别");
                            Object[] v32_1 = v0_25;
                            timber.log.Timber$b v0_26 = new Object[0];
                            v2_7.a(v3_8.toString(), v0_26);
                            v18_0 = v32_1;
                            v33_1 = v6_3;
                            v2_1 = v10_3;
                            v6_0 = v5_5;
                            v10_1 = v9_1;
                            v9_0 = v20_0;
                            v5_0 = v31_2;
                            v31_1 = v8_3;
                            v8_0 = v19_0;
                            v0_6 = this;
                            v3_2 = p29;
                            v4_2 = v30_2;
                        } else {
                            if (v7_0 == null) {
                                try {
                                    com.yunke.rpa.model.UiObject v2_9 = v24;
                                    try {
                                        try {
                                            Object[] v5_10 = new Object[0];
                                            timber.log.Timber.a.v(v2_9).a("第一步成功，无需进行AI图像识别", v5_10);
                                            return v0_25;
                                        } catch (timber.log.Timber$b v0_31) {
                                            v1_0 = v2_9;
                                        }
                                    } catch (timber.log.Timber$b v0_31) {
                                    }
                                    v5_10 = new Object[0];
                                    timber.log.Timber.a.v(v2_9).a("第一步成功，无需进行AI图像识别", v5_10);
                                    return v0_25;
                                } catch (timber.log.Timber$b v0_31) {
                                    v2_9 = v24;
                                }
                            } else {
                                v11_1.L$0 = v0_25;
                                v11_1.L$1 = 0;
                                v11_1.L$2 = 0;
                                v11_1.L$3 = 0;
                                v11_1.L$4 = 0;
                                v11_1.L$5 = 0;
                                v11_1.L$6 = 0;
                                v11_1.L$7 = 0;
                                v11_1.label = 2;
                                v1_0 = kotlinx.coroutines.DelayKt.b(500, v11_1);
                                if (v1_0 != v14_0) {
                                }
                            }
                        }
                    }
                }
            } else {
                if (v7_3 == 1) {
                    com.yunke.rpa.model.UiObject v2 = 5;
                    int v1_2 = v11_1.Z$6;
                    Object[] v3_6 = v11_1.Z$5;
                    v6_3 = v11_1.Z$4;
                    v7_0 = v11_1.Z$3;
                    v8_3 = v11_1.Z$2;
                    boolean v9_2 = v11_1.Z$1;
                    v12_0 = v11_1.J$0;
                    timber.log.Timber$b v14_1 = v11_1.Z$0;
                    com.yunke.rpa.business.scripts.aiimg.TextMatchMode v15_2 = ((String) v11_1.L$7);
                    com.yunke.rpa.model.UiObject v2_4 = ((com.yunke.rpa.model.UiObject) v11_1.L$5);
                    v4_7 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11_1.L$4);
                    timber.log.Timber$b v27_1 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v11_1.L$6);
                    int v28_1 = ((String) v11_1.L$3);
                    p29 = ((String) v11_1.L$2);
                    Object[] v30_1 = ((android.content.Context) v11_1.L$1);
                    timber.log.Timber$b v0_23 = ((com.yunke.rpa.business.scripts.aiimg.b) v11_1.L$0);
                    kotlin.e.b(v21_0);
                    v14_0 = v5_6;
                    v5_5 = v14_1;
                    v20_0 = v27_1;
                    this = v0_23;
                    v19_0 = v1_2;
                    v24 = "脚本执行";
                    v22_0 = v15_2;
                    v1_1 = v30_1;
                    v10_3 = v2_4;
                    v15_0 = v9_2;
                    v9_1 = v3_6;
                    v3_5 = v28_1;
                } else {
                    if (v7_3 == 2) {
                        v0_25 = ((String) v11_1.L$0);
                        kotlin.e.b(v21_0);
                        v24 = "脚本执行";
                    } else {
                        if (v7_3 == 3) {
                            v0_30 = v11_1.Z$3;
                            v3_12 = v11_1.Z$2;
                            com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v4_19 = v11_1.Z$1;
                            v6_4 = v11_1.J$0;
                            v8_4 = v11_1.Z$0;
                            v9_5 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v11_1.L$5);
                            boolean v12_7 = ((com.yunke.rpa.model.UiObject) v11_1.L$4);
                            com.yunke.rpa.model.UiObject v13_5 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11_1.L$3);
                            timber.log.Timber$b v14_3 = ((String) v11_1.L$2);
                            com.yunke.rpa.business.scripts.aiimg.TextMatchMode v15_5 = ((String) v11_1.L$1);
                            int v1_9 = ((com.yunke.rpa.business.scripts.aiimg.b) v11_1.L$0);
                            kotlin.e.b(v21_0);
                            v10_3 = v1_9;
                            v1_0 = "脚本执行";
                            v2_1 = v12_7;
                            v12_5 = v13_5;
                            v13_3 = v14_3;
                            v14_0 = v5_6;
                            v5_8 = v15_5;
                            v15_0 = v4_19;
                            v4_14 = v21_0;
                        } else {
                            if (v7_3 == 4) {
                                timber.log.Timber$b v0_41 = v11_1.Z$2;
                                int v1_10 = v11_1.Z$1;
                                Object[] v3_19 = v11_1.J$0;
                                boolean v6_8 = v11_1.Z$0;
                                com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v7_9 = ((String) v11_1.L$6);
                                com.yunke.rpa.business.scripts.aiimg.ByAi$findTextBaseSuspend$2 v8_7 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v11_1.L$5);
                                boolean v9_8 = ((com.yunke.rpa.model.UiObject) v11_1.L$4);
                                v12_5 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v11_1.L$3);
                                v13_3 = ((String) v11_1.L$2);
                                v14_10 = ((String) v11_1.L$1);
                                com.yunke.rpa.business.scripts.aiimg.TextMatchMode v15_9 = ((com.yunke.rpa.business.scripts.aiimg.b) v11_1.L$0);
                                kotlin.e.b(v21_0);
                                v2_16 = v0_41;
                                v0_40 = v7_9;
                                v3_18 = v1_10;
                                v4_22 = v9_8;
                                v1_0 = "脚本执行";
                                v10_3 = v15_9;
                                v15_3 = v5_6;
                                v9_5 = v8_7;
                                v8_4 = v6_8;
                                v6_7 = v3_19;
                            } else {
                                if (v7_3 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    v0_40 = ((String) v11_1.L$0);
                                    kotlin.e.b(v21_0);
                                    v1_0 = "脚本执行";
                                    v4_23 = v21_0;
                                    v4_24 = ((String) v4_23);
                                    v2_18 = timber.log.Timber.a.v(v1_0);
                                    v3_21 = new StringBuilder();
                                    v3_21.append("验证结果：");
                                    v3_21.append(v4_24);
                                    v5_17 = new Object[0];
                                    v2_18.a(v3_21.toString(), v5_17);
                                    return v0_40;
                                }
                            }
                        }
                    }
                }
            }
        } catch (timber.log.Timber$b v0_31) {
            v1_0 = v10_3;
        } catch (timber.log.Timber$b v0_31) {
            v1_0 = v24;
        }
        int v1_12 = timber.log.Timber.a.v(v1_0);
        com.yunke.rpa.model.UiObject v2_20 = v0_31.getMessage();
        Object[] v3_24 = new StringBuilder();
        v3_24.append("查找文字异常：");
        v3_24.append(v2_20);
        Object[] v3_26 = new Object[0];
        v1_12.r(v3_24.toString(), v3_26);
        timber.log.Timber$b v0_45 = v0_31.getMessage();
        int v1_14 = new StringBuilder();
        v1_14.append("查找异常：");
        v1_14.append(v0_45);
        return v1_14.toString();
    }

    public final Object d(String p19, android.content.Context p20, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p21, boolean p22, boolean p23, boolean p24, String p25, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p26, kotlin.coroutines.jvm.internal.ContinuationImpl p27)
    {
        boolean v1_1;
        if (!(p27 instanceof com.yunke.rpa.business.scripts.aiimg.ByAi$getAiImgBase$1)) {
            v1_1 = new com.yunke.rpa.business.scripts.aiimg.ByAi$getAiImgBase$1(this, p27);
        } else {
            v1_1 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$getAiImgBase$1) p27);
            String v2_25 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$getAiImgBase$1) p27).label;
            if ((v2_25 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ByAi$getAiImgBase$1) p27).label = (v2_25 - -2147483648);
            }
        }
        String v2_2;
        String v6_2;
        StringBuilder v3_0;
        StringBuilder v10_2;
        Object v0_25;
        kotlinx.coroutines.sync.a v15_1;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode v12_0;
        StringBuilder v5_2;
        boolean v13_0;
        String v6_7;
        String v11_1;
        boolean v1_2;
        Object v0_4 = v1_1.result;
        String v2_3 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v3_2 = v1_1.label;
        try {
            if (v3_2 == null) {
                kotlin.e.b(v0_4);
                Object v0_16 = com.yunke.rpa.business.scripts.aiimg.b.b;
                v3_0 = p19;
                v1_1.L$0 = p19;
                v1_1.L$1 = p20;
                v10_2 = p21;
                v1_1.L$2 = p21;
                v11_1 = p25;
                v1_1.L$3 = p25;
                v12_0 = p26;
                v1_1.L$4 = p26;
                v1_1.L$5 = v0_16;
                v13_0 = p22;
                v1_1.Z$0 = p22;
                v1_1.Z$1 = p23;
                v1_1.Z$2 = p24;
                v1_1.label = 1;
                if (v0_16.lock(0, v1_1) != v2_3) {
                    v5_2 = v0_16;
                    v0_25 = p24;
                    v15_1 = p20;
                    v6_7 = p23;
                    Object[] v9_6;
                    timber.log.Timber$b v14_4 = timber.log.Timber.a.v("脚本执行");
                    if (!v13_0) {
                        v9_6 = "关闭";
                    } else {
                        v9_6 = "开启";
                    }
                    long v8_18;
                    if (v0_25 == null) {
                        v8_18 = "关闭";
                    } else {
                        v8_18 = "开启";
                    }
                    Object v0_26;
                    String v24_1;
                    if (v11_1.length() != 0) {
                        v24_1 = v0_25;
                        v0_26 = v11_1;
                    } else {
                        v24_1 = v0_25;
                        v0_26 = "无(文字搜索)";
                    }
                    Object[] v22_1 = v10_2;
                    StringBuilder v10_5 = new StringBuilder();
                    String v25_1 = v11_1;
                    v10_5.append("第二步：开始AI图像识别查找文字：");
                    v10_5.append(v3_0);
                    v10_5.append("，弹窗检测：");
                    v10_5.append(v9_6);
                    v10_5.append("，弹窗优先：");
                    v10_5.append(v8_18);
                    v10_5.append("，AI描述：");
                    v10_5.append(v0_26);
                    Object[] v9_1 = new Object[0];
                    v14_4.a(v10_5.toString(), v9_1);
                    if (v15_1 != null) {
                        Object v0_2 = new com.yunke.rpa.business.scripts.aiimg.ByAi$getAiImgBase$2$result$1;
                        boolean v21_1 = v3_0;
                        v0_2(v15_1, v21_1, v22_1, v13_0, v24_1, v25_1, v12_0, 0);
                        v1_1.L$0 = v3_0;
                        v1_1.L$1 = v5_2;
                        v1_1.L$2 = 0;
                        v1_1.L$3 = 0;
                        v1_1.L$4 = 0;
                        v1_1.L$5 = 0;
                        v1_1.Z$0 = v6_7;
                        v1_1.label = 2;
                        v0_4 = kotlinx.coroutines.TimeoutKt.c(35000, v0_2, v1_1);
                        if (v0_4 != v2_3) {
                            v1_2 = v3_0;
                            v3_0 = v5_2;
                            v2_2 = v6_7;
                            Object v0_9 = ((java.util.List) v0_4);
                            if (v0_9 != null) {
                                if (!v0_9.isEmpty()) {
                                    StringBuilder v5_4 = timber.log.Timber.a;
                                    String v6_4 = v5_4.v("脚本执行");
                                    long v8_9 = com.blankj.utilcode.util.i.g(v0_9);
                                    Object[] v9_4 = new StringBuilder();
                                    v9_4.append("AI识别结果: ");
                                    v9_4.append(v8_9);
                                    StringBuilder v10_1 = new Object[0];
                                    v6_4.a(v9_4.toString(), v10_1);
                                    v6_2 = "";
                                    if (v2_2 != null) {
                                        try {
                                            Object v0_13 = com.yunke.rpa.business.scripts.aiimg.b.i(v0_9, com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.CENTER);
                                        } catch (Object v0_14) {
                                            String v2_12 = timber.log.Timber.a.v("脚本执行");
                                            Object v0_15 = v0_14.getMessage();
                                            StringBuilder v5_6 = new StringBuilder();
                                            v5_6.append("AI识别结果点击异常：");
                                            v5_6.append(v1_2);
                                            v5_6.append("，异常信息：");
                                            v5_6.append(v0_15);
                                            String v4_3 = new Object[0];
                                            v2_12.r(v5_6.toString(), v4_3);
                                            v0_13 = 0;
                                        }
                                        if (v0_13 == null) {
                                            Object v0_19 = timber.log.Timber.a.v("脚本执行");
                                            String v2_14 = new StringBuilder();
                                            v2_14.append("AI图像识别点击失败：");
                                            v2_14.append(v1_2);
                                            String v2_15 = new Object[0];
                                            v0_19.a(v2_14.toString(), v2_15);
                                            v6_2 = "没有获取到节点2";
                                            v3_0.unlock(0);
                                            return v6_2;
                                        } else {
                                            Object v0_21 = timber.log.Timber.a.v("脚本执行");
                                            String v2_17 = new StringBuilder();
                                            v2_17.append("AI图像识别点击成功：");
                                            v2_17.append(v1_2);
                                            String v2_18 = new Object[0];
                                            v0_21.a(v2_17.toString(), v2_18);
                                        }
                                    } else {
                                        Object v0_22 = v5_4.v("脚本执行");
                                        String v2_20 = new StringBuilder();
                                        v2_20.append("AI图像识别找到元素且无需点击：");
                                        v2_20.append(v1_2);
                                        String v2_21 = new Object[0];
                                        v0_22.a(v2_20.toString(), v2_21);
                                    }
                                } else {
                                }
                            }
                            Object v0_24 = timber.log.Timber.a.v("脚本执行");
                            String v2_23 = new StringBuilder();
                            v2_23.append("AI图像识别未找到文字：");
                            v2_23.append(v1_2);
                            String v2_24 = new Object[0];
                            v0_24.a(v2_23.toString(), v2_24);
                            v6_2 = "没有获取到节点1";
                        } else {
                            return v2_3;
                        }
                    } else {
                        Object v0_6 = "content为空";
                        v6_2 = v0_6;
                        v3_0 = v5_2;
                    }
                }
            } else {
                if (v3_2 == 1) {
                    StringBuilder v3_3 = v1_1.Z$2;
                    v6_7 = v1_1.Z$1;
                    StringBuilder v10_3 = v1_1.Z$0;
                    String v11_3 = ((kotlinx.coroutines.sync.a) v1_1.L$5);
                    v12_0 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v1_1.L$4);
                    boolean v13_2 = ((String) v1_1.L$3);
                    timber.log.Timber$b v14_2 = ((com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion) v1_1.L$2);
                    v15_1 = ((android.content.Context) v1_1.L$1);
                    StringBuilder v5_9 = ((String) v1_1.L$0);
                    kotlin.e.b(v0_4);
                    v0_25 = v3_3;
                    v3_0 = v5_9;
                    v5_2 = v11_3;
                    v11_1 = v13_2;
                    v13_0 = v10_3;
                    v10_2 = v14_2;
                } else {
                    if (v3_2 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_2 = v1_1.Z$0;
                        v3_0 = ((kotlinx.coroutines.sync.a) v1_1.L$1);
                        v1_2 = ((String) v1_1.L$0);
                        try {
                            kotlin.e.b(v0_4);
                        } catch (Object v0_5) {
                            long v8_6 = 0;
                        }
                    }
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            Object v0_12 = timber.log.Timber.a.v("脚本执行");
            String v2_8 = new StringBuilder();
            v2_8.append("AI图像识别超时：");
            v2_8.append(v1_2);
            v2_8.append("，超时时间15秒");
            String v2_9 = new Object[0];
            v0_12.r(v2_8.toString(), v2_9);
            v0_6 = "AI识别超时";
            v5_2 = v3_0;
        } catch (Object v0_3) {
            String v2_5 = timber.log.Timber.a.v("脚本执行");
            StringBuilder v5_0 = v0_3.getMessage();
            String v6_1 = new StringBuilder();
            v6_1.append("AI图像识别异常：");
            v6_1.append(v1_2);
            v6_1.append("，异常信息：");
            v6_1.append(v5_0);
            String v4_1 = new Object[0];
            v2_5.r(v6_1.toString(), v4_1);
            Object v0_10 = v0_3.getMessage();
            boolean v1_7 = new StringBuilder();
            v1_7.append("AI识别异常：");
            v1_7.append(v0_10);
            v6_2 = v1_7.toString();
        } catch (Object v0_5) {
            v8_6 = 0;
        }
        v3_0.unlock(v8_6);
        throw v0_5;
    }

    public final Object e(String p17, String p18, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p19, boolean p20, long p21, boolean p23, boolean p24, boolean p25, boolean p26, String p27, com.yunke.rpa.model.UiObject p28, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p29, kotlin.coroutines.jvm.internal.ContinuationImpl p30)
    {
        Object[] v2_0;
        String v1_1;
        if (!(p30 instanceof com.yunke.rpa.business.scripts.aiimg.ByAi$findTextAndReturnStringSuspend$2)) {
            v2_0 = this;
            v1_1 = new com.yunke.rpa.business.scripts.aiimg.ByAi$findTextAndReturnStringSuspend$2(this, p30);
        } else {
            v1_1 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextAndReturnStringSuspend$2) p30);
            Object[] v2_9 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextAndReturnStringSuspend$2) p30).label;
            if ((v2_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ByAi$findTextAndReturnStringSuspend$2) p30).label = (v2_9 - -2147483648);
                v2_0 = this;
            }
        }
        int v30_1;
        com.yunke.rpa.business.scripts.aiimg.ByAi$findTextAndReturnStringSuspend$2 v11 = v1_1;
        timber.log.Timber$b v0_1 = v11.result;
        String v1_8 = kotlin.coroutines.intrinsics.a.e();
        String v3_4 = v11.label;
        try {
            if (v3_4 == null) {
                kotlin.e.b(v0_1);
                timber.log.Timber$b v0_11;
                if (android.text.TextUtils.isEmpty(p27)) {
                    v0_11 = "";
                } else {
                    v0_11 = p27;
                }
                int v6_4;
                String v3_5 = timber.log.Timber.a;
                boolean v5_1 = v3_5.v("脚本执行");
                if (!p20) {
                    v6_4 = "desc";
                } else {
                    v6_4 = "text";
                }
                com.yunke.rpa.business.scripts.aiimg.TextMatchMode v9_0;
                Object[] v7_0 = "关闭";
                if (!p23) {
                    v9_0 = "关闭";
                } else {
                    v9_0 = "开启";
                }
                com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v10_1;
                if (!p24) {
                    v10_1 = "关闭";
                } else {
                    v10_1 = "开启";
                }
                String v15;
                if (!p25) {
                    v15 = "关闭";
                } else {
                    v15 = "开启";
                }
                if (p26) {
                    v7_0 = "开启";
                }
                com.yunke.rpa.model.UiObject v8_3 = new StringBuilder();
                v30_1 = 0;
                v8_3.append("开始查找文字并返回内容：");
                v8_3.append(p17);
                v8_3.append("，类名：");
                v8_3.append(p18);
                v8_3.append("，返回");
                v8_3.append(v6_4);
                v8_3.append("属性，传统查找：");
                v8_3.append(v9_0);
                v8_3.append("，AI图像识别：");
                v8_3.append(v10_1);
                v8_3.append("，弹窗检测：");
                v8_3.append(v15);
                v8_3.append("，弹窗优先：");
                v8_3.append(v7_0);
                v8_3.append("，文本匹配：");
                v8_3.append(p29);
                v8_3.append("，AI描述：");
                v8_3.append(v0_11);
                Object[] v7_1 = new Object[0];
                v5_1.a(v8_3.toString(), v7_1);
                if (!p23) {
                    Object[] v2_10 = new Object[0];
                    v3_5.v("脚本执行").a("跳过第一步传统元素查找，直接使用AI图像识别", v2_10);
                    return v30_1;
                } else {
                    boolean v5_2 = new Object[0];
                    v3_5.v("脚本执行").a("第一步：尝试使用 By.clazz 进行元素查找并返回内容", v5_2);
                    v11.label = 1;
                    v0_1 = v2_0.f(p17, p18, p20, p21, p28, p29, p19, v11);
                    if (v0_1 != v1_8) {
                        timber.log.Timber$b v0_5 = ((String) v0_1);
                        if (v0_5 == null) {
                            Object[] v2_2 = new Object[0];
                            timber.log.Timber.a.v("脚本执行").a("第一步失败，继续执行AI图像识别", v2_2);
                            return v30_1;
                        } else {
                            String v1_5 = timber.log.Timber.a.v("脚本执行");
                            Object[] v2_4 = new StringBuilder();
                            v2_4.append("第一步成功，找到内容：");
                            v2_4.append(v0_5);
                            String v3_2 = new Object[0];
                            v1_5.a(v2_4.toString(), v3_2);
                            return v0_5;
                        }
                    } else {
                        return v1_8;
                    }
                }
            } else {
                if (v3_4 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(v0_1);
                    v30_1 = 0;
                }
            }
        } catch (timber.log.Timber$b v0_4) {
            v30_1 = 0;
        }
        String v1_7 = timber.log.Timber.a.v("脚本执行");
        timber.log.Timber$b v0_8 = v0_4.getMessage();
        Object[] v2_7 = new StringBuilder();
        v2_7.append("查找文字并返回内容异常：");
        v2_7.append(v0_8);
        Object[] v2_8 = new Object[0];
        v1_7.r(v2_7.toString(), v2_8);
        return v30_1;
    }

    public final Object f(String p19, String p20, boolean p21, long p22, com.yunke.rpa.model.UiObject p24, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p25, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p26, kotlin.coroutines.jvm.internal.ContinuationImpl p27)
    {
        com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassAndReturnString$1 v5_1;
        timber.log.Timber$b v0_0 = this;
        if (!(p27 instanceof com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassAndReturnString$1)) {
            v5_1 = new com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassAndReturnString$1(this, p27);
        } else {
            v5_1 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassAndReturnString$1) p27);
            Object v6_2 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassAndReturnString$1) p27).label;
            if ((v6_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassAndReturnString$1) p27).label = (v6_2 - -2147483648);
            }
        }
        timber.log.Timber$b v7_3;
        Object[] v3_1;
        timber.log.Timber$b v0_2;
        long v15_0;
        String v1_13;
        timber.log.Timber$b v0_4;
        Object v4_6;
        String v1_1;
        com.yunke.rpa.util.BySelector v14_3;
        timber.log.Timber$b v0_1;
        Object v4_0 = v5_1.result;
        Object v6_1 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$b v7_4 = v5_1.label;
        try {
            if (v7_4 == null) {
                kotlin.e.b(v4_0);
                timber.log.Timber$b v7_5;
                Object v4_3 = timber.log.Timber.a.v("脚本执行");
                if (p24 == null) {
                    v7_5 = 0;
                } else {
                    v7_5 = 1;
                }
                int v8_6 = p26.getDescription();
                com.yunke.rpa.util.BySelector v14_1 = new StringBuilder();
                v14_1.append("使用 By.clazz 查找元素并返回内容：");
                v14_1.append(p19);
                v14_1.append("，父节点：");
                v14_1.append(v7_5);
                v14_1.append("，文本匹配：");
                v14_1.append(p25);
                v14_1.append("，查询区域：");
                v14_1.append(v8_6);
                int v8_7 = new Object[0];
                v4_3.a(v14_1.toString(), v8_7);
                v5_1.L$0 = this;
                v5_1.L$1 = p19;
                v5_1.L$2 = p20;
                v5_1.L$3 = p24;
                v5_1.L$4 = p25;
                v5_1.L$5 = p26;
                v7_3 = p21;
                v5_1.Z$0 = p21;
                v5_1.J$0 = p22;
                v5_1.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1500, v5_1) != v6_1) {
                    v15_0 = p19;
                    v14_3 = p20;
                    v4_6 = p25;
                    v3_1 = p24;
                    v1_13 = p22;
                    v5_1.L$0 = v15_0;
                    v5_1.L$1 = v3_1;
                    v5_1.L$2 = 0;
                    v5_1.L$3 = 0;
                    v5_1.L$4 = 0;
                    v5_1.L$5 = 0;
                    v5_1.Z$0 = v7_3;
                    v5_1.J$0 = v1_13;
                    v5_1.label = 2;
                    v0_0.getClass();
                    v4_0 = com.yunke.rpa.business.scripts.aiimg.b.a(v14_3, v15_0, v7_3, v4_6);
                    if (v4_0 != v6_1) {
                        v0_1 = v1_13;
                        Object v4_1 = ((com.yunke.rpa.util.BySelector) v4_0);
                        if (v4_1 != null) {
                            if (v3_1 == null) {
                                Object[] v2_2 = v4_1.L(1);
                                v5_1.L$0 = v15_0;
                                v5_1.L$1 = 0;
                                v5_1.Z$0 = v7_3;
                                v5_1.label = 3;
                                v4_0 = v2_2.v(v0_1, v5_1);
                                if (v4_0 != v6_1) {
                                    v0_2 = v7_3;
                                    v1_1 = v15_0;
                                    v7_3 = v0_2;
                                    v15_0 = v1_1;
                                    v0_4 = ((com.yunke.rpa.model.UiObject) v4_0);
                                } else {
                                    return v6_1;
                                }
                            } else {
                                v0_4 = v3_1.findOne(v4_1.L(1));
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return v6_1;
                    }
                } else {
                    return v6_1;
                }
            } else {
                if (v7_4 == 1) {
                    timber.log.Timber$b v0_16 = v5_1.J$0;
                    Object[] v2_16 = v5_1.Z$0;
                    Object[] v3_9 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v5_1.L$4);
                    timber.log.Timber$b v7_11 = ((com.yunke.rpa.model.UiObject) v5_1.L$3);
                    v14_3 = ((String) v5_1.L$2);
                    v15_0 = ((String) v5_1.L$1);
                    int v8_9 = ((com.yunke.rpa.business.scripts.aiimg.b) v5_1.L$0);
                    kotlin.e.b(v4_0);
                    v4_6 = v3_9;
                    v3_1 = v7_11;
                    v7_3 = v2_16;
                    v1_13 = v0_16;
                    v0_0 = v8_9;
                } else {
                    if (v7_4 == 2) {
                        v0_1 = v5_1.J$0;
                        Object[] v2_0 = v5_1.Z$0;
                        v3_1 = ((com.yunke.rpa.model.UiObject) v5_1.L$1);
                        timber.log.Timber$b v7_2 = ((String) v5_1.L$0);
                        kotlin.e.b(v4_0);
                        v15_0 = v7_2;
                        v7_3 = v2_0;
                    } else {
                        if (v7_4 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_2 = v5_1.Z$0;
                            v1_1 = ((String) v5_1.L$0);
                            kotlin.e.b(v4_0);
                        }
                    }
                }
            }
        } catch (timber.log.Timber$b v0_13) {
            String v1_12 = timber.log.Timber.a.v("脚本执行");
            timber.log.Timber$b v0_14 = v0_13.getMessage();
            Object[] v2_14 = new StringBuilder();
            v2_14.append("By.clazz 查找并返回内容异常：");
            v2_14.append(v0_14);
            Object[] v2_15 = new Object[0];
            v1_12.r(v2_14.toString(), v2_15);
            return 0;
        }
        if (v0_4 == null) {
            timber.log.Timber$b v0_8 = timber.log.Timber.a.v("脚本执行");
            String v1_5 = new StringBuilder();
            v1_5.append("By.clazz 未找到元素：");
            v1_5.append(v15_0);
            Object[] v2_7 = new Object[0];
            v0_8.a(v1_5.toString(), v2_7);
            return 0;
        } else {
            timber.log.Timber$b v0_9;
            if (v7_3 == null) {
                v0_9 = v0_4.desc();
            } else {
                timber.log.Timber$b v0_10 = v0_4.getText();
                if (v0_10 == null) {
                    v0_9 = 0;
                } else {
                    v0_9 = v0_10.toString();
                }
            }
            if (android.text.TextUtils.isEmpty(v0_9)) {
                Object[] v2_8 = new Object[0];
                timber.log.Timber.a.v("脚本执行").a("By.clazz 找到元素但内容为空", v2_8);
                return 0;
            } else {
                String v1_10 = timber.log.Timber.a.v("脚本执行");
                Object[] v2_10 = new StringBuilder();
                v2_10.append("By.clazz 找到元素并获取到内容：");
                v2_10.append(v0_9);
                Object[] v3_4 = new Object[0];
                v1_10.a(v2_10.toString(), v3_4);
                return v0_9;
            }
        }
    }

    public final Object g(String p18, String p19, boolean p20, long p21, boolean p23, com.yunke.rpa.model.UiObject p24, boolean p25, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p26, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p27, kotlin.coroutines.jvm.internal.ContinuationImpl p28)
    {
        int v6_1;
        if (!(p28 instanceof com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClass$1)) {
            v6_1 = new com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClass$1(this, p28);
        } else {
            v6_1 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClass$1) p28);
            Object[] v7_0 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClass$1) p28).label;
            if ((v7_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClass$1) p28).label = (v7_0 - -2147483648);
            }
        }
        long v8_1;
        String v15_1;
        String v1_1;
        String v5_0;
        Object[] v2_3;
        StringBuilder v10_1;
        long v8_11;
        String v11_1;
        String v4_0;
        Object[] v2_0;
        timber.log.Timber$b v0_1;
        Object[] v2_1;
        String v4_7;
        String v5_1 = v6_1.result;
        Object[] v7_3 = kotlin.coroutines.intrinsics.a.e();
        long v8_3 = v6_1.label;
        try {
            if (v8_3 == 0) {
                kotlin.e.b(v5_1);
                long v8_4;
                String v5_16 = timber.log.Timber.a.v("脚本执行");
                if (p24 == null) {
                    v8_4 = 0;
                } else {
                    v8_4 = 1;
                }
                int v9_6 = p27.getDescription();
                StringBuilder v10_4 = new StringBuilder();
                v10_4.append("第一步：使用 By.clazz 查找元素：");
                v10_4.append(p18);
                v10_4.append("，父节点：");
                v10_4.append(v8_4);
                v10_4.append("，点击父控件：");
                v10_4.append(p25);
                v10_4.append("，文本匹配：");
                v10_4.append(p26);
                v10_4.append("，查询区域：");
                v10_4.append(v9_6);
                int v9_7 = new Object[0];
                v5_16.a(v10_4.toString(), v9_7);
                v6_1.L$0 = this;
                v6_1.L$1 = p18;
                v5_0 = p19;
                v6_1.L$2 = p19;
                v6_1.L$3 = p24;
                v6_1.L$4 = p26;
                v6_1.L$5 = p27;
                v6_1.Z$0 = p20;
                v6_1.J$0 = p21;
                v6_1.Z$1 = p23;
                v6_1.Z$2 = p25;
                v6_1.label = 1;
                if (kotlinx.coroutines.DelayKt.b(1500, v6_1) != v7_3) {
                    v8_11 = p26;
                    v4_7 = p20;
                    v15_1 = p24;
                    v11_1 = this;
                    v0_1 = p25;
                    v2_0 = p21;
                    v10_1 = p18;
                    v1_1 = p23;
                    v6_1.L$0 = v10_1;
                    v6_1.L$1 = v15_1;
                    v6_1.L$2 = 0;
                    v6_1.L$3 = 0;
                    v6_1.L$4 = 0;
                    v6_1.L$5 = 0;
                    v6_1.J$0 = v2_0;
                    v6_1.Z$0 = v1_1;
                    v6_1.Z$1 = v0_1;
                    v6_1.label = 2;
                    v11_1.getClass();
                    v5_1 = com.yunke.rpa.business.scripts.aiimg.b.a(v5_0, v10_1, v4_7, v8_11);
                    if (v5_1 != v7_3) {
                        v8_1 = v10_1;
                        v4_0 = v15_1;
                        String v5_2 = ((com.yunke.rpa.util.BySelector) v5_1);
                        if (v5_2 != null) {
                            if (v4_0 == null) {
                                String v4_2 = v5_2.L(1);
                                v6_1.L$0 = v8_1;
                                v6_1.L$1 = 0;
                                v6_1.Z$0 = v1_1;
                                v6_1.Z$1 = v0_1;
                                v6_1.label = 3;
                                v5_1 = v4_2.v(v2_0, v6_1);
                                if (v5_1 != v7_3) {
                                    v2_1 = v8_1;
                                    v8_1 = v2_1;
                                    v2_3 = ((com.yunke.rpa.model.UiObject) v5_1);
                                } else {
                                    return v7_3;
                                }
                            } else {
                                v2_3 = v4_0.findOne(v5_2.L(1));
                            }
                        } else {
                            return "没有找到节点";
                        }
                    } else {
                        return v7_3;
                    }
                } else {
                    return v7_3;
                }
            } else {
                if (v8_3 == 1) {
                    v0_1 = v6_1.Z$2;
                    v1_1 = v6_1.Z$1;
                    v2_0 = v6_1.J$0;
                    v4_7 = v6_1.Z$0;
                    v8_11 = ((com.yunke.rpa.business.scripts.aiimg.TextMatchMode) v6_1.L$4);
                    v15_1 = ((com.yunke.rpa.model.UiObject) v6_1.L$3);
                    int v9_0 = ((String) v6_1.L$2);
                    v10_1 = ((String) v6_1.L$1);
                    v11_1 = ((com.yunke.rpa.business.scripts.aiimg.b) v6_1.L$0);
                    kotlin.e.b(v5_1);
                    v5_0 = v9_0;
                } else {
                    if (v8_3 == 2) {
                        v0_1 = v6_1.Z$1;
                        v1_1 = v6_1.Z$0;
                        v2_0 = v6_1.J$0;
                        v4_0 = ((com.yunke.rpa.model.UiObject) v6_1.L$1);
                        v8_1 = ((String) v6_1.L$0);
                        kotlin.e.b(v5_1);
                    } else {
                        if (v8_3 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_1 = v6_1.Z$1;
                            v1_1 = v6_1.Z$0;
                            v2_1 = ((String) v6_1.L$0);
                            kotlin.e.b(v5_1);
                        }
                    }
                }
            }
        } catch (timber.log.Timber$b v0_21) {
            String v1_25 = timber.log.Timber.a.v("脚本执行");
            Object[] v2_26 = v0_21.getMessage();
            timber.log.Timber$a v3_5 = new StringBuilder();
            v3_5.append("By.clazz 查找异常：");
            v3_5.append(v2_26);
            timber.log.Timber$a v3_6 = new Object[0];
            v1_25.r(v3_5.toString(), v3_6);
            timber.log.Timber$b v0_22 = v0_21.getMessage();
            String v1_27 = new StringBuilder();
            v1_27.append("By.clazz查找异常：");
            v1_27.append(v0_22);
            return v1_27.toString();
        }
        if (v2_3 == null) {
            timber.log.Timber$b v0_6 = timber.log.Timber.a.v("脚本执行");
            String v1_4 = new StringBuilder();
            v1_4.append("By.clazz 未找到元素：");
            v1_4.append(v8_1);
            Object[] v2_6 = new Object[0];
            v0_6.a(v1_4.toString(), v2_6);
            return "By.clazz未找到元素";
        } else {
            timber.log.Timber$a v3_2 = timber.log.Timber.a;
            String v4_3 = v3_2.v("脚本执行");
            String v5_5 = new StringBuilder();
            v5_5.append("通过 By.clazz 找到元素：");
            v5_5.append(v8_1);
            Object[] v7_2 = new Object[0];
            v4_3.a(v5_5.toString(), v7_2);
            if (v1_1 != null) {
                if (v0_1 == null) {
                    if ((!v2_3.isClickable()) || (!v2_3.isEnabled())) {
                        v2_3.clicks();
                        timber.log.Timber$b v0_10 = v3_2.v("脚本执行");
                        String v1_7 = new StringBuilder();
                        v1_7.append("By.clazz 模拟点击成功：");
                        v1_7.append(v8_1);
                        Object[] v2_9 = new Object[0];
                        v0_10.a(v1_7.toString(), v2_9);
                        return "";
                    } else {
                        if (!v2_3.click()) {
                            timber.log.Timber$b v0_12 = v3_2.v("脚本执行");
                            String v1_10 = new StringBuilder();
                            v1_10.append("By.clazz 点击失败：");
                            v1_10.append(v8_1);
                            Object[] v2_11 = new Object[0];
                            v0_12.a(v1_10.toString(), v2_11);
                            return "By.clazz点击失败";
                        } else {
                            timber.log.Timber$b v0_14 = v3_2.v("脚本执行");
                            String v1_13 = new StringBuilder();
                            v1_13.append("By.clazz 点击成功：");
                            v1_13.append(v8_1);
                            Object[] v2_13 = new Object[0];
                            v0_14.a(v1_13.toString(), v2_13);
                            return "";
                        }
                    }
                } else {
                    timber.log.Timber$b v0_15 = v2_3.parent();
                    if ((v0_15 == null) || ((!v0_15.isClickable()) || (!v0_15.isEnabled()))) {
                        timber.log.Timber$b v0_16 = v3_2.v("脚本执行");
                        String v5_10 = new StringBuilder();
                        v5_10.append("By.clazz 父控件不可点击，尝试点击目标元素：");
                        v5_10.append(v8_1);
                        Object[] v7_4 = new Object[0];
                        v0_16.a(v5_10.toString(), v7_4);
                        v2_3.clicks();
                        timber.log.Timber$b v0_17 = v3_2.v("脚本执行");
                        Object[] v2_15 = new StringBuilder();
                        v2_15.append("By.clazz 模拟点击目标元素成功：");
                        v2_15.append(v8_1);
                        Object[] v2_16 = new Object[0];
                        v0_17.a(v2_15.toString(), v2_16);
                        return "";
                    } else {
                        if (!v0_15.click()) {
                            Object[] v2_18 = v3_2.v("脚本执行");
                            String v5_14 = new StringBuilder();
                            v5_14.append("By.clazz 点击父控件失败，尝试点击目标元素：");
                            v5_14.append(v8_1);
                            Object[] v7_5 = new Object[0];
                            v2_18.a(v5_14.toString(), v7_5);
                            v0_15.clicks();
                            timber.log.Timber$b v0_18 = v3_2.v("脚本执行");
                            Object[] v2_20 = new StringBuilder();
                            v2_20.append("By.clazz 模拟点击目标元素成功：");
                            v2_20.append(v8_1);
                            Object[] v2_21 = new Object[0];
                            v0_18.a(v2_20.toString(), v2_21);
                            return "";
                        } else {
                            timber.log.Timber$b v0_19 = v3_2.v("脚本执行");
                            String v1_19 = new StringBuilder();
                            v1_19.append("By.clazz 点击父控件成功：");
                            v1_19.append(v8_1);
                            Object[] v2_23 = new Object[0];
                            v0_19.a(v1_19.toString(), v2_23);
                            return "";
                        }
                    }
                }
            } else {
                timber.log.Timber$b v0_20 = v3_2.v("脚本执行");
                String v1_22 = new StringBuilder();
                v1_22.append("By.clazz 找到元素且无需点击：");
                v1_22.append(v8_1);
                Object[] v2_25 = new Object[0];
                v0_20.a(v1_22.toString(), v2_25);
                return "";
            }
        }
    }

    public final Object h(kotlin.coroutines.c p7)
    {
        Object[] v0_1 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByAiImageAndReturnString$1) p7);
        String v1_2 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByAiImageAndReturnString$1) p7).label;
        if ((v1_2 & -2147483648) == 0) {
            v0_1 = new com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByAiImageAndReturnString$1(this, p7);
        } else {
            ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByAiImageAndReturnString$1) p7).label = (v1_2 - -2147483648);
        }
        timber.log.Timber$b v6_1 = v0_1.result;
        kotlin.coroutines.intrinsics.a.e();
        String v7_4 = v0_1.label;
        if (v7_4 == null) {
            kotlin.e.b(v6_1);
            timber.log.Timber.a.v("脚本执行");
            throw 0;
        } else {
            if (v7_4 != 1) {
                timber.log.Timber$b v6_8 = new IllegalStateException;
                v6_8("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_8;
            } else {
                String v7_7 = ((String) v0_1.L$0);
                try {
                    kotlin.e.b(v6_1);
                    timber.log.Timber$b v6_9 = ((java.util.List) v6_1);
                } catch (kotlinx.coroutines.TimeoutCancellationException) {
                    timber.log.Timber$b v6_14 = timber.log.Timber.a.v("脚本执行");
                    Object[] v0_11 = new StringBuilder();
                    v0_11.append("AI图像识别超时：");
                    v0_11.append(v7_7);
                    v0_11.append("，超时时间15秒");
                    Object[] v0_13 = new Object[0];
                    v6_14.r(v0_11.toString(), v0_13);
                    return 0;
                }
                if (v6_9 != null) {
                    if (!v6_9.isEmpty()) {
                        String v7_12;
                        timber.log.Timber$b v6_16 = ((com.yunke.rpa.business.scripts.aiimg.model.TextNetItemModel) v6_9.get(0));
                        if (v6_16 == null) {
                            v7_12 = 0;
                        } else {
                            v7_12 = v6_16.getContent();
                        }
                        if (v7_12 == null) {
                            Object[] v0_15 = new Object[0];
                            timber.log.Timber.a.v("脚本执行").a("AI图像识别结果内容为空", v0_15);
                            return 0;
                        } else {
                            String v7_15 = timber.log.Timber.a.v("脚本执行");
                            Object[] v0_16 = v6_16.getContent();
                            Object[] v4_6 = new StringBuilder();
                            v4_6.append("AI图像识别找到内容：");
                            v4_6.append(v0_16);
                            Object[] v4_7 = new Object[0];
                            v7_15.a(v4_6.toString(), v4_7);
                            return v6_16.getContent();
                        }
                    } else {
                    }
                }
                timber.log.Timber$b v6_3 = timber.log.Timber.a.v("脚本执行");
                Object[] v0_3 = new StringBuilder();
                v0_3.append("AI图像识别未找到文字：");
                v0_3.append(v7_7);
                Object[] v0_4 = new Object[0];
                v6_3.a(v0_3.toString(), v0_4);
                return 0;
            }
        }
    }

    public final Object j(String p18, String p19, boolean p20, long p21, boolean p23, com.yunke.rpa.model.UiObject p24, boolean p25, com.yunke.rpa.business.scripts.aiimg.TextMatchMode p26, com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion p27, kotlin.coroutines.jvm.internal.ContinuationImpl p28)
    {
        String v5_1;
        if (!(p28 instanceof com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassForVerify$1)) {
            v5_1 = new com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassForVerify$1(this, p28);
        } else {
            v5_1 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassForVerify$1) p28);
            Object[] v6_7 = ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassForVerify$1) p28).label;
            if ((v6_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.aiimg.ByAi$tryFindByClassForVerify$1) p28).label = (v6_7 - -2147483648);
            }
        }
        Object[] v2_12;
        String v1_34;
        String v1_2;
        int v7_8;
        timber.log.Timber$b v4_1;
        String v1_4;
        Object[] v2_1;
        timber.log.Timber$b v0_4;
        String v12_0;
        timber.log.Timber$b v4_0 = v5_1.result;
        Object[] v6_2 = kotlin.coroutines.intrinsics.a.e();
        int v7_1 = v5_1.label;
        try {
            if (v7_1 == 0) {
                kotlin.e.b(v4_0);
                int v7_2;
                timber.log.Timber$b v4_8 = timber.log.Timber.a.v("脚本执行");
                if (p24 == null) {
                    v7_2 = 0;
                } else {
                    v7_2 = 1;
                }
                String v12_1 = p27.getDescription();
                StringBuilder v13_1 = new StringBuilder();
                v13_1.append("验证步骤：使用 By.clazz 查找元素：");
                v13_1.append(p18);
                v13_1.append("，父节点：");
                v13_1.append(v7_2);
                v13_1.append("，点击父控件：");
                v13_1.append(p25);
                v13_1.append("，文本匹配：");
                v13_1.append(p26);
                v13_1.append("，查询区域：");
                v13_1.append(v12_1);
                String v12_2 = new Object[0];
                v4_8.a(v13_1.toString(), v12_2);
                v5_1.L$0 = p18;
                v5_1.L$1 = p24;
                v5_1.J$0 = p21;
                v4_1 = p23;
                v5_1.Z$0 = p23;
                v5_1.Z$1 = p25;
                v5_1.label = 1;
                Object[] v3_17 = com.yunke.rpa.business.scripts.aiimg.b.a(p19, p18, p20, p26);
                if (v3_17 != v6_2) {
                    v7_8 = p24;
                    v1_34 = v3_17;
                    v12_0 = p18;
                    v0_4 = p25;
                    v2_12 = p21;
                    String v1_36 = ((com.yunke.rpa.util.BySelector) v1_34);
                    if (v1_36 != null) {
                        if (v7_8 == 0) {
                            String v1_37 = v1_36.L(1);
                            v5_1.L$0 = v12_0;
                            v5_1.L$1 = 0;
                            v5_1.Z$0 = v4_1;
                            v5_1.Z$1 = v0_4;
                            v5_1.label = 2;
                            String v1_1 = v1_37.v(v2_12, v5_1);
                            if (v1_1 != v6_2) {
                                v4_0 = v1_1;
                                v1_2 = v4_1;
                                v2_1 = v12_0;
                                v4_1 = v1_2;
                                v12_0 = v2_1;
                                v1_4 = ((com.yunke.rpa.model.UiObject) v4_0);
                            } else {
                                return v6_2;
                            }
                        } else {
                            v1_4 = v7_8.findOne(v1_36.L(1));
                        }
                    } else {
                        return "没有找到节点";
                    }
                } else {
                    return v6_2;
                }
            } else {
                if (v7_1 == 1) {
                    v0_4 = v5_1.Z$1;
                    String v1_35 = v5_1.Z$0;
                    v2_12 = v5_1.J$0;
                    v7_8 = ((com.yunke.rpa.model.UiObject) v5_1.L$1);
                    v12_0 = ((String) v5_1.L$0);
                    kotlin.e.b(v4_0);
                    v4_1 = v1_35;
                    v1_34 = v4_0;
                } else {
                    if (v7_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_4 = v5_1.Z$1;
                        v1_2 = v5_1.Z$0;
                        v2_1 = ((String) v5_1.L$0);
                        kotlin.e.b(v4_0);
                    }
                }
            }
        } catch (timber.log.Timber$b v0_28) {
            String v1_31 = timber.log.Timber.a.v("脚本执行");
            Object[] v2_9 = v0_28.getMessage();
            Object[] v3_14 = new StringBuilder();
            v3_14.append("验证异常：By.clazz 查找异常：");
            v3_14.append(v2_9);
            Object[] v3_15 = new Object[0];
            v1_31.r(v3_14.toString(), v3_15);
            timber.log.Timber$b v0_29 = v0_28.getMessage();
            String v1_33 = new StringBuilder();
            v1_33.append("验证异常：By.clazz查找异常：");
            v1_33.append(v0_29);
            return v1_33.toString();
        }
        if (v1_4 == null) {
            timber.log.Timber$b v0_6 = timber.log.Timber.a.v("脚本执行");
            String v1_7 = new StringBuilder();
            v1_7.append("验证失败：By.clazz 未找到元素：");
            v1_7.append(v12_0);
            Object[] v2_4 = new Object[0];
            v0_6.a(v1_7.toString(), v2_4);
            return "验证失败：By.clazz未找到元素";
        } else {
            if (v4_1 != null) {
                if (v0_4 == null) {
                    if ((!v1_4.isClickable()) || (!v1_4.isEnabled())) {
                        v1_4.clicks();
                        timber.log.Timber$b v0_11 = timber.log.Timber.a.v("脚本执行");
                        String v1_10 = new StringBuilder();
                        v1_10.append("By.clazz 模拟点击成功：");
                        v1_10.append(v12_0);
                        Object[] v3_3 = new Object[0];
                        v0_11.a(v1_10.toString(), v3_3);
                        return "";
                    } else {
                        if (!v1_4.click()) {
                            timber.log.Timber$b v0_14 = timber.log.Timber.a.v("脚本执行");
                            String v1_13 = new StringBuilder();
                            v1_13.append("By.clazz 点击失败1：");
                            v1_13.append(v12_0);
                            Object[] v2_7 = new Object[0];
                            v0_14.a(v1_13.toString(), v2_7);
                            return "By.clazz点击失败";
                        } else {
                            timber.log.Timber$b v0_17 = timber.log.Timber.a.v("脚本执行");
                            String v1_16 = new StringBuilder();
                            v1_16.append("By.clazz 点击成功1：");
                            v1_16.append(v12_0);
                            Object[] v3_5 = new Object[0];
                            v0_17.a(v1_16.toString(), v3_5);
                            return "";
                        }
                    }
                } else {
                    timber.log.Timber$b v0_18 = v1_4.parent();
                    if ((v0_18 == null) || ((!v0_18.isClickable()) || (!v0_18.isEnabled()))) {
                        timber.log.Timber$b v0_19 = timber.log.Timber.a;
                        timber.log.Timber$b v4_4 = v0_19.v("脚本执行");
                        String v5_3 = new StringBuilder();
                        v5_3.append("验证步骤：By.clazz 父控件不可点击，尝试点击目标元素：");
                        v5_3.append(v12_0);
                        Object[] v6_4 = new Object[0];
                        v4_4.a(v5_3.toString(), v6_4);
                        v1_4.clicks();
                        timber.log.Timber$b v0_20 = v0_19.v("脚本执行");
                        String v1_19 = new StringBuilder();
                        v1_19.append("验证步骤：By.clazz 模拟点击目标元素成功：");
                        v1_19.append(v12_0);
                        Object[] v3_7 = new Object[0];
                        v0_20.a(v1_19.toString(), v3_7);
                        return "";
                    } else {
                        if (!v0_18.click()) {
                            timber.log.Timber$b v0_22 = timber.log.Timber.a;
                            timber.log.Timber$b v4_5 = v0_22.v("脚本执行");
                            String v5_6 = new StringBuilder();
                            v5_6.append("验证步骤：By.clazz 点击父控件失败，尝试点击目标元素：");
                            v5_6.append(v12_0);
                            Object[] v6_6 = new Object[0];
                            v4_5.a(v5_6.toString(), v6_6);
                            v1_4.clicks();
                            timber.log.Timber$b v0_23 = v0_22.v("脚本执行");
                            String v1_22 = new StringBuilder();
                            v1_22.append("验证步骤：By.clazz 模拟点击目标元素成功：");
                            v1_22.append(v12_0);
                            Object[] v3_8 = new Object[0];
                            v0_23.a(v1_22.toString(), v3_8);
                            return "";
                        } else {
                            timber.log.Timber$b v0_25 = timber.log.Timber.a.v("脚本执行");
                            String v1_25 = new StringBuilder();
                            v1_25.append("验证步骤：By.clazz 点击父控件成功：");
                            v1_25.append(v12_0);
                            Object[] v3_10 = new Object[0];
                            v0_25.a(v1_25.toString(), v3_10);
                            return "";
                        }
                    }
                }
            } else {
                timber.log.Timber$b v0_27 = timber.log.Timber.a.v("脚本执行");
                String v1_28 = new StringBuilder();
                v1_28.append("验证步骤：By.clazz 找到元素且无需点击：");
                v1_28.append(v12_0);
                Object[] v3_12 = new Object[0];
                v0_27.a(v1_28.toString(), v3_12);
                return "";
            }
        }
    }
}
