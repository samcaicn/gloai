package com.yunke.common.net.entity;
public final class PlatformsMessageMqttAllEntity {
    private int globalSwitch;
    private java.util.List platforms;

    public PlatformsMessageMqttAllEntity()
    {
        this(0, 0, 3, 0);
        return;
    }

    public PlatformsMessageMqttAllEntity(int p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "platforms");
        this.globalSwitch = p2;
        this.platforms = p3;
        return;
    }

    public synthetic PlatformsMessageMqttAllEntity(int p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = kotlin.collections.CollectionsKt.emptyList();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.PlatformsMessageMqttAllEntity copy$default(com.yunke.common.net.entity.PlatformsMessageMqttAllEntity p0, int p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.globalSwitch;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.platforms;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.globalSwitch;
    }

    public final java.util.List component2()
    {
        return this.platforms;
    }

    public final com.yunke.common.net.entity.PlatformsMessageMqttAllEntity copy(int p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "platforms");
        return new com.yunke.common.net.entity.PlatformsMessageMqttAllEntity(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.PlatformsMessageMqttAllEntity)) {
                if (this.globalSwitch == ((com.yunke.common.net.entity.PlatformsMessageMqttAllEntity) p5).globalSwitch) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.platforms, ((com.yunke.common.net.entity.PlatformsMessageMqttAllEntity) p5).platforms)) {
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

    public final int getGlobalSwitch()
    {
        return this.globalSwitch;
    }

    public final java.util.List getPlatforms()
    {
        return this.platforms;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.globalSwitch) * 31) + this.platforms.hashCode());
    }

    public final void setGlobalSwitch(int p1)
    {
        this.globalSwitch = p1;
        return;
    }

    public final void setPlatforms(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platforms = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("PlatformsMessageMqttAllEntity(globalSwitch=");
        v0_1.append(this.globalSwitch);
        v0_1.append(", platforms=");
        v0_1.append(this.platforms);
        v0_1.append(41);
        return v0_1.toString();
    }
}
