package com.yunke.repository.model;
public final class AppADSettingModel {
    private java.util.List banner;
    private java.util.List popup;

    public AppADSettingModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public AppADSettingModel(java.util.List p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "popup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "banner");
        this.popup = p2;
        this.banner = p3;
        return;
    }

    public synthetic AppADSettingModel(java.util.List p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = new java.util.ArrayList();
        }
        if ((p3 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.model.AppADSettingModel copy$default(com.yunke.repository.model.AppADSettingModel p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.popup;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.banner;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.popup;
    }

    public final java.util.List component2()
    {
        return this.banner;
    }

    public final com.yunke.repository.model.AppADSettingModel copy(java.util.List p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "popup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "banner");
        return new com.yunke.repository.model.AppADSettingModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.AppADSettingModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.popup, ((com.yunke.repository.model.AppADSettingModel) p5).popup)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.banner, ((com.yunke.repository.model.AppADSettingModel) p5).banner)) {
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

    public final java.util.List getBanner()
    {
        return this.banner;
    }

    public final java.util.List getPopup()
    {
        return this.popup;
    }

    public int hashCode()
    {
        return ((this.popup.hashCode() * 31) + this.banner.hashCode());
    }

    public final void setBanner(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.banner = p2;
        return;
    }

    public final void setPopup(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.popup = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.popup;
        java.util.List v1 = this.banner;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("AppADSettingModel(popup=");
        v2_1.append(v0_0);
        v2_1.append(", banner=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
