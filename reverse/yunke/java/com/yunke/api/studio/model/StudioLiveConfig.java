package com.yunke.api.studio.model;
public final class StudioLiveConfig {
    private String backgroundPath;
    private int canvasHeight;
    private int canvasWidth;
    private java.util.List commentReplayItems;
    private java.util.List components;
    private boolean coverSwitchMigrated;
    private String coverUrl;
    private long createTime;
    private int customDuration;
    private String durationByComponentId;
    private final String id;
    private int interactionReplyVoiceRatio;
    private boolean isCoverEnabled;
    private boolean isRemoteReply;
    private com.yunke.api.live.model.LivePlatform livePlatform;
    private int liveRadio;
    private String liveTitle;
    private int micVolume;
    private String name;
    private java.util.List replyRules;
    private com.yunke.api.live.model.RoomType roomType;
    private com.yunke.api.studio.model.NewShopCarRuleVO shopCarRule;
    private String thumbnail;
    private long updateTime;
    private int userActionReplyVoiceRatio;

    public StudioLiveConfig(String p2, String p3, com.yunke.api.live.model.LivePlatform p4, com.yunke.api.live.model.RoomType p5, String p6, String p7, String p8, String p9, boolean p10, boolean p11, java.util.List p12, int p13, int p14, long p15, long p17, int p19, String p20, int p21, int p22, com.yunke.api.studio.model.NewShopCarRuleVO p23, java.util.List p24, boolean p25, int p26, int p27, java.util.List p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "components");
        this.id = p2;
        this.name = p3;
        this.livePlatform = p4;
        this.roomType = p5;
        this.coverUrl = p6;
        this.thumbnail = p7;
        this.backgroundPath = p8;
        this.liveTitle = p9;
        this.isCoverEnabled = p10;
        this.coverSwitchMigrated = p11;
        this.components = p12;
        this.canvasWidth = p13;
        this.canvasHeight = p14;
        this.createTime = p15;
        this.updateTime = p17;
        this.customDuration = p19;
        this.durationByComponentId = p20;
        this.liveRadio = p21;
        this.micVolume = p22;
        this.shopCarRule = p23;
        this.commentReplayItems = p24;
        this.isRemoteReply = p25;
        this.interactionReplyVoiceRatio = p26;
        this.userActionReplyVoiceRatio = p27;
        this.replyRules = p28;
        return;
    }

    public synthetic StudioLiveConfig(String p32, String p33, com.yunke.api.live.model.LivePlatform p34, com.yunke.api.live.model.RoomType p35, String p36, String p37, String p38, String p39, boolean p40, boolean p41, java.util.List p42, int p43, int p44, long p45, long p47, int p49, String p50, int p51, int p52, com.yunke.api.studio.model.NewShopCarRuleVO p53, java.util.List p54, boolean p55, int p56, int p57, java.util.List p58, int p59, kotlin.jvm.internal.DefaultConstructorMarker p60)
    {
        String v4;
        if ((p59 & 1) == 0) {
            v4 = p32;
        } else {
            v4 = 0;
        }
        com.yunke.api.live.model.LivePlatform v6;
        if ((p59 & 4) == 0) {
            v6 = p34;
        } else {
            v6 = com.yunke.api.live.model.LivePlatform.DY;
        }
        com.yunke.api.live.model.RoomType v7;
        if ((p59 & 8) == 0) {
            v7 = p35;
        } else {
            v7 = com.yunke.api.live.model.RoomType.NORMAL;
        }
        String v8;
        if ((p59 & 16) == 0) {
            v8 = p36;
        } else {
            v8 = 0;
        }
        String v9;
        if ((p59 & 32) == 0) {
            v9 = p37;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p59 & 64) == 0) {
            v10 = p38;
        } else {
            v10 = 0;
        }
        String v11;
        if ((p59 & 128) == 0) {
            v11 = p39;
        } else {
            v11 = 0;
        }
        boolean v12;
        if ((p59 & 256) == 0) {
            v12 = p40;
        } else {
            v12 = 1;
        }
        boolean v13;
        if ((p59 & 512) == 0) {
            v13 = p41;
        } else {
            v13 = 0;
        }
        java.util.List v14;
        if ((p59 & 1024) == 0) {
            v14 = p42;
        } else {
            v14 = kotlin.collections.o.j();
        }
        int v15;
        if ((p59 & 2048) == 0) {
            v15 = p43;
        } else {
            v15 = 1080;
        }
        int v16;
        if ((p59 & 4096) == 0) {
            v16 = p44;
        } else {
            v16 = 1920;
        }
        long v17;
        if ((p59 & 8192) == 0) {
            v17 = p45;
        } else {
            v17 = System.currentTimeMillis();
        }
        long v19;
        if ((p59 & 16384) == 0) {
            v19 = p47;
        } else {
            v19 = System.currentTimeMillis();
        }
        int v21;
        if ((32768 & p59) == 0) {
            v21 = p49;
        } else {
            v21 = 0;
        }
        String v22;
        if ((65536 & p59) == 0) {
            v22 = p50;
        } else {
            v22 = 0;
        }
        int v23;
        if ((131072 & p59) == 0) {
            v23 = p51;
        } else {
            v23 = 0;
        }
        int v24;
        if ((262144 & p59) == 0) {
            v24 = p52;
        } else {
            v24 = 100;
        }
        com.yunke.api.studio.model.NewShopCarRuleVO v25;
        if ((524288 & p59) == 0) {
            v25 = p53;
        } else {
            v25 = 0;
        }
        java.util.List v26;
        if ((1048576 & p59) == 0) {
            v26 = p54;
        } else {
            v26 = 0;
        }
        boolean v27;
        if ((2097152 & p59) == 0) {
            v27 = p55;
        } else {
            v27 = 0;
        }
        int v28;
        if ((4194304 & p59) == 0) {
            v28 = p56;
        } else {
            v28 = 100;
        }
        int v29;
        if ((8388608 & p59) == 0) {
            v29 = p57;
        } else {
            v29 = 50;
        }
        java.util.List v30;
        if ((p59 & 16777216) == 0) {
            v30 = p58;
        } else {
            v30 = 0;
        }
        this(v4, p33, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v19, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30);
        return;
    }

    public static synthetic com.yunke.api.studio.model.StudioLiveConfig copy$default(com.yunke.api.studio.model.StudioLiveConfig p17, String p18, String p19, com.yunke.api.live.model.LivePlatform p20, com.yunke.api.live.model.RoomType p21, String p22, String p23, String p24, String p25, boolean p26, boolean p27, java.util.List p28, int p29, int p30, long p31, long p33, int p35, String p36, int p37, int p38, com.yunke.api.studio.model.NewShopCarRuleVO p39, java.util.List p40, boolean p41, int p42, int p43, java.util.List p44, int p45, Object p46)
    {
        int v2_1;
        if ((p45 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        int v3_4;
        if ((p45 & 2) == 0) {
            v3_4 = p19;
        } else {
            v3_4 = p17.name;
        }
        com.yunke.api.live.model.LivePlatform v4_1;
        if ((p45 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.livePlatform;
        }
        com.yunke.api.live.model.RoomType v5_1;
        if ((p45 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.roomType;
        }
        String v6_1;
        if ((p45 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.coverUrl;
        }
        String v7_1;
        if ((p45 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.thumbnail;
        }
        String v8_1;
        if ((p45 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.backgroundPath;
        }
        String v9_1;
        if ((p45 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.liveTitle;
        }
        boolean v10_1;
        if ((p45 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.isCoverEnabled;
        }
        boolean v11_1;
        if ((p45 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.coverSwitchMigrated;
        }
        java.util.List v12_1;
        if ((p45 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.components;
        }
        int v13_1;
        if ((p45 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.canvasWidth;
        }
        int v14_1;
        if ((p45 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.canvasHeight;
        }
        int v2_2;
        if ((p45 & 8192) == 0) {
            v2_2 = p31;
        } else {
            v2_2 = p17.createTime;
        }
        java.util.List v1_5;
        if ((p45 & 16384) == 0) {
            v1_5 = p33;
        } else {
            v1_5 = p17.updateTime;
        }
        int v3_3;
        if ((p45 & 32768) == 0) {
            v3_3 = p35;
        } else {
            v3_3 = p17.customDuration;
        }
        String v15_4;
        if ((p45 & 65536) == 0) {
            v15_4 = p36;
        } else {
            v15_4 = p17.durationByComponentId;
        }
        java.util.List v1_6;
        if ((p45 & 131072) == 0) {
            v1_6 = p37;
        } else {
            v1_6 = p17.liveRadio;
        }
        int v2_5;
        if ((p45 & 262144) == 0) {
            v2_5 = p38;
        } else {
            v2_5 = p17.micVolume;
        }
        java.util.List v1_7;
        if ((p45 & 524288) == 0) {
            v1_7 = p39;
        } else {
            v1_7 = p17.shopCarRule;
        }
        java.util.List v1_8;
        if ((p45 & 1048576) == 0) {
            v1_8 = p40;
        } else {
            v1_8 = p17.commentReplayItems;
        }
        java.util.List v1_1;
        if ((p45 & 2097152) == 0) {
            v1_1 = p41;
        } else {
            v1_1 = p17.isRemoteReply;
        }
        java.util.List v1_2;
        if ((p45 & 4194304) == 0) {
            v1_2 = p42;
        } else {
            v1_2 = p17.interactionReplyVoiceRatio;
        }
        java.util.List v1_3;
        if ((p45 & 8388608) == 0) {
            v1_3 = p43;
        } else {
            v1_3 = p17.userActionReplyVoiceRatio;
        }
        int v45_1;
        java.util.List v44_1;
        if ((p45 & 16777216) == 0) {
            v45_1 = p44;
            v44_1 = v1_3;
        } else {
            v44_1 = v1_3;
            v45_1 = p17.replyRules;
        }
        return p17.copy(v2_1, v3_4, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v2_2, v1_5, v3_3, v15_4, v1_6, v2_5, v1_7, v1_8, v1_1, v1_2, v44_1, v45_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final boolean component10()
    {
        return this.coverSwitchMigrated;
    }

    public final java.util.List component11()
    {
        return this.components;
    }

    public final int component12()
    {
        return this.canvasWidth;
    }

    public final int component13()
    {
        return this.canvasHeight;
    }

    public final long component14()
    {
        return this.createTime;
    }

    public final long component15()
    {
        return this.updateTime;
    }

    public final int component16()
    {
        return this.customDuration;
    }

    public final String component17()
    {
        return this.durationByComponentId;
    }

    public final int component18()
    {
        return this.liveRadio;
    }

    public final int component19()
    {
        return this.micVolume;
    }

    public final String component2()
    {
        return this.name;
    }

    public final com.yunke.api.studio.model.NewShopCarRuleVO component20()
    {
        return this.shopCarRule;
    }

    public final java.util.List component21()
    {
        return this.commentReplayItems;
    }

    public final boolean component22()
    {
        return this.isRemoteReply;
    }

    public final int component23()
    {
        return this.interactionReplyVoiceRatio;
    }

    public final int component24()
    {
        return this.userActionReplyVoiceRatio;
    }

    public final java.util.List component25()
    {
        return this.replyRules;
    }

    public final com.yunke.api.live.model.LivePlatform component3()
    {
        return this.livePlatform;
    }

    public final com.yunke.api.live.model.RoomType component4()
    {
        return this.roomType;
    }

    public final String component5()
    {
        return this.coverUrl;
    }

    public final String component6()
    {
        return this.thumbnail;
    }

    public final String component7()
    {
        return this.backgroundPath;
    }

    public final String component8()
    {
        return this.liveTitle;
    }

    public final boolean component9()
    {
        return this.isCoverEnabled;
    }

    public final com.yunke.api.studio.model.StudioLiveConfig copy(String p30, String p31, com.yunke.api.live.model.LivePlatform p32, com.yunke.api.live.model.RoomType p33, String p34, String p35, String p36, String p37, boolean p38, boolean p39, java.util.List p40, int p41, int p42, long p43, long p45, int p47, String p48, int p49, int p50, com.yunke.api.studio.model.NewShopCarRuleVO p51, java.util.List p52, boolean p53, int p54, int p55, java.util.List p56)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "components");
        return new com.yunke.api.studio.model.StudioLiveConfig(p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p45, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.studio.model.StudioLiveConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.studio.model.StudioLiveConfig) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.studio.model.StudioLiveConfig) p8).name)) {
                        if (this.livePlatform == ((com.yunke.api.studio.model.StudioLiveConfig) p8).livePlatform) {
                            if (this.roomType == ((com.yunke.api.studio.model.StudioLiveConfig) p8).roomType) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.coverUrl, ((com.yunke.api.studio.model.StudioLiveConfig) p8).coverUrl)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thumbnail, ((com.yunke.api.studio.model.StudioLiveConfig) p8).thumbnail)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.backgroundPath, ((com.yunke.api.studio.model.StudioLiveConfig) p8).backgroundPath)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTitle, ((com.yunke.api.studio.model.StudioLiveConfig) p8).liveTitle)) {
                                                if (this.isCoverEnabled == ((com.yunke.api.studio.model.StudioLiveConfig) p8).isCoverEnabled) {
                                                    if (this.coverSwitchMigrated == ((com.yunke.api.studio.model.StudioLiveConfig) p8).coverSwitchMigrated) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.components, ((com.yunke.api.studio.model.StudioLiveConfig) p8).components)) {
                                                            if (this.canvasWidth == ((com.yunke.api.studio.model.StudioLiveConfig) p8).canvasWidth) {
                                                                if (this.canvasHeight == ((com.yunke.api.studio.model.StudioLiveConfig) p8).canvasHeight) {
                                                                    if (this.createTime == ((com.yunke.api.studio.model.StudioLiveConfig) p8).createTime) {
                                                                        if (this.updateTime == ((com.yunke.api.studio.model.StudioLiveConfig) p8).updateTime) {
                                                                            if (this.customDuration == ((com.yunke.api.studio.model.StudioLiveConfig) p8).customDuration) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.durationByComponentId, ((com.yunke.api.studio.model.StudioLiveConfig) p8).durationByComponentId)) {
                                                                                    if (this.liveRadio == ((com.yunke.api.studio.model.StudioLiveConfig) p8).liveRadio) {
                                                                                        if (this.micVolume == ((com.yunke.api.studio.model.StudioLiveConfig) p8).micVolume) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopCarRule, ((com.yunke.api.studio.model.StudioLiveConfig) p8).shopCarRule)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentReplayItems, ((com.yunke.api.studio.model.StudioLiveConfig) p8).commentReplayItems)) {
                                                                                                    if (this.isRemoteReply == ((com.yunke.api.studio.model.StudioLiveConfig) p8).isRemoteReply) {
                                                                                                        if (this.interactionReplyVoiceRatio == ((com.yunke.api.studio.model.StudioLiveConfig) p8).interactionReplyVoiceRatio) {
                                                                                                            if (this.userActionReplyVoiceRatio == ((com.yunke.api.studio.model.StudioLiveConfig) p8).userActionReplyVoiceRatio) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyRules, ((com.yunke.api.studio.model.StudioLiveConfig) p8).replyRules)) {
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
            return 1;
        }
    }

    public final String getBackgroundPath()
    {
        return this.backgroundPath;
    }

    public final int getCanvasHeight()
    {
        return this.canvasHeight;
    }

    public final int getCanvasWidth()
    {
        return this.canvasWidth;
    }

    public final java.util.List getCommentReplayItems()
    {
        return this.commentReplayItems;
    }

    public final java.util.List getComponents()
    {
        return this.components;
    }

    public final boolean getCoverSwitchMigrated()
    {
        return this.coverSwitchMigrated;
    }

    public final String getCoverUrl()
    {
        return this.coverUrl;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final int getCustomDuration()
    {
        return this.customDuration;
    }

    public final String getDurationByComponentId()
    {
        return this.durationByComponentId;
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getInteractionReplyVoiceRatio()
    {
        return this.interactionReplyVoiceRatio;
    }

    public final com.yunke.api.live.model.LivePlatform getLivePlatform()
    {
        return this.livePlatform;
    }

    public final int getLiveRadio()
    {
        return this.liveRadio;
    }

    public final String getLiveTitle()
    {
        return this.liveTitle;
    }

    public final int getMicVolume()
    {
        return this.micVolume;
    }

    public final String getName()
    {
        return this.name;
    }

    public final java.util.List getReplyRules()
    {
        return this.replyRules;
    }

    public final com.yunke.api.live.model.RoomType getRoomType()
    {
        return this.roomType;
    }

    public final com.yunke.api.studio.model.NewShopCarRuleVO getShopCarRule()
    {
        return this.shopCarRule;
    }

    public final String getThumbnail()
    {
        return this.thumbnail;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public final int getUserActionReplyVoiceRatio()
    {
        return this.userActionReplyVoiceRatio;
    }

    public int hashCode()
    {
        int v0_26;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_26 = v0_0.hashCode();
        } else {
            v0_26 = 0;
        }
        int v2_17;
        int v0_21 = (((((((v0_26 * 31) + this.name.hashCode()) * 31) + this.livePlatform.hashCode()) * 31) + this.roomType.hashCode()) * 31);
        int v2_16 = this.coverUrl;
        if (v2_16 != 0) {
            v2_17 = v2_16.hashCode();
        } else {
            v2_17 = 0;
        }
        int v2_19;
        int v0_23 = ((v0_21 + v2_17) * 31);
        int v2_18 = this.thumbnail;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_21;
        int v0_25 = ((v0_23 + v2_19) * 31);
        int v2_20 = this.backgroundPath;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v2_23;
        int v0_28 = ((v0_25 + v2_21) * 31);
        int v2_22 = this.liveTitle;
        if (v2_22 != 0) {
            v2_23 = v2_22.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_43;
        int v0_47 = ((((((((((((((((((v0_28 + v2_23) * 31) + Boolean.hashCode(this.isCoverEnabled)) * 31) + Boolean.hashCode(this.coverSwitchMigrated)) * 31) + this.components.hashCode()) * 31) + Integer.hashCode(this.canvasWidth)) * 31) + Integer.hashCode(this.canvasHeight)) * 31) + Long.hashCode(this.createTime)) * 31) + Long.hashCode(this.updateTime)) * 31) + Integer.hashCode(this.customDuration)) * 31);
        int v2_42 = this.durationByComponentId;
        if (v2_42 != 0) {
            v2_43 = v2_42.hashCode();
        } else {
            v2_43 = 0;
        }
        int v2_3;
        int v0_5 = ((((((v0_47 + v2_43) * 31) + Integer.hashCode(this.liveRadio)) * 31) + Integer.hashCode(this.micVolume)) * 31);
        int v2_2 = this.shopCarRule;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_8 = ((v0_5 + v2_3) * 31);
        int v2_4 = this.commentReplayItems;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v0_16 = ((((((((v0_8 + v2_5) * 31) + Boolean.hashCode(this.isRemoteReply)) * 31) + Integer.hashCode(this.interactionReplyVoiceRatio)) * 31) + Integer.hashCode(this.userActionReplyVoiceRatio)) * 31);
        java.util.List v4_1 = this.replyRules;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_16 + v1);
    }

    public final boolean isCoverEnabled()
    {
        return this.isCoverEnabled;
    }

    public final boolean isRemoteReply()
    {
        return this.isRemoteReply;
    }

    public final void setBackgroundPath(String p1)
    {
        this.backgroundPath = p1;
        return;
    }

    public final void setCanvasHeight(int p1)
    {
        this.canvasHeight = p1;
        return;
    }

    public final void setCanvasWidth(int p1)
    {
        this.canvasWidth = p1;
        return;
    }

    public final void setCommentReplayItems(java.util.List p1)
    {
        this.commentReplayItems = p1;
        return;
    }

    public final void setComponents(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.components = p2;
        return;
    }

    public final void setCoverEnabled(boolean p1)
    {
        this.isCoverEnabled = p1;
        return;
    }

    public final void setCoverSwitchMigrated(boolean p1)
    {
        this.coverSwitchMigrated = p1;
        return;
    }

    public final void setCoverUrl(String p1)
    {
        this.coverUrl = p1;
        return;
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setCustomDuration(int p1)
    {
        this.customDuration = p1;
        return;
    }

    public final void setDurationByComponentId(String p1)
    {
        this.durationByComponentId = p1;
        return;
    }

    public final void setInteractionReplyVoiceRatio(int p1)
    {
        this.interactionReplyVoiceRatio = p1;
        return;
    }

    public final void setLivePlatform(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.livePlatform = p2;
        return;
    }

    public final void setLiveRadio(int p1)
    {
        this.liveRadio = p1;
        return;
    }

    public final void setLiveTitle(String p1)
    {
        this.liveTitle = p1;
        return;
    }

    public final void setMicVolume(int p1)
    {
        this.micVolume = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setRemoteReply(boolean p1)
    {
        this.isRemoteReply = p1;
        return;
    }

    public final void setReplyRules(java.util.List p1)
    {
        this.replyRules = p1;
        return;
    }

    public final void setRoomType(com.yunke.api.live.model.RoomType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.roomType = p2;
        return;
    }

    public final void setShopCarRule(com.yunke.api.studio.model.NewShopCarRuleVO p1)
    {
        this.shopCarRule = p1;
        return;
    }

    public final void setThumbnail(String p1)
    {
        this.thumbnail = p1;
        return;
    }

    public final void setUpdateTime(long p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setUserActionReplyVoiceRatio(int p1)
    {
        this.userActionReplyVoiceRatio = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.name;
        com.yunke.api.live.model.LivePlatform v3 = this.livePlatform;
        com.yunke.api.live.model.RoomType v4 = this.roomType;
        String v5 = this.coverUrl;
        String v6 = this.thumbnail;
        String v7 = this.backgroundPath;
        String v8 = this.liveTitle;
        boolean v9 = this.isCoverEnabled;
        boolean v10 = this.coverSwitchMigrated;
        java.util.List v11 = this.components;
        int v12 = this.canvasWidth;
        int v13 = this.canvasHeight;
        long v16 = this.createTime;
        long v18 = this.updateTime;
        int v14_2 = this.customDuration;
        String v20 = this.durationByComponentId;
        int v21 = this.liveRadio;
        int v22 = this.micVolume;
        com.yunke.api.studio.model.NewShopCarRuleVO v23 = this.shopCarRule;
        java.util.List v24 = this.commentReplayItems;
        boolean v25 = this.isRemoteReply;
        int v26 = this.interactionReplyVoiceRatio;
        String v15_7 = this.userActionReplyVoiceRatio;
        java.util.List v28_1 = this.replyRules;
        String v0_4 = new StringBuilder();
        int v27 = v15_7;
        v0_4.append("StudioLiveConfig(id=");
        v0_4.append(v1_0);
        v0_4.append(", name=");
        v0_4.append(v2);
        v0_4.append(", livePlatform=");
        v0_4.append(v3);
        v0_4.append(", roomType=");
        v0_4.append(v4);
        v0_4.append(", coverUrl=");
        v0_4.append(v5);
        v0_4.append(", thumbnail=");
        v0_4.append(v6);
        v0_4.append(", backgroundPath=");
        v0_4.append(v7);
        v0_4.append(", liveTitle=");
        v0_4.append(v8);
        v0_4.append(", isCoverEnabled=");
        v0_4.append(v9);
        v0_4.append(", coverSwitchMigrated=");
        v0_4.append(v10);
        v0_4.append(", components=");
        v0_4.append(v11);
        v0_4.append(", canvasWidth=");
        v0_4.append(v12);
        v0_4.append(", canvasHeight=");
        v0_4.append(v13);
        v0_4.append(", createTime=");
        v0_4.append(v16);
        v0_4.append(", updateTime=");
        v0_4.append(v18);
        v0_4.append(", customDuration=");
        v0_4.append(v14_2);
        v0_4.append(", durationByComponentId=");
        v0_4.append(v20);
        v0_4.append(", liveRadio=");
        v0_4.append(v21);
        v0_4.append(", micVolume=");
        v0_4.append(v22);
        v0_4.append(", shopCarRule=");
        v0_4.append(v23);
        v0_4.append(", commentReplayItems=");
        v0_4.append(v24);
        v0_4.append(", isRemoteReply=");
        v0_4.append(v25);
        v0_4.append(", interactionReplyVoiceRatio=");
        v0_4.append(v26);
        v0_4.append(", userActionReplyVoiceRatio=");
        v0_4.append(v27);
        v0_4.append(", replyRules=");
        v0_4.append(v28_1);
        v0_4.append(")");
        return v0_4.toString();
    }
}
