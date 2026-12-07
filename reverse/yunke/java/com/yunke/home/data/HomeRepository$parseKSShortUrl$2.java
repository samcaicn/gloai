package com.yunke.home.data;
final class HomeRepository$parseKSShortUrl$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $copyString;
    int label;

    public HomeRepository$parseKSShortUrl$2(String p1, kotlin.coroutines.c p2)
    {
        this.$copyString = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HomeRepository$parseKSShortUrl$2(this.$copyString, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$parseKSShortUrl$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Exception v1_5 = new IllegalStateException;
            v1_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_5;
        } else {
            kotlin.e.b(p2);
            Object[] v0_3 = 0;
            try {
                Exception v1_4;
                Exception v1_2 = java.util.regex.Pattern.compile("https://([A-Za-z0-9]+)\\.kuaishou\\.com/([A-Za-z0-9]+)").matcher(this.$copyString);
            } catch (Exception v1_3) {
                timber.log.Timber.a.s(v1_3);
                return v0_3;
            }
            if (!v1_2.find()) {
                v1_4 = 0;
            } else {
                v1_4 = v1_2.group();
            }
            if (v1_4 != null) {
                try {
                    if (v1_4.length() != 0) {
                        Object[] v0_2 = new Object[0];
                        timber.log.Timber.a.a(v1_4, v0_2);
                        return v1_4;
                    } else {
                    }
                } catch (timber.log.Timber$a v2_5) {
                    v0_3 = v1_4;
                    v1_3 = v2_5;
                    timber.log.Timber.a.s(v1_3);
                    return v0_3;
                }
            }
            return 0;
        }
    }
}
