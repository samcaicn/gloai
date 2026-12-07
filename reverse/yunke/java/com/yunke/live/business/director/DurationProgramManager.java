package com.yunke.live.business.director;
public final class DurationProgramManager extends com.yunke.live.business.b {
    public kotlinx.coroutines.u1 b;
    public boolean c;
    public long d;

    public DurationProgramManager(com.yunke.live.business.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "directorSystemManager");
        super(p3);
        super.d = System.currentTimeMillis();
        return;
    }

    public static final synthetic com.yunke.live.business.a k(com.yunke.live.business.director.DurationProgramManager p0)
    {
        return p0.h();
    }

    public static final synthetic long l(com.yunke.live.business.director.DurationProgramManager p2)
    {
        return p2.d;
    }

    public static final synthetic boolean m(com.yunke.live.business.director.DurationProgramManager p0)
    {
        return p0.c;
    }

    public static final synthetic void n(com.yunke.live.business.director.DurationProgramManager p0, long p1)
    {
        p0.d = p1;
        return;
    }

    public void i()
    {
        this.c = 1;
        this.b = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.DurationProgramManager$startProgram$1(this, 0), 3, 0);
        return;
    }

    public void j()
    {
        this.c = 0;
        kotlinx.coroutines.u1 v0_1 = this.b;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        this.b = 0;
        return;
    }
}
