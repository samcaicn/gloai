package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$checkVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.ArrayList $localMedias;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$checkVideo$1(java.util.ArrayList p1, com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p2, kotlin.coroutines.c p3)
    {
        this.$localMedias = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$checkVideo$1(this.$localMedias, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$checkVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p23)
    {
        com.yunke.base.YKAppContext v2_1;
        java.util.List v5_0;
        java.util.Iterator v4_0;
        String v6_1;
        com.android.lib.base.data.Resource v1_2 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.YKAppContext v2_3 = this.label;
        if (v2_3 == null) {
            kotlin.e.b(p23);
            com.yunke.base.YKAppContext v2_10 = new java.util.ArrayList();
            v4_0 = this.$localMedias.iterator();
            v5_0 = v2_10;
        } else {
            if (v2_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_1 = ((com.luck.picture.lib.entity.LocalMedia) this.L$2);
                v4_0 = ((java.util.Iterator) this.L$1);
                v5_0 = ((java.util.List) this.L$0);
                kotlin.e.b(p23);
                v6_1 = p23;
                String v6_2 = ((kotlin.Triple) v6_1);
                if (v6_2 != null) {
                    Object[] v8_2 = new StringBuilder();
                    v8_2.append("视频分辨率：");
                    v8_2.append(v6_2);
                    Object[] v8_4 = new Object[0];
                    timber.log.Timber.a.a(v8_2.toString(), v8_4);
                    String v12 = v2_1.getFileName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "getFileName(...)");
                    String v13 = v2_1.getRealPath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13, "getRealPath(...)");
                    java.util.Date v14_1 = new java.util.Date();
                    java.util.Date v15_1 = new java.util.Date();
                    long v16 = v2_1.getDuration();
                    com.yunke.base.YKAppContext v2_4 = v2_1.getFileName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "getFileName(...)");
                    v5_0.add(new com.yunke.home.model.db.table.VideoMaterialEntity(0, 0, v12, v13, v14_1, v15_1, v16, v2_4, 0, 259, 0));
                } else {
                    return kotlin.l.a;
                }
            }
        }
        if (!v4_0.hasNext()) {
            if (!v5_0.isEmpty()) {
                if (v5_0.size() != this.$localMedias.size()) {
                    com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "部分视频不符合规范，音频采样率需48Khz或44.1Khz");
                }
                com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v5_0));
                return kotlin.l.a;
            } else {
                com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new com.yunke.home.model.exception.CheckVideoErrorException("所选视频不符合规范，音频采样率需48Khz或44.1Khz")));
                return kotlin.l.a;
            }
        } else {
            v2_1 = ((com.luck.picture.lib.entity.LocalMedia) v4_0.next());
            String v6_0 = kotlinx.coroutines.x0.b();
            String v7_1 = new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$checkVideo$1$videoTriple$1(v2_1, 0);
            this.L$0 = v5_0;
            this.L$1 = v4_0;
            this.L$2 = v2_1;
            this.label = 1;
            v6_1 = kotlinx.coroutines.g.e(v6_0, v7_1, this);
            if (v6_1 != v1_2) {
            } else {
                return v1_2;
            }
        }
    }
}
