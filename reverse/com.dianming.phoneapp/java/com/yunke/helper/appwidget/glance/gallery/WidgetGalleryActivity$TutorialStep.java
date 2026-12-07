package com.yunke.helper.appwidget.glance.gallery;
final class WidgetGalleryActivity$TutorialStep {
    private final int imageRes;
    private final android.text.SpannableStringBuilder line1;
    private final String line2;

    public WidgetGalleryActivity$TutorialStep(android.text.SpannableStringBuilder p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "line1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "line2");
        this.line1 = p2;
        this.line2 = p3;
        this.imageRes = p4;
        return;
    }

    public static synthetic com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep copy$default(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep p0, android.text.SpannableStringBuilder p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.line1;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.line2;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.imageRes;
        }
        return p0.copy(p1, p2, p3);
    }

    public final android.text.SpannableStringBuilder component1()
    {
        return this.line1;
    }

    public final String component2()
    {
        return this.line2;
    }

    public final int component3()
    {
        return this.imageRes;
    }

    public final com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep copy(android.text.SpannableStringBuilder p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "line1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "line2");
        return new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.line1, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep) p5).line1)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.line2, ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep) p5).line2)) {
                        if (this.imageRes == ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep) p5).imageRes) {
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

    public final int getImageRes()
    {
        return this.imageRes;
    }

    public final android.text.SpannableStringBuilder getLine1()
    {
        return this.line1;
    }

    public final String getLine2()
    {
        return this.line2;
    }

    public int hashCode()
    {
        return ((((this.line1.hashCode() * 31) + this.line2.hashCode()) * 31) + Integer.hashCode(this.imageRes));
    }

    public String toString()
    {
        String v0_0 = this.line1;
        String v1 = this.line2;
        int v2 = this.imageRes;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("TutorialStep(line1=");
        v3_1.append(v0_0);
        v3_1.append(", line2=");
        v3_1.append(v1);
        v3_1.append(", imageRes=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
