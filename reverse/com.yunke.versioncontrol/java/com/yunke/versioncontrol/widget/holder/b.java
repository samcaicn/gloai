package com.yunke.versioncontrol.widget.holder;
public final synthetic class b implements org.jdeferred.DoneCallback {
    public final synthetic int a;
    public final synthetic com.yunke.versioncontrol.widget.holder.BaseHolder b;

    public synthetic b(com.yunke.versioncontrol.widget.holder.BaseHolder p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void onDone(Object p2)
    {
        switch (this.a) {
            case 0:
                com.yunke.versioncontrol.widget.holder.AppHolder.c(((com.yunke.versioncontrol.widget.holder.AppHolder) this.b), ((Void) p2));
                return;
            default:
                com.yunke.versioncontrol.widget.holder.RecommendAppHolder.b(((com.yunke.versioncontrol.widget.holder.RecommendAppHolder) this.b), ((Void) p2));
                return;
        }
    }
}
