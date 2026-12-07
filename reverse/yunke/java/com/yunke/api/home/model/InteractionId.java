package com.yunke.api.home.model;
public final class InteractionId implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String interactionId;

    static InteractionId()
    {
        com.yunke.api.home.model.InteractionId.CREATOR = new com.yunke.api.home.model.InteractionId$Creator();
        return;
    }

    public InteractionId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "interactionId");
        this.interactionId = p2;
        return;
    }

    public static synthetic com.yunke.api.home.model.InteractionId copy$default(com.yunke.api.home.model.InteractionId p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.interactionId;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.interactionId;
    }

    public final com.yunke.api.home.model.InteractionId copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "interactionId");
        com.yunke.api.home.model.InteractionId v0_1 = new com.yunke.api.home.model.InteractionId;
        v0_1(p1);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.api.home.model.InteractionId)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactionId, ((com.yunke.api.home.model.InteractionId) p4).interactionId)) {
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

    public final String getInteractionId()
    {
        return this.interactionId;
    }

    public int hashCode()
    {
        return this.interactionId.hashCode();
    }

    public String toString()
    {
        String v2_1 = this.interactionId;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("InteractionId(interactionId=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.interactionId);
        return;
    }
}
