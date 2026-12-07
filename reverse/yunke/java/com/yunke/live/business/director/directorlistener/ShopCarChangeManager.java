package com.yunke.live.business.director.directorlistener;
public final class ShopCarChangeManager extends com.yunke.live.business.director.directorlistener.a {
    public static final com.yunke.live.business.director.directorlistener.ShopCarChangeManager$Companion Companion;
    public boolean d;
    public final java.util.concurrent.atomic.AtomicBoolean e;
    public long f;
    public long g;
    public long h;
    public int i;
    public String j;
    public com.yunke.live.model.info.ByKeywordSnapshot k;
    public com.yunke.live.model.info.ByTimeSnapshot l;
    public com.yunke.live.model.info.ByMaterialSnapshot m;
    public kotlinx.coroutines.u1 n;
    public kotlinx.coroutines.u1 o;
    public kotlinx.coroutines.u1 p;

    static ShopCarChangeManager()
    {
        com.yunke.live.business.director.directorlistener.ShopCarChangeManager.Companion = new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$Companion(0);
        return;
    }

    public ShopCarChangeManager(com.yunke.api.live.model.LiveInfo p2, com.yunke.api.rpa.model.ShopCarRule p3, long p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "shopCarRule");
        super(p2, p3, p4);
        super.e = new java.util.concurrent.atomic.AtomicBoolean(0);
        super.i = -1;
        return;
    }

    public static final synthetic void h(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0)
    {
        p0.v();
        return;
    }

    public static final synthetic com.yunke.live.model.info.ByKeywordSnapshot i(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0)
    {
        return p0.k;
    }

    public static final synthetic com.yunke.live.model.info.ByMaterialSnapshot j(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0)
    {
        return p0.m;
    }

    public static final synthetic com.yunke.live.model.info.ByTimeSnapshot k(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0)
    {
        return p0.l;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean l(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0)
    {
        return p0.e;
    }

    public static final synthetic kotlinx.coroutines.u1 m(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0)
    {
        return p0.n;
    }

    public static final synthetic boolean n(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0)
    {
        return p0.d;
    }

    public static final synthetic void o(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0, int p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void p(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0, long p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void q(com.yunke.live.business.director.directorlistener.ShopCarChangeManager p0)
    {
        p0.z();
        return;
    }

    private final kotlin.Pair t(int p9, String p10)
    {
        if (p10 != null) {
            Object[] v10_7;
            int v1_9;
            int v1_7 = this.m;
            if (v1_7 == 0) {
                int v1_6 = this.f().getByMaterials();
                if (v1_6 == 0) {
                    v10_7 = 0;
                } else {
                    int v1_8 = v1_6.iterator();
                    while (v1_8.hasNext()) {
                        int v4_1 = v1_8.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.rpa.model.ShopCarByMaterial) v4_1).getMaterialId(), p10)) {
                        }
                        v10_7 = ((com.yunke.api.rpa.model.ShopCarByMaterial) v4_1);
                    }
                    v4_1 = 0;
                }
                v1_9 = 0;
            } else {
                int v1_11;
                int v1_10 = v1_7.getByMaterial();
                if (v1_10 == 0) {
                    v1_11 = 0;
                } else {
                    v1_11 = v1_10.getMaterialId();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_11, p10)) {
                } else {
                    Object[] v10_9 = this.m;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_9);
                    v1_9 = v10_9.getShowTimestamp();
                    Object[] v10_10 = this.m;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_10);
                    v10_7 = v10_10.getByMaterial();
                }
            }
            if ((v10_7 != null) && (!v10_7.getProductIndexList().isEmpty())) {
                String v0_1 = v10_7.getProductIndexList();
                int v3_2 = v0_1.size();
                long v5_6 = 0;
                while (v5_6 < v3_2) {
                    if (((Number) v0_1.get(v5_6)).intValue() != p9) {
                        v5_6++;
                    }
                    if (v5_6 != -1) {
                        if ((System.currentTimeMillis() - v1_9) <= this.x()) {
                            Object[] v10_11 = new Object[0];
                            timber.log.Timber.a.a("和当前商品相同，不需要切换", v10_11);
                            return kotlin.f.a(Integer.valueOf(p9), Boolean.FALSE);
                        } else {
                            int v1_17 = ((Number) v10_7.getProductIndexList().get(((v5_6 + 1) % v10_7.getProductIndexList().size()))).intValue();
                            this.m = new com.yunke.live.model.info.ByMaterialSnapshot(v10_7, v1_17, System.currentTimeMillis());
                            Object[] v10_2 = new StringBuilder();
                            v10_2.append("和当前商品");
                            v10_2.append(p9);
                            v10_2.append(" 相同，已展示一段时间, 切换下一个: ");
                            v10_2.append(v1_17);
                            Object[] v10_3 = new Object[0];
                            timber.log.Timber.a.a(v10_2.toString(), v10_3);
                            return kotlin.f.a(Integer.valueOf(v1_17), Boolean.TRUE);
                        }
                    } else {
                        int v1_4 = ((Number) kotlin.collections.CollectionsKt___CollectionsKt.c0(v10_7.getProductIndexList())).intValue();
                        this.m = new com.yunke.live.model.info.ByMaterialSnapshot(v10_7, v1_4, System.currentTimeMillis());
                        Object[] v10_5 = new StringBuilder();
                        v10_5.append("和当前商品");
                        v10_5.append(p9);
                        v10_5.append(" 不同，切换到:");
                        v10_5.append(v1_4);
                        Object[] v10_6 = new Object[0];
                        timber.log.Timber.a.a(v10_5.toString(), v10_6);
                        return kotlin.f.a(Integer.valueOf(v1_4), Boolean.TRUE);
                    }
                }
                v5_6 = -1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final kotlin.Pair u()
    {
        int v0_5 = this.f().getByTime();
        if ((v0_5 != 0) && (!v0_5.isEmpty())) {
            com.yunke.live.model.info.ByTimeSnapshot v2_1 = (System.currentTimeMillis() - this.e());
            int v0_4 = this.l;
            if (v0_4 != 0) {
                if ((v0_4.getByTime().getStartTime() > v2_1) || (v2_1 >= v0_4.getByTime().getEndTime())) {
                    this.l = 0;
                } else {
                    if ((System.currentTimeMillis() - v0_4.getShowTimestamp()) <= this.x()) {
                        return kotlin.f.a(Integer.valueOf(v0_4.getCurrentIndex()), Boolean.FALSE);
                    } else {
                        v0_4.getByTime().increaseIndex();
                        Integer v1_10 = v0_4.getByTime().getCurrentIndex();
                        com.yunke.live.model.info.ByTimeSnapshot v2_4 = Integer.valueOf(v1_10);
                        this.l = new com.yunke.live.model.info.ByTimeSnapshot(v0_4.getByTime(), v1_10, System.currentTimeMillis());
                        int v0_2 = new StringBuilder();
                        v0_2.append("定时，取下一个：");
                        v0_2.append(v2_4);
                        Integer v1_2 = new Object[0];
                        timber.log.Timber.a.a(v0_2.toString(), v1_2);
                        return kotlin.f.a(v2_4, Boolean.TRUE);
                    }
                }
            }
            int v0_7 = this.f().getByTime();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
            int v0_8 = v0_7.iterator();
            while (v0_8.hasNext()) {
                com.yunke.api.rpa.model.ShopCarByTime v4_8 = v0_8.next();
                long v5_1 = ((com.yunke.api.rpa.model.ShopCarByTime) v4_8);
                if ((v5_1.getStartTime() <= v2_1) && (v2_1 < v5_1.getEndTime())) {
                }
                com.yunke.api.rpa.model.ShopCarByTime v4_9 = ((com.yunke.api.rpa.model.ShopCarByTime) v4_8);
                if (v4_9 != null) {
                    v4_9.increaseIndex();
                    int v0_9 = v4_9.getCurrentIndex();
                    Integer v1_4 = Integer.valueOf(v0_9);
                    this.l = new com.yunke.live.model.info.ByTimeSnapshot(v4_9, v0_9, System.currentTimeMillis());
                    return kotlin.f.a(v1_4, Boolean.TRUE);
                }
            }
            v4_8 = 0;
        }
        return 0;
    }

    private final void v()
    {
        if (this.d) {
            if (com.yunke.rpa.YKRpaService.Companion.getInstance().isLiving()) {
                if (!this.y()) {
                    int v0_4 = this.u();
                    if (v0_4 == 0) {
                        int v0_6 = this.t(this.i, this.j);
                        if ((v0_6 != 0) && ((((Number) v0_6.getFirst()).intValue() != this.i) || (((Boolean) v0_6.getSecond()).booleanValue()))) {
                            int v0_10 = ((Number) v0_6.getFirst()).intValue();
                            String v3_4 = new StringBuilder();
                            v3_4.append("根据素材切换商品：");
                            v3_4.append(v0_10);
                            long v4_1 = new Object[0];
                            timber.log.Timber.a.a(v3_4.toString(), v4_1);
                            if (((System.currentTimeMillis() - this.f) >= this.x()) && ((System.currentTimeMillis() - this.g) >= this.x())) {
                                this.r(v0_10, 0);
                            }
                        }
                    } else {
                        if ((((Number) v0_4.getFirst()).intValue() != this.i) || (((Boolean) v0_4.getSecond()).booleanValue())) {
                            int v0_15 = ((Number) v0_4.getFirst()).intValue();
                            String v3_8 = new StringBuilder();
                            v3_8.append("定时切换商品：");
                            v3_8.append(v0_15);
                            int v1_7 = new Object[0];
                            timber.log.Timber.a.a(v3_8.toString(), v1_7);
                            if (((System.currentTimeMillis() - this.f) >= this.x()) && ((System.currentTimeMillis() - this.g) >= this.x())) {
                                this.r(v0_15, 1);
                                return;
                            }
                        }
                    }
                } else {
                    int v0_2 = new Object[0];
                    timber.log.Timber.a.a("关键词规则展示中", v0_2);
                    return;
                }
            } else {
                int v0_3 = new Object[0];
                timber.log.Timber.a.a("未开播，暂不切商品", v0_3);
                return;
            }
        }
        return;
    }

    private final long w()
    {
        long v0_1;
        this = com.yunke.api.live.LiveConfig.a;
        if ((System.currentTimeMillis() - this.v()) >= 180000) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return this.C0(v0_1);
    }

    private final long x()
    {
        long v0_1;
        this = com.yunke.api.live.LiveConfig.a;
        if ((System.currentTimeMillis() - this.v()) >= 180000) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return this.C0(v0_1);
    }

    private final boolean y()
    {
        int v0_0 = this.k;
        if (v0_0 != 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if ((System.currentTimeMillis() - v0_0.getShowTimestamp()) <= this.w()) {
                return 1;
            } else {
                this.k = 0;
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final void z()
    {
        int v1_1 = new Object[0];
        timber.log.Timber.a.a("startDurationTimer", v1_1);
        kotlinx.coroutines.u1 v0_2 = this.n;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        this.n = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$startDurationTimer$1(this, 0), 3, 0);
        return;
    }

    public final void A()
    {
        kotlinx.coroutines.u1 v0_0 = this.o;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.o = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$1(this, 0), 3, 0);
        kotlinx.coroutines.u1 v0_2 = this.p;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        this.p = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.live.business.director.directorlistener.ShopCarChangeManager$subscribeLiveState$2(this, 0), 3, 0);
        return;
    }

    public void a()
    {
        this.d = 1;
        String v1_1 = this.f();
        Object[] v2_3 = new StringBuilder();
        v2_3.append("shopCarRule=");
        v2_3.append(v1_1);
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.a(v2_3.toString(), v2_1);
        this.A();
        return;
    }

    public void b(com.yunke.live.business.b p3, com.yunke.live.model.info.ProgramInfo p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "programManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "programInfo");
        if (((p3 instanceof f3.a)) || (((p3 instanceof i3.a)) || (((p3 instanceof h3.a)) || (((p3 instanceof g3.a)) || (((p3 instanceof com.yunke.live.business.director.lanso.directplay.a)) || ((p3 instanceof com.yunke.live.business.director.studio.StudioDirectorManager))))))) {
            long v3_6;
            long v3_2 = p4.getData();
            if (!(v3_2 instanceof com.yunke.api.live.model.VideoInfo)) {
                if (!(v3_2 instanceof com.yunke.api.live.model.AudioInfo)) {
                    return;
                } else {
                    v3_6 = ((com.yunke.api.live.model.AudioInfo) p4.getData()).getId();
                }
            } else {
                v3_6 = ((com.yunke.api.live.model.VideoInfo) p4.getData()).getId();
            }
            long v0_6 = new StringBuilder();
            v0_6.append("当前播放素材：");
            v0_6.append(v3_6);
            Object[] v1_2 = new Object[0];
            timber.log.Timber.a.a(v0_6.toString(), v1_2);
            this.j = v3_6;
            if ((this.d) && ((com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) && (this.d().getTaskInfo().getRemainStopTime() > 60000))) {
                this.v();
            }
        }
        return;
    }

    public void c()
    {
        int v2_0 = new Object[0];
        timber.log.Timber.a.a("onShowStop", v2_0);
        this.d = 0;
        kotlinx.coroutines.u1 v0_3 = this.n;
        if (v0_3 != null) {
            kotlinx.coroutines.u1$a.b(v0_3, 0, 1, 0);
        }
        this.n = 0;
        kotlinx.coroutines.u1 v0_1 = this.o;
        if (v0_1 != null) {
            kotlinx.coroutines.u1$a.b(v0_1, 0, 1, 0);
        }
        this.o = 0;
        kotlinx.coroutines.u1 v0_2 = this.p;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        this.p = 0;
        return;
    }

    public boolean g(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "text");
        String v7_4 = this.s(p7, this.i);
        if (v7_4 != null) {
            if ((((Number) v7_4.getFirst()).intValue() != this.i) || (((Boolean) v7_4.getSecond()).booleanValue())) {
                String v7_3 = ((Number) v7_4.getFirst()).intValue();
                timber.log.Timber$a v1_4 = timber.log.Timber.a;
                long v2_2 = new StringBuilder();
                v2_2.append("根据关键词切换商品：");
                v2_2.append(v7_3);
                Object[] v3_1 = new Object[0];
                v1_4.a(v2_2.toString(), v3_1);
                if ((System.currentTimeMillis() - this.h) >= 15000) {
                    this.r(v7_3, 2);
                    return 1;
                } else {
                    int v6_2 = new Object[0];
                    v1_4.a("关键词 添加太频繁了", v6_2);
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void r(int p17, int p18)
    {
        if (this.d().getTaskInfo().getRemainStopTime() >= 60000) {
            if ((System.currentTimeMillis() - this.f) > 300000) {
                this.e.set(0);
            }
            if (com.yunke.rpa.YKRpaService.Companion.getInstance().isLiving()) {
                if (this.f == 0) {
                    this.f = System.currentTimeMillis();
                }
                if ((this.d().getTaskInfo().getLivePlatform() != com.yunke.api.live.model.LivePlatform.CUSTOM) && (this.e.compareAndSet(0, 1))) {
                    com.yunke.rpa.business.newinteraction.model.InteractionTask v3_7 = new StringBuilder();
                    v3_7.append("添加切换商品：");
                    v3_7.append(p17);
                    Object[] v2_1 = new Object[0];
                    timber.log.Timber.a.a(v3_7.toString(), v2_1);
                    this.g = System.currentTimeMillis();
                    if (p18 == 2) {
                        this.h = System.currentTimeMillis();
                    }
                    com.yunke.rpa.business.newinteraction.model.ChangeGoods v13 = new com.yunke.rpa.business.newinteraction.model.ChangeGoods;
                    v13(this.f().getType(), p17, p18, 0, 8, 0);
                    com.yunke.rpa.business.newinteraction.model.InteractionTask v3_11 = new com.yunke.rpa.business.newinteraction.model.InteractionTask(0, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.GOODS_CHANGE, 0, 0, 9223372036854775807, 0, 0, v13, 109, 0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_11, "interactionTask");
                    com.yunke.rpa.business.newinteraction.b.a.setValue(v3_11);
                }
                return;
            } else {
                com.yunke.rpa.business.newinteraction.model.RPAInteractionType v1_21 = new Object[0];
                timber.log.Timber.a.a("未开播，暂不切商品", v1_21);
                return;
            }
        } else {
            com.yunke.rpa.business.newinteraction.model.RPAInteractionType v1_0 = new Object[0];
            timber.log.Timber.a.a("直播快结束，不切换", v1_0);
            return;
        }
    }

    public final kotlin.Pair s(String p9, int p10)
    {
        Object[] v0_13 = this.f().getByKeywords();
        if ((v0_13 != null) && (!v0_13.isEmpty())) {
            Object[] v0_3 = this.f().getByKeywords();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            Object[] v0_6 = v0_3.iterator();
            while (v0_6.hasNext()) {
                com.yunke.api.rpa.model.ShopCarByKeyword v2_1 = v0_6.next();
                com.yunke.live.model.info.ByKeywordSnapshot v4_8 = ((com.yunke.api.rpa.model.ShopCarByKeyword) v2_1);
                if (!v4_8.getProductIndexList().isEmpty()) {
                    com.yunke.live.model.info.ByKeywordSnapshot v4_10 = v4_8.getKeywords().iterator();
                    while (v4_10.hasNext()) {
                        int v5_3 = v4_10.next();
                        long v6_6 = ((String) v5_3);
                        if ((!kotlin.text.StringsKt__StringsKt.W(v6_6)) && (kotlin.text.StringsKt__StringsKt.I(p9, v6_6, 0))) {
                        }
                        if (v5_3 != 0) {
                        }
                    }
                    v5_3 = 0;
                }
                com.yunke.api.rpa.model.ShopCarByKeyword v2_2 = ((com.yunke.api.rpa.model.ShopCarByKeyword) v2_1);
                if (v2_2 != null) {
                    Object v9_16 = this.k;
                    if (v9_16 == null) {
                        Object v9_18 = kotlin.collections.CollectionsKt___CollectionsKt.c0(v2_2.getProductIndexList());
                        Object[] v0_14 = System.currentTimeMillis();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_18);
                        this.k = new com.yunke.live.model.info.ByKeywordSnapshot(v2_2, ((Number) v9_18).intValue(), v0_14);
                        return kotlin.f.a(v9_18, Boolean.TRUE);
                    } else {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_16.getByKeyword(), v2_2)) {
                            Object v9_20 = kotlin.collections.CollectionsKt___CollectionsKt.c0(v2_2.getProductIndexList());
                            Object[] v0_18 = System.currentTimeMillis();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v9_20);
                            this.k = new com.yunke.live.model.info.ByKeywordSnapshot(v2_2, ((Number) v9_20).intValue(), v0_18);
                            return kotlin.f.a(v9_20, Boolean.TRUE);
                        } else {
                            Object[] v0_19 = v2_2.getProductIndexList();
                            int v1_1 = v0_19.size();
                            com.yunke.live.model.info.ByKeywordSnapshot v4_0 = 0;
                            while (v4_0 < v1_1) {
                                if (((Number) v0_19.get(v4_0)).intValue() != p10) {
                                    v4_0++;
                                }
                                if (v4_0 != -1) {
                                    if ((System.currentTimeMillis() - v9_16.getShowTimestamp()) <= this.w()) {
                                        Object v9_3 = new StringBuilder();
                                        v9_3.append("继续展示：");
                                        v9_3.append(p10);
                                        Object[] v0_5 = new Object[0];
                                        timber.log.Timber.a.a(v9_3.toString(), v0_5);
                                        return kotlin.f.a(Integer.valueOf(p10), Boolean.FALSE);
                                    } else {
                                        Object v9_9;
                                        if (v2_2.getProductIndexList().size() != 1) {
                                            v9_9 = kotlin.random.Random.Default.nextInt(v2_2.getProductIndexList().size());
                                        } else {
                                            v9_9 = 0;
                                        }
                                        Object v9_10 = v2_2.getProductIndexList().get(v9_9);
                                        Object[] v0_7 = System.currentTimeMillis();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_10);
                                        this.k = new com.yunke.live.model.info.ByKeywordSnapshot(v2_2, ((Number) v9_10).intValue(), v0_7);
                                        String v10_8 = new StringBuilder();
                                        v10_8.append("已展示一段时间,下一个：");
                                        v10_8.append(v9_10);
                                        Object[] v0_9 = new Object[0];
                                        timber.log.Timber.a.a(v10_8.toString(), v0_9);
                                        return kotlin.f.a(v9_10, Boolean.TRUE);
                                    }
                                } else {
                                    Object v9_14;
                                    if (v2_2.getProductIndexList().size() != 1) {
                                        v9_14 = kotlin.random.Random.Default.nextInt(v2_2.getProductIndexList().size());
                                    } else {
                                        v9_14 = 0;
                                    }
                                    Object v9_15 = v2_2.getProductIndexList().get(v9_14);
                                    Object[] v0_10 = System.currentTimeMillis();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v9_15);
                                    this.k = new com.yunke.live.model.info.ByKeywordSnapshot(v2_2, ((Number) v9_15).intValue(), v0_10);
                                    String v10_17 = new StringBuilder();
                                    v10_17.append("取关键词第一个：");
                                    v10_17.append(v9_15);
                                    Object[] v0_12 = new Object[0];
                                    timber.log.Timber.a.a(v10_17.toString(), v0_12);
                                    return kotlin.f.a(v9_15, Boolean.TRUE);
                                }
                            }
                            v4_0 = -1;
                        }
                    }
                }
            }
            v2_1 = 0;
        }
        return 0;
    }
}
