package com.yunke.rpa.data;
final class RoomInfoRepository$getLiveStreamId$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomUrl;
    int label;

    public RoomInfoRepository$getLiveStreamId$2(String p1, kotlin.coroutines.c p2)
    {
        this.$roomUrl = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$getLiveStreamId$2(this.$roomUrl, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$getLiveStreamId$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            timber.log.Timber$a v11_3 = new IllegalStateException;
            v11_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v11_3;
        } else {
            kotlin.e.b(p12);
            String v0_9;
            timber.log.Timber$a v11_9 = com.android.sdk.net.NetContext.Companion.get().httpClient().a(new okhttp3.i$a().h("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7").h("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36").h("Connection", "close").h("Accept-Language", "zh-CN,zh;q=0.9").n(this.$roomUrl).f().b()).execute();
            if (!v11_9.P()) {
                v0_9 = 0;
            } else {
                String v0_8 = v11_9.h();
                if (v0_8 == null) {
                } else {
                    v0_9 = v0_8.string();
                }
            }
            if (kotlin.collections.CollectionsKt___CollectionsKt.k0(v11_9.N("Set-Cookie"), ";", 0, 0, 0, 0, 0, 62, 0).length() != 0) {
                timber.log.Timber$a v11_12 = timber.log.Timber.a;
                int v2_7 = new StringBuilder();
                v2_7.append("httpResult:");
                v2_7.append(v0_9);
                String v3_6 = new Object[0];
                v11_12.p(v2_7.toString(), v3_6);
                if (v0_9 != null) {
                    if (v0_9.length() != 0) {
                        String v0_12;
                        int v2_11 = java.util.regex.Pattern.compile("\"liveStream\":\\{\"id\":\"([\\w\\d-_]+)\"");
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "compile(...)");
                        String v0_10 = v2_11.matcher(v0_9);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "matcher(...)");
                        if (!v0_10.find()) {
                            v0_12 = 0;
                        } else {
                            v0_12 = v0_10.group(1);
                        }
                        if (v0_12 != null) {
                            if (v0_12.length() != 0) {
                                return v0_12;
                            } else {
                            }
                        }
                        Object[] v1_0 = new Object[0];
                        v11_12.r("liveStreamId:empty", v1_0);
                    } else {
                    }
                }
                return 0;
            } else {
                Object[] v1_1 = new Object[0];
                timber.log.Timber.a.p("cookie empty", v1_1);
                return 0;
            }
        }
    }
}
