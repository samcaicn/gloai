package com.yunke.lib_common.view;
 class CircleImageView$OutlineProvider extends android.view.ViewOutlineProvider {
    final synthetic com.yunke.lib_common.view.CircleImageView this$0;

    private CircleImageView$OutlineProvider(com.yunke.lib_common.view.CircleImageView p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic CircleImageView$OutlineProvider(com.yunke.lib_common.view.CircleImageView p1, int p2)
    {
        this(p1);
        return;
    }

    public void getOutline(android.view.View p2, android.graphics.Outline p3)
    {
        android.graphics.Rect v2_1 = new android.graphics.Rect();
        com.yunke.lib_common.view.CircleImageView.a(this.this$0).roundOut(v2_1);
        p3.setRoundRect(v2_1, (((float) v2_1.width()) / 1073741824));
        return;
    }
}
