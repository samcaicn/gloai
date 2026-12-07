package com.yunke.home.ui.videobank.add.local;
final class LocalVideoTabViewModel$saveVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $currentOrder;
    final synthetic int $groupId;
    final synthetic java.util.ArrayList $localMedias;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel this$0;

    public LocalVideoTabViewModel$saveVideo$1(int p1, java.util.ArrayList p2, com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel p3, int p4, kotlin.coroutines.c p5)
    {
        this.$currentOrder = p1;
        this.$localMedias = p2;
        this.this$0 = p3;
        this.$groupId = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1(this.$currentOrder, this.$localMedias, this.this$0, this.$groupId, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        String v1_5;
        com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$videoTriple$1 v6_4;
        com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$1 v5_6;
        String v1_1;
        java.util.List v7_1;
        com.yunke.base.YKAppContext v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p14);
            com.android.lib.base.data.Resource v14_16 = new java.util.ArrayList();
            String v1_2 = new kotlin.jvm.internal.Ref$IntRef();
            v1_2.element = this.$currentOrder;
            v5_6 = this.$localMedias.iterator();
            v7_1 = v14_16;
            v6_4 = v1_2;
            if (!v5_6.hasNext()) {
                if (!v7_1.isEmpty()) {
                    if (v7_1.size() != this.$localMedias.size()) {
                        com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "部分视频添加失败");
                    }
                    com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v7_1));
                    return kotlin.l.a;
                } else {
                    com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new com.yunke.home.model.exception.CheckVideoErrorException("视频添加失败")));
                    return kotlin.l.a;
                }
            } else {
                v1_5 = ((com.luck.picture.lib.entity.LocalMedia) v5_6.next());
                com.android.lib.base.data.Resource v14_15 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$videoTriple$1 v8_1 = new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$videoTriple$1(v1_5, 0);
                this.L$0 = v7_1;
                this.L$1 = v6_4;
                this.L$2 = v5_6;
                this.L$3 = v1_5;
                this.label = 1;
                p14 = kotlinx.coroutines.g.e(v14_15, v8_1, this);
                if (p14 != v0_0) {
                    com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$videoTriple$1 v8_2 = v6_4;
                    java.util.List v10 = v7_1;
                    java.util.List v7_0 = v1_5;
                    v1_1 = v5_6;
                    if (((kotlin.Triple) p14) != null) {
                        com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$1 v5_1 = new StringBuilder();
                        v5_1.append("视频分辨率：");
                        v5_1.append(((kotlin.Triple) p14));
                        com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$videoTriple$1 v6_2 = new Object[0];
                        timber.log.Timber.a.a(v5_1.toString(), v6_2);
                        com.android.lib.base.data.Resource v14_2 = kotlinx.coroutines.x0.b();
                        com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$1 v5_5 = new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$1(this.this$0, v7_0, v8_2, this.$groupId, v10, ((kotlin.Triple) p14), 0);
                        this.L$0 = v10;
                        this.L$1 = v8_2;
                        this.L$2 = v1_1;
                        this.L$3 = 0;
                        this.label = 2;
                        if (kotlinx.coroutines.g.e(v14_2, v5_5, this) != v0_0) {
                            v6_4 = v8_2;
                            v7_1 = v10;
                            v5_6 = v1_1;
                        }
                    } else {
                        v5_6 = v1_1;
                        v6_4 = v8_2;
                        v7_1 = v10;
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                v1_5 = ((com.luck.picture.lib.entity.LocalMedia) this.L$3);
                v5_6 = ((java.util.Iterator) this.L$2);
                v6_4 = ((kotlin.jvm.internal.Ref$IntRef) this.L$1);
                v7_1 = ((java.util.List) this.L$0);
                kotlin.e.b(p14);
            } else {
                if (v1_3 != 2) {
                    kotlin.l v13_1 = new IllegalStateException;
                    v13_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_1;
                } else {
                    v1_1 = ((java.util.Iterator) this.L$2);
                    com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$1 v5_10 = ((kotlin.jvm.internal.Ref$IntRef) this.L$1);
                    com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$videoTriple$1 v6_7 = ((java.util.List) this.L$0);
                    kotlin.e.b(p14);
                    v7_1 = v6_7;
                    v6_4 = v5_10;
                }
            }
        }
        return v0_0;
    }
}
