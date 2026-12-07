package com.yunke.module_api.bean;
public final class CallingJsonBean implements java.io.Serializable {
    private String callActionId;
    private String callRecord;
    private String endCallRemark;
    private boolean isHangUp;
    private String logId;
    private final String phone;
    private String prompt;
    private String recordUrl;
    private int scriptType;
    private String timbreId;

    public CallingJsonBean(String p2)
    {
        p2.getClass();
        this.phone = p2;
        this.callActionId = "";
        this.logId = "";
        this.timbreId = "";
        this.prompt = "";
        this.recordUrl = "";
        this.callRecord = "";
        this.scriptType = -1;
        this.endCallRemark = "";
        return;
    }

    public static synthetic com.yunke.module_api.bean.CallingJsonBean copy$default(com.yunke.module_api.bean.CallingJsonBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.phone;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.phone;
    }

    public final com.yunke.module_api.bean.CallingJsonBean copy(String p1)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.CallingJsonBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.CallingJsonBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.module_api.bean.CallingJsonBean) p4).phone)) {
                    return 1;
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

    public final String getCallActionId()
    {
        return this.callActionId;
    }

    public final String getCallRecord()
    {
        return this.callRecord;
    }

    public final String getEndCallRemark()
    {
        return this.endCallRemark;
    }

    public final String getLogId()
    {
        return this.logId;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getPrompt()
    {
        return this.prompt;
    }

    public final String getRecordUrl()
    {
        return this.recordUrl;
    }

    public final int getScriptType()
    {
        return this.scriptType;
    }

    public final String getTimbreId()
    {
        return this.timbreId;
    }

    public int hashCode()
    {
        return this.phone.hashCode();
    }

    public final boolean isHangUp()
    {
        return this.isHangUp;
    }

    public final void setCallActionId(String p1)
    {
        p1.getClass();
        this.callActionId = p1;
        return;
    }

    public final void setCallRecord(String p1)
    {
        p1.getClass();
        this.callRecord = p1;
        return;
    }

    public final void setEndCallRemark(String p1)
    {
        p1.getClass();
        this.endCallRemark = p1;
        return;
    }

    public final void setHangUp(boolean p1)
    {
        this.isHangUp = p1;
        return;
    }

    public final void setLogId(String p1)
    {
        p1.getClass();
        this.logId = p1;
        return;
    }

    public final void setPrompt(String p1)
    {
        p1.getClass();
        this.prompt = p1;
        return;
    }

    public final void setRecordUrl(String p1)
    {
        p1.getClass();
        this.recordUrl = p1;
        return;
    }

    public final void setScriptType(int p1)
    {
        this.scriptType = p1;
        return;
    }

    public final void setTimbreId(String p1)
    {
        p1.getClass();
        this.timbreId = p1;
        return;
    }

    public String toString()
    {
        return ee.i("CallingJsonBean(phone=", this.phone, ")");
    }
}
