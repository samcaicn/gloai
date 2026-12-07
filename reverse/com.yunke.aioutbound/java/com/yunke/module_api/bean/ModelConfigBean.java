package com.yunke.module_api.bean;
public final class ModelConfigBean implements java.io.Serializable {
    private com.yunke.module_api.bean.CallConfigBean callConfig;
    private Integer callType;
    private com.yunke.module_api.bean.CommonConfigBean commonConfig;
    private String companyCode;
    private Long customTemplateId;
    private com.yunke.module_api.bean.DirectionConfigBean directionConfig;
    private java.util.List hangupTaskConfig;
    private Integer id;
    private Long intentionTemplateId;
    private String ownerId;
    private Integer ownerType;
    private Integer personalizedConfig;
    private Integer status;
    private com.yunke.module_api.bean.VoiceConfigTypeBean voiceConfig;
    private String workModel;
    private Long workScriptId;
    private String workScriptName;

    public ModelConfigBean(Integer p1, Integer p2, String p3, Long p4, String p5, com.yunke.module_api.bean.VoiceConfigTypeBean p6, com.yunke.module_api.bean.CallConfigBean p7, com.yunke.module_api.bean.DirectionConfigBean p8, java.util.List p9, com.yunke.module_api.bean.CommonConfigBean p10, Integer p11, Long p12, Long p13, String p14, Integer p15, String p16, Integer p17)
    {
        p6.getClass();
        p7.getClass();
        p8.getClass();
        p9.getClass();
        p10.getClass();
        this.id = p1;
        this.callType = p2;
        this.workModel = p3;
        this.workScriptId = p4;
        this.workScriptName = p5;
        this.voiceConfig = p6;
        this.callConfig = p7;
        this.directionConfig = p8;
        this.hangupTaskConfig = p9;
        this.commonConfig = p10;
        this.personalizedConfig = p11;
        this.intentionTemplateId = p12;
        this.customTemplateId = p13;
        this.companyCode = p14;
        this.ownerType = p15;
        this.ownerId = p16;
        this.status = p17;
        return;
    }

    public synthetic ModelConfigBean(Integer p53, Integer p54, String p55, Long p56, String p57, com.yunke.module_api.bean.VoiceConfigTypeBean p58, com.yunke.module_api.bean.CallConfigBean p59, com.yunke.module_api.bean.DirectionConfigBean p60, java.util.List p61, com.yunke.module_api.bean.CommonConfigBean p62, Integer p63, Long p64, Long p65, String p66, Integer p67, String p68, Integer p69, int p70, kotlin.jvm.internal.DefaultConstructorMarker p71)
    {
        String v6;
        Long v1_1 = Long.valueOf(0);
        if ((p70 & 4) == 0) {
            v6 = p55;
        } else {
            v6 = "doudou";
        }
        com.yunke.module_api.bean.VoiceConfigTypeBean v9_0;
        if ((p70 & 32) == 0) {
            v9_0 = p58;
        } else {
            v9_0 = new com.yunke.module_api.bean.VoiceConfigTypeBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        }
        com.yunke.module_api.bean.CallConfigBean v10_1;
        if ((p70 & 64) == 0) {
            v10_1 = p59;
        } else {
            v10_1 = new com.yunke.module_api.bean.CallConfigBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 31, 0);
        }
        com.yunke.module_api.bean.DirectionConfigBean v11_2;
        if ((p70 & 128) == 0) {
            v11_2 = p60;
        } else {
            v11_2 = new com.yunke.module_api.bean.DirectionConfigBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        }
        java.util.List v12_3;
        if ((p70 & 256) == 0) {
            v12_3 = p61;
        } else {
            v12_3 = new java.util.ArrayList();
        }
        com.yunke.module_api.bean.CommonConfigBean v13_1;
        if ((p70 & 512) == 0) {
            v13_1 = p62;
        } else {
            v13_1 = new com.yunke.module_api.bean.CommonConfigBean(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        }
        Integer v14_1;
        if ((p70 & 1024) == 0) {
            v14_1 = p63;
        } else {
            v14_1 = Integer.valueOf(0);
        }
        Long v15_1;
        if ((p70 & 2048) == 0) {
            v15_1 = p64;
        } else {
            v15_1 = v1_1;
        }
        Long v16_1;
        if ((p70 & 4096) == 0) {
            v16_1 = p65;
        } else {
            v16_1 = v1_1;
        }
        Integer v18_1;
        if ((p70 & 16384) == 0) {
            v18_1 = p67;
        } else {
            v18_1 = Integer.valueOf(2);
        }
        this(p53, p54, v6, p56, p57, v9_0, v10_1, v11_2, v12_3, v13_1, v14_1, v15_1, v16_1, p66, v18_1, p68, p69);
        return;
    }

