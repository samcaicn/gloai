package com.yunke.rpa.business.scripts.custom;
public final class b {
    public final com.yunke.api.live.model.LiveInfo a;
    public final String b;
    public com.yunke.rpa.business.scripts.custom.d c;
    public kotlinx.coroutines.u1 d;
    public final java.util.concurrent.atomic.AtomicBoolean e;

    public b(com.yunke.api.live.model.LiveInfo p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        this.a = p2;
        this.b = p3;
        this.e = new java.util.concurrent.atomic.AtomicBoolean(0);
        return;
    }

    public final void a()
    {
        this.e.set(0);
        com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$startLive$1 v2_3 = this.b;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("targetPackageName=");
        v3_1.append(v2_3);
        String v1_1 = new Object[0];
        timber.log.Timber.a.a(v3_1.toString(), v1_1);
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        com.yunke.rpa.business.scripts.custom.d v0_3 = new com.yunke.rpa.business.scripts.custom.d(this.b, new com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$startLive$1(this));
        this.c = v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("custom", "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v0_3, "delegate");
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v0_3;
        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "custom";
        return;
    }

    public final void b(com.yunke.api.live.model.LivePlatform p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "packageName");
        if (this.e.compareAndSet(0, 1)) {
            String v1_0 = this.d;
            if (v1_0 != null) {
                kotlinx.coroutines.u1$a.b(v1_0, 0, 1, 0);
            }
            this.d = 0;
            this.c();
            this.c = 0;
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.scripts.custom.CustomLivePlatformHandler$onFoundLiveStartSuccess$1(p12, 0), 3, 0);
            this.a.getTaskInfo().setLivePlatform(p12);
            kotlinx.coroutines.flow.q v5_2 = p12.getNameStr();
            com.yunke.rpa.YKRpaService v6_3 = new StringBuilder();
            v6_3.append("自定义直播识别成功：");
            v6_3.append(v5_2);
            com.yunke.rpa.YKRpaService v6_4 = new Object[0];
            timber.log.Timber.a.a(v6_3.toString(), v6_4);
            com.yunke.rpa.YKRpaService v6_0 = "";
            switch (com.yunke.rpa.business.scripts.custom.a.a[p12.ordinal()]) {
                case 1:
                    com.yunke.rpa.business.scripts.facebook.c v12_36 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_36, "liveInfo");
                    com.yunke.rpa.business.scripts.douyin.m.u();
                    com.yunke.rpa.business.scripts.douyin.m.j = 0;
                    String v13_39 = com.yunke.base.utils.MDMUtils.a;
                    String v2_8 = com.yunke.base.YKAppContext.Companion;
                    v13_39.b(v2_8.getContext(), new android.content.ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity"), 1);
                    v13_39.b(v2_8.getContext(), new android.content.ComponentName("com.ss.android.ugc.aweme", "com.ss.android.ugc.aweme.app.TransDeepLinkHandlerActivity"), 1);
                    com.yunke.rpa.business.scripts.douyin.m.a = 1;
                    long v4_14 = v12_36.getTaskInfo().getTaskId();
                    String v2_11 = v12_36.getLiveTaskId();
                    if (v2_11 == null) {
                        v2_11 = "";
                    }
                    com.yunke.rpa.business.scripts.douyin.m.g = new com.yunke.rpa.business.scripts.douyin.h(v4_14, v2_11);
                    com.yunke.rpa.business.scripts.douyin.m.h = Long.valueOf(v12_36.getTaskInfo().getTaskId());
                    com.yunke.rpa.business.scripts.facebook.c v12_37 = v12_36.getLiveTaskId();
                    if (v12_37 != null) {
                        v6_0 = v12_37;
                    }
                    com.yunke.rpa.business.scripts.douyin.m.i = v6_0;
                    com.yunke.rpa.business.scripts.facebook.c v12_39 = com.yunke.rpa.business.scripts.douyin.m.r();
                    String v13_44 = com.yunke.rpa.business.scripts.douyin.m.g;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_44);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_39, "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v13_44, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v13_44;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = v12_39;
                    com.yunke.rpa.business.scripts.douyin.m.t();
                    break;
                case 2:
                    com.yunke.rpa.business.scripts.facebook.c v12_32 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_32, "liveInfo");
                    com.yunke.rpa.business.scripts.kuaishou.d.e = 0;
                    com.yunke.rpa.business.scripts.kuaishou.d.a = 0;
                    com.yunke.rpa.business.scripts.kuaishou.d.b = 0;
                    com.yunke.rpa.business.scripts.kuaishou.d.d = 0;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                    com.yunke.rpa.business.scripts.kuaishou.d.d = 1;
                    v12_32.getTaskInfo().getTaskId();
                    String v13_36 = v12_32.getLiveTaskId();
                    if (v13_36 != null) {
                        v6_0 = v13_36;
                    }
                    com.yunke.rpa.business.scripts.kuaishou.d.b = v6_0;
                    long v4_10 = v12_32.getTaskInfo().getTaskId();
                    com.yunke.rpa.business.scripts.facebook.c v12_34 = com.yunke.rpa.business.scripts.kuaishou.d.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_34);
                    String v13_38 = new com.yunke.rpa.business.scripts.kuaishou.b(v4_10, v12_34);
                    com.yunke.rpa.business.scripts.kuaishou.d.a = v13_38;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_38);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.smile.gifmaker", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v13_38, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v13_38;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.smile.gifmaker";
                    break;
                case 3:
                    com.yunke.rpa.business.scripts.facebook.c v12_28 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_28, "liveInfo");
                    com.yunke.rpa.business.scripts.xhs.f.k();
                    com.yunke.rpa.business.scripts.xhs.f.j = 0;
                    com.yunke.rpa.business.scripts.xhs.f.a = 1;
                    v12_28.getTaskInfo().getTaskId();
                    String v13_31 = v12_28.getLiveTaskId();
                    if (v13_31 != null) {
                        v6_0 = v13_31;
                    }
                    com.yunke.rpa.business.scripts.xhs.f.e = v6_0;
                    long v4_9 = v12_28.getTaskInfo().getTaskId();
                    com.yunke.rpa.business.scripts.facebook.c v12_30 = com.yunke.rpa.business.scripts.xhs.f.e;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_30);
                    com.yunke.rpa.business.scripts.xhs.f.f = new com.yunke.rpa.business.scripts.xhs.c(v4_9, v12_30);
                    com.yunke.rpa.business.scripts.facebook.c v12_31 = com.yunke.rpa.business.scripts.xhs.f.f;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_31);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.xingin.xhs", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_31, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v12_31;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.xingin.xhs";
                    break;
                case 4:
                    com.yunke.rpa.business.scripts.facebook.c v12_23 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_23, "liveInfo");
                    com.yunke.rpa.business.scripts.wechatvideo.g.e();
                    com.yunke.rpa.business.scripts.wechatvideo.g.d = 0;
                    com.yunke.rpa.business.scripts.wechatvideo.g.a = 1;
                    com.yunke.rpa.business.scripts.wechatvideo.g.e = Long.valueOf(v12_23.getTaskInfo().getTaskId());
                    String v13_27 = v12_23.getLiveTaskId();
                    if (v13_27 == null) {
                        v13_27 = "";
                    }
                    com.yunke.rpa.business.scripts.wechatvideo.g.f = v13_27;
                    long v4_8 = v12_23.getTaskInfo().getTaskId();
                    com.yunke.rpa.business.scripts.facebook.c v12_24 = v12_23.getLiveTaskId();
                    if (v12_24 != null) {
                        v6_0 = v12_24;
                    }
                    String v13_29 = new com.yunke.rpa.business.scripts.wechatvideo.c(v4_8, v6_0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.tencent.mm", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v13_29, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v13_29;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.tencent.mm";
                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                    break;
                case 5:
                    com.yunke.rpa.business.scripts.facebook.c v12_20 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_20, "liveInfo");
                    com.yunke.rpa.business.scripts.pinduoduo.d.a = 0;
                    com.yunke.rpa.business.scripts.pinduoduo.d.b = 0;
                    com.yunke.rpa.business.scripts.pinduoduo.b.a.setValue(0);
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                    com.yunke.rpa.business.scripts.pinduoduo.d.c = 0;
                    com.yunke.rpa.business.scripts.pinduoduo.d.a = 1;
                    v12_20.getTaskInfo().getTaskId();
                    v12_20.getLiveTaskId();
                    long v4_6 = v12_20.getTaskInfo().getTaskId();
                    com.yunke.rpa.business.scripts.facebook.c v12_21 = v12_20.getLiveTaskId();
                    if (v12_21 != null) {
                        v6_0 = v12_21;
                    }
                    String v13_24 = new com.yunke.rpa.business.scripts.pinduoduo.a(v4_6, v6_0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.xunmeng.pinduoduo", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v13_24, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v13_24;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.xunmeng.pinduoduo";
                    break;
                case 6:
                    com.yunke.rpa.business.scripts.facebook.c v12_15 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_15, "liveInfo");
                    com.yunke.rpa.business.scripts.taobao.f.j();
                    com.yunke.rpa.business.scripts.taobao.f.b = 1;
                    v12_15.getTaskInfo().getTaskId();
                    v12_15.getLiveTaskId();
                    long v4_5 = v12_15.getTaskInfo().getTaskId();
                    com.yunke.rpa.business.scripts.facebook.c v12_16 = v12_15.getLiveTaskId();
                    if (v12_16 != null) {
                        v6_0 = v12_16;
                    }
                    String v13_20 = new com.yunke.rpa.business.scripts.taobao.d(v4_5, v6_0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.taobao.live4anchor", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v13_20, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v13_20;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.taobao.live4anchor";
                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                    com.yunke.rpa.business.scripts.taobao.f.k();
                    break;
                case 7:
                    com.yunke.rpa.business.scripts.facebook.c v12_11 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_11, "liveInfo");
                    com.yunke.rpa.business.scripts.mt.b.c = 0;
                    com.yunke.rpa.business.scripts.mt.b.d = 0;
                    com.yunke.rpa.business.scripts.mt.b.e = 0;
                    String v13_14 = com.yunke.rpa.business.scripts.mt.b.i;
                    v13_14.clear();
                    com.yunke.rpa.business.scripts.mt.b.b = 0;
                    com.yunke.rpa.business.scripts.mt.b.f = 0;
                    com.yunke.rpa.business.scripts.mt.b.g = 0;
                    com.yunke.rpa.business.scripts.mt.f.a.setValue(0);
                    com.yunke.rpa.business.scripts.mt.b.h = 0;
                    com.yunke.rpa.business.scripts.mt.b.b = 1;
                    v12_11.getTaskInfo().getTaskId();
                    String v2_4 = v12_11.getLiveTaskId();
                    if (v2_4 != null) {
                        v6_0 = v2_4;
                    }
                    com.yunke.rpa.business.scripts.mt.b.g = v6_0;
                    v13_14.clear();
                    long v4_4 = v12_11.getTaskInfo().getTaskId();
                    com.yunke.rpa.business.scripts.facebook.c v12_13 = com.yunke.rpa.business.scripts.mt.b.g;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_13);
                    com.yunke.rpa.business.scripts.mt.b.f = new com.yunke.rpa.business.scripts.mt.a(v4_4, v12_13);
                    com.yunke.rpa.business.scripts.facebook.c v12_14 = com.yunke.rpa.business.scripts.mt.b.f;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_14);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.meituan.mliveanchor", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_14, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v12_14;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.meituan.mliveanchor";
                    break;
                case 8:
                    com.yunke.rpa.business.scripts.facebook.c v12_6 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_6, "liveInfo");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "packageName");
                    com.yunke.rpa.business.scripts.tiktok.b.k();
                    com.yunke.rpa.business.scripts.tiktok.b.h = 0;
                    com.yunke.rpa.business.scripts.tiktok.b.a = p13;
                    com.yunke.rpa.business.scripts.tiktok.b.b = 1;
                    v12_6.getTaskInfo().getTaskId();
                    v12_6.getLiveTaskId();
                    long v4_3 = v12_6.getTaskInfo().getTaskId();
                    com.yunke.rpa.business.scripts.facebook.c v12_7 = v12_6.getLiveTaskId();
                    if (v12_7 != null) {
                        v6_0 = v12_7;
                    }
                    com.yunke.rpa.business.scripts.tiktok.b.f = new com.yunke.rpa.business.scripts.tiktok.c(v4_3, v6_0);
                    com.yunke.rpa.business.scripts.facebook.c v12_8 = com.yunke.rpa.business.scripts.tiktok.b.a;
                    String v13_13 = com.yunke.rpa.business.scripts.tiktok.b.f;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_13);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_8, "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v13_13, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v13_13;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = v12_8;
                    com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                    break;
                case 9:
                case 10:
                default:
                    break;
                case 11:
                    com.yunke.rpa.business.scripts.facebook.c v12_3 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_3, "liveInfo");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "packageName");
                    com.yunke.rpa.business.scripts.shopee.f.b();
                    com.yunke.rpa.business.scripts.shopee.f.b = p13;
                    com.yunke.rpa.business.scripts.shopee.f.c = 1;
                    v12_3.getTaskInfo().getTaskId();
                    String v2_1 = v12_3.getLiveTaskId();
                    if (v2_1 == null) {
                        v2_1 = "";
                    }
                    com.yunke.rpa.business.scripts.shopee.f.f = new com.yunke.rpa.business.scripts.shopee.d(v2_1);
                    com.yunke.rpa.business.scripts.shopee.f.g = Long.valueOf(v12_3.getTaskInfo().getTaskId());
                    com.yunke.rpa.business.scripts.facebook.c v12_4 = v12_3.getLiveTaskId();
                    if (v12_4 != null) {
                        v6_0 = v12_4;
                    }
                    com.yunke.rpa.business.scripts.shopee.f.h = v6_0;
                    com.yunke.rpa.business.scripts.facebook.c v12_5 = com.yunke.rpa.business.scripts.shopee.f.b;
                    String v13_9 = com.yunke.rpa.business.scripts.shopee.f.f;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v13_9);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_5, "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v13_9, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v13_9;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = v12_5;
                    break;
                case 12:
                    com.yunke.rpa.business.scripts.facebook.c v12_49 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_49, "liveInfo");
                    com.yunke.rpa.business.scripts.lazada.e.b();
                    com.yunke.rpa.business.scripts.lazada.e.j = 0;
                    com.yunke.rpa.business.scripts.lazada.e.b = 1;
                    v12_49.getTaskInfo().getTaskId();
                    String v2_16 = v12_49.getLiveTaskId();
                    if (v2_16 == null) {
                        v2_16 = "";
                    }
                    com.yunke.rpa.business.scripts.lazada.e.e = new com.yunke.rpa.business.scripts.lazada.c(v2_16);
                    com.yunke.rpa.business.scripts.lazada.e.f = Long.valueOf(v12_49.getTaskInfo().getTaskId());
                    com.yunke.rpa.business.scripts.facebook.c v12_1 = v12_49.getLiveTaskId();
                    if (v12_1 != null) {
                        v6_0 = v12_1;
                    }
                    com.yunke.rpa.business.scripts.lazada.e.g = v6_0;
                    com.yunke.rpa.business.scripts.facebook.c v12_2 = com.yunke.rpa.business.scripts.lazada.e.e;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_2);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.lazada.android", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_2, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v12_2;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.lazada.android";
                    com.yunke.rpa.business.scripts.lazada.e.f();
                    break;
                case 13:
                    com.yunke.rpa.business.scripts.facebook.c v12_46 = this.a;
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_46, "liveInfo");
                    com.yunke.rpa.business.scripts.facebook.e.i();
                    com.yunke.rpa.business.scripts.facebook.e.b = 1;
                    v12_46.getTaskInfo().getTaskId();
                    String v2_14 = v12_46.getLiveTaskId();
                    if (v2_14 == null) {
                        v2_14 = "";
                    }
                    com.yunke.rpa.business.scripts.facebook.e.e = new com.yunke.rpa.business.scripts.facebook.c(v2_14);
                    com.yunke.rpa.business.scripts.facebook.e.f = Long.valueOf(v12_46.getTaskInfo().getTaskId());
                    com.yunke.rpa.business.scripts.facebook.c v12_47 = v12_46.getLiveTaskId();
                    if (v12_47 != null) {
                        v6_0 = v12_47;
                    }
                    com.yunke.rpa.business.scripts.facebook.e.g = v6_0;
                    com.yunke.rpa.business.scripts.facebook.c v12_48 = com.yunke.rpa.business.scripts.facebook.e.e;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_48);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.facebook.katana", "packageName");
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_48, "delegate");
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v12_48;
                    com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.facebook.katana";
                    com.yunke.rpa.business.scripts.facebook.e.j();
                    break;
            }
            if (this.b != null) {
                com.yunke.rpa.windows.y0.a();
            }
            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
            com.yunke.rpa.business.d.b(this.a);
            return;
        } else {
            com.yunke.rpa.business.scripts.facebook.c v12_44 = p12.getNameStr();
            String v13_46 = new StringBuilder();
            v13_46.append("自定义直播识别成功已忽略（重复）：");
            v13_46.append(v12_44);
            String v13_47 = new Object[0];
            timber.log.Timber.a.a(v13_46.toString(), v13_47);
            return;
        }
    }

    public final void c()
    {
        n3.c v0_0 = this.d;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        this.d = 0;
        boolean v3_2 = this.c;
        if ((v3_2) && (kotlin.jvm.internal.Intrinsics.areEqual(com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c, v3_2))) {
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
        }
        return;
    }
}
