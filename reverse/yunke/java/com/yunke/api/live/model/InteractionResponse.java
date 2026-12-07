package com.yunke.api.live.model;
public final class InteractionResponse {
    private final java.util.List room_interaction;
    private final java.util.List rules;

    public InteractionResponse(java.util.List p1, java.util.List p2)
    {
        this.room_interaction = p1;
        this.rules = p2;
        return;
    }

    public static synthetic com.yunke.api.live.model.InteractionResponse copy$default(com.yunke.api.live.model.InteractionResponse p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.room_interaction;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.rules;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.room_interaction;
    }

    public final java.util.List component2()
    {
        return this.rules;
    }

    public final com.yunke.api.live.model.InteractionResponse copy(java.util.List p1, java.util.List p2)
    {
        this = new com.yunke.api.live.model.InteractionResponse;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.InteractionResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.room_interaction, ((com.yunke.api.live.model.InteractionResponse) p5).room_interaction)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.rules, ((com.yunke.api.live.model.InteractionResponse) p5).rules)) {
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

    public final java.util.List getRoom_interaction()
    {
        return this.room_interaction;
    }

    public final java.util.List getRules()
    {
        return this.rules;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.room_interaction;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        java.util.List v2_1 = this.rules;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        String v0_0 = this.room_interaction;
        String v3_1 = this.rules;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("InteractionResponse(room_interaction=");
        v1_1.append(v0_0);
        v1_1.append(", rules=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
