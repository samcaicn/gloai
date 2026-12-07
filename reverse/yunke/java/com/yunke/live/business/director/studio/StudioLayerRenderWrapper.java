package com.yunke.live.business.director.studio;
public final class StudioLayerRenderWrapper {
    public static final com.yunke.live.business.director.studio.StudioLayerRenderWrapper$Companion Companion;
    public final android.content.Context a;
    public com.lansosdk.box.LSOLayerRender b;
    public boolean c;
    public com.yunke.api.live.model.RenderFormat d;
    public boolean e;
    public final kotlinx.coroutines.sync.a f;
    public long g;

    static StudioLayerRenderWrapper()
    {
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper.Companion = new com.yunke.live.business.director.studio.StudioLayerRenderWrapper$Companion(0);
        return;
    }

    public StudioLayerRenderWrapper(android.content.Context p2, com.yunke.api.live.model.RenderFormat p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "initialRenderFormat");
        this.a = p2;
        this.d = p3;
        this.f = kotlinx.coroutines.sync.MutexKt.b(0, 1, 0);
        this.e();
        return;
    }

    public static synthetic void a(int p0)
    {
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper.f(p0);
        return;
    }

    public static synthetic void b(com.yunke.live.business.director.studio.StudioLayerRenderWrapper p0, com.yunke.api.live.model.RenderFormat p1, com.LanSongSDK.box.LSODataFormatType p2, byte[] p3, int p4, int p5, long p6)
    {
        com.yunke.live.business.director.studio.StudioLayerRenderWrapper.k(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final void f(int p3)
    {
        timber.log.Timber$b v0_1 = timber.log.Timber.a.v("LanSoPlayer");
        Object[] v1_4 = new StringBuilder();
        v1_4.append("onLanSongSDKError:");
        v1_4.append(p3);
        Object[] v1_2 = new Object[0];
        v0_1.d(v1_4.toString(), v1_2);
        return;
    }

    public static final void k(com.yunke.live.business.director.studio.StudioLayerRenderWrapper p4, com.yunke.api.live.model.RenderFormat p5, com.LanSongSDK.box.LSODataFormatType p6, byte[] p7, int p8, int p9, long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$renderFormat");
        com.yunke.live.business.avsync.h.a.f();
        String v0_7 = (p4.g + 1);
        p4.g = v0_7;
        if ((v0_7 % ((long) 150)) == 0) {
            com.yunke.live.business.avsync.AvSyncLog.a.n("DATA_BUF_ID", new kotlin.Pair[] {kotlin.f.a("hash", Integer.valueOf(System.identityHashCode(p7))), kotlin.f.a("size", Integer.valueOf(p7.length))}));
        }
        com.yunke.live.YKLiveService.Companion.getInstance().getImageHookManager().s(p7, p8, p9);
        com.yunke.live.business.hook.image.e.a.a(p7, p8, p9);
        com.yunke.api.live.model.FrameDataFormatType v6_7 = p5.getFormatType();
        kotlin.jvm.internal.Intrinsics.checkNotNull(p7);
        com.yunke.live.business.probe.LiveProbeController.a.j(v6_7, p7, p8, p9, p10);
        return;
    }

    public final com.lansosdk.box.LSOLayerRender c()
    {
        return this.b;
    }

    public final com.yunke.api.live.model.RenderFormat d()
    {
        return this.d;
    }

    public final void e()
    {
        com.yunke.live.business.director.studio.b v1_3 = new Object[0];
        timber.log.Timber.a.a("initRender", v1_3);
        com.yunke.api.live.model.RenderFormat v0_1 = new com.lansosdk.box.LSOLayerRender(this.a, this.d.getCompWith(), this.d.getCompHeight());
        this.b = v0_1;
        v0_1.setOnLanSongSDKErrorListener(new com.yunke.live.business.director.studio.b());
        this.j(this.d);
        return;
    }

    public final void g()
    {
        if (this.c) {
            com.yunke.live.business.avsync.h.a.i();
            com.lansosdk.box.LSOLayerRender v1_1 = this.b;
            if (v1_1 != null) {
                v1_1.requestRender();
            }
        }
        return;
    }

    public final Object h(kotlin.coroutines.c p21)
    {
        timber.log.Timber$a v2_1;
        if (!(p21 instanceof com.yunke.live.business.director.studio.StudioLayerRenderWrapper$startRender$1)) {
            v2_1 = new com.yunke.live.business.director.studio.StudioLayerRenderWrapper$startRender$1(this, p21);
        } else {
            v2_1 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper$startRender$1) p21);
            timber.log.Timber$a v3_4 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper$startRender$1) p21).label;
            if ((v3_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper$startRender$1) p21).label = (v3_4 - -2147483648);
            }
        }
        timber.log.Timber$b v0_7;
        timber.log.Timber$a v8_1;
        timber.log.Timber$a v4_0;
        timber.log.Timber$a v3_2;
        timber.log.Timber$a v4_3;
        timber.log.Timber$b v0_1;
        timber.log.Timber$b v0_19;
        timber.log.Timber$a v1_4;
        String v5_0;
        timber.log.Timber$a v2_3;
        timber.log.Timber$a v1_3 = v2_1.result;
        timber.log.Timber$a v3_1 = kotlin.coroutines.intrinsics.a.e();
        timber.log.Timber$a v4_4 = v2_1.label;
        String v10_0 = 1;
        int v12 = 0;
        try {
            if (v4_4 == null) {
                kotlin.e.b(v1_3);
                v1_4 = this.f;
                v2_1.L$0 = this;
                v2_1.L$1 = v1_4;
                v2_1.label = 1;
                if (v1_4.lock(0, v2_1) != v3_1) {
                    v4_3 = this;
                    if (!v4_3.e) {
                        if (!v4_3.c) {
                            v4_3.e = 1;
                            v0_7 = v4_3.b;
                            if (v0_7 == null) {
                                v0_19 = 0;
                                if (v0_19 == null) {
                                    Object[] v7_1 = new Object[0];
                                    timber.log.Timber.a.v("LanSoPlayer").d("LayerRender is null", v7_1);
                                    v4_3.c = 0;
                                }
                                v3_2 = v1_4;
                                v2_3 = v4_3;
                                try {
                                    v2_3.e = 0;
                                    v10_0 = v2_3.c;
                                    v1_4 = v3_2;
                                } catch (timber.log.Timber$b v0_27) {
                                    v1_4 = v3_2;
                                    v4_0 = v1_4;
                                }
                                v4_0 = v1_4;
                                timber.log.Timber$b v0_28 = d4.a.a(v10_0);
                                v4_0.unlock(0);
                                return v0_28;
                            } else {
                                if (!v0_7.isRunning()) {
                                    v4_3.c = v0_7.start();
                                    boolean v9_8 = timber.log.Timber.a.v("LanSoPlayer");
                                    String v10_5 = v4_3.c;
                                    Object[] v14_5 = new StringBuilder();
                                    v14_5.append("layerRender start: ");
                                    v14_5.append(v10_5);
                                    Object[] v14_6 = new Object[0];
                                    v9_8.r(v14_5.toString(), v14_6);
                                    if (v4_3.c) {
                                        v0_19 = kotlin.l.a;
                                    } else {
                                        v2_1.L$0 = v4_3;
                                        v2_1.L$1 = v1_4;
                                        v2_1.L$2 = v0_7;
                                        v2_1.label = 3;
                                        if (kotlinx.coroutines.DelayKt.b(500, v2_1) != v3_1) {
                                            v8_1 = v4_3;
                                            v4_3 = v1_4;
                                            v8_1.c = v0_7.isRunning();
                                            timber.log.Timber$a v1_2 = timber.log.Timber.a;
                                            boolean v9_0 = v1_2.v("LanSoPlayer");
                                            String v10_1 = v8_1.c;
                                            Object[] v14_1 = new StringBuilder();
                                            v14_1.append("layerRender start after delay: ");
                                            v14_1.append(v10_1);
                                            Object[] v14_2 = new Object[0];
                                            v9_0.r(v14_1.toString(), v14_2);
                                            if (!v8_1.c) {
                                                v8_1.c = v0_7.start();
                                                timber.log.Timber$b v0_9 = v1_2.v("LanSoPlayer");
                                                boolean v9_2 = v8_1.c;
                                                String v10_4 = new StringBuilder();
                                                v10_4.append("layerRender start: ");
                                                v10_4.append(v9_2);
                                                boolean v9_3 = new Object[0];
                                                v0_9.r(v10_4.toString(), v9_3);
                                            }
                                            if (!v8_1.c) {
                                                String v5_4 = new Object[0];
                                                v1_2.v("LanSoPlayer").d("LayerRender start failed, restart...", v5_4);
                                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.director.studio.StudioLayerRenderWrapper$startRender$2$1$1(0), 3, 0);
                                                v2_1.L$0 = v8_1;
                                                v2_1.L$1 = v4_3;
                                                v2_1.L$2 = 0;
                                                v2_1.label = 4;
                                                if (v8_1.i(v2_1) == v3_1) {
                                                    return v3_1;
                                                }
                                            }
                                            v1_4 = v4_3;
                                            v4_3 = v8_1;
                                        }
                                    }
                                } else {
                                    Object[] v7_3 = new Object[0];
                                    timber.log.Timber.a.v("LanSoPlayer").r("LayerRender is already running", v7_3);
                                    v4_3.c = 1;
                                    v4_3.e = 0;
                                }
                            }
                        } else {
                            timber.log.Timber$a v3_5 = new Object[0];
                            timber.log.Timber.a.v("LanSoPlayer").a("LayerRender is already started", v3_5);
                        }
                    } else {
                        Object[] v6_0 = new Object[0];
                        timber.log.Timber.a.v("LanSoPlayer").r("LayerRender is already starting, wait...", v6_0);
                        v5_0 = v4_3;
                        v4_0 = v1_4;
                        if ((!v5_0.e) || (v12 >= 50)) {
                            v10_0 = v5_0.c;
                            v0_28 = d4.a.a(v10_0);
                            v4_0.unlock(0);
                            return v0_28;
                        } else {
                            v2_1.L$0 = v5_0;
                            v2_1.L$1 = v4_0;
                            v2_1.I$0 = v12;
                            v2_1.label = 2;
                            if (kotlinx.coroutines.DelayKt.b(100, v2_1) != v3_1) {
                                v0_1 = v12;
                                v12 = (v0_1 + 1);
                            } else {
                                return v3_1;
                            }
                        }
                    }
                }
            } else {
                if (v4_4 == 1) {
                    timber.log.Timber$b v0_30 = ((kotlinx.coroutines.sync.a) v2_1.L$1);
                    v4_3 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper) v2_1.L$0);
                    kotlin.e.b(v1_3);
                    v1_4 = v0_30;
                } else {
                    if (v4_4 == 2) {
                        v0_1 = v2_1.I$0;
                        v4_0 = ((kotlinx.coroutines.sync.a) v2_1.L$1);
                        v5_0 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper) v2_1.L$0);
                        kotlin.e.b(v1_3);
                    } else {
                        if (v4_4 == 3) {
                            v0_7 = ((com.lansosdk.box.LSOLayerRender) v2_1.L$2);
                            v4_3 = ((kotlinx.coroutines.sync.a) v2_1.L$1);
                            v8_1 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper) v2_1.L$0);
                            kotlin.e.b(v1_3);
                        } else {
                            if (v4_4 == 4) {
                                timber.log.Timber$a v4_6 = ((kotlinx.coroutines.sync.a) v2_1.L$1);
                                String v5_3 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper) v2_1.L$0);
                                try {
                                    kotlin.e.b(v1_3);
                                    v1_4 = v4_6;
                                    v4_3 = v5_3;
                                } catch (timber.log.Timber$b v0_12) {
                                    timber.log.Timber$a v8_3 = new Object[0];
                                    timber.log.Timber.a.v("LanSoPlayer").f(v0_12, "Exception during layerRender start", v8_3);
                                    v5_3.c = 0;
                                    v2_1.L$0 = v5_3;
                                    v2_1.L$1 = v4_3;
                                    v2_1.L$2 = 0;
                                    v2_1.label = 5;
                                    if (v5_3.i(v2_1) != v3_1) {
                                        v3_2 = v4_3;
                                        v2_3 = v5_3;
                                    }
                                }
                            } else {
                                if (v4_4 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    v3_2 = ((kotlinx.coroutines.sync.a) v2_1.L$1);
                                    v2_3 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper) v2_1.L$0);
                                    try {
                                        kotlin.e.b(v1_3);
                                    } catch (timber.log.Timber$b v0_11) {
                                        v8_1 = v2_3;
                                        v1_4 = v3_2;
                                        v8_1.e = 0;
                                        throw v0_11;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (timber.log.Timber$b v0_27) {
        } catch (timber.log.Timber$b v0_27) {
        } catch (timber.log.Timber$b v0_12) {
            v5_3 = v8_1;
        } catch (timber.log.Timber$b v0_11) {
            v1_4 = v4_3;
        } catch (timber.log.Timber$b v0_11) {
            v3_2 = v4_3;
            v2_3 = v5_3;
        } catch (timber.log.Timber$b v0_12) {
            v5_3 = v4_3;
            v4_3 = v1_4;
        } catch (timber.log.Timber$b v0_11) {
            v3_2 = v1_4;
            v2_3 = v4_3;
        }
        v4_0.unlock(0);
        throw v0_27;
    }

    public final Object i(kotlin.coroutines.c p8)
    {
        timber.log.Timber$b v1_1;
        if (!(p8 instanceof com.yunke.live.business.director.studio.StudioLayerRenderWrapper$stopRender$1)) {
            v1_1 = new com.yunke.live.business.director.studio.StudioLayerRenderWrapper$stopRender$1(this, p8);
        } else {
            v1_1 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper$stopRender$1) p8);
            String v2_3 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper$stopRender$1) p8).label;
            if ((v2_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper$stopRender$1) p8).label = (v2_3 - -2147483648);
            }
        }
        String v8_2;
        String v8_1 = v1_1.result;
        String v2_1 = kotlin.coroutines.intrinsics.a.e();
        Object[] v3_0 = v1_1.label;
        if (v3_0 == null) {
            kotlin.e.b(v8_1);
            v8_2 = this.f;
            v1_1.L$0 = this;
            v1_1.L$1 = v8_2;
            v1_1.label = 1;
            if (v8_2.lock(0, v1_1) == v2_1) {
                return v2_1;
            }
        } else {
            if (v3_0 != 1) {
                kotlin.l v7_1 = new IllegalStateException;
                v7_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_1;
            } else {
                kotlin.l v7_3 = ((kotlinx.coroutines.sync.a) v1_1.L$1);
                timber.log.Timber$b v1_5 = ((com.yunke.live.business.director.studio.StudioLayerRenderWrapper) v1_1.L$0);
                kotlin.e.b(v8_1);
                v8_2 = v7_3;
                this = v1_5;
            }
        }
        try {
            timber.log.Timber$b v1_6 = timber.log.Timber.a;
            Object[] v6 = new Object[0];
            v1_6.v("LanSoPlayer").a("stopRender called", v6);
            this.e = 0;
            this.c = 0;
            String v2_4 = this.b;
            try {
                if ((v2_4 != null) && (v2_4.isRunning())) {
                    v2_4.release();
                    Object[] v3_5 = new Object[0];
                    v1_6.v("LanSoPlayer").a("LayerRender released", v3_5);
                }
            } catch (timber.log.Timber$b v1_7) {
                Object[] v3_4 = new Object[0];
                timber.log.Timber.a.v("LanSoPlayer").f(v1_7, "Error during layerRender release", v3_4);
            }
            this.b = 0;
            v8_2.unlock(0);
            return kotlin.l.a;
        } catch (kotlin.l v7_4) {
            v8_2.unlock(0);
            throw v7_4;
        }
    }

    public final void j(com.yunke.api.live.model.RenderFormat p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "renderFormat");
        com.LanSongSDK.box.LSODataFormatType v1_5 = new StringBuilder();
        v1_5.append("updateOutputFormat：");
        v1_5.append(p5);
        com.LanSongSDK.box.LSODataSizeType v2_1 = new Object[0];
        timber.log.Timber.a.a(v1_5.toString(), v2_1);
        com.lansosdk.box.LSOLayerRender v0_1 = this.d;
        this.d = p5;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, p5)) {
            com.yunke.live.business.probe.LiveProbeController.a.p(v0_1, p5);
        }
        com.lansosdk.box.LSOLayerRender v0_3 = this.b;
        if (v0_3 != null) {
            v0_3.setOnPlayerDataOutListener(com.yunke.live.business.director.lanso.a.b(p5.getFormatType()), com.yunke.live.business.director.lanso.a.a(p5.getDataSizeType()), new com.yunke.live.business.director.studio.c(this, p5));
        }
        return;
    }
}