    public static synthetic com.yunke.module_api.bean.ModelConfigBean copy$default(com.yunke.module_api.bean.ModelConfigBean p17, Integer p18, Integer p19, String p20, Long p21, String p22, com.yunke.module_api.bean.VoiceConfigTypeBean p23, com.yunke.module_api.bean.CallConfigBean p24, com.yunke.module_api.bean.DirectionConfigBean p25, java.util.List p26, com.yunke.module_api.bean.CommonConfigBean p27, Integer p28, Long p29, Long p30, String p31, Integer p32, String p33, Integer p34, int p35, Object p36)
    {
        Integer v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        Integer v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.callType;
        }
        String v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.workModel;
        }
        Long v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.workScriptId;
        }
        String v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.workScriptName;
        }
        com.yunke.module_api.bean.VoiceConfigTypeBean v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.voiceConfig;
        }
        com.yunke.module_api.bean.CallConfigBean v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.callConfig;
        }
        com.yunke.module_api.bean.DirectionConfigBean v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.directionConfig;
        }
        java.util.List v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.hangupTaskConfig;
        }
        com.yunke.module_api.bean.CommonConfigBean v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.commonConfig;
        }
        Integer v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.personalizedConfig;
        }
        Long v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.intentionTemplateId;
        }
        Long v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.customTemplateId;
        }
        String v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.companyCode;
        }
        Integer v2_3;
        com.yunke.module_api.bean.ModelConfigBean v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.ownerType;
        }
        Integer v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.ownerId;
        }
        com.yunke.module_api.bean.CallConfigBean v25_1;
        Long v31_1;
        String v21_1;
        Integer v29_1;
        com.yunke.module_api.bean.ModelConfigBean v18_1;
        com.yunke.module_api.bean.DirectionConfigBean v26_1;
        String v32_1;
        Long v22_1;
        java.util.List v27_1;
        Integer v33_1;
        String v23_1;
        String v35_1;
        com.yunke.module_api.bean.ModelConfigBean v19_1;
        com.yunke.module_api.bean.CommonConfigBean v28_1;
        Integer v34_1;
        com.yunke.module_api.bean.VoiceConfigTypeBean v24_1;
        Long v30_1;
        Integer v20_1;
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
            v35_1 = p17.status;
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

    public final Integer component1()
    {
        return this.id;
    }

    public final com.yunke.module_api.bean.CommonConfigBean component10()
    {
        return this.commonConfig;
    }

    public final Integer component11()
    {
        return this.personalizedConfig;
    }

    public final Long component12()
    {
        return this.intentionTemplateId;
    }

    public final Long component13()
    {
        return this.customTemplateId;
    }

    public final String component14()
    {
        return this.companyCode;
    }

    public final Integer component15()
    {
        return this.ownerType;
    }

    public final String component16()
    {
        return this.ownerId;
    }

    public final Integer component17()
    {
        return this.status;
    }

    public final Integer component2()
    {
        return this.callType;
    }

    public final String component3()
    {
        return this.workModel;
    }

    public final Long component4()
    {
        return this.workScriptId;
    }

    public final String component5()
    {
        return this.workScriptName;
    }

    public final com.yunke.module_api.bean.VoiceConfigTypeBean component6()
    {
        return this.voiceConfig;
    }

    public final com.yunke.module_api.bean.CallConfigBean component7()
    {
        return this.callConfig;
    }

    public final com.yunke.module_api.bean.DirectionConfigBean component8()
    {
        return this.directionConfig;
    }

    public final java.util.List component9()
    {
        return this.hangupTaskConfig;
    }

    public final com.yunke.module_api.bean.ModelConfigBean copy(Integer p19, Integer p20, String p21, Long p22, String p23, com.yunke.module_api.bean.VoiceConfigTypeBean p24, com.yunke.module_api.bean.CallConfigBean p25, com.yunke.module_api.bean.DirectionConfigBean p26, java.util.List p27, com.yunke.module_api.bean.CommonConfigBean p28, Integer p29, Long p30, Long p31, String p32, Integer p33, String p34, Integer p35)
    {
        p24.getClass();
        p25.getClass();
        p26.getClass();
        p27.getClass();
        p28.getClass();
        return new com.yunke.module_api.bean.ModelConfigBean(p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ModelConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.ModelConfigBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callType, ((com.yunke.module_api.bean.ModelConfigBean) p5).callType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.workModel, ((com.yunke.module_api.bean.ModelConfigBean) p5).workModel)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.workScriptId, ((com.yunke.module_api.bean.ModelConfigBean) p5).workScriptId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.workScriptName, ((com.yunke.module_api.bean.ModelConfigBean) p5).workScriptName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceConfig, ((com.yunke.module_api.bean.ModelConfigBean) p5).voiceConfig)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callConfig, ((com.yunke.module_api.bean.ModelConfigBean) p5).callConfig)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.directionConfig, ((com.yunke.module_api.bean.ModelConfigBean) p5).directionConfig)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.hangupTaskConfig, ((com.yunke.module_api.bean.ModelConfigBean) p5).hangupTaskConfig)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.commonConfig, ((com.yunke.module_api.bean.ModelConfigBean) p5).commonConfig)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.personalizedConfig, ((com.yunke.module_api.bean.ModelConfigBean) p5).personalizedConfig)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.intentionTemplateId, ((com.yunke.module_api.bean.ModelConfigBean) p5).intentionTemplateId)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customTemplateId, ((com.yunke.module_api.bean.ModelConfigBean) p5).customTemplateId)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.ModelConfigBean) p5).companyCode)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.ownerType, ((com.yunke.module_api.bean.ModelConfigBean) p5).ownerType)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.ownerId, ((com.yunke.module_api.bean.ModelConfigBean) p5).ownerId)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.ModelConfigBean) p5).status)) {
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

    public final com.yunke.module_api.bean.ModelConfigBean fillMissingConfigs()
    {
        com.yunke.module_api.bean.VoiceConfigTypeBean v1_28 = Long.valueOf(0);
        if (this.voiceConfig == null) {
            this.voiceConfig = new com.yunke.module_api.bean.VoiceConfigTypeBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        }
        if (this.callConfig == null) {
            this.callConfig = new com.yunke.module_api.bean.CallConfigBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 31, 0);
        }
        if (this.directionConfig == null) {
            this.directionConfig = new com.yunke.module_api.bean.DirectionConfigBean(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        }
        if (this.hangupTaskConfig == null) {
            this.hangupTaskConfig = new java.util.ArrayList();
        }
        if (this.commonConfig == null) {
            this.commonConfig = new com.yunke.module_api.bean.CommonConfigBean(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        }
        if (this.personalizedConfig == null) {
            this.personalizedConfig = Integer.valueOf(0);
        }
        if (this.intentionTemplateId == null) {
            this.intentionTemplateId = v1_28;
        }
        if (this.customTemplateId == null) {
            this.customTemplateId = v1_28;
        }
        if (this.commonConfig.getTimeoutHangupScript() == null) {
            this.commonConfig.setTimeoutHangupScript("您好，我有事先挂电话了，后续再联系您！");
        }
        if (this.callConfig.getDoubaoDialect() == null) {
            this.callConfig.setDoubaoDialect("");
        }
        if (this.callConfig.getXiaoouAsrLanguage() == null) {
            this.callConfig.setXiaoouAsrLanguage("auto");
        }
        if (this.callConfig.getTantanLlmProfile() == null) {
            this.callConfig.setTantanLlmProfile("flash");
        }
        if (this.callConfig.getLanguage() == null) {
            this.callConfig.setLanguage(com.yunke.module_api.bean.CallConfigBean.Companion.defaultLanguage());
        }
        if (this.callConfig.getHotwords() == null) {
            this.callConfig.setHotwords(kotlin.collections.CollectionsKt.emptyList());
        }
        if (this.voiceConfig.getDoudou2() == null) {
            this.voiceConfig.setDoudou2(new com.yunke.module_api.bean.VoiceConfigBean("doubao", "zh_female_vv_uranus_bigtts", "活泼女声", 0, 0, 0, 0, 1065353216));
        }
        if (this.voiceConfig.getXiaoou2() == null) {
            this.voiceConfig.setXiaoou2(new com.yunke.module_api.bean.VoiceConfigBean("qwen-audio", "longanqian", "龙安茜", 0, 0, 0, 0, 1065353216));
        }
        if (this.voiceConfig.getTantan() == null) {
            this.voiceConfig.setTantan(new com.yunke.module_api.bean.VoiceConfigBean("doubao", "zh_female_vv_uranus_bigtts", "活泼女声", 0, 0, 0, 0, 1065772646));
        }
        return this;
    }

    public final com.yunke.module_api.bean.CallConfigBean getCallConfig()
    {
        return this.callConfig;
    }

    public final Integer getCallType()
    {
        return this.callType;
    }

    public final com.yunke.module_api.bean.CommonConfigBean getCommonConfig()
    {
        return this.commonConfig;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final Long getCustomTemplateId()
    {
        return this.customTemplateId;
    }

    public final com.yunke.module_api.bean.DirectionConfigBean getDirectionConfig()
    {
        return this.directionConfig;
    }

    public final java.util.List getHangupTaskConfig()
    {
        return this.hangupTaskConfig;
    }

    public final Integer getId()
    {
        return this.id;
    }

    public final Long getIntentionTemplateId()
    {
        return this.intentionTemplateId;
    }

    public final String getOwnerId()
    {
        return this.ownerId;
    }

    public final Integer getOwnerType()
    {
        return this.ownerType;
    }

    public final Integer getPersonalizedConfig()
    {
        return this.personalizedConfig;
    }

    public final Integer getStatus()
    {
        return this.status;
    }

    public final com.yunke.module_api.bean.VoiceConfigTypeBean getVoiceConfig()
    {
        return this.voiceConfig;
    }

    public final String getWorkModel()
    {
        return this.workModel;
    }

    public final Long getWorkScriptId()
    {
        return this.workScriptId;
    }

    public final String getWorkScriptName()
    {
        return this.workScriptName;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v3_2;
        int v0_20 = (v0_9 * 31);
        int v3_27 = this.callType;
        if (v3_27 != 0) {
            v3_2 = v3_27.hashCode();
        } else {
            v3_2 = 0;
        }
        int v3_4;
        int v0_2 = ((v0_20 + v3_2) * 31);
        int v3_3 = this.workModel;
        if (v3_3 != 0) {
            v3_4 = v3_3.hashCode();
        } else {
            v3_4 = 0;
        }
        int v3_6;
        int v0_4 = ((v0_2 + v3_4) * 31);
        int v3_5 = this.workScriptId;
        if (v3_5 != 0) {
            v3_6 = v3_5.hashCode();
        } else {
            v3_6 = 0;
        }
        int v3_8;
        int v0_6 = ((v0_4 + v3_6) * 31);
        int v3_7 = this.workScriptName;
        if (v3_7 != 0) {
            v3_8 = v3_7.hashCode();
        } else {
            v3_8 = 0;
        }
        int v0_17;
        int v3_20 = ((this.commonConfig.hashCode() + ax3.d(this.hangupTaskConfig, ((this.directionConfig.hashCode() + ((this.callConfig.hashCode() + ((this.voiceConfig.hashCode() + ((v0_6 + v3_8) * 31)) * 31)) * 31)) * int v2), 31)) * 31);
        int v0_16 = this.personalizedConfig;
        if (v0_16 != 0) {
            v0_17 = v0_16.hashCode();
        } else {
            v0_17 = 0;
        }
        int v0_19;
        int v3_22 = ((v3_20 + v0_17) * 31);
        int v0_18 = this.intentionTemplateId;
        if (v0_18 != 0) {
            v0_19 = v0_18.hashCode();
        } else {
            v0_19 = 0;
        }
        int v0_22;
        int v3_24 = ((v3_22 + v0_19) * 31);
        int v0_21 = this.customTemplateId;
        if (v0_21 != 0) {
            v0_22 = v0_21.hashCode();
        } else {
            v0_22 = 0;
        }
        int v0_24;
        int v3_26 = ((v3_24 + v0_22) * 31);
        int v0_23 = this.companyCode;
        if (v0_23 != 0) {
            v0_24 = v0_23.hashCode();
        } else {
            v0_24 = 0;
        }
        int v0_26;
        int v3_29 = ((v3_26 + v0_24) * 31);
        int v0_25 = this.ownerType;
        if (v0_25 != 0) {
            v0_26 = v0_25.hashCode();
        } else {
            v0_26 = 0;
        }
        int v0_28;
        int v3_31 = ((v3_29 + v0_26) * 31);
        int v0_27 = this.ownerId;
        if (v0_27 != 0) {
            v0_28 = v0_27.hashCode();
        } else {
            v0_28 = 0;
        }
        int v3_0 = ((v3_31 + v0_28) * 31);
        Integer v4_1 = this.status;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v3_0 + v1);
    }

    public final void setCallConfig(com.yunke.module_api.bean.CallConfigBean p1)
    {
        p1.getClass();
        this.callConfig = p1;
        return;
    }

    public final void setCallType(Integer p1)
    {
        this.callType = p1;
        return;
    }

    public final void setCommonConfig(com.yunke.module_api.bean.CommonConfigBean p1)
    {
        p1.getClass();
        this.commonConfig = p1;
        return;
    }

    public final void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public final void setCustomTemplateId(Long p1)
    {
        this.customTemplateId = p1;
        return;
    }

    public final void setDirectionConfig(com.yunke.module_api.bean.DirectionConfigBean p1)
    {
        p1.getClass();
        this.directionConfig = p1;
        return;
    }

    public final void setHangupTaskConfig(java.util.List p1)
    {
        p1.getClass();
        this.hangupTaskConfig = p1;
        return;
    }

    public final void setId(Integer p1)
    {
        this.id = p1;
        return;
    }

    public final void setIntentionTemplateId(Long p1)
    {
        this.intentionTemplateId = p1;
        return;
    }

    public final void setOwnerId(String p1)
    {
        this.ownerId = p1;
        return;
    }

    public final void setOwnerType(Integer p1)
    {
        this.ownerType = p1;
        return;
    }

    public final void setPersonalizedConfig(Integer p1)
    {
        this.personalizedConfig = p1;
        return;
    }

    public final void setStatus(Integer p1)
    {
        this.status = p1;
        return;
    }

    public final void setVoiceConfig(com.yunke.module_api.bean.VoiceConfigTypeBean p1)
    {
        p1.getClass();
        this.voiceConfig = p1;
        return;
    }

    public final void setWorkModel(String p1)
    {
        this.workModel = p1;
        return;
    }

    public final void setWorkScriptId(Long p1)
    {
        this.workScriptId = p1;
        return;
    }

    public final void setWorkScriptName(String p1)
    {
        this.workScriptName = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2_0 = this.callType;
        Integer v3_0 = this.workModel;
        String v4_0 = this.workScriptId;
        String v5 = this.workScriptName;
        com.yunke.module_api.bean.VoiceConfigTypeBean v6 = this.voiceConfig;
        com.yunke.module_api.bean.CallConfigBean v7 = this.callConfig;
        com.yunke.module_api.bean.DirectionConfigBean v8 = this.directionConfig;
        java.util.List v9 = this.hangupTaskConfig;
        com.yunke.module_api.bean.CommonConfigBean v10 = this.commonConfig;
        Integer v11 = this.personalizedConfig;
        Long v12 = this.intentionTemplateId;
        Long v13 = this.customTemplateId;
        String v14 = this.companyCode;
        Integer v16 = this.ownerType;
        Integer v18_1 = this.status;
        String v17 = this.ownerId;
        String v0_3 = new StringBuilder("ModelConfigBean(id=");
        v0_3.append(v1_0);
        v0_3.append(", callType=");
        v0_3.append(v2_0);
        v0_3.append(", workModel=");
        v0_3.append(v3_0);
        v0_3.append(", workScriptId=");
        v0_3.append(v4_0);
        v0_3.append(", workScriptName=");
        v0_3.append(v5);
        v0_3.append(", voiceConfig=");
        v0_3.append(v6);
        v0_3.append(", callConfig=");
        v0_3.append(v7);
        v0_3.append(", directionConfig=");
        v0_3.append(v8);
        v0_3.append(", hangupTaskConfig=");
        v0_3.append(v9);
        v0_3.append(", commonConfig=");
        v0_3.append(v10);
        v0_3.append(", personalizedConfig=");
        v0_3.append(v11);
        v0_3.append(", intentionTemplateId=");
        v0_3.append(v12);
        v0_3.append(", customTemplateId=");
        v0_3.append(v13);
        v0_3.append(", companyCode=");
        v0_3.append(v14);
        v0_3.append(", ownerType=");
        qq0.u(v0_3, v16, ", ownerId=", v17, ", status=");
        v0_3.append(v18_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
