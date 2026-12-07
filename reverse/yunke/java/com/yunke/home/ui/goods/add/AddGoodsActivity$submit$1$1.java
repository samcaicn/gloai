package com.yunke.home.ui.goods.add;
final class AddGoodsActivity$submit$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $detailPicUrls;
    final synthetic java.util.List $mainPicUrls;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $uploadFailed;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.goods.add.AddGoodsActivity this$0;

    public AddGoodsActivity$submit$1$1(com.yunke.home.ui.goods.add.AddGoodsActivity p1, java.util.List p2, kotlin.jvm.internal.Ref$BooleanRef p3, java.util.List p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$mainPicUrls = p2;
        this.$uploadFailed = p3;
        this.$detailPicUrls = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1$1(this.this$0, this.$mainPicUrls, this.$uploadFailed, this.$detailPicUrls, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        java.util.Iterator v1_3;
        java.util.Iterator v1_0;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p11);
            v1_0 = com.yunke.home.ui.goods.add.AddGoodsActivity.y(this.this$0).iterator();
            while (v1_0.hasNext()) {
                Object v11_8 = ((String) v1_0.next());
                if (!kotlin.text.t.F(v11_8, "http", 0, 2, 0)) {
                    this.L$0 = v1_0;
                    this.label = 1;
                    p11 = com.yunke.base.model.OssUploadManager.INSTANCE.uploadFile(v11_8, this);
                    if (p11 == v0) {
                        return v0;
                    } else {
                        if (((String) p11) != null) {
                            com.yunke.base.model.OssUploadManager v8_0 = this.$mainPicUrls;
                            StringBuilder v9_1 = new StringBuilder();
                            v9_1.append("https://yk-livem-cdn.yunkecn.com/");
                            v9_1.append(((String) p11));
                            v8_0.add(v9_1.toString());
                        } else {
                            this.$uploadFailed.element = 1;
                            break;
                        }
                    }
                } else {
                    this.$mainPicUrls.add(v11_8);
                }
            }
            if (!this.$uploadFailed.element) {
                v1_3 = com.yunke.home.ui.goods.add.AddGoodsActivity.v(this.this$0).iterator();
                while (v1_3.hasNext()) {
                    Object v11_20 = ((String) v1_3.next());
                    if (!kotlin.text.t.F(v11_20, "http", 0, 2, 0)) {
                        this.L$0 = v1_3;
                        this.label = 2;
                        p11 = com.yunke.base.model.OssUploadManager.INSTANCE.uploadFile(v11_20, this);
                        if (p11 == v0) {
                            return v0;
                        } else {
                            while (((String) p11) != null) {
                                com.yunke.base.model.OssUploadManager v8_4 = this.$detailPicUrls;
                                StringBuilder v9_3 = new StringBuilder();
                                v9_3.append("https://yk-livem-cdn.yunkecn.com/");
                                v9_3.append(((String) p11));
                                v8_4.add(v9_3.toString());
                            }
                            this.$uploadFailed.element = 1;
                            break;
                        }
                    } else {
                        this.$detailPicUrls.add(v11_20);
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_0 = ((java.util.Iterator) this.L$0);
                kotlin.e.b(p11);
            } else {
                if (v1_2 != 2) {
                    kotlin.jvm.internal.Ref$BooleanRef v10_1 = new IllegalStateException;
                    v10_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_1;
                } else {
                    v1_3 = ((java.util.Iterator) this.L$0);
                    kotlin.e.b(p11);
                }
            }
        }
        return kotlin.l.a;
    }
}
