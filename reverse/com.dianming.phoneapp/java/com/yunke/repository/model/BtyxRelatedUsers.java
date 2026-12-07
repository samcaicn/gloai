package com.yunke.repository.model;
public final class BtyxRelatedUsers {
    private String wxAlias;
    private String wxAvatarUrl;
    private String wxId;
    private String wxNickName;

    public BtyxRelatedUsers()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public BtyxRelatedUsers(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wxNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "wxAvatarUrl");
        this.wxId = p2;
        this.wxAlias = p3;
        this.wxNickName = p4;
        this.wxAvatarUrl = p5;
        return;
    }

    public synthetic BtyxRelatedUsers(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = "";
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.BtyxRelatedUsers copy$default(com.yunke.repository.model.BtyxRelatedUsers p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.wxId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.wxAlias;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.wxNickName;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.wxAvatarUrl;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.wxId;
    }

    public final String component2()
    {
        return this.wxAlias;
    }

    public final String component3()
    {
        return this.wxNickName;
    }

    public final String component4()
    {
        return this.wxAvatarUrl;
    }

    public final com.yunke.repository.model.BtyxRelatedUsers copy(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wxNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "wxAvatarUrl");
        return new com.yunke.repository.model.BtyxRelatedUsers(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.BtyxRelatedUsers)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxId, ((com.yunke.repository.model.BtyxRelatedUsers) p5).wxId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxAlias, ((com.yunke.repository.model.BtyxRelatedUsers) p5).wxAlias)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxNickName, ((com.yunke.repository.model.BtyxRelatedUsers) p5).wxNickName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxAvatarUrl, ((com.yunke.repository.model.BtyxRelatedUsers) p5).wxAvatarUrl)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getWxAlias()
    {
        return this.wxAlias;
    }

    public final String getWxAvatarUrl()
    {
        return this.wxAvatarUrl;
    }

    public final String getWxId()
    {
        return this.wxId;
    }

    public final String getWxNickName()
    {
        return this.wxNickName;
    }

    public int hashCode()
    {
        return ((((((this.wxId.hashCode() * 31) + this.wxAlias.hashCode()) * 31) + this.wxNickName.hashCode()) * 31) + this.wxAvatarUrl.hashCode());
    }

    public final void setWxAlias(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxAlias = p2;
        return;
    }

    public final void setWxAvatarUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxAvatarUrl = p2;
        return;
    }

    public final void setWxId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxId = p2;
        return;
    }

    public final void setWxNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxNickName = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.wxId;
        String v1 = this.wxAlias;
        String v2 = this.wxNickName;
        String v3 = this.wxAvatarUrl;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("BtyxRelatedUsers(wxId=");
        v4_1.append(v0_0);
        v4_1.append(", wxAlias=");
        v4_1.append(v1);
        v4_1.append(", wxNickName=");
        v4_1.append(v2);
        v4_1.append(", wxAvatarUrl=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
