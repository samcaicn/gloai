package com.yunke.helper.appwidget.glance.gallery;
public final class WidgetGalleryActivity$showTutorialDialog$adapter$1 extends androidx.recyclerview.widget.RecyclerView$Adapter {
    final synthetic androidx.viewpager2.widget.ViewPager2 $pager;
    final synthetic java.util.List $steps;

    WidgetGalleryActivity$showTutorialDialog$adapter$1(java.util.List p1, androidx.viewpager2.widget.ViewPager2 p2)
    {
        this.$steps = p1;
        this.$pager = p2;
        return;
    }

    public int getItemCount()
    {
        return this.$steps.size();
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.onBindViewHolder(((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$PageHolder) p1), p2);
        return;
    }

    public void onBindViewHolder(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$PageHolder p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        int v5_5 = ((com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$TutorialStep) this.$steps.get(p5));
        p4.getLine1().setText(v5_5.getLine1());
        p4.getLine2().setText(v5_5.getLine2());
        p4.getImage().setImageResource(v5_5.getImageRes());
        int v5_3 = this.$pager.getCurrentItem();
        java.util.Iterator v4_4 = kotlin.collections.CollectionsKt.listOf(new android.view.View[] {p4.getDot1(), p4.getDot2(), p4.getDot3()})).iterator();
        int v0_5 = 0;
        while (v4_4.hasNext()) {
            android.view.View v1_3 = v4_4.next();
            int v2 = (v0_5 + 1);
            if (v0_5 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v0_6;
            if (v0_5 != v5_3) {
                v0_6 = 2131233010;
            } else {
                v0_6 = 2131233009;
            }
            ((android.view.View) v1_3).setBackgroundResource(v0_6);
            v0_5 = v2;
        }
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p1, int p2)
    {
        return this.onCreateViewHolder(p1, p2);
    }

    public com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$PageHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "parent");
        android.view.View v3_1 = android.view.LayoutInflater.from(p3.getContext()).inflate(2131559743, p3, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "view");
        return new com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$PageHolder(v3_1);
    }
}
