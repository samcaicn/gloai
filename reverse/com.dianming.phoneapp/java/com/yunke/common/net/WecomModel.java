package com.yunke.common.net;
public final class WecomModel implements java.io.Serializable {
    private String companyName;
    private String nickname;
    private int status;

    public WecomModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public WecomModel(String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "companyName");
        this.nickname = p2;
        this.companyName = p3;
        this.status = p4;
        return;
    }

    public synthetic WecomModel(String p2, String p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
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

    public static synthetic com.yunke.common.net.WecomModel copy$default(com.yunke.common.net.WecomModel p0, String p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.nickname;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.companyName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.status;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.nickname;
    }

    public final String component2()
    {
        return this.companyName;
    }

    public final int component3()
    {
        return this.status;
    }

    public final com.yunke.common.net.WecomModel copy(String p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "companyName");
        return new com.yunke.common.net.WecomModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.WecomModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.common.net.WecomModel) p5).nickname)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyName, ((com.yunke.common.net.WecomModel) p5).companyName)) {
                        if (this.status == ((com.yunke.common.net.WecomModel) p5).status) {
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

    public final String getCompanyName()
    {
        return this.companyName;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        return ((((this.nickname.hashCode() * 31) + this.companyName.hashCode()) * 31) + Integer.hashCode(this.status));
    }

    public final void setCompanyName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.companyName = p2;
        return;
    }

    public final void setNickname(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nickname = p2;
        return;
    }

    public final void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("WecomModel(nickname=");
        v0_1.append(this.nickname);
        v0_1.append(", companyName=");
        v0_1.append(this.companyName);
        v0_1.append(", status=");
        v0_1.append(this.status);
        v0_1.append(41);
        return v0_1.toString();
    }
}
