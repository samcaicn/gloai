package com.yunke.rpa.business.scripts.aiimg.model;
public final class ScreenQueryRegion$Companion {

    private ScreenQueryRegion$Companion()
    {
        return;
    }

    public synthetic ScreenQueryRegion$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion fromRegionName(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "regionName");
        com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion v4_2 = com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.values();
        int v1 = 0;
        while (v1 < v4_2.length) {
            int v2 = v4_2[v1];
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2.getRegionName(), p5)) {
                v1++;
            }
            if (v2 != 0) {
                return v2;
            } else {
                return com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.FULL_SCREEN;
            }
        }
        v2 = 0;
    }

    public final java.util.List getAllDescriptions()
    {
        this = com.yunke.rpa.business.scripts.aiimg.model.ScreenQueryRegion.values();
        java.util.ArrayList v0_1 = new java.util.ArrayList(this.length);
        int v1_1 = this.length;
        int v2 = 0;
        while (v2 < v1_1) {
            String v3_2 = this[v2];
            String v4_0 = v3_2.getRegionName();
            String v3_0 = v3_2.getDescription();
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append(v4_0);
            v5_1.append(": ");
            v5_1.append(v3_0);
            v0_1.add(v5_1.toString());
            v2++;
        }
        return v0_1;
    }
}
