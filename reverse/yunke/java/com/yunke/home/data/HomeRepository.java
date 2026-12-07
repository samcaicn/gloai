package com.yunke.home.data;
public final class HomeRepository {
    public static final com.yunke.home.data.HomeRepository$Companion Companion;
    public static final kotlin.c d;
    public static final kotlin.c e;
    public final kotlin.c a;
    public com.yunke.home.model.response.CompanyConfig b;
    public long c;

    static HomeRepository()
    {
        com.yunke.home.data.HomeRepository.Companion = new com.yunke.home.data.HomeRepository$Companion(0);
        com.yunke.home.data.HomeRepository.d = kotlin.d.a(com.yunke.home.data.HomeRepository$Companion$shopeeVersionList$2.INSTANCE);
        com.yunke.home.data.HomeRepository.e = kotlin.d.a(com.yunke.home.data.HomeRepository$Companion$tiktokVersionList$2.INSTANCE);
        return;
    }

    public HomeRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.HomeRepository$homeApi$2.INSTANCE);
        return;
    }

    public static synthetic Object T(com.yunke.home.data.HomeRepository p1, int p2, int p3, Integer p4, String p5, String p6, boolean p7, kotlin.coroutines.c p8, int p9, Object p10)
    {
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 1;
        }
        return p1.S(p2, p3, p4, p5, p6, p7, p8);
    }

    public static synthetic Object Z(com.yunke.home.data.HomeRepository p6, String p7, int p8, int p9, String p10, kotlin.coroutines.c p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.Y(p7, p8, p9, p10, p11);
    }

    public static final synthetic com.yunke.home.model.response.CompanyConfig a(com.yunke.home.data.HomeRepository p0)
    {
        return p0.b;
    }

    public static final synthetic long b(com.yunke.home.data.HomeRepository p2)
    {
        return p2.c;
    }

    public static final synthetic com.yunke.home.model.response.VersionInfo c(com.yunke.home.data.HomeRepository p0)
    {
        return p0.w();
    }

    public static final synthetic com.yunke.home.data.f d(com.yunke.home.data.HomeRepository p0)
    {
        return p0.C();
    }

    public static final synthetic kotlin.c e()
    {
        return com.yunke.home.data.HomeRepository.d;
    }

    public static final synthetic kotlin.c f()
    {
        return com.yunke.home.data.HomeRepository.e;
    }

    public static final synthetic com.yunke.home.model.response.VersionInfo g(com.yunke.home.data.HomeRepository p0)
    {
        return p0.d0();
    }

    public static final synthetic void h(com.yunke.home.data.HomeRepository p0, com.yunke.home.model.response.CompanyConfig p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void i(com.yunke.home.data.HomeRepository p0, long p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic com.yunke.api.home.model.SpeakInfo j(com.yunke.home.data.HomeRepository p0, com.yunke.api.home.model.PublicVoiceItem p1)
    {
        return p0.s0(p1);
    }

    public static synthetic Object o0(com.yunke.home.data.HomeRepository p1, String p2, String p3, Integer p4, Long p5, Long p6, kotlin.coroutines.c p7, int p8, Object p9)
    {
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        return p1.n0(p2, p3, p4, p5, p6, p7);
    }

    public static synthetic Object y0(com.yunke.home.data.HomeRepository p0, String p1, String p2, int p3, kotlin.coroutines.c p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.x0(p1, p2, p3, p4);
    }

    public static synthetic Object z(com.yunke.home.data.HomeRepository p1, int p2, int p3, String p4, String p5, String p6, kotlin.coroutines.c p7, int p8, Object p9)
    {
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        return p1.y(p2, p3, p4, p5, p6, p7);
    }

    public final Object A(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getGroup$2(this, p4, 0), p5);
    }

    public final Object B(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getHBXBindInfo$2(this, 0), p4);
    }

    public final com.yunke.home.data.f C()
    {
        return ((com.yunke.home.data.f) this.a.getValue());
    }

    public final Object D(com.yunke.api.live.model.LivePlatform p10, int p11, int p12, String p13, String p14, kotlin.coroutines.c p15)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getInteractionLibrary$2(this, p11, p12, p14, p13, p10, 0), p15);
    }

    public final Object E(int p9, int p10, String p11, String p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getInteractionLibraryByGroup$2(this, p9, p10, p12, p11, 0), p13);
    }

    public final Object F(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getLastVersion$2(this, 0), p4);
    }

    public final Object G(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getLivePlatformList$2(this, 0), p4);
    }

    public final Object H(int p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getLiveTaskList$2(this, p8, p9, p10, 0), p11);
    }

    public final Object I(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getLoginStatus$2(this, 0), p4);
    }

    public final Object J(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getMySpeakList$2(this, 0), p4);
    }

    public final Object K(String p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getPasterByGroup$2(this, p8, p9, p10, 0), p11);
    }

    public final Object L(String p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getPasterItemLibrary$2(this, p8, p9, p10, 0), p11);
    }

    public final Object M(int p8, int p9, String p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getPasterLibrary$2(this, p8, p9, p10, 0), p11);
    }

    public final Object N(String p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getPasterMaterialList$2(this, p8, p9, p10, 0), p11);
    }

    public final Object O(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getPublicVoiceSearchFields$2(this, 0), p4);
    }

    public final Object P(kotlin.coroutines.c p5)
    {
        Object v0_2;
        if (!(p5 instanceof com.yunke.home.data.HomeRepository$getRoomChoosePlatformList$1)) {
            v0_2 = new com.yunke.home.data.HomeRepository$getRoomChoosePlatformList$1(this, p5);
        } else {
            v0_2 = ((com.yunke.home.data.HomeRepository$getRoomChoosePlatformList$1) p5);
            com.yunke.api.live.model.LivePlatform v1_2 = ((com.yunke.home.data.HomeRepository$getRoomChoosePlatformList$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.HomeRepository$getRoomChoosePlatformList$1) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v5_1 = v0_2.result;
        com.yunke.api.live.model.LivePlatform v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.LivePlatform v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v5_1);
            v0_2.label = 1;
            v5_1 = this.G(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                java.util.ArrayList v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(v5_1);
            }
        }
        java.util.Iterator v5_3 = ((Iterable) v5_1);
        java.util.ArrayList v4_2 = new java.util.ArrayList;
        v4_2();
        java.util.Iterator v5_4 = v5_3.iterator();
        while (v5_4.hasNext()) {
            Object v0_4 = v5_4.next();
            com.yunke.api.live.model.LivePlatform v1_4 = ((com.yunke.home.ui.main.quick.LivePlatformVO) v0_4);
            if ((v1_4.getLivePlatform() != com.yunke.api.live.model.LivePlatform.SHOPEE) && (v1_4.getLivePlatform() != com.yunke.api.live.model.LivePlatform.FACEBOOK)) {
                v4_2.add(v0_4);
            }
        }
        return v4_2;
    }

    public final Object Q(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getScriptCategoryList$2(this, 0), p4);
    }

    public final Object R(long p4, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getScriptLibraryDetail$2(this, p4, 0), p6);
    }

    public final Object S(int p11, int p12, Integer p13, String p14, String p15, boolean p16, kotlin.coroutines.c p17)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getScriptLibraryList$2(this, p11, p12, p16, p13, p14, p15, 0), p17);
    }

    public final Object U(com.yunke.api.home.model.PublicVoiceListRequest p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getSystemSpeakList$2(this, p4, 0), p5);
    }

    public final Object V(Integer p9, Integer p10, String p11, boolean p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getTTSDetailList$2(this, p9, p10, p12, p11, 0), p13);
    }

    public final Object W(int p9, int p10, String p11, boolean p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getTTSPackageList$2(this, p9, p10, p12, p11, 0), p13);
    }

    public final Object X(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getTaskDetailRequest$2(this, p4, 0), p5);
    }

    public final Object Y(String p9, int p10, int p11, String p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getTreeAudioByGroup$2(this, p9, p10, p11, p12, 0), p13);
    }

    public final Object a0(String p9, int p10, int p11, String p12, kotlin.coroutines.c p13)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getTreeVideoByGroup$2(this, p9, p10, p11, p12, 0), p13);
    }

    public final Object b0(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getUserTaskCount$2(this, 0), p4);
    }

    public final Object c0(String p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getVideoByGroup$2(this, p8, p9, p10, 0), p11);
    }

    public final com.yunke.home.model.response.VersionInfo d0()
    {
        if (com.yunke.base.utils.DeviceBrandUtil.a.f()) {
            String v8_4 = com.android.lib.base.utils.a.c("com.yunke.oppo.voip");
            if (v8_4 >= 109) {
                return 0;
            } else {
                com.yunke.home.model.response.VersionInfo v1_1 = new StringBuilder();
                v1_1.append("voip versionCode: ");
                v1_1.append(v8_4);
                String v2_2 = new Object[0];
                timber.log.Timber.a.a(v1_1.toString(), v2_2);
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("当前版本（");
                v0_2.append(v8_4);
                v0_2.append("），系统组件需要更新");
                return new com.yunke.home.model.response.VersionInfo("系统组件V1.2.4", "http://oss.yunkecn.com/release/normal/voipxiaozujian.apk", 124, v0_2.toString(), 0, "com.yunke.oppo.voip");
            }
        } else {
            return 0;
        }
    }

    public final Object e0(com.yunke.home.model.request.GoodsInsertRequest p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$insertGoods$2(this, p4, 0), p5);
    }

    public final Object f0(kotlin.coroutines.c p4)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$logout$2(this, 0), p4);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object g0(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$parseKSShortUrl$2(p3, 0), p4);
    }

    public final Object h0(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$parseRoomUrlByShortUrl$2(p3, 0), p4);
    }

    public final Object i0(String p4, String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$passwordLogin$2(this, p4, p5, 0), p6);
    }

    public final Object j0(com.yunke.api.live.model.ErrorRequest p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$reportError$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object k(com.yunke.home.model.request.AddTaskRequest p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$addTask$2(this, p4, 0), p5);
    }

    public final void k0(com.yunke.home.model.vo.PlatformVersionVo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platformVersionVo");
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().c("home_shopee_version", p2);
        return;
    }

    public final Object l(String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$bindHBXUser$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final void l0(com.yunke.home.model.vo.PlatformVersionVo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platformVersionVo");
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().c("home_tiktok_version", p2);
        return;
    }

    public final Object m(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$bindSession$2(this, 0), p4);
    }

    public final Object m0(String p8, int p9, Integer p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$saveOrUpdateScriptCategory$2(this, p10, p8, p9, 0), p11);
    }

    public final Object n(long p4, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$deleteGoods$2(this, p4, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object n0(String p10, String p11, Integer p12, Long p13, Long p14, kotlin.coroutines.c p15)
    {
        kotlin.l v9_1 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$saveOrUpdateScriptLibrary$2(this, p14, p10, p12, p11, p13, 0), p15);
        if (v9_1 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v9_1;
        }
    }

    public final Object o(int p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$deleteScriptCategory$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object p(long p4, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$deleteScriptLibrary$2(this, p4, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object p0(String p4, String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$selectCompany$2(this, p4, p5, 0), p6);
    }

    public final Object q(String p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getAudioByGroup$2(this, p8, p9, p10, 0), p11);
    }

    public final Object q0(String p4, String p5, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$sendSmsCode$2(this, p4, p5, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object r(int p8, int p9, String p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getAudioLibrary$2(this, p8, p9, p10, 0), p11);
    }

    public final Object r0(String p4, String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$smsLogin$2(this, p4, p5, 0), p6);
    }

    public final com.yunke.home.model.vo.PlatformVersionVo s()
    {
        com.yunke.home.model.vo.PlatformVersionVo v2_2 = ((com.yunke.home.model.vo.PlatformVersionVo) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d("home_shopee_version", com.yunke.home.model.vo.PlatformVersionVo));
        if (v2_2 == null) {
            return ((com.yunke.home.model.vo.PlatformVersionVo) kotlin.collections.CollectionsKt___CollectionsKt.c0(com.yunke.home.data.HomeRepository.Companion.getShopeeVersionList()));
        } else {
            return v2_2;
        }
    }

    public final com.yunke.api.home.model.SpeakInfo s0(com.yunke.api.home.model.PublicVoiceItem p19)
    {
        com.yunke.api.home.model.SpeakInfo v0_0;
        int v1 = p19.getId();
        String v2 = p19.getSpeakerId();
        String v3 = p19.getName();
        com.yunke.api.home.model.SpeakInfo v0_4 = p19.getStatus();
        if (v0_4 == null) {
            v0_0 = 0;
        } else {
            v0_0 = v0_4.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "toLowerCase(...)");
        }
        int v5_3 = "active";
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "online")) {
            com.yunke.api.home.model.SpeakInfo v0_2 = p19.getStatus();
            if (v0_2 != null) {
                v5_3 = v0_2;
            }
        }
        String v6 = p19.getTrialUrl();
        com.yunke.api.home.model.SpeakInfo v0_3 = p19.getCreateTime();
        if (v0_3 == null) {
            v0_3 = "";
        }
        String v8 = p19.getUpdateTime();
        if (v8 == null) {
            v8 = "";
        }
        String v11;
        int v9_0 = p19.getResourceId();
        if (v9_0 != 0) {
            v11 = v9_0;
        } else {
            v11 = "";
        }
        String v13;
        String v12 = p19.getAvatar();
        String v7_1 = p19.getDescription();
        if ((v7_1 == null) || (kotlin.text.StringsKt__StringsKt.W(v7_1))) {
            v13 = 0;
        } else {
            v13 = v7_1;
        }
        String v14;
        String v7_2 = p19.getGender();
        if ((v7_2 == null) || (kotlin.text.StringsKt__StringsKt.W(v7_2))) {
            v14 = 0;
        } else {
            v14 = v7_2;
        }
        String v15;
        String v7_3 = p19.getAge();
        if ((v7_3 == null) || (kotlin.text.StringsKt__StringsKt.W(v7_3))) {
            v15 = 0;
        } else {
            v15 = v7_3;
        }
        String v16;
        String v7_4 = p19.getCategories();
        if ((v7_4 == null) || (kotlin.text.StringsKt__StringsKt.W(v7_4))) {
            v16 = 0;
        } else {
            v16 = v7_4;
        }
        return new com.yunke.api.home.model.SpeakInfo(v1, v2, v3, v5_3, 0, v6, v0_3, v8, 0, "", v11, v12, v13, v14, v15, v16, com.yunke.api.home.model.PublicVoiceKt.formatPublicVoiceLanguages(p19.getLanguages()));
    }

    public final com.yunke.home.model.vo.PlatformVersionVo t()
    {
        com.yunke.home.model.vo.PlatformVersionVo v2_2 = ((com.yunke.home.model.vo.PlatformVersionVo) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d("home_tiktok_version", com.yunke.home.model.vo.PlatformVersionVo));
        if (v2_2 == null) {
            return ((com.yunke.home.model.vo.PlatformVersionVo) kotlin.collections.CollectionsKt___CollectionsKt.c0(com.yunke.home.data.HomeRepository.Companion.getTiktokVersionList()));
        } else {
            return v2_2;
        }
    }

    public final Object t0(kotlin.coroutines.c p4)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$unbindHBXConfig$2(this, 0), p4);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object u(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getDYRoomInfo$2(p4, this, 0), p5);
    }

    public final Object u0(com.yunke.home.model.request.GoodsInsertRequest p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$updateGoods$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final java.util.List v()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.DY, "抖音直播", com.yunke.home.R$drawable.icon_home_tiktok_zb, 0, 0, 0, 56, 0));
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.WX_VIDEO, "视频号直播", com.yunke.home.R$drawable.icon_home_wx_sph_zb, 0, 0, 0, 56, 0));
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.KS, "快手直播", com.yunke.home.R$drawable.icon_home_ks_zb, 0, 0, 0, 56, 0));
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.XHS, "小红书直播", com.yunke.home.R$drawable.icon_home_xhs_zb, 0, 0, 0, 56, 0));
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.MT, "美团直播", com.yunke.home.R$drawable.icon_home_mt_zb, 0, 0, 0, 56, 0));
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.TB, "淘宝直播", com.yunke.home.R$drawable.icon_home_tb_zb, 0, 0, 0, 56, 0));
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.PDD, "拼多多直播", com.yunke.home.R$drawable.icon_home_pdd_zb, 0, 0, 0, 56, 0));
        com.yunke.home.model.vo.PlatformVersionVo v1_2 = this.t();
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.TIKTOK, "Tiktok直播", com.yunke.home.R$drawable.icon_home_tk, 1, v1_2.getName(), v1_2.getPackageName()));
        v0_1.add(new com.yunke.home.ui.main.quick.LivePlatformVO(com.yunke.api.live.model.LivePlatform.CUSTOM, "自定义直播", com.yunke.home.R$drawable.icon_home_custom, 0, 0, 0, 56, 0));
        return v0_1;
    }

    public final Object v0(String p4, String p5, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$updateSpeak$2(this, p4, p5, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final com.yunke.home.model.response.VersionInfo w()
    {
        int v8_2 = com.android.lib.base.utils.a.c("com.yunke.seeder_director");
        com.yunke.home.model.response.VersionInfo v1_5 = new StringBuilder();
        v1_5.append("com.yunke.seeder_director versionCode: ");
        v1_5.append(v8_2);
        String v2_1 = new Object[0];
        timber.log.Timber.a.a(v1_5.toString(), v2_1);
        if (v8_2 >= 1001) {
            return 0;
        } else {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("当前版本（");
            v0_2.append(v8_2);
            v0_2.append("），系统组件需要更新");
            return new com.yunke.home.model.response.VersionInfo("导播台服务V1.0.0.1", "http://oss.yunkecn.com/release/student/director-service-release-1001.apk", 1001, v0_2.toString(), 0, "com.yunke.seeder_director");
        }
    }

    public final Object w0(String p4, int p5, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$updateTask$2(this, p4, p5, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object x(long p4, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getGoodsDetail$2(this, p4, 0), p6);
    }

    public final Object x0(String p8, String p9, int p10, kotlin.coroutines.c p11)
    {
        kotlin.l v7_1 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$voiceTrain$2(this, p8, p9, p10, 0), p11);
        if (v7_1 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v7_1;
        }
    }

    public final Object y(int p10, int p11, String p12, String p13, String p14, kotlin.coroutines.c p15)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeRepository$getGoodsList$2(this, p12, p13, p14, p10, p11, 0), p15);
    }
}
