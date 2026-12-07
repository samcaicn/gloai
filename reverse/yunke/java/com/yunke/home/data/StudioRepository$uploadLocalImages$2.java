package com.yunke.home.data;
final class StudioRepository$uploadLocalImages$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.studio.model.StudioLiveConfig $config;
    int label;

    public StudioRepository$uploadLocalImages$2(com.yunke.api.studio.model.StudioLiveConfig p1, kotlin.coroutines.c p2)
    {
        this.$config = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.StudioRepository$uploadLocalImages$2(this.$config, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.StudioRepository$uploadLocalImages$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v11_5 = new IllegalStateException;
            v11_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v11_5;
        } else {
            kotlin.e.b(p12);
            kotlin.l v11_1 = this.$config.getComponents();
            String v12_2 = new java.util.ArrayList();
            kotlin.l v11_2 = v11_1.iterator();
            while (v11_2.hasNext()) {
                int v0_1 = v11_2.next();
                if ((v0_1 instanceof com.yunke.api.studio.model.ImageComponent)) {
                    v12_2.add(v0_1);
                }
            }
            kotlin.l v11_3 = v12_2.size();
            int v1_1 = 0;
            while (v1_1 < v11_3) {
                com.yunke.api.studio.model.ImageComponent v2_0 = v12_2.get(v1_1);
                v1_1++;
                com.yunke.api.studio.model.ImageComponent v2_1 = ((com.yunke.api.studio.model.ImageComponent) v2_0);
                java.util.List v3_0 = v2_1.getImagePathList();
                java.util.ArrayList v4_1 = new java.util.ArrayList(kotlin.collections.p.t(v3_0, 10));
                java.util.List v3_1 = v3_0.iterator();
                while (v3_1.hasNext()) {
                    String v5_0 = ((String) v3_1.next());
                    if (kotlin.text.t.F(v5_0, "/", 0, 2, 0)) {
                        timber.log.Timber$a v6_5 = new java.io.File(v5_0).getName();
                        timber.log.Timber$a v7_2 = System.currentTimeMillis();
                        Object[] v9_6 = new StringBuilder();
                        v9_6.append("livem/room/images/");
                        v9_6.append(v7_2);
                        v9_6.append("_");
                        v9_6.append(v6_5);
                        timber.log.Timber$a v6_6 = v9_6.toString();
                        if (com.yunke.base.YKAppContext.Companion.getContext().getOSSClient().putObject(new com.alibaba.sdk.android.oss.model.PutObjectRequest("yk-livem", v6_6, v5_0)) == null) {
                            timber.log.Timber$a v7_8 = new StringBuilder();
                            v7_8.append("图片上传OSS返回空: ");
                            v7_8.append(v5_0);
                            String v8_10 = new Object[0];
                            timber.log.Timber.a.r(v7_8.toString(), v8_10);
                        } else {
                            timber.log.Timber$a v7_11 = new StringBuilder();
                            v7_11.append("https://yk-livem-cdn.yunkecn.com/");
                            v7_11.append(v6_6);
                            timber.log.Timber$a v6_8 = v7_11.toString();
                            String v8_13 = new StringBuilder();
                            v8_13.append("图片上传OSS成功: ");
                            v8_13.append(v5_0);
                            v8_13.append(" -> ");
                            v8_13.append(v6_8);
                            Object[] v9_2 = new Object[0];
                            timber.log.Timber.a.a(v8_13.toString(), v9_2);
                            v5_0 = v6_8;
                        }
                    }
                    v4_1.add(v5_0);
                }
                v2_1.setImagePathList(kotlin.collections.CollectionsKt___CollectionsKt.H0(v4_1));
            }
            return kotlin.l.a;
        }
    }
}
