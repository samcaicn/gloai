package com.yunke.common.module;
public final class AppConfigItem {
    private String groupId;
    private String iconUrl;
    private String id;
    private boolean isExpanded;
    private boolean isShow;
    private String name;
    private java.util.List widgets;

    public AppConfigItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public AppConfigItem(String p2, String p3, boolean p4, java.util.List p5, String p6, String p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "iconUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "widgets");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        this.iconUrl = p2;
        this.name = p3;
        this.isShow = p4;
        this.widgets = p5;
        this.groupId = p6;
        this.id = p7;
        this.isExpanded = p8;
        return;
    }

    public synthetic AppConfigItem(String p3, String p4, boolean p5, java.util.List p6, String p7, String p8, boolean p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = "";
        }
        if ((p10 & 2) != 0) {
            p4 = "";
        }
        if ((p10 & 4) != 0) {
            p5 = 1;
        }
        if ((p10 & 8) != 0) {
            p6 = new java.util.ArrayList();
        }
        if ((p10 & 16) != 0) {
            p7 = "";
        }
        if ((p10 & 32) != 0) {
            p8 = "";
        }
        boolean v10_2;
        if ((p10 & 64) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = 1;
        }
        this(p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public static synthetic com.yunke.common.module.AppConfigItem copy$default(com.yunke.common.module.AppConfigItem p0, String p1, String p2, boolean p3, java.util.List p4, String p5, String p6, boolean p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.iconUrl;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.isShow;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.widgets;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.groupId;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.id;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.isExpanded;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.iconUrl;
    }

    public final String component2()
    {
        return this.name;
    }

    public final boolean component3()
    {
        return this.isShow;
    }

    public final java.util.List component4()
    {
        return this.widgets;
    }

    public final String component5()
    {
        return this.groupId;
    }

    public final String component6()
    {
        return this.id;
    }

    public final boolean component7()
    {
        return this.isExpanded;
    }

    public final com.yunke.common.module.AppConfigItem copy(String p10, String p11, boolean p12, java.util.List p13, String p14, String p15, boolean p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "iconUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "widgets");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "id");
        return new com.yunke.common.module.AppConfigItem(p10, p11, p12, p13, p14, p15, p16);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.module.AppConfigItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.iconUrl, ((com.yunke.common.module.AppConfigItem) p5).iconUrl)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.module.AppConfigItem) p5).name)) {
                        if (this.isShow == ((com.yunke.common.module.AppConfigItem) p5).isShow) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.widgets, ((com.yunke.common.module.AppConfigItem) p5).widgets)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.common.module.AppConfigItem) p5).groupId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.module.AppConfigItem) p5).id)) {
                                        if (this.isExpanded == ((com.yunke.common.module.AppConfigItem) p5).isExpanded) {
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

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final String getIconUrl()
    {
        return this.iconUrl;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final java.util.List getWidgets()
    {
        return this.widgets;
    }

    public int hashCode()
    {
        int v0_12 = ((this.iconUrl.hashCode() * 31) + this.name.hashCode());
        boolean v1_0 = this.isShow;
        boolean v2 = 1;
        if (v1_0) {
            v1_0 = 1;
        }
        int v0_8 = ((((((((v0_12 * 31) + v1_0) * 31) + this.widgets.hashCode()) * 31) + this.groupId.hashCode()) * 31) + this.id.hashCode());
        boolean v1_7 = this.isExpanded;
        if (!v1_7) {
            v2 = v1_7;
        }
        return ((v0_8 * 31) + v2);
    }

    public final boolean isExpanded()
    {
        return this.isExpanded;
    }

    public final boolean isShow()
    {
        return this.isShow;
    }

    public final void setExpanded(boolean p1)
    {
        this.isExpanded = p1;
        return;
    }

    public final void setGroupId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.groupId = p2;
        return;
    }

    public final void setIconUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.iconUrl = p2;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setShow(boolean p1)
    {
        this.isShow = p1;
        return;
    }

    public final void setWidgets(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.widgets = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AppConfigItem(iconUrl=");
        v0_1.append(this.iconUrl);
        v0_1.append(", name=");
        v0_1.append(this.name);
        v0_1.append(", isShow=");
        v0_1.append(this.isShow);
        v0_1.append(", widgets=");
        v0_1.append(this.widgets);
        v0_1.append(", groupId=");
        v0_1.append(this.groupId);
        v0_1.append(", id=");
        v0_1.append(this.id);
        v0_1.append(", isExpanded=");
        v0_1.append(this.isExpanded);
        v0_1.append(41);
        return v0_1.toString();
    }
}
