package com.yunke.live.business;
public final class e extends com.yunke.live.business.a {
    public final com.yunke.api.live.model.TaskInfo a;
    public final java.util.concurrent.CopyOnWriteArrayList b;
    public final java.util.concurrent.CopyOnWriteArrayList c;
    public boolean d;

    public e(com.yunke.api.live.model.TaskInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskInfo");
        this.a = p2;
        this.b = new java.util.concurrent.CopyOnWriteArrayList();
        this.c = new java.util.concurrent.CopyOnWriteArrayList();
        return;
    }

    public void a(com.yunke.live.business.g p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        if (!this.c.contains(p2)) {
            this.c.add(p2);
        }
        return;
    }

    public void b(com.yunke.live.business.b p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programManager");
        if (!this.b.contains(p2)) {
            this.b.add(p2);
            if (this.d) {
                p2.i();
            }
        }
        return;
    }

    public boolean c(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        boolean v2_3 = this.b.iterator();
        while (v2_3.hasNext()) {
            com.yunke.live.business.director.lanso.BaseRenderManager v0_2 = ((com.yunke.live.business.b) v2_3.next());
            if ((v0_2 instanceof com.yunke.live.business.director.lanso.BaseRenderManager)) {
                return ((com.yunke.live.business.director.lanso.BaseRenderManager) v0_2).n(p3);
            }
        }
        return 0;
    }

    public boolean d()
    {
        return this.d;
    }

    public void e(com.yunke.live.business.b p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "programManager");
        p4.j();
        this.b.remove(p4);
        if (!com.yunke.api.live.LiveConfig.a.C()) {
            if ((this.b.isEmpty()) || ((this.b.size() == 1) && ((this.b.get(0) instanceof com.yunke.live.business.director.DurationProgramManager)))) {
                com.yunke.live.business.DirectorController.G(com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController(), 0, 1, 0);
                return;
            }
        } else {
            if ((this.b.isEmpty()) || ((!this.a.isLiveAction()) && ((this.b.size() == 1) && ((this.b.get(0) instanceof com.yunke.live.business.director.DurationProgramManager))))) {
                com.yunke.live.business.DirectorController.G(com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController(), 0, 1, 0);
                return;
            }
        }
        return;
    }

    public void f(com.yunke.live.business.g p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.c.remove(p2);
        return;
    }

    public void g(com.yunke.live.business.b p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programManager");
        this.b.remove(p2);
        return;
    }

    public void h()
    {
        if (this.d) {
            this.d = 0;
            String v1_6 = this.b.iterator();
            while (v1_6.hasNext()) {
                ((com.yunke.live.business.b) v1_6.next()).j();
            }
            this.b.clear();
            String v1_2 = this.c.iterator();
            while (v1_2.hasNext()) {
                ((com.yunke.live.business.g) v1_2.next()).c();
            }
            this.c.clear();
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.v("DirectorSystemManager").k("stopShow", v0_2);
            return;
        } else {
            return;
        }
    }

    public void i()
    {
        if (this.d) {
            this.d = 0;
            String v1_6 = this.b.iterator();
            while (v1_6.hasNext()) {
                ((com.yunke.live.business.b) v1_6.next()).j();
            }
            this.b.clear();
            String v1_2 = this.c.iterator();
            while (v1_2.hasNext()) {
                com.yunke.live.business.g v2_2 = ((com.yunke.live.business.g) v1_2.next());
                if (!(v2_2 instanceof com.yunke.live.business.director.directorlistener.b)) {
                    v2_2.c();
                }
            }
            this.c.clear();
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.v("DirectorSystemManager").k("stopShowByUser", v0_2);
            return;
        } else {
            return;
        }
    }

    public void j(com.yunke.live.business.b p2, com.yunke.live.model.info.ProgramInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "programManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "programInfo");
        java.util.Iterator v1_2 = this.c.iterator();
        while (v1_2.hasNext()) {
            ((com.yunke.live.business.g) v1_2.next()).b(p2, p3);
        }
        return;
    }

    public void k()
    {
        if (!this.d) {
            this.d = 1;
            Object[] v0_9 = this.b.iterator();
            while (v0_9.hasNext()) {
                ((com.yunke.live.business.b) v0_9.next()).i();
            }
            timber.log.Timber$b v2_2 = this.c.iterator();
            while (v2_2.hasNext()) {
                ((com.yunke.live.business.g) v2_2.next()).a();
            }
            Object[] v0_5 = new Object[0];
            timber.log.Timber.a.v("DirectorSystemManager").k("startShow", v0_5);
            return;
        } else {
            return;
        }
    }
}
