package com.yunke.module_api.bean;
public final class ScriptListApiBean implements java.io.Serializable {
    private final String companyCode;
    private final Integer enableCompanyKb;
    private final Integer enableHistoryMemory;
    private final Integer enablePersonalKb;
    private final String generalGreeting;
    private final String greetingAudioName;
    private final String greetingAudioSize;
    private final String greetingAudioUrl;
    private final int greetingType;
    private final long id;
    private boolean isCheck;
    private final Integer isDefault;
    private final Integer isLocked;
    private boolean isSelect;
    private final String name;
    private final Integer ownerType;
    private final String personalizedGreeting;
    private final Integer personalizedGreetingSwitch;
    private String prompt;
    private final String scriptId;
    private final Integer scriptType;
    private final Integer sourceType;
    private Integer status;

    public ScriptListApiBean(long p1, String p3, String p4, Integer p5, String p6, Integer p7, String p8, Integer p9, String p10, String p11, Integer p12, Integer p13, Integer p14, Integer p15, Integer p16, Integer p17, Integer p18, int p19, String p20, String p21, String p22)
    {
        this.id = p1;
        this.scriptId = p3;
        this.companyCode = p4;
        this.ownerType = p5;
        this.name = p6;
        this.scriptType = p7;
        this.generalGreeting = p8;
        this.personalizedGreetingSwitch = p9;
        this.personalizedGreeting = p10;
        this.prompt = p11;
        this.enableHistoryMemory = p12;
        this.enableCompanyKb = p13;
        this.enablePersonalKb = p14;
        this.isLocked = p15;
        this.status = p16;
        this.sourceType = p17;
        this.isDefault = p18;
        this.greetingType = p19;
        this.greetingAudioUrl = p20;
        this.greetingAudioName = p21;
        this.greetingAudioSize = p22;
        return;
    }

    public synthetic ScriptListApiBean(long p26, String p28, String p29, Integer p30, String p31, Integer p32, String p33, Integer p34, String p35, String p36, Integer p37, Integer p38, Integer p39, Integer p40, Integer p41, Integer p42, Integer p43, int p44, String p45, String p46, String p47, int p48, kotlin.jvm.internal.DefaultConstructorMarker p49)
    {
        Integer v11;
        if ((p48 & 128) == 0) {
            v11 = p34;
        } else {
            v11 = Integer.valueOf(0);
        }
        int v21;
        if ((131072 & p48) == 0) {
            v21 = p44;
        } else {
            v21 = 1;
        }
        String v22;
        if ((262144 & p48) == 0) {
            v22 = p45;
        } else {
            v22 = 0;
        }
        String v23;
        if ((524288 & p48) == 0) {
            v23 = p46;
        } else {
            v23 = 0;
        }
        Integer v14;
        Integer v17;
        Integer v18;
        String v13;
        long v3;
        String v12;
        String v24;
        Integer v15;
        String v8;
        String v5;
        Integer v9;
        com.yunke.module_api.bean.ScriptListApiBean v2_1;
        String v10;
        String v6;
        Integer v16;
        Integer v19;
        Integer v7;
        Integer v20;
        if ((p48 & 1048576) == 0) {
            v24 = p47;
            v2_1 = this;
            v3 = p26;
            v5 = p28;
            v6 = p29;
            v7 = p30;
            v8 = p31;
            v9 = p32;
            v10 = p33;
            v12 = p35;
            v13 = p36;
            v14 = p37;
            v15 = p38;
            v16 = p39;
            v17 = p40;
            v18 = p41;
            v19 = p42;
            v20 = p43;
        } else {
            v24 = 0;
            v3 = p26;
            v5 = p28;
            v6 = p29;
            v7 = p30;
            v8 = p31;
            v9 = p32;
            v10 = p33;
            v12 = p35;
            v13 = p36;
            v14 = p37;
            v15 = p38;
            v16 = p39;
            v17 = p40;
            v18 = p41;
            v19 = p42;
            v20 = p43;
            v2_1 = this;
        }
        v2_1(v3, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, v23, v24);
        return;
    }

