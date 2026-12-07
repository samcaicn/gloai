package com.yunke.wrapper;
 class HeaderAndFooterWrapper$a implements com.yunke.wrapper.b$b {
    final synthetic com.yunke.wrapper.HeaderAndFooterWrapper a;

    HeaderAndFooterWrapper$a(com.yunke.wrapper.HeaderAndFooterWrapper p1)
    {
        this.a = p1;
        return;
    }

    public int a(androidx.recyclerview.widget.GridLayoutManager p3, androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup p4, int p5)
    {
        Object v0_2 = this.a.getItemViewType(p5);
        if (com.yunke.wrapper.HeaderAndFooterWrapper.b(this.a).get(v0_2) == null) {
            if (com.yunke.wrapper.HeaderAndFooterWrapper.a(this.a).get(v0_2) == null) {
                if (p4 == null) {
                    return 1;
                } else {
                    return p4.getSpanSize(p5);
                }
            } else {
                return p3.getSpanCount();
            }
        } else {
            return p3.getSpanCount();
        }
    }
}
