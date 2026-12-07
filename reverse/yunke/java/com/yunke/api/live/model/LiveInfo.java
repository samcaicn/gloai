package com.yunke.api.live.model;
public final class LiveInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String backgroundPath;
    private java.util.List components;
    private String componentsContent;
    private String durationByComponentId;
    private Boolean hasCameraComponent;
    private int hbxUseInteractionType;
    private String humanRoomId;
    private Integer humanScriptId;
    private String humanType;
    private int interactionAudioPlayMode;
    private com.yunke.api.rpa.model.InteractionNewRule interactionNewRule;
    private int interactionReplyVoiceRatio;
    private Integer interactionVoiceVolume;
    private Boolean isNeedReplaceImage;
    private String liveTaskId;
    private String platformPackage;
    private final String roomName;
    private String roomNumber;
    private final String roomThumbnail;
    private com.yunke.api.live.model.RoomType roomType;
    private com.yunke.api.rpa.model.ShopCarRule shopCarRule;
    private final com.yunke.api.live.model.TaskInfo taskInfo;
    private final String taskType;
    private boolean timerTask;
    private int userActionReplyVoiceRatio;
    private final String yunkeRoomId;

    static LiveInfo()
    {
        com.yunke.api.live.model.LiveInfo.CREATOR = new com.yunke.api.live.model.LiveInfo$Creator();
        return;
    }

    public LiveInfo(com.yunke.api.live.model.TaskInfo p4, String p5, String p6, String p7, com.yunke.api.rpa.model.InteractionNewRule p8, com.yunke.api.rpa.model.ShopCarRule p9, Integer p10, int p11, int p12, int p13, Integer p14, String p15, String p16, int p17, String p18, String p19, String p20, String p21, com.yunke.api.live.model.RoomType p22, java.util.List p23, String p24, String p25, String p26, boolean p27)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "components");
        this.taskInfo = p4;
        this.taskType = p5;
        this.liveTaskId = p6;
        this.roomNumber = p7;
        this.interactionNewRule = p8;
        this.shopCarRule = p9;
        this.interactionVoiceVolume = p10;
        this.interactionAudioPlayMode = p11;
        this.interactionReplyVoiceRatio = p12;
        this.userActionReplyVoiceRatio = p13;
        this.humanScriptId = p14;
        this.humanType = p15;
        this.humanRoomId = p16;
        this.hbxUseInteractionType = p17;
        this.platformPackage = p18;
        this.yunkeRoomId = p19;
        this.roomName = p20;
        this.roomThumbnail = p21;
        this.roomType = p22;
        this.components = p23;
        this.componentsContent = p24;
        this.durationByComponentId = p25;
        this.backgroundPath = p26;
        this.timerTask = p27;
        return;
    }

    public synthetic LiveInfo(com.yunke.api.live.model.TaskInfo p25, String p26, String p27, String p28, com.yunke.api.rpa.model.InteractionNewRule p29, com.yunke.api.rpa.model.ShopCarRule p30, Integer p31, int p32, int p33, int p34, Integer p35, String p36, String p37, int p38, String p39, String p40, String p41, String p42, com.yunke.api.live.model.RoomType p43, java.util.List p44, String p45, String p46, String p47, boolean p48, int p49, kotlin.jvm.internal.DefaultConstructorMarker p50)
    {
        String v1_1;
        if ((p49 & 2) == 0) {
            v1_1 = p26;
        } else {
            v1_1 = "live";
        }
        String v2_1;
        String v3 = 0;
        if ((p49 & 4) == 0) {
            v2_1 = p27;
        } else {
            v2_1 = 0;
        }
        String v4_1;
        if ((p49 & 8) == 0) {
            v4_1 = p28;
        } else {
            v4_1 = 0;
        }
        com.yunke.api.rpa.model.InteractionNewRule v5_1;
        if ((p49 & 16) == 0) {
            v5_1 = p29;
        } else {
            v5_1 = 0;
        }
        com.yunke.api.rpa.model.ShopCarRule v6_1;
        if ((p49 & 32) == 0) {
            v6_1 = p30;
        } else {
            v6_1 = 0;
        }
        Integer v7_1;
        if ((p49 & 64) == 0) {
            v7_1 = p31;
        } else {
            v7_1 = 0;
        }
        int v8_1;
        if ((p49 & 128) == 0) {
            v8_1 = p32;
        } else {
            v8_1 = 1;
        }
        int v9_1;
        int v10 = 50;
        if ((p49 & 256) == 0) {
            v9_1 = p33;
        } else {
            v9_1 = 50;
        }
        if ((p49 & 512) == 0) {
            v10 = p34;
        }
        Integer v11_2;
        if ((p49 & 1024) == 0) {
            v11_2 = p35;
        } else {
            v11_2 = 0;
        }
        String v12_1;
        if ((p49 & 2048) == 0) {
            v12_1 = p36;
        } else {
            v12_1 = 0;
        }
        String v13_1;
        if ((p49 & 4096) == 0) {
            v13_1 = p37;
        } else {
            v13_1 = 0;
        }
        int v14_1;
        if ((p49 & 8192) == 0) {
            v14_1 = p38;
        } else {
            v14_1 = 2;
        }
        String v15_1;
        if ((p49 & 16384) == 0) {
            v15_1 = p39;
        } else {
            v15_1 = 0;
        }
        String v16_2;
        if ((p49 & 32768) == 0) {
            v16_2 = p40;
        } else {
            v16_2 = 0;
        }
        String v17_2;
        if ((p49 & 65536) == 0) {
            v17_2 = p41;
        } else {
            v17_2 = 0;
        }
        String v18_2;
        if ((p49 & 131072) == 0) {
            v18_2 = p42;
        } else {
            v18_2 = 0;
        }
        com.yunke.api.live.model.RoomType v19_2;
        if ((p49 & 262144) == 0) {
            v19_2 = p43;
        } else {
            v19_2 = com.yunke.api.live.model.RoomType.NORMAL;
        }
        java.util.List v20_2;
        if ((p49 & 524288) == 0) {
            v20_2 = p44;
        } else {
            v20_2 = kotlin.collections.o.j();
        }
        String v21_2;
        if ((p49 & 1048576) == 0) {
            v21_2 = p45;
        } else {
            v21_2 = 0;
        }
        String v22_2;
        if ((p49 & 2097152) == 0) {
            v22_2 = p46;
        } else {
            v22_2 = 0;
        }
        if ((p49 & 4194304) == 0) {
            v3 = p47;
        }
        if ((p49 & 8388608) == 0) {
            p50 = p48;
        } else {
            p50 = 0;
        }
        this(p25, v1_1, v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10, v11_2, v12_1, v13_1, v14_1, v15_1, v16_2, v17_2, v18_2, v19_2, v20_2, v21_2, v22_2, v3, p50);
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveInfo copy$default(com.yunke.api.live.model.LiveInfo p17, com.yunke.api.live.model.TaskInfo p18, String p19, String p20, String p21, com.yunke.api.rpa.model.InteractionNewRule p22, com.yunke.api.rpa.model.ShopCarRule p23, Integer p24, int p25, int p26, int p27, Integer p28, String p29, String p30, int p31, String p32, String p33, String p34, String p35, com.yunke.api.live.model.RoomType p36, java.util.List p37, String p38, String p39, String p40, boolean p41, int p42, Object p43)
    {
        String v2_1;
        if ((p42 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.taskInfo;
        }
        String v3_1;
        if ((p42 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.taskType;
        }
        String v4_1;
        if ((p42 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.liveTaskId;
        }
        String v5_1;
        if ((p42 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.roomNumber;
        }
        com.yunke.api.rpa.model.InteractionNewRule v6_1;
        if ((p42 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.interactionNewRule;
        }
        com.yunke.api.rpa.model.ShopCarRule v7_1;
        if ((p42 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.shopCarRule;
        }
        Integer v8_1;
        if ((p42 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.interactionVoiceVolume;
        }
        int v9_1;
        if ((p42 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.interactionAudioPlayMode;
        }
        int v10_1;
        if ((p42 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.interactionReplyVoiceRatio;
        }
        int v11_1;
        if ((p42 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.userActionReplyVoiceRatio;
        }
        Integer v12_1;
        if ((p42 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.humanScriptId;
        }
        String v13_1;
        if ((p42 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.humanType;
        }
        String v14_1;
        if ((p42 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.humanRoomId;
        }
        int v15_1;
        if ((p42 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.hbxUseInteractionType;
        }
        String v2_3;
        if ((p42 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.platformPackage;
        }
        boolean v1_4;
        if ((p42 & 32768) == 0) {
            v1_4 = p33;
        } else {
            v1_4 = p17.yunkeRoomId;
        }
        boolean v1_5;
        if ((p42 & 65536) == 0) {
            v1_5 = p34;
        } else {
            v1_5 = p17.roomName;
        }
        boolean v1_6;
        if ((p42 & 131072) == 0) {
            v1_6 = p35;
        } else {
            v1_6 = p17.roomThumbnail;
        }
        boolean v1_7;
        if ((p42 & 262144) == 0) {
            v1_7 = p36;
        } else {
            v1_7 = p17.roomType;
        }
        boolean v1_8;
        if ((p42 & 524288) == 0) {
            v1_8 = p37;
        } else {
            v1_8 = p17.components;
        }
        boolean v1_9;
        if ((p42 & 1048576) == 0) {
            v1_9 = p38;
        } else {
            v1_9 = p17.componentsContent;
        }
        boolean v1_1;
        if ((p42 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.durationByComponentId;
        }
        boolean v1_2;
        if ((p42 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.backgroundPath;
        }
        String v42_1;
        boolean v41_1;
        if ((p42 & 8388608) == 0) {
            v42_1 = p41;
            v41_1 = v1_2;
        } else {
            v41_1 = v1_2;
            v42_1 = p17.timerTask;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_4, v1_5, v1_6, v1_7, v1_8, v1_9, v1_1, v41_1, v42_1);
    }

    private final boolean coversFullCanvas(com.yunke.api.studio.model.BaseComponent p4)
    {
        if ((p4.getX() > 1065353216) || ((p4.getY() > 1065353216) || (((p4.getWidth() + 1056964608) < ((float) p4.getCanvasWidth())) || ((p4.getHeight() + 1056964608) < ((float) p4.getCanvasHeight()))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic void getHasCameraComponent$annotations()
    {
        return;
    }

    public static synthetic void isNeedReplaceImage$annotations()
    {
        return;
    }

    private final boolean isStudioCameraTopFullscreenOpaqueCoveringBelow()
    {
        int v0_0 = this.components;
        boolean v1_1 = new java.util.ArrayList();
        int v0_5 = v0_0.iterator();
        while (v0_5.hasNext()) {
            int v2_2 = v0_5.next();
            int v3_6 = ((com.yunke.api.studio.model.BaseComponent) v2_2);
            if ((v3_6.getHasLayer()) && (v3_6.isVisible())) {
                v1_1.add(v2_2);
            }
        }
        if (!v1_1.isEmpty()) {
            int v0_1 = v1_1.iterator();
            if (!v0_1.hasNext()) {
                boolean v8_1 = new java.util.NoSuchElementException;
                v8_1();
                throw v8_1;
            } else {
                int v3_3 = ((com.yunke.api.studio.model.BaseComponent) v0_1.next()).getZIndex();
                while (v0_1.hasNext()) {
                    int v4_5 = ((com.yunke.api.studio.model.BaseComponent) v0_1.next()).getZIndex();
                    if (v3_3 < v4_5) {
                        v3_3 = v4_5;
                    }
                }
                int v0_3 = new java.util.ArrayList();
                int v4_1 = v1_1.size();
                int v5 = 0;
                while (v5 < v4_1) {
                    Object v6 = v1_1.get(v5);
                    v5++;
                    if (((com.yunke.api.studio.model.BaseComponent) v6).getZIndex() == v3_3) {
                        v0_3.add(v6);
                    }
                }
                if (v0_3.size() == 1) {
                    int v0_6;
                    int v0_4 = kotlin.collections.CollectionsKt___CollectionsKt.w0(v0_3);
                    if (!(v0_4 instanceof com.yunke.api.studio.model.CameraComponent)) {
                        v0_6 = 0;
                    } else {
                        v0_6 = ((com.yunke.api.studio.model.CameraComponent) v0_4);
                    }
                    if (v0_6 != 0) {
                        if (!v0_6.isGreenMattingEnabled()) {
                            if (v0_6.getAlpha() >= 1065336439) {
                                if ((!v0_6.isFullScreen()) && (!this.coversFullCanvas(v0_6))) {
                                    return 0;
                                } else {
                                    return 1;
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
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.api.live.model.TaskInfo component1()
    {
        return this.taskInfo;
    }

    public final int component10()
    {
        return this.userActionReplyVoiceRatio;
    }

    public final Integer component11()
    {
        return this.humanScriptId;
    }

    public final String component12()
    {
        return this.humanType;
    }

    public final String component13()
    {
        return this.humanRoomId;
    }

    public final int component14()
    {
        return this.hbxUseInteractionType;
    }

    public final String component15()
    {
        return this.platformPackage;
    }

    public final String component16()
    {
        return this.yunkeRoomId;
    }

    public final String component17()
    {
        return this.roomName;
    }

    public final String component18()
    {
        return this.roomThumbnail;
    }

    public final com.yunke.api.live.model.RoomType component19()
    {
        return this.roomType;
    }

    public final String component2()
    {
        return this.taskType;
    }

    public final java.util.List component20()
    {
        return this.components;
    }

    public final String component21()
    {
        return this.componentsContent;
    }

    public final String component22()
    {
        return this.durationByComponentId;
    }

    public final String component23()
    {
        return this.backgroundPath;
    }

    public final boolean component24()
    {
        return this.timerTask;
    }

    public final String component3()
    {
        return this.liveTaskId;
    }

    public final String component4()
    {
        return this.roomNumber;
    }

    public final com.yunke.api.rpa.model.InteractionNewRule component5()
    {
        return this.interactionNewRule;
    }

    public final com.yunke.api.rpa.model.ShopCarRule component6()
    {
        return this.shopCarRule;
    }

    public final Integer component7()
    {
        return this.interactionVoiceVolume;
    }

    public final int component8()
    {
        return this.interactionAudioPlayMode;
    }

    public final int component9()
    {
        return this.interactionReplyVoiceRatio;
    }

    public final com.yunke.api.live.model.LiveInfo copy(com.yunke.api.live.model.TaskInfo p27, String p28, String p29, String p30, com.yunke.api.rpa.model.InteractionNewRule p31, com.yunke.api.rpa.model.ShopCarRule p32, Integer p33, int p34, int p35, int p36, Integer p37, String p38, String p39, int p40, String p41, String p42, String p43, String p44, com.yunke.api.live.model.RoomType p45, java.util.List p46, String p47, String p48, String p49, boolean p50)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "taskInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "taskType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "components");
        return new com.yunke.api.live.model.LiveInfo(p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LiveInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskInfo, ((com.yunke.api.live.model.LiveInfo) p5).taskInfo)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, ((com.yunke.api.live.model.LiveInfo) p5).taskType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTaskId, ((com.yunke.api.live.model.LiveInfo) p5).liveTaskId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomNumber, ((com.yunke.api.live.model.LiveInfo) p5).roomNumber)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactionNewRule, ((com.yunke.api.live.model.LiveInfo) p5).interactionNewRule)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.shopCarRule, ((com.yunke.api.live.model.LiveInfo) p5).shopCarRule)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactionVoiceVolume, ((com.yunke.api.live.model.LiveInfo) p5).interactionVoiceVolume)) {
                                            if (this.interactionAudioPlayMode == ((com.yunke.api.live.model.LiveInfo) p5).interactionAudioPlayMode) {
                                                if (this.interactionReplyVoiceRatio == ((com.yunke.api.live.model.LiveInfo) p5).interactionReplyVoiceRatio) {
                                                    if (this.userActionReplyVoiceRatio == ((com.yunke.api.live.model.LiveInfo) p5).userActionReplyVoiceRatio) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.humanScriptId, ((com.yunke.api.live.model.LiveInfo) p5).humanScriptId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.humanType, ((com.yunke.api.live.model.LiveInfo) p5).humanType)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.humanRoomId, ((com.yunke.api.live.model.LiveInfo) p5).humanRoomId)) {
                                                                    if (this.hbxUseInteractionType == ((com.yunke.api.live.model.LiveInfo) p5).hbxUseInteractionType) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.platformPackage, ((com.yunke.api.live.model.LiveInfo) p5).platformPackage)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.yunkeRoomId, ((com.yunke.api.live.model.LiveInfo) p5).yunkeRoomId)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomName, ((com.yunke.api.live.model.LiveInfo) p5).roomName)) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomThumbnail, ((com.yunke.api.live.model.LiveInfo) p5).roomThumbnail)) {
                                                                                        if (this.roomType == ((com.yunke.api.live.model.LiveInfo) p5).roomType) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.components, ((com.yunke.api.live.model.LiveInfo) p5).components)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.componentsContent, ((com.yunke.api.live.model.LiveInfo) p5).componentsContent)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.durationByComponentId, ((com.yunke.api.live.model.LiveInfo) p5).durationByComponentId)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.backgroundPath, ((com.yunke.api.live.model.LiveInfo) p5).backgroundPath)) {
                                                                                                            if (this.timerTask == ((com.yunke.api.live.model.LiveInfo) p5).timerTask) {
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
            return 1;
        }
    }

    public final String getBackgroundPath()
    {
        return this.backgroundPath;
    }

    public final java.util.List getComponents()
    {
        return this.components;
    }

    public final String getComponentsContent()
    {
        return this.componentsContent;
    }

    public final String getComponentsJson()
    {
        com.google.gson.Gson v0_0 = this.componentsContent;
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            return this.componentsContent;
        } else {
            String v1 = 0;
            try {
                if (!this.components.isEmpty()) {
                    v1 = com.android.sdk.net.core.json.GsonUtils.gson().toJson(this.components);
                }
            } catch (Exception) {
            }
            return v1;
        }
    }

    public final java.util.List getDirectPlayMoeVideoList()
    {
        java.util.ArrayList v3_0;
        java.util.ArrayList v0_3 = this.taskInfo.getLiveVideoLayerConfig();
        if (v0_3 == null) {
            v3_0 = 0;
        } else {
            java.util.ArrayList v0_7 = v0_3.getVideoLayerItemInfo();
            if (v0_7 == null) {
            } else {
                java.util.ArrayList v0_1 = v0_7.getVideoInfos();
                if (v0_1 == null) {
                } else {
                    v3_0 = new java.util.ArrayList(kotlin.collections.p.t(v0_1, 10));
                    java.util.ArrayList v0_2 = v0_1.iterator();
                    while (v0_2.hasNext()) {
                        v3_0.add(((com.yunke.api.live.model.VideoInfo) v0_2.next()).getRealSourceUrl());
                    }
                }
            }
        }
        if ((v3_0 != null) && (!v3_0.isEmpty())) {
            return v3_0;
        } else {
            java.util.ArrayList v0_5;
            boolean v5_2 = this.taskInfo.getLiveGreenLayerConfig();
            if (!v5_2) {
                v0_5 = 0;
            } else {
                boolean v5_3 = v5_2.getFrontVideoLayerItemInfo();
                if (!v5_3) {
                } else {
                    boolean v5_4 = v5_3.getVideoInfos();
                    if (!v5_4) {
                    } else {
                        v0_5 = new java.util.ArrayList(kotlin.collections.p.t(v5_4, 10));
                        boolean v5_5 = v5_4.iterator();
                        while (v5_5.hasNext()) {
                            v0_5.add(((com.yunke.api.live.model.VideoInfo) v5_5.next()).getRealSourceUrl());
                        }
                    }
                }
            }
            if ((v0_5 != null) && (!v0_5.isEmpty())) {
                return v0_5;
            } else {
                return 0;
            }
        }
    }

    public final String getDurationByComponentId()
    {
        return this.durationByComponentId;
    }

    public final Boolean getHasCameraComponent()
    {
        return this.hasCameraComponent;
    }

    public final int getHbxUseInteractionType()
    {
        return this.hbxUseInteractionType;
    }

    public final String getHumanRoomId()
    {
        return this.humanRoomId;
    }

    public final Integer getHumanScriptId()
    {
        return this.humanScriptId;
    }

    public final String getHumanType()
    {
        return this.humanType;
    }

    public final int getInteractionAudioPlayMode()
    {
        return this.interactionAudioPlayMode;
    }

    public final com.yunke.api.rpa.model.InteractionNewRule getInteractionNewRule()
    {
        return this.interactionNewRule;
    }

    public final int getInteractionReplyVoiceRatio()
    {
        return this.interactionReplyVoiceRatio;
    }

    public final Integer getInteractionVoiceVolume()
    {
        return this.interactionVoiceVolume;
    }

    public final String getLiveTaskId()
    {
        return this.liveTaskId;
    }

    public final String getPlatformPackage()
    {
        return this.platformPackage;
    }

    public final String getRealRoomCode()
    {
        return this.liveTaskId;
    }

    public final String getRoomName()
    {
        return this.roomName;
    }

    public final String getRoomNumber()
    {
        return this.roomNumber;
    }

    public final String getRoomThumbnail()
    {
        return this.roomThumbnail;
    }

    public final com.yunke.api.live.model.RoomType getRoomType()
    {
        return this.roomType;
    }

    public final com.yunke.api.rpa.model.ShopCarRule getShopCarRule()
    {
        return this.shopCarRule;
    }

    public final com.yunke.api.live.model.TaskInfo getTaskInfo()
    {
        return this.taskInfo;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final boolean getTimerTask()
    {
        return this.timerTask;
    }

    public final int getUserActionReplyVoiceRatio()
    {
        return this.userActionReplyVoiceRatio;
    }

    public final String getYunkeRoomId()
    {
        return this.yunkeRoomId;
    }

    public final boolean hasCameraComponent()
    {
        if (this.hasCameraComponent == null) {
            Boolean v0_4 = this.components.iterator();
            while (v0_4.hasNext()) {
                int v1_0 = v0_4.next();
                if ((((com.yunke.api.studio.model.BaseComponent) v1_0) instanceof com.yunke.api.studio.model.CameraComponent)) {
                }
                Boolean v0_1;
                if (v1_0 == 0) {
                    v0_1 = 0;
                } else {
                    v0_1 = 1;
                }
                this.hasCameraComponent = Boolean.valueOf(v0_1);
            }
            v1_0 = 0;
        }
        boolean v3_1 = this.hasCameraComponent;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        return v3_1.booleanValue();
    }

    public int hashCode()
    {
        String v1_10;
        int v0_40 = (((this.taskInfo.hashCode() * 31) + this.taskType.hashCode()) * 31);
        String v1_40 = this.liveTaskId;
        int v2 = 0;
        if (v1_40 != null) {
            v1_10 = v1_40.hashCode();
        } else {
            v1_10 = 0;
        }
        String v1_15;
        int v0_17 = ((v0_40 + v1_10) * 31);
        String v1_14 = this.roomNumber;
        if (v1_14 != null) {
            v1_15 = v1_14.hashCode();
        } else {
            v1_15 = 0;
        }
        String v1_17;
        int v0_20 = ((v0_17 + v1_15) * 31);
        String v1_16 = this.interactionNewRule;
        if (v1_16 != null) {
            v1_17 = v1_16.hashCode();
        } else {
            v1_17 = 0;
        }
        String v1_19;
        int v0_23 = ((v0_20 + v1_17) * 31);
        String v1_18 = this.shopCarRule;
        if (v1_18 != null) {
            v1_19 = v1_18.hashCode();
        } else {
            v1_19 = 0;
        }
        String v1_22;
        int v0_25 = ((v0_23 + v1_19) * 31);
        String v1_20 = this.interactionVoiceVolume;
        if (v1_20 != null) {
            v1_22 = v1_20.hashCode();
        } else {
            v1_22 = 0;
        }
        String v1_31;
        int v0_33 = ((((((((v0_25 + v1_22) * 31) + Integer.hashCode(this.interactionAudioPlayMode)) * 31) + Integer.hashCode(this.interactionReplyVoiceRatio)) * 31) + Integer.hashCode(this.userActionReplyVoiceRatio)) * 31);
        String v1_30 = this.humanScriptId;
        if (v1_30 != null) {
            v1_31 = v1_30.hashCode();
        } else {
            v1_31 = 0;
        }
        String v1_33;
        int v0_35 = ((v0_33 + v1_31) * 31);
        String v1_32 = this.humanType;
        if (v1_32 != null) {
            v1_33 = v1_32.hashCode();
        } else {
            v1_33 = 0;
        }
        String v1_35;
        int v0_38 = ((v0_35 + v1_33) * 31);
        String v1_34 = this.humanRoomId;
        if (v1_34 != null) {
            v1_35 = v1_34.hashCode();
        } else {
            v1_35 = 0;
        }
        String v1_39;
        int v0_43 = ((((v0_38 + v1_35) * 31) + Integer.hashCode(this.hbxUseInteractionType)) * 31);
        String v1_38 = this.platformPackage;
        if (v1_38 != null) {
            v1_39 = v1_38.hashCode();
        } else {
            v1_39 = 0;
        }
        String v1_42;
        int v0_45 = ((v0_43 + v1_39) * 31);
        String v1_41 = this.yunkeRoomId;
        if (v1_41 != null) {
            v1_42 = v1_41.hashCode();
        } else {
            v1_42 = 0;
        }
        String v1_1;
        int v0_47 = ((v0_45 + v1_42) * 31);
        String v1_0 = this.roomName;
        if (v1_0 != null) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        String v1_3;
        int v0_2 = ((v0_47 + v1_1) * 31);
        String v1_2 = this.roomThumbnail;
        if (v1_2 != null) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        String v1_9;
        int v0_8 = ((((((v0_2 + v1_3) * 31) + this.roomType.hashCode()) * 31) + this.components.hashCode()) * 31);
        String v1_8 = this.componentsContent;
        if (v1_8 != null) {
            v1_9 = v1_8.hashCode();
        } else {
            v1_9 = 0;
        }
        String v1_12;
        int v0_10 = ((v0_8 + v1_9) * 31);
        String v1_11 = this.durationByComponentId;
        if (v1_11 != null) {
            v1_12 = v1_11.hashCode();
        } else {
            v1_12 = 0;
        }
        int v0_12 = ((v0_10 + v1_12) * 31);
        String v1_13 = this.backgroundPath;
        if (v1_13 != null) {
            v2 = v1_13.hashCode();
        }
        return (((v0_12 + v2) * 31) + Boolean.hashCode(this.timerTask));
    }

    public final boolean isAllowDirectPlayMode()
    {
        return 0;
    }

    public final boolean isAllowReportStartAndEnd()
    {
        return this.isLiveTask();
    }

    public final boolean isBaiduDigitalType()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.humanType, "baidu");
    }

    public final boolean isDirectPlayMoeMute()
    {
        if ((this.taskInfo.getAudioSourceType() == com.yunke.api.live.model.AudioSourceType.BACK) || (this.taskInfo.getAudioSourceType() == com.yunke.api.live.model.AudioSourceType.FRONT)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isGrabTask()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, "grab");
    }

    public final boolean isLiveTask()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, "live");
    }

    public final Boolean isNeedReplaceImage()
    {
        return this.isNeedReplaceImage;
    }

    public final boolean isNeedReplaceImage()
    {
        boolean v0_0 = this.isNeedReplaceImage;
        if (!v0_0) {
            if ((!this.taskInfo.isLiveAction()) || (this.taskInfo.hasPaster())) {
                if (this.taskInfo.isLiveStudio()) {
                    if (!this.components.isEmpty()) {
                        if (this.isStudioCameraTopFullscreenOpaqueCoveringBelow()) {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                }
                return 1;
            } else {
                return 0;
            }
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            return v0_0.booleanValue();
        }
    }

    public final boolean isNewInfo()
    {
        return (this.components.isEmpty() ^ 1);
    }

    public final boolean isReplyTask()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.taskType, "reply");
    }

    public final void setBackgroundPath(String p1)
    {
        this.backgroundPath = p1;
        return;
    }

    public final void setComponents(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.components = p2;
        return;
    }

    public final void setComponentsContent(String p1)
    {
        this.componentsContent = p1;
        return;
    }

    public final void setDurationByComponentId(String p1)
    {
        this.durationByComponentId = p1;
        return;
    }

    public final void setHasCameraComponent(Boolean p1)
    {
        this.hasCameraComponent = p1;
        return;
    }

    public final void setHbxUseInteractionType(int p1)
    {
        this.hbxUseInteractionType = p1;
        return;
    }

    public final void setHumanRoomId(String p1)
    {
        this.humanRoomId = p1;
        return;
    }

    public final void setHumanScriptId(Integer p1)
    {
        this.humanScriptId = p1;
        return;
    }

    public final void setHumanType(String p1)
    {
        this.humanType = p1;
        return;
    }

    public final void setInteractionAudioPlayMode(int p1)
    {
        this.interactionAudioPlayMode = p1;
        return;
    }

    public final void setInteractionNewRule(com.yunke.api.rpa.model.InteractionNewRule p1)
    {
        this.interactionNewRule = p1;
        return;
    }

    public final void setInteractionReplyVoiceRatio(int p1)
    {
        this.interactionReplyVoiceRatio = p1;
        return;
    }

    public final void setInteractionVoiceVolume(Integer p1)
    {
        this.interactionVoiceVolume = p1;
        return;
    }

    public final void setLiveTaskId(String p1)
    {
        this.liveTaskId = p1;
        return;
    }

    public final void setNeedReplaceImage(Boolean p1)
    {
        this.isNeedReplaceImage = p1;
        return;
    }

    public final void setPlatformPackage(String p1)
    {
        this.platformPackage = p1;
        return;
    }

    public final void setRoomNumber(String p1)
    {
        this.roomNumber = p1;
        return;
    }

    public final void setRoomType(com.yunke.api.live.model.RoomType p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.roomType = p2;
        return;
    }

    public final void setShopCarRule(com.yunke.api.rpa.model.ShopCarRule p1)
    {
        this.shopCarRule = p1;
        return;
    }

    public final void setTimerTask(boolean p1)
    {
        this.timerTask = p1;
        return;
    }

    public final void setUserActionReplyVoiceRatio(int p1)
    {
        this.userActionReplyVoiceRatio = p1;
        return;
    }

    public final String syncComponentsToContent()
    {
        String v1 = 0;
        try {
            if (!this.components.isEmpty()) {
                v1 = com.android.sdk.net.core.json.GsonUtils.gson().toJson(this.components);
            }
        } catch (Exception) {
        }
        return v1;
    }

    public final java.util.List syncContentToComponents()
    {
        com.yunke.base.utils.ComponentParser v0_0 = this.componentsContent;
        if ((v0_0 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_0))) {
            return com.yunke.base.utils.ComponentParser.a.d(this.componentsContent);
        } else {
            return kotlin.collections.o.j();
        }
    }

    public String toString()
    {
        String v1_0 = this.taskInfo;
        String v2 = this.taskType;
        String v3 = this.liveTaskId;
        String v4 = this.roomNumber;
        com.yunke.api.rpa.model.InteractionNewRule v5 = this.interactionNewRule;
        com.yunke.api.rpa.model.ShopCarRule v6 = this.shopCarRule;
        Integer v7 = this.interactionVoiceVolume;
        int v8 = this.interactionAudioPlayMode;
        int v9 = this.interactionReplyVoiceRatio;
        int v10 = this.userActionReplyVoiceRatio;
        Integer v11 = this.humanScriptId;
        String v12 = this.humanType;
        String v13 = this.humanRoomId;
        int v14 = this.hbxUseInteractionType;
        String v16 = this.platformPackage;
        String v17 = this.yunkeRoomId;
        String v18 = this.roomName;
        String v19 = this.roomThumbnail;
        com.yunke.api.live.model.RoomType v20 = this.roomType;
        java.util.List v21 = this.components;
        String v22 = this.componentsContent;
        String v23 = this.durationByComponentId;
        String v15_8 = this.backgroundPath;
        boolean v25_1 = this.timerTask;
        String v0_4 = new StringBuilder();
        String v24 = v15_8;
        v0_4.append("LiveInfo(taskInfo=");
        v0_4.append(v1_0);
        v0_4.append(", taskType=");
        v0_4.append(v2);
        v0_4.append(", liveTaskId=");
        v0_4.append(v3);
        v0_4.append(", roomNumber=");
        v0_4.append(v4);
        v0_4.append(", interactionNewRule=");
        v0_4.append(v5);
        v0_4.append(", shopCarRule=");
        v0_4.append(v6);
        v0_4.append(", interactionVoiceVolume=");
        v0_4.append(v7);
        v0_4.append(", interactionAudioPlayMode=");
        v0_4.append(v8);
        v0_4.append(", interactionReplyVoiceRatio=");
        v0_4.append(v9);
        v0_4.append(", userActionReplyVoiceRatio=");
        v0_4.append(v10);
        v0_4.append(", humanScriptId=");
        v0_4.append(v11);
        v0_4.append(", humanType=");
        v0_4.append(v12);
        v0_4.append(", humanRoomId=");
        v0_4.append(v13);
        v0_4.append(", hbxUseInteractionType=");
        v0_4.append(v14);
        v0_4.append(", platformPackage=");
        v0_4.append(v16);
        v0_4.append(", yunkeRoomId=");
        v0_4.append(v17);
        v0_4.append(", roomName=");
        v0_4.append(v18);
        v0_4.append(", roomThumbnail=");
        v0_4.append(v19);
        v0_4.append(", roomType=");
        v0_4.append(v20);
        v0_4.append(", components=");
        v0_4.append(v21);
        v0_4.append(", componentsContent=");
        v0_4.append(v22);
        v0_4.append(", durationByComponentId=");
        v0_4.append(v23);
        v0_4.append(", backgroundPath=");
        v0_4.append(v24);
        v0_4.append(", timerTask=");
        v0_4.append(v25_1);
        v0_4.append(")");
        return v0_4.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "out");
        this.taskInfo.writeToParcel(p4, p5);
        p4.writeString(this.taskType);
        p4.writeString(this.liveTaskId);
        p4.writeString(this.roomNumber);
        java.util.Iterator v0_1 = this.interactionNewRule;
        if (v0_1 != null) {
            p4.writeInt(1);
            v0_1.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        java.util.Iterator v0_2 = this.shopCarRule;
        if (v0_2 != null) {
            p4.writeInt(1);
            v0_2.writeToParcel(p4, p5);
        } else {
            p4.writeInt(0);
        }
        java.util.Iterator v0_4 = this.interactionVoiceVolume;
        if (v0_4 != null) {
            p4.writeInt(1);
            p4.writeInt(v0_4.intValue());
        } else {
            p4.writeInt(0);
        }
        p4.writeInt(this.interactionAudioPlayMode);
        p4.writeInt(this.interactionReplyVoiceRatio);
        p4.writeInt(this.userActionReplyVoiceRatio);
        java.util.Iterator v0_9 = this.humanScriptId;
        if (v0_9 != null) {
            p4.writeInt(1);
            p4.writeInt(v0_9.intValue());
        } else {
            p4.writeInt(0);
        }
        p4.writeString(this.humanType);
        p4.writeString(this.humanRoomId);
        p4.writeInt(this.hbxUseInteractionType);
        p4.writeString(this.platformPackage);
        p4.writeString(this.yunkeRoomId);
        p4.writeString(this.roomName);
        p4.writeString(this.roomThumbnail);
        p4.writeString(this.roomType.name());
        java.util.Iterator v0_22 = this.components;
        p4.writeInt(v0_22.size());
        java.util.Iterator v0_23 = v0_22.iterator();
        while (v0_23.hasNext()) {
            p4.writeParcelable(((android.os.Parcelable) v0_23.next()), p5);
        }
        p4.writeString(this.componentsContent);
        p4.writeString(this.durationByComponentId);
        p4.writeString(this.backgroundPath);
        p4.writeInt(this.timerTask);
        return;
    }
}
