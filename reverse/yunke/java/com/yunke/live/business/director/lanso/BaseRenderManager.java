package com.yunke.live.business.director.lanso;
public abstract class BaseRenderManager extends com.yunke.live.business.b implements com.yunke.live.business.hook.image.a {
    public final com.yunke.api.live.model.LiveInfo b;
    public com.yunke.live.business.director.lanso.YKLayerRenderWrapper c;
    public long d;
    public final java.util.List e;
    public com.yunke.live.business.director.lanso.paster.NewPasterLayerManager f;

    public BaseRenderManager(com.yunke.live.business.a p2, com.yunke.api.live.model.LiveInfo p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "directorSystemManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "liveInfo");
        super(p2);
        super.b = p3;
        super.e = new java.util.ArrayList();
        return;
    }

    public void b(byte[] p1)
    {
        return;
    }

    public void c(com.yunke.api.live.model.DataSizeType p5, int p6, int p7)
    {
        com.yunke.live.business.director.lanso.YKLayerRenderWrapper v0_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "dataSizeType");
        com.yunke.live.business.director.lanso.YKLayerRenderWrapper v0_4 = this.c;
        com.yunke.api.live.model.LiveLayerConfigCreator v1_0 = 0;
        if (v0_4 == null) {
            v0_7 = 0;
        } else {
            v0_7 = v0_4.d();
        }
        if (v0_7 != null) {
            v1_0 = v0_7.getDataSizeType();
        }
        if ((v1_0 != p5) || ((System.currentTimeMillis() - this.d) >= 10000)) {
            this.d = System.currentTimeMillis();
            com.yunke.live.business.director.lanso.YKLayerRenderWrapper v0_6 = this.c;
            if (v0_6 != null) {
                v0_6.j(com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE.getRenderFormatByDataSizeType(p5, p6, p7));
            }
            com.yunke.live.business.director.lanso.YKLayerRenderWrapper v4_1 = this.c;
            if (v4_1 != null) {
                v4_1.g();
            }
        }
        return;
    }

    public final com.yunke.api.live.model.LiveInfo e()
    {
        return this.b;
    }

    public void g()
    {
        com.yunke.live.business.director.lanso.YKLayerRenderWrapper v0_1 = this.c;
        if (v0_1 != null) {
            v0_1.g();
        }
        return;
    }

    public void i()
    {
        kotlinx.coroutines.m0 v0_0 = timber.log.Timber.a;
        int v1_1 = this.p();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "tag(...)");
        int v3_9 = new Object[0];
        v0_0.v(v1_1).k("startProgram", v3_9);
        int v1_0 = com.yunke.live.YKLiveService.Companion;
        v1_0.getInstance().getImageHookManager().r(this);
        if (this.o()) {
            int v3_5 = v1_0.getInstance().getDirectorController().g();
            this.c = v3_5;
            if (v3_5 != 0) {
                boolean v6_1 = v3_5.c();
                if ((v6_1) && (v6_1.isRunning() == 1)) {
                    return;
                }
            }
            boolean v6_3 = new Object[0];
            v0_0.r("图层启动失败，结束任务", v6_3);
            v1_0.getInstance().stopCurrentLive();
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.BaseRenderManager$startProgram$1(0), 3, 0);
        }
        return;
    }

    public void j()
    {
        com.yunke.live.YKLiveService v0_0 = com.yunke.live.YKLiveService.Companion;
        v0_0.getInstance().getImageHookManager().r(0);
        timber.log.Timber$b v1_4 = this.c;
        if (v1_4 != null) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.lanso.BaseRenderManager$stopProgram$1$1(v1_4, 0), 3, 0);
        }
        this.c = 0;
        Object[] v2_0 = this.p();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "tag(...)");
        Object[] v2_2 = new Object[0];
        timber.log.Timber.a.v(v2_0).k("stopProgram", v2_2);
        v0_0.getInstance().stopTask(this.b);
        return;
    }

    public final java.util.List k()
    {
        return this.e;
    }

    public final com.yunke.live.business.director.lanso.YKLayerRenderWrapper l()
    {
        return this.c;
    }

    public final void m(com.yunke.live.business.director.lanso.YKLayerRenderWrapper p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "layerRenderWrapper");
        com.yunke.live.business.a v4_2 = p4.c();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
        com.yunke.live.business.director.lanso.paster.NewPasterLayerManager v0_1 = new com.yunke.live.business.director.lanso.paster.NewPasterLayerManager(v4_2, this.b.getTaskInfo(), this.e);
        this.h().a(v0_1);
        this.f = v0_1;
        return;
    }

    public boolean n(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        return 0;
    }

    public boolean o()
    {
        return 1;
    }

    public final String p()
    {
        return this.getClass().getSimpleName();
    }

    public void q()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.lansosdk.box.LSOLayerRender v1_2 = this.f;
        if (v1_2 != null) {
            com.lansosdk.box.LSOLayerRender v1_12 = v1_2.n();
            if ((v1_12 != null) && (v1_12.size() > 1)) {
                kotlin.collections.s.w(v1_12, new com.yunke.live.business.director.lanso.BaseRenderManager$a());
            }
        }
        com.lansosdk.box.LSOLayerRender v1_0 = this.f;
        if (v1_0 != null) {
            com.lansosdk.box.LSOLayerRender v1_1 = v1_0.n();
            if (v1_1 != null) {
                com.lansosdk.box.LSOLayerRender v1_3 = v1_1.iterator();
                while (v1_3.hasNext()) {
                    v0_1.add(((kotlin.Pair) v1_3.next()).getSecond());
                }
            }
        }
        v0_1.addAll(this.e);
        com.lansosdk.box.LSOLayerRender v1_5 = this.f;
        if (v1_5 != null) {
            com.lansosdk.box.LSOLayerRender v1_6 = v1_5.o();
            if ((v1_6 != null) && (v1_6.size() > 1)) {
                kotlin.collections.s.w(v1_6, new com.yunke.live.business.director.lanso.BaseRenderManager$b());
            }
        }
        com.lansosdk.box.LSOLayerRender v1_7 = this.f;
        if (v1_7 != null) {
            com.lansosdk.box.LSOLayerRender v1_8 = v1_7.o();
            if (v1_8 != null) {
                com.lansosdk.box.LSOLayerRender v1_9 = v1_8.iterator();
                while (v1_9.hasNext()) {
                    v0_1.add(((kotlin.Pair) v1_9.next()).getSecond());
                }
            }
        }
        com.lansosdk.box.LSOLayerRender v1_10 = this.c;
        if (v1_10 != null) {
            com.lansosdk.box.LSOLayerRender v1_11 = v1_10.c();
            if (v1_11 != null) {
                v1_11.setOnPlayerOutLayers(v0_1);
            }
        }
        com.yunke.live.business.director.lanso.YKLayerRenderWrapper v4_1 = this.c;
        if (v4_1 != null) {
            v4_1.g();
        }
        return;
    }
}
