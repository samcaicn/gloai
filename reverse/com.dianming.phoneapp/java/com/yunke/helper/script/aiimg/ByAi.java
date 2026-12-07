package com.yunke.helper.script.aiimg;
public final class ByAi {
    public static final int $stable = 0;
    public static final com.yunke.helper.script.aiimg.ByAi INSTANCE = None;
    private static final String KEY_AI_CLICK_POINT_LIST = "key_ai_click_point_list";
    private static final kotlinx.coroutines.sync.Mutex aiRecognitionMutex;
    private static final boolean isOpenAi;

    static ByAi()
    {
        com.yunke.helper.script.aiimg.ByAi.INSTANCE = new com.yunke.helper.script.aiimg.ByAi();
        com.yunke.helper.script.aiimg.ByAi.aiRecognitionMutex = kotlinx.coroutines.sync.MutexKt.Mutex$default(0, 1, 0);
        com.yunke.helper.script.aiimg.ByAi.isOpenAi = 1;
        com.yunke.helper.script.aiimg.ByAi.$stable = 8;
        return;
    }

    private ByAi()
    {
        return;
    }

    public static final synthetic Object access$applyTextMatch(com.yunke.helper.script.aiimg.ByAi p0, com.yunke.rpa.uni.BySelector p1, String p2, boolean p3, com.yunke.rpa.ai.TextMatchMode p4, kotlin.coroutines.Continuation p5)
    {
        return p0.applyTextMatch(p1, p2, p3, p4, p5);
    }

    public static final synthetic Object access$buildSelector(com.yunke.helper.script.aiimg.ByAi p0, String p1, String p2, boolean p3, com.yunke.rpa.ai.TextMatchMode p4, com.yunke.repository.model.ScreenQueryRegion p5, com.yunke.rpa.uni.UiObject p6, kotlin.coroutines.Continuation p7)
    {
        return p0.buildSelector(p1, p2, p3, p4, p5, p6, p7);
    }

    public static final synthetic Object access$findTextAndReturnStringSuspend(com.yunke.helper.script.aiimg.ByAi p0, android.content.Context p1, String p2, String p3, com.yunke.repository.model.ScreenQueryRegion p4, boolean p5, long p6, boolean p8, boolean p9, boolean p10, boolean p11, String p12, com.yunke.rpa.uni.UiObject p13, com.yunke.rpa.ai.TextMatchMode p14, kotlin.coroutines.Continuation p15)
    {
        return p0.findTextAndReturnStringSuspend(p1, p2, p3, p4, p5, p6, p8, p9, p10, p11, p12, p13, p14, p15);
    }

