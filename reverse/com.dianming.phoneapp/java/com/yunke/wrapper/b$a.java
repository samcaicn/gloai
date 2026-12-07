package com.yunke.wrapper;
 class b$a extends androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup {
    final synthetic com.yunke.wrapper.b$b a;
    final synthetic androidx.recyclerview.widget.GridLayoutManager b;
    final synthetic androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup c;

    b$a(com.yunke.wrapper.b$b p1, androidx.recyclerview.widget.GridLayoutManager p2, androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public int getSpanSize(int p4)
    {
        return this.a.a(this.b, this.c, p4);
    }
}
