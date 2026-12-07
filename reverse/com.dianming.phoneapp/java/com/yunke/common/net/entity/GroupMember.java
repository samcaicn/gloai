package com.yunke.common.net.entity;
public final class GroupMember {
    private int action;
    private String nickname;
    private int type;

    public GroupMember()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public GroupMember(int p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nickname");
        this.type = p2;
        this.nickname = p3;
        this.action = p4;
        return;
    }

    public synthetic GroupMember(int p2, String p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 1;
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = 1;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.common.net.entity.GroupMember copy$default(com.yunke.common.net.entity.GroupMember p0, int p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.nickname;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.action;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.nickname;
    }

    public final int component3()
    {
        return this.action;
    }

    public final com.yunke.common.net.entity.GroupMember copy(int p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nickname");
        return new com.yunke.common.net.entity.GroupMember(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.GroupMember)) {
                if (this.type == ((com.yunke.common.net.entity.GroupMember) p5).type) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.common.net.entity.GroupMember) p5).nickname)) {
                        if (this.action == ((com.yunke.common.net.entity.GroupMember) p5).action) {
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

    public final int getAction()
    {
        return this.action;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.type) * 31) + this.nickname.hashCode()) * 31) + Integer.hashCode(this.action));
    }

    public final void setAction(int p1)
    {
        this.action = p1;
        return;
    }

    public final void setNickname(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nickname = p2;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GroupMember(type=");
        v0_1.append(this.type);
        v0_1.append(", nickname=");
        v0_1.append(this.nickname);
        v0_1.append(", action=");
        v0_1.append(this.action);
        v0_1.append(41);
        return v0_1.toString();
    }
}
