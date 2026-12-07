package com.yunke.helper.appwidget.glance.gallery;
public final class WidgetGalleryActivity$showTutorialDialog$1 extends androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback {
    final synthetic com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$showTutorialDialog$adapter$1 $adapter;

    WidgetGalleryActivity$showTutorialDialog$1(com.yunke.helper.appwidget.glance.gallery.WidgetGalleryActivity$showTutorialDialog$adapter$1 p1)
    {
        this.$adapter = p1;
        return;
    }

    public void onPageSelected(int p1)
    {
        this.$adapter.notifyDataSetChanged();
        return;
    }
}
