package com.yunke.common.net.request.phrasery;
public final class UseRecordBody implements com.yunke.common.net.request.Body {
    private String phraseryId;
    private int useType;

    public UseRecordBody()
    {
        this(0, 0, 3, 0);
        return;
    }

    public UseRecordBody(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "phraseryId");
        this.phraseryId = p2;
        this.useType = p3;
        return;
    }

    public synthetic UseRecordBody(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.UseRecordBody copy$default(com.yunke.common.net.request.phrasery.UseRecordBody p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.phraseryId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.useType;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.phraseryId;
    }

    public final int component2()
    {
        return this.useType;
    }

    public final com.yunke.common.net.request.phrasery.UseRecordBody copy(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "phraseryId");
        return new com.yunke.common.net.request.phrasery.UseRecordBody(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.UseRecordBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseryId, ((com.yunke.common.net.request.phrasery.UseRecordBody) p5).phraseryId)) {
                    if (this.useType == ((com.yunke.common.net.request.phrasery.UseRecordBody) p5).useType) {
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

    public final String getPhraseryId()
    {
        return this.phraseryId;
    }

    public final int getUseType()
    {
        return this.useType;
    }

    public int hashCode()
    {
        return ((this.phraseryId.hashCode() * 31) + Integer.hashCode(this.useType));
    }

    public final void setPhraseryId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.phraseryId = p2;
        return;
    }

    public final void setUseType(int p1)
    {
        this.useType = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("UseRecordBody(phraseryId=");
        v0_1.append(this.phraseryId);
        v0_1.append(", useType=");
        v0_1.append(this.useType);
        v0_1.append(41);
        return v0_1.toString();
    }
}
