package com.yunke.repository.model;
public final class ScreenQueryRegion$Companion {

    private ScreenQueryRegion$Companion()
    {
        return;
    }

    public synthetic ScreenQueryRegion$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.repository.model.ScreenQueryRegion fromRegionName(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "regionName");
        com.yunke.repository.model.ScreenQueryRegion[] v0_1 = com.yunke.repository.model.ScreenQueryRegion.values();
        int v2 = 0;
        while (v2 < v0_1.length) {
            int v3 = v0_1[v2];
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3.getRegionName(), p6)) {
                v2++;
            }
            if (v3 != 0) {
                return v3;
            } else {
                return com.yunke.repository.model.ScreenQueryRegion.FULL_SCREEN;
            }
        }
        v3 = 0;
    }

    public final java.util.List getAllDescriptions()
    {
        com.yunke.repository.model.ScreenQueryRegion[] v0 = com.yunke.repository.model.ScreenQueryRegion.values();
        java.util.ArrayList v1_1 = new java.util.ArrayList(v0.length);
        int v2_1 = v0.length;
        int v3 = 0;
        while (v3 < v2_1) {
            String v4_2 = v0[v3];
            String v5_0 = v4_2.getRegionName();
            String v4_0 = v4_2.getDescription();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append(v5_0);
            v6_1.append(": ");
            v6_1.append(v4_0);
            v1_1.add(v6_1.toString());
            v3++;
        }
        return v1_1;
    }
}