    public static synthetic com.yunke.module_api.bean.ScriptListApiBean copy$default(com.yunke.module_api.bean.ScriptListApiBean p19, long p20, String p22, String p23, Integer p24, String p25, Integer p26, String p27, Integer p28, String p29, String p30, Integer p31, Integer p32, Integer p33, Integer p34, Integer p35, Integer p36, Integer p37, int p38, String p39, String p40, String p41, int p42, Object p43)
    {
        Integer v2_1;
        if ((p42 & 1) == 0) {
            v2_1 = p20;
        } else {
            v2_1 = p19.id;
        }
        String v4_1;
        if ((p42 & 2) == 0) {
            v4_1 = p22;
        } else {
            v4_1 = p19.scriptId;
        }
        String v5_1;
        if ((p42 & 4) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = p19.companyCode;
        }
        Integer v6_1;
        if ((p42 & 8) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = p19.ownerType;
        }
        String v7_1;
        if ((p42 & 16) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = p19.name;
        }
        Integer v8_1;
        if ((p42 & 32) == 0) {
            v8_1 = p26;
        } else {
            v8_1 = p19.scriptType;
        }
        String v9_1;
        if ((p42 & 64) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = p19.generalGreeting;
        }
        Integer v10_1;
        if ((p42 & 128) == 0) {
            v10_1 = p28;
        } else {
            v10_1 = p19.personalizedGreetingSwitch;
        }
        String v11_1;
        if ((p42 & 256) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = p19.personalizedGreeting;
        }
        String v12_1;
        if ((p42 & 512) == 0) {
            v12_1 = p30;
        } else {
            v12_1 = p19.prompt;
        }
        Integer v13_1;
        if ((p42 & 1024) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = p19.enableHistoryMemory;
        }
        Integer v14_1;
        if ((p42 & 2048) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = p19.enableCompanyKb;
        }
        Integer v15_1;
        if ((p42 & 4096) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = p19.enablePersonalKb;
        }
        Integer v2_3;
        if ((p42 & 8192) == 0) {
            v2_3 = p34;
        } else {
            v2_3 = p19.isLocked;
        }
        Integer v3_1;
        if ((p42 & 16384) == 0) {
            v3_1 = p35;
        } else {
            v3_1 = p19.status;
        }
        String v1_1;
        if ((p42 & 32768) == 0) {
            v1_1 = p36;
        } else {
            v1_1 = p19.sourceType;
        }
        String v1_2;
        if ((p42 & 65536) == 0) {
            v1_2 = p37;
        } else {
            v1_2 = p19.isDefault;
        }
        String v1_3;
        if ((p42 & 131072) == 0) {
            v1_3 = p38;
        } else {
            v1_3 = p19.greetingType;
        }
        String v1_4;
        if ((p42 & 262144) == 0) {
            v1_4 = p39;
        } else {
            v1_4 = p19.greetingAudioUrl;
        }
        String v1_5;
        if ((p42 & 524288) == 0) {
            v1_5 = p40;
        } else {
            v1_5 = p19.greetingAudioName;
        }
        String v42_1;
        String v41_1;
        if ((p42 & 1048576) == 0) {
            v42_1 = p41;
            v41_1 = v1_5;
        } else {
            v41_1 = v1_5;
            v42_1 = p19.greetingAudioSize;
        }
        return p19.copy(v2_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v3_1, v1_1, v1_2, v1_3, v1_4, v41_1, v42_1);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.prompt;
    }

    public final Integer component11()
    {
        return this.enableHistoryMemory;
    }

    public final Integer component12()
    {
        return this.enableCompanyKb;
    }

    public final Integer component13()
    {
        return this.enablePersonalKb;
    }

    public final Integer component14()
    {
        return this.isLocked;
    }

    public final Integer component15()
    {
        return this.status;
    }

    public final Integer component16()
    {
        return this.sourceType;
    }

    public final Integer component17()
    {
        return this.isDefault;
    }

    public final int component18()
    {
        return this.greetingType;
    }

    public final String component19()
    {
        return this.greetingAudioUrl;
    }

    public final String component2()
    {
        return this.scriptId;
    }

    public final String component20()
    {
        return this.greetingAudioName;
    }

    public final String component21()
    {
        return this.greetingAudioSize;
    }

    public final String component3()
    {
        return this.companyCode;
    }

    public final Integer component4()
    {
        return this.ownerType;
    }

    public final String component5()
    {
        return this.name;
    }

    public final Integer component6()
    {
        return this.scriptType;
    }

    public final String component7()
    {
        return this.generalGreeting;
    }

    public final Integer component8()
    {
        return this.personalizedGreetingSwitch;
    }

    public final String component9()
    {
        return this.personalizedGreeting;
    }

