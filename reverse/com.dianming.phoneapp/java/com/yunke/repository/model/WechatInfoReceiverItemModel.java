package com.yunke.repository.model;
public final class WechatInfoReceiverItemModel {
    private String wxAlias;
    private String wxNickname;
    private String wxid;

    public WechatInfoReceiverItemModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public WechatInfoReceiverItemModel(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wxNickname");
        this.wxid = p2;
        this.wxAlias = p3;
        this.wxNickname = p4;
        return;
    }

    public synthetic WechatInfoReceiverItemModel(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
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

    public static synthetic com.yunke.repository.model.WechatInfoReceiverItemModel copy$default(com.yunke.repository.model.WechatInfoReceiverItemModel p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.wxid;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.wxAlias;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.wxNickname;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.wxid;
    }

    public final String component2()
    {
        return this.wxAlias;
    }

    public final String component3()
    {
        return this.wxNickname;
    }

    public final com.yunke.repository.model.WechatInfoReceiverItemModel copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wxNickname");
        return new com.yunke.repository.model.WechatInfoReceiverItemModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatInfoReceiverItemModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxid, ((com.yunke.repository.model.WechatInfoReceiverItemModel) p5).wxid)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxAlias, ((com.yunke.repository.model.WechatInfoReceiverItemModel) p5).wxAlias)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wxNickname, ((com.yunke.repository.model.WechatInfoReceiverItemModel) p5).wxNickname)) {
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

    public final String getWxAlias()
    {
        return this.wxAlias;
    }

    public final String getWxNickname()
    {
        return this.wxNickname;
    }

    public final String getWxid()
    {
        return this.wxid;
    }

    public int hashCode()
    {
        return ((((this.wxid.hashCode() * 31) + this.wxAlias.hashCode()) * 31) + this.wxNickname.hashCode());
    }

    public final void setWxAlias(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxAlias = p2;
        return;
    }

    public final void setWxNickname(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxNickname = p2;
        return;
    }

    public final void setWxid(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.wxid = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.wxid;
        String v1 = this.wxAlias;
        String v2 = this.wxNickname;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("WechatInfoReceiverItemModel(wxid=");
        v3_1.append(v0_0);
        v3_1.append(", wxAlias=");
        v3_1.append(v1);
        v3_1.append(", wxNickname=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
