package com.yunke.enterprise.service.common.support;
public final synthetic class b implements android.view.View$OnLongClickListener {
    public final synthetic android.content.Context a;

    public synthetic b(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    public final boolean onLongClick(android.view.View p2)
    {
        return com.yunke.enterprise.service.common.support.TopObserveManager.d(this.a, p2);
    }
}
