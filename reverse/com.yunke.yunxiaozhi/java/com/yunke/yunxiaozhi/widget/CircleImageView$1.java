package com.yunke.yunxiaozhi.widget;
 class CircleImageView$1 extends android.view.ViewOutlineProvider {
    final synthetic com.yunke.yunxiaozhi.widget.CircleImageView this$0;

    CircleImageView$1(com.yunke.yunxiaozhi.widget.CircleImageView p1)
    {
        this.this$0 = p1;
        return;
    }

    public void getOutline(android.view.View p4, android.graphics.Outline p5)
    {
        int v0_2 = Math.min(p4.getWidth(), p4.getHeight());
        int v1_3 = ((p4.getWidth() - v0_2) / 2);
        int v4_3 = ((p4.getHeight() - v0_2) / 2);
        p5.setOval(v1_3, v4_3, (v1_3 + v0_2), (v0_2 + v4_3));
        return;
    }
}
