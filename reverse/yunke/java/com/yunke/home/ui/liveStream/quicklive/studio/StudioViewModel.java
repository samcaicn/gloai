package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final com.yunke.home.data.HBXDataRepository c;
    public final kotlinx.coroutines.flow.q d;
    public final kotlinx.coroutines.flow.y e;
    public final com.android.lib.base.utils.common.SingleLiveData f;
    public final androidx.lifecycle.LiveData g;
    public final kotlinx.coroutines.flow.q h;
    public final kotlinx.coroutines.flow.y i;
    public final kotlinx.coroutines.flow.q j;
    public final kotlinx.coroutines.flow.y k;
    public final kotlinx.coroutines.flow.q l;
    public final kotlinx.coroutines.flow.y m;
    public final com.android.lib.base.utils.common.SingleLiveData n;
    public final com.android.lib.base.utils.common.SingleLiveData o;
    public final kotlinx.coroutines.flow.q p;
    public final kotlinx.coroutines.flow.y q;
    public final com.android.lib.base.utils.common.SingleLiveData r;
    public final androidx.lifecycle.MutableLiveData s;
    public final androidx.lifecycle.LiveData t;

    public StudioViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$studioRepository$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$localTaskFileRepository$2.INSTANCE);
        this.c = new com.yunke.home.data.HBXDataRepository();
        androidx.lifecycle.MutableLiveData v0_4 = kotlinx.coroutines.flow.z.a(new java.util.ArrayList());
        this.d = v0_4;
        this.e = kotlinx.coroutines.flow.e.b(v0_4);
        androidx.lifecycle.MutableLiveData v0_7 = new com.android.lib.base.utils.common.SingleLiveData();
        this.f = v0_7;
        this.g = v0_7;
        androidx.lifecycle.MutableLiveData v0_9 = kotlinx.coroutines.flow.z.a(0);
        this.h = v0_9;
        this.i = kotlinx.coroutines.flow.e.b(v0_9);
        androidx.lifecycle.MutableLiveData v0_14 = kotlinx.coroutines.flow.z.a(Integer.valueOf(1080));
        this.j = v0_14;
        this.k = kotlinx.coroutines.flow.e.b(v0_14);
        androidx.lifecycle.MutableLiveData v0_18 = kotlinx.coroutines.flow.z.a(Integer.valueOf(1920));
        this.l = v0_18;
        this.m = kotlinx.coroutines.flow.e.b(v0_18);
        this.n = new com.android.lib.base.utils.common.SingleLiveData();
        this.o = new com.android.lib.base.utils.common.SingleLiveData();
        androidx.lifecycle.MutableLiveData v0_26 = kotlinx.coroutines.flow.z.a(Boolean.FALSE);
        this.p = v0_26;
        this.q = kotlinx.coroutines.flow.e.b(v0_26);
        this.r = new com.android.lib.base.utils.common.SingleLiveData();
        androidx.lifecycle.MutableLiveData v0_31 = new androidx.lifecycle.MutableLiveData();
        this.s = v0_31;
        this.t = v0_31;
        return;
    }

    public static synthetic void L(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p22, String p23, String p24, com.yunke.api.live.model.LivePlatform p25, com.yunke.api.live.model.RoomType p26, String p27, String p28, boolean p29, java.util.List p30, int p31, String p32, int p33, int p34, com.yunke.api.studio.model.NewShopCarRuleVO p35, java.util.List p36, boolean p37, int p38, int p39, String p40, String p41, int p42, Object p43)
    {
        com.yunke.api.live.model.RoomType v6;
        if ((p42 & 8) == 0) {
            v6 = p26;
        } else {
            v6 = com.yunke.api.live.model.RoomType.NORMAL;
        }
        int v11;
        if ((p42 & 256) == 0) {
            v11 = p31;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p42 & 512) == 0) {
            v12 = p32;
        } else {
            v12 = 0;
        }
        int v13;
        if ((p42 & 1024) == 0) {
            v13 = p33;
        } else {
            v13 = 0;
        }
        int v14;
        if ((p42 & 2048) == 0) {
            v14 = p34;
        } else {
            v14 = 100;
        }
        com.yunke.api.studio.model.NewShopCarRuleVO v15;
        if ((p42 & 4096) == 0) {
            v15 = p35;
        } else {
            v15 = 0;
        }
        java.util.List v16;
        if ((p42 & 8192) == 0) {
            v16 = p36;
        } else {
            v16 = 0;
        }
        boolean v17;
        if ((p42 & 16384) == 0) {
            v17 = p37;
        } else {
            v17 = 0;
        }
        int v18;
        if ((32768 & p42) == 0) {
            v18 = p38;
        } else {
            v18 = 100;
        }
        int v19;
        if ((65536 & p42) == 0) {
            v19 = p39;
        } else {
            v19 = 50;
        }
        String v20;
        if ((131072 & p42) == 0) {
            v20 = p40;
        } else {
            v20 = 0;
        }
        com.yunke.api.live.model.LivePlatform v5;
        String v21;
        String v3_1;
        boolean v9;
        String v7;
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel v2_0;
        String v4_1;
        java.util.List v10;
        String v8;
        if ((p42 & 262144) == 0) {
            v21 = p41;
            v2_0 = p22;
            v3_1 = p23;
            v4_1 = p24;
            v5 = p25;
            v7 = p27;
            v8 = p28;
            v9 = p29;
            v10 = p30;
        } else {
            v21 = 0;
            v2_0 = p22;
            v4_1 = p24;
            v5 = p25;
            v7 = p27;
            v8 = p28;
            v9 = p29;
            v10 = p30;
            v3_1 = p23;
        }
        v2_0.K(v3_1, v4_1, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21);
        return;
    }

    public static final synthetic com.yunke.home.data.LocalTaskFileRepository a(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.z();
    }

    public static final synthetic com.yunke.home.data.StudioRepository b(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.D();
    }

    public static final synthetic kotlinx.coroutines.flow.q c(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.l;
    }

    public static final synthetic kotlinx.coroutines.flow.q d(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.j;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData e(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.n;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.s;
    }

    public static final synthetic kotlinx.coroutines.flow.q g(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic kotlinx.coroutines.flow.q h(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.p;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData i(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.o;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData j(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.r;
    }

    public static final synthetic kotlinx.coroutines.flow.q k(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0)
    {
        return p0.h;
    }

    public static final synthetic String l(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel p0, String p1)
    {
        return p0.I(p1);
    }

    private final com.yunke.home.data.LocalTaskFileRepository z()
    {
        return ((com.yunke.home.data.LocalTaskFileRepository) this.b.getValue());
    }

    public final androidx.lifecycle.LiveData A()
    {
        return this.o;
    }

    public final androidx.lifecycle.LiveData B()
    {
        return this.r;
    }

    public final kotlinx.coroutines.flow.y C()
    {
        return this.i;
    }

    public final com.yunke.home.data.StudioRepository D()
    {
        return ((com.yunke.home.data.StudioRepository) this.a.getValue());
    }

    public final boolean E()
    {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final void F(java.util.List p8, j4.a p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "components");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "onLoaded");
        if (!p8.isEmpty()) {
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$loadFromTemplate$1(this, p8, p9, 0), 3, 0);
            return;
        } else {
            p9.invoke();
            return;
        }
    }

    public final void G(com.yunke.api.studio.model.StudioLiveConfig p8, j4.l p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "onLoaded");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$loadLiveConfig$1(p8, this, p9, 0), 3, 0);
        return;
    }

    public final void H()
    {
        this.p.setValue(Boolean.TRUE);
        return;
    }

    public final String I(String p4)
    {
        String v3_1;
        String v3_4 = kotlin.text.StringsKt__StringsKt.Q0(p4, "?", 0, 2, 0).toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "toLowerCase(...)");
        if (!kotlin.text.t.t(v3_4, ".gif", 0, 2, 0)) {
            if (!kotlin.text.t.t(v3_4, ".webp", 0, 2, 0)) {
                if ((!kotlin.text.t.t(v3_4, ".jpg", 0, 2, 0)) && (!kotlin.text.t.t(v3_4, ".jpeg", 0, 2, 0))) {
                    kotlin.text.t.t(v3_4, ".png", 0, 2, 0);
                    v3_1 = "png";
                } else {
                    v3_1 = "jpg";
                }
            } else {
                v3_1 = "webp";
            }
        } else {
            v3_1 = "gif";
        }
        String v4_11 = new StringBuilder();
        v4_11.append("paster.");
        v4_11.append(v3_1);
        return v4_11.toString();
    }

    public final void J()
    {
        this.p.setValue(Boolean.FALSE);
        return;
    }

    public final void K(String p24, String p25, com.yunke.api.live.model.LivePlatform p26, com.yunke.api.live.model.RoomType p27, String p28, String p29, boolean p30, java.util.List p31, int p32, String p33, int p34, int p35, com.yunke.api.studio.model.NewShopCarRuleVO p36, java.util.List p37, boolean p38, int p39, int p40, String p41, String p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "components");
        this.r.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$saveLiveConfig$1(p36, this, p25, p26, p27, p28, p41, p42, p29, p30, p31, p32, p33, p34, p35, p37, p38, p39, p40, p24, 0), 3, 0);
        return;
    }

    public final void M(String p1)
    {
        this.h.setValue(p1);
        return;
    }

    public final void N(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "componentId");
        String v0_7 = kotlin.collections.CollectionsKt___CollectionsKt.y0(((java.util.List) this.d.getValue()), new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$c());
        int v1_0 = v0_7.iterator();
        int v2_0 = 0;
        while (v1_0.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.studio.model.BaseComponent) v1_0.next()).getId(), p6)) {
                v2_0++;
            }
            if ((v2_0 != -1) && (v2_0 != (v0_7.size() - 1))) {
                this.P(p6, ((com.yunke.api.studio.model.BaseComponent) v0_7.get((v2_0 + 1))).getId());
                this.H();
                return;
            } else {
                return;
            }
        }
        v2_0 = -1;
    }

    public final void O(int p2, int p3)
    {
        if ((((Number) this.j.getValue()).intValue() == p2) && (((Number) this.l.getValue()).intValue() == p3)) {
            return;
        } else {
            this.j.setValue(Integer.valueOf(p2));
            this.l.setValue(Integer.valueOf(p3));
            return;
        }
    }

    public final void P(String p11, String p12)
    {
        java.util.List v0_2 = ((java.util.List) this.d.getValue());
        Object[] v1_3 = v0_2.iterator();
        do {
            int v2_0;
            int v3_0 = 0;
            if (!v1_3.hasNext()) {
                v2_0 = 0;
                break;
            } else {
                v2_0 = v1_3.next();
            }
        } while(!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.studio.model.BaseComponent) v2_0).getId(), p11));
        int v2_1 = ((com.yunke.api.studio.model.BaseComponent) v2_0);
        if (v2_1 != 0) {
            timber.log.Timber$a v11_1 = v0_2.iterator();
            while (v11_1.hasNext()) {
                Object[] v1_1 = v11_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.studio.model.BaseComponent) v1_1).getId(), p12)) {
                    v3_0 = v1_1;
                    break;
                }
            }
            int v3_1 = ((com.yunke.api.studio.model.BaseComponent) v3_0);
            if (v3_1 != 0) {
                timber.log.Timber$a v11_2 = timber.log.Timber.a;
                String v12_1 = v2_1.getName();
                Object[] v1_2 = v2_1.getZIndex();
                String v4_8 = v3_1.getName();
                String v5_0 = v3_1.getZIndex();
                int v6_1 = new StringBuilder();
                v6_1.append("交换前: ");
                v6_1.append(v12_1);
                v6_1.append("(zIndex=");
                v6_1.append(v1_2);
                v6_1.append(") <-> ");
                v6_1.append(v4_8);
                v6_1.append("(zIndex=");
                v6_1.append(v5_0);
                v6_1.append(")");
                String v7_1 = new Object[0];
                v11_2.a(v6_1.toString(), v7_1);
                String v5_2 = v2_1.getZIndex();
                v2_1.setZIndex(v3_1.getZIndex());
                v3_1.setZIndex(v5_2);
                String v5_3 = v2_1.getName();
                int v2_3 = v2_1.getZIndex();
                String v7_3 = v3_1.getName();
                int v3_2 = v3_1.getZIndex();
                StringBuilder v8_1 = new StringBuilder();
                v8_1.append("交换后: ");
                v8_1.append(v5_3);
                v8_1.append("(zIndex=");
                v8_1.append(v2_3);
                v8_1.append(") <-> ");
                v8_1.append(v7_3);
                v8_1.append("(zIndex=");
                v8_1.append(v3_2);
                v8_1.append(")");
                Object[] v1_5 = new Object[0];
                v11_2.a(v8_1.toString(), v1_5);
                this.d.setValue(v0_2);
                return;
            }
        }
        return;
    }

    public final void Q(java.util.Map p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "layerMap");
        java.util.Iterator v0_4 = ((java.util.List) this.d.getValue());
        int v1_0 = ((Number) this.j.getValue()).intValue();
        int v8_4 = ((Number) this.l.getValue()).intValue();
        java.util.Iterator v0_1 = v0_4.iterator();
        while (v0_1.hasNext()) {
            com.yunke.api.studio.model.BaseComponent v2_2 = ((com.yunke.api.studio.model.BaseComponent) v0_1.next());
            com.LanSongSDK.box.LSOGreenMattingType v3_2 = ((com.LanSongSDK.box.LSOCamLayer) p9.get(v2_2.getId()));
            if (v3_2 != null) {
                v2_2.setX((v3_2.getPositionX() - (v3_2.getScaleWidth() / 1073741824)));
                v2_2.setY((v3_2.getPositionY() - (v3_2.getScaleHeight() / 1073741824)));
                v2_2.setWidth(v3_2.getScaleWidth());
                v2_2.setHeight(v3_2.getScaleHeight());
                v2_2.setRotation(v3_2.getRotation());
                int v5_4 = 0;
                if ((!(v2_2 instanceof com.yunke.api.studio.model.VideoComponent)) || (!((com.yunke.api.studio.model.VideoComponent) v2_2).isLandscapeOrientation())) {
                    if ((v3_2.getScaleWidth() != ((float) v1_0)) || (v3_2.getScaleHeight() != ((float) v8_4))) {
                        int v4_15 = 0;
                    } else {
                        v4_15 = 1;
                    }
                    v2_2.setFullScreen(v4_15);
                }
                v2_2.setCanvasWidth(v1_0);
                v2_2.setCanvasHeight(v8_4);
                if (v3_2.getGreenMattingType() != com.LanSongSDK.box.LSOGreenMattingType.NONE) {
                    v5_4 = 1;
                }
                v2_2.setGreenMattingEnabled(v5_4);
            }
        }
        return;
    }

    public final void R(com.yunke.api.studio.model.BaseComponent p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "component");
        java.util.List v0_4 = kotlin.collections.CollectionsKt___CollectionsKt.H0(((java.util.Collection) this.d.getValue()));
        timber.log.Timber$a v1_1 = v0_4.iterator();
        int v3 = 0;
        while (v1_1.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.studio.model.BaseComponent) v1_1.next()).getId(), p8.getId())) {
                v3++;
            }
            if (v3 != -1) {
                String v4_5 = p8.getType();
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append("updateComponent:");
                v5_2.append(v4_5);
                Object[] v2_1 = new Object[0];
                timber.log.Timber.a.a(v5_2.toString(), v2_1);
                v0_4.set(v3, p8);
                this.d.setValue(v0_4);
                this.H();
            }
            return;
        }
        v3 = -1;
    }

    public final void S(com.yunke.api.studio.model.StudioLiveConfig p24, String p25, com.yunke.api.live.model.LivePlatform p26, com.yunke.api.live.model.RoomType p27, String p28, String p29, boolean p30, java.util.List p31, int p32, String p33, int p34, int p35, com.yunke.api.studio.model.NewShopCarRuleVO p36, java.util.List p37, boolean p38, int p39, int p40, String p41, String p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "editStudioLiveConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "components");
        this.r.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$updateLiveConfig$1(p36, p24, p25, p26, p27, p28, p29, p30, p31, this, p32, p33, p34, p35, p37, p38, p39, p40, p41, p42, 0), 3, 0);
        return;
    }

    public final void m(com.yunke.api.studio.model.BaseComponent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "component");
        kotlinx.coroutines.flow.q v0_5 = ((java.util.List) this.d.getValue());
        v0_5.add(p5);
        this.d.setValue(v0_5);
        this.f.setValue(v0_5);
        String v1_0 = p5.getType();
        Object[] v2_1 = new StringBuilder();
        v2_1.append("addComponent:");
        v2_1.append(v1_0);
        Object[] v2_3 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v2_3);
        this.h.setValue(p5.getId());
        this.H();
        return;
    }

    public final void n(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "componentId");
        String v0_7 = kotlin.collections.CollectionsKt___CollectionsKt.y0(((java.util.List) this.d.getValue()), new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$b());
        java.util.Iterator v1_0 = v0_7.iterator();
        int v2_0 = 0;
        while (v1_0.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.studio.model.BaseComponent) v1_0.next()).getId(), p6)) {
                v2_0++;
            }
            if ((v2_0 != -1) && (v2_0 != 0)) {
                this.P(p6, ((com.yunke.api.studio.model.BaseComponent) v0_7.get((v2_0 - 1))).getId());
                this.H();
                return;
            } else {
                return;
            }
        }
        v2_0 = -1;
    }

    public final void o(com.luck.picture.lib.entity.LocalMedia p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "localMedia");
        this.n.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$checkFile$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final void p(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "roomId");
        this.s.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$clearScript$1(this, p9, 0), 3, 0);
        return;
    }

    public final Object q(com.luck.picture.lib.entity.LocalMedia p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$1 v0_2;
        if (!(p7 instanceof com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$1)) {
            v0_2 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$1) p7);
            Object v1_2 = ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$1) p7).label = (v1_2 - -2147483648);
            }
        }
        Boolean v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$success$1 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            Boolean v7_2 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$success$1 v2_2 = new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$copyFile$success$1(this, p6, 0);
            v0_2.label = 1;
            v7_1 = kotlinx.coroutines.g.e(v7_2, v2_2, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                Boolean v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(v7_1);
            }
        }
        return d4.a.a(((Boolean) v7_1).booleanValue());
    }

    public final com.yunke.api.studio.model.BaseComponent r(com.yunke.api.studio.model.ComponentType p29)
    {
        com.yunke.api.studio.model.DigitalPersonComponent v9_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "type");
        int v3_6 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "toString(...)");
        String v10 = kotlin.text.t.B(v3_6, "-", "", 0, 4, 0);
        Integer v1_19 = p29.getDisplayName();
        int v4_1 = 1;
        int v3_5 = (((java.util.List) this.d.getValue()).size() + 1);
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append(v1_19);
        v5_2.append(v3_5);
        String v11 = v5_2.toString();
        switch (com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$a.a[p29.ordinal()]) {
            case 1:
                v9_0 = new com.yunke.api.studio.model.VideoComponent(v10, v11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2044, 0);
                break;
            case 2:
                v9_0 = new com.yunke.api.studio.model.CameraComponent(v10, v11, 0, 4, 0);
                break;
            case 3:
                v9_0 = new com.yunke.api.studio.model.ImageComponent(v10, v11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2044, 0);
                break;
            case 4:
                v9_0 = new com.yunke.api.studio.model.BGMusicComponent(v10, v11, 0, 0, 0, 28, 0);
                break;
            case 5:
                v9_0 = new com.yunke.api.studio.model.AudioComponent(v10, v11, 0, 0, 0, 28, 0);
                break;
            case 6:
                v9_0 = new com.yunke.api.studio.model.ScriptComponent(v10, v11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16380, 0);
                break;
            case 7:
                v9_0 = new com.yunke.api.studio.model.DigitalPersonComponent(v10, v11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65532, 0);
                break;
            default:
                throw new kotlin.NoWhenBranchMatchedException();
        }
        v9_0.setCanvasWidth(((Number) this.j.getValue()).intValue());
        v9_0.setCanvasHeight(((Number) this.l.getValue()).intValue());
        if (!((java.util.Collection) this.d.getValue()).isEmpty()) {
            int v0_4 = ((Iterable) this.d.getValue()).iterator();
            if (!v0_4.hasNext()) {
                throw new java.util.NoSuchElementException();
            } else {
                Integer v1_17 = Integer.valueOf(((com.yunke.api.studio.model.BaseComponent) v0_4.next()).getZIndex());
                while (v0_4.hasNext()) {
                    Integer v2_4 = Integer.valueOf(((com.yunke.api.studio.model.BaseComponent) v0_4.next()).getZIndex());
                    if (v1_17.compareTo(v2_4) < 0) {
                        v1_17 = v2_4;
                    }
                }
                v4_1 = (1 + ((Number) v1_17).intValue());
            }
        }
        v9_0.setZIndex(v4_1);
        return v9_0;
    }

    public final void s(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "componentId");
        java.util.List v0_4 = kotlin.collections.CollectionsKt___CollectionsKt.H0(((java.util.Collection) this.d.getValue()));
        kotlin.collections.t.D(v0_4, new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$deleteComponent$1(p3));
        this.d.setValue(v0_4);
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.h.getValue(), p3)) {
            this.h.setValue(0);
        }
        this.f.setValue(v0_4);
        this.H();
        return;
    }

    public final void t(String p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "url");
        this.o.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel$downloadPasterImage$1(this, p10, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData u()
    {
        return this.g;
    }

    public final Object v(int p1, kotlin.coroutines.c p2)
    {
        return this.c.f(p1, p2);
    }

    public final androidx.lifecycle.LiveData w()
    {
        return this.n;
    }

    public final androidx.lifecycle.LiveData x()
    {
        return this.t;
    }

    public final kotlinx.coroutines.flow.y y()
    {
        return this.e;
    }
}
