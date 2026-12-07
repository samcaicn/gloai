package com.yunke.repository.model;
public final class MqttBtyxEntity {
    private String PushType;
    private java.util.List queueIds;

    public MqttBtyxEntity(java.util.List p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "queueIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "PushType");
        this.queueIds = p2;
        this.PushType = p3;
        return;
    }

    public synthetic MqttBtyxEntity(java.util.List p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.model.MqttBtyxEntity copy$default(com.yunke.repository.model.MqttBtyxEntity p0, java.util.List p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.queueIds;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.PushType;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.queueIds;
    }

    public final String component2()
    {
        return this.PushType;
    }

    public final com.yunke.repository.model.MqttBtyxEntity copy(java.util.List p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "queueIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "PushType");
        return new com.yunke.repository.model.MqttBtyxEntity(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.MqttBtyxEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.queueIds, ((com.yunke.repository.model.MqttBtyxEntity) p5).queueIds)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.PushType, ((com.yunke.repository.model.MqttBtyxEntity) p5).PushType)) {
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

    public final String getPushType()
    {
        return this.PushType;
    }

    public final java.util.List getQueueIds()
    {
        return this.queueIds;
    }

    public int hashCode()
    {
        return ((this.queueIds.hashCode() * 31) + this.PushType.hashCode());
    }

    public final void setPushType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.PushType = p2;
        return;
    }

    public final void setQueueIds(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.queueIds = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.queueIds;
        String v1 = this.PushType;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("MqttBtyxEntity(queueIds=");
        v2_1.append(v0_0);
        v2_1.append(", PushType=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
