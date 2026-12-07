package com.yunke.module_api.bean;
public final class PotentialCustomerBean implements java.io.Serializable {
    private final String additionalNotes;
    private final int callDuration;
    private final String callId;
    private final Integer callNum;
    private final Integer callStatus;
    private final long callTime;
    private final String cellphone;
    private final String customerCompany;
    private final String customerName;
    private final Integer hangupType;
    private final String id;
    private final Integer isAddWechat;
    private final Integer isAiAnswer;
    private final Integer isReceive;
    private final Integer isSendMessage;
    private final String otherInfo;
    private final String position;
    private final String taskId;
    private final String taskName;
    private final Integer tipType;

    public PotentialCustomerBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, Integer p10, Integer p11, Integer p12, Integer p13, Integer p14, String p15, long p16, int p18, Integer p19, Integer p20, Integer p21)
    {
        p1.getClass();
        this.id = p1;
        this.taskId = p2;
        this.callId = p3;
        this.taskName = p4;
        this.customerName = p5;
        this.cellphone = p6;
        this.customerCompany = p7;
        this.position = p8;
        this.otherInfo = p9;
        this.isSendMessage = p10;
        this.isReceive = p11;
        this.isAddWechat = p12;
        this.hangupType = p13;
        this.callNum = p14;
        this.additionalNotes = p15;
        this.callTime = p16;
        this.callDuration = p18;
        this.tipType = p19;
        this.callStatus = p20;
        this.isAiAnswer = p21;
        return;
    }

    public synthetic PotentialCustomerBean(String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, Integer p34, Integer p35, Integer p36, Integer p37, Integer p38, String p39, long p40, int p42, Integer p43, Integer p44, Integer p45, int p46, kotlin.jvm.internal.DefaultConstructorMarker p47)
    {
        String v5;
        if ((p46 & 4) == 0) {
            v5 = p27;
        } else {
            v5 = 0;
        }
        String v6;
        if ((p46 & 8) == 0) {
            v6 = p28;
        } else {
            v6 = 0;
        }
        Integer v23;
        if ((p46 & 524288) == 0) {
            v23 = p45;
        } else {
            v23 = 0;
        }
        this(p25, p26, v5, v6, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p39, p40, p42, p43, p44, v23);
        return;
    }

    public static synthetic com.yunke.module_api.bean.PotentialCustomerBean copy$default(com.yunke.module_api.bean.PotentialCustomerBean p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, Integer p27, Integer p28, Integer p29, Integer p30, Integer p31, String p32, long p33, int p35, Integer p36, Integer p37, Integer p38, int p39, Object p40)
    {
        Integer v2_1;
        if ((p39 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p39 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.taskId;
        }
        String v4_1;
        if ((p39 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.callId;
        }
        String v5_1;
        if ((p39 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.taskName;
        }
        String v6_1;
        if ((p39 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.customerName;
        }
        String v7_1;
        if ((p39 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.cellphone;
        }
        String v8_1;
        if ((p39 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.customerCompany;
        }
        String v9_1;
        if ((p39 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.position;
        }
        String v10_1;
        if ((p39 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.otherInfo;
        }
        Integer v11_1;
        if ((p39 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.isSendMessage;
        }
        Integer v12_1;
        if ((p39 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.isReceive;
        }
        Integer v13_1;
        if ((p39 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.isAddWechat;
        }
        Integer v14_1;
        if ((p39 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.hangupType;
        }
        Integer v15_1;
        if ((p39 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.callNum;
        }
        Integer v2_3;
        if ((p39 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.additionalNotes;
        }
        Integer v1_1;
        if ((p39 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.callTime;
        }
        Integer v1_2;
        if ((p39 & 65536) == 0) {
            v1_2 = p35;
        } else {
            v1_2 = p17.callDuration;
        }
        Integer v2_6;
        if ((p39 & 131072) == 0) {
            v2_6 = p36;
        } else {
            v2_6 = p17.tipType;
        }
        Integer v1_3;
        if ((p39 & 262144) == 0) {
            v1_3 = p37;
        } else {
            v1_3 = p17.callStatus;
        }
        Integer v39_1;
        Integer v38_1;
        if ((p39 & 524288) == 0) {
            v39_1 = p38;
            v38_1 = v1_3;
        } else {
            v38_1 = v1_3;
            v39_1 = p17.isAiAnswer;
        }
        return p17.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v1_1, v1_2, v2_6, v38_1, v39_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.isSendMessage;
    }

    public final Integer component11()
    {
        return this.isReceive;
    }

    public final Integer component12()
    {
        return this.isAddWechat;
    }

    public final Integer component13()
    {
        return this.hangupType;
    }

    public final Integer component14()
    {
        return this.callNum;
    }

    public final String component15()
    {
        return this.additionalNotes;
    }

    public final long component16()
    {
        return this.callTime;
    }

    public final int component17()
    {
        return this.callDuration;
    }

    public final Integer component18()
    {
        return this.tipType;
    }

    public final Integer component19()
    {
        return this.callStatus;
    }

    public final String component2()
    {
        return this.taskId;
    }

    public final Integer component20()
    {
        return this.isAiAnswer;
    }

    public final String component3()
    {
        return this.callId;
    }

    public final String component4()
    {
        return this.taskName;
    }

    public final String component5()
    {
        return this.customerName;
    }

    public final String component6()
    {
        return this.cellphone;
    }

    public final String component7()
    {
        return this.customerCompany;
    }

    public final String component8()
    {
        return this.position;
    }

    public final String component9()
    {
        return this.otherInfo;
    }

    public final com.yunke.module_api.bean.PotentialCustomerBean copy(String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, Integer p32, Integer p33, Integer p34, Integer p35, Integer p36, String p37, long p38, int p40, Integer p41, Integer p42, Integer p43)
    {
        p23.getClass();
        return new com.yunke.module_api.bean.PotentialCustomerBean(p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36, p37, p38, p40, p41, p42, p43);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.PotentialCustomerBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).taskId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callId, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).callId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskName, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).taskName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).customerName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellphone, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).cellphone)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCompany, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).customerCompany)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).position)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.otherInfo, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).otherInfo)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.isSendMessage, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).isSendMessage)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.isReceive, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).isReceive)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isAddWechat, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).isAddWechat)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.hangupType, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).hangupType)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.callNum, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).callNum)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.additionalNotes, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).additionalNotes)) {
                                                                            if (this.callTime == ((com.yunke.module_api.bean.PotentialCustomerBean) p8).callTime) {
                                                                                if (this.callDuration == ((com.yunke.module_api.bean.PotentialCustomerBean) p8).callDuration) {
                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipType, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).tipType)) {
                                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callStatus, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).callStatus)) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.isAiAnswer, ((com.yunke.module_api.bean.PotentialCustomerBean) p8).isAiAnswer)) {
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
            return 1;
        }
    }

    public final String getAdditionalNotes()
    {
        return this.additionalNotes;
    }

    public final int getCallDuration()
    {
        return this.callDuration;
    }

    public final String getCallId()
    {
        return this.callId;
    }

    public final Integer getCallNum()
    {
        return this.callNum;
    }

    public final Integer getCallStatus()
    {
        return this.callStatus;
    }

    public final long getCallTime()
    {
        return this.callTime;
    }

    public final String getCellphone()
    {
        return this.cellphone;
    }

    public final String getCustomerCompany()
    {
        return this.customerCompany;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final Integer getHangupType()
    {
        return this.hangupType;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getOtherInfo()
    {
        return this.otherInfo;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getTaskName()
    {
        return this.taskName;
    }

    public final Integer getTipType()
    {
        return this.tipType;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_20 = (this.id.hashCode() * 31);
        int v2_18 = this.taskId;
        int v3 = 0;
        if (v2_18 != 0) {
            v2_0 = v2_18.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_20 + v2_0) * 31);
        int v2_7 = this.callId;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_13 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.taskName;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_16 = ((v0_13 + v2_10) * 31);
        int v2_11 = this.customerName;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_18 = ((v0_16 + v2_12) * 31);
        int v2_13 = this.cellphone;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_21 = ((v0_18 + v2_14) * 31);
        int v2_15 = this.customerCompany;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_19;
        int v0_23 = ((v0_21 + v2_16) * 31);
        int v2_17 = this.position;
        if (v2_17 != 0) {
            v2_19 = v2_17.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_21;
        int v0_25 = ((v0_23 + v2_19) * 31);
        int v2_20 = this.otherInfo;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v2_23;
        int v0_27 = ((v0_25 + v2_21) * 31);
        int v2_22 = this.isSendMessage;
        if (v2_22 != 0) {
            v2_23 = v2_22.hashCode();
        } else {
            v2_23 = 0;
        }
        int v2_25;
        int v0_29 = ((v0_27 + v2_23) * 31);
        int v2_24 = this.isReceive;
        if (v2_24 != 0) {
            v2_25 = v2_24.hashCode();
        } else {
            v2_25 = 0;
        }
        int v2_27;
        int v0_31 = ((v0_29 + v2_25) * 31);
        int v2_26 = this.isAddWechat;
        if (v2_26 != 0) {
            v2_27 = v2_26.hashCode();
        } else {
            v2_27 = 0;
        }
        int v2_29;
        int v0_33 = ((v0_31 + v2_27) * 31);
        int v2_28 = this.hangupType;
        if (v2_28 != 0) {
            v2_29 = v2_28.hashCode();
        } else {
            v2_29 = 0;
        }
        int v2_31;
        int v0_35 = ((v0_33 + v2_29) * 31);
        int v2_30 = this.callNum;
        if (v2_30 != 0) {
            v2_31 = v2_30.hashCode();
        } else {
            v2_31 = 0;
        }
        int v2_1;
        int v0_37 = ((v0_35 + v2_31) * 31);
        int v2_32 = this.additionalNotes;
        if (v2_32 != 0) {
            v2_1 = v2_32.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_4;
        int v0_4 = s12.c(this.callDuration, ee.b(((v0_37 + v2_1) * 31), 31, this.callTime), 31);
        int v2_3 = this.tipType;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_7 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.callStatus;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_10 = ((v0_7 + v2_6) * 31);
        Integer v6_1 = this.isAiAnswer;
        if (v6_1 != null) {
            v3 = v6_1.hashCode();
        }
        return (v0_10 + v3);
    }

    public final Integer isAddWechat()
    {
        return this.isAddWechat;
    }

    public final Integer isAiAnswer()
    {
        return this.isAiAnswer;
    }

    public final Integer isReceive()
    {
        return this.isReceive;
    }

    public final Integer isSendMessage()
    {
        return this.isSendMessage;
    }

    public String toString()
    {
        Integer v3_0 = this.callId;
        Integer v4_0 = this.taskName;
        String v5 = this.customerName;
        String v6 = this.cellphone;
        String v7 = this.customerCompany;
        String v8 = this.position;
        String v9 = this.otherInfo;
        Integer v10 = this.isSendMessage;
        Integer v11 = this.isReceive;
        Integer v12 = this.isAddWechat;
        String v15 = this.additionalNotes;
        Integer v16 = this.hangupType;
        Integer v17 = this.callNum;
        long v18 = this.callTime;
        Integer v20 = this.tipType;
        Integer v23_1 = this.isAiAnswer;
        Integer v21 = this.callStatus;
        int v22 = this.callDuration;
        String v0_3 = qq0.m("PotentialCustomerBean(id=", this.id, ", taskId=", this.taskId, ", callId=");
        qq0.x(v0_3, v3_0, ", taskName=", v4_0, ", customerName=");
        qq0.x(v0_3, v5, ", cellphone=", v6, ", customerCompany=");
        qq0.x(v0_3, v7, ", position=", v8, ", otherInfo=");
        qq0.w(v0_3, v9, ", isSendMessage=", v10, ", isReceive=");
        s12.x(v0_3, v11, ", isAddWechat=", v12, ", hangupType=");
        s12.x(v0_3, v16, ", callNum=", v17, ", additionalNotes=");
        v0_3.append(v15);
        v0_3.append(", callTime=");
        v0_3.append(v18);
        v0_3.append(", callDuration=");
        v0_3.append(v22);
        v0_3.append(", tipType=");
        v0_3.append(v20);
        v0_3.append(", callStatus=");
        v0_3.append(v21);
        v0_3.append(", isAiAnswer=");
        v0_3.append(v23_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
