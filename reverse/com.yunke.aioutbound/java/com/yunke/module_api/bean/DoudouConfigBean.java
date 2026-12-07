package com.yunke.module_api.bean;
public final class DoudouConfigBean implements java.io.Serializable {
    public static final com.yunke.module_api.bean.DoudouConfigBean$Companion Companion;
    private String aiSoundSensitivityMs;
    private String answeringHungUp;
    private String askWaitingTime;
    private String delayedInterruption;
    private String inboundGreeting;
    private String isEnableDelayedWaiting;
    private String isOpenCallHistoryMemory;
    private String isVolcWebSearchEnabled;
    private String isdoudouKnowledgeBaseEnabled;
    private String outboundGreeting;
    private String workModel;

    static DoudouConfigBean()
    {
        com.yunke.module_api.bean.DoudouConfigBean.Companion = new com.yunke.module_api.bean.DoudouConfigBean$Companion(0);
        return;
    }

    public DoudouConfigBean(String p1)
    {
        p1.getClass();
        this.workModel = p1;
        this.outboundGreeting = "";
        this.inboundGreeting = "";
        this.isdoudouKnowledgeBaseEnabled = "false";
        this.isVolcWebSearchEnabled = "false";
        this.isOpenCallHistoryMemory = "false";
        this.isEnableDelayedWaiting = "true";
        this.askWaitingTime = "3";
        this.answeringHungUp = "12";
        this.aiSoundSensitivityMs = "1000";
        this.delayedInterruption = "0";
        return;
    }

    public static synthetic com.yunke.module_api.bean.DoudouConfigBean copy$default(com.yunke.module_api.bean.DoudouConfigBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.workModel;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.workModel;
    }

    public final com.yunke.module_api.bean.DoudouConfigBean copy(String p1)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.DoudouConfigBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.DoudouConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.workModel, ((com.yunke.module_api.bean.DoudouConfigBean) p4).workModel)) {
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

    public final String getAiSoundSensitivityMs()
    {
        return this.aiSoundSensitivityMs;
    }

    public final String getAnsweringHungUp()
    {
        return this.answeringHungUp;
    }

    public final String getAskWaitingTime()
    {
        return this.askWaitingTime;
    }

    public final String getDelayedInterruption()
    {
        return this.delayedInterruption;
    }

    public final String getInboundGreeting()
    {
        return this.inboundGreeting;
    }

    public final String getIsdoudouKnowledgeBaseEnabled()
    {
        return this.isdoudouKnowledgeBaseEnabled;
    }

    public final String getOutboundGreeting()
    {
        return this.outboundGreeting;
    }

    public final String getWorkModel()
    {
        return this.workModel;
    }

    public int hashCode()
    {
        return this.workModel.hashCode();
    }

    public final String isEnableDelayedWaiting()
    {
        return this.isEnableDelayedWaiting;
    }

    public final String isOpenCallHistoryMemory()
    {
        return this.isOpenCallHistoryMemory;
    }

    public final String isVolcWebSearchEnabled()
    {
        return this.isVolcWebSearchEnabled;
    }

    public final void setAiSoundSensitivityMs(String p1)
    {
        p1.getClass();
        this.aiSoundSensitivityMs = p1;
        return;
    }

    public final void setAnsweringHungUp(String p1)
    {
        p1.getClass();
        this.answeringHungUp = p1;
        return;
    }

    public final void setAskWaitingTime(String p1)
    {
        p1.getClass();
        this.askWaitingTime = p1;
        return;
    }

    public final void setDelayedInterruption(String p1)
    {
        p1.getClass();
        this.delayedInterruption = p1;
        return;
    }

    public final void setEnableDelayedWaiting(String p1)
    {
        p1.getClass();
        this.isEnableDelayedWaiting = p1;
        return;
    }

    public final void setInboundGreeting(String p1)
    {
        p1.getClass();
        this.inboundGreeting = p1;
        return;
    }

    public final void setIsdoudouKnowledgeBaseEnabled(String p1)
    {
        p1.getClass();
        this.isdoudouKnowledgeBaseEnabled = p1;
        return;
    }

    public final void setOpenCallHistoryMemory(String p1)
    {
        p1.getClass();
        this.isOpenCallHistoryMemory = p1;
        return;
    }

    public final void setOutboundGreeting(String p1)
    {
        p1.getClass();
        this.outboundGreeting = p1;
        return;
    }

    public final void setVolcWebSearchEnabled(String p1)
    {
        p1.getClass();
        this.isVolcWebSearchEnabled = p1;
        return;
    }

    public final void setWorkModel(String p1)
    {
        p1.getClass();
        this.workModel = p1;
        return;
    }

    public String toString()
    {
        return ee.i("DoudouConfigBean(workModel=", this.workModel, ")");
    }
}
