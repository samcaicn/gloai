package com.yunke.helper.entity;
public final class PrivateSendMessageMqttDataEntity {
    public static final int $stable = 8;
    private com.yunke.helper.entity.PrivateSendMessageMqttEntity data;

    static PrivateSendMessageMqttDataEntity()
    {
        return;
    }

    public PrivateSendMessageMqttDataEntity()
    {
        this(0, 1, 0);
        return;
    }

    public PrivateSendMessageMqttDataEntity(com.yunke.helper.entity.PrivateSendMessageMqttEntity p1)
    {
        this.data = p1;
        return;
    }

    public synthetic PrivateSendMessageMqttDataEntity(com.yunke.helper.entity.PrivateSendMessageMqttEntity p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.helper.entity.PrivateSendMessageMqttDataEntity copy$default(com.yunke.helper.entity.PrivateSendMessageMqttDataEntity p0, com.yunke.helper.entity.PrivateSendMessageMqttEntity p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.data;
        }
        return p0.copy(p1);
    }

    public final com.yunke.helper.entity.PrivateSendMessageMqttEntity component1()
    {
        return this.data;
    }

    public final com.yunke.helper.entity.PrivateSendMessageMqttDataEntity copy(com.yunke.helper.entity.PrivateSendMessageMqttEntity p2)
    {
        return new com.yunke.helper.entity.PrivateSendMessageMqttDataEntity(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.entity.PrivateSendMessageMqttDataEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, ((com.yunke.helper.entity.PrivateSendMessageMqttDataEntity) p4).data)) {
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

    public final com.yunke.helper.entity.PrivateSendMessageMqttEntity getData()
    {
        return this.data;
    }

    public int hashCode()
    {
        int v0_0 = this.data;
        if (v0_0 != 0) {
            return v0_0.hashCode();
        } else {
            return 0;
        }
    }

    public final void setData(com.yunke.helper.entity.PrivateSendMessageMqttEntity p1)
    {
        this.data = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.data;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("PrivateSendMessageMqttDataEntity(data=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
