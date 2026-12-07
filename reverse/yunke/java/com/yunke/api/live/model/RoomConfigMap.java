package com.yunke.api.live.model;
public final class RoomConfigMap {
    private final String backgroundPath;
    private final String canvasHeight;
    private final String canvasWidth;
    private final String commentReplayItems;
    private final String components;
    private final String coverSwitchMigrated;
    private final String createTime;
    private final String customDuration;
    private final String durationByComponentId;
    private final String interactionReplyVoiceRatio;
    private final String isCoverEnabled;
    private final String isRemoteReply;
    private final String liveScriptId;
    private final String replyRules;
    private final String roomType;
    private final String updateTime;
    private final String userActionReplyVoiceRatio;

    public RoomConfigMap(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17)
    {
        this.backgroundPath = p1;
        this.replyRules = p2;
        this.canvasWidth = p3;
        this.canvasHeight = p4;
        this.components = p5;
        this.customDuration = p6;
        this.updateTime = p7;
        this.createTime = p8;
        this.isRemoteReply = p9;
        this.isCoverEnabled = p10;
        this.commentReplayItems = p11;
        this.durationByComponentId = p12;
        this.interactionReplyVoiceRatio = p13;
        this.userActionReplyVoiceRatio = p14;
        this.roomType = p15;
        this.liveScriptId = p16;
        this.coverSwitchMigrated = p17;
        return;
    }

