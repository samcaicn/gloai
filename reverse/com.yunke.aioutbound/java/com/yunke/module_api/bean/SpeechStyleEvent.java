package com.yunke.module_api.bean;
public final class SpeechStyleEvent implements java.io.Serializable {
    private final int callType;
    private final String style;

    public SpeechStyleEvent(String p1, int p2)
    {
        p1.getClass();
        this.style = p1;
        this.callType = p2;
        return;
    }

    public synthetic SpeechStyleEvent(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = com.yunke.module_api.bean.CallTypeEnum.COMMON.getType();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SpeechStyleEvent copy$default(com.yunke.module_api.bean.SpeechStyleEvent p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.style;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.callType;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.style;
    }

    public final int component2()
    {
        return this.callType;
    }

    public final com.yunke.module_api.bean.SpeechStyleEvent copy(String p1, int p2)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.SpeechStyleEvent;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SpeechStyleEvent)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.style, ((com.yunke.module_api.bean.SpeechStyleEvent) p5).style)) {
                    if (this.callType == ((com.yunke.module_api.bean.SpeechStyleEvent) p5).callType) {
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

    public final int getCallType()
    {
        return this.callType;
    }

    public final String getStyle()
    {
        return this.style;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.callType) + (this.style.hashCode() * 31));
    }

    public String toString()
    {
        String v0_0 = this.style;
        String v3_1 = this.callType;
        StringBuilder v1_1 = new StringBuilder("SpeechStyleEvent(style=");
        v1_1.append(v0_0);
        v1_1.append(", callType=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
