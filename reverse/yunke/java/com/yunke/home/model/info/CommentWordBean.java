package com.yunke.home.model.info;
public final class CommentWordBean {
    private String name;

    public CommentWordBean()
    {
        this(0, 1, 0);
        return;
    }

    public CommentWordBean(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        this.name = p2;
        return;
    }

    public synthetic CommentWordBean(String p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.home.model.info.CommentWordBean copy$default(com.yunke.home.model.info.CommentWordBean p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.name;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.name;
    }

    public final com.yunke.home.model.info.CommentWordBean copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "name");
        com.yunke.home.model.info.CommentWordBean v0_1 = new com.yunke.home.model.info.CommentWordBean;
        v0_1(p1);
        return v0_1;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.model.info.CommentWordBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.info.CommentWordBean) p4).name)) {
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

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return this.name.hashCode();
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v2_1 = this.name;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("CommentWordBean(name=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
