package com.yunke.wrapper;
 class LoadMoreWrapper$a implements com.yunke.wrapper.b$b {
    final synthetic com.yunke.wrapper.LoadMoreWrapper a;

    LoadMoreWrapper$a(com.yunke.wrapper.LoadMoreWrapper p1)
    {
        this.a = p1;
        return;
    }

    public int a(androidx.recyclerview.widget.GridLayoutManager p2, androidx.recyclerview.widget.GridLayoutManager$SpanSizeLookup p3, int p4)
    {
        if (!com.yunke.wrapper.LoadMoreWrapper.a(this.a, p4)) {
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
