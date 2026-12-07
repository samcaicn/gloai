package com.yunke.module_api.bean;
public final class TaskBean implements java.io.Serializable {
    private final java.util.List aiCallTaskClueAllocates;
    private final Integer callPassCount;
    private Integer calledNum;
    private String createDate;
    private final Integer createFrom;
    private final String createTime;
    private final String createUserId;
    private final String createUserName;
    private final java.util.List customTags;
    private final Long customTemplateId;
    private String customTemplateText;
    private final Integer customerSource;
    private final String endDate;
    private String endTime;
    private final Integer forceClueTransfer;
    private final String id;
    private final java.util.List intentionTags;
    private final Long intentionTemplateId;
    private String intentionTemplateText;
    private int isPaused;
    private int isScheduled;
    private final String maxCallNum;
    private String modelScriptName;
    private final Integer noCallNum;
    private final Integer phoneCount;
    private final Integer redialCount;
    private final String scheduledDays;
    private final String scheduledTimePeriods;
    private final String startDate;
    private String startTime;
    private final Integer subTaskTotal;
    private final String taskName;
    private String taskStartTime;
    private int taskStatus;
    private final String userId;

    public TaskBean(String p4, String p5, String p6, String p7, String p8, Integer p9, String p10, String p11, int p12, Integer p13, Integer p14, Integer p15, Integer p16, String p17, int p18, String p19, String p20, int p21, Integer p22, String p23, Integer p24, Integer p25, java.util.List p26, java.util.List p27, java.util.List p28, String p29, String p30, Integer p31, Long p32, Long p33)
    {
        ax3.A(p4, p17, p19, p20);
        this.id = p4;
        this.taskName = p5;
        this.startTime = p6;
        this.endTime = p7;
        this.createUserName = p8;
        this.createFrom = p9;
        this.createUserId = p10;
        this.userId = p11;
        this.taskStatus = p12;
        this.subTaskTotal = p13;
        this.noCallNum = p14;
        this.calledNum = p15;
        this.callPassCount = p16;
        this.createTime = p17;
        this.isScheduled = p18;
        this.scheduledDays = p19;
        this.scheduledTimePeriods = p20;
        this.isPaused = p21;
        this.customerSource = p22;
        this.maxCallNum = p23;
        this.phoneCount = p24;
        this.forceClueTransfer = p25;
        this.aiCallTaskClueAllocates = p26;
        this.intentionTags = p27;
        this.customTags = p28;
        this.startDate = p29;
        this.endDate = p30;
        this.redialCount = p31;
        this.intentionTemplateId = p32;
        this.customTemplateId = p33;
        this.createDate = "";
        this.modelScriptName = "";
        this.taskStartTime = "";
        this.intentionTemplateText = "";
        this.customTemplateText = "";
        return;
    }

