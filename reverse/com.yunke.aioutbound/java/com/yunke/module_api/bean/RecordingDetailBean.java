package com.yunke.module_api.bean;
public final class RecordingDetailBean implements java.io.Serializable {
    private final String callId;
    private final String recordingContent;
    private final String recordingDuration;
    private final String recordingUrl;

    public RecordingDetailBean(String p1, String p2, String p3, String p4)
    {
        ax3.A(p1, p2, p3, p4);
        this.callId = p1;
        this.recordingUrl = p2;
        this.recordingDuration = p3;
        this.recordingContent = p4;
        return;
    }

    public static synthetic com.yunke.module_api.bean.RecordingDetailBean copy$default(com.yunke.module_api.bean.RecordingDetailBean p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.callId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.recordingUrl;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.recordingDuration;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.recordingContent;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.callId;
    }

    public final String component2()
    {
        return this.recordingUrl;
    }

    public final String component3()
    {
        return this.recordingDuration;
    }

    public final String component4()
    {
        return this.recordingContent;
    }

    public final com.yunke.module_api.bean.RecordingDetailBean copy(String p1, String p2, String p3, String p4)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        this = new com.yunke.module_api.bean.RecordingDetailBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.RecordingDetailBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callId, ((com.yunke.module_api.bean.RecordingDetailBean) p5).callId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordingUrl, ((com.yunke.module_api.bean.RecordingDetailBean) p5).recordingUrl)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordingDuration, ((com.yunke.module_api.bean.RecordingDetailBean) p5).recordingDuration)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordingContent, ((com.yunke.module_api.bean.RecordingDetailBean) p5).recordingContent)) {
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
            return 1;
        }
    }

    public final String getCallId()
    {
        return this.callId;
    }

    public final String getRecordingContent()
    {
        return this.recordingContent;
    }

    public final String getRecordingDuration()
    {
        return this.recordingDuration;
    }

    public final String getRecordingUrl()
    {
        return this.recordingUrl;
    }

    public int hashCode()
    {
        return (this.recordingContent.hashCode() + ax3.b(ax3.b((this.callId.hashCode() * 31), 31, this.recordingUrl), 31, this.recordingDuration));
    }

    public String toString()
    {
        return s12.l(qq0.m("RecordingDetailBean(callId=", this.callId, ", recordingUrl=", this.recordingUrl, ", recordingDuration="), this.recordingDuration, ", recordingContent=", this.recordingContent, ")");
    }
}