    public final com.yunke.module_api.bean.ScriptListApiBean copy(long p24, String p26, String p27, Integer p28, String p29, Integer p30, String p31, Integer p32, String p33, String p34, Integer p35, Integer p36, Integer p37, Integer p38, Integer p39, Integer p40, Integer p41, int p42, String p43, String p44, String p45)
    {
        return new com.yunke.module_api.bean.ScriptListApiBean(p24, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p44, p45);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.ScriptListApiBean)) {
                if (this.id == ((com.yunke.module_api.bean.ScriptListApiBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.scriptId, ((com.yunke.module_api.bean.ScriptListApiBean) p8).scriptId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.ScriptListApiBean) p8).companyCode)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.ownerType, ((com.yunke.module_api.bean.ScriptListApiBean) p8).ownerType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.module_api.bean.ScriptListApiBean) p8).name)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.scriptType, ((com.yunke.module_api.bean.ScriptListApiBean) p8).scriptType)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.generalGreeting, ((com.yunke.module_api.bean.ScriptListApiBean) p8).generalGreeting)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.personalizedGreetingSwitch, ((com.yunke.module_api.bean.ScriptListApiBean) p8).personalizedGreetingSwitch)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.personalizedGreeting, ((com.yunke.module_api.bean.ScriptListApiBean) p8).personalizedGreeting)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.prompt, ((com.yunke.module_api.bean.ScriptListApiBean) p8).prompt)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.enableHistoryMemory, ((com.yunke.module_api.bean.ScriptListApiBean) p8).enableHistoryMemory)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.enableCompanyKb, ((com.yunke.module_api.bean.ScriptListApiBean) p8).enableCompanyKb)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.enablePersonalKb, ((com.yunke.module_api.bean.ScriptListApiBean) p8).enablePersonalKb)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isLocked, ((com.yunke.module_api.bean.ScriptListApiBean) p8).isLocked)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.module_api.bean.ScriptListApiBean) p8).status)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sourceType, ((com.yunke.module_api.bean.ScriptListApiBean) p8).sourceType)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.isDefault, ((com.yunke.module_api.bean.ScriptListApiBean) p8).isDefault)) {
                                                                                    if (this.greetingType == ((com.yunke.module_api.bean.ScriptListApiBean) p8).greetingType) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.greetingAudioUrl, ((com.yunke.module_api.bean.ScriptListApiBean) p8).greetingAudioUrl)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.greetingAudioName, ((com.yunke.module_api.bean.ScriptListApiBean) p8).greetingAudioName)) {
                                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.greetingAudioSize, ((com.yunke.module_api.bean.ScriptListApiBean) p8).greetingAudioSize)) {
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
            return 1;
        }
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final Integer getEnableCompanyKb()
    {
        return this.enableCompanyKb;
    }

    public final Integer getEnableHistoryMemory()
    {
        return this.enableHistoryMemory;
    }

    public final Integer getEnablePersonalKb()
    {
        return this.enablePersonalKb;
    }

    public final String getGeneralGreeting()
    {
        return this.generalGreeting;
    }

    public final String getGreetingAudioName()
    {
        return this.greetingAudioName;
    }

    public final String getGreetingAudioSize()
    {
        return this.greetingAudioSize;
    }

    public final String getGreetingAudioUrl()
    {
        return this.greetingAudioUrl;
    }

    public final int getGreetingType()
    {
        return this.greetingType;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final Integer getOwnerType()
    {
        return this.ownerType;
    }

    public final String getPersonalizedGreeting()
    {
        return this.personalizedGreeting;
    }

    public final Integer getPersonalizedGreetingSwitch()
    {
        return this.personalizedGreetingSwitch;
    }

    public final String getPrompt()
    {
        return this.prompt;
    }

    public final String getScriptId()
    {
        return this.scriptId;
    }

    public final Integer getScriptType()
    {
        return this.scriptType;
    }

    public final Integer getSourceType()
    {
        return this.sourceType;
    }

    public final Integer getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_23 = (Long.hashCode(this.id) * 31);
        int v2_22 = this.scriptId;
        int v3 = 0;
        if (v2_22 != 0) {
            v2_0 = v2_22.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_12;
        int v0_8 = ((v0_23 + v2_0) * 31);
        int v2_10 = this.companyCode;
        if (v2_10 != 0) {
            v2_12 = v2_10.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_16 = ((v0_8 + v2_12) * 31);
        int v2_13 = this.ownerType;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_19 = ((v0_16 + v2_14) * 31);
        int v2_15 = this.name;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_18;
        int v0_21 = ((v0_19 + v2_16) * 31);
        int v2_17 = this.scriptType;
        if (v2_17 != 0) {
            v2_18 = v2_17.hashCode();
        } else {
            v2_18 = 0;
        }
        int v2_20;
        int v0_24 = ((v0_21 + v2_18) * 31);
        int v2_19 = this.generalGreeting;
        if (v2_19 != 0) {
            v2_20 = v2_19.hashCode();
        } else {
            v2_20 = 0;
        }
        int v2_23;
        int v0_26 = ((v0_24 + v2_20) * 31);
        int v2_21 = this.personalizedGreetingSwitch;
        if (v2_21 != 0) {
            v2_23 = v2_21.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_25;
        int v0_28 = ((v0_26 + v2_23) * 31);
        int v2_24 = this.personalizedGreeting;
        if (v2_24 != 0) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        int v2_27;
        int v0_30 = ((v0_28 + v2_25) * 31);
        int v2_26 = this.prompt;
        if (v2_26 != 0) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        int v2_29;
        int v0_32 = ((v0_30 + v2_27) * 31);
        int v2_28 = this.enableHistoryMemory;
        if (v2_28 != 0) {
            v2_29 = v2_28.hashCode();
        } else {
            v2_29 = 0;
        }
        int v2_31;
        int v0_34 = ((v0_32 + v2_29) * 31);
        int v2_30 = this.enableCompanyKb;
        if (v2_30 != 0) {
            v2_31 = v2_30.hashCode();
        } else {
            v2_31 = 0;
        }
        int v2_33;
        int v0_36 = ((v0_34 + v2_31) * 31);
        int v2_32 = this.enablePersonalKb;
        if (v2_32 != 0) {
            v2_33 = v2_32.hashCode();
        } else {
            v2_33 = 0;
        }
        int v2_35;
        int v0_38 = ((v0_36 + v2_33) * 31);
        int v2_34 = this.isLocked;
        if (v2_34 != 0) {
            v2_35 = v2_34.hashCode();
        } else {
            v2_35 = 0;
        }
        int v2_1;
        int v0_40 = ((v0_38 + v2_35) * 31);
        int v2_36 = this.status;
        if (v2_36 != 0) {
            v2_1 = v2_36.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_2 = ((v0_40 + v2_1) * 31);
        int v2_2 = this.sourceType;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_5 = ((v0_2 + v2_3) * 31);
        int v2_4 = this.isDefault;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_8;
        int v0_9 = s12.c(this.greetingType, ((v0_5 + v2_5) * 31), 31);
        int v2_7 = this.greetingAudioUrl;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_11;
        int v0_11 = ((v0_9 + v2_8) * 31);
        int v2_9 = this.greetingAudioName;
        if (v2_9 != 0) {
            v2_11 = v2_9.hashCode();
        } else {
            v2_11 = 0;
        }
        int v0_13 = ((v0_11 + v2_11) * 31);
        String v4_1 = this.greetingAudioSize;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_13 + v3);
    }

    public final boolean isCheck()
    {
        return this.isCheck;
    }

    public final Integer isDefault()
    {
        return this.isDefault;
    }

    public final Integer isLocked()
    {
        return this.isLocked;
    }

    public final boolean isSelect()
    {
        return this.isSelect;
    }

    public final void setCheck(boolean p1)
    {
        this.isCheck = p1;
        return;
    }

    public final void setPrompt(String p1)
    {
        this.prompt = p1;
        return;
    }

    public final void setSelect(boolean p1)
    {
        this.isSelect = p1;
        return;
    }

    public final void setStatus(Integer p1)
    {
        this.status = p1;
        return;
    }

    public String toString()
    {
        String v4_0 = this.companyCode;
        Integer v5 = this.ownerType;
        String v6 = this.name;
        Integer v7 = this.scriptType;
        String v8 = this.generalGreeting;
        Integer v9 = this.personalizedGreetingSwitch;
        String v10 = this.personalizedGreeting;
        String v11 = this.prompt;
        Integer v12 = this.enableHistoryMemory;
        Integer v13 = this.enableCompanyKb;
        Integer v14 = this.enablePersonalKb;
        Integer v16 = this.isLocked;
        Integer v17 = this.status;
        Integer v18 = this.sourceType;
        Integer v19 = this.isDefault;
        int v20 = this.greetingType;
        String v21 = this.greetingAudioUrl;
        String v23_1 = this.greetingAudioSize;
        String v22 = this.greetingAudioName;
        String v0_3 = s12.n(this.id, "ScriptListApiBean(id=", ", scriptId=", this.scriptId);
        v0_3.append(", companyCode=");
        v0_3.append(v4_0);
        v0_3.append(", ownerType=");
        v0_3.append(v5);
        v0_3.append(", name=");
        v0_3.append(v6);
        v0_3.append(", scriptType=");
        v0_3.append(v7);
        v0_3.append(", generalGreeting=");
        v0_3.append(v8);
        v0_3.append(", personalizedGreetingSwitch=");
        v0_3.append(v9);
        qq0.x(v0_3, ", personalizedGreeting=", v10, ", prompt=", v11);
        v0_3.append(", enableHistoryMemory=");
        v0_3.append(v12);
        v0_3.append(", enableCompanyKb=");
        v0_3.append(v13);
        v0_3.append(", enablePersonalKb=");
        v0_3.append(v14);
        v0_3.append(", isLocked=");
        v0_3.append(v16);
        v0_3.append(", status=");
        v0_3.append(v17);
        v0_3.append(", sourceType=");
        v0_3.append(v18);
        v0_3.append(", isDefault=");
        v0_3.append(v19);
        v0_3.append(", greetingType=");
        v0_3.append(v20);
        qq0.x(v0_3, ", greetingAudioUrl=", v21, ", greetingAudioName=", v22);
        return ee.l(v0_3, ", greetingAudioSize=", v23_1, ")");
    }
}
