package com.yunke.aioutbound.view.main.call;
public final class NoScrollGridLayoutManager extends androidx.recyclerview.widget.GridLayoutManager {

    public final boolean canScrollHorizontally()
    {
        return 0;
    }

    public final boolean canScrollVertically()
    {
        return 0;
    }
}