    public synthetic RoomConfigMap(String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, int p39, kotlin.jvm.internal.DefaultConstructorMarker p40)
    {
        String v16;
        if ((p39 & 4096) == 0) {
            v16 = p34;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p39 & 8192) == 0) {
            v17 = p35;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p39 & 16384) == 0) {
            v18 = p36;
        } else {
            v18 = 0;
        }
        String v19;
        if ((32768 & p39) == 0) {
            v19 = p37;
        } else {
            v19 = 0;
        }
        String v20;
        if ((p39 & 65536) == 0) {
            v20 = p38;
        } else {
            v20 = 0;
        }
        this(p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, v16, v17, v18, v19, v20);
        return;
    }

    public static synthetic com.yunke.api.live.model.RoomConfigMap copy$default(com.yunke.api.live.model.RoomConfigMap p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, int p35, Object p36)
    {
        String v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.backgroundPath;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.replyRules;
        }
        String v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.canvasWidth;
        }
        String v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.canvasHeight;
        }
        String v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.components;
        }
        String v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.customDuration;
        }
        String v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.updateTime;
        }
        String v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.createTime;
        }
        String v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.isRemoteReply;
        }
        String v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.isCoverEnabled;
        }
        String v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.commentReplayItems;
        }
        String v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.durationByComponentId;
        }
        String v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.interactionReplyVoiceRatio;
        }
        String v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.userActionReplyVoiceRatio;
        }
        String v2_3;
        com.yunke.api.live.model.RoomConfigMap v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.roomType;
        }
        String v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.liveScriptId;
        }
        String v35_1;
        String v27_1;
        String v20_1;
        String v23_1;
        String v32_1;
        String v31_1;
        String v30_1;
        String v21_1;
        String v22_1;
        String v25_1;
        String v24_1;
        com.yunke.api.live.model.RoomConfigMap v18_1;
        com.yunke.api.live.model.RoomConfigMap v19_1;
        String v33_1;
        String v34_1;
        String v29_1;
        String v28_1;
        String v26_1;
        if ((p35 & 65536) == 0) {
            v35_1 = p34;
            v34_1 = v1_1;
            v19_1 = v18_2;
            v18_1 = p17;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
        } else {
            v34_1 = v1_1;
            v35_1 = p17.coverSwitchMigrated;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
            v19_1 = v18_2;
            v18_1 = p17;
        }
        return v18_1.copy(v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1);
    }

    public final String component1()
    {
        return this.backgroundPath;
    }

    public final String component10()
    {
        return this.isCoverEnabled;
    }

    public final String component11()
    {
        return this.commentReplayItems;
    }

    public final String component12()
    {
        return this.durationByComponentId;
    }

    public final String component13()
    {
        return this.interactionReplyVoiceRatio;
    }

    public final String component14()
    {
        return this.userActionReplyVoiceRatio;
    }

    public final String component15()
    {
        return this.roomType;
    }

    public final String component16()
    {
        return this.liveScriptId;
    }

    public final String component17()
    {
        return this.coverSwitchMigrated;
    }

    public final String component2()
    {
        return this.replyRules;
    }

    public final String component3()
    {
        return this.canvasWidth;
    }

    public final String component4()
    {
        return this.canvasHeight;
    }

    public final String component5()
    {
        return this.components;
    }

    public final String component6()
    {
        return this.customDuration;
    }

    public final String component7()
    {
        return this.updateTime;
    }

    public final String component8()
    {
        return this.createTime;
    }

    public final String component9()
    {
        return this.isRemoteReply;
    }

    public final com.yunke.api.live.model.RoomConfigMap copy(String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35)
    {
        return new com.yunke.api.live.model.RoomConfigMap(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.RoomConfigMap)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.backgroundPath, ((com.yunke.api.live.model.RoomConfigMap) p5).backgroundPath)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyRules, ((com.yunke.api.live.model.RoomConfigMap) p5).replyRules)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.canvasWidth, ((com.yunke.api.live.model.RoomConfigMap) p5).canvasWidth)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.canvasHeight, ((com.yunke.api.live.model.RoomConfigMap) p5).canvasHeight)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.components, ((com.yunke.api.live.model.RoomConfigMap) p5).components)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customDuration, ((com.yunke.api.live.model.RoomConfigMap) p5).customDuration)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.api.live.model.RoomConfigMap) p5).updateTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.api.live.model.RoomConfigMap) p5).createTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.isRemoteReply, ((com.yunke.api.live.model.RoomConfigMap) p5).isRemoteReply)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isCoverEnabled, ((com.yunke.api.live.model.RoomConfigMap) p5).isCoverEnabled)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentReplayItems, ((com.yunke.api.live.model.RoomConfigMap) p5).commentReplayItems)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.durationByComponentId, ((com.yunke.api.live.model.RoomConfigMap) p5).durationByComponentId)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactionReplyVoiceRatio, ((com.yunke.api.live.model.RoomConfigMap) p5).interactionReplyVoiceRatio)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userActionReplyVoiceRatio, ((com.yunke.api.live.model.RoomConfigMap) p5).userActionReplyVoiceRatio)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomType, ((com.yunke.api.live.model.RoomConfigMap) p5).roomType)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveScriptId, ((com.yunke.api.live.model.RoomConfigMap) p5).liveScriptId)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.coverSwitchMigrated, ((com.yunke.api.live.model.RoomConfigMap) p5).coverSwitchMigrated)) {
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
            return 1;
        }
    }

    public final String getBackgroundPath()
    {
        return this.backgroundPath;
    }

    public final String getCanvasHeight()
    {
        return this.canvasHeight;
    }

    public final String getCanvasWidth()
    {
        return this.canvasWidth;
    }

    public final String getCommentReplayItems()
    {
        return this.commentReplayItems;
    }

    public final String getComponents()
    {
        return this.components;
    }

    public final String getCoverSwitchMigrated()
    {
        return this.coverSwitchMigrated;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getCustomDuration()
    {
        return this.customDuration;
    }

    public final String getDurationByComponentId()
    {
        return this.durationByComponentId;
    }

    public final String getInteractionReplyVoiceRatio()
    {
        return this.interactionReplyVoiceRatio;
    }

    public final String getLiveScriptId()
    {
        return this.liveScriptId;
    }

    public final String getReplyRules()
    {
        return this.replyRules;
    }

    public final String getRoomType()
    {
        return this.roomType;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserActionReplyVoiceRatio()
    {
        return this.userActionReplyVoiceRatio;
    }

    public int hashCode()
    {
        int v0_14;
        int v0_0 = this.backgroundPath;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_14 = v0_0.hashCode();
        } else {
            v0_14 = 0;
        }
        int v2_0;
        int v0_21 = (v0_14 * 31);
        int v2_20 = this.replyRules;
        if (v2_20 != 0) {
            v2_0 = v2_20.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_5;
        int v0_7 = ((v0_21 + v2_0) * 31);
        int v2_4 = this.canvasWidth;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_9 = ((v0_7 + v2_5) * 31);
        int v2_6 = this.canvasHeight;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_11 = ((v0_9 + v2_7) * 31);
        int v2_8 = this.components;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v2_11;
        int v0_13 = ((v0_11 + v2_9) * 31);
        int v2_10 = this.customDuration;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_13;
        int v0_16 = ((v0_13 + v2_11) * 31);
        int v2_12 = this.updateTime;
        if (v2_12 != 0) {
            v2_13 = v2_12.hashCode();
        } else {
            v2_13 = 0;
        }
        int v2_15;
        int v0_18 = ((v0_16 + v2_13) * 31);
        int v2_14 = this.createTime;
        if (v2_14 != 0) {
            v2_15 = v2_14.hashCode();
        } else {
            v2_15 = 0;
        }
        int v2_17;
        int v0_20 = ((v0_18 + v2_15) * 31);
        int v2_16 = this.isRemoteReply;
        if (v2_16 != 0) {
            v2_17 = v2_16.hashCode();
        } else {
            v2_17 = 0;
        }
        int v2_19;
        int v0_23 = ((v0_20 + v2_17) * 31);
        int v2_18 = this.isCoverEnabled;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_22;
        int v0_25 = ((v0_23 + v2_19) * 31);
        int v2_21 = this.commentReplayItems;
        if (v2_21 != 0) {
            v2_22 = v2_21.hashCode();
        } else {
            v2_22 = 0;
        }
        int v2_24;
        int v0_27 = ((v0_25 + v2_22) * 31);
        int v2_23 = this.durationByComponentId;
        if (v2_23 != 0) {
            v2_24 = v2_23.hashCode();
        } else {
            v2_24 = 0;
        }
        int v2_26;
        int v0_29 = ((v0_27 + v2_24) * 31);
        int v2_25 = this.interactionReplyVoiceRatio;
        if (v2_25 != 0) {
            v2_26 = v2_25.hashCode();
        } else {
            v2_26 = 0;
        }
        int v2_28;
        int v0_31 = ((v0_29 + v2_26) * 31);
        int v2_27 = this.userActionReplyVoiceRatio;
        if (v2_27 != 0) {
            v2_28 = v2_27.hashCode();
        } else {
            v2_28 = 0;
        }
        int v2_1;
        int v0_33 = ((v0_31 + v2_28) * 31);
        int v2_29 = this.roomType;
        if (v2_29 != 0) {
            v2_1 = v2_29.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_2 = ((v0_33 + v2_1) * 31);
        int v2_2 = this.liveScriptId;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v0_4 = ((v0_2 + v2_3) * 31);
        String v3_1 = this.coverSwitchMigrated;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public final String isCoverEnabled()
    {
        return this.isCoverEnabled;
    }

    public final String isRemoteReply()
    {
        return this.isRemoteReply;
    }

    public String toString()
    {
        String v1_0 = this.backgroundPath;
        String v2 = this.replyRules;
        String v3 = this.canvasWidth;
        String v4 = this.canvasHeight;
        String v5 = this.components;
        String v6 = this.customDuration;
        String v7 = this.updateTime;
        String v8 = this.createTime;
        String v9 = this.isRemoteReply;
        String v10 = this.isCoverEnabled;
        String v11 = this.commentReplayItems;
        String v12 = this.durationByComponentId;
        String v13 = this.interactionReplyVoiceRatio;
        String v14 = this.userActionReplyVoiceRatio;
        String v16 = this.roomType;
        String v15_1 = this.liveScriptId;
        String v18_1 = this.coverSwitchMigrated;
        String v0_3 = new StringBuilder();
        String v17 = v15_1;
        v0_3.append("RoomConfigMap(backgroundPath=");
        v0_3.append(v1_0);
        v0_3.append(", replyRules=");
        v0_3.append(v2);
        v0_3.append(", canvasWidth=");
        v0_3.append(v3);
        v0_3.append(", canvasHeight=");
        v0_3.append(v4);
        v0_3.append(", components=");
        v0_3.append(v5);
        v0_3.append(", customDuration=");
        v0_3.append(v6);
        v0_3.append(", updateTime=");
        v0_3.append(v7);
        v0_3.append(", createTime=");
        v0_3.append(v8);
        v0_3.append(", isRemoteReply=");
        v0_3.append(v9);
        v0_3.append(", isCoverEnabled=");
        v0_3.append(v10);
        v0_3.append(", commentReplayItems=");
        v0_3.append(v11);
        v0_3.append(", durationByComponentId=");
        v0_3.append(v12);
        v0_3.append(", interactionReplyVoiceRatio=");
        v0_3.append(v13);
        v0_3.append(", userActionReplyVoiceRatio=");
        v0_3.append(v14);
        v0_3.append(", roomType=");
        v0_3.append(v16);
        v0_3.append(", liveScriptId=");
        v0_3.append(v17);
        v0_3.append(", coverSwitchMigrated=");
        v0_3.append(v18_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
