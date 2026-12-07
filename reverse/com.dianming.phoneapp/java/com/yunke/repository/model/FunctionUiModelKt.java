package com.yunke.repository.model;
public final class FunctionUiModelKt {

    public static final void updateUIState(java.util.List p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "currentTab");
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            int v1_2;
            android.widget.ImageView v0_2 = ((com.yunke.repository.model.TabUIItem) v4_1.next());
            int v1_1 = kotlin.jvm.internal.Intrinsics.areEqual(v0_2.getTabKey(), p5);
            v0_2.getTextView().setSelected(v1_1);
            v0_2.getTextView().setTypeface(0, v1_1);
            android.widget.ImageView vtmp8 = v0_2.getImageView();
            if (v1_1 == 0) {
                v1_2 = 8;
            } else {
                v1_2 = 0;
            }
            vtmp8.setVisibility(v1_2);
        }
        return;
    }
}
