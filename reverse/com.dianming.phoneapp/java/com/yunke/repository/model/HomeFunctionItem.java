package com.yunke.repository.model;
public final class HomeFunctionItem implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String className;
    private int iconId;
    private String id;
    private final int isCheckQY;
    private boolean isCheckSVip;
    private boolean isCheckVip;
    private boolean istoNewPage;
    private String name;
    private java.util.List tabItem;
    private int topIconId;
    private String value;

    static HomeFunctionItem()
    {
        com.yunke.repository.model.HomeFunctionItem.CREATOR = new com.yunke.repository.model.HomeFunctionItem$Creator();
        return;
    }

    public HomeFunctionItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public HomeFunctionItem(java.util.List p2, String p3, int p4, int p5, String p6, String p7, boolean p8, boolean p9, int p10, boolean p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tabItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "className");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "value");
        this.tabItem = p2;
        this.name = p3;
        this.iconId = p4;
        this.topIconId = p5;
        this.className = p6;
        this.id = p7;
        this.isCheckVip = p8;
        this.isCheckSVip = p9;
        this.isCheckQY = p10;
        this.istoNewPage = p11;
        this.value = p12;
        return;
    }

    public synthetic HomeFunctionItem(java.util.List p3, String p4, int p5, int p6, String p7, String p8, boolean p9, boolean p10, int p11, boolean p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p3 = kotlin.collections.CollectionsKt.emptyList();
        }
        if ((p14 & 2) != 0) {
            p4 = "";
        }
        if ((p14 & 4) != 0) {
            p5 = 0;
        }
        if ((p14 & 8) != 0) {
            p6 = 0;
        }
        if ((p14 & 16) != 0) {
            p7 = "";
        }
        if ((p14 & 32) != 0) {
            p8 = "";
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = -1;
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        if ((p14 & 1024) != 0) {
            p13 = "1";
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.repository.model.HomeFunctionItem copy$default(com.yunke.repository.model.HomeFunctionItem p0, java.util.List p1, String p2, int p3, int p4, String p5, String p6, boolean p7, boolean p8, int p9, boolean p10, String p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.tabItem;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.iconId;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.topIconId;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.className;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.id;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.isCheckVip;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.isCheckSVip;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.isCheckQY;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.istoNewPage;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.value;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final java.util.List component1()
    {
        return this.tabItem;
    }

    public final boolean component10()
    {
        return this.istoNewPage;
    }

    public final String component11()
    {
        return this.value;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.iconId;
    }

    public final int component4()
    {
        return this.topIconId;
    }

    public final String component5()
    {
        return this.className;
    }

    public final String component6()
    {
        return this.id;
    }

    public final boolean component7()
    {
        return this.isCheckVip;
    }

    public final boolean component8()
    {
        return this.isCheckSVip;
    }

    public final int component9()
    {
        return this.isCheckQY;
    }

    public final com.yunke.repository.model.HomeFunctionItem copy(java.util.List p14, String p15, int p16, int p17, String p18, String p19, boolean p20, boolean p21, int p22, boolean p23, String p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "tabItem");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "className");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "value");
        return new com.yunke.repository.model.HomeFunctionItem(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.HomeFunctionItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tabItem, ((com.yunke.repository.model.HomeFunctionItem) p5).tabItem)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.HomeFunctionItem) p5).name)) {
                        if (this.iconId == ((com.yunke.repository.model.HomeFunctionItem) p5).iconId) {
                            if (this.topIconId == ((com.yunke.repository.model.HomeFunctionItem) p5).topIconId) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.className, ((com.yunke.repository.model.HomeFunctionItem) p5).className)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.repository.model.HomeFunctionItem) p5).id)) {
                                        if (this.isCheckVip == ((com.yunke.repository.model.HomeFunctionItem) p5).isCheckVip) {
                                            if (this.isCheckSVip == ((com.yunke.repository.model.HomeFunctionItem) p5).isCheckSVip) {
                                                if (this.isCheckQY == ((com.yunke.repository.model.HomeFunctionItem) p5).isCheckQY) {
                                                    if (this.istoNewPage == ((com.yunke.repository.model.HomeFunctionItem) p5).istoNewPage) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.repository.model.HomeFunctionItem) p5).value)) {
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

    public final String getClassName()
    {
        return this.className;
    }

    public final int getIconId()
    {
        return this.iconId;
    }

    public final String getId()
    {
        return this.id;
    }

    public final boolean getIstoNewPage()
    {
        return this.istoNewPage;
    }

    public final String getName()
    {
        return this.name;
    }

    public final java.util.List getTabItem()
    {
        return this.tabItem;
    }

    public final int getTopIconId()
    {
        return this.topIconId;
    }

    public final String getValue()
    {
        return this.value;
    }

    public int hashCode()
    {
        int v0_8 = ((((((((((this.tabItem.hashCode() * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.iconId)) * 31) + Integer.hashCode(this.topIconId)) * 31) + this.className.hashCode()) * 31) + this.id.hashCode());
        int v1_7 = this.isCheckVip;
        boolean v2 = 1;
        if (v1_7 != 0) {
            v1_7 = 1;
        }
        int v1_8 = this.isCheckSVip;
        if (v1_8 != 0) {
            v1_8 = 1;
        }
        int v0_15 = ((((((v0_8 * 31) + v1_7) * 31) + v1_8) * 31) + Integer.hashCode(this.isCheckQY));
        int v1_12 = this.istoNewPage;
        if (v1_12 == 0) {
            v2 = v1_12;
        }
        return ((((v0_15 * 31) + v2) * 31) + this.value.hashCode());
    }

    public final int isCheckQY()
    {
        return this.isCheckQY;
    }

    public final boolean isCheckSVip()
    {
        return this.isCheckSVip;
    }

    public final boolean isCheckVip()
    {
        return this.isCheckVip;
    }

    public final void setCheckSVip(boolean p1)
    {
        this.isCheckSVip = p1;
        return;
    }

    public final void setCheckVip(boolean p1)
    {
        this.isCheckVip = p1;
        return;
    }

    public final void setClassName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.className = p2;
        return;
    }

    public final void setIconId(int p1)
    {
        this.iconId = p1;
        return;
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setIstoNewPage(boolean p1)
    {
        this.istoNewPage = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setTabItem(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.tabItem = p2;
        return;
    }

    public final void setTopIconId(int p1)
    {
        this.topIconId = p1;
        return;
    }

    public final void setValue(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.value = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.tabItem;
        String v1 = this.name;
        int v2 = this.iconId;
        int v3 = this.topIconId;
        String v4 = this.className;
        String v5 = this.id;
        boolean v6 = this.isCheckVip;
        boolean v7 = this.isCheckSVip;
        int v8 = this.isCheckQY;
        boolean v9 = this.istoNewPage;
        String v10 = this.value;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("HomeFunctionItem(tabItem=");
        v11_1.append(v0_0);
        v11_1.append(", name=");
        v11_1.append(v1);
        v11_1.append(", iconId=");
        v11_1.append(v2);
        v11_1.append(", topIconId=");
        v11_1.append(v3);
        v11_1.append(", className=");
        v11_1.append(v4);
        v11_1.append(", id=");
        v11_1.append(v5);
        v11_1.append(", isCheckVip=");
        v11_1.append(v6);
        v11_1.append(", isCheckSVip=");
        v11_1.append(v7);
        v11_1.append(", isCheckQY=");
        v11_1.append(v8);
        v11_1.append(", istoNewPage=");
        v11_1.append(v9);
        v11_1.append(", value=");
        v11_1.append(v10);
        v11_1.append(")");
        return v11_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        java.util.Iterator v0_1 = this.tabItem;
        p3.writeInt(v0_1.size());
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.repository.model.TabItem) v0_2.next()).writeToParcel(p3, p4);
        }
        p3.writeString(this.name);
        p3.writeInt(this.iconId);
        p3.writeInt(this.topIconId);
        p3.writeString(this.className);
        p3.writeString(this.id);
        p3.writeInt(this.isCheckVip);
        p3.writeInt(this.isCheckSVip);
        p3.writeInt(this.isCheckQY);
        p3.writeInt(this.istoNewPage);
        p3.writeString(this.value);
        return;
    }
}
