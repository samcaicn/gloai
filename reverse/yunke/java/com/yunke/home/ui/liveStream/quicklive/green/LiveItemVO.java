package com.yunke.home.ui.liveStream.quicklive.green;
public final class LiveItemVO {
    private String badgeText;
    private boolean enable;
    private final int icon;
    private final String id;
    private boolean showBadge;
    private final String title;

    public LiveItemVO(String p2, int p3, String p4, boolean p5, String p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        this.id = p2;
        this.icon = p3;
        this.title = p4;
        this.enable = p5;
        this.badgeText = p6;
        this.showBadge = p7;
        return;
    }

    public synthetic LiveItemVO(String p8, int p9, String p10, boolean p11, String p12, boolean p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 1;
        }
        if ((p14 & 16) != 0) {
            p12 = 0;
        }
        if ((p14 & 32) != 0) {
            p13 = 0;
        }
        this(p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO copy$default(com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO p0, String p1, int p2, String p3, boolean p4, String p5, boolean p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.icon;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.title;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.enable;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.badgeText;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.showBadge;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.icon;
    }

    public final String component3()
    {
        return this.title;
    }

    public final boolean component4()
    {
        return this.enable;
    }

    public final String component5()
    {
        return this.badgeText;
    }

    public final boolean component6()
    {
        return this.showBadge;
    }

    public final com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO copy(String p8, int p9, String p10, boolean p11, String p12, boolean p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "title");
        return new com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) p5).id)) {
                    if (this.icon == ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) p5).icon) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) p5).title)) {
                            if (this.enable == ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) p5).enable) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.badgeText, ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) p5).badgeText)) {
                                    if (this.showBadge == ((com.yunke.home.ui.liveStream.quicklive.green.LiveItemVO) p5).showBadge) {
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

    public final String getBadgeText()
    {
        return this.badgeText;
    }

    public final boolean getEnable()
    {
        return this.enable;
    }

    public final int getIcon()
    {
        return this.icon;
    }

    public final String getId()
    {
        return this.id;
    }

    public final boolean getShowBadge()
    {
        return this.showBadge;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v1_4;
        int v0_4 = (((((((this.id.hashCode() * 31) + Integer.hashCode(this.icon)) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.enable)) * 31);
        int v1_3 = this.badgeText;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        return (((v0_4 + v1_4) * 31) + Boolean.hashCode(this.showBadge));
    }

    public final void setBadgeText(String p1)
    {
        this.badgeText = p1;
        return;
    }

    public final void setEnable(boolean p1)
    {
        this.enable = p1;
        return;
    }

    public final void setShowBadge(boolean p1)
    {
        this.showBadge = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        int v1 = this.icon;
        String v2 = this.title;
        boolean v3 = this.enable;
        String v4 = this.badgeText;
        String v7_3 = this.showBadge;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("LiveItemVO(id=");
        v5_1.append(v0_0);
        v5_1.append(", icon=");
        v5_1.append(v1);
        v5_1.append(", title=");
        v5_1.append(v2);
        v5_1.append(", enable=");
        v5_1.append(v3);
        v5_1.append(", badgeText=");
        v5_1.append(v4);
        v5_1.append(", showBadge=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
