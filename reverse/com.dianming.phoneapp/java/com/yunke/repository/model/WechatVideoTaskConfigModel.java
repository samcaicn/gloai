package com.yunke.repository.model;
public final class WechatVideoTaskConfigModel {
    private String isToShare;
    private String toShareContent;

    public WechatVideoTaskConfigModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WechatVideoTaskConfigModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "isToShare");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "toShareContent");
        this.isToShare = p2;
        this.toShareContent = p3;
        return;
    }

    public synthetic WechatVideoTaskConfigModel(String p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "0";
        }
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatVideoTaskConfigModel copy$default(com.yunke.repository.model.WechatVideoTaskConfigModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.isToShare;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.toShareContent;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.isToShare;
    }

    public final String component2()
    {
        return this.toShareContent;
    }

    public final com.yunke.repository.model.WechatVideoTaskConfigModel copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "isToShare");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "toShareContent");
        return new com.yunke.repository.model.WechatVideoTaskConfigModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatVideoTaskConfigModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.isToShare, ((com.yunke.repository.model.WechatVideoTaskConfigModel) p5).isToShare)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.toShareContent, ((com.yunke.repository.model.WechatVideoTaskConfigModel) p5).toShareContent)) {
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

    public final String getToShareContent()
    {
        return this.toShareContent;
    }

    public int hashCode()
    {
        return ((this.isToShare.hashCode() * 31) + this.toShareContent.hashCode());
    }

    public final String isToShare()
    {
        return this.isToShare;
    }

    public final void setToShare(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.isToShare = p2;
        return;
    }

    public final void setToShareContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.toShareContent = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.isToShare;
        String v1 = this.toShareContent;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("WechatVideoTaskConfigModel(isToShare=");
        v2_1.append(v0_0);
        v2_1.append(", toShareContent=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
