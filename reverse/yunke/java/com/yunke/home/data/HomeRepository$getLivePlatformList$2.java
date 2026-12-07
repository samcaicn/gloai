package com.yunke.home.data;
final class HomeRepository$getLivePlatformList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getLivePlatformList$2(com.yunke.home.data.HomeRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public static synthetic boolean a(j4.l p0, Object p1)
    {
        return com.yunke.home.data.HomeRepository$getLivePlatformList$2.invokeSuspend$lambda$0(p0, p1);
    }

    private static final boolean invokeSuspend$lambda$0(j4.l p0, Object p1)
    {
        return ((Boolean) p0.invoke(p1)).booleanValue();
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HomeRepository$getLivePlatformList$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$getLivePlatformList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        com.yunke.home.data.HomeRepository$getLivePlatformList$2$1 v9_6;
        com.yunke.home.data.g v0_0 = kotlin.coroutines.intrinsics.a.e();
        boolean v1_0 = this.label;
        Object v3 = 0;
        try {
            if (!v1_0) {
                kotlin.e.b(p9);
                if ((com.yunke.home.data.HomeRepository.a(this.this$0) == null) || ((System.currentTimeMillis() - com.yunke.home.data.HomeRepository.b(this.this$0)) >= 120000)) {
                    com.yunke.home.data.HomeRepository$getLivePlatformList$2$1 v9_4 = new com.yunke.home.data.HomeRepository$getLivePlatformList$2$companyConfig$result$1(this.this$0, 0);
                    this.label = 1;
                    p9 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v9_4, this, 1, 0);
                    if (p9 != v0_0) {
                        v9_6 = ((com.yunke.home.model.response.CompanyConfig) p9);
                        if (((com.yunke.home.model.response.CompanyConfig) p9) == null) {
                            v3 = v9_6;
                        } else {
                            com.yunke.home.data.HomeRepository.h(this.this$0, ((com.yunke.home.model.response.CompanyConfig) p9));
                            com.yunke.home.data.HomeRepository.i(this.this$0, System.currentTimeMillis());
                            com.yunke.api.home.DigitalPersonConfigManager.a.j(((com.yunke.home.model.response.CompanyConfig) p9).isDigitalHumanOpen());
                        }
                    } else {
                        return v0_0;
                    }
                } else {
                    v9_6 = com.yunke.home.data.HomeRepository.a(this.this$0);
                }
            } else {
                if (v1_0 != 1) {
                    java.util.List v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    kotlin.e.b(p9);
                }
            }
        } catch (com.yunke.home.data.HomeRepository$getLivePlatformList$2$1 v9_8) {
            timber.log.Timber.a.s(v9_8);
        }
        java.util.List v8_3 = this.this$0.v();
        if ((v3 != null) && (v3.getTiktokPhoneNumber() <= 0)) {
            v8_3.removeIf(new com.yunke.home.data.g(com.yunke.home.data.HomeRepository$getLivePlatformList$2$1.INSTANCE));
        }
        return v8_3;
    }
}
