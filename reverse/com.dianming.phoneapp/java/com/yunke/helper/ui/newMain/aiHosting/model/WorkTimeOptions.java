package com.yunke.helper.ui.newMain.aiHosting.model;
public final class WorkTimeOptions {
    public static final com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions a;
    private static final java.util.List b;
    private static final java.util.List c;
    public static final int d;

    static WorkTimeOptions()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions.a = new com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions();
        int v0_5 = kotlin.collections.CollectionsKt.createListBuilder();
        String v2_5 = 0;
        boolean v3_2 = 0;
        while ((v2_5 != 24) || (v3_2)) {
            int v4_3 = String.format("%02d:%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v2_5), Integer.valueOf(v3_2)}), 2));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "format(this, *args)");
            v0_5.add(v4_3);
            v3_2 += 15;
            if (v3_2 >= 60) {
                v2_5++;
                v3_2 = 0;
            }
        }
        int v0_2 = kotlin.collections.CollectionsKt.build(v0_5);
        com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions.b = v0_2;
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10));
        int v0_3 = v0_2.iterator();
        while (v0_3.hasNext()) {
            String v2_4 = ((String) v0_3.next());
            if (kotlin.jvm.internal.Intrinsics.areEqual(v2_4, "00:00")) {
                v2_4 = "次日00:00";
            }
            v1_1.add(v2_4);
        }
        com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions.c = v1_1;
        com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions.d = 8;
        return;
    }

    private WorkTimeOptions()
    {
        return;
    }

    public final java.util.List a()
    {
        return com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions.b;
    }

    public final java.util.List b()
    {
        return com.yunke.helper.ui.newMain.aiHosting.model.WorkTimeOptions.c;
    }

    public final boolean c(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "startDisplay");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "endDisplay");
        int v5_11 = this.d(p5);
        int v6_6 = this.d(p6);
        int v0_1 = new kotlin.text.Regex("(\\d{2}):(\\d{2})");
        int v5_1 = kotlin.text.Regex.find$default(v0_1, v5_11, 0, 2, 0);
        if (v5_1 != 0) {
            int v6_1 = kotlin.text.Regex.find$default(v0_1, v6_6, 0, 2, 0);
            if (v6_1 != 0) {
                if (((Integer.parseInt(((String) v5_1.getGroupValues().get(1))) * 60) + Integer.parseInt(((String) v5_1.getGroupValues().get(2)))) >= ((Integer.parseInt(((String) v6_1.getGroupValues().get(1))) * 60) + Integer.parseInt(((String) v6_1.getGroupValues().get(2))))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final String d(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "display");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p2, "次日00:00")) {
            p2 = "24:00";
        }
        return p2;
    }
}
