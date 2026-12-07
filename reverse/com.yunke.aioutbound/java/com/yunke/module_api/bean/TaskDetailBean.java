package com.yunke.module_api.bean;
public final class TaskDetailBean implements java.io.Serializable {
    private final String additionalNotes;
    private final int aiAnalysis;
    private int callStatus;
    private final Long callTime;
    private String cellphone;
    private long createTime;
    private int currPosition;
    private final String customerCompany;
    private String customerId;
    private String customerName;
    private int customerSource;
    private String extDial;
    private String id;
    private final int isAddWechat;
    private int isAiAnswer;
    private int isBlackList;
    private boolean isCheck;
    private boolean isCustomer;
    private int isRiskNumber;
    private final int isSendMessage;
    private final String otherInfo;
    private final int phoneCallCount;
    private final String position;
    private String taskId;
    private final Integer tipType;

    public TaskDetailBean(String p1, String p2, String p3, String p4, int p5, int p6, int p7, Long p8, Integer p9, int p10, int p11, int p12, int p13, String p14, String p15)
    {
        this.cellphone = p1;
        this.customerName = p2;
        this.customerCompany = p3;
        this.position = p4;
        this.isSendMessage = p5;
        this.isAddWechat = p6;
        this.aiAnalysis = p7;
        this.callTime = p8;
        this.tipType = p9;
        this.isBlackList = p10;
        this.isRiskNumber = p11;
        this.isAiAnswer = p12;
        this.phoneCallCount = p13;
        this.otherInfo = p14;
        this.additionalNotes = p15;
        this.id = "";
        this.taskId = "";
        this.customerId = "";
        this.extDial = "";
        return;
    }

