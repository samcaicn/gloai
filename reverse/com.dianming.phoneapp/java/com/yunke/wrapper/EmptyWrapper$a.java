package com.yunke.wrapper;
 class EmptyWrapper$a implements com.yunke.wrapper.b$b {
    final synthetic com.yunke.wrapper.EmptyWrapper a;

    EmptyWrapper$a(com.yunke.wrapper.EmptyWrapper p1)
    {
        this.a = p1;
        return;
    }

    public int a(androidx.recyclerview.widget.GridLayoutManager p2, androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup p3, int p4)
    {
        if (!com.yunke.wrapper.EmptyWrapper.a(this.a)) {
            if (p3 == null) {
                return 1;
            } else {
                return p3.getSpanSize(p4);
            }
        } else {
            return p2.getSpanCount();
        }
    }
}