    public synthetic TaskBean(String p36, String p37, String p38, String p39, String p40, Integer p41, String p42, String p43, int p44, Integer p45, Integer p46, Integer p47, Integer p48, String p49, int p50, String p51, String p52, int p53, Integer p54, String p55, Integer p56, Integer p57, java.util.List p58, java.util.List p59, java.util.List p60, String p61, String p62, Integer p63, Long p64, Long p65, int p66, kotlin.jvm.internal.DefaultConstructorMarker p67)
    {
        Integer v14;
        Long v1_1 = Long.valueOf(0);
        int v2_1 = Integer.valueOf(0);
        if ((p66 & 512) == 0) {
            v14 = p45;
        } else {
            v14 = v2_1;
        }
        Integer v15;
        if ((p66 & 1024) == 0) {
            v15 = p46;
        } else {
            v15 = v2_1;
        }
        Integer v16;
        if ((p66 & 2048) == 0) {
            v16 = p47;
        } else {
            v16 = v2_1;
        }
        Integer v17;
        if ((p66 & 4096) == 0) {
            v17 = p48;
        } else {
            v17 = v2_1;
        }
        Integer v23;
        if ((262144 & p66) == 0) {
            v23 = p54;
        } else {
            v23 = v2_1;
        }
        Integer v25;
        if ((1048576 & p66) == 0) {
            v25 = p56;
        } else {
            v25 = v2_1;
        }
        Integer v26;
        if ((2097152 & p66) == 0) {
            v26 = p57;
        } else {
            v26 = v2_1;
        }
        java.util.List v27;
        if ((4194304 & p66) == 0) {
            v27 = p58;
        } else {
            v27 = 0;
        }
        java.util.List v28;
        if ((8388608 & p66) == 0) {
            v28 = p59;
        } else {
            v28 = 0;
        }
        java.util.List v29;
        if ((16777216 & p66) == 0) {
            v29 = p60;
        } else {
            v29 = 0;
        }
        String v30;
        if ((33554432 & p66) == 0) {
            v30 = p61;
        } else {
            v30 = 0;
        }
        String v31;
        if ((67108864 & p66) == 0) {
            v31 = p62;
        } else {
            v31 = 0;
        }
        Integer v32;
        if ((134217728 & p66) == 0) {
            v32 = p63;
        } else {
            v32 = v2_1;
        }
        Long v33;
        if ((268435456 & p66) == 0) {
            v33 = p64;
        } else {
            v33 = v1_1;
        }
        Long v34;
        if ((p66 & 536870912) == 0) {
            v34 = p65;
        } else {
            v34 = v1_1;
        }
        this(p36, p37, p38, p39, p40, p41, p42, p43, p44, v14, v15, v16, v17, p49, p50, p51, p52, p53, v23, p55, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TaskBean copy$default(com.yunke.module_api.bean.TaskBean p17, String p18, String p19, String p20, String p21, String p22, Integer p23, String p24, String p25, int p26, Integer p27, Integer p28, Integer p29, Integer p30, String p31, int p32, String p33, String p34, int p35, Integer p36, String p37, Integer p38, Integer p39, java.util.List p40, java.util.List p41, java.util.List p42, String p43, String p44, Integer p45, Long p46, Long p47, int p48, Object p49)
    {
        int v2_1;
        if ((p48 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p48 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.taskName;
        }
        String v4_1;
        if ((p48 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.startTime;
        }
        String v5_1;
        if ((p48 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.endTime;
        }
        String v6_1;
        if ((p48 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.createUserName;
        }
        Integer v7_1;
        if ((p48 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.createFrom;
        }
        String v8_1;
        if ((p48 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.createUserId;
        }
        String v9_1;
        if ((p48 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.userId;
        }
        int v10_1;
        if ((p48 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.taskStatus;
        }
        Integer v11_1;
        if ((p48 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.subTaskTotal;
        }
        Integer v12_1;
        if ((p48 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.noCallNum;
        }
        Integer v13_1;
        if ((p48 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.calledNum;
        }
        Integer v14_1;
        if ((p48 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.callPassCount;
        }
        String v15_1;
        if ((p48 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.createTime;
        }
        int v2_3;
        if ((p48 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.isScheduled;
        }
        Long v1_10;
        if ((p48 & 32768) == 0) {
            v1_10 = p33;
        } else {
            v1_10 = p17.scheduledDays;
        }
        Long v1_11;
        if ((p48 & 65536) == 0) {
            v1_11 = p34;
        } else {
            v1_11 = p17.scheduledTimePeriods;
        }
        Long v1_12;
        if ((p48 & 131072) == 0) {
            v1_12 = p35;
        } else {
            v1_12 = p17.isPaused;
        }
        Long v1_13;
        if ((p48 & 262144) == 0) {
            v1_13 = p36;
        } else {
            v1_13 = p17.customerSource;
        }
        Long v1_14;
        if ((p48 & 524288) == 0) {
            v1_14 = p37;
        } else {
            v1_14 = p17.maxCallNum;
        }
        Long v1_15;
        if ((p48 & 1048576) == 0) {
            v1_15 = p38;
        } else {
            v1_15 = p17.phoneCount;
        }
        Long v1_1;
        if ((p48 & 2097152) == 0) {
            v1_1 = p39;
        } else {
            v1_1 = p17.forceClueTransfer;
        }
        Long v1_2;
        if ((p48 & 4194304) == 0) {
            v1_2 = p40;
        } else {
            v1_2 = p17.aiCallTaskClueAllocates;
        }
        Long v1_3;
        if ((p48 & 8388608) == 0) {
            v1_3 = p41;
        } else {
            v1_3 = p17.intentionTags;
        }
        Long v1_4;
        if ((p48 & 16777216) == 0) {
            v1_4 = p42;
        } else {
            v1_4 = p17.customTags;
        }
        Long v1_5;
        if ((p48 & 33554432) == 0) {
            v1_5 = p43;
        } else {
            v1_5 = p17.startDate;
        }
        Long v1_6;
        if ((p48 & 67108864) == 0) {
            v1_6 = p44;
        } else {
            v1_6 = p17.endDate;
        }
        Long v1_7;
        if ((p48 & 134217728) == 0) {
            v1_7 = p45;
        } else {
            v1_7 = p17.redialCount;
        }
        Long v1_8;
        if ((p48 & 268435456) == 0) {
            v1_8 = p46;
        } else {
            v1_8 = p17.intentionTemplateId;
        }
        Long v48_1;
        Long v47_1;
        if ((p48 & 536870912) == 0) {
            v48_1 = p47;
            v47_1 = v1_8;
        } else {
            v47_1 = v1_8;
            v48_1 = p17.customTemplateId;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_10, v1_11, v1_12, v1_13, v1_14, v1_15, v1_1, v1_2, v1_3, v1_4, v1_5, v1_6, v1_7, v47_1, v48_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.subTaskTotal;
    }

    public final Integer component11()
    {
        return this.noCallNum;
    }

    public final Integer component12()
    {
        return this.calledNum;
    }

    public final Integer component13()
    {
        return this.callPassCount;
    }

    public final String component14()
    {
        return this.createTime;
    }

    public final int component15()
    {
        return this.isScheduled;
    }

    public final String component16()
    {
        return this.scheduledDays;
    }

    public final String component17()
    {
        return this.scheduledTimePeriods;
    }

    public final int component18()
    {
        return this.isPaused;
    }

    public final Integer component19()
    {
        return this.customerSource;
    }

    public final String component2()
    {
        return this.taskName;
    }

    public final String component20()
    {
        return this.maxCallNum;
    }

    public final Integer component21()
    {
        return this.phoneCount;
    }

    public final Integer component22()
    {
        return this.forceClueTransfer;
    }

    public final java.util.List component23()
    {
        return this.aiCallTaskClueAllocates;
    }

    public final java.util.List component24()
    {
        return this.intentionTags;
    }

    public final java.util.List component25()
    {
        return this.customTags;
    }

    public final String component26()
    {
        return this.startDate;
    }

    public final String component27()
    {
        return this.endDate;
    }

    public final Integer component28()
    {
        return this.redialCount;
    }

    public final Long component29()
    {
        return this.intentionTemplateId;
    }

    public final String component3()
    {
        return this.startTime;
    }

    public final Long component30()
    {
        return this.customTemplateId;
    }

    public final String component4()
    {
        return this.endTime;
    }

    public final String component5()
    {
        return this.createUserName;
    }

    public final Integer component6()
    {
        return this.createFrom;
    }

    public final String component7()
    {
        return this.createUserId;
    }

    public final String component8()
    {
        return this.userId;
    }

    public final int component9()
    {
        return this.taskStatus;
    }

    public final com.yunke.module_api.bean.TaskBean copy(String p32, String p33, String p34, String p35, String p36, Integer p37, String p38, String p39, int p40, Integer p41, Integer p42, Integer p43, Integer p44, String p45, int p46, String p47, String p48, int p49, Integer p50, String p51, Integer p52, Integer p53, java.util.List p54, java.util.List p55, java.util.List p56, String p57, String p58, Integer p59, Long p60, Long p61)
    {
        p32.getClass();
        p45.getClass();
        p47.getClass();
        p48.getClass();
        return new com.yunke.module_api.bean.TaskBean(p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p60, p61);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TaskBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.TaskBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskName, ((com.yunke.module_api.bean.TaskBean) p5).taskName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.startTime, ((com.yunke.module_api.bean.TaskBean) p5).startTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.endTime, ((com.yunke.module_api.bean.TaskBean) p5).endTime)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserName, ((com.yunke.module_api.bean.TaskBean) p5).createUserName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createFrom, ((com.yunke.module_api.bean.TaskBean) p5).createFrom)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserId, ((com.yunke.module_api.bean.TaskBean) p5).createUserId)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.TaskBean) p5).userId)) {
                                                if (this.taskStatus == ((com.yunke.module_api.bean.TaskBean) p5).taskStatus) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.subTaskTotal, ((com.yunke.module_api.bean.TaskBean) p5).subTaskTotal)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.noCallNum, ((com.yunke.module_api.bean.TaskBean) p5).noCallNum)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.calledNum, ((com.yunke.module_api.bean.TaskBean) p5).calledNum)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callPassCount, ((com.yunke.module_api.bean.TaskBean) p5).callPassCount)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.TaskBean) p5).createTime)) {
                                                                        if (this.isScheduled == ((com.yunke.module_api.bean.TaskBean) p5).isScheduled) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.scheduledDays, ((com.yunke.module_api.bean.TaskBean) p5).scheduledDays)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.scheduledTimePeriods, ((com.yunke.module_api.bean.TaskBean) p5).scheduledTimePeriods)) {
                                                                                    if (this.isPaused == ((com.yunke.module_api.bean.TaskBean) p5).isPaused) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerSource, ((com.yunke.module_api.bean.TaskBean) p5).customerSource)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.maxCallNum, ((com.yunke.module_api.bean.TaskBean) p5).maxCallNum)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phoneCount, ((com.yunke.module_api.bean.TaskBean) p5).phoneCount)) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.forceClueTransfer, ((com.yunke.module_api.bean.TaskBean) p5).forceClueTransfer)) {
                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.aiCallTaskClueAllocates, ((com.yunke.module_api.bean.TaskBean) p5).aiCallTaskClueAllocates)) {
                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.intentionTags, ((com.yunke.module_api.bean.TaskBean) p5).intentionTags)) {
                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customTags, ((com.yunke.module_api.bean.TaskBean) p5).customTags)) {
                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.startDate, ((com.yunke.module_api.bean.TaskBean) p5).startDate)) {
                                                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.endDate, ((com.yunke.module_api.bean.TaskBean) p5).endDate)) {
                                                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.redialCount, ((com.yunke.module_api.bean.TaskBean) p5).redialCount)) {
                                                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.intentionTemplateId, ((com.yunke.module_api.bean.TaskBean) p5).intentionTemplateId)) {
                                                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customTemplateId, ((com.yunke.module_api.bean.TaskBean) p5).customTemplateId)) {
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

    public final java.util.List getAiCallTaskClueAllocates()
    {
        return this.aiCallTaskClueAllocates;
    }

    public final Integer getCallPassCount()
    {
        return this.callPassCount;
    }

    public final Integer getCalledNum()
    {
        return this.calledNum;
    }

    public final String getCreateDate()
    {
        return this.createDate;
    }

    public final Integer getCreateFrom()
    {
        return this.createFrom;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getCreateUserId()
    {
        return this.createUserId;
    }

    public final String getCreateUserName()
    {
        return this.createUserName;
    }

    public final java.util.List getCustomTags()
    {
        return this.customTags;
    }

    public final Long getCustomTemplateId()
    {
        return this.customTemplateId;
    }

    public final String getCustomTemplateText()
    {
        return this.customTemplateText;
    }

    public final Integer getCustomerSource()
    {
        return this.customerSource;
    }

    public final String getEndDate()
    {
        return this.endDate;
    }

    public final String getEndTime()
    {
        return this.endTime;
    }

    public final Integer getForceClueTransfer()
    {
        return this.forceClueTransfer;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getIntentionTags()
    {
        return this.intentionTags;
    }

    public final Long getIntentionTemplateId()
    {
        return this.intentionTemplateId;
    }

    public final String getIntentionTemplateText()
    {
        return this.intentionTemplateText;
    }

    public final String getMaxCallNum()
    {
        return this.maxCallNum;
    }

    public final String getModelScriptName()
    {
        return this.modelScriptName;
    }

    public final Integer getNoCallNum()
    {
        return this.noCallNum;
    }

    public final Integer getPhoneCount()
    {
        return this.phoneCount;
    }

    public final Integer getRedialCount()
    {
        return this.redialCount;
    }

    public final String getScheduledDays()
    {
        return this.scheduledDays;
    }

    public final String getScheduledTimePeriods()
    {
        return this.scheduledTimePeriods;
    }

    public final String getStartDate()
    {
        return this.startDate;
    }

    public final String getStartTime()
    {
        return this.startTime;
    }

    public final Integer getSubTaskTotal()
    {
        return this.subTaskTotal;
    }

    public final String getTaskName()
    {
        return this.taskName;
    }

    public final String getTaskStartTime()
    {
        return this.taskStartTime;
    }

    public final int getTaskStatus()
    {
        return this.taskStatus;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_35 = (this.id.hashCode() * 31);
        int v2_34 = this.taskName;
        int v3 = 0;
        if (v2_34 != 0) {
            v2_0 = v2_34.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_19;
        int v0_7 = ((v0_35 + v2_0) * 31);
        int v2_10 = this.startTime;
        if (v2_10 != 0) {
            v2_19 = v2_10.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_26;
        int v0_28 = ((v0_7 + v2_19) * 31);
        int v2_25 = this.endTime;
        if (v2_25 != 0) {
            v2_26 = v2_25.hashCode();
        } else {
            v2_26 = 0;
        }
        int v2_28;
        int v0_31 = ((v0_28 + v2_26) * 31);
        int v2_27 = this.createUserName;
        if (v2_27 != 0) {
            v2_28 = v2_27.hashCode();
        } else {
            v2_28 = 0;
        }
        int v2_30;
        int v0_33 = ((v0_31 + v2_28) * 31);
        int v2_29 = this.createFrom;
        if (v2_29 != 0) {
            v2_30 = v2_29.hashCode();
        } else {
            v2_30 = 0;
        }
        int v2_32;
        int v0_36 = ((v0_33 + v2_30) * 31);
        int v2_31 = this.createUserId;
        if (v2_31 != 0) {
            v2_32 = v2_31.hashCode();
        } else {
            v2_32 = 0;
        }
        int v2_35;
        int v0_38 = ((v0_36 + v2_32) * 31);
        int v2_33 = this.userId;
        if (v2_33 != 0) {
            v2_35 = v2_33.hashCode();
        } else {
            v2_35 = 0;
        }
        int v2_38;
        int v0_41 = s12.c(this.taskStatus, ((v0_38 + v2_35) * 31), 31);
        int v2_37 = this.subTaskTotal;
        if (v2_37 != 0) {
            v2_38 = v2_37.hashCode();
        } else {
            v2_38 = 0;
        }
        int v2_40;
        int v0_43 = ((v0_41 + v2_38) * 31);
        int v2_39 = this.noCallNum;
        if (v2_39 != 0) {
            v2_40 = v2_39.hashCode();
        } else {
            v2_40 = 0;
        }
        int v2_42;
        int v0_45 = ((v0_43 + v2_40) * 31);
        int v2_41 = this.calledNum;
        if (v2_41 != 0) {
            v2_42 = v2_41.hashCode();
        } else {
            v2_42 = 0;
        }
        int v2_44;
        int v0_47 = ((v0_45 + v2_42) * 31);
        int v2_43 = this.callPassCount;
        if (v2_43 != 0) {
            v2_44 = v2_43.hashCode();
        } else {
            v2_44 = 0;
        }
        int v2_2;
        int v0_1 = s12.c(this.isPaused, ax3.b(ax3.b(s12.c(this.isScheduled, ax3.b(((v0_47 + v2_44) * 31), 31, this.createTime), 31), 31, this.scheduledDays), 31, this.scheduledTimePeriods), 31);
        int v2_1 = this.customerSource;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_3 = ((v0_1 + v2_2) * 31);
        int v2_3 = this.maxCallNum;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_3 + v2_4) * 31);
        int v2_5 = this.phoneCount;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_9 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.forceClueTransfer;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_11;
        int v0_11 = ((v0_9 + v2_8) * 31);
        int v2_9 = this.aiCallTaskClueAllocates;
        if (v2_9 != 0) {
            v2_11 = v2_9.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_13;
        int v0_13 = ((v0_11 + v2_11) * 31);
        int v2_12 = this.intentionTags;
        if (v2_12 != 0) {
            v2_13 = v2_12.hashCode();
        } else {
            v2_13 = 0;
        }
        int v2_15;
        int v0_15 = ((v0_13 + v2_13) * 31);
        int v2_14 = this.customTags;
        if (v2_14 != 0) {
            v2_15 = v2_14.hashCode();
        } else {
            v2_15 = 0;
        }
        int v2_17;
        int v0_17 = ((v0_15 + v2_15) * 31);
        int v2_16 = this.startDate;
        if (v2_16 != 0) {
            v2_17 = v2_16.hashCode();
        } else {
            v2_17 = 0;
        }
        int v2_20;
        int v0_19 = ((v0_17 + v2_17) * 31);
        int v2_18 = this.endDate;
        if (v2_18 != 0) {
            v2_20 = v2_18.hashCode();
        } else {
            v2_20 = 0;
        }
        int v2_22;
        int v0_21 = ((v0_19 + v2_20) * 31);
        int v2_21 = this.redialCount;
        if (v2_21 != 0) {
            v2_22 = v2_21.hashCode();
        } else {
            v2_22 = 0;
        }
        int v2_24;
        int v0_23 = ((v0_21 + v2_22) * 31);
        int v2_23 = this.intentionTemplateId;
        if (v2_23 != 0) {
            v2_24 = v2_23.hashCode();
        } else {
            v2_24 = 0;
        }
        int v0_25 = ((v0_23 + v2_24) * 31);
        Long v4_1 = this.customTemplateId;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_25 + v3);
    }

    public final int isPaused()
    {
        return this.isPaused;
    }

    public final int isScheduled()
    {
        return this.isScheduled;
    }

    public final void setCalledNum(Integer p1)
    {
        this.calledNum = p1;
        return;
    }

    public final void setCreateDate(String p1)
    {
        p1.getClass();
        this.createDate = p1;
        return;
    }

    public final void setCustomTemplateText(String p1)
    {
        p1.getClass();
        this.customTemplateText = p1;
        return;
    }

    public final void setEndTime(String p1)
    {
        this.endTime = p1;
        return;
    }

    public final void setIntentionTemplateText(String p1)
    {
        p1.getClass();
        this.intentionTemplateText = p1;
        return;
    }

    public final void setModelScriptName(String p1)
    {
        p1.getClass();
        this.modelScriptName = p1;
        return;
    }

    public final void setPaused(int p1)
    {
        this.isPaused = p1;
        return;
    }

    public final void setScheduled(int p1)
    {
        this.isScheduled = p1;
        return;
    }

    public final void setStartTime(String p1)
    {
        this.startTime = p1;
        return;
    }

    public final void setTaskStartTime(String p1)
    {
        p1.getClass();
        this.taskStartTime = p1;
        return;
    }

    public final void setTaskStatus(int p1)
    {
        this.taskStatus = p1;
        return;
    }

    public String toString()
    {
        String v3_1 = this.startTime;
        Integer v4_1 = this.endTime;
        String v5 = this.createUserName;
        Integer v6 = this.createFrom;
        String v7 = this.createUserId;
        String v8 = this.userId;
        int v9 = this.taskStatus;
        Integer v10 = this.subTaskTotal;
        Integer v11 = this.noCallNum;
        Integer v12 = this.calledNum;
        String v14 = this.createTime;
        int v16 = this.isScheduled;
        String v17 = this.scheduledDays;
        String v18 = this.scheduledTimePeriods;
        int v19 = this.isPaused;
        Integer v20 = this.customerSource;
        String v21 = this.maxCallNum;
        Integer v22 = this.phoneCount;
        Integer v23 = this.forceClueTransfer;
        java.util.List v24 = this.aiCallTaskClueAllocates;
        java.util.List v25 = this.intentionTags;
        java.util.List v26 = this.customTags;
        String v27 = this.startDate;
        String v28 = this.endDate;
        Integer v29 = this.redialCount;
        Long v32_1 = this.customTemplateId;
        Long v30 = this.intentionTemplateId;
        Integer v31 = this.callPassCount;
        String v0_4 = qq0.m("TaskBean(id=", this.id, ", taskName=", this.taskName, ", startTime=");
        qq0.x(v0_4, v3_1, ", endTime=", v4_1, ", createUserName=");
        qq0.w(v0_4, v5, ", createFrom=", v6, ", createUserId=");
        qq0.x(v0_4, v7, ", userId=", v8, ", taskStatus=");
        v0_4.append(v9);
        v0_4.append(", subTaskTotal=");
        v0_4.append(v10);
        v0_4.append(", noCallNum=");
        s12.x(v0_4, v11, ", calledNum=", v12, ", callPassCount=");
        qq0.u(v0_4, v31, ", createTime=", v14, ", isScheduled=");
        qq0.t(v0_4, v16, ", scheduledDays=", v17, ", scheduledTimePeriods=");
        qq0.v(v0_4, v18, ", isPaused=", v19, ", customerSource=");
        qq0.u(v0_4, v20, ", maxCallNum=", v21, ", phoneCount=");
        s12.x(v0_4, v22, ", forceClueTransfer=", v23, ", aiCallTaskClueAllocates=");
        v0_4.append(v24);
        v0_4.append(", intentionTags=");
        v0_4.append(v25);
        v0_4.append(", customTags=");
        v0_4.append(v26);
        v0_4.append(", startDate=");
        v0_4.append(v27);
        v0_4.append(", endDate=");
        qq0.w(v0_4, v28, ", redialCount=", v29, ", intentionTemplateId=");
        v0_4.append(v30);
        v0_4.append(", customTemplateId=");
        v0_4.append(v32_1);
        v0_4.append(")");
        return v0_4.toString();
    }
}