    public static final synthetic Object access$findTextBaseSuspend(com.yunke.helper.script.aiimg.ByAi p0, android.content.Context p1, String p2, String p3, com.yunke.repository.model.ScreenQueryRegion p4, boolean p5, long p6, boolean p8, boolean p9, boolean p10, boolean p11, boolean p12, boolean p13, String p14, com.yunke.rpa.uni.UiObject p15, boolean p16, com.yunke.rpa.ai.TextMatchMode p17, boolean p18, boolean p19, com.yunke.helper.ui.UiTestActivity$ClickStrategy p20, boolean p21, String p22, boolean p23, kotlin.coroutines.Continuation p24)
    {
        return p0.findTextBaseSuspend(p1, p2, p3, p4, p5, p6, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public static final synthetic Object access$getAiImgBase(com.yunke.helper.script.aiimg.ByAi p0, String p1, android.content.Context p2, com.yunke.repository.model.ScreenQueryRegion p3, boolean p4, boolean p5, boolean p6, String p7, com.yunke.rpa.ai.TextMatchMode p8, com.yunke.helper.ui.UiTestActivity$ClickStrategy p9, String p10, boolean p11, boolean p12, kotlin.coroutines.Continuation p13)
    {
        return p0.getAiImgBase(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public static final synthetic Object access$tryFindByAiImage(com.yunke.helper.script.aiimg.ByAi p0, String p1, android.content.Context p2, com.yunke.repository.model.ScreenQueryRegion p3, boolean p4, boolean p5, boolean p6, String p7, com.yunke.rpa.ai.TextMatchMode p8, com.yunke.helper.ui.UiTestActivity$ClickStrategy p9, String p10, boolean p11, boolean p12, kotlin.coroutines.Continuation p13)
    {
        return p0.tryFindByAiImage(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public static final synthetic Object access$tryFindByAiImageAndReturnString(com.yunke.helper.script.aiimg.ByAi p0, String p1, android.content.Context p2, com.yunke.repository.model.ScreenQueryRegion p3, boolean p4, boolean p5, String p6, com.yunke.rpa.ai.TextMatchMode p7, kotlin.coroutines.Continuation p8)
    {
        return p0.tryFindByAiImageAndReturnString(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public static final synthetic Object access$tryFindByClass(com.yunke.helper.script.aiimg.ByAi p0, String p1, String p2, boolean p3, long p4, boolean p6, com.yunke.rpa.uni.UiObject p7, boolean p8, com.yunke.rpa.ai.TextMatchMode p9, com.yunke.repository.model.ScreenQueryRegion p10, boolean p11, boolean p12, kotlin.coroutines.Continuation p13)
    {
        return p0.tryFindByClass(p1, p2, p3, p4, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public static final synthetic Object access$tryFindByClassAndReturnString(com.yunke.helper.script.aiimg.ByAi p0, String p1, String p2, boolean p3, long p4, com.yunke.rpa.uni.UiObject p6, com.yunke.rpa.ai.TextMatchMode p7, com.yunke.repository.model.ScreenQueryRegion p8, kotlin.coroutines.Continuation p9)
    {
        return p0.tryFindByClassAndReturnString(p1, p2, p3, p4, p6, p7, p8, p9);
    }

    public static final synthetic Object access$tryFindByClassForVerify(com.yunke.helper.script.aiimg.ByAi p0, String p1, String p2, boolean p3, long p4, boolean p6, com.yunke.rpa.uni.UiObject p7, boolean p8, com.yunke.rpa.ai.TextMatchMode p9, com.yunke.repository.model.ScreenQueryRegion p10, boolean p11, boolean p12, kotlin.coroutines.Continuation p13)
    {
        return p0.tryFindByClassForVerify(p1, p2, p3, p4, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    private final Object applyTextMatch(com.yunke.rpa.uni.BySelector p5, String p6, boolean p7, com.yunke.rpa.ai.TextMatchMode p8, kotlin.coroutines.Continuation p9)
    {
        if (p7 == 0) {
            int v7_4 = com.yunke.helper.script.aiimg.ByAi$WhenMappings.$EnumSwitchMapping$2[p8.ordinal()];
            if (v7_4 == 1) {
                return p5.v(p6);
            } else {
                if (v7_4 == 2) {
                    return p5.w(p6);
                } else {
                    if (v7_4 == 3) {
                        return p5.z(p6);
                    } else {
                        if (v7_4 == 4) {
                            return p5.x(p6);
                        } else {
                            if (v7_4 != 5) {
                                throw new kotlin.NoWhenBranchMatchedException();
                            } else {
                                return p5.y(p6);
                            }
                        }
                    }
                }
            }
        } else {
            int v7_2 = com.yunke.helper.script.aiimg.ByAi$WhenMappings.$EnumSwitchMapping$2[p8.ordinal()];
            if (v7_2 == 1) {
                return p5.n0(p6);
            } else {
                if (v7_2 == 2) {
                    return p5.o0(p6);
                } else {
                    if (v7_2 == 3) {
                        return p5.r0(p6);
                    } else {
                        if (v7_2 == 4) {
                            return p5.p0(p6);
                        } else {
                            if (v7_2 != 5) {
                                throw new kotlin.NoWhenBranchMatchedException();
                            } else {
                                return p5.q0(p6);
                            }
                        }
                    }
                }
            }
        }
    }

    private final String buildAiClickPointKey(String p1, String p2, boolean p3, boolean p4, com.yunke.helper.ui.UiTestActivity$ClickStrategy p5)
    {
        String v3_1;
        if (p3 == null) {
            if (p4 == null) {
                v3_1 = "other";
            } else {
                v3_1 = "qw";
            }
        } else {
            v3_1 = "wx";
        }
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append(v3_1);
        v4_2.append("_");
        v4_2.append(p2);
        v4_2.append("_");
        v4_2.append(p1);
        v4_2.append("_");
        v4_2.append(p5);
        return v4_2.toString();
    }

    private final Object buildSelector(String p7, String p8, boolean p9, com.yunke.rpa.ai.TextMatchMode p10, com.yunke.repository.model.ScreenQueryRegion p11, com.yunke.rpa.uni.UiObject p12, kotlin.coroutines.Continuation p13)
    {
        return this.applyTextMatch(com.yunke.rpa.api.By.a.q(p7), p8, p9, p10, p13);
    }

    static synthetic Object buildSelector$default(com.yunke.helper.script.aiimg.ByAi p8, String p9, String p10, boolean p11, com.yunke.rpa.ai.TextMatchMode p12, com.yunke.repository.model.ScreenQueryRegion p13, com.yunke.rpa.uni.UiObject p14, kotlin.coroutines.Continuation p15, int p16, Object p17)
    {
        if ((p16 & 16) != 0) {
            p13 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        if ((p16 & 32) != 0) {
            p14 = 0;
        }
        return p8.buildSelector(p9, p10, p11, p12, p13, p14, p15);
    }

    private final boolean checkInterrupt()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        String v0_1 = v0_0.n();
        String v2_2 = new StringBuilder();
        v2_2.append("isCheck===");
        v2_2.append(v1);
        com.yunke.util.j.a(v0_1, v2_2.toString());
        return v1;
    }

    public static synthetic boolean clickEntryAbovePager$default(com.yunke.helper.script.aiimg.ByAi p0, String p1, float p2, int p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        return p0.clickEntryAbovePager(p1, p2, p3, p4);
    }

    public static synthetic boolean clickSavedAiPoint$default(com.yunke.helper.script.aiimg.ByAi p6, String p7, String p8, boolean p9, boolean p10, com.yunke.helper.ui.UiTestActivity$ClickStrategy p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = "";
        }
        if ((p12 & 4) != 0) {
            p9 = 1;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.b;
        }
        return p6.clickSavedAiPoint(p7, p8, p9, p10, p11);
    }

    public static synthetic String findTextAndReturnString$default(com.yunke.helper.script.aiimg.ByAi p12, String p13, String p14, com.yunke.repository.model.ScreenQueryRegion p15, boolean p16, long p17, boolean p19, boolean p20, boolean p21, boolean p22, String p23, com.yunke.rpa.uni.UiObject p24, com.yunke.rpa.ai.TextMatchMode p25, int p26, Object p27)
    {
        String v1_1;
        if ((p26 & 2) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = "android.widget.TextView";
        }
        com.yunke.repository.model.ScreenQueryRegion v2_1;
        if ((p26 & 4) == 0) {
            v2_1 = p15;
        } else {
            v2_1 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v3_0;
        boolean v4 = 1;
        if ((p26 & 8) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = 1;
        }
        long v5_1;
        if ((p26 & 16) == 0) {
            v5_1 = p17;
        } else {
            v5_1 = 1000;
        }
        boolean v7_1;
        if ((p26 & 32) == 0) {
            v7_1 = p19;
        } else {
            v7_1 = 1;
        }
        boolean v8_1;
        if ((p26 & 64) == 0) {
            v8_1 = p20;
        } else {
            v8_1 = 1;
        }
        boolean v9_1;
        if ((p26 & 128) == 0) {
            v9_1 = p21;
        } else {
            v9_1 = 1;
        }
        if ((p26 & 256) == 0) {
            v4 = p22;
        }
        String v10_2;
        if ((p26 & 512) == 0) {
            v10_2 = p23;
        } else {
            v10_2 = "";
        }
        com.yunke.rpa.uni.UiObject v11_1;
        if ((p26 & 1024) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = 0;
        }
        if ((p26 & 2048) == 0) {
            p27 = p25;
        } else {
            p27 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        return p12.findTextAndReturnString(p13, v1_1, v2_1, v3_0, v5_1, v7_1, v8_1, v9_1, v4, v10_2, v11_1, p27);
    }

    private final Object findTextAndReturnStringSuspend(android.content.Context p17, String p18, String p19, com.yunke.repository.model.ScreenQueryRegion p20, boolean p21, long p22, boolean p24, boolean p25, boolean p26, boolean p27, String p28, com.yunke.rpa.uni.UiObject p29, com.yunke.rpa.ai.TextMatchMode p30, kotlin.coroutines.Continuation p31)
    {
        String v2_0;
        String v1_2;
        if (!(p31 instanceof com.yunke.helper.script.aiimg.ByAi$findTextAndReturnStringSuspend$2)) {
            v2_0 = this;
            v1_2 = new com.yunke.helper.script.aiimg.ByAi$findTextAndReturnStringSuspend$2(this, p31);
        } else {
            v1_2 = ((com.yunke.helper.script.aiimg.ByAi$findTextAndReturnStringSuspend$2) p31);
            String v2_7 = ((com.yunke.helper.script.aiimg.ByAi$findTextAndReturnStringSuspend$2) p31).label;
            if ((v2_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aiimg.ByAi$findTextAndReturnStringSuspend$2) p31).label = (v2_7 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.script.aiimg.ByAi$findTextAndReturnStringSuspend$2 v11 = v1_2;
        String v0_1 = v11.result;
        String v1_8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v3_2 = v11.label;
        try {
            if (v3_2 == null) {
                kotlin.ResultKt.throwOnFailure(v0_1);
                String v0_11;
                if (android.text.TextUtils.isEmpty(p28)) {
                    v0_11 = "";
                } else {
                    v0_11 = p28;
                }
                long v6_0;
                String v3_3 = com.yunke.helper.script.Script.a;
                boolean v5_0 = v3_3.n();
                if (!p21) {
                    v6_0 = "desc";
                } else {
                    v6_0 = "text";
                }
                com.yunke.rpa.ai.TextMatchMode v9_0;
                String v7 = "关闭";
                if (!p24) {
                    v9_0 = "关闭";
                } else {
                    v9_0 = "开启";
                }
                com.yunke.repository.model.ScreenQueryRegion v10_0;
                if (!p25) {
                    v10_0 = "关闭";
                } else {
                    v10_0 = "开启";
                }
                String v13;
                if (!p26) {
                    v13 = "关闭";
                } else {
                    v13 = "开启";
                }
                if (p27) {
                    v7 = "开启";
                }
                com.yunke.rpa.uni.UiObject v8_2 = new StringBuilder();
                v8_2.append("开始查找文字并返回内容：");
                v8_2.append(p18);
                v8_2.append("，类名：");
                v8_2.append(p19);
                p17 = 0;
                v8_2.append("，返回");
                v8_2.append(v6_0);
                v8_2.append("属性，传统查找：");
                v8_2.append(v9_0);
                v8_2.append("，AI图像识别：");
                v8_2.append(v10_0);
                v8_2.append("，弹窗检测：");
                v8_2.append(v13);
                v8_2.append("，弹窗优先：");
                v8_2.append(v7);
                v8_2.append("，文本匹配：");
                v8_2.append(p30);
                v8_2.append("，AI描述：");
                v8_2.append(v0_11);
                com.yunke.util.j.a(v5_0, v8_2.toString());
                if (!p24) {
                    com.yunke.util.j.a(v3_3.n(), "跳过第一步传统元素查找，直接使用AI图像识别");
                    return p17;
                } else {
                    com.yunke.util.j.a(v3_3.n(), "第一步：尝试使用 By.clazz 进行元素查找并返回内容");
                    v11.label = 1;
                    v0_1 = v2_0.tryFindByClassAndReturnString(p18, p19, p21, p22, p29, p30, p20, v11);
                    if (v0_1 != v1_8) {
                        String v0_5 = ((String) v0_1);
                        if (v0_5 == null) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第一步失败，继续执行AI图像识别");
                            return p17;
                        } else {
                            String v1_5 = com.yunke.helper.script.Script.a.n();
                            String v2_3 = new StringBuilder();
                            v2_3.append("第一步成功，找到内容：");
                            v2_3.append(v0_5);
                            com.yunke.util.j.a(v1_5, v2_3.toString());
                            return v0_5;
                        }
                    } else {
                        return v1_8;
                    }
                }
            } else {
                if (v3_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    p17 = 0;
                }
            }
        } catch (String v0_4) {
            p17 = 0;
        }
        String v1_7 = com.yunke.helper.script.Script.a.n();
        String v0_8 = v0_4.getMessage();
        String v2_6 = new StringBuilder();
        v2_6.append("查找文字并返回内容异常：");
        v2_6.append(v0_8);
        com.yunke.util.j.c(v1_7, v2_6.toString());
        return p17;
    }

    static synthetic Object findTextAndReturnStringSuspend$default(com.yunke.helper.script.aiimg.ByAi p18, android.content.Context p19, String p20, String p21, com.yunke.repository.model.ScreenQueryRegion p22, boolean p23, long p24, boolean p26, boolean p27, boolean p28, boolean p29, String p30, com.yunke.rpa.uni.UiObject p31, com.yunke.rpa.ai.TextMatchMode p32, kotlin.coroutines.Continuation p33, int p34, Object p35)
    {
        String v5;
        if ((p34 & 4) == 0) {
            v5 = p21;
        } else {
            v5 = "android.widget.TextView";
        }
        com.yunke.repository.model.ScreenQueryRegion v6;
        if ((p34 & 8) == 0) {
            v6 = p22;
        } else {
            v6 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v7;
        if ((p34 & 16) == 0) {
            v7 = p23;
        } else {
            v7 = 1;
        }
        long v8;
        if ((p34 & 32) == 0) {
            v8 = p24;
        } else {
            v8 = 1000;
        }
        boolean v10;
        if ((p34 & 64) == 0) {
            v10 = p26;
        } else {
            v10 = 1;
        }
        boolean v11;
        if ((p34 & 128) == 0) {
            v11 = p27;
        } else {
            v11 = 1;
        }
        boolean v12;
        if ((p34 & 256) == 0) {
            v12 = p28;
        } else {
            v12 = 1;
        }
        boolean v13;
        if ((p34 & 512) == 0) {
            v13 = p29;
        } else {
            v13 = 1;
        }
        String v14;
        if ((p34 & 1024) == 0) {
            v14 = p30;
        } else {
            v14 = "";
        }
        com.yunke.rpa.uni.UiObject v15;
        if ((p34 & 2048) == 0) {
            v15 = p31;
        } else {
            v15 = 0;
        }
        com.yunke.rpa.ai.TextMatchMode v16;
        if ((p34 & 4096) == 0) {
            v16 = p32;
        } else {
            v16 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        return p18.findTextAndReturnStringSuspend(p19, p20, v5, v6, v7, v8, v10, v11, v12, v13, v14, v15, v16, p33);
    }

    public static synthetic Object findTextAndReturnStringSuspend$default(com.yunke.helper.script.aiimg.ByAi p17, String p18, String p19, com.yunke.repository.model.ScreenQueryRegion p20, boolean p21, long p22, boolean p24, boolean p25, boolean p26, boolean p27, String p28, com.yunke.rpa.uni.UiObject p29, com.yunke.rpa.ai.TextMatchMode p30, kotlin.coroutines.Continuation p31, int p32, Object p33)
    {
        String v4;
        if ((p32 & 2) == 0) {
            v4 = p19;
        } else {
            v4 = "android.widget.TextView";
        }
        com.yunke.repository.model.ScreenQueryRegion v5;
        if ((p32 & 4) == 0) {
            v5 = p20;
        } else {
            v5 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v6;
        if ((p32 & 8) == 0) {
            v6 = p21;
        } else {
            v6 = 1;
        }
        long v7;
        if ((p32 & 16) == 0) {
            v7 = p22;
        } else {
            v7 = 1000;
        }
        boolean v9;
        if ((p32 & 32) == 0) {
            v9 = p24;
        } else {
            v9 = 1;
        }
        boolean v10;
        if ((p32 & 64) == 0) {
            v10 = p25;
        } else {
            v10 = 1;
        }
        boolean v11;
        if ((p32 & 128) == 0) {
            v11 = p26;
        } else {
            v11 = 1;
        }
        boolean v12;
        if ((p32 & 256) == 0) {
            v12 = p27;
        } else {
            v12 = 1;
        }
        String v13;
        if ((p32 & 512) == 0) {
            v13 = p28;
        } else {
            v13 = "";
        }
        com.yunke.rpa.uni.UiObject v14;
        if ((p32 & 1024) == 0) {
            v14 = p29;
        } else {
            v14 = 0;
        }
        com.yunke.rpa.ai.TextMatchMode v15;
        if ((p32 & 2048) == 0) {
            v15 = p30;
        } else {
            v15 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        return p17.findTextAndReturnStringSuspend(p18, v4, v5, v6, v7, v9, v10, v11, v12, v13, v14, v15, p31);
    }

    public static synthetic String findTextBase$default(com.yunke.helper.script.aiimg.ByAi p22, String p23, String p24, com.yunke.repository.model.ScreenQueryRegion p25, boolean p26, long p27, boolean p29, boolean p30, boolean p31, boolean p32, boolean p33, boolean p34, String p35, com.yunke.rpa.uni.UiObject p36, boolean p37, com.yunke.rpa.ai.TextMatchMode p38, boolean p39, boolean p40, com.yunke.helper.ui.UiTestActivity$ClickStrategy p41, boolean p42, String p43, boolean p44, int p45, Object p46)
    {
        com.yunke.rpa.ai.TextMatchMode v1_1;
        if ((p45 & 2) == 0) {
            v1_1 = p24;
        } else {
            v1_1 = "android.widget.TextView";
        }
        com.yunke.repository.model.ScreenQueryRegion v2_1;
        if ((p45 & 4) == 0) {
            v2_1 = p25;
        } else {
            v2_1 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v3_0;
        if ((p45 & 8) == 0) {
            v3_0 = p26;
        } else {
            v3_0 = 1;
        }
        long v5_1;
        if ((p45 & 16) == 0) {
            v5_1 = p27;
        } else {
            v5_1 = 1000;
        }
        boolean v7_1;
        if ((p45 & 32) == 0) {
            v7_1 = p29;
        } else {
            v7_1 = 1;
        }
        boolean v8_1;
        if ((p45 & 64) == 0) {
            v8_1 = p30;
        } else {
            v8_1 = 1;
        }
        boolean v9_1;
        if ((p45 & 128) == 0) {
            v9_1 = p31;
        } else {
            v9_1 = 1;
        }
        boolean v10_1;
        if ((p45 & 256) == 0) {
            v10_1 = p32;
        } else {
            v10_1 = 1;
        }
        boolean v11_1;
        if ((p45 & 512) == 0) {
            v11_1 = p33;
        } else {
            v11_1 = 1;
        }
        boolean v12_1;
        if ((p45 & 1024) == 0) {
            v12_1 = p34;
        } else {
            v12_1 = 1;
        }
        String v13_1;
        String v14 = "";
        if ((p45 & 2048) == 0) {
            v13_1 = p35;
        } else {
            v13_1 = "";
        }
        com.yunke.rpa.uni.UiObject v15_1;
        if ((p45 & 4096) == 0) {
            v15_1 = p36;
        } else {
            v15_1 = 0;
        }
        boolean v4_1;
        if ((p45 & 8192) == 0) {
            v4_1 = p37;
        } else {
            v4_1 = 0;
        }
        com.yunke.rpa.ai.TextMatchMode v1_3;
        if ((p45 & 16384) == 0) {
            v1_3 = p38;
        } else {
            v1_3 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        boolean v17_2;
        if ((p45 & 32768) == 0) {
            v17_2 = p39;
        } else {
            v17_2 = 1;
        }
        boolean v18_2;
        if ((p45 & 65536) == 0) {
            v18_2 = p40;
        } else {
            v18_2 = 0;
        }
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v19_2;
        if ((p45 & 131072) == 0) {
            v19_2 = p41;
        } else {
            v19_2 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.b;
        }
        boolean v20_2;
        if ((p45 & 262144) == 0) {
            v20_2 = p42;
        } else {
            v20_2 = 0;
        }
        if ((p45 & 524288) == 0) {
            v14 = p43;
        }
        boolean v46_1;
        if ((p45 & 1048576) == 0) {
            v46_1 = p44;
        } else {
            v46_1 = 0;
        }
        return p22.findTextBase(p23, v1_1, v2_1, v3_0, v5_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v15_1, v4_1, v1_3, v17_2, v18_2, v19_2, v20_2, v14, v46_1);
    }

    private final Object findTextBaseSuspend(android.content.Context p31, String p32, String p33, com.yunke.repository.model.ScreenQueryRegion p34, boolean p35, long p36, boolean p38, boolean p39, boolean p40, boolean p41, boolean p42, boolean p43, String p44, com.yunke.rpa.uni.UiObject p45, boolean p46, com.yunke.rpa.ai.TextMatchMode p47, boolean p48, boolean p49, com.yunke.helper.ui.UiTestActivity$ClickStrategy p50, boolean p51, String p52, boolean p53, kotlin.coroutines.Continuation p54)
    {
        com.yunke.rpa.uni.UiObject v11_2;
        if (!(p54 instanceof com.yunke.helper.script.aiimg.ByAi$findTextBaseSuspend$2)) {
            v11_2 = new com.yunke.helper.script.aiimg.ByAi$findTextBaseSuspend$2(this, p54);
        } else {
            v11_2 = ((com.yunke.helper.script.aiimg.ByAi$findTextBaseSuspend$2) p54);
            String v12_14 = ((com.yunke.helper.script.aiimg.ByAi$findTextBaseSuspend$2) p54).label;
            if ((v12_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aiimg.ByAi$findTextBaseSuspend$2) p54).label = (v12_14 - -2147483648);
            }
        }
        boolean v3_0;
        boolean v8_0;
        com.yunke.rpa.ai.TextMatchMode v1_4;
        boolean v15_0;
        com.yunke.rpa.uni.UiObject v11_0;
        boolean v9_6;
        boolean v0_52;
        boolean v22_0;
        com.yunke.repository.model.ScreenQueryRegion v4_0;
        String v12_11;
        String v2_17;
        com.yunke.rpa.ai.TextMatchMode v1_8;
        String v5_4;
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v23_0;
        boolean v0_37;
        com.yunke.helper.script.aiimg.ByAi v27;
        boolean v15_5;
        com.yunke.rpa.uni.UiObject v11_5;
        String v6_0;
        boolean v0_57;
        boolean v24_0;
        String v2_2;
        boolean v28_0;
        boolean v0_3;
        String v2_3;
        com.yunke.rpa.ai.TextMatchMode v1_12;
        String v13_1;
        boolean v8_9;
        com.yunke.rpa.ai.TextMatchMode v1_13;
        String v5_0;
        String v12_0;
        int v10_0;
        boolean v8_11;
        com.yunke.rpa.ai.TextMatchMode v31_6;
        boolean v21;
        com.yunke.rpa.ai.TextMatchMode v16_1;
        boolean v3_2;
        com.yunke.rpa.ai.TextMatchMode v37_0;
        com.yunke.repository.model.ScreenQueryRegion v4_3;
        String v6_6;
        String v13_5;
        String v2_8;
        boolean v9_0;
        com.yunke.rpa.ai.TextMatchMode v16_3;
        int v10_3;
        String v29;
        String v12_5;
        boolean v26;
        int v7_2;
        boolean v3_7;
        com.yunke.repository.model.ScreenQueryRegion v4_8;
        String v25;
        int v10_6;
        boolean v9_4;
        com.yunke.helper.script.aiimg.ByAi$findTextBaseSuspend$2 v14_1 = v11_2;
        boolean v8_2 = v14_1.result;
        com.yunke.rpa.uni.UiObject v11_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v12_4 = v14_1.label;
        Object v20_0 = v8_2;
        try {
            if (v12_4 == null) {
                String v12 = 3;
                String v19 = 2;
                kotlin.ResultKt.throwOnFailure(v20_0);
                if (!this.checkInterrupt()) {
                    String v13_4;
                    if (android.text.TextUtils.isEmpty(p44)) {
                        v13_4 = "";
                    } else {
                        v13_4 = p44;
                    }
                    boolean v22_1;
                    Object v20_6 = com.yunke.helper.script.Script.a;
                    boolean v8_8 = v20_6.n();
                    if (p35 == null) {
                        v22_1 = "desc";
                    } else {
                        v22_1 = "text";
                    }
                    String v12_8 = v22_1;
                    com.yunke.rpa.uni.UiObject v11_7;
                    boolean v24_1 = v11_4;
                    if (p38 == null) {
                        v11_7 = "关闭";
                    } else {
                        v11_7 = "开启";
                    }
                    boolean v9_7;
                    if (p40 == null) {
                        v9_7 = "关闭";
                    } else {
                        v9_7 = "开启";
                    }
                    String v6_7;
                    if (!p43) {
                        v6_7 = "关闭";
                    } else {
                        v6_7 = "开启";
                    }
                    String v5_5;
                    if (p39 == null) {
                        v5_5 = "关闭";
                    } else {
                        v5_5 = "开启";
                    }
                    int v7_3;
                    if (p41 == 0) {
                        v7_3 = "关闭";
                    } else {
                        v7_3 = "开启";
                    }
                    boolean v15_9;
                    if (!p42) {
                        v15_9 = "关闭";
                    } else {
                        v15_9 = "开启";
                    }
                    boolean v0_64;
                    if (!p46) {
                        v0_64 = "关闭";
                    } else {
                        v0_64 = "开启";
                    }
                    com.yunke.repository.model.ScreenQueryRegion v4_14 = new StringBuilder();
                    v4_14.append("开始查找文字：");
                    v4_14.append(p32);
                    v4_14.append("，类名：");
                    v4_14.append(p33);
                    v4_14.append("，使用");
                    v4_14.append(v12_8);
                    v4_14.append("属性，验证模式：");
                    v4_14.append(v11_7);
                    v4_14.append("，传统查找：");
                    v4_14.append(v9_7);
                    v4_14.append("，AI图像识别：");
                    v4_14.append(v6_7);
                    v4_14.append("，弹窗检测：");
                    v4_14.append(v5_5);
                    v4_14.append("，点击模式：");
                    v4_14.append(v7_3);
                    v4_14.append("，弹窗优先：");
                    v4_14.append(v15_9);
                    v4_14.append("，点击父控件：");
                    v4_14.append(v0_64);
                    v4_14.append("，文本匹配：");
                    v4_14.append(p47);
                    v4_14.append("，AI描述：");
                    v4_14.append(v13_4);
                    com.yunke.util.j.a(v8_8, v4_14.toString());
                    if (p40 == null) {
                        com.yunke.rpa.ai.TextMatchMode v16_0 = v13_4;
                        v0_3 = v24_1;
                        com.yunke.util.j.a(v20_6.n(), "跳过第一步传统元素查找，直接使用AI图像识别");
                        v27 = this;
                        v5_0 = p35;
                        v6_0 = p36;
                        v13_1 = p38;
                        v12_0 = p39;
                        v10_0 = p41;
                        v9_0 = p42;
                        v8_0 = p43;
                        v11_0 = p45;
                        v15_0 = p46;
                        v21 = p48;
                        v22_0 = p49;
                        v23_0 = p50;
                        v24_0 = p51;
                        v25 = p52;
                        v26 = p53;
                        v29 = v16_0;
                        v16_1 = "跳过传统元素查找";
                        v1_4 = p47;
                        v2_2 = p32;
                        v3_0 = p33;
                        v4_0 = p34;
                        v37_0 = p31;
                        if (!v27.checkInterrupt()) {
                            if ((!v8_0) || (!com.yunke.helper.script.aiimg.ByAi.isOpenAi)) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "跳过第二步AI图像识别");
                                return v16_1;
                            } else {
                                com.yunke.rpa.ai.TextMatchMode v16_4;
                                String v32_2;
                                String v2_6;
                                boolean v9_3;
                                String v35_2;
                                boolean v8_4;
                                if (!v24_0) {
                                    v8_4 = v2_2;
                                    v32_2 = v9_0;
                                    v35_2 = v12_0;
                                    v9_3 = v21;
                                    v12_5 = v22_0;
                                    v2_6 = v27;
                                    v16_4 = 0;
                                } else {
                                    String v32_3 = v2_2;
                                    com.yunke.repository.model.ScreenQueryRegion v34_3 = v21;
                                    String v35_3 = v22_0;
                                    com.yunke.rpa.ai.TextMatchMode v31_1 = v27;
                                    v12_5 = v35_3;
                                    v35_2 = v12_0;
                                    v2_6 = v31_1;
                                    v8_4 = v32_3;
                                    v32_2 = v9_0;
                                    v9_3 = v34_3;
                                    v16_4 = v31_1.buildAiClickPointKey(v32_3, v25, v34_3, v35_3, v23_0);
                                }
                                v14_1.L$0 = v2_6;
                                v14_1.L$1 = v8_4;
                                v14_1.L$2 = v3_0;
                                v14_1.L$3 = v4_0;
                                v14_1.L$4 = v11_0;
                                v14_1.L$5 = v1_4;
                                String v39_2 = v1_4;
                                v14_1.L$6 = 0;
                                v14_1.L$7 = 0;
                                v14_1.L$8 = 0;
                                v14_1.L$9 = 0;
                                v14_1.Z$0 = v5_0;
                                v14_1.J$0 = v6_0;
                                v14_1.Z$1 = v13_1;
                                v14_1.Z$2 = v10_0;
                                v14_1.Z$3 = v15_0;
                                v14_1.Z$4 = v9_3;
                                v14_1.Z$5 = v12_5;
                                v14_1.label = 3;
                                com.yunke.rpa.ai.TextMatchMode v31_3 = v2_6;
                                com.yunke.repository.model.ScreenQueryRegion v34_4 = v4_0;
                                boolean v43_1 = v9_3;
                                String v36_3 = v10_0;
                                com.yunke.helper.script.aiimg.ByAi$findTextBaseSuspend$2 v44_1 = v14_1;
                                String v32_4 = v8_4;
                                boolean v8_6 = v31_3.tryFindByAiImage(v32_4, v37_0, v34_4, v35_2, v36_3, v32_2, v29, v39_2, v23_0, v16_4, v26, v43_1, v44_1);
                                v2_8 = v31_3;
                                v1_12 = v32_4;
                                v9_4 = v43_1;
                                v14_1 = v44_1;
                                if (v8_6 != v0_3) {
                                    v4_8 = v3_0;
                                    v3_7 = v15_0;
                                    v15_5 = v34_4;
                                    v10_3 = v5_0;
                                    v5_4 = v36_3;
                                    v20_0 = v8_6;
                                    v31_6 = v13_1;
                                    v7_2 = v6_0;
                                    v13_5 = v11_0;
                                    v11_5 = v39_2;
                                    String v6_5 = ((String) v20_0);
                                    if (!v2_8.checkInterrupt()) {
                                        if (v6_5.length() != 0) {
                                            boolean v0_45 = com.yunke.helper.script.Script.a.n();
                                            com.yunke.rpa.ai.TextMatchMode v1_15 = new StringBuilder();
                                            v1_15.append("AI图像识别失败：");
                                            v1_15.append(v6_5);
                                            com.yunke.util.j.a(v0_45, v1_15.toString());
                                            return v6_5;
                                        } else {
                                            com.yunke.rpa.ai.TextMatchMode v16_8 = com.yunke.helper.script.Script.a;
                                            boolean v24_2 = v0_3;
                                            Object v20_7 = v12_5;
                                            com.yunke.util.j.a(v16_8.n(), "AI图像识别成功");
                                            if (v31_6 == null) {
                                                com.yunke.util.j.a(v16_8.n(), "AI成功，跳过验证步骤");
                                                return v6_5;
                                            } else {
                                                com.yunke.util.j.a(v16_8.n(), "AI图像识别成功，开始验证点击效果...");
                                                v14_1.L$0 = v2_8;
                                                v14_1.L$1 = v1_12;
                                                v14_1.L$2 = v4_8;
                                                v14_1.L$3 = v15_5;
                                                v14_1.L$4 = v13_5;
                                                v14_1.L$5 = v11_5;
                                                v14_1.L$6 = v6_5;
                                                v14_1.Z$0 = v10_3;
                                                v14_1.J$0 = v7_2;
                                                v14_1.Z$1 = v5_4;
                                                v14_1.Z$2 = v3_7;
                                                v14_1.Z$3 = v9_4;
                                                v12_11 = v20_7;
                                                v14_1.Z$4 = v12_11;
                                                v14_1.label = 4;
                                                v1_13 = v24_2;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v14_1) != v1_13) {
                                                    v0_52 = v2_8;
                                                    v2_17 = v9_4;
                                                    v9_6 = v10_3;
                                                    v10_6 = v6_5;
                                                    v6_6 = v7_2;
                                                    v8_9 = v1_12;
                                                    if (!v0_52.checkInterrupt()) {
                                                        v14_1.L$0 = v10_6;
                                                        com.yunke.rpa.ai.TextMatchMode v31_8 = v0_52;
                                                        v14_1.L$1 = 0;
                                                        v14_1.L$2 = 0;
                                                        v14_1.L$3 = 0;
                                                        v14_1.L$4 = 0;
                                                        v14_1.L$5 = 0;
                                                        v14_1.L$6 = 0;
                                                        v14_1.label = 5;
                                                        v8_11 = v31_8.tryFindByClassForVerify(v8_9, v4_8, v9_6, v6_6, v5_4, v13_5, v3_7, v11_5, v15_5, v2_17, v12_11, v14_1);
                                                        if (v8_11 != v1_13) {
                                                            v0_57 = v10_6;
                                                        } else {
                                                            return v1_13;
                                                        }
                                                    } else {
                                                        return "中断";
                                                    }
                                                } else {
                                                    return v1_13;
                                                }
                                            }
                                        }
                                    } else {
                                        return "中断";
                                    }
                                } else {
                                    v1_13 = v0_3;
                                    return v1_13;
                                }
                            }
                        } else {
                            return "中断";
                        }
                    } else {
                        com.yunke.util.j.a(v20_6.n(), "第一步：尝试使用 By.clazz 进行元素查找");
                        v14_1.L$0 = this;
                        v14_1.L$1 = p31;
                        v14_1.L$2 = p32;
                        v14_1.L$3 = p33;
                        v14_1.L$4 = p34;
                        v14_1.L$5 = p45;
                        v14_1.L$6 = p47;
                        v14_1.L$7 = p50;
                        v14_1.L$8 = p52;
                        v14_1.L$9 = v13_4;
                        v14_1.Z$0 = p35;
                        v14_1.J$0 = p36;
                        v14_1.Z$1 = p38;
                        v14_1.Z$2 = p39;
                        v14_1.Z$3 = p41;
                        v14_1.Z$4 = p42;
                        v14_1.Z$5 = p43;
                        v14_1.Z$6 = p46;
                        v14_1.Z$7 = p48;
                        v14_1.Z$8 = p49;
                        v14_1.Z$9 = p51;
                        v14_1.Z$10 = p53;
                        v14_1.label = 1;
                        com.yunke.rpa.ai.TextMatchMode v16_2 = v13_4;
                        v0_3 = v24_1;
                        boolean v15_2 = this.tryFindByClass(p32, p33, p35, p36, p41, p45, p46, p47, p34, p48, p49, v14_1);
                        if (v15_2 != v0_3) {
                            v27 = this;
                            v2_3 = p32;
                            v3_2 = p33;
                            v4_3 = p34;
                            v5_0 = p35;
                            v6_0 = p36;
                            v13_1 = p38;
                            v12_0 = p39;
                            v10_0 = p41;
                            v9_0 = p42;
                            v8_0 = p43;
                            v11_0 = p45;
                            v21 = p48;
                            v22_0 = p49;
                            v23_0 = p50;
                            v24_0 = p51;
                            v25 = p52;
                            v26 = p53;
                            v28_0 = v15_2;
                            v29 = v16_2;
                            v15_0 = p46;
                            v16_3 = p47;
                            v1_8 = ((String) v28_0);
                            if (v1_8.length() != 0) {
                                String v32_1 = v2_3;
                                String v2_5 = com.yunke.helper.script.Script.a.n();
                                boolean v33_2 = v3_2;
                                boolean v3_5 = new StringBuilder();
                                com.yunke.repository.model.ScreenQueryRegion v34_2 = v4_3;
                                v3_5.append("第一步失败：");
                                v3_5.append(v1_8);
                                v3_5.append("，继续执行AI图像识别");
                                com.yunke.util.j.a(v2_5, v3_5.toString());
                                v16_1 = v1_8;
                                v1_4 = v16_3;
                                v37_0 = p31;
                                v2_2 = v32_1;
                                v3_0 = v33_2;
                                v4_0 = v34_2;
                            } else {
                                if (v10_0 == 0) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第一步成功，无需进行AI图像识别");
                                    return v1_8;
                                } else {
                                    v14_1.L$0 = v1_8;
                                    v14_1.L$1 = 0;
                                    v14_1.L$2 = 0;
                                    v14_1.L$3 = 0;
                                    v14_1.L$4 = 0;
                                    v14_1.L$5 = 0;
                                    v14_1.L$6 = 0;
                                    v14_1.L$7 = 0;
                                    v14_1.L$8 = 0;
                                    v14_1.L$9 = 0;
                                    v14_1.label = 2;
                                    if (kotlinx.coroutines.DelayKt.delay(500, v14_1) != v0_3) {
                                        v0_37 = v1_8;
                                        v1_8 = v0_37;
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第一步成功，无需进行AI图像识别");
                                        return v1_8;
                                    } else {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    return "中断";
                }
            } else {
                if (v12_4 == 1) {
                    com.yunke.repository.model.ScreenQueryRegion v4_4 = v14_1.Z$9;
                    String v5_3 = v14_1.Z$8;
                    String v6_2 = v14_1.Z$7;
                    int v7_1 = v14_1.Z$6;
                    v8_0 = v14_1.Z$5;
                    v9_0 = v14_1.Z$4;
                    v10_0 = v14_1.Z$3;
                    v12_0 = v14_1.Z$2;
                    v13_1 = v14_1.Z$1;
                    String v19_0 = v14_1.Z$10;
                    String v2_4 = v14_1.J$0;
                    boolean v15_4 = ((String) v14_1.L$9);
                    boolean v33_1 = v14_1.Z$0;
                    com.yunke.repository.model.ScreenQueryRegion v34_1 = ((String) v14_1.L$8);
                    String v35_1 = ((com.yunke.helper.ui.UiTestActivity$ClickStrategy) v14_1.L$7);
                    String v36_1 = ((com.yunke.rpa.ai.TextMatchMode) v14_1.L$6);
                    com.yunke.rpa.ai.TextMatchMode v37_1 = ((com.yunke.rpa.uni.UiObject) v14_1.L$5);
                    String v38_1 = ((com.yunke.repository.model.ScreenQueryRegion) v14_1.L$4);
                    String v39_1 = ((String) v14_1.L$3);
                    String v40_1 = ((String) v14_1.L$2);
                    int v41_1 = ((android.content.Context) v14_1.L$1);
                    boolean v0_34 = ((com.yunke.helper.script.aiimg.ByAi) v14_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v20_0);
                    v25 = v34_1;
                    v23_0 = v35_1;
                    v16_3 = v36_1;
                    p31 = v41_1;
                    v27 = v0_34;
                    v24_0 = v4_4;
                    v22_0 = v5_3;
                    v21 = v6_2;
                    v0_3 = v11_4;
                    v29 = v15_4;
                    v26 = v19_0;
                    v28_0 = v20_0;
                    v5_0 = v33_1;
                    v11_0 = v37_1;
                    v4_3 = v38_1;
                    v15_0 = v7_1;
                    v6_0 = v2_4;
                    v3_2 = v39_1;
                    v2_3 = v40_1;
                } else {
                    if (v12_4 == 2) {
                        v0_37 = ((String) v14_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v20_0);
                    } else {
                        if (v12_4 == 3) {
                            String v2_15 = v14_1.Z$4;
                            com.yunke.repository.model.ScreenQueryRegion v4_9 = v14_1.Z$3;
                            v5_4 = v14_1.Z$2;
                            String v6_3 = v14_1.Z$1;
                            v7_2 = v14_1.J$0;
                            boolean v9_5 = v14_1.Z$0;
                            int v10_5 = ((com.yunke.rpa.ai.TextMatchMode) v14_1.L$5);
                            String v12_7 = ((com.yunke.rpa.uni.UiObject) v14_1.L$4);
                            String v13_7 = ((com.yunke.repository.model.ScreenQueryRegion) v14_1.L$3);
                            boolean v15_7 = ((String) v14_1.L$2);
                            boolean v3_10 = ((String) v14_1.L$1);
                            String v19_1 = v14_1.Z$5;
                            boolean v0_43 = ((com.yunke.helper.script.aiimg.ByAi) v14_1.L$0);
                            kotlin.ResultKt.throwOnFailure(v20_0);
                            v2_8 = v0_43;
                            v0_3 = v11_4;
                            v11_5 = v10_5;
                            v10_3 = v9_5;
                            v9_4 = v2_15;
                            v1_12 = v3_10;
                            v3_7 = v4_9;
                            v31_6 = v6_3;
                            v4_8 = v15_7;
                            v15_5 = v13_7;
                            v13_5 = v12_7;
                            v12_5 = v19_1;
                        } else {
                            if (v12_4 == 4) {
                                v2_17 = v14_1.Z$3;
                                v3_7 = v14_1.Z$2;
                                v5_4 = v14_1.Z$1;
                                v6_6 = v14_1.J$0;
                                v9_6 = v14_1.Z$0;
                                v10_6 = ((String) v14_1.L$6);
                                String v12_13 = ((com.yunke.rpa.ai.TextMatchMode) v14_1.L$5);
                                v13_5 = ((com.yunke.rpa.uni.UiObject) v14_1.L$4);
                                v15_5 = ((com.yunke.repository.model.ScreenQueryRegion) v14_1.L$3);
                                v4_8 = ((String) v14_1.L$2);
                                v8_9 = ((String) v14_1.L$1);
                                boolean v17 = v14_1.Z$4;
                                v0_52 = ((com.yunke.helper.script.aiimg.ByAi) v14_1.L$0);
                                kotlin.ResultKt.throwOnFailure(v20_0);
                                v1_13 = v11_4;
                                v11_5 = v12_13;
                                v12_11 = v17;
                            } else {
                                if (v12_4 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    v0_57 = ((String) v14_1.L$0);
                                    kotlin.ResultKt.throwOnFailure(v20_0);
                                    v8_11 = v20_0;
                                }
                            }
                        }
                    }
                }
            }
        } catch (boolean v0_61) {
            com.yunke.rpa.ai.TextMatchMode v1_21 = com.yunke.helper.script.Script.a.n();
            String v2_22 = v0_61.getMessage();
            boolean v3_13 = new StringBuilder();
            v3_13.append("查找文字异常：");
            v3_13.append(v2_22);
            com.yunke.util.j.c(v1_21, v3_13.toString());
            boolean v0_62 = v0_61.getMessage();
            com.yunke.rpa.ai.TextMatchMode v1_23 = new StringBuilder();
            v1_23.append("查找异常：");
            v1_23.append(v0_62);
            return v1_23.toString();
        }
        boolean v8_12 = ((String) v8_11);
        com.yunke.rpa.ai.TextMatchMode v1_19 = com.yunke.helper.script.Script.a.n();
        String v2_20 = new StringBuilder();
        v2_20.append("验证结果：");
        v2_20.append(v8_12);
        com.yunke.util.j.a(v1_19, v2_20.toString());
        return v0_57;
    }

    static synthetic Object findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi p27, android.content.Context p28, String p29, String p30, com.yunke.repository.model.ScreenQueryRegion p31, boolean p32, long p33, boolean p35, boolean p36, boolean p37, boolean p38, boolean p39, boolean p40, String p41, com.yunke.rpa.uni.UiObject p42, boolean p43, com.yunke.rpa.ai.TextMatchMode p44, boolean p45, boolean p46, com.yunke.helper.ui.UiTestActivity$ClickStrategy p47, boolean p48, String p49, boolean p50, kotlin.coroutines.Continuation p51, int p52, Object p53)
    {
        String v5;
        if ((p52 & 4) == 0) {
            v5 = p30;
        } else {
            v5 = "android.widget.TextView";
        }
        com.yunke.repository.model.ScreenQueryRegion v6;
        if ((p52 & 8) == 0) {
            v6 = p31;
        } else {
            v6 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v7;
        if ((p52 & 16) == 0) {
            v7 = p32;
        } else {
            v7 = 1;
        }
        long v8;
        if ((p52 & 32) == 0) {
            v8 = p33;
        } else {
            v8 = 1000;
        }
        boolean v10;
        if ((p52 & 64) == 0) {
            v10 = p35;
        } else {
            v10 = 1;
        }
        boolean v11;
        if ((p52 & 128) == 0) {
            v11 = p36;
        } else {
            v11 = 1;
        }
        boolean v12;
        if ((p52 & 256) == 0) {
            v12 = p37;
        } else {
            v12 = 1;
        }
        boolean v13;
        if ((p52 & 512) == 0) {
            v13 = p38;
        } else {
            v13 = 1;
        }
        boolean v14;
        if ((p52 & 1024) == 0) {
            v14 = p39;
        } else {
            v14 = 1;
        }
        boolean v15;
        if ((p52 & 2048) == 0) {
            v15 = p40;
        } else {
            v15 = 1;
        }
        String v16;
        if ((p52 & 4096) == 0) {
            v16 = p41;
        } else {
            v16 = "";
        }
        com.yunke.rpa.uni.UiObject v17;
        if ((p52 & 8192) == 0) {
            v17 = p42;
        } else {
            v17 = 0;
        }
        boolean v18;
        if ((p52 & 16384) == 0) {
            v18 = p43;
        } else {
            v18 = 0;
        }
        com.yunke.rpa.ai.TextMatchMode v19;
        if ((32768 & p52) == 0) {
            v19 = p44;
        } else {
            v19 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        boolean v20;
        if ((65536 & p52) == 0) {
            v20 = p45;
        } else {
            v20 = 1;
        }
        boolean v21;
        if ((131072 & p52) == 0) {
            v21 = p46;
        } else {
            v21 = 0;
        }
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v22;
        if ((262144 & p52) == 0) {
            v22 = p47;
        } else {
            v22 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.b;
        }
        boolean v23;
        if ((524288 & p52) == 0) {
            v23 = p48;
        } else {
            v23 = 0;
        }
        String v24;
        if ((1048576 & p52) == 0) {
            v24 = p49;
        } else {
            v24 = "";
        }
        com.yunke.helper.script.aiimg.ByAi v2_0;
        kotlin.coroutines.Continuation v26;
        String v4_0;
        boolean v25;
        android.content.Context v3_0;
        if ((p52 & 2097152) == 0) {
            v25 = p50;
            v2_0 = p27;
            v3_0 = p28;
            v4_0 = p29;
            v26 = p51;
        } else {
            v25 = 0;
            v2_0 = p27;
            v3_0 = p28;
            v26 = p51;
            v4_0 = p29;
        }
        return v2_0.findTextBaseSuspend(v3_0, v4_0, v5, v6, v7, v8, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26);
    }

    public static synthetic Object findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi p26, String p27, String p28, com.yunke.repository.model.ScreenQueryRegion p29, boolean p30, long p31, boolean p33, boolean p34, boolean p35, boolean p36, boolean p37, boolean p38, String p39, com.yunke.rpa.uni.UiObject p40, boolean p41, com.yunke.rpa.ai.TextMatchMode p42, boolean p43, boolean p44, com.yunke.helper.ui.UiTestActivity$ClickStrategy p45, boolean p46, String p47, boolean p48, kotlin.coroutines.Continuation p49, int p50, Object p51)
    {
        String v4;
        if ((p50 & 2) == 0) {
            v4 = p28;
        } else {
            v4 = "android.widget.TextView";
        }
        com.yunke.repository.model.ScreenQueryRegion v5;
        if ((p50 & 4) == 0) {
            v5 = p29;
        } else {
            v5 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v6;
        if ((p50 & 8) == 0) {
            v6 = p30;
        } else {
            v6 = 1;
        }
        long v7;
        if ((p50 & 16) == 0) {
            v7 = p31;
        } else {
            v7 = 1000;
        }
        boolean v9;
        if ((p50 & 32) == 0) {
            v9 = p33;
        } else {
            v9 = 1;
        }
        boolean v10;
        if ((p50 & 64) == 0) {
            v10 = p34;
        } else {
            v10 = 1;
        }
        boolean v11;
        if ((p50 & 128) == 0) {
            v11 = p35;
        } else {
            v11 = 1;
        }
        boolean v12;
        if ((p50 & 256) == 0) {
            v12 = p36;
        } else {
            v12 = 1;
        }
        boolean v13;
        if ((p50 & 512) == 0) {
            v13 = p37;
        } else {
            v13 = 1;
        }
        boolean v14;
        if ((p50 & 1024) == 0) {
            v14 = p38;
        } else {
            v14 = 1;
        }
        String v15;
        if ((p50 & 2048) == 0) {
            v15 = p39;
        } else {
            v15 = "";
        }
        com.yunke.rpa.uni.UiObject v16;
        if ((p50 & 4096) == 0) {
            v16 = p40;
        } else {
            v16 = 0;
        }
        boolean v1_14;
        if ((p50 & 8192) == 0) {
            v1_14 = p41;
        } else {
            v1_14 = 0;
        }
        com.yunke.rpa.ai.TextMatchMode v18;
        if ((p50 & 16384) == 0) {
            v18 = p42;
        } else {
            v18 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        boolean v19;
        if ((32768 & p50) == 0) {
            v19 = p43;
        } else {
            v19 = 1;
        }
        boolean v20;
        if ((65536 & p50) == 0) {
            v20 = p44;
        } else {
            v20 = 0;
        }
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v21;
        if ((131072 & p50) == 0) {
            v21 = p45;
        } else {
            v21 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.b;
        }
        boolean v22;
        if ((262144 & p50) == 0) {
            v22 = p46;
        } else {
            v22 = 0;
        }
        String v23;
        if ((524288 & p50) == 0) {
            v23 = p47;
        } else {
            v23 = "";
        }
        boolean v24;
        if ((p50 & 1048576) == 0) {
            v24 = p48;
        } else {
            v24 = 0;
        }
        return p26.findTextBaseSuspend(p27, v4, v5, v6, v7, v9, v10, v11, v12, v13, v14, v15, v16, v1_14, v18, v19, v20, v21, v22, v23, v24, p49);
    }

    public static synthetic Object findTextInScreenSync$default(com.yunke.helper.script.aiimg.ByAi p9, android.content.Context p10, String p11, com.yunke.repository.model.ScreenQueryRegion p12, boolean p13, boolean p14, String p15, com.yunke.rpa.ai.TextMatchMode p16, kotlin.coroutines.Continuation p17, int p18, Object p19)
    {
        if ((p18 & 4) != 0) {
            p12 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v4;
        if ((p18 & 8) == 0) {
            v4 = p13;
        } else {
            v4 = 1;
        }
        boolean v5;
        if ((p18 & 16) == 0) {
            v5 = p14;
        } else {
            v5 = 1;
        }
        String v6;
        if ((p18 & 32) == 0) {
            v6 = p15;
        } else {
            v6 = "";
        }
        com.yunke.rpa.ai.TextMatchMode v7;
        if ((p18 & 64) == 0) {
            v7 = p16;
        } else {
            v7 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        return p9.findTextInScreenSync(p10, p11, p12, v4, v5, v6, v7, p17);
    }

    private final Object getAiImgBase(String p19, android.content.Context p20, com.yunke.repository.model.ScreenQueryRegion p21, boolean p22, boolean p23, boolean p24, String p25, com.yunke.rpa.ai.TextMatchMode p26, com.yunke.helper.ui.UiTestActivity$ClickStrategy p27, String p28, boolean p29, boolean p30, kotlin.coroutines.Continuation p31)
    {
        StringBuilder v1_1;
        if (!(p31 instanceof com.yunke.helper.script.aiimg.ByAi$getAiImgBase$1)) {
            v1_1 = new com.yunke.helper.script.aiimg.ByAi$getAiImgBase$1(this, p31);
        } else {
            v1_1 = ((com.yunke.helper.script.aiimg.ByAi$getAiImgBase$1) p31);
            StringBuilder v2_23 = ((com.yunke.helper.script.aiimg.ByAi$getAiImgBase$1) p31).label;
            if ((v2_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aiimg.ByAi$getAiImgBase$1) p31).label = (v2_23 - -2147483648);
            }
        }
        boolean v10_2;
        boolean v14_1;
        StringBuilder v2_2;
        boolean v10_5;
        boolean v15_1;
        boolean v11_0;
        com.yunke.rpa.ai.TextMatchMode v4_7;
        String v3_1;
        int v7_4;
        boolean v11_3;
        Object v0_5;
        com.yunke.rpa.ai.TextMatchMode v8_0;
        Object v0_26;
        String v9_0;
        String v12_5;
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v6_8;
        com.yunke.rpa.ai.TextMatchMode v13_1;
        com.yunke.rpa.ai.TextMatchMode v4_0;
        StringBuilder v1_2;
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v6_11;
        Object v0_4 = v1_1.result;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.ai.TextMatchMode v4_1 = v1_1.label;
        try {
            if (v4_1 == null) {
                kotlin.ResultKt.throwOnFailure(v0_4);
                Object v0_14 = com.yunke.helper.script.aiimg.ByAi.aiRecognitionMutex;
                v1_1.L$0 = p19;
                v6_11 = p20;
                v1_1.L$1 = p20;
                v7_4 = p21;
                v1_1.L$2 = p21;
                v9_0 = p25;
                v1_1.L$3 = p25;
                v1_1.L$4 = p26;
                v1_1.L$5 = p27;
                v1_1.L$6 = p28;
                v1_1.L$7 = v0_14;
                v1_1.Z$0 = p22;
                v1_1.Z$1 = p23;
                v1_1.Z$2 = p24;
                v8_0 = p29;
                v1_1.Z$3 = p29;
                v1_1.Z$4 = p30;
                v1_1.label = 1;
                if (v0_14.lock(0, v1_1) != v3_0) {
                    v13_1 = v0_14;
                    v0_26 = p26;
                    v10_5 = p24;
                    v15_1 = p27;
                    v11_3 = p23;
                    v14_1 = p28;
                    v12_5 = p22;
                    v2_2 = p19;
                    v4_7 = p30;
                    if (!com.yunke.helper.script.aiimg.ByAi.INSTANCE.checkInterrupt()) {
                        com.yunke.helper.ui.UiTestActivity$ClickStrategy v6_0;
                        String v26_1 = v0_26;
                        Object v0_1 = com.yunke.helper.script.Script.a.n();
                        String v20_1 = v6_11;
                        if (v12_5 == null) {
                            v6_0 = "关闭";
                        } else {
                            v6_0 = "开启";
                        }
                        int v7_0;
                        String v22_1 = v7_4;
                        if (!v10_5) {
                            v7_0 = "关闭";
                        } else {
                            v7_0 = "开启";
                        }
                        String v25_1;
                        if (v9_0.length() != 0) {
                            v25_1 = v9_0;
                        } else {
                            v25_1 = v9_0;
                            v9_0 = "无(文字搜索)";
                        }
                        String v24_1 = v10_5;
                        boolean v10_1 = new StringBuilder();
                        StringBuilder v23_1 = v12_5;
                        v10_1.append("第二步：开始AI图像识别查找文字：");
                        v10_1.append(v2_2);
                        v10_1.append("，弹窗检测：");
                        v10_1.append(v6_0);
                        v10_1.append("，弹窗优先：");
                        v10_1.append(v7_0);
                        v10_1.append("，AI描述：");
                        v10_1.append(v9_0);
                        com.yunke.util.j.a(v0_1, v10_1.toString());
                        if (v20_1 != null) {
                            Object v0_2 = new com.yunke.helper.script.aiimg.ByAi$getAiImgBase$2$result$1;
                            StringBuilder v21_1 = v2_2;
                            v0_2(v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, 0);
                            v1_1.L$0 = v2_2;
                            v1_1.L$1 = v15_1;
                            v1_1.L$2 = v14_1;
                            v1_1.L$3 = v13_1;
                            v1_1.L$4 = 0;
                            v1_1.L$5 = 0;
                            v1_1.L$6 = 0;
                            v1_1.L$7 = 0;
                            v1_1.Z$0 = v11_3;
                            v1_1.Z$1 = v8_0;
                            v1_1.Z$2 = v4_7;
                            v1_1.label = 2;
                            v0_4 = kotlinx.coroutines.TimeoutKt.withTimeout(15000, v0_2, v1_1);
                            if (v0_4 != v3_0) {
                                v1_2 = v2_2;
                                v3_1 = v4_7;
                                v4_0 = v8_0;
                                v6_8 = v11_3;
                                v8_0 = v13_1;
                                v10_2 = v14_1;
                                v11_0 = v15_1;
                                Object v0_10 = ((java.util.List) v0_4);
                                if (v0_10 != null) {
                                    if (!v0_10.isEmpty()) {
                                        StringBuilder v2_9 = com.yunke.helper.script.Script.a;
                                        int v7_1 = v2_9.n();
                                        String v9_2 = com.yunke.util.GsonUtils.a.d(v0_10);
                                        String v12_3 = new StringBuilder();
                                        v12_3.append("AI识别结果: ");
                                        v12_3.append(v9_2);
                                        com.yunke.util.j.a(v7_1, v12_3.toString());
                                        int v7_2 = com.yunke.helper.script.aiimg.ByAi.INSTANCE;
                                        if (!v7_2.checkInterrupt()) {
                                            if (v6_8 != null) {
                                                try {
                                                    int v7_3 = v7_2.performClickFromAiResult(v0_10, v11_0, v10_2, v4_0, v3_1);
                                                } catch (Object v0_15) {
                                                    StringBuilder v2_11 = com.yunke.helper.script.Script.a.n();
                                                    Object v0_16 = v0_15.getMessage();
                                                    String v3_6 = new StringBuilder();
                                                    v3_6.append("AI识别结果点击异常：");
                                                    v3_6.append(v1_2);
                                                    v3_6.append("，异常信息：");
                                                    v3_6.append(v0_16);
                                                    com.yunke.util.j.c(v2_11, v3_6.toString());
                                                    v7_3 = 0;
                                                }
                                                if (v7_3 == 0) {
                                                    Object v0_19 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v2_13 = new StringBuilder();
                                                    v2_13.append("AI图像识别点击失败：");
                                                    v2_13.append(v1_2);
                                                    com.yunke.util.j.a(v0_19, v2_13.toString());
                                                    v0_5 = "没有获取到节点2";
                                                    v13_1 = v8_0;
                                                    v13_1.unlock(0);
                                                    return v0_5;
                                                } else {
                                                    Object v0_21 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v2_15 = new StringBuilder();
                                                    v2_15.append("AI图像识别点击成功：");
                                                    v2_15.append(v1_2);
                                                    com.yunke.util.j.a(v0_21, v2_15.toString());
                                                }
                                            } else {
                                                Object v0_22 = v2_9.n();
                                                StringBuilder v2_17 = new StringBuilder();
                                                v2_17.append("AI图像识别找到元素且无需点击：");
                                                v2_17.append(v1_2);
                                                com.yunke.util.j.a(v0_22, v2_17.toString());
                                            }
                                            v13_1 = v8_0;
                                            v0_5 = "";
                                        } else {
                                            v0_5 = "中断";
                                        }
                                    } else {
                                    }
                                }
                                Object v0_24 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v2_19 = new StringBuilder();
                                v2_19.append("AI图像识别未找到文字：");
                                v2_19.append(v1_2);
                                com.yunke.util.j.a(v0_24, v2_19.toString());
                                v0_5 = "没有获取到节点1";
                            } else {
                                return v3_0;
                            }
                        } else {
                            v0_5 = "content为空";
                        }
                    } else {
                        Object v0_7 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v1_4 = new StringBuilder();
                        v1_4.append("检测到脚本中断，取消AI识别：");
                        v1_4.append(v2_2);
                        com.yunke.util.j.a(v0_7, v1_4.toString());
                        v0_5 = "脚本中断";
                    }
                }
            } else {
                if (v4_1 == 1) {
                    v4_7 = v1_1.Z$4;
                    v8_0 = v1_1.Z$3;
                    v10_5 = v1_1.Z$2;
                    v11_3 = v1_1.Z$1;
                    v12_5 = v1_1.Z$0;
                    v13_1 = ((kotlinx.coroutines.sync.Mutex) v1_1.L$7);
                    v14_1 = ((String) v1_1.L$6);
                    v15_1 = ((com.yunke.helper.ui.UiTestActivity$ClickStrategy) v1_1.L$5);
                    int v7_6 = ((com.yunke.rpa.ai.TextMatchMode) v1_1.L$4);
                    com.yunke.helper.ui.UiTestActivity$ClickStrategy v6_13 = ((String) v1_1.L$3);
                    String v9_7 = ((com.yunke.repository.model.ScreenQueryRegion) v1_1.L$2);
                    com.yunke.helper.script.aiimg.ByAi$getAiImgBase$2$result$1 v19_3 = ((android.content.Context) v1_1.L$1);
                    Object v0_30 = ((String) v1_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    v2_2 = v0_30;
                    v0_26 = v7_6;
                    v7_4 = v9_7;
                    v9_0 = v6_13;
                    v6_11 = v19_3;
                } else {
                    if (v4_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v3_1 = v1_1.Z$2;
                        v4_0 = v1_1.Z$1;
                        v6_8 = v1_1.Z$0;
                        v8_0 = ((kotlinx.coroutines.sync.Mutex) v1_1.L$3);
                        v10_2 = ((String) v1_1.L$2);
                        v11_0 = ((com.yunke.helper.ui.UiTestActivity$ClickStrategy) v1_1.L$1);
                        v1_2 = ((String) v1_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v0_4);
                    }
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            Object v0_13 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_7 = new StringBuilder();
            v2_7.append("AI图像识别超时：");
            v2_7.append(v1_2);
            v2_7.append("，超时时间15秒");
            com.yunke.util.j.c(v0_13, v2_7.toString());
            v0_5 = "AI识别超时";
        } catch (Object v0_3) {
            StringBuilder v2_4 = com.yunke.helper.script.Script.a.n();
            String v3_3 = v0_3.getMessage();
            com.yunke.rpa.ai.TextMatchMode v4_3 = new StringBuilder();
            v4_3.append("AI图像识别异常：");
            v4_3.append(v1_2);
            v4_3.append("，异常信息：");
            v4_3.append(v3_3);
            com.yunke.util.j.c(v2_4, v4_3.toString());
            Object v0_11 = v0_3.getMessage();
            StringBuilder v1_10 = new StringBuilder();
            v1_10.append("AI识别异常：");
            v1_10.append(v0_11);
            v0_5 = v1_10.toString();
        } catch (Object v0_25) {
        }
        v8_0.unlock(0);
        throw v0_25;
    }

    static synthetic Object getAiImgBase$default(com.yunke.helper.script.aiimg.ByAi p16, String p17, android.content.Context p18, com.yunke.repository.model.ScreenQueryRegion p19, boolean p20, boolean p21, boolean p22, String p23, com.yunke.rpa.ai.TextMatchMode p24, com.yunke.helper.ui.UiTestActivity$ClickStrategy p25, String p26, boolean p27, boolean p28, kotlin.coroutines.Continuation p29, int p30, Object p31)
    {
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v11;
        if ((p30 & 256) == 0) {
            v11 = p25;
        } else {
            v11 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.b;
        }
        String v12;
        if ((p30 & 512) == 0) {
            v12 = p26;
        } else {
            v12 = 0;
        }
        boolean v13;
        if ((p30 & 1024) == 0) {
            v13 = p27;
        } else {
            v13 = 0;
        }
        boolean v14;
        if ((p30 & 2048) == 0) {
            v14 = p28;
        } else {
            v14 = 1;
        }
        return p16.getAiImgBase(p17, p18, p19, p20, p21, p22, p23, p24, v11, v12, v13, v14, p29);
    }

    private final boolean performClickFromAiResult(java.util.List p18, com.yunke.helper.ui.UiTestActivity$ClickStrategy p19, String p20, boolean p21, boolean p22)
    {
        if ((p18 != null) && (!p18.isEmpty())) {
            void v4_0;
            com.yunke.helper.ui.windows.Windows v0_26 = ((com.yunke.repository.model.TextNetItemModel) p18.get(0));
            StringBuilder v3_0 = 0;
            if (v0_26 == null) {
                v4_0 = 0;
            } else {
                v4_0 = v0_26.getBbox();
            }
            if ((v4_0 != 0) && (v0_26.getBbox().size() >= 4)) {
                com.yunke.helper.script.Script v9_0;
                StringBuilder v3_8 = ((Number) v0_26.getBbox().get(0)).floatValue();
                void v4_7 = ((Number) v0_26.getBbox().get(1)).floatValue();
                String v6_4 = ((Number) v0_26.getBbox().get(2)).floatValue();
                com.yunke.helper.ui.windows.Windows v0_24 = ((Number) v0_26.getBbox().get(3)).floatValue();
                switch (com.yunke.helper.script.aiimg.ByAi$WhenMappings.$EnumSwitchMapping$1[p19.ordinal()]) {
                    case 1:
                        v9_0 = new kotlin.Pair(Float.valueOf(((v3_8 + v6_4) / ((float) 2))), Float.valueOf(((v4_7 + v0_24) / ((float) 2))));
                        break;
                    case 2:
                        v9_0 = new kotlin.Pair(Float.valueOf(v3_8), Float.valueOf(v4_7));
                        break;
                    case 3:
                        v9_0 = new kotlin.Pair(Float.valueOf(v6_4), Float.valueOf(v0_24));
                        break;
                    case 4:
                        v9_0 = new kotlin.Pair(Float.valueOf(((v3_8 + v6_4) / ((float) 2))), Float.valueOf(v4_7));
                        break;
                    case 5:
                        v9_0 = new kotlin.Pair(Float.valueOf(((v3_8 + v6_4) / ((float) 2))), Float.valueOf(v0_24));
                        break;
                    case 6:
                        v9_0 = new kotlin.Pair(Float.valueOf(((v3_8 + v6_4) / ((float) 2))), Float.valueOf((((v0_24 - v4_7) / ((float) 3)) + v4_7)));
                        break;
                    default:
                        throw new kotlin.NoWhenBranchMatchedException();
                }
                float v7_4 = ((Number) v9_0.component1()).floatValue();
                float v8_5 = ((Number) v9_0.component2()).floatValue();
                com.yunke.helper.script.Script v9_2 = com.yunke.helper.script.Script.a;
                com.yunke.rpa.api.By v10_2 = v9_2.n();
                int v11_0 = p19.b();
                int v12_1 = new StringBuilder();
                v12_1.append("矩形区域[");
                v12_1.append(v3_8);
                v12_1.append(", ");
                v12_1.append(v4_7);
                v12_1.append(", ");
                v12_1.append(v6_4);
                v12_1.append(", ");
                v12_1.append(v0_24);
                v12_1.append("], ");
                v12_1.append(v11_0);
                v12_1.append("点击坐标[");
                v12_1.append(v7_4);
                v12_1.append(", ");
                v12_1.append(v8_5);
                v12_1.append("]");
                com.yunke.util.j.a(v10_2, v12_1.toString());
                if (p21) {
                    com.yunke.helper.ui.windows.Windows.a.d0(0);
                    com.yunke.rpa.api.By.a.P0(1000);
                }
                int v11_1 = ((int) v7_4);
                int v12_2 = ((int) v8_5);
                try {
                    com.yunke.rpa.api.By.t0(com.yunke.rpa.api.By.a, v11_1, v12_2, p22, 0, 8, 0);
                } catch (com.yunke.helper.ui.windows.Windows v0_8) {
                    com.yunke.helper.ui.windows.Windows v1_2 = com.yunke.helper.script.Script.a.n();
                    com.yunke.helper.ui.windows.Windows v0_9 = v0_8.getMessage();
                    StringBuilder v3_4 = new StringBuilder();
                    v3_4.append("点击执行失败: ");
                    v3_4.append(v0_9);
                    com.yunke.util.j.c(v1_2, v3_4.toString());
                    if (p21) {
                        com.yunke.helper.ui.windows.Windows.a.d0(1);
                    }
                    return 0;
                } catch (com.yunke.helper.ui.windows.Windows v0_7) {
                    if (p21) {
                        com.yunke.helper.ui.windows.Windows.a.d0(1);
                    }
                    throw v0_7;
                }
                if (p20 == null) {
                } else {
                    this.saveAiClickPointToList(p20, v11_1, v12_2);
                }
                com.yunke.util.j.a(v9_2.n(), "点击执行成功");
                if (p21) {
                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                }
                return 1;
            } else {
                com.yunke.helper.ui.windows.Windows v1_6 = com.yunke.helper.script.Script.a.n();
                if (v0_26 != null) {
                    v3_0 = v0_26.getBbox();
                }
                com.yunke.helper.ui.windows.Windows v0_17 = new StringBuilder();
                v0_17.append("坐标数据格式错误: ");
                v0_17.append(v3_0);
                com.yunke.util.j.c(v1_6, v0_17.toString());
                return 0;
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "AI识别结果为空，无法执行点击");
            return 0;
        }
    }

    static synthetic boolean performClickFromAiResult$default(com.yunke.helper.script.aiimg.ByAi p6, java.util.List p7, com.yunke.helper.ui.UiTestActivity$ClickStrategy p8, String p9, boolean p10, boolean p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.b;
        }
        if ((p12 & 4) != 0) {
            p9 = 0;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = 1;
        }
        return p6.performClickFromAiResult(p7, p8, p9, p10, p11);
    }

    private final void saveAiClickPointToList(String p7, int p8, int p9)
    {
        String v3_0;
        StringBuilder v2_2 = com.yunke.common.utils.b0.h("key_ai_click_point_list", "");
        if (v2_2 == null) {
            v3_0 = new org.json.JSONObject();
        } else {
            if (v2_2.length() != 0) {
                v3_0 = new org.json.JSONObject(v2_2);
            } else {
            }
        }
        StringBuilder v2_1 = com.blankj.utilcode.util.g1.i();
        int v4 = com.blankj.utilcode.util.g1.g();
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append(p8);
        v5_1.append(",");
        v5_1.append(p9);
        v5_1.append(",");
        v5_1.append(v2_1);
        v5_1.append(",");
        v5_1.append(v4);
        v3_0.put(p7, v5_1.toString());
        com.yunke.common.utils.b0.s("key_ai_click_point_list", v3_0.toString());
        String v0_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_6 = new StringBuilder();
        v2_6.append("AI点击坐标已缓存：key=");
        v2_6.append(p7);
        v2_6.append("，坐标=(");
        v2_6.append(p8);
        v2_6.append(",");
        v2_6.append(p9);
        v2_6.append(")");
        com.yunke.util.j.a(v0_3, v2_6.toString());
        return;
    }

    private final Object tryFindByAiImage(String p1, android.content.Context p2, com.yunke.repository.model.ScreenQueryRegion p3, boolean p4, boolean p5, boolean p6, String p7, com.yunke.rpa.ai.TextMatchMode p8, com.yunke.helper.ui.UiTestActivity$ClickStrategy p9, String p10, boolean p11, boolean p12, kotlin.coroutines.Continuation p13)
    {
        return this.getAiImgBase(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    static synthetic Object tryFindByAiImage$default(com.yunke.helper.script.aiimg.ByAi p16, String p17, android.content.Context p18, com.yunke.repository.model.ScreenQueryRegion p19, boolean p20, boolean p21, boolean p22, String p23, com.yunke.rpa.ai.TextMatchMode p24, com.yunke.helper.ui.UiTestActivity$ClickStrategy p25, String p26, boolean p27, boolean p28, kotlin.coroutines.Continuation p29, int p30, Object p31)
    {
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v11;
        if ((p30 & 256) == 0) {
            v11 = p25;
        } else {
            v11 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.b;
        }
        String v12;
        if ((p30 & 512) == 0) {
            v12 = p26;
        } else {
            v12 = 0;
        }
        boolean v13;
        if ((p30 & 1024) == 0) {
            v13 = p27;
        } else {
            v13 = 0;
        }
        boolean v14;
        if ((p30 & 2048) == 0) {
            v14 = p28;
        } else {
            v14 = 1;
        }
        return p16.tryFindByAiImage(p17, p18, p19, p20, p21, p22, p23, p24, v11, v12, v13, v14, p29);
    }

    private final Object tryFindByAiImageAndReturnString(String p15, android.content.Context p16, com.yunke.repository.model.ScreenQueryRegion p17, boolean p18, boolean p19, String p20, com.yunke.rpa.ai.TextMatchMode p21, kotlin.coroutines.Continuation p22)
    {
        String v1_3;
        String v2_0 = p15;
        if (!(p22 instanceof com.yunke.helper.script.aiimg.ByAi$tryFindByAiImageAndReturnString$1)) {
            v1_3 = new com.yunke.helper.script.aiimg.ByAi$tryFindByAiImageAndReturnString$1(this, p22);
        } else {
            v1_3 = ((com.yunke.helper.script.aiimg.ByAi$tryFindByAiImageAndReturnString$1) p22);
            StringBuilder v3_10 = ((com.yunke.helper.script.aiimg.ByAi$tryFindByAiImageAndReturnString$1) p22).label;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aiimg.ByAi$tryFindByAiImageAndReturnString$1) p22).label = (v3_10 - -2147483648);
            }
        }
        String v1_19;
        com.yunke.helper.script.aiimg.ByAi$tryFindByAiImageAndReturnString$1 v9 = v1_3;
        Exception v0_9 = v9.result;
        Object v10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_12 = v9.label;
        try {
            if (v1_12 == null) {
                kotlin.ResultKt.throwOnFailure(v0_9);
                String v4_1;
                Exception v0_16 = com.yunke.helper.script.Script.a.n();
                String v1_14 = "关闭";
                if (!p18) {
                    v4_1 = "关闭";
                } else {
                    v4_1 = "开启";
                }
                if (p19) {
                    v1_14 = "开启";
                }
                StringBuilder v3_8;
                if (p20.length() != 0) {
                    v3_8 = p20;
                } else {
                    v3_8 = "无(文字搜索)";
                }
                boolean v5_1 = new StringBuilder();
                v5_1.append("使用AI图像识别查找文字并返回内容：");
                v5_1.append(p15);
                v5_1.append("，弹窗检测：");
                v5_1.append(v4_1);
                v5_1.append("，弹窗优先：");
                v5_1.append(v1_14);
                v5_1.append("，AI描述：");
                v5_1.append(v3_8);
                com.yunke.util.j.a(v0_16, v5_1.toString());
                Exception v0_18 = new com.yunke.helper.script.aiimg.ByAi$tryFindByAiImageAndReturnString$result$1(p16, p15, p17, p18, p19, p20, p21, 0);
                v9.L$0 = p15;
                v9.label = 1;
                v0_9 = kotlinx.coroutines.TimeoutKt.withTimeout(15000, v0_18, v9);
                if (v0_9 != v10) {
                    v1_19 = p15;
                    Exception v0_22 = ((java.util.List) v0_9);
                    if (v0_22 != null) {
                        if (!v0_22.isEmpty()) {
                            String v1_5;
                            Exception v0_5 = ((com.yunke.repository.model.TextNetItemModel) v0_22.get(0));
                            if (v0_5 == null) {
                                v1_5 = 0;
                            } else {
                                v1_5 = v0_5.getContent();
                            }
                            if (v1_5 == null) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "AI图像识别结果内容为空");
                                return 0;
                            } else {
                                String v1_8 = com.yunke.helper.script.Script.a.n();
                                String v2_3 = v0_5.getContent();
                                StringBuilder v3_3 = new StringBuilder();
                                v3_3.append("AI图像识别找到内容：");
                                v3_3.append(v2_3);
                                com.yunke.util.j.a(v1_8, v3_3.toString());
                                return v0_5.getContent();
                            }
                        } else {
                        }
                    }
                    Exception v0_11 = com.yunke.helper.script.Script.a.n();
                    String v2_6 = new StringBuilder();
                    v2_6.append("AI图像识别未找到文字：");
                    v2_6.append(v1_19);
                    com.yunke.util.j.a(v0_11, v2_6.toString());
                    return 0;
                } else {
                    return v10;
                }
            } else {
                if (v1_12 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_19 = ((String) v9.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_9);
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            v2_0 = v1_19;
            Exception v0_3 = com.yunke.helper.script.Script.a.n();
            String v1_2 = new StringBuilder();
            v1_2.append("AI图像识别超时：");
            v1_2.append(v2_0);
            v1_2.append("，超时时间15秒");
            com.yunke.util.j.c(v0_3, v1_2.toString());
            return 0;
        } catch (Exception v0_19) {
            v2_0 = v1_19;
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            v0_3 = com.yunke.helper.script.Script.a.n();
            v1_2 = new StringBuilder();
            v1_2.append("AI图像识别超时：");
            v1_2.append(v2_0);
            v1_2.append("，超时时间15秒");
            com.yunke.util.j.c(v0_3, v1_2.toString());
            return 0;
        }
        String v1_23 = com.yunke.helper.script.Script.a.n();
        Exception v0_23 = v0_19.getMessage();
        StringBuilder v3_13 = new StringBuilder();
        v3_13.append("AI图像识别异常：");
        v3_13.append(v2_0);
        v3_13.append("，异常信息：");
        v3_13.append(v0_23);
        com.yunke.util.j.c(v1_23, v3_13.toString());
        return 0;
    }

    private final Object tryFindByClass(String p20, String p21, boolean p22, long p23, boolean p25, com.yunke.rpa.uni.UiObject p26, boolean p27, com.yunke.rpa.ai.TextMatchMode p28, com.yunke.repository.model.ScreenQueryRegion p29, boolean p30, boolean p31, kotlin.coroutines.Continuation p32)
    {
        com.yunke.helper.script.aiimg.ByAi$tryFindByClass$1 v6_1;
        int v2_1 = p26;
        String v3_5 = p27;
        if (!(p32 instanceof com.yunke.helper.script.aiimg.ByAi$tryFindByClass$1)) {
            v6_1 = new com.yunke.helper.script.aiimg.ByAi$tryFindByClass$1(this, p32);
        } else {
            v6_1 = ((com.yunke.helper.script.aiimg.ByAi$tryFindByClass$1) p32);
            Object v7_0 = ((com.yunke.helper.script.aiimg.ByAi$tryFindByClass$1) p32).label;
            if ((v7_0 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aiimg.ByAi$tryFindByClass$1) p32).label = (v7_0 - -2147483648);
            }
        }
        try {
            int v8_5;
            Object v1_1;
            long v14_1;
            int v5_0;
            long v14_2;
            String v12_2;
            String v3_0;
            String v12_3;
            String v0_5;
            com.yunke.helper.script.aiimg.ByAi v16;
            Object v1_6;
            int v5_5;
            int v4_0;
            int v4_1;
            String v0_9;
            int v2_0;
            int v2_2;
            String v0_10;
            boolean v15;
            String v11_1;
            int v8_3;
            int v8_4;
            int v5_1 = v6_1.result;
            Object v7_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String v12_7 = 0;
            switch (v6_1.label) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v5_1);
                    int v5_22 = com.yunke.helper.script.Script.a.n();
                    if (p26 != 0) {
                        v12_7 = 1;
                    }
                    int v8_15 = p29.getDescription();
                    String v11_5 = new StringBuilder();
                    v11_5.append("第一步：使用 By.clazz 查找元素：");
                    v11_5.append(p20);
                    v11_5.append("，父节点：");
                    v11_5.append(v12_7);
                    v11_5.append("，点击父控件：");
                    v11_5.append(p27);
                    v11_5.append("，文本匹配：");
                    v11_5.append(p28);
                    v11_5.append("，查询区域：");
                    v11_5.append(v8_15);
                    com.yunke.util.j.a(v5_22, v11_5.toString());
                    v6_1.L$0 = this;
                    v6_1.L$1 = p20;
                    v5_0 = p21;
                    v6_1.L$2 = p21;
                    v6_1.L$3 = p26;
                    v6_1.L$4 = p28;
                    v6_1.L$5 = p29;
                    v6_1.Z$0 = p22;
                    v12_2 = p23;
                    v6_1.J$0 = p23;
                    v6_1.Z$1 = p25;
                    v6_1.Z$2 = p27;
                    v15 = p30;
                    v6_1.Z$3 = p30;
                    v6_1.Z$4 = p31;
                    v6_1.label = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v6_1) != v7_2) {
                        v16 = this;
                        v0_5 = p20;
                        v1_1 = p29;
                        v8_3 = p22;
                        v11_1 = p28;
                        v4_0 = p25;
                        v14_1 = p31;
                        v6_1.L$0 = v0_5;
                        v6_1.L$1 = v2_1;
                        String v22_1 = v0_5;
                        v6_1.L$2 = 0;
                        v6_1.L$3 = 0;
                        v6_1.L$4 = 0;
                        v6_1.L$5 = 0;
                        v6_1.J$0 = v12_2;
                        v6_1.Z$0 = v4_0;
                        v6_1.Z$1 = v3_5;
                        v6_1.Z$2 = v15;
                        v6_1.Z$3 = v14_1;
                        v6_1.label = 2;
                        int v26_1 = v2_1;
                        com.yunke.helper.script.aiimg.ByAi$tryFindByClass$1 v27_1 = v6_1;
                        v5_1 = v16.buildSelector(v5_0, v22_1, v8_3, v11_1, v1_1, v26_1, v27_1);
                        v8_4 = v26_1;
                        v6_1 = v27_1;
                        if (v5_1 != v7_2) {
                            v2_0 = v15;
                            v12_3 = v22_1;
                            v0_9 = v14_1;
                            v14_2 = v12_2;
                            int v5_2 = ((com.yunke.rpa.uni.BySelector) v5_1);
                            if (v5_2 != 0) {
                                if (v8_4 == 0) {
                                    Object v1_3 = v5_2.w0(1);
                                    v6_1.L$0 = v12_3;
                                    v6_1.L$1 = 0;
                                    v6_1.Z$0 = v4_0;
                                    v6_1.Z$1 = v3_5;
                                    v6_1.Z$2 = v2_0;
                                    v6_1.Z$3 = v0_9;
                                    v6_1.label = 3;
                                    v5_1 = v1_3.l0(v14_2, v6_1);
                                    if (v5_1 != v7_2) {
                                        v8_5 = v12_3;
                                        v5_5 = v4_0;
                                        v4_1 = v3_5;
                                        v3_0 = v2_0;
                                        v2_2 = ((com.yunke.rpa.uni.UiObject) v5_1);
                                        v1_6 = v0_9;
                                        v0_10 = v8_5;
                                        if (v2_2 == 0) {
                                            Object v1_11 = com.yunke.helper.script.Script.a.n();
                                            int v2_4 = new StringBuilder();
                                            v2_4.append("By.clazz 未找到元素：");
                                            v2_4.append(v0_10);
                                            com.yunke.util.j.a(v1_11, v2_4.toString());
                                            return "By.clazz未找到元素";
                                        } else {
                                            int v8_7 = com.yunke.helper.script.Script.a;
                                            String v11_2 = v8_7.n();
                                            String v12_5 = new StringBuilder();
                                            v12_5.append("通过 By.clazz 找到元素：");
                                            v12_5.append(v0_10);
                                            com.yunke.util.j.a(v11_2, v12_5.toString());
                                            if (v5_5 != 0) {
                                                if (v4_1 == 0) {
                                                    String v3_2 = v1_6;
                                                    Object v1_12 = v2_2;
                                                    int v2_5 = v3_0;
                                                    if ((!v1_12.isClickable()) || (!v1_12.isEnabled())) {
                                                        v6_1.L$0 = v0_10;
                                                        v6_1.L$1 = 0;
                                                        v6_1.label = 6;
                                                        if (com.yunke.rpa.uni.UiObject.C(v1_12, v2_5, v3_2, 0, v6_1, 4, 0) != v7_2) {
                                                            Object v1_15 = com.yunke.helper.script.Script.a.n();
                                                            int v2_7 = new StringBuilder();
                                                            v2_7.append("By.clazz 模拟点击成功：");
                                                            v2_7.append(v0_10);
                                                            com.yunke.util.j.a(v1_15, v2_7.toString());
                                                            return "";
                                                        } else {
                                                            return v7_2;
                                                        }
                                                    } else {
                                                        if (!v1_12.t(v2_5, v3_2)) {
                                                            Object v1_17 = v8_7.n();
                                                            int v2_9 = new StringBuilder();
                                                            v2_9.append("By.clazz 点击失败：");
                                                            v2_9.append(v0_10);
                                                            com.yunke.util.j.a(v1_17, v2_9.toString());
                                                            return "By.clazz点击失败";
                                                        } else {
                                                            Object v1_18 = v8_7.n();
                                                            int v2_11 = new StringBuilder();
                                                            v2_11.append("By.clazz 点击成功：");
                                                            v2_11.append(v0_10);
                                                            com.yunke.util.j.a(v1_18, v2_11.toString());
                                                            return "";
                                                        }
                                                    }
                                                } else {
                                                    int v4_6 = v2_2.u0();
                                                    if ((v4_6 == 0) || ((!v4_6.isClickable()) || (!v4_6.isEnabled()))) {
                                                        String v3_7 = v1_6;
                                                        Object v1_19 = v3_0;
                                                        int v4_7 = v8_7.n();
                                                        int v5_11 = new StringBuilder();
                                                        v5_11.append("By.clazz 父控件不可点击，尝试点击目标元素：");
                                                        v5_11.append(v0_10);
                                                        com.yunke.util.j.a(v4_7, v5_11.toString());
                                                        v6_1.L$0 = v0_10;
                                                        v6_1.L$1 = 0;
                                                        v6_1.label = 5;
                                                        if (com.yunke.rpa.uni.UiObject.C(v2_2, v1_19, v3_7, 0, v6_1, 4, 0) != v7_2) {
                                                            Object v1_22 = com.yunke.helper.script.Script.a.n();
                                                            int v2_13 = new StringBuilder();
                                                            v2_13.append("By.clazz 模拟点击目标元素成功：");
                                                            v2_13.append(v0_10);
                                                            com.yunke.util.j.a(v1_22, v2_13.toString());
                                                            return "";
                                                        } else {
                                                            return v7_2;
                                                        }
                                                    } else {
                                                        if (!v4_6.t(v3_0, v1_6)) {
                                                            int v2_15 = v8_7.n();
                                                            int v5_16 = new StringBuilder();
                                                            v5_16.append("By.clazz 点击父控件失败，尝试点击目标元素：");
                                                            v5_16.append(v0_10);
                                                            com.yunke.util.j.a(v2_15, v5_16.toString());
                                                            v6_1.L$0 = v0_10;
                                                            v6_1.L$1 = 0;
                                                            v6_1.label = 4;
                                                            if (com.yunke.rpa.uni.UiObject.C(v4_6, v3_0, v1_6, 0, v6_1, 4, 0) != v7_2) {
                                                                Object v1_25 = com.yunke.helper.script.Script.a.n();
                                                                int v2_19 = new StringBuilder();
                                                                v2_19.append("By.clazz 模拟点击目标元素成功：");
                                                                v2_19.append(v0_10);
                                                                com.yunke.util.j.a(v1_25, v2_19.toString());
                                                                return "";
                                                            } else {
                                                                return v7_2;
                                                            }
                                                        } else {
                                                            Object v1_26 = v8_7.n();
                                                            int v2_21 = new StringBuilder();
                                                            v2_21.append("By.clazz 点击父控件成功：");
                                                            v2_21.append(v0_10);
                                                            com.yunke.util.j.a(v1_26, v2_21.toString());
                                                            return "";
                                                        }
                                                    }
                                                }
                                            } else {
                                                Object v1_27 = v8_7.n();
                                                int v2_23 = new StringBuilder();
                                                v2_23.append("By.clazz 找到元素且无需点击：");
                                                v2_23.append(v0_10);
                                                com.yunke.util.j.a(v1_27, v2_23.toString());
                                                return "";
                                            }
                                        }
                                    } else {
                                        return v7_2;
                                    }
                                } else {
                                    v5_5 = v4_0;
                                    v4_1 = v3_5;
                                    v3_0 = v2_0;
                                    v2_2 = v8_4.N(v5_2.w0(1));
                                    v1_6 = v0_9;
                                    v0_10 = v12_3;
                                }
                            } else {
                                return "没有找到节点";
                            }
                        } else {
                            return v7_2;
                        }
                    } else {
                        return v7_2;
                    }
                case 1:
                    int v2_28 = v6_1.Z$3;
                    v3_5 = v6_1.Z$2;
                    v4_0 = v6_1.Z$1;
                    long v14_3 = v6_1.J$0;
                    v8_3 = v6_1.Z$0;
                    String v12_10 = ((com.yunke.repository.model.ScreenQueryRegion) v6_1.L$5);
                    v11_1 = ((com.yunke.rpa.ai.TextMatchMode) v6_1.L$4);
                    String v13_2 = ((com.yunke.rpa.uni.UiObject) v6_1.L$3);
                    int v20_5 = v6_1.Z$4;
                    String v21_5 = ((String) v6_1.L$2);
                    String v22_5 = ((String) v6_1.L$1);
                    String v0_36 = ((com.yunke.helper.script.aiimg.ByAi) v6_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v5_1);
                    v5_0 = v21_5;
                    v16 = v0_36;
                    v1_1 = v12_10;
                    v0_5 = v22_5;
                    v14_1 = v20_5;
                    v15 = v2_28;
                    v2_1 = v13_2;
                    v12_2 = v14_3;
                    break;
                case 2:
                    v0_9 = v6_1.Z$3;
                    v2_0 = v6_1.Z$2;
                    v3_5 = v6_1.Z$1;
                    v4_0 = v6_1.Z$0;
                    v14_2 = v6_1.J$0;
                    v8_4 = ((com.yunke.rpa.uni.UiObject) v6_1.L$1);
                    v12_3 = ((String) v6_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v5_1);
                    break;
                case 3:
                    v0_9 = v6_1.Z$3;
                    v2_0 = v6_1.Z$2;
                    v3_5 = v6_1.Z$1;
                    v4_0 = v6_1.Z$0;
                    v8_5 = ((String) v6_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v5_1);
                    break;
                case 4:
                    v0_10 = ((String) v6_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v5_1);
                    v1_25 = com.yunke.helper.script.Script.a.n();
                    v2_19 = new StringBuilder();
                    v2_19.append("By.clazz 模拟点击目标元素成功：");
                    v2_19.append(v0_10);
                    com.yunke.util.j.a(v1_25, v2_19.toString());
                    return "";
                case 5:
                    v0_10 = ((String) v6_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v5_1);
                    v1_22 = com.yunke.helper.script.Script.a.n();
                    v2_13 = new StringBuilder();
                    v2_13.append("By.clazz 模拟点击目标元素成功：");
                    v2_13.append(v0_10);
                    com.yunke.util.j.a(v1_22, v2_13.toString());
                    return "";
                case 6:
                    v0_10 = ((String) v6_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v5_1);
                    v1_15 = com.yunke.helper.script.Script.a.n();
                    v2_7 = new StringBuilder();
                    v2_7.append("By.clazz 模拟点击成功：");
                    v2_7.append(v0_10);
                    com.yunke.util.j.a(v1_15, v2_7.toString());
                    return "";
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (String v0_25) {
        }
        Object v1_29 = com.yunke.helper.script.Script.a.n();
        int v2_24 = v0_25.getMessage();
        String v3_11 = new StringBuilder();
        v3_11.append("By.clazz 查找异常：");
        v3_11.append(v2_24);
        com.yunke.util.j.c(v1_29, v3_11.toString());
        String v0_26 = v0_25.getMessage();
        Object v1_31 = new StringBuilder();
        v1_31.append("By.clazz查找异常：");
        v1_31.append(v0_26);
        return v1_31.toString();
    }

    static synthetic Object tryFindByClass$default(com.yunke.helper.script.aiimg.ByAi p16, String p17, String p18, boolean p19, long p20, boolean p22, com.yunke.rpa.uni.UiObject p23, boolean p24, com.yunke.rpa.ai.TextMatchMode p25, com.yunke.repository.model.ScreenQueryRegion p26, boolean p27, boolean p28, kotlin.coroutines.Continuation p29, int p30, Object p31)
    {
        com.yunke.rpa.uni.UiObject v9;
        if ((p30 & 32) == 0) {
            v9 = p23;
        } else {
            v9 = 0;
        }
        boolean v10;
        if ((p30 & 64) == 0) {
            v10 = p24;
        } else {
            v10 = 0;
        }
        com.yunke.rpa.ai.TextMatchMode v11;
        if ((p30 & 128) == 0) {
            v11 = p25;
        } else {
            v11 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        com.yunke.repository.model.ScreenQueryRegion v12;
        if ((p30 & 256) == 0) {
            v12 = p26;
        } else {
            v12 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v13;
        if ((p30 & 512) == 0) {
            v13 = p27;
        } else {
            v13 = 1;
        }
        String v4;
        boolean v14;
        boolean v8;
        boolean v5;
        com.yunke.helper.script.aiimg.ByAi v2_0;
        String v3;
        kotlin.coroutines.Continuation v15;
        long v6;
        if ((p30 & 1024) == 0) {
            v14 = p28;
            v2_0 = p16;
            v3 = p17;
            v4 = p18;
            v5 = p19;
            v6 = p20;
            v8 = p22;
            v15 = p29;
        } else {
            v14 = 0;
            v3 = p17;
            v4 = p18;
            v5 = p19;
            v6 = p20;
            v8 = p22;
            v15 = p29;
            v2_0 = p16;
        }
        return v2_0.tryFindByClass(v3, v4, v5, v6, v8, v9, v10, v11, v12, v13, v14, v15);
    }

    private final Object tryFindByClassAndReturnString(String p19, String p20, boolean p21, long p22, com.yunke.rpa.uni.UiObject p24, com.yunke.rpa.ai.TextMatchMode p25, com.yunke.repository.model.ScreenQueryRegion p26, kotlin.coroutines.Continuation p27)
    {
        com.yunke.helper.script.aiimg.ByAi$tryFindByClassAndReturnString$1 v5_0;
        String v0_0 = p19;
        if (!(p27 instanceof com.yunke.helper.script.aiimg.ByAi$tryFindByClassAndReturnString$1)) {
            v5_0 = new com.yunke.helper.script.aiimg.ByAi$tryFindByClassAndReturnString$1(this, p27);
        } else {
            v5_0 = ((com.yunke.helper.script.aiimg.ByAi$tryFindByClassAndReturnString$1) p27);
            Object v6_2 = ((com.yunke.helper.script.aiimg.ByAi$tryFindByClassAndReturnString$1) p27).label;
            if ((v6_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aiimg.ByAi$tryFindByClassAndReturnString$1) p27).label = (v6_2 - -2147483648);
            }
        }
        long v8_2;
        String v2_1;
        String v14_0;
        long v8_7;
        int v7_7;
        String v2_0;
        String v0_2;
        String v2_3;
        String v13_3;
        com.yunke.helper.script.aiimg.ByAi v10_3;
        int v7_1;
        String v4_9;
        String v4_0 = v5_0.result;
        Object v6_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v7_4 = v5_0.label;
        long v8_4 = 0;
        try {
            if (v7_4 == 0) {
                kotlin.ResultKt.throwOnFailure(v4_0);
                String v4_6 = com.yunke.helper.script.Script.a.n();
                if (p24 != null) {
                    v8_4 = 1;
                }
                int v7_5 = p26.getDescription();
                int v9_3 = new StringBuilder();
                v9_3.append("使用 By.clazz 查找元素并返回内容：");
                v9_3.append(p19);
                v9_3.append("，父节点：");
                v9_3.append(v8_4);
                v9_3.append("，文本匹配：");
                v9_3.append(p25);
                v9_3.append("，查询区域：");
                v9_3.append(v7_5);
                com.yunke.util.j.a(v4_6, v9_3.toString());
                v5_0.L$0 = this;
                v5_0.L$1 = p19;
                v5_0.L$2 = p20;
                v5_0.L$3 = p24;
                v5_0.L$4 = p25;
                v7_7 = p26;
                v5_0.L$5 = p26;
                v8_7 = p21;
                v5_0.Z$0 = p21;
                v5_0.J$0 = p22;
                v5_0.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v5_0) != v6_1) {
                    v10_3 = this;
                    v13_3 = p24;
                    v14_0 = p20;
                    v4_9 = p25;
                    v2_0 = p22;
                    v5_0.L$0 = v0_0;
                    v5_0.L$1 = v13_3;
                    v5_0.L$2 = 0;
                    v5_0.L$3 = 0;
                    v5_0.L$4 = 0;
                    v5_0.L$5 = 0;
                    v5_0.Z$0 = v8_7;
                    v5_0.J$0 = v2_0;
                    v5_0.label = 2;
                    IllegalStateException v21_1 = v0_0;
                    com.yunke.helper.script.aiimg.ByAi$tryFindByClassAndReturnString$1 v26_1 = v5_0;
                    boolean v22_1 = v8_7;
                    long v25_1 = v13_3;
                    v4_0 = v10_3.buildSelector(v14_0, v21_1, v22_1, v4_9, v7_7, v25_1, v26_1);
                    v7_1 = v25_1;
                    v5_0 = v26_1;
                    if (v4_0 != v6_1) {
                        v8_2 = v21_1;
                        v0_2 = v22_1;
                        String v4_1 = ((com.yunke.rpa.uni.BySelector) v4_0);
                        if (v4_1 != null) {
                            if (v7_1 == 0) {
                                String v4_2 = v4_1.w0(1);
                                v5_0.L$0 = v8_2;
                                v5_0.L$1 = 0;
                                v5_0.Z$0 = v0_2;
                                v5_0.label = 3;
                                v4_0 = v4_2.l0(v2_0, v5_0);
                                if (v4_0 != v6_1) {
                                    v2_1 = v8_2;
                                    v8_2 = v2_1;
                                    v2_3 = ((com.yunke.rpa.uni.UiObject) v4_0);
                                } else {
                                    return v6_1;
                                }
                            } else {
                                v2_3 = v7_1.N(v4_1.w0(1));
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
                    v2_0 = v5_0.J$0;
                    String v0_14 = v5_0.Z$0;
                    v7_7 = ((com.yunke.repository.model.ScreenQueryRegion) v5_0.L$5);
                    long v8_9 = ((com.yunke.rpa.ai.TextMatchMode) v5_0.L$4);
                    v13_3 = ((com.yunke.rpa.uni.UiObject) v5_0.L$3);
                    v14_0 = ((String) v5_0.L$2);
                    int v15_3 = ((String) v5_0.L$1);
                    int v9_5 = ((com.yunke.helper.script.aiimg.ByAi) v5_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v4_0);
                    v4_9 = v8_9;
                    v10_3 = v9_5;
                    v8_7 = v0_14;
                    v0_0 = v15_3;
                } else {
                    if (v7_4 == 2) {
                        v2_0 = v5_0.J$0;
                        v0_2 = v5_0.Z$0;
                        v7_1 = ((com.yunke.rpa.uni.UiObject) v5_0.L$1);
                        v8_2 = ((String) v5_0.L$0);
                        kotlin.ResultKt.throwOnFailure(v4_0);
                    } else {
                        if (v7_4 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_2 = v5_0.Z$0;
                            v2_1 = ((String) v5_0.L$0);
                            kotlin.ResultKt.throwOnFailure(v4_0);
                        }
                    }
                }
            }
        } catch (String v0_11) {
            String v2_15 = com.yunke.helper.script.Script.a.n();
            String v0_12 = v0_11.getMessage();
            String v3_7 = new StringBuilder();
            v3_7.append("By.clazz 查找并返回内容异常：");
            v3_7.append(v0_12);
            com.yunke.util.j.c(v2_15, v3_7.toString());
            return 0;
        }
        if (v2_3 == null) {
            String v0_6 = com.yunke.helper.script.Script.a.n();
            String v2_7 = new StringBuilder();
            v2_7.append("By.clazz 未找到元素：");
            v2_7.append(v8_2);
            com.yunke.util.j.a(v0_6, v2_7.toString());
            return 0;
        } else {
            String v0_7;
            if (v0_2 == null) {
                v0_7 = v2_3.F();
            } else {
                String v0_8 = v2_3.getText();
                if (v0_8 == null) {
                    v0_7 = 0;
                } else {
                    v0_7 = v0_8.toString();
                }
            }
            if (android.text.TextUtils.isEmpty(v0_7)) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "By.clazz 找到元素但内容为空");
                return 0;
            } else {
                String v2_12 = com.yunke.helper.script.Script.a.n();
                String v3_4 = new StringBuilder();
                v3_4.append("By.clazz 找到元素并获取到内容：");
                v3_4.append(v0_7);
                com.yunke.util.j.a(v2_12, v3_4.toString());
                return v0_7;
            }
        }
    }

    static synthetic Object tryFindByClassAndReturnString$default(com.yunke.helper.script.aiimg.ByAi p11, String p12, String p13, boolean p14, long p15, com.yunke.rpa.uni.UiObject p17, com.yunke.rpa.ai.TextMatchMode p18, com.yunke.repository.model.ScreenQueryRegion p19, kotlin.coroutines.Continuation p20, int p21, Object p22)
    {
        com.yunke.rpa.uni.UiObject v7;
        if ((p21 & 16) == 0) {
            v7 = p17;
        } else {
            v7 = 0;
        }
        com.yunke.rpa.ai.TextMatchMode v8;
        if ((p21 & 32) == 0) {
            v8 = p18;
        } else {
            v8 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        com.yunke.repository.model.ScreenQueryRegion v9;
        if ((p21 & 64) == 0) {
            v9 = p19;
        } else {
            v9 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        return p11.tryFindByClassAndReturnString(p12, p13, p14, p15, v7, v8, v9, p20);
    }

    private final Object tryFindByClassForVerify(String p19, String p20, boolean p21, long p22, boolean p24, com.yunke.rpa.uni.UiObject p25, boolean p26, com.yunke.rpa.ai.TextMatchMode p27, com.yunke.repository.model.ScreenQueryRegion p28, boolean p29, boolean p30, kotlin.coroutines.Continuation p31)
    {
        StringBuilder v2_3;
        int v4_2;
        if (!(p31 instanceof com.yunke.helper.script.aiimg.ByAi$tryFindByClassForVerify$1)) {
            v4_2 = this;
            v2_3 = new com.yunke.helper.script.aiimg.ByAi$tryFindByClassForVerify$1(this, p31);
        } else {
            v2_3 = ((com.yunke.helper.script.aiimg.ByAi$tryFindByClassForVerify$1) p31);
            int v4_20 = ((com.yunke.helper.script.aiimg.ByAi$tryFindByClassForVerify$1) p31).label;
            if ((v4_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aiimg.ByAi$tryFindByClassForVerify$1) p31).label = (v4_20 - -2147483648);
                v4_2 = this;
            }
        }
        Object v1_5;
        int v5_0;
        String v3_2;
        String v0_0;
        StringBuilder v2_2;
        com.yunke.rpa.uni.UiObject v7_1;
        String v14_0;
        long v11_3;
        String v0_2;
        int v4_1;
        String v3_1;
        StringBuilder v2_1;
        String v13_2;
        int v6_1;
        com.yunke.helper.script.aiimg.ByAi$tryFindByClassForVerify$1 v8 = v2_3;
        Object v1_2 = v8.result;
        Object v9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_11 = v8.label;
        int v5_12 = 0;
        try {
            if (v2_11 == null) {
                kotlin.ResultKt.throwOnFailure(v1_2);
                Object v1_32 = com.yunke.helper.script.Script.a.n();
                if (p25 != 0) {
                    v5_12 = 1;
                }
                StringBuilder v2_27 = p28.getDescription();
                long v11_2 = new StringBuilder();
                v11_2.append("验证步骤：使用 By.clazz 查找元素：");
                v11_2.append(p19);
                v11_2.append("，父节点：");
                v11_2.append(v5_12);
                v11_2.append("，点击父控件：");
                v11_2.append(p26);
                v11_2.append("，文本匹配：");
                v11_2.append(p27);
                v11_2.append("，查询区域：");
                v11_2.append(v2_27);
                com.yunke.util.j.a(v1_32, v11_2.toString());
                v8.L$0 = p19;
                v8.L$1 = p25;
                v11_3 = p22;
                v8.J$0 = p22;
                v8.Z$0 = p24;
                v8.Z$1 = p26;
                v8.Z$2 = p29;
                v8.Z$3 = p30;
                v8.label = 1;
                v14_0 = 1;
                StringBuilder v2_32 = v4_2.buildSelector(p20, p19, p21, p27, p28, p25, v8);
                if (v2_32 != v9) {
                    v7_1 = p25;
                    v3_2 = p26;
                    v1_2 = v2_32;
                    v5_0 = p24;
                    v13_2 = p19;
                    v2_2 = p29;
                    v0_2 = p30;
                    Object v1_0 = ((com.yunke.rpa.uni.BySelector) v1_2);
                    if (v1_0 != null) {
                        if (v7_1 == null) {
                            Object v1_1 = v1_0.w0(v14_0);
                            v8.L$0 = v13_2;
                            v8.L$1 = 0;
                            v8.Z$0 = v5_0;
                            v8.Z$1 = v3_2;
                            v8.Z$2 = v2_2;
                            v8.Z$3 = v0_2;
                            v8.label = 2;
                            v1_2 = v1_1.l0(v11_3, v8);
                            if (v1_2 != v9) {
                                v6_1 = v13_2;
                                v4_1 = v3_2;
                                v3_1 = v2_2;
                                v2_1 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                v1_5 = v0_2;
                                v0_0 = v6_1;
                                if (v2_1 == null) {
                                    Object v1_8 = com.yunke.helper.script.Script.a.n();
                                    StringBuilder v2_5 = new StringBuilder();
                                    v2_5.append("验证失败：By.clazz 未找到元素：");
                                    v2_5.append(v0_0);
                                    com.yunke.util.j.a(v1_8, v2_5.toString());
                                    return "验证失败：By.clazz未找到元素";
                                } else {
                                    if (v5_0 != 0) {
                                        if (v4_1 == 0) {
                                            String v3_4 = v1_5;
                                            Object v1_9 = v2_1;
                                            StringBuilder v2_6 = v3_1;
                                            if ((!v1_9.isClickable()) || (!v1_9.isEnabled())) {
                                                v8.L$0 = v0_0;
                                                v8.L$1 = 0;
                                                v8.label = 5;
                                                if (com.yunke.rpa.uni.UiObject.C(v1_9, v2_6, v3_4, 0, v8, 4, 0) == v9) {
                                                    return v9;
                                                }
                                            } else {
                                                if (!v1_9.t(v2_6, v3_4)) {
                                                    Object v1_13 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v2_8 = new StringBuilder();
                                                    v2_8.append("By.clazz 点击失败1：");
                                                    v2_8.append(v0_0);
                                                    com.yunke.util.j.a(v1_13, v2_8.toString());
                                                    return "By.clazz点击失败";
                                                } else {
                                                    Object v1_15 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v2_10 = new StringBuilder();
                                                    v2_10.append("By.clazz 点击成功1：");
                                                    v2_10.append(v0_0);
                                                    com.yunke.util.j.a(v1_15, v2_10.toString());
                                                    return "";
                                                }
                                            }
                                        } else {
                                            int v4_8 = v2_1.u0();
                                            if ((v4_8 == 0) || ((!v4_8.isClickable()) || (!v4_8.isEnabled()))) {
                                                String v3_7 = v1_5;
                                                Object v1_16 = v2_1;
                                                StringBuilder v2_12 = v3_1;
                                                int v4_10 = com.yunke.helper.script.Script.a.n();
                                                int v5_5 = new StringBuilder();
                                                v5_5.append("验证步骤：By.clazz 父控件不可点击，尝试点击目标元素：");
                                                v5_5.append(v0_0);
                                                com.yunke.util.j.a(v4_10, v5_5.toString());
                                                v8.L$0 = v0_0;
                                                v8.L$1 = 0;
                                                v8.label = 4;
                                                if (com.yunke.rpa.uni.UiObject.C(v1_16, v2_12, v3_7, 0, v8, 4, 0) != v9) {
                                                    Object v1_27 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v2_20 = new StringBuilder();
                                                    v2_20.append("验证步骤：By.clazz 模拟点击目标元素成功：");
                                                    v2_20.append(v0_0);
                                                    com.yunke.util.j.a(v1_27, v2_20.toString());
                                                    return "";
                                                } else {
                                                    return v9;
                                                }
                                            } else {
                                                if (!v4_8.t(v3_1, v1_5)) {
                                                    int v4_15 = com.yunke.helper.script.Script.a.n();
                                                    int v5_9 = new StringBuilder();
                                                    v5_9.append("验证步骤：By.clazz 点击父控件失败，尝试点击目标元素：");
                                                    v5_9.append(v0_0);
                                                    com.yunke.util.j.a(v4_15, v5_9.toString());
                                                    v8.L$0 = v0_0;
                                                    v8.L$1 = 0;
                                                    v8.label = 3;
                                                    if (com.yunke.rpa.uni.UiObject.C(v2_1, v3_1, v1_5, 0, v8, 4, 0) != v9) {
                                                        Object v1_25 = com.yunke.helper.script.Script.a.n();
                                                        StringBuilder v2_18 = new StringBuilder();
                                                        v2_18.append("验证步骤：By.clazz 模拟点击目标元素成功：");
                                                        v2_18.append(v0_0);
                                                        com.yunke.util.j.a(v1_25, v2_18.toString());
                                                        return "";
                                                    } else {
                                                        return v9;
                                                    }
                                                } else {
                                                    Object v1_20 = com.yunke.helper.script.Script.a.n();
                                                    StringBuilder v2_14 = new StringBuilder();
                                                    v2_14.append("验证步骤：By.clazz 点击父控件成功：");
                                                    v2_14.append(v0_0);
                                                    com.yunke.util.j.a(v1_20, v2_14.toString());
                                                    return "";
                                                }
                                            }
                                        }
                                    } else {
                                        Object v1_23 = com.yunke.helper.script.Script.a.n();
                                        StringBuilder v2_16 = new StringBuilder();
                                        v2_16.append("验证步骤：By.clazz 找到元素且无需点击：");
                                        v2_16.append(v0_0);
                                        com.yunke.util.j.a(v1_23, v2_16.toString());
                                        return "";
                                    }
                                }
                            } else {
                                return v9;
                            }
                        } else {
                            v4_1 = v3_2;
                            v3_1 = v2_2;
                            v2_1 = v7_1.N(v1_0.w0(v14_0));
                            v1_5 = v0_2;
                            v0_0 = v13_2;
                        }
                    } else {
                        return "没有找到节点";
                    }
                } else {
                    return v9;
                }
            } else {
                if (v2_11 == 1) {
                    v0_2 = v8.Z$3;
                    v2_2 = v8.Z$2;
                    v3_2 = v8.Z$1;
                    v5_0 = v8.Z$0;
                    v11_3 = v8.J$0;
                    v7_1 = ((com.yunke.rpa.uni.UiObject) v8.L$1);
                    v13_2 = ((String) v8.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_2);
                    v14_0 = 1;
                } else {
                    if (v2_11 == 2) {
                        v0_2 = v8.Z$3;
                        v2_2 = v8.Z$2;
                        v3_2 = v8.Z$1;
                        v5_0 = v8.Z$0;
                        v6_1 = ((String) v8.L$0);
                        kotlin.ResultKt.throwOnFailure(v1_2);
                    } else {
                        if (v2_11 == 3) {
                            v0_0 = ((String) v8.L$0);
                            kotlin.ResultKt.throwOnFailure(v1_2);
                            v1_25 = com.yunke.helper.script.Script.a.n();
                            v2_18 = new StringBuilder();
                            v2_18.append("验证步骤：By.clazz 模拟点击目标元素成功：");
                            v2_18.append(v0_0);
                            com.yunke.util.j.a(v1_25, v2_18.toString());
                            return "";
                        } else {
                            if (v2_11 == 4) {
                                v0_0 = ((String) v8.L$0);
                                kotlin.ResultKt.throwOnFailure(v1_2);
                                v1_27 = com.yunke.helper.script.Script.a.n();
                                v2_20 = new StringBuilder();
                                v2_20.append("验证步骤：By.clazz 模拟点击目标元素成功：");
                                v2_20.append(v0_0);
                                com.yunke.util.j.a(v1_27, v2_20.toString());
                                return "";
                            } else {
                                if (v2_11 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    v0_0 = ((String) v8.L$0);
                                    kotlin.ResultKt.throwOnFailure(v1_2);
                                }
                            }
                        }
                    }
                }
            }
        } catch (String v0_19) {
            Object v1_34 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_23 = v0_19.getMessage();
            String v3_12 = new StringBuilder();
            v3_12.append("验证异常：By.clazz 查找异常：");
            v3_12.append(v2_23);
            com.yunke.util.j.c(v1_34, v3_12.toString());
            String v0_20 = v0_19.getMessage();
            Object v1_36 = new StringBuilder();
            v1_36.append("验证异常：By.clazz查找异常：");
            v1_36.append(v0_20);
            return v1_36.toString();
        }
        Object v1_31 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_22 = new StringBuilder();
        v2_22.append("By.clazz 模拟点击成功：");
        v2_22.append(v0_0);
        com.yunke.util.j.a(v1_31, v2_22.toString());
        return "";
    }

    static synthetic Object tryFindByClassForVerify$default(com.yunke.helper.script.aiimg.ByAi p16, String p17, String p18, boolean p19, long p20, boolean p22, com.yunke.rpa.uni.UiObject p23, boolean p24, com.yunke.rpa.ai.TextMatchMode p25, com.yunke.repository.model.ScreenQueryRegion p26, boolean p27, boolean p28, kotlin.coroutines.Continuation p29, int p30, Object p31)
    {
        com.yunke.rpa.uni.UiObject v9;
        if ((p30 & 32) == 0) {
            v9 = p23;
        } else {
            v9 = 0;
        }
        boolean v10;
        if ((p30 & 64) == 0) {
            v10 = p24;
        } else {
            v10 = 0;
        }
        com.yunke.rpa.ai.TextMatchMode v11;
        if ((p30 & 128) == 0) {
            v11 = p25;
        } else {
            v11 = com.yunke.rpa.ai.TextMatchMode.EQUALS;
        }
        com.yunke.repository.model.ScreenQueryRegion v12;
        if ((p30 & 256) == 0) {
            v12 = p26;
        } else {
            v12 = com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
        }
        boolean v13;
        if ((p30 & 512) == 0) {
            v13 = p27;
        } else {
            v13 = 1;
        }
        boolean v14;
        String v4;
        boolean v8;
        kotlin.coroutines.Continuation v15;
        com.yunke.helper.script.aiimg.ByAi v2_0;
        boolean v5;
        String v3;
        long v6;
        if ((p30 & 1024) == 0) {
            v14 = p28;
            v2_0 = p16;
            v3 = p17;
            v4 = p18;
            v5 = p19;
            v6 = p20;
            v8 = p22;
            v15 = p29;
        } else {
            v14 = 0;
            v3 = p17;
            v4 = p18;
            v5 = p19;
            v6 = p20;
            v8 = p22;
            v15 = p29;
            v2_0 = p16;
        }
        return v2_0.tryFindByClassForVerify(v3, v4, v5, v6, v8, v9, v10, v11, v12, v13, v14, v15);
    }

    public final void basicUsageExample(android.content.Context p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "findStr");
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.aiimg.ByAi$basicUsageExample$1(p9, p8, 0), 3, 0);
        return;
    }

    public final boolean clickEntryAbovePager(String p12, float p13, int p14, boolean p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "pagerClassName");
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        int v3_0 = v2.q(p12).w0(1).P(2000);
        if (v3_0 != 0) {
            int v3_1 = v3_0.l();
            String v13_1 = ((int) (((float) com.blankj.utilcode.util.g1.i()) * p13));
            int v4_5 = (v3_1.top - p14);
            StringBuilder v14_2 = com.yunke.helper.script.Script.a.n();
            String v5_0 = v3_1.left;
            int v6_0 = v3_1.top;
            int v7_0 = v3_1.right;
            int v3_2 = v3_1.bottom;
            int v8_1 = new StringBuilder();
            v8_1.append("ViewPager锚定点击[");
            v8_1.append(p12);
            v8_1.append("]bounds[");
            v8_1.append(v5_0);
            v8_1.append(",");
            v8_1.append(v6_0);
            v8_1.append(",");
            v8_1.append(v7_0);
            v8_1.append(",");
            v8_1.append(v3_2);
            v8_1.append("]，点击(");
            v8_1.append(v13_1);
            v8_1.append(",");
            v8_1.append(v4_5);
            v8_1.append(")");
            com.yunke.util.j.a(v14_2, v8_1.toString());
            com.yunke.rpa.api.By.t0(v2, v13_1, v4_5, p15, 0, 8, 0);
            return 1;
        } else {
            String v13_3 = com.yunke.helper.script.Script.a.n();
            StringBuilder v14_4 = new StringBuilder();
            v14_4.append("ViewPager锚定点击：未找到[");
            v14_4.append(p12);
            v14_4.append("]，放弃点击");
            com.yunke.util.j.a(v13_3, v14_4.toString());
            return 0;
        }
    }

    public final boolean clickSavedAiPoint(String p16, String p17, boolean p18, boolean p19, com.yunke.helper.ui.UiTestActivity$ClickStrategy p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "findStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "page");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "clickStrategy");
        StringBuilder v5_1 = com.yunke.common.utils.b0.h("key_ai_click_point_list", "");
        if (v5_1 != null) {
            if (v5_1.length() != 0) {
                String v7 = new org.json.JSONObject(v5_1).optString(this.buildAiClickPointKey(p16, p17, p18, p19, p20));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "value");
                if (v7.length() != 0) {
                    String v3_6 = kotlin.text.StringsKt.split$default(v7, new String[] {","}), 0, 0, 6, 0);
                    if (v3_6.size() == 4) {
                        int v4_4 = kotlin.text.StringsKt.toIntOrNull(((String) v3_6.get(0)));
                        if (v4_4 != 0) {
                            int v9_1 = v4_4.intValue();
                            StringBuilder v5_5 = kotlin.text.StringsKt.toIntOrNull(((String) v3_6.get(1)));
                            if (v5_5 != null) {
                                int v10_1 = v5_5.intValue();
                                StringBuilder v5_9 = kotlin.text.StringsKt.toIntOrNull(((String) v3_6.get(2)));
                                String v6_4 = com.blankj.utilcode.util.g1.i();
                                if (v5_9 != null) {
                                    if (v5_9.intValue() == v6_4) {
                                        String v3_10 = kotlin.text.StringsKt.toIntOrNull(((String) v3_6.get(3)));
                                        StringBuilder v5_12 = com.blankj.utilcode.util.g1.g();
                                        if (v3_10 != null) {
                                            if (v3_10.intValue() == v5_12) {
                                                String v3_13 = com.yunke.helper.script.Script.a.n();
                                                StringBuilder v5_14 = new StringBuilder();
                                                v5_14.append("使用AI点击坐标缓存直接点击[");
                                                v5_14.append(p16);
                                                v5_14.append("]：(");
                                                v5_14.append(v9_1);
                                                v5_14.append(",");
                                                v5_14.append(v10_1);
                                                v5_14.append(")");
                                                com.yunke.util.j.a(v3_13, v5_14.toString());
                                                com.yunke.rpa.api.By.t0(com.yunke.rpa.api.By.a, v9_1, v10_1, p18, 0, 8, 0);
                                                return 1;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                                String v0_2 = com.yunke.helper.script.Script.a.n();
                                String v1_2 = new StringBuilder();
                                v1_2.append("AI点击坐标缓存分辨率不匹配，放弃点击：");
                                v1_2.append(v7);
                                com.yunke.util.j.a(v0_2, v1_2.toString());
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
            }
        }
        return 0;
    }

    public final String findTextAndReturnString(String p17, String p18, com.yunke.repository.model.ScreenQueryRegion p19, boolean p20, long p21, boolean p23, boolean p24, boolean p25, boolean p26, String p27, com.yunke.rpa.uni.UiObject p28, com.yunke.rpa.ai.TextMatchMode p29)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "findStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "clazz");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "queryRegion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "imageDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "textMatchMode");
        return ((String) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.helper.script.aiimg.ByAi$findTextAndReturnString$1(p17, p18, p19, p20, p21, p23, p24, p25, p26, p27, p28, p29, 0), 1, 0));
    }

    public final Object findTextAndReturnStringSuspend(String p18, String p19, com.yunke.repository.model.ScreenQueryRegion p20, boolean p21, long p22, boolean p24, boolean p25, boolean p26, boolean p27, String p28, com.yunke.rpa.uni.UiObject p29, com.yunke.rpa.ai.TextMatchMode p30, kotlin.coroutines.Continuation p31)
    {
        android.app.Application v2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "mContext");
        return this.findTextAndReturnStringSuspend(v2, p18, p19, p20, p21, p22, p24, p25, p26, p27, p28, p29, p30, p31);
    }

    public final String findTextBase(String p26, String p27, com.yunke.repository.model.ScreenQueryRegion p28, boolean p29, long p30, boolean p32, boolean p33, boolean p34, boolean p35, boolean p36, boolean p37, String p38, com.yunke.rpa.uni.UiObject p39, boolean p40, com.yunke.rpa.ai.TextMatchMode p41, boolean p42, boolean p43, com.yunke.helper.ui.UiTestActivity$ClickStrategy p44, boolean p45, String p46, boolean p47)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "findStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "clazz");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "queryRegion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "imageDescription");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "textMatchMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "clickStrategy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "page");
        return ((String) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.helper.script.aiimg.ByAi$findTextBase$1(p26, p27, p28, p29, p30, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, 0), 1, 0));
    }

    public final Object findTextBaseSuspend(String p27, String p28, com.yunke.repository.model.ScreenQueryRegion p29, boolean p30, long p31, boolean p33, boolean p34, boolean p35, boolean p36, boolean p37, boolean p38, String p39, com.yunke.rpa.uni.UiObject p40, boolean p41, com.yunke.rpa.ai.TextMatchMode p42, boolean p43, boolean p44, com.yunke.helper.ui.UiTestActivity$ClickStrategy p45, boolean p46, String p47, boolean p48, kotlin.coroutines.Continuation p49)
    {
        android.app.Application v2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "mContext");
        return this.findTextBaseSuspend(v2, p27, p28, p29, p30, p31, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49);
    }

    public final Object findTextInScreenSync(android.content.Context p15, String p16, com.yunke.repository.model.ScreenQueryRegion p17, boolean p18, boolean p19, String p20, com.yunke.rpa.ai.TextMatchMode p21, kotlin.coroutines.Continuation p22)
    {
        boolean v2_3;
        String v1_0 = p16;
        if (!(p22 instanceof com.yunke.helper.script.aiimg.ByAi$findTextInScreenSync$1)) {
            v2_3 = new com.yunke.helper.script.aiimg.ByAi$findTextInScreenSync$1(this, p22);
        } else {
            v2_3 = ((com.yunke.helper.script.aiimg.ByAi$findTextInScreenSync$1) p22);
            String v4_12 = ((com.yunke.helper.script.aiimg.ByAi$findTextInScreenSync$1) p22).label;
            if ((v4_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.aiimg.ByAi$findTextInScreenSync$1) p22).label = (v4_12 - -2147483648);
            }
        }
        String v9_0 = v2_3;
        try {
            Object v0_2;
            String v15_1;
            Object v0_1 = v9_0.result;
            Object v11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v9_0.label) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    try {
                        String v10_0;
                        com.yunke.rpa.ai.TextMatchMode v8_1 = com.yunke.login.l0.D().getCompanyCode();
                        Object v0_13 = com.yunke.helper.script.Script.a;
                        boolean v2_22 = v0_13.n();
                        String v4_10 = new StringBuilder();
                        v4_10.append("获取公司代码：");
                        v4_10.append(v8_1);
                        com.yunke.util.j.a(v2_22, v4_10.toString());
                        boolean v2_24 = com.yunke.helper.script.aiimg.ByAi$WhenMappings.$EnumSwitchMapping$0[p17.ordinal()];
                        try {
                            if (v2_24 == 1) {
                                v10_0 = p17;
                                String v6_5 = v0_13.n();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "companyCode");
                                v9_0.L$0 = p16;
                                v9_0.L$1 = p17;
                                v9_0.label = 1;
                                v0_1 = com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE.findTextOnScreen(p16, p15, p18, p20, p19, v6_5, p21, v8_1, v9_0);
                                if (v0_1 != v11) {
                                    v1_0 = p16;
                                    v15_1 = p17;
                                    v0_2 = ((java.util.List) v0_1);
                                    if ((v0_2 == null) || (v0_2.isEmpty())) {
                                        boolean v2_15 = com.yunke.helper.script.Script.a.n();
                                        boolean v3_5 = v15_1.getDescription();
                                        String v4_7 = new StringBuilder();
                                        v4_7.append("在");
                                        v4_7.append(v3_5);
                                        v4_7.append("未找到指定文字：");
                                        v4_7.append(v1_0);
                                        com.yunke.util.j.a(v2_15, v4_7.toString());
                                        return v0_2;
                                    } else {
                                        String v1_3 = ((com.yunke.repository.model.TextNetItemModel) v0_2.get(0));
                                        if (v1_3 != null) {
                                            boolean v2_17 = com.yunke.helper.script.Script.a.n();
                                            boolean v3_7 = v15_1.getDescription();
                                            String v4_8 = v1_3.getContent();
                                            String v1_4 = v1_3.getBbox();
                                            boolean v5_9 = new StringBuilder();
                                            v5_9.append("在");
                                            v5_9.append(v3_7);
                                            v5_9.append("找到文字：");
                                            v5_9.append(v4_8);
                                            v5_9.append("，坐标：");
                                            v5_9.append(v1_4);
                                            com.yunke.util.j.a(v2_17, v5_9.toString());
                                        }
                                        return v0_2;
                                    }
                                }
                            } else {
                                if (v2_24 == 2) {
                                    v10_0 = p17;
                                    String v6_0 = v0_13.n();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "companyCode");
                                    v9_0.L$0 = p16;
                                    v9_0.L$1 = p17;
                                    v9_0.label = 2;
                                    v0_1 = com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE.findTextInTopHalf(p16, p15, p18, p20, p19, v6_0, p21, v8_1, v9_0);
                                    if (v0_1 != v11) {
                                        v15_1 = p17;
                                        v0_2 = ((java.util.List) v0_1);
                                    }
                                } else {
                                    if (v2_24 == 3) {
                                        v10_0 = p17;
                                        String v6_1 = v0_13.n();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "companyCode");
                                        v9_0.L$0 = p16;
                                        v9_0.L$1 = p17;
                                        v9_0.label = 3;
                                        v0_1 = com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE.findTextInBottomHalf(p16, p15, p18, p20, p19, v6_1, p21, v8_1, v9_0);
                                        if (v0_1 != v11) {
                                            v15_1 = p17;
                                            v0_2 = ((java.util.List) v0_1);
                                        }
                                    } else {
                                        if (v2_24 == 4) {
                                            v10_0 = p17;
                                            String v6_2 = v0_13.n();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "companyCode");
                                            v9_0.L$0 = p16;
                                            v9_0.L$1 = p17;
                                            v9_0.label = 4;
                                            v0_1 = com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE.findTextInLeftHalf(p16, p15, p18, p20, p19, v6_2, p21, v8_1, v9_0);
                                            if (v0_1 != v11) {
                                                v15_1 = p17;
                                                v0_2 = ((java.util.List) v0_1);
                                            }
                                        } else {
                                            if (v2_24 == 5) {
                                                v10_0 = p17;
                                                String v6_3 = v0_13.n();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "companyCode");
                                                v9_0.L$0 = p16;
                                                v9_0.L$1 = p17;
                                                v9_0.label = 5;
                                                v0_1 = com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE.findTextInRightHalf(p16, p15, p18, p20, p19, v6_3, p21, v8_1, v9_0);
                                                if (v0_1 != v11) {
                                                    v15_1 = p17;
                                                    v0_2 = ((java.util.List) v0_1);
                                                }
                                            } else {
                                                com.yunke.rpa.ai.TextMatchMode v7_4 = v0_13.n();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "companyCode");
                                                v9_0.L$0 = p16;
                                                v9_0.L$1 = p17;
                                                v9_0.label = 6;
                                                v0_1 = com.yunke.rpa.ai.ScreenTextDetectionUtil.INSTANCE.findTextInRegion(p16, p15, p17, p18, p20, p19, v7_4, p21, v8_1, v9_0);
                                                if (v0_1 != v11) {
                                                    v15_1 = p17;
                                                    v0_2 = ((java.util.List) v0_1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Object v0_6) {
                        }
                        return v11;
                    } catch (Object v0_6) {
                        v10_0 = p17;
                    }
                case 1:
                    v15_1 = ((com.yunke.repository.model.ScreenQueryRegion) v9_0.L$1);
                    v1_0 = ((String) v9_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    break;
                case 2:
                    v15_1 = ((com.yunke.repository.model.ScreenQueryRegion) v9_0.L$1);
                    v1_0 = ((String) v9_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    break;
                case 3:
                    v15_1 = ((com.yunke.repository.model.ScreenQueryRegion) v9_0.L$1);
                    v1_0 = ((String) v9_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    break;
                case 4:
                    v15_1 = ((com.yunke.repository.model.ScreenQueryRegion) v9_0.L$1);
                    v1_0 = ((String) v9_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    break;
                case 5:
                    v15_1 = ((com.yunke.repository.model.ScreenQueryRegion) v9_0.L$1);
                    v1_0 = ((String) v9_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    break;
                case 6:
                    v15_1 = ((com.yunke.repository.model.ScreenQueryRegion) v9_0.L$1);
                    v1_0 = ((String) v9_0.L$0);
                    kotlin.ResultKt.throwOnFailure(v0_1);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_6) {
            v10_0 = v15_1;
        }
        String v15_4 = com.yunke.helper.script.Script.a.n();
        String v1_7 = v10_0.getDescription();
        Object v0_9 = v0_6.getMessage();
        boolean v2_19 = new StringBuilder();
        v2_19.append("在");
        v2_19.append(v1_7);
        v2_19.append("查找文字异常：");
        v2_19.append(v0_9);
        com.yunke.util.j.c(v15_4, v2_19.toString());
        return 0;
    }
}
