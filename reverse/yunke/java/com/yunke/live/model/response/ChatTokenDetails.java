package com.yunke.live.model.response;
public final class ChatTokenDetails {
    private final Integer cached_tokens;

    public ChatTokenDetails()
    {
        this(0, 1, 0);
        return;
    }

    public ChatTokenDetails(Integer p1)
    {
        this.cached_tokens = p1;
        return;
    }

    public synthetic ChatTokenDetails(Integer p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.live.model.response.ChatTokenDetails copy$default(com.yunke.live.model.response.ChatTokenDetails p0, Integer p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.cached_tokens;
        }
        return p0.copy(p1);
    }

    public final Integer component1()
    {
        return this.cached_tokens;
    }

    public final com.yunke.live.model.response.ChatTokenDetails copy(Integer p1)
    {
        this = new com.yunke.live.model.response.ChatTokenDetails;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.live.model.response.ChatTokenDetails)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cached_tokens, ((com.yunke.live.model.response.ChatTokenDetails) p4).cached_tokens)) {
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

    public final Integer getCached_tokens()
    {
        return this.cached_tokens;
    }

    public int hashCode()
    {
        int v0_1 = this.cached_tokens;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.cached_tokens;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("ChatTokenDetails(cached_tokens=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
