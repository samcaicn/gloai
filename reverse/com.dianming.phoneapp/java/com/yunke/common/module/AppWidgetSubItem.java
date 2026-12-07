package com.yunke.common.module;
public final class AppWidgetSubItem {
    private int allowDelete;
    private String icon;
    private String id;
    private boolean isShow;
    private String name;
    private String routePath;

    public AppWidgetSubItem()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public AppWidgetSubItem(String p2, String p3, String p4, String p5, boolean p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "routePath");
        this.id = p2;
        this.icon = p3;
        this.name = p4;
        this.routePath = p5;
        this.isShow = p6;
        this.allowDelete = p7;
        return;
    }

    public synthetic AppWidgetSubItem(String p2, String p3, String p4, String p5, boolean p6, int p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = 1;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.common.module.AppWidgetSubItem copy$default(com.yunke.common.module.AppWidgetSubItem p0, String p1, String p2, String p3, String p4, boolean p5, int p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.icon;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.routePath;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.isShow;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.allowDelete;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.icon;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.routePath;
    }

    public final boolean component5()
    {
        return this.isShow;
    }

    public final int component6()
    {
        return this.allowDelete;
    }

    public final com.yunke.common.module.AppWidgetSubItem copy(String p9, String p10, String p11, String p12, boolean p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "icon");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "routePath");
        return new com.yunke.common.module.AppWidgetSubItem(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.module.AppWidgetSubItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.common.module.AppWidgetSubItem) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.common.module.AppWidgetSubItem) p5).icon)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.module.AppWidgetSubItem) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.routePath, ((com.yunke.common.module.AppWidgetSubItem) p5).routePath)) {
                                if (this.isShow == ((com.yunke.common.module.AppWidgetSubItem) p5).isShow) {
                                    if (this.allowDelete == ((com.yunke.common.module.AppWidgetSubItem) p5).allowDelete) {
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
            return 1;
        }
    }

    public final int getAllowDelete()
    {
        return this.allowDelete;
    }

    public final String getIcon()
    {
        return this.icon;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getRoutePath()
    {
        return this.routePath;
    }

    public int hashCode()
    {
        int v0_3 = ((((((this.id.hashCode() * 31) + this.icon.hashCode()) * 31) + this.name.hashCode()) * 31) + this.routePath.hashCode());
        int v1_3 = this.isShow;
        if (v1_3 != 0) {
            v1_3 = 1;
        }
        return ((((v0_3 * 31) + v1_3) * 31) + Integer.hashCode(this.allowDelete));
    }

    public final boolean isShow()
    {
        return this.isShow;
    }

    public final void setAllowDelete(int p1)
    {
        this.allowDelete = p1;
        return;
    }

    public final void setIcon(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.icon = p2;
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

    public final void setRoutePath(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.routePath = p2;
        return;
    }

    public final void setShow(boolean p1)
    {
        this.isShow = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AppWidgetSubItem(id=");
        v0_1.append(this.id);
        v0_1.append(", icon=");
        v0_1.append(this.icon);
        v0_1.append(", name=");
        v0_1.append(this.name);
        v0_1.append(", routePath=");
        v0_1.append(this.routePath);
        v0_1.append(", isShow=");
        v0_1.append(this.isShow);
        v0_1.append(", allowDelete=");
        v0_1.append(this.allowDelete);
        v0_1.append(41);
        return v0_1.toString();
    }
}
