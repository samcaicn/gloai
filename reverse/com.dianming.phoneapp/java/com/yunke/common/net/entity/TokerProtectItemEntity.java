package com.yunke.common.net.entity;
public final class TokerProtectItemEntity implements x2.b {
    private String nickName;
    private int source;
    private String thirdUserId;

    public TokerProtectItemEntity()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public TokerProtectItemEntity(int p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "thirdUserId");
        this.source = p2;
        this.nickName = p3;
        this.thirdUserId = p4;
        return;
    }

    public synthetic TokerProtectItemEntity(int p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = "";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.common.net.entity.TokerProtectItemEntity copy$default(com.yunke.common.net.entity.TokerProtectItemEntity p0, int p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.source;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.nickName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.thirdUserId;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.source;
    }

    public final String component2()
    {
        return this.nickName;
    }

    public final String component3()
    {
        return this.thirdUserId;
    }

    public final com.yunke.common.net.entity.TokerProtectItemEntity copy(int p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "thirdUserId");
        return new com.yunke.common.net.entity.TokerProtectItemEntity(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.TokerProtectItemEntity)) {
                if (this.source == ((com.yunke.common.net.entity.TokerProtectItemEntity) p5).source) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.common.net.entity.TokerProtectItemEntity) p5).nickName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.TokerProtectItemEntity) p5).thirdUserId)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getNickName()
    {
        return this.nickName;
    }

    public final int getSource()
    {
        return this.source;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.source) * 31) + this.nickName.hashCode()) * 31) + this.thirdUserId.hashCode());
    }

    public final void setNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nickName = p2;
        return;
    }

    public final void setSource(int p1)
    {
        this.source = p1;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("TokerProtectItemEntity(source=");
        v0_1.append(this.source);
        v0_1.append(", nickName=");
        v0_1.append(this.nickName);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(41);
        return v0_1.toString();
    }
}
