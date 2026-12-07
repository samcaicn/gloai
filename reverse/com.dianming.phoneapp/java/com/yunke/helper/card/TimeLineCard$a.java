package com.yunke.helper.card;
 class TimeLineCard$a implements android.view.View$OnClickListener {
    final synthetic com.yunke.common.net.entity.TimeLineEntity a;
    final synthetic com.yunke.helper.card.TimeLineCard b;

    TimeLineCard$a(com.yunke.helper.card.TimeLineCard p1, com.yunke.common.net.entity.TimeLineEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p4)
    {
        if (!android.text.TextUtils.isEmpty(this.a.getRecordFile())) {
            Integer[] v0_1 = new Integer[0];
            new com.yunke.helper.ui.TimeLineBaseRecyclerAdapter$FileTask(this.b.b, this.a.getRecordFile(), 0).execute(v0_1);
        }
        return;
    }
}
