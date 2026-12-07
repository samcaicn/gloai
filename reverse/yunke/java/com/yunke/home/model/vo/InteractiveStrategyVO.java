package com.yunke.home.model.vo;
public final class InteractiveStrategyVO {
    private String aiLanguage;
    private int aiNumberPersonCommentTime;
    private int aiNumberPersonLiveTime;
    private boolean aiNumberPersonSwitch;
    private int commentCoolingTime;
    private boolean commentSwitch;
    private int commonMultiType;
    private int enterCoolingTime;
    private int enterMaxValue;
    private int enterMultiType;
    private boolean enterSwitch;
    private int enterValue;
    private int followCoolingTime;
    private int followMaxValue;
    private int followMultiType;
    private boolean followSwitch;
    private int followValue;
    private int interactionReplyVoiceRatio;
    private int likeCoolingTime;
    private int likeMaxValue;
    private int likeMultiType;
    private boolean likeSwitch;
    private int likeValue;
    private boolean liveTimerInteractiveSwitch;
    private int liveTimerInteractiveTime;
    private int liveTimerMultiType;
    private int stopLiveActionTime;
    private boolean stopLiveInteractiveSwitch;
    private int stopLiveMultiType;
    private int userActionReplyVoiceRatio;

    public InteractiveStrategyVO()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1073741823, 0);
        return;
    }

    public InteractiveStrategyVO(boolean p3, int p4, int p5, int p6, int p7, boolean p8, int p9, int p10, int p11, int p12, boolean p13, int p14, int p15, int p16, int p17, boolean p18, int p19, int p20, boolean p21, int p22, int p23, boolean p24, int p25, int p26, boolean p27, int p28, int p29, String p30, int p31, int p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "aiLanguage");
        this.enterSwitch = p3;
        this.enterValue = p4;
        this.enterMaxValue = p5;
        this.enterCoolingTime = p6;
        this.enterMultiType = p7;
        this.likeSwitch = p8;
        this.likeValue = p9;
        this.likeMaxValue = p10;
        this.likeCoolingTime = p11;
        this.likeMultiType = p12;
        this.followSwitch = p13;
        this.followValue = p14;
        this.followMaxValue = p15;
        this.followCoolingTime = p16;
        this.followMultiType = p17;
        this.commentSwitch = p18;
        this.commentCoolingTime = p19;
        this.commonMultiType = p20;
        this.stopLiveInteractiveSwitch = p21;
        this.stopLiveMultiType = p22;
        this.stopLiveActionTime = p23;
        this.liveTimerInteractiveSwitch = p24;
        this.liveTimerMultiType = p25;
        this.liveTimerInteractiveTime = p26;
        this.aiNumberPersonSwitch = p27;
        this.aiNumberPersonCommentTime = p28;
        this.aiNumberPersonLiveTime = p29;
        this.aiLanguage = p30;
        this.interactionReplyVoiceRatio = p31;
        this.userActionReplyVoiceRatio = p32;
        return;
    }

    public synthetic InteractiveStrategyVO(boolean p33, int p34, int p35, int p36, int p37, boolean p38, int p39, int p40, int p41, int p42, boolean p43, int p44, int p45, int p46, int p47, boolean p48, int p49, int p50, boolean p51, int p52, int p53, boolean p54, int p55, int p56, boolean p57, int p58, int p59, String p60, int p61, int p62, int p63, kotlin.jvm.internal.DefaultConstructorMarker p64)
    {
        boolean v1_1;
        if ((p63 & 1) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = 1;
        }
        int v3_1;
        if ((p63 & 2) == 0) {
            v3_1 = p34;
        } else {
            v3_1 = 5;
        }
        int v5_0;
        if ((p63 & 4) == 0) {
            v5_0 = p35;
        } else {
            v5_0 = v3_1;
        }
        int v6_1;
        if ((p63 & 8) == 0) {
            v6_1 = p36;
        } else {
            v6_1 = 10;
        }
        int v8_1;
        if ((p63 & 16) == 0) {
            v8_1 = p37;
        } else {
            v8_1 = 0;
        }
        boolean v10_1;
        if ((p63 & 32) == 0) {
            v10_1 = p38;
        } else {
            v10_1 = 1;
        }
        int v11_1;
        if ((p63 & 64) == 0) {
            v11_1 = p39;
        } else {
            v11_1 = 5;
        }
        int v12_1;
        if ((p63 & 128) == 0) {
            v12_1 = p40;
        } else {
            v12_1 = v11_1;
        }
        int v13_1;
        if ((p63 & 256) == 0) {
            v13_1 = p41;
        } else {
            v13_1 = 10;
        }
        int v14_1;
        if ((p63 & 512) == 0) {
            v14_1 = p42;
        } else {
            v14_1 = 0;
        }
        boolean v15_1;
        if ((p63 & 1024) == 0) {
            v15_1 = p43;
        } else {
            v15_1 = 1;
        }
        int v2_1;
        if ((p63 & 2048) == 0) {
            v2_1 = p44;
        } else {
            v2_1 = 5;
        }
        int v4_1;
        if ((p63 & 4096) == 0) {
            v4_1 = p45;
        } else {
            v4_1 = v2_1;
        }
        int v7_1;
        if ((p63 & 8192) == 0) {
            v7_1 = p46;
        } else {
            v7_1 = 10;
        }
        int v9_1;
        if ((p63 & 16384) == 0) {
            v9_1 = p47;
        } else {
            v9_1 = 0;
        }
        boolean v16_2;
        if ((p63 & 32768) == 0) {
            v16_2 = p48;
        } else {
            v16_2 = 1;
        }
        int v17_2;
        if ((p63 & 65536) == 0) {
            v17_2 = p49;
        } else {
            v17_2 = 10;
        }
        int v18_2;
        if ((p63 & 131072) == 0) {
            v18_2 = p50;
        } else {
            v18_2 = 0;
        }
        boolean v19_2;
        if ((p63 & 262144) == 0) {
            v19_2 = p51;
        } else {
            v19_2 = 1;
        }
        int v20_2;
        if ((p63 & 524288) == 0) {
            v20_2 = p52;
        } else {
            v20_2 = 0;
        }
        int v21_2;
        if ((p63 & 1048576) == 0) {
            v21_2 = p53;
        } else {
            v21_2 = 5;
        }
        boolean v22_2;
        if ((p63 & 2097152) == 0) {
            v22_2 = p54;
        } else {
            v22_2 = 1;
        }
        int v23_0;
        if ((p63 & 4194304) == 0) {
            v23_0 = p55;
        } else {
            v23_0 = 0;
        }
        int v24_2;
        if ((p63 & 8388608) == 0) {
            v24_2 = p56;
        } else {
            v24_2 = 5;
        }
        boolean v25_2;
        if ((p63 & 16777216) == 0) {
            v25_2 = p57;
        } else {
            v25_2 = 0;
        }
        int v26_2;
        int v27 = -1;
        if ((p63 & 33554432) == 0) {
            v26_2 = p58;
        } else {
            v26_2 = -1;
        }
        if ((p63 & 67108864) == 0) {
            v27 = p59;
        }
        String v28_4;
        if ((p63 & 134217728) == 0) {
            v28_4 = p60;
        } else {
            v28_4 = "中文";
        }
        int v29_2;
        if ((p63 & 268435456) == 0) {
            v29_2 = p61;
        } else {
            v29_2 = 50;
        }
        int v63_1;
        if ((p63 & 536870912) == 0) {
            v63_1 = p62;
        } else {
            v63_1 = 50;
        }
        this(v1_1, v3_1, v5_0, v6_1, v8_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_1, v4_1, v7_1, v9_1, v16_2, v17_2, v18_2, v19_2, v20_2, v21_2, v22_2, v23_0, v24_2, v25_2, v26_2, v27, v28_4, v29_2, v63_1);
        return;
    }

    public static synthetic com.yunke.home.model.vo.InteractiveStrategyVO copy$default(com.yunke.home.model.vo.InteractiveStrategyVO p17, boolean p18, int p19, int p20, int p21, int p22, boolean p23, int p24, int p25, int p26, int p27, boolean p28, int p29, int p30, int p31, int p32, boolean p33, int p34, int p35, boolean p36, int p37, int p38, boolean p39, int p40, int p41, boolean p42, int p43, int p44, String p45, int p46, int p47, int p48, Object p49)
    {
        int v2_1;
        if ((p48 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.enterSwitch;
        }
        int v3_1;
        if ((p48 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.enterValue;
        }
        int v4_1;
        if ((p48 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.enterMaxValue;
        }
        int v5_1;
        if ((p48 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.enterCoolingTime;
        }
        int v6_1;
        if ((p48 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.enterMultiType;
        }
        boolean v7_1;
        if ((p48 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.likeSwitch;
        }
        int v8_1;
        if ((p48 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.likeValue;
        }
        int v9_1;
        if ((p48 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.likeMaxValue;
        }
        int v10_1;
        if ((p48 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.likeCoolingTime;
        }
        int v11_1;
        if ((p48 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.likeMultiType;
        }
        boolean v12_1;
        if ((p48 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.followSwitch;
        }
        int v13_1;
        if ((p48 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.followValue;
        }
        int v14_1;
        if ((p48 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.followMaxValue;
        }
        int v15_1;
        if ((p48 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.followCoolingTime;
        }
        int v2_3;
        if ((p48 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.followMultiType;
        }
        int v1_10;
        if ((p48 & 32768) == 0) {
            v1_10 = p33;
        } else {
            v1_10 = p17.commentSwitch;
        }
        int v1_11;
        if ((p48 & 65536) == 0) {
            v1_11 = p34;
        } else {
            v1_11 = p17.commentCoolingTime;
        }
        int v1_12;
        if ((p48 & 131072) == 0) {
            v1_12 = p35;
        } else {
            v1_12 = p17.commonMultiType;
        }
        int v1_13;
        if ((p48 & 262144) == 0) {
            v1_13 = p36;
        } else {
            v1_13 = p17.stopLiveInteractiveSwitch;
        }
        int v1_14;
        if ((p48 & 524288) == 0) {
            v1_14 = p37;
        } else {
            v1_14 = p17.stopLiveMultiType;
        }
        int v1_15;
        if ((p48 & 1048576) == 0) {
            v1_15 = p38;
        } else {
            v1_15 = p17.stopLiveActionTime;
        }
        int v1_1;
        if ((p48 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.liveTimerInteractiveSwitch;
        }
        int v1_2;
        if ((p48 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.liveTimerMultiType;
        }
        int v1_3;
        if ((p48 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.liveTimerInteractiveTime;
        }
        int v1_4;
        if ((p48 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.aiNumberPersonSwitch;
        }
        int v1_5;
        if ((p48 & 33554432) == 0) {
            v1_5 = p43;
        } else {
            v1_5 = p17.aiNumberPersonCommentTime;
        }
        int v1_6;
        if ((p48 & 67108864) == 0) {
            v1_6 = p44;
        } else {
            v1_6 = p17.aiNumberPersonLiveTime;
        }
        int v1_7;
        if ((p48 & 134217728) == 0) {
            v1_7 = p45;
        } else {
            v1_7 = p17.aiLanguage;
        }
        int v1_8;
        if ((p48 & 268435456) == 0) {
            v1_8 = p46;
        } else {
            v1_8 = p17.interactionReplyVoiceRatio;
        }
        int v47_1;
        int v48_1;
        if ((p48 & 536870912) == 0) {
            v48_1 = p47;
            v47_1 = v1_8;
        } else {
            v47_1 = v1_8;
            v48_1 = p17.userActionReplyVoiceRatio;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_10, v1_11, v1_12, v1_13, v1_14, v1_15, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v47_1, v48_1);
    }

    public final boolean component1()
    {
        return this.enterSwitch;
    }

    public final int component10()
    {
        return this.likeMultiType;
    }

    public final boolean component11()
    {
        return this.followSwitch;
    }

    public final int component12()
    {
        return this.followValue;
    }

    public final int component13()
    {
        return this.followMaxValue;
    }

    public final int component14()
    {
        return this.followCoolingTime;
    }

    public final int component15()
    {
        return this.followMultiType;
    }

    public final boolean component16()
    {
        return this.commentSwitch;
    }

    public final int component17()
    {
        return this.commentCoolingTime;
    }

    public final int component18()
    {
        return this.commonMultiType;
    }

    public final boolean component19()
    {
        return this.stopLiveInteractiveSwitch;
    }

    public final int component2()
    {
        return this.enterValue;
    }

    public final int component20()
    {
        return this.stopLiveMultiType;
    }

    public final int component21()
    {
        return this.stopLiveActionTime;
    }

    public final boolean component22()
    {
        return this.liveTimerInteractiveSwitch;
    }

    public final int component23()
    {
        return this.liveTimerMultiType;
    }

    public final int component24()
    {
        return this.liveTimerInteractiveTime;
    }

    public final boolean component25()
    {
        return this.aiNumberPersonSwitch;
    }

    public final int component26()
    {
        return this.aiNumberPersonCommentTime;
    }

    public final int component27()
    {
        return this.aiNumberPersonLiveTime;
    }

    public final String component28()
    {
        return this.aiLanguage;
    }

    public final int component29()
    {
        return this.interactionReplyVoiceRatio;
    }

    public final int component3()
    {
        return this.enterMaxValue;
    }

    public final int component30()
    {
        return this.userActionReplyVoiceRatio;
    }

    public final int component4()
    {
        return this.enterCoolingTime;
    }

    public final int component5()
    {
        return this.enterMultiType;
    }

    public final boolean component6()
    {
        return this.likeSwitch;
    }

    public final int component7()
    {
        return this.likeValue;
    }

    public final int component8()
    {
        return this.likeMaxValue;
    }

    public final int component9()
    {
        return this.likeCoolingTime;
    }

    public final com.yunke.home.model.vo.InteractiveStrategyVO copy(boolean p33, int p34, int p35, int p36, int p37, boolean p38, int p39, int p40, int p41, int p42, boolean p43, int p44, int p45, int p46, int p47, boolean p48, int p49, int p50, boolean p51, int p52, int p53, boolean p54, int p55, int p56, boolean p57, int p58, int p59, String p60, int p61, int p62)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p60, "aiLanguage");
        return new com.yunke.home.model.vo.InteractiveStrategyVO(p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p60, p61, p62);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.InteractiveStrategyVO)) {
                if (this.enterSwitch == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).enterSwitch) {
                    if (this.enterValue == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).enterValue) {
                        if (this.enterMaxValue == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).enterMaxValue) {
                            if (this.enterCoolingTime == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).enterCoolingTime) {
                                if (this.enterMultiType == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).enterMultiType) {
                                    if (this.likeSwitch == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).likeSwitch) {
                                        if (this.likeValue == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).likeValue) {
                                            if (this.likeMaxValue == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).likeMaxValue) {
                                                if (this.likeCoolingTime == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).likeCoolingTime) {
                                                    if (this.likeMultiType == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).likeMultiType) {
                                                        if (this.followSwitch == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).followSwitch) {
                                                            if (this.followValue == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).followValue) {
                                                                if (this.followMaxValue == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).followMaxValue) {
                                                                    if (this.followCoolingTime == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).followCoolingTime) {
                                                                        if (this.followMultiType == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).followMultiType) {
                                                                            if (this.commentSwitch == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).commentSwitch) {
                                                                                if (this.commentCoolingTime == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).commentCoolingTime) {
                                                                                    if (this.commonMultiType == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).commonMultiType) {
                                                                                        if (this.stopLiveInteractiveSwitch == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).stopLiveInteractiveSwitch) {
                                                                                            if (this.stopLiveMultiType == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).stopLiveMultiType) {
                                                                                                if (this.stopLiveActionTime == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).stopLiveActionTime) {
                                                                                                    if (this.liveTimerInteractiveSwitch == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).liveTimerInteractiveSwitch) {
                                                                                                        if (this.liveTimerMultiType == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).liveTimerMultiType) {
                                                                                                            if (this.liveTimerInteractiveTime == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).liveTimerInteractiveTime) {
                                                                                                                if (this.aiNumberPersonSwitch == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).aiNumberPersonSwitch) {
                                                                                                                    if (this.aiNumberPersonCommentTime == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).aiNumberPersonCommentTime) {
                                                                                                                        if (this.aiNumberPersonLiveTime == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).aiNumberPersonLiveTime) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiLanguage, ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).aiLanguage)) {
                                                                                                                                if (this.interactionReplyVoiceRatio == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).interactionReplyVoiceRatio) {
                                                                                                                                    if (this.userActionReplyVoiceRatio == ((com.yunke.home.model.vo.InteractiveStrategyVO) p5).userActionReplyVoiceRatio) {
                                                                                                                                        return 1;
                                                                                                                                    } else {
                                                                                                                                        return 0;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    return 0;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return 0;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return 0;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return 0;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return 0;
                                                                                                                }
                                                                                                            } else {
                                                                                                                return 0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            return 0;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return 0;
                                                                                                    }
                                                                                                } else {
                                                                                                    return 0;
                                                                                                }
                                                                                            } else {
                                                                                                return 0;
                                                                                            }
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    } else {
                                                                                        return 0;
                                                                                    }
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        } else {
                                                                            return 0;
                                                                        }
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getAiLanguage()
    {
        return this.aiLanguage;
    }

    public final int getAiNumberPersonCommentTime()
    {
        return this.aiNumberPersonCommentTime;
    }

    public final int getAiNumberPersonLiveTime()
    {
        return this.aiNumberPersonLiveTime;
    }

    public final boolean getAiNumberPersonSwitch()
    {
        return this.aiNumberPersonSwitch;
    }

    public final int getCommentCoolingTime()
    {
        return this.commentCoolingTime;
    }

    public final boolean getCommentSwitch()
    {
        return this.commentSwitch;
    }

    public final int getCommonMultiType()
    {
        return this.commonMultiType;
    }

    public final int getEnterCoolingTime()
    {
        return this.enterCoolingTime;
    }

    public final int getEnterMaxValue()
    {
        return this.enterMaxValue;
    }

    public final int getEnterMultiType()
    {
        return this.enterMultiType;
    }

    public final boolean getEnterSwitch()
    {
        return this.enterSwitch;
    }

    public final int getEnterValue()
    {
        return this.enterValue;
    }

    public final int getFollowCoolingTime()
    {
        return this.followCoolingTime;
    }

    public final int getFollowMaxValue()
    {
        return this.followMaxValue;
    }

    public final int getFollowMultiType()
    {
        return this.followMultiType;
    }

    public final boolean getFollowSwitch()
    {
        return this.followSwitch;
    }

    public final int getFollowValue()
    {
        return this.followValue;
    }

    public final int getInteractionReplyVoiceRatio()
    {
        return this.interactionReplyVoiceRatio;
    }

    public final int getLikeCoolingTime()
    {
        return this.likeCoolingTime;
    }

    public final int getLikeMaxValue()
    {
        return this.likeMaxValue;
    }

    public final int getLikeMultiType()
    {
        return this.likeMultiType;
    }

    public final boolean getLikeSwitch()
    {
        return this.likeSwitch;
    }

    public final int getLikeValue()
    {
        return this.likeValue;
    }

    public final boolean getLiveTimerInteractiveSwitch()
    {
        return this.liveTimerInteractiveSwitch;
    }

    public final int getLiveTimerInteractiveTime()
    {
        return this.liveTimerInteractiveTime;
    }

    public final int getLiveTimerMultiType()
    {
        return this.liveTimerMultiType;
    }

    public final int getStopLiveActionTime()
    {
        return this.stopLiveActionTime;
    }

    public final boolean getStopLiveInteractiveSwitch()
    {
        return this.stopLiveInteractiveSwitch;
    }

    public final int getStopLiveMultiType()
    {
        return this.stopLiveMultiType;
    }

    public final int getUserActionReplyVoiceRatio()
    {
        return this.userActionReplyVoiceRatio;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((Boolean.hashCode(this.enterSwitch) * 31) + Integer.hashCode(this.enterValue)) * 31) + Integer.hashCode(this.enterMaxValue)) * 31) + Integer.hashCode(this.enterCoolingTime)) * 31) + Integer.hashCode(this.enterMultiType)) * 31) + Boolean.hashCode(this.likeSwitch)) * 31) + Integer.hashCode(this.likeValue)) * 31) + Integer.hashCode(this.likeMaxValue)) * 31) + Integer.hashCode(this.likeCoolingTime)) * 31) + Integer.hashCode(this.likeMultiType)) * 31) + Boolean.hashCode(this.followSwitch)) * 31) + Integer.hashCode(this.followValue)) * 31) + Integer.hashCode(this.followMaxValue)) * 31) + Integer.hashCode(this.followCoolingTime)) * 31) + Integer.hashCode(this.followMultiType)) * 31) + Boolean.hashCode(this.commentSwitch)) * 31) + Integer.hashCode(this.commentCoolingTime)) * 31) + Integer.hashCode(this.commonMultiType)) * 31) + Boolean.hashCode(this.stopLiveInteractiveSwitch)) * 31) + Integer.hashCode(this.stopLiveMultiType)) * 31) + Integer.hashCode(this.stopLiveActionTime)) * 31) + Boolean.hashCode(this.liveTimerInteractiveSwitch)) * 31) + Integer.hashCode(this.liveTimerMultiType)) * 31) + Integer.hashCode(this.liveTimerInteractiveTime)) * 31) + Boolean.hashCode(this.aiNumberPersonSwitch)) * 31) + Integer.hashCode(this.aiNumberPersonCommentTime)) * 31) + Integer.hashCode(this.aiNumberPersonLiveTime)) * 31) + this.aiLanguage.hashCode()) * 31) + Integer.hashCode(this.interactionReplyVoiceRatio)) * 31) + Integer.hashCode(this.userActionReplyVoiceRatio));
    }

    public final void setAiLanguage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.aiLanguage = p2;
        return;
    }

    public final void setAiNumberPersonCommentTime(int p1)
    {
        this.aiNumberPersonCommentTime = p1;
        return;
    }

    public final void setAiNumberPersonLiveTime(int p1)
    {
        this.aiNumberPersonLiveTime = p1;
        return;
    }

    public final void setAiNumberPersonSwitch(boolean p1)
    {
        this.aiNumberPersonSwitch = p1;
        return;
    }

    public final void setCommentCoolingTime(int p1)
    {
        this.commentCoolingTime = p1;
        return;
    }

    public final void setCommentSwitch(boolean p1)
    {
        this.commentSwitch = p1;
        return;
    }

    public final void setCommonMultiType(int p1)
    {
        this.commonMultiType = p1;
        return;
    }

    public final void setEnterCoolingTime(int p1)
    {
        this.enterCoolingTime = p1;
        return;
    }

    public final void setEnterMaxValue(int p1)
    {
        this.enterMaxValue = p1;
        return;
    }

    public final void setEnterMultiType(int p1)
    {
        this.enterMultiType = p1;
        return;
    }

    public final void setEnterSwitch(boolean p1)
    {
        this.enterSwitch = p1;
        return;
    }

    public final void setEnterValue(int p1)
    {
        this.enterValue = p1;
        return;
    }

    public final void setFollowCoolingTime(int p1)
    {
        this.followCoolingTime = p1;
        return;
    }

    public final void setFollowMaxValue(int p1)
    {
        this.followMaxValue = p1;
        return;
    }

    public final void setFollowMultiType(int p1)
    {
        this.followMultiType = p1;
        return;
    }

    public final void setFollowSwitch(boolean p1)
    {
        this.followSwitch = p1;
        return;
    }

    public final void setFollowValue(int p1)
    {
        this.followValue = p1;
        return;
    }

    public final void setInteractionReplyVoiceRatio(int p1)
    {
        this.interactionReplyVoiceRatio = p1;
        return;
    }

    public final void setLikeCoolingTime(int p1)
    {
        this.likeCoolingTime = p1;
        return;
    }

    public final void setLikeMaxValue(int p1)
    {
        this.likeMaxValue = p1;
        return;
    }

    public final void setLikeMultiType(int p1)
    {
        this.likeMultiType = p1;
        return;
    }

    public final void setLikeSwitch(boolean p1)
    {
        this.likeSwitch = p1;
        return;
    }

    public final void setLikeValue(int p1)
    {
        this.likeValue = p1;
        return;
    }

    public final void setLiveTimerInteractiveSwitch(boolean p1)
    {
        this.liveTimerInteractiveSwitch = p1;
        return;
    }

    public final void setLiveTimerInteractiveTime(int p1)
    {
        this.liveTimerInteractiveTime = p1;
        return;
    }

    public final void setLiveTimerMultiType(int p1)
    {
        this.liveTimerMultiType = p1;
        return;
    }

    public final void setStopLiveActionTime(int p1)
    {
        this.stopLiveActionTime = p1;
        return;
    }

    public final void setStopLiveInteractiveSwitch(boolean p1)
    {
        this.stopLiveInteractiveSwitch = p1;
        return;
    }

    public final void setStopLiveMultiType(int p1)
    {
        this.stopLiveMultiType = p1;
        return;
    }

    public final void setUserActionReplyVoiceRatio(int p1)
    {
        this.userActionReplyVoiceRatio = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.enterSwitch;
        int v2 = this.enterValue;
        int v3 = this.enterMaxValue;
        int v4 = this.enterCoolingTime;
        int v5 = this.enterMultiType;
        boolean v6 = this.likeSwitch;
        int v7 = this.likeValue;
        int v8 = this.likeMaxValue;
        int v9 = this.likeCoolingTime;
        int v10 = this.likeMultiType;
        boolean v11 = this.followSwitch;
        int v12 = this.followValue;
        int v13 = this.followMaxValue;
        int v14 = this.followCoolingTime;
        int v16 = this.followMultiType;
        boolean v17 = this.commentSwitch;
        int v18 = this.commentCoolingTime;
        int v19 = this.commonMultiType;
        boolean v20 = this.stopLiveInteractiveSwitch;
        int v21 = this.stopLiveMultiType;
        int v22 = this.stopLiveActionTime;
        boolean v23 = this.liveTimerInteractiveSwitch;
        int v24 = this.liveTimerMultiType;
        int v25 = this.liveTimerInteractiveTime;
        boolean v26 = this.aiNumberPersonSwitch;
        int v27 = this.aiNumberPersonCommentTime;
        int v28 = this.aiNumberPersonLiveTime;
        String v29 = this.aiLanguage;
        String v15_14 = this.interactionReplyVoiceRatio;
        int v31_1 = this.userActionReplyVoiceRatio;
        String v0_4 = new StringBuilder();
        int v30 = v15_14;
        v0_4.append("InteractiveStrategyVO(enterSwitch=");
        v0_4.append(v1_0);
        v0_4.append(", enterValue=");
        v0_4.append(v2);
        v0_4.append(", enterMaxValue=");
        v0_4.append(v3);
        v0_4.append(", enterCoolingTime=");
        v0_4.append(v4);
        v0_4.append(", enterMultiType=");
        v0_4.append(v5);
        v0_4.append(", likeSwitch=");
        v0_4.append(v6);
        v0_4.append(", likeValue=");
        v0_4.append(v7);
        v0_4.append(", likeMaxValue=");
        v0_4.append(v8);
        v0_4.append(", likeCoolingTime=");
        v0_4.append(v9);
        v0_4.append(", likeMultiType=");
        v0_4.append(v10);
        v0_4.append(", followSwitch=");
        v0_4.append(v11);
        v0_4.append(", followValue=");
        v0_4.append(v12);
        v0_4.append(", followMaxValue=");
        v0_4.append(v13);
        v0_4.append(", followCoolingTime=");
        v0_4.append(v14);
        v0_4.append(", followMultiType=");
        v0_4.append(v16);
        v0_4.append(", commentSwitch=");
        v0_4.append(v17);
        v0_4.append(", commentCoolingTime=");
        v0_4.append(v18);
        v0_4.append(", commonMultiType=");
        v0_4.append(v19);
        v0_4.append(", stopLiveInteractiveSwitch=");
        v0_4.append(v20);
        v0_4.append(", stopLiveMultiType=");
        v0_4.append(v21);
        v0_4.append(", stopLiveActionTime=");
        v0_4.append(v22);
        v0_4.append(", liveTimerInteractiveSwitch=");
        v0_4.append(v23);
        v0_4.append(", liveTimerMultiType=");
        v0_4.append(v24);
        v0_4.append(", liveTimerInteractiveTime=");
        v0_4.append(v25);
        v0_4.append(", aiNumberPersonSwitch=");
        v0_4.append(v26);
        v0_4.append(", aiNumberPersonCommentTime=");
        v0_4.append(v27);
        v0_4.append(", aiNumberPersonLiveTime=");
        v0_4.append(v28);
        v0_4.append(", aiLanguage=");
        v0_4.append(v29);
        v0_4.append(", interactionReplyVoiceRatio=");
        v0_4.append(v30);
        v0_4.append(", userActionReplyVoiceRatio=");
        v0_4.append(v31_1);
        v0_4.append(")");
        return v0_4.toString();
    }
}
