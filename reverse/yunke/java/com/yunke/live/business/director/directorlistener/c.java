package com.yunke.live.business.director.directorlistener;
public final class c implements com.yunke.live.business.g {
    public final com.yunke.api.live.model.LiveInfo a;

    public c(com.yunke.api.live.model.LiveInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        this.a = p2;
        return;
    }

    public void a()
    {
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("onShowStart", v0_1);
        return;
    }

    public void b(com.yunke.live.business.b p1, com.yunke.live.model.info.ProgramInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "programManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programInfo");
        return;
    }

    public void c()
    {
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("onShowStop", v0_1);
        return;
    }
}
