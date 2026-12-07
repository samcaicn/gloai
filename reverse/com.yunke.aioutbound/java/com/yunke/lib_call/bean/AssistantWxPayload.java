package com.yunke.lib_call.bean;
public final class AssistantWxPayload implements java.io.Serializable {
    private final String normalTagJson;
    private final String reportId;

    public AssistantWxPayload(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.reportId = p1;
        this.normalTagJson = p2;
        return;
    }

    public static synthetic com.yunke.lib_call.bean.AssistantWxPayload copy$default(com.yunke.lib_call.bean.AssistantWxPayload p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.reportId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.normalTagJson;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.reportId;
    }

    public final String component2()
    {
        return this.normalTagJson;
    }

    public final com.yunke.lib_call.bean.AssistantWxPayload copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.lib_call.bean.AssistantWxPayload;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.bean.AssistantWxPayload)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reportId, ((com.yunke.lib_call.bean.AssistantWxPayload) p5).reportId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.normalTagJson, ((com.yunke.lib_call.bean.AssistantWxPayload) p5).normalTagJson)) {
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
            return 1;
        }
    }

    public final String getNormalTagJson()
    {
        return this.normalTagJson;
    }

    public final String getReportId()
    {
        return this.reportId;
    }

    public int hashCode()
    {
        return (this.normalTagJson.hashCode() + (this.reportId.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("AssistantWxPayload(reportId=", this.reportId, ", normalTagJson=", this.normalTagJson, ")");
    }
}
