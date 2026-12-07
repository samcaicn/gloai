package com.yunke.home.ui.alai.dataset;
public final class ALDatasetChooseActivity$Companion {

    private ALDatasetChooseActivity$Companion()
    {
        return;
    }

    public synthetic ALDatasetChooseActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic void start$default(com.yunke.home.ui.alai.dataset.ALDatasetChooseActivity$Companion p0, android.content.Context p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.start(p1, p2);
        return;
    }

    public final java.util.List getResultDatasetIds(android.content.Intent p1)
    {
        java.util.List v0_0;
        if (p1 == null) {
            v0_0 = 0;
        } else {
            v0_0 = p1.getStringArrayListExtra("result_dataset_ids");
        }
        if (v0_0 == null) {
            v0_0 = kotlin.collections.o.j();
        }
        return v0_0;
    }

    public final java.util.List getResultDatasets(android.content.Intent p1)
    {
        java.util.List v0_0;
        if (p1 == null) {
            v0_0 = 0;
        } else {
            v0_0 = p1.getParcelableArrayListExtra("result_datasets");
        }
        if (v0_0 == null) {
            v0_0 = kotlin.collections.o.j();
        }
        return v0_0;
    }

    public final void start(android.content.Context p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.alai.dataset.ALDatasetChooseActivity);
        if (p3 != null) {
            if (p3.isEmpty()) {
                p3 = 0;
            }
            if (p3 != null) {
                v1_1.putStringArrayListExtra("preselected_dataset_ids", new java.util.ArrayList(p3));
            }
        }
        p2.startActivity(v1_1);
        return;
    }
}
