package com.yunke.module_db.bean;
public final class CallRecordDbBean implements java.io.Serializable {
    private String actionId;
    private final String callId;
    private long callSeconds;
    private long callStartTime;
    private int callType;
    private final String company;
    private final String content;
    private final long createTime;
    private final String customerId;
    private final String customerName;
    private int hangUpType;
    private long id;
    private String intention;
    private String nextContactTime;
    private String normalTag;
    private int ordinaryTelephone;
    private String path;
    private final String phone;
    private String phoneCallId;
    private int progress;
    private int receivedStatus;
    private String remark;
    private int submitStatus;
    private String summary;
    private final String taskId;
    private String taskSubId;
    private int tipType;
    private int uploadStatus;
    private long usageCachedAudio;
    private long usageCachedText;
    private long usageInputAudio;
    private long usageInputText;
    private long usageOutputAudio;
    private long usageOutputText;

    public CallRecordDbBean(String p1, String p2, String p3, String p4, String p5, String p6, String p7, long p8)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        p7.getClass();
        this.callId = p1;
        this.taskId = p2;
        this.phone = p3;
        this.customerId = p4;
        this.customerName = p5;
        this.company = p6;
        this.content = p7;
        this.createTime = p8;
        this.intention = "";
        this.summary = "";
        this.nextContactTime = "";
        this.phoneCallId = "";
        this.remark = "";
        this.path = "";
        this.actionId = "";
        this.normalTag = "";
        this.taskSubId = "";
        return;
    }

    public static synthetic com.yunke.module_db.bean.CallRecordDbBean copy$default(com.yunke.module_db.bean.CallRecordDbBean p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, long p8, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.callId;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.taskId;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.phone;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.customerId;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.customerName;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.company;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.content;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.callId;
    }

    public final String component2()
    {
        return this.taskId;
    }

    public final String component3()
    {
        return this.phone;
    }

    public final String component4()
    {
        return this.customerId;
    }

    public final String component5()
    {
        return this.customerName;
    }

    public final String component6()
    {
        return this.company;
    }

    public final String component7()
    {
        return this.content;
    }

    public final long component8()
    {
        return this.createTime;
    }

    public final com.yunke.module_db.bean.CallRecordDbBean copy(String p1, String p2, String p3, String p4, String p5, String p6, String p7, long p8)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        p7.getClass();
        return new com.yunke.module_db.bean.CallRecordDbBean(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.module_db.bean.CallRecordDbBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callId, ((com.yunke.module_db.bean.CallRecordDbBean) p6).callId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.module_db.bean.CallRecordDbBean) p6).taskId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_db.bean.CallRecordDbBean) p6).phone)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerId, ((com.yunke.module_db.bean.CallRecordDbBean) p6).customerId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_db.bean.CallRecordDbBean) p6).customerName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_db.bean.CallRecordDbBean) p6).company)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.module_db.bean.CallRecordDbBean) p6).content)) {
                                            if (this.createTime == ((com.yunke.module_db.bean.CallRecordDbBean) p6).createTime) {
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
            return 1;
        }
    }

    public final String getActionId()
    {
        return this.actionId;
    }

    public final String getCallId()
    {
        return this.callId;
    }

    public final long getCallSeconds()
    {
        return this.callSeconds;
    }

    public final long getCallStartTime()
    {
        return this.callStartTime;
    }

    public final int getCallType()
    {
        return this.callType;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getCustomerId()
    {
        return this.customerId;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final int getHangUpType()
    {
        return this.hangUpType;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getIntention()
    {
        return this.intention;
    }

    public final String getNextContactTime()
    {
        return this.nextContactTime;
    }

    public final String getNormalTag()
    {
        return this.normalTag;
    }

    public final int getOrdinaryTelephone()
    {
        return this.ordinaryTelephone;
    }

    public final String getPath()
    {
        return this.path;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getPhoneCallId()
    {
        return this.phoneCallId;
    }

    public final int getProgress()
    {
        return this.progress;
    }

    public final int getReceivedStatus()
    {
        return this.receivedStatus;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final int getSubmitStatus()
    {
        return this.submitStatus;
    }

    public final String getSummary()
    {
        return this.summary;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final String getTaskSubId()
    {
        return this.taskSubId;
    }

    public final int getTipType()
    {
        return this.tipType;
    }

    public final int getUploadStatus()
    {
        return this.uploadStatus;
    }

    public final long getUsageCachedAudio()
    {
        return this.usageCachedAudio;
    }

    public final long getUsageCachedText()
    {
        return this.usageCachedText;
    }

    public final long getUsageInputAudio()
    {
        return this.usageInputAudio;
    }

    public final long getUsageInputText()
    {
        return this.usageInputText;
    }

    public final long getUsageOutputAudio()
    {
        return this.usageOutputAudio;
    }

    public final long getUsageOutputText()
    {
        return this.usageOutputText;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.createTime) + ax3.b(ax3.b(ax3.b(ax3.b(ax3.b(ax3.b((this.callId.hashCode() * 31), 31, this.taskId), 31, this.phone), 31, this.customerId), 31, this.customerName), 31, this.company), 31, this.content));
    }

    public final void setActionId(String p1)
    {
        p1.getClass();
        this.actionId = p1;
        return;
    }

    public final void setCallSeconds(long p1)
    {
        this.callSeconds = p1;
        return;
    }

    public final void setCallStartTime(long p1)
    {
        this.callStartTime = p1;
        return;
    }

    public final void setCallType(int p1)
    {
        this.callType = p1;
        return;
    }

    public final void setHangUpType(int p1)
    {
        this.hangUpType = p1;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setIntention(String p1)
    {
        p1.getClass();
        this.intention = p1;
        return;
    }

    public final void setNextContactTime(String p1)
    {
        p1.getClass();
        this.nextContactTime = p1;
        return;
    }

    public final void setNormalTag(String p1)
    {
        p1.getClass();
        this.normalTag = p1;
        return;
    }

    public final void setOrdinaryTelephone(int p1)
    {
        this.ordinaryTelephone = p1;
        return;
    }

    public final void setPath(String p1)
    {
        p1.getClass();
        this.path = p1;
        return;
    }

    public final void setPhoneCallId(String p1)
    {
        p1.getClass();
        this.phoneCallId = p1;
        return;
    }

    public final void setProgress(int p1)
    {
        this.progress = p1;
        return;
    }

    public final void setReceivedStatus(int p1)
    {
        this.receivedStatus = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public final void setSubmitStatus(int p1)
    {
        this.submitStatus = p1;
        return;
    }

    public final void setSummary(String p1)
    {
        p1.getClass();
        this.summary = p1;
        return;
    }

    public final void setTaskSubId(String p1)
    {
        p1.getClass();
        this.taskSubId = p1;
        return;
    }

    public final void setTipType(int p1)
    {
        this.tipType = p1;
        return;
    }

    public final void setUploadStatus(int p1)
    {
        this.uploadStatus = p1;
        return;
    }

    public final void setUsageCachedAudio(long p1)
    {
        this.usageCachedAudio = p1;
        return;
    }

    public final void setUsageCachedText(long p1)
    {
        this.usageCachedText = p1;
        return;
    }

    public final void setUsageInputAudio(long p1)
    {
        this.usageInputAudio = p1;
        return;
    }

    public final void setUsageInputText(long p1)
    {
        this.usageInputText = p1;
        return;
    }

    public final void setUsageOutputAudio(long p1)
    {
        this.usageOutputAudio = p1;
        return;
    }

    public final void setUsageOutputText(long p1)
    {
        this.usageOutputText = p1;
        return;
    }

    public String toString()
    {
        String v2 = this.phone;
        String v3 = this.customerId;
        String v4 = this.customerName;
        String v5 = this.company;
        String v6 = this.content;
        long v7 = this.createTime;
        String v11_1 = qq0.m("CallRecordDbBean(callId=", this.callId, ", taskId=", this.taskId, ", phone=");
        qq0.x(v11_1, v2, ", customerId=", v3, ", customerName=");
        qq0.x(v11_1, v4, ", company=", v5, ", content=");
        v11_1.append(v6);
        v11_1.append(", createTime=");
        v11_1.append(v7);
        v11_1.append(")");
        return v11_1.toString();
    }
}
