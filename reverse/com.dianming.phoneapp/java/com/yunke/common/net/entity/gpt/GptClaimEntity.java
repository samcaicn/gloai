package com.yunke.common.net.entity.gpt;
public final class GptClaimEntity implements x2.b {
    private boolean isClaim;

    public GptClaimEntity()
    {
        this(0, 1, 0);
        return;
    }

    public GptClaimEntity(boolean p1)
    {
        this.isClaim = p1;
        return;
    }

    public synthetic GptClaimEntity(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.gpt.GptClaimEntity copy$default(com.yunke.common.net.entity.gpt.GptClaimEntity p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.isClaim;
        }
        return p0.copy(p1);
    }

    public final boolean component1()
    {
        return this.isClaim;
    }

    public final com.yunke.common.net.entity.gpt.GptClaimEntity copy(boolean p2)
    {
        return new com.yunke.common.net.entity.gpt.GptClaimEntity(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.common.net.entity.gpt.GptClaimEntity)) {
                if (this.isClaim == ((com.yunke.common.net.entity.gpt.GptClaimEntity) p4).isClaim) {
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

    public int hashCode()
    {
        int v0 = this.isClaim;
        if (v0 != 0) {
            v0 = 1;
        }
        return v0;
    }

    public final boolean isClaim()
    {
        return this.isClaim;
    }

    public final void setClaim(boolean p1)
    {
        this.isClaim = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GptClaimEntity(isClaim=");
        v0_1.append(this.isClaim);
        v0_1.append(41);
        return v0_1.toString();
    }
}
