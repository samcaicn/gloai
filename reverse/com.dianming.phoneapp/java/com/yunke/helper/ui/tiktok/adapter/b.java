package com.yunke.helper.ui.tiktok.adapter;
public final synthetic class b implements android.view.View$OnTouchListener {
    public final synthetic com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter a;
    public final synthetic com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity b;
    public final synthetic com.chad.library.adapter.base.viewholder.BaseViewHolder c;

    public synthetic b(com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter p1, com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity p2, com.chad.library.adapter.base.viewholder.BaseViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final boolean onTouch(android.view.View p4, android.view.MotionEvent p5)
    {
        return com.yunke.helper.ui.tiktok.adapter.TiktokChooseLabelLabelAdapter.a(this.a, this.b, this.c, p4, p5);
    }
}
