package com.yunke.home.model.response;
public final class DigitalEmployeeChatData {
    private final String responseId;
    private final String text;

    public DigitalEmployeeChatData(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.text = p2;
        this.responseId = p3;
        return;
    }

    public static synthetic com.yunke.home.model.response.DigitalEmployeeChatData copy$default(com.yunke.home.model.response.DigitalEmployeeChatData p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.text;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.responseId;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.text;
    }

    public final String component2()
    {
        return this.responseId;
    }

    public final com.yunke.home.model.response.DigitalEmployeeChatData copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        com.yunke.home.model.response.DigitalEmployeeChatData v0_1 = new com.yunke.home.model.response.DigitalEmployeeChatData;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.DigitalEmployeeChatData)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.home.model.response.DigitalEmployeeChatData) p5).text)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.responseId, ((com.yunke.home.model.response.DigitalEmployeeChatData) p5).responseId)) {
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

    public final String getResponseId()
    {
        return this.responseId;
    }

    public final String getText()
    {
        return this.text;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (this.text.hashCode() * 31);
        int v1_1 = this.responseId;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.text;
        String v3_1 = this.responseId;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("DigitalEmployeeChatData(text=");
        v1_1.append(v0_0);
        v1_1.append(", responseId=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
