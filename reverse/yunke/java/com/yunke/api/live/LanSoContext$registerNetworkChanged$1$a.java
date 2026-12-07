package com.yunke.api.live;
public final class LanSoContext$registerNetworkChanged$1$a implements kotlinx.coroutines.flow.d {
    final synthetic android.app.Application $application;

    public LanSoContext$registerNetworkChanged$1$a(android.app.Application p1)
    {
        this.$application = p1;
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((Boolean) p1).booleanValue(), p2);
    }

    public final Object emit(boolean p1, kotlin.coroutines.c p2)
    {
        if (!com.yunke.api.live.LanSoContext.b().get()) {
            com.yunke.api.live.LanSoContext v1_2 = com.yunke.api.live.LanSoContext.a;
            if ((!v1_2.o()) || (!v1_2.n())) {
                v1_2.l(this.$application, 0, 0);
            }
        }
        return kotlin.l.a;
    }
}
