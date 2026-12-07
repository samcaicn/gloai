package com.yunke.home.data;
final class HomeRepository$parseRoomUrlByShortUrl$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $shortUrl;
    int label;

    public HomeRepository$parseRoomUrlByShortUrl$2(String p1, kotlin.coroutines.c p2)
    {
        this.$shortUrl = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.HomeRepository$parseRoomUrlByShortUrl$2(this.$shortUrl, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$parseRoomUrlByShortUrl$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            int v7_6 = new IllegalStateException;
            v7_6("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_6;
        } else {
            kotlin.e.b(p8);
            try {
                Exception v0_8 = com.android.sdk.net.NetContext.Companion.get().httpClient().a(new okhttp3.i$a().n(this.$shortUrl).a("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7").a("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36").a("Connection", "close").a("Accept-Language", "zh-CN,zh;q=0.9").a("accept-encoding", "gzip, deflate, br, zstd").g().b()).execute().W().k().toString();
                String v1_6 = v0_8.substring(0, kotlin.text.StringsKt__StringsKt.U(v0_8, "?", 0, 0, 6, 0));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "substring(...)");
                int v7_17 = kotlin.text.t.B(v1_6, "http://", "https://", 0, 4, 0);
                String v1_8 = new StringBuilder();
                v1_8.append("url = ");
                v1_8.append(v7_17);
                timber.log.Timber$a v8_5 = new Object[0];
                timber.log.Timber.a.a(v1_8.toString(), v8_5);
                return v7_17;
            } catch (Exception v0_10) {
                timber.log.Timber.a.s(v0_10);
                return 0;
            }
        }
    }
}
