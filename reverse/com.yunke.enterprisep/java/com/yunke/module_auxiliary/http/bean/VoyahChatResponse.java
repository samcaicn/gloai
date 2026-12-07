package com.yunke.module_auxiliary.http.bean;
public final class VoyahChatResponse implements java.io.Serializable {
    private final java.util.List choices;

    public VoyahChatResponse()
    {
        this(0, 1, 0);
        return;
    }

    public VoyahChatResponse(java.util.List p1)
    {
        this.choices = p1;
        return;
    }

    public synthetic VoyahChatResponse(java.util.List p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.VoyahChatResponse copy$default(com.yunke.module_auxiliary.http.bean.VoyahChatResponse p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.choices;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.choices;
    }

    public final com.yunke.module_auxiliary.http.bean.VoyahChatResponse copy(java.util.List p2)
    {
        return new com.yunke.module_auxiliary.http.bean.VoyahChatResponse(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_auxiliary.http.bean.VoyahChatResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.choices, ((com.yunke.module_auxiliary.http.bean.VoyahChatResponse) p4).choices)) {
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

    public final java.util.List getChoices()
    {
        return this.choices;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.choices;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public String toString()
    {
        String v0_0 = this.choices;
        StringBuilder v1_1 = new StringBuilder("VoyahChatResponse(choices=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
