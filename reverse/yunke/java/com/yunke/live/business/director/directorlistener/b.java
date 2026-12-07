package com.yunke.live.business.director.directorlistener;
public final class b implements com.yunke.live.business.g {
    public final com.yunke.api.live.model.LiveInfo a;

    public b(com.yunke.api.live.model.LiveInfo p2)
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
        Long v1_4 = new Object[0];
        timber.log.Timber.a.a("onShowStop", v1_4);
        com.yunke.rpa.YKRpaService v0_2 = com.yunke.rpa.YKRpaService.Companion.getInstance();
        Long v1_3 = Long.valueOf(this.a.getTaskInfo().getTaskId());
        String v3_2 = this.a.getLiveTaskId();
        if (v3_2 == null) {
            v3_2 = "";
        }
        v0_2.stopLive(v1_3, v3_2);
        return;
    }
}