    public synthetic TaskDetailBean(String p20, String p21, String p22, String p23, int p24, int p25, int p26, Long p27, Integer p28, int p29, int p30, int p31, int p32, String p33, String p34, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        String v6;
        if ((p35 & 4) == 0) {
            v6 = p22;
        } else {
            v6 = "";
        }
        String v7;
        if ((p35 & 8) == 0) {
            v7 = p23;
        } else {
            v7 = "";
        }
        int v8;
        if ((p35 & 16) == 0) {
            v8 = p24;
        } else {
            v8 = 0;
        }
        int v9;
        if ((p35 & 32) == 0) {
            v9 = p25;
        } else {
            v9 = 0;
        }
        int v10;
        if ((p35 & 64) == 0) {
            v10 = p26;
        } else {
            v10 = 0;
        }
        Long v11;
        if ((p35 & 128) == 0) {
            v11 = p27;
        } else {
            v11 = Long.valueOf(0);
        }
        Integer v12;
        if ((p35 & 256) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        int v13;
        if ((p35 & 512) == 0) {
            v13 = p29;
        } else {
            v13 = 2;
        }
        int v14;
        if ((p35 & 1024) == 0) {
            v14 = p30;
        } else {
            v14 = 2;
        }
        int v15;
        if ((p35 & 2048) == 0) {
            v15 = p31;
        } else {
            v15 = 0;
        }
        int v16;
        if ((p35 & 4096) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p35 & 8192) == 0) {
            v17 = p33;
        } else {
            v17 = "";
        }
        String v18;
        if ((p35 & 16384) == 0) {
            v18 = p34;
        } else {
            v18 = "";
        }
        this(p20, p21, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TaskDetailBean copy$default(com.yunke.module_api.bean.TaskDetailBean p16, String p17, String p18, String p19, String p20, int p21, int p22, int p23, Long p24, Integer p25, int p26, int p27, int p28, int p29, String p30, String p31, int p32, Object p33)
    {
        String v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.cellphone;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.customerName;
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.customerCompany;
        }
        String v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.position;
        }
        int v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.isSendMessage;
        }
        int v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.isAddWechat;
        }
        int v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.aiAnalysis;
        }
        Long v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.callTime;
        }
        Integer v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.tipType;
        }
        int v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.isBlackList;
        }
        int v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.isRiskNumber;
        }
        int v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.isAiAnswer;
        }
        int v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.phoneCallCount;
        }
        String v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.otherInfo;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.additionalNotes;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final String component1()
    {
        return this.cellphone;
    }

    public final int component10()
    {
        return this.isBlackList;
    }

    public final int component11()
    {
        return this.isRiskNumber;
    }

    public final int component12()
    {
        return this.isAiAnswer;
    }

    public final int component13()
    {
        return this.phoneCallCount;
    }

    public final String component14()
    {
        return this.otherInfo;
    }

    public final String component15()
    {
        return this.additionalNotes;
    }

    public final String component2()
    {
        return this.customerName;
    }

    public final String component3()
    {
        return this.customerCompany;
    }

    public final String component4()
    {
        return this.position;
    }

    public final int component5()
    {
        return this.isSendMessage;
    }

    public final int component6()
    {
        return this.isAddWechat;
    }

    public final int component7()
    {
        return this.aiAnalysis;
    }

    public final Long component8()
    {
        return this.callTime;
    }

    public final Integer component9()
    {
        return this.tipType;
    }

    public final com.yunke.module_api.bean.TaskDetailBean copy(String p17, String p18, String p19, String p20, int p21, int p22, int p23, Long p24, Integer p25, int p26, int p27, int p28, int p29, String p30, String p31)
    {
        return new com.yunke.module_api.bean.TaskDetailBean(p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TaskDetailBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellphone, ((com.yunke.module_api.bean.TaskDetailBean) p5).cellphone)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_api.bean.TaskDetailBean) p5).customerName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerCompany, ((com.yunke.module_api.bean.TaskDetailBean) p5).customerCompany)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_api.bean.TaskDetailBean) p5).position)) {
                                if (this.isSendMessage == ((com.yunke.module_api.bean.TaskDetailBean) p5).isSendMessage) {
                                    if (this.isAddWechat == ((com.yunke.module_api.bean.TaskDetailBean) p5).isAddWechat) {
                                        if (this.aiAnalysis == ((com.yunke.module_api.bean.TaskDetailBean) p5).aiAnalysis) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.callTime, ((com.yunke.module_api.bean.TaskDetailBean) p5).callTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tipType, ((com.yunke.module_api.bean.TaskDetailBean) p5).tipType)) {
                                                    if (this.isBlackList == ((com.yunke.module_api.bean.TaskDetailBean) p5).isBlackList) {
                                                        if (this.isRiskNumber == ((com.yunke.module_api.bean.TaskDetailBean) p5).isRiskNumber) {
                                                            if (this.isAiAnswer == ((com.yunke.module_api.bean.TaskDetailBean) p5).isAiAnswer) {
                                                                if (this.phoneCallCount == ((com.yunke.module_api.bean.TaskDetailBean) p5).phoneCallCount) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.otherInfo, ((com.yunke.module_api.bean.TaskDetailBean) p5).otherInfo)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.additionalNotes, ((com.yunke.module_api.bean.TaskDetailBean) p5).additionalNotes)) {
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
            return 1;
        }
    }

    public final String fullDialNumber()
    {
        String v0_1;
        String v0_0 = this.cellphone;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = kotlin.text.StringsKt.trim(v0_0).toString();
        }
        String v1_0 = "";
        if (v0_1 == null) {
            v0_1 = "";
        }
        String v3_1 = this.extDial;
        if (v3_1 != null) {
            v1_0 = v3_1;
        }
        String v3_3 = kotlin.text.StringsKt.trim(v1_0).toString();
        if (v0_1.length() != 0) {
            if (v3_3.length() != 0) {
                if ((!kotlin.text.StringsKt.Y(v3_3, ",")) && (!kotlin.text.StringsKt.Y(v3_3, ";"))) {
                    return ec4.c(v0_1, ",", v3_3);
                } else {
                    return v0_1.concat(v3_3);
                }
            } else {
                return v0_1;
            }
        } else {
            return v3_3;
        }
    }

    public final String getAdditionalNotes()
    {
        return this.additionalNotes;
    }

    public final int getAiAnalysis()
    {
        return this.aiAnalysis;
    }

    public final int getCallStatus()
    {
        return this.callStatus;
    }

    public final Long getCallTime()
    {
        return this.callTime;
    }

    public final String getCellphone()
    {
        return this.cellphone;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final int getCurrPosition()
    {
        return this.currPosition;
    }

    public final String getCustomerCompany()
    {
        return this.customerCompany;
    }

    public final String getCustomerId()
    {
        return this.customerId;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final int getCustomerSource()
    {
        return this.customerSource;
    }

    public final String getExtDial()
    {
        return this.extDial;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getOtherInfo()
    {
        return this.otherInfo;
    }

    public final int getPhoneCallCount()
    {
        return this.phoneCallCount;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final Integer getTipType()
    {
        return this.tipType;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.cellphone;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v3_0;
        int v0_20 = (v0_10 * 31);
        int v3_18 = this.customerName;
        if (v3_18 != 0) {
            v3_0 = v3_18.hashCode();
        } else {
            v3_0 = 0;
        }
        int v3_2;
        int v0_2 = ((v0_20 + v3_0) * 31);
        int v3_1 = this.customerCompany;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        int v3_4;
        int v0_4 = ((v0_2 + v3_2) * 31);
        int v3_3 = this.position;
        if (v3_3 != 0) {
            v3_4 = v3_3.hashCode();
        } else {
            v3_4 = 0;
        }
        int v3_9;
        int v0_9 = s12.c(this.aiAnalysis, s12.c(this.isAddWechat, s12.c(this.isSendMessage, ((v0_4 + v3_4) * 31), 31), 31), 31);
        int v3_8 = this.callTime;
        if (v3_8 != 0) {
            v3_9 = v3_8.hashCode();
        } else {
            v3_9 = 0;
        }
        int v3_11;
        int v0_12 = ((v0_9 + v3_9) * 31);
        int v3_10 = this.tipType;
        if (v3_10 != 0) {
            v3_11 = v3_10.hashCode();
        } else {
            v3_11 = 0;
        }
        int v3_17;
        int v0_18 = s12.c(this.phoneCallCount, s12.c(this.isAiAnswer, s12.c(this.isRiskNumber, s12.c(this.isBlackList, ((v0_12 + v3_11) * 31), 31), 31), 31), 31);
        int v3_16 = this.otherInfo;
        if (v3_16 != 0) {
            v3_17 = v3_16.hashCode();
        } else {
            v3_17 = 0;
        }
        int v0_21 = ((v0_18 + v3_17) * 31);
        String v4_1 = this.additionalNotes;
        if (v4_1 != null) {
            v1 = v4_1.hashCode();
        }
        return (v0_21 + v1);
    }

    public final int isAddWechat()
    {
        return this.isAddWechat;
    }

    public final int isAiAnswer()
    {
        return this.isAiAnswer;
    }

    public final boolean isBaiRongTask()
    {
        int v1_1 = this.customerSource;
        if ((v1_1 != 4) && (v1_1 != 5)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final int isBlackList()
    {
        return this.isBlackList;
    }

    public final boolean isCheck()
    {
        return this.isCheck;
    }

    public final boolean isCustomer()
    {
        return this.isCustomer;
    }

    public final int isRiskNumber()
    {
        return this.isRiskNumber;
    }

    public final int isSendMessage()
    {
        return this.isSendMessage;
    }

    public final void normalizeDialParts()
    {
        String v0_1;
        String v0_0 = this.cellphone;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = kotlin.text.StringsKt.trim(v0_0).toString();
        }
        if (v0_1 == null) {
            v0_1 = "";
        }
        if (v0_1.length() != 0) {
            int v2_1 = this.extDial;
            if (v2_1 == 0) {
                v2_1 = "";
            }
            if ((v2_1.length() <= 0) || ((kotlin.text.StringsKt.p(v0_1, 44)) || (kotlin.text.StringsKt.p(v0_1, 59)))) {
                int v5_1 = kotlin.text.StringsKt.y(v0_1, 44, 0, 6);
                if (v5_1 < 0) {
                    v5_1 = kotlin.text.StringsKt.y(v0_1, 59, 0, 6);
                }
                if (v5_1 >= 0) {
                    String v1_2 = kotlin.text.StringsKt.trim(v0_1.substring(0, v5_1)).toString();
                    if (v1_2.length() != 0) {
                        this.cellphone = v1_2;
                        this.extDial = v0_1.substring(v5_1);
                        return;
                    }
                } else {
                    if (this.extDial == null) {
                        this.extDial = "";
                        return;
                    }
                }
            } else {
                this.extDial = v2_1;
                return;
            }
        }
        return;
    }

    public final void setAiAnswer(int p1)
    {
        this.isAiAnswer = p1;
        return;
    }

    public final void setBlackList(int p1)
    {
        this.isBlackList = p1;
        return;
    }

    public final void setCallStatus(int p1)
    {
        this.callStatus = p1;
        return;
    }

    public final void setCellphone(String p1)
    {
        this.cellphone = p1;
        return;
    }

    public final void setCheck(boolean p1)
    {
        this.isCheck = p1;
        return;
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setCurrPosition(int p1)
    {
        this.currPosition = p1;
        return;
    }

    public final void setCustomer(boolean p1)
    {
        this.isCustomer = p1;
        return;
    }

    public final void setCustomerId(String p1)
    {
        this.customerId = p1;
        return;
    }

    public final void setCustomerName(String p1)
    {
        this.customerName = p1;
        return;
    }

    public final void setCustomerSource(int p1)
    {
        this.customerSource = p1;
        return;
    }

    public final void setExtDial(String p1)
    {
        this.extDial = p1;
        return;
    }

    public final void setId(String p1)
    {
        p1.getClass();
        this.id = p1;
        return;
    }

    public final void setRiskNumber(int p1)
    {
        this.isRiskNumber = p1;
        return;
    }

    public final void setTaskId(String p1)
    {
        p1.getClass();
        this.taskId = p1;
        return;
    }

    public String toString()
    {
        int v3_0 = this.customerCompany;
        String v4 = this.position;
        int v5 = this.isSendMessage;
        int v6 = this.isAddWechat;
        int v7 = this.aiAnalysis;
        Long v8 = this.callTime;
        Integer v9 = this.tipType;
        int v10 = this.isBlackList;
        int v11 = this.isRiskNumber;
        int v12 = this.isAiAnswer;
        String v14 = this.otherInfo;
        String v17_1 = this.additionalNotes;
        int v16 = this.phoneCallCount;
        String v0_3 = qq0.m("TaskDetailBean(cellphone=", this.cellphone, ", customerName=", this.customerName, ", customerCompany=");
        qq0.x(v0_3, v3_0, ", position=", v4, ", isSendMessage=");
        ax3.B(v0_3, v5, ", isAddWechat=", v6, ", aiAnalysis=");
        v0_3.append(v7);
        v0_3.append(", callTime=");
        v0_3.append(v8);
        v0_3.append(", tipType=");
        v0_3.append(v9);
        v0_3.append(", isBlackList=");
        v0_3.append(v10);
        v0_3.append(", isRiskNumber=");
        ax3.B(v0_3, v11, ", isAiAnswer=", v12, ", phoneCallCount=");
        qq0.t(v0_3, v16, ", otherInfo=", v14, ", additionalNotes=");
        return ee.k(v0_3, v17_1, ")");
    }
}
