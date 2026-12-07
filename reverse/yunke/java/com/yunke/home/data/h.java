package com.yunke.home.data;
public final class h {
    public static final com.yunke.home.data.h a;

    static h()
    {
        com.yunke.home.data.h.a = new com.yunke.home.data.h();
        return;
    }

    private h()
    {
        return;
    }

    public final com.yunke.api.rpa.model.InteractionNewRule a(java.util.List p26, boolean p27, com.yunke.api.live.model.RoomType p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "roomType");
        com.yunke.api.rpa.model.InteractionNewRule v2_0 = new com.yunke.api.rpa.model.InteractionNewRule(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p27, 1023, 0);
        if (p28 != com.yunke.api.live.model.RoomType.CAMERA_SCENE) {
            int v0_1 = com.yunke.base.YKAppContext.Companion;
            if (!v0_1.getContext().getLiveService().useNewInteractionService()) {
                int v1_11;
                int v0_14 = ((com.yunke.home.model.vo.InteractiveStrategyVO) v0_1.getContext().getStorageManager().h().d("home_interactive_strategy", com.yunke.home.model.vo.InteractiveStrategyVO));
                int v3_8 = new StringBuilder();
                v3_8.append("interactionStrategy=");
                v3_8.append(v0_14);
                java.util.List v4_16 = new Object[0];
                timber.log.Timber.a.a(v3_8.toString(), v4_16);
                if (v0_14 == 0) {
                    v1_11 = v2_0.getAiLanguage();
                } else {
                    v1_11 = v0_14.getAiLanguage();
                    if (v1_11 == 0) {
                    }
                }
                v2_0.setAiLanguage(v1_11);
                String v8_3 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
                com.yunke.api.rpa.model.ReplyDetail v14_2 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
                int v1_17 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
                com.yunke.api.rpa.model.CommonInteractionRule v15_6 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
                com.yunke.api.rpa.model.CommonInteractionRule v9_4 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
                int v10_3 = new java.util.ArrayList();
                if (p26 != null) {
                    int v3_21 = p26.iterator();
                    while (v3_21.hasNext()) {
                        java.util.List v4_7 = ((com.yunke.api.live.model.InteractionAction) v3_21.next());
                        com.yunke.api.rpa.model.CommonInteractionRule v5_11 = v4_7.getAction();
                        switch (v5_11.hashCode()) {
                            case -224019169:
                                if (v5_11.equals("incre_follow")) {
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_46 = v4_7.getTextDetails();
                                    if ((v5_46 != null) && (!v5_46.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_48 = v1_17.getTextList();
                                        if (v5_48 != null) {
                                            String v6_16 = v4_7.getTextDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_16);
                                            v5_48.addAll(v6_16);
                                        }
                                    }
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_49 = v4_7.getVoiceDetails();
                                    if ((v5_49 != null) && (!v5_49.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_51 = v1_17.getVoiceList();
                                        if (v5_51 != null) {
                                            java.util.List v4_14 = v4_7.getVoiceDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_14);
                                            v5_51.addAll(v4_14);
                                        }
                                    }
                                }
                                return this.b(p26, p27);
                            case 95351033:
                                if (v5_11.equals("danmu")) {
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_41 = v4_7.getValue();
                                    if ((v5_41 != null) && (v5_41.length() > 0)) {
                                        String v6_14;
                                        int v16_4 = v4_7.getValue();
                                        if (v16_4 == 0) {
                                            v6_14 = kotlin.collections.o.j();
                                        } else {
                                            v6_14 = kotlin.text.StringsKt__StringsKt.z0(v16_4, new String[] {","}), 0, 0, 6, 0);
                                            if (v6_14 == null) {
                                            }
                                        }
                                        int v11_4;
                                        int v11_3 = v4_7.getTextDetails();
                                        java.util.List v12_2 = 0;
                                        if (v11_3 == 0) {
                                            v11_4 = 0;
                                        } else {
                                            v11_4 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v11_3);
                                        }
                                        java.util.List v4_12 = v4_7.getVoiceDetails();
                                        if (v4_12 != null) {
                                            v12_2 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v4_12);
                                        }
                                        v10_3.add(new com.yunke.api.live.model.InteractionActionDetail(v6_14, new com.yunke.api.rpa.model.ReplyDetail(v11_4, v12_2)));
                                    }
                                }
                                return this.b(p26, p27);
                            case 1058659366:
                                if (v5_11.equals("incre_before_close")) {
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_34 = v4_7.getTextDetails();
                                    if ((v5_34 != null) && (!v5_34.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_36 = v9_4.getTextList();
                                        if (v5_36 != null) {
                                            String v6_11 = v4_7.getTextDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_11);
                                            v5_36.addAll(v6_11);
                                        }
                                    }
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_37 = v4_7.getVoiceDetails();
                                    if ((v5_37 != null) && (!v5_37.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_39 = v9_4.getVoiceList();
                                        if (v5_39 != null) {
                                            java.util.List v4_11 = v4_7.getVoiceDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_11);
                                            v5_39.addAll(v4_11);
                                        }
                                    }
                                }
                                return this.b(p26, p27);
                            case 1407759493:
                                if (v5_11.equals("incre_like")) {
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_27 = v4_7.getTextDetails();
                                    if ((v5_27 != null) && (!v5_27.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_29 = v14_2.getTextList();
                                        if (v5_29 != null) {
                                            String v6_9 = v4_7.getTextDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_9);
                                            v5_29.addAll(v6_9);
                                        }
                                    }
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_30 = v4_7.getVoiceDetails();
                                    if ((v5_30 != null) && (!v5_30.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_32 = v14_2.getVoiceList();
                                        if (v5_32 != null) {
                                            java.util.List v4_10 = v4_7.getVoiceDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_10);
                                            v5_32.addAll(v4_10);
                                        }
                                    }
                                }
                                return this.b(p26, p27);
                            case 1408037049:
                                if (v5_11.equals("incre_user")) {
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_20 = v4_7.getTextDetails();
                                    if ((v5_20 != null) && (!v5_20.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_22 = v8_3.getTextList();
                                        if (v5_22 != null) {
                                            String v6_7 = v4_7.getTextDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_7);
                                            v5_22.addAll(v6_7);
                                        }
                                    }
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_23 = v4_7.getVoiceDetails();
                                    if ((v5_23 != null) && (!v5_23.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_25 = v8_3.getVoiceList();
                                        if (v5_25 != null) {
                                            java.util.List v4_9 = v4_7.getVoiceDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_9);
                                            v5_25.addAll(v4_9);
                                        }
                                    }
                                }
                                return this.b(p26, p27);
                            case 1467100034:
                                if (v5_11.equals("incre_duration")) {
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_13 = v4_7.getTextDetails();
                                    if ((v5_13 != null) && (!v5_13.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_15 = v15_6.getTextList();
                                        if (v5_15 != null) {
                                            String v6_5 = v4_7.getTextDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                                            v5_15.addAll(v6_5);
                                        }
                                    }
                                    com.yunke.api.rpa.model.CommonInteractionRule v5_16 = v4_7.getVoiceDetails();
                                    if ((v5_16 != null) && (!v5_16.isEmpty())) {
                                        com.yunke.api.rpa.model.CommonInteractionRule v5_18 = v15_6.getVoiceList();
                                        if (v5_18 != null) {
                                            java.util.List v4_8 = v4_7.getVoiceDetails();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
                                            v5_18.addAll(v4_8);
                                        }
                                    }
                                }
                                return this.b(p26, p27);
                            default:
                        }
                    }
                }
                if (v0_14 != 0) {
                    if (v0_14.getEnterSwitch()) {
                        com.yunke.api.rpa.model.KeywordRule v7_1;
                        com.yunke.api.rpa.model.CommonInteractionRule v5_0 = v0_14.getEnterValue();
                        String v6_0 = v0_14.getEnterMaxValue();
                        java.util.List v4_0 = v0_14.getEnterCoolingTime();
                        if (v0_14.getEnterMultiType() != 1) {
                            v7_1 = "random";
                        } else {
                            v7_1 = "one_by_one";
                        }
                        v2_0.setEnterRule(new com.yunke.api.rpa.model.CommonInteractionRule(v4_0, v5_0, v6_0, v7_1, v8_3));
                    }
                    int v3_4;
                    int v21_0;
                    java.util.List v4_1;
                    if (!v0_14.getLikeSwitch()) {
                        v21_0 = v9_4;
                        v4_1 = v10_3;
                        v3_4 = 1;
                    } else {
                        String v13_0;
                        int v3_5 = v0_14.getLikeValue();
                        java.util.List v12_0 = v0_14.getLikeMaxValue();
                        v4_1 = v10_3;
                        int v10_0 = v0_14.getLikeCoolingTime();
                        if (v0_14.getLikeMultiType() != 1) {
                            v13_0 = "random";
                        } else {
                            v13_0 = "one_by_one";
                        }
                        v21_0 = v9_4;
                        v3_4 = 1;
                        v2_0.setLikeRule(new com.yunke.api.rpa.model.CommonInteractionRule(v10_0, v3_5, v12_0, v13_0, v14_2));
                    }
                    int v1_1;
                    if (!v0_14.getFollowSwitch()) {
                        v1_1 = v15_6;
                    } else {
                        String v19_0;
                        int v17_0 = v0_14.getFollowValue();
                        int v18_0 = v0_14.getFollowMaxValue();
                        int v16_0 = v0_14.getFollowCoolingTime();
                        if (v0_14.getFollowMultiType() != v3_4) {
                            v19_0 = "random";
                        } else {
                            v19_0 = "one_by_one";
                        }
                        v1_1 = v15_6;
                        v2_0.setFollowRule(new com.yunke.api.rpa.model.CommonInteractionRule(v16_0, v17_0, v18_0, v19_0, v1_17));
                    }
                    if (v0_14.getStopLiveInteractiveSwitch()) {
                        boolean v20_2;
                        int v18_1 = (v0_14.getStopLiveActionTime() * 60);
                        String v19_1 = (v0_14.getStopLiveActionTime() * 60);
                        if (v0_14.getStopLiveMultiType() != v3_4) {
                            v20_2 = "random";
                        } else {
                            v20_2 = "one_by_one";
                        }
                        v2_0.setBeforeCloseRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, v18_1, v19_1, v20_2, v21_0));
                    }
                    if (v0_14.getCommentSwitch()) {
                        String v6_2;
                        com.yunke.api.rpa.model.CommonInteractionRule v5_10 = v0_14.getCommentCoolingTime();
                        if (v0_14.getCommonMultiType() != v3_4) {
                            v6_2 = "random";
                        } else {
                            v6_2 = "one_by_one";
                        }
                        v2_0.setDanmuRule(new com.yunke.api.rpa.model.KeywordRule(v5_10, "fuzzy", v6_2, v4_1));
                    }
                    if (v0_14.getLiveTimerInteractiveSwitch()) {
                        String v19_2;
                        int v17_2 = (v0_14.getLiveTimerInteractiveTime() * 60);
                        int v18_2 = (v0_14.getLiveTimerInteractiveTime() * 60);
                        if (v0_14.getLiveTimerMultiType() != v3_4) {
                            v19_2 = "random";
                        } else {
                            v19_2 = "one_by_one";
                        }
                        v2_0.setDurationRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, v17_2, v18_2, v19_2, v1_1));
                    }
                    int v0_8 = ((com.yunke.home.model.vo.NewInteractiveStrategyVO) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d("home_new_interactive_strategy_current", com.yunke.home.model.vo.NewInteractiveStrategyVO));
                    if ((v0_8 != 0) && (v0_8.getAiNumberPersonSwitch())) {
                        v2_0.setAiNumberPersonSwitch(v3_4);
                        v2_0.setAiNumberPersonLiveTime(v0_8.getAiNumberPersonLiveTime());
                        v2_0.setAiNumberPersonCommentTime(v0_8.getAiNumberPersonCommentTime());
                    }
                }
                return v2_0;
            }
        }
        return this.b(p26, p27);
    }

    public final com.yunke.api.rpa.model.InteractionNewRule b(java.util.List p24, boolean p25)
    {
        int v2_11;
        com.yunke.api.rpa.model.InteractionNewRule v0_1 = new com.yunke.api.rpa.model.InteractionNewRule(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p25, 1023, 0);
        int v1_6 = ((com.yunke.home.model.vo.NewInteractiveStrategyVO) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d("home_new_interactive_strategy_current", com.yunke.home.model.vo.NewInteractiveStrategyVO));
        int v3_6 = new StringBuilder();
        v3_6.append("interactionStrategy=");
        v3_6.append(v1_6);
        java.util.List v4_13 = new Object[0];
        timber.log.Timber.a.a(v3_6.toString(), v4_13);
        if (v1_6 == 0) {
            v2_11 = v0_1.getAiLanguage();
        } else {
            v2_11 = v1_6.getAiLanguage();
            if (v2_11 == 0) {
            }
        }
        v0_1.setAiLanguage(v2_11);
        com.yunke.api.rpa.model.ReplyDetail v8_2 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
        com.yunke.api.rpa.model.ReplyDetail v14_1 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
        int v2_17 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
        com.yunke.api.rpa.model.CommonInteractionRule v15_7 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
        com.yunke.api.rpa.model.CommonInteractionRule v9_2 = new com.yunke.api.rpa.model.ReplyDetail(new java.util.ArrayList(), new java.util.ArrayList());
        int v10_2 = new java.util.ArrayList();
        if (p24 != null) {
            int v3_19 = p24.iterator();
            while (v3_19.hasNext()) {
                java.util.List v4_5 = ((com.yunke.api.live.model.InteractionAction) v3_19.next());
                java.util.List v5_2 = v4_5.getAction();
                switch (v5_2.hashCode()) {
                    case -224019169:
                        if (v5_2.equals("incre_follow")) {
                            java.util.List v5_37 = v4_5.getTextDetails();
                            if ((v5_37 != null) && (!v5_37.isEmpty())) {
                                java.util.List v5_39 = v2_17.getTextList();
                                if (v5_39 != null) {
                                    java.util.List v6_14 = v4_5.getTextDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_14);
                                    v5_39.addAll(v6_14);
                                }
                            }
                            java.util.List v5_40 = v4_5.getVoiceDetails();
                            if ((v5_40 != null) && (!v5_40.isEmpty())) {
                                java.util.List v5_42 = v2_17.getVoiceList();
                                if (v5_42 != null) {
                                    java.util.List v4_14 = v4_5.getVoiceDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_14);
                                    v5_42.addAll(v4_14);
                                }
                            }
                        }
                        break;
                    case 95351033:
                        if (v5_2.equals("danmu")) {
                            java.util.List v5_32 = v4_5.getValue();
                            if ((v5_32 != null) && (v5_32.length() > 0)) {
                                java.util.List v6_12;
                                int v16_5 = v4_5.getValue();
                                if (v16_5 == 0) {
                                    v6_12 = kotlin.collections.o.j();
                                } else {
                                    v6_12 = kotlin.text.StringsKt__StringsKt.z0(v16_5, new String[] {","}), 0, 0, 6, 0);
                                    if (v6_12 == null) {
                                    }
                                }
                                int v11_2;
                                int v11_1 = v4_5.getTextDetails();
                                java.util.List v12_1 = 0;
                                if (v11_1 == 0) {
                                    v11_2 = 0;
                                } else {
                                    v11_2 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v11_1);
                                }
                                java.util.List v4_11 = v4_5.getVoiceDetails();
                                if (v4_11 != null) {
                                    v12_1 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v4_11);
                                }
                                v10_2.add(new com.yunke.api.live.model.InteractionActionDetail(v6_12, new com.yunke.api.rpa.model.ReplyDetail(v11_2, v12_1)));
                            }
                        }
                        break;
                    case 1058659366:
                        if (v5_2.equals("incre_before_close")) {
                            java.util.List v5_25 = v4_5.getTextDetails();
                            if ((v5_25 != null) && (!v5_25.isEmpty())) {
                                java.util.List v5_27 = v9_2.getTextList();
                                if (v5_27 != null) {
                                    java.util.List v6_9 = v4_5.getTextDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_9);
                                    v5_27.addAll(v6_9);
                                }
                            }
                            java.util.List v5_28 = v4_5.getVoiceDetails();
                            if ((v5_28 != null) && (!v5_28.isEmpty())) {
                                java.util.List v5_30 = v9_2.getVoiceList();
                                if (v5_30 != null) {
                                    java.util.List v4_10 = v4_5.getVoiceDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_10);
                                    v5_30.addAll(v4_10);
                                }
                            }
                        }
                        break;
                    case 1407759493:
                        if (v5_2.equals("incre_like")) {
                            java.util.List v5_18 = v4_5.getTextDetails();
                            if ((v5_18 != null) && (!v5_18.isEmpty())) {
                                java.util.List v5_20 = v14_1.getTextList();
                                if (v5_20 != null) {
                                    java.util.List v6_7 = v4_5.getTextDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_7);
                                    v5_20.addAll(v6_7);
                                }
                            }
                            java.util.List v5_21 = v4_5.getVoiceDetails();
                            if ((v5_21 != null) && (!v5_21.isEmpty())) {
                                java.util.List v5_23 = v14_1.getVoiceList();
                                if (v5_23 != null) {
                                    java.util.List v4_8 = v4_5.getVoiceDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
                                    v5_23.addAll(v4_8);
                                }
                            }
                        }
                        break;
                    case 1408037049:
                        if (v5_2.equals("incre_user")) {
                            java.util.List v5_11 = v4_5.getTextDetails();
                            if ((v5_11 != null) && (!v5_11.isEmpty())) {
                                java.util.List v5_13 = v8_2.getTextList();
                                if (v5_13 != null) {
                                    java.util.List v6_5 = v4_5.getTextDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_5);
                                    v5_13.addAll(v6_5);
                                }
                            }
                            java.util.List v5_14 = v4_5.getVoiceDetails();
                            if ((v5_14 != null) && (!v5_14.isEmpty())) {
                                java.util.List v5_16 = v8_2.getVoiceList();
                                if (v5_16 != null) {
                                    java.util.List v4_7 = v4_5.getVoiceDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
                                    v5_16.addAll(v4_7);
                                }
                            }
                        }
                        break;
                    case 1467100034:
                        if (v5_2.equals("incre_duration")) {
                            java.util.List v5_4 = v4_5.getTextDetails();
                            if ((v5_4 != null) && (!v5_4.isEmpty())) {
                                java.util.List v5_6 = v15_7.getTextList();
                                if (v5_6 != null) {
                                    java.util.List v6_3 = v4_5.getTextDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3);
                                    v5_6.addAll(v6_3);
                                }
                            }
                            java.util.List v5_7 = v4_5.getVoiceDetails();
                            if ((v5_7 != null) && (!v5_7.isEmpty())) {
                                java.util.List v5_9 = v15_7.getVoiceList();
                                if (v5_9 != null) {
                                    java.util.List v4_6 = v4_5.getVoiceDetails();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_6);
                                    v5_9.addAll(v4_6);
                                }
                            }
                        }
                        break;
                    default:
                }
            }
        }
        if (v1_6 != 0) {
            int v20_3;
            v0_1.setEnterRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, 1, 10, "random", v8_2));
            int v21_1 = v9_2;
            int v3_22 = v10_2;
            v0_1.setLikeRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, 1, 10, "random", v14_1));
            int v2_0 = v15_7;
            v0_1.setFollowRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, 1, 10, "random", v2_17));
            v0_1.setBeforeCloseRule(new com.yunke.api.rpa.model.CommonInteractionRule(5, 1, 10, "random", v21_1));
            v0_1.setDanmuRule(new com.yunke.api.rpa.model.KeywordRule(10, "fuzzy", "random", v3_22));
            if (!v1_6.getLiveTimerInteractiveSwitch()) {
                v20_3 = v2_0;
            } else {
                String v19_2;
                String[] v17_2 = (v1_6.getLiveTimerInteractiveTime() * 60);
                int v18_2 = (v1_6.getLiveTimerInteractiveTime() * 60);
                if (v1_6.getLiveTimerMultiType() != 1) {
                    v19_2 = "random";
                } else {
                    v19_2 = "one_by_one";
                }
                v20_3 = v2_0;
                v0_1.setDurationRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, v17_2, v18_2, v19_2, v20_3));
            }
            if (v1_6.getAiNumberPersonSwitch()) {
                v0_1.setAiNumberPersonSwitch(1);
                v0_1.setAiNumberPersonLiveTime(v1_6.getAiNumberPersonLiveTime());
                v0_1.setAiNumberPersonCommentTime(v1_6.getAiNumberPersonCommentTime());
                if ((v1_6.getLiveTimerInteractiveSwitch()) && (v1_6.getLiveTimerInteractiveTime() > 0)) {
                    String v19_3;
                    String[] v17_3 = (v1_6.getLiveTimerInteractiveTime() * 60);
                    int v18_3 = (v1_6.getLiveTimerInteractiveTime() * 60);
                    if (v1_6.getLiveTimerMultiType() != 1) {
                        v19_3 = "random";
                    } else {
                        v19_3 = "one_by_one";
                    }
                    v0_1.setDurationRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, v17_3, v18_3, v19_3, v20_3));
                }
            }
        }
        return v0_1;
    }
}
