package com.yunke.view.stickyhead.utils;
 class b$a extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    final synthetic androidx.recyclerview.widget.RecyclerView$Adapter a;
    final synthetic int b;
    final synthetic androidx.recyclerview.widget.GridLayoutManager c;
    final synthetic androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup d;

    b$a(androidx.recyclerview.widget.RecyclerView$Adapter p1, int p2, androidx.recyclerview.widget.GridLayoutManager p3, androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public int getSpanSize(int p3)
    {
        if (this.a.getItemViewType(p3) != this.b) {
            androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup v0_2 = this.d;
            if (v0_2 == null) {
                return 1;
            } else {
                return v0_2.getSpanSize(p3);
            }
        } else {
            return this.c.getSpanCount();
        }
    }
}
