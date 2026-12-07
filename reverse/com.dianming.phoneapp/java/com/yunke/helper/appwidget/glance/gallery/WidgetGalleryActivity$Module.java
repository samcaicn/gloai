package com.yunke.helper.appwidget.glance.gallery;
final class WidgetGalleryActivity$Module {
    private final String name;
    private final String tagline;

    public WidgetGalleryActivity$Module(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tagline");
        this.name = p2;
        this.tagline = p3;
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module copy$default(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.tagline;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.tagline;
    }

    public final com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "tagline");
        return new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.tagline, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$Module) p5).tagline)) {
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

    public final String getName()
    {
        return this.name;
    }

    public final String getTagline()
    {
        return this.tagline;
    }

    public int hashCode()
    {
        return ((this.name.hashCode() * 31) + this.tagline.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.tagline;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("Module(name=");
        v2_1.append(v0_0);
        v2_1.append(", tagline=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
