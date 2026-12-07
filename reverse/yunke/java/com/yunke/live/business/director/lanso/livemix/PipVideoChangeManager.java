package com.yunke.live.business.director.lanso.livemix;
public final class PipVideoChangeManager {
    public static final com.yunke.live.business.director.lanso.livemix.PipVideoChangeManager$Companion Companion;
    public final java.util.Map a;
    public final j3.a b;
    public String c;
    public long d;
    public final java.util.List e;
    public final android.os.Handler f;

    static PipVideoChangeManager()
    {
        com.yunke.live.business.director.lanso.livemix.PipVideoChangeManager.Companion = new com.yunke.live.business.director.lanso.livemix.PipVideoChangeManager$Companion(0);
        return;
    }

    public PipVideoChangeManager(java.util.Map p2, j3.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keywordVideoMap");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "multiTypePlayer");
        this.a = p2;
        this.b = p3;
        this.e = kotlin.collections.CollectionsKt___CollectionsKt.y0(p2.keySet(), new com.yunke.live.business.director.lanso.livemix.PipVideoChangeManager$a());
        this.f = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public static synthetic void a(com.yunke.live.business.director.lanso.livemix.PipVideoChangeManager p0, String p1, String p2)
    {
        com.yunke.live.business.director.lanso.livemix.PipVideoChangeManager.h(p0, p1, p2);
        return;
    }

    public static final void h(com.yunke.live.business.director.lanso.livemix.PipVideoChangeManager p1, String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$trimmedText");
        p1.f(p2, p3);
        return;
    }

    public final String b(String p3)
    {
        int v2_2 = this.e.iterator();
        while (v2_2.hasNext()) {
            String v0_0 = ((String) v2_2.next());
            if (kotlin.text.StringsKt__StringsKt.I(p3, v0_0, 1)) {
                return v0_0;
            }
        }
        return 0;
    }

    public final int c(com.yunke.api.live.model.VideoInfo p1)
    {
        return this.b.d(p1);
    }

    public final String d(long p5)
    {
        long v2 = (p5 / ((long) 60000));
        String v5_3 = ((p5 % ((long) 60000)) / ((long) 1000));
        String v4_3 = new StringBuilder;
        v4_3();
        v4_3.append(v2);
        v4_3.append("分");
        v4_3.append(v5_3);
        v4_3.append("秒");
        return v4_3.toString();
    }

    public final String e(long p3)
    {
        String v2_0 = new java.text.SimpleDateFormat;
        v2_0("HH:mm:ss", java.util.Locale.getDefault());
        String v2_1 = v2_0.format(new java.util.Date(p3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "format(...)");
        return v2_1;
    }

    public final boolean f(String p8, String p9)
    {
        StringBuilder v0_0 = System.currentTimeMillis();
        if (!this.i(p8, v0_0)) {
            if (!this.j(p8)) {
                timber.log.Timber$b v7_2 = timber.log.Timber.a.v("PipVideoChange");
                StringBuilder v0_2 = new StringBuilder();
                v0_2.append("切换视频失败 - 关键词: \'");
                v0_2.append(p8);
                v0_2.append("\', 文本: \'");
                v0_2.append(p9);
                v0_2.append("\'");
                Object[] v9_1 = new Object[0];
                v7_2.r(v0_2.toString(), v9_1);
                return 0;
            } else {
                this.c = p8;
                this.d = v0_0;
                timber.log.Timber$b v2_2 = timber.log.Timber.a.v("PipVideoChange");
                timber.log.Timber$b v7_3 = this.e(v0_0);
                StringBuilder v0_4 = new StringBuilder();
                v0_4.append("成功切换视频 - 关键词: \'");
                v0_4.append(p8);
                v0_4.append("\', 文本: \'");
                v0_4.append(p9);
                v0_4.append("\', 时间: ");
                v0_4.append(v7_3);
                String v8_4 = new Object[0];
                v2_2.k(v0_4.toString(), v8_4);
                return 1;
            }
        } else {
            Object[] v9_3 = timber.log.Timber.a.v("PipVideoChange");
            timber.log.Timber$b v2_4 = this.e(this.d);
            timber.log.Timber$b v7_6 = this.d((v0_0 - this.d));
            StringBuilder v0_7 = new StringBuilder();
            v0_7.append("关键词 \'");
            v0_7.append(p8);
            v0_7.append("\' 在忽略时间内，上次匹配: ");
            v0_7.append(v2_4);
            v0_7.append(", 距离现在: ");
            v0_7.append(v7_6);
            String v8_7 = new Object[0];
            v9_3.a(v0_7.toString(), v8_7);
            return 0;
        }
    }

    public final boolean g(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        String v6_2 = kotlin.text.StringsKt__StringsKt.T0(p6).toString();
        if (v6_2.length() != 0) {
            String v0_1 = this.b(v6_2);
            if (v0_1 != null) {
                android.os.Handler v2_1 = timber.log.Timber.a.v("PipVideoChange");
                h3.b v3_2 = new StringBuilder();
                v3_2.append("检测到关键词: \'");
                v3_2.append(v0_1);
                v3_2.append("\' 在文本: \'");
                v3_2.append(v6_2);
                v3_2.append("\'");
                Object[] v4_3 = new Object[0];
                v2_1.k(v3_2.toString(), v4_3);
                this.f.post(new h3.b(this, v0_1, v6_2));
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final boolean i(String p2, long p3)
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, p2)) {
            if ((p3 - this.d) >= 300000) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean j(String p11)
    {
        Object[] v0_6 = ((com.yunke.api.live.model.VideoInfo) this.a.get(p11));
        if (v0_6 != null) {
            int v3 = this.c(v0_6);
            if (v3 != -1) {
                StringBuilder v4_1 = this.b.g();
                if (v4_1 != v3) {
                    boolean v10_4 = this.b.m(v3);
                    if (!v10_4) {
                        timber.log.Timber$b v1_1 = timber.log.Timber.a.v("PipVideoChange");
                        Object[] v0_5 = v0_6.getName();
                        StringBuilder v4_4 = new StringBuilder();
                        v4_4.append("视频切换失败 - 目标索引: ");
                        v4_4.append(v3);
                        v4_4.append(", 视频: \'");
                        v4_4.append(v0_5);
                        v4_4.append("\', 关键词: \'");
                        v4_4.append(p11);
                        v4_4.append("\'");
                        Object[] v0_7 = new Object[0];
                        v1_1.d(v4_4.toString(), v0_7);
                        return v10_4;
                    } else {
                        timber.log.Timber$b v1_3 = timber.log.Timber.a.v("PipVideoChange");
                        Object[] v0_8 = v0_6.getName();
                        String v8_3 = new StringBuilder();
                        v8_3.append("视频切换成功 - 从索引 ");
                        v8_3.append(v4_1);
                        v8_3.append(" 切换到索引 ");
                        v8_3.append(v3);
                        v8_3.append(", 视频: \'");
                        v8_3.append(v0_8);
                        v8_3.append("\', 关键词: \'");
                        v8_3.append(p11);
                        v8_3.append("\'");
                        Object[] v0_9 = new Object[0];
                        v1_3.k(v8_3.toString(), v0_9);
                        return v10_4;
                    }
                } else {
                    boolean v10_6 = timber.log.Timber.a.v("PipVideoChange");
                    String v11_5 = v0_6.getName();
                    Object[] v0_11 = new StringBuilder();
                    v0_11.append("目标视频 \'");
                    v0_11.append(v11_5);
                    v0_11.append("\' 已经在播放中，无需切换");
                    Object[] v0_12 = new Object[0];
                    v10_6.a(v0_11.toString(), v0_12);
                    return 1;
                }
            } else {
                boolean v10_9 = timber.log.Timber.a.v("PipVideoChange");
                String v11_8 = v0_6.getName();
                Object[] v0_14 = new StringBuilder();
                v0_14.append("视频 \'");
                v0_14.append(v11_8);
                v0_14.append("\' 不在当前播放列表中");
                Object[] v0_15 = new Object[0];
                v10_9.r(v0_14.toString(), v0_15);
                return 0;
            }
        } else {
            boolean v10_2 = timber.log.Timber.a.v("PipVideoChange");
            Object[] v0_2 = new StringBuilder();
            v0_2.append("未找到关键词 \'");
            v0_2.append(p11);
            v0_2.append("\' 对应的视频");
            Object[] v0_3 = new Object[0];
            v10_2.r(v0_2.toString(), v0_3);
            return 0;
        }
    }
}
