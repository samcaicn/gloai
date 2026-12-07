package com.yunke.rpa.data;
final class RoomInfoRepository$parseKSWssInfo$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomUrl;
    Object L$0;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$parseKSWssInfo$2(String p1, com.yunke.rpa.data.h p2, kotlin.coroutines.c p3)
    {
        this.$roomUrl = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$parseKSWssInfo$2(this.$roomUrl, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$parseKSWssInfo$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p18)
    {
        int v1_0;
        com.yunke.rpa.model.KSWebSocketInfo v2_0;
        int v1_7 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.model.KSWebSocketInfo v2_7 = this.label;
        try {
            if (v2_7 == null) {
                kotlin.e.b(p18);
                int v6_14;
                com.yunke.rpa.model.KSWebSocketInfo v2_9 = com.android.sdk.net.NetContext.Companion.get().httpClient().a(new okhttp3.i$a().h("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7").h("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36").h("Connection", "close").h("Accept-Language", "zh-CN,zh;q=0.9").n(this.$roomUrl).f().b()).execute();
                if (!v2_9.P()) {
                    v6_14 = 0;
                } else {
                    int v6_13 = v2_9.h();
                    if (v6_13 == 0) {
                    } else {
                        v6_14 = v6_13.string();
                    }
                }
                com.yunke.rpa.model.KSWebSocketInfo v2_10 = kotlin.collections.CollectionsKt___CollectionsKt.k0(v2_9.N("Set-Cookie"), ";", 0, 0, 0, 0, 0, 62, 0);
                if (v2_10.length() != 0) {
                    com.yunke.rpa.data.h v7_9 = timber.log.Timber.a;
                    int v8_6 = new StringBuilder();
                    v8_6.append("httpResult:");
                    v8_6.append(v6_14);
                    String v9_2 = new Object[0];
                    v7_9.p(v8_6.toString(), v9_2);
                    if (v6_14 != 0) {
                        if (v6_14.length() != 0) {
                            int v6_16;
                            int v8_10 = java.util.regex.Pattern.compile("\"liveStream\":\\{\"id\":\"([\\w\\d-_]+)\"");
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_10, "compile(...)");
                            int v6_15 = v8_10.matcher(v6_14);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_15, "matcher(...)");
                            if (!v6_15.find()) {
                                v6_16 = 0;
                            } else {
                                v6_16 = v6_15.group(1);
                            }
                            if (v6_16 != 0) {
                                if (v6_16.length() != 0) {
                                    com.yunke.rpa.data.h v7_0 = this.this$0;
                                    this.L$0 = v6_16;
                                    this.label = 1;
                                    v7_0.getClass();
                                    v2_0 = com.yunke.rpa.data.h.a(v6_16, v2_10);
                                    if (v2_0 != v1_7) {
                                        v1_0 = v6_16;
                                    } else {
                                        return v1_7;
                                    }
                                } else {
                                }
                            }
                            int v1_1 = new Object[0];
                            v7_9.r("liveStreamId:empty", v1_1);
                        } else {
                        }
                    }
                    return 0;
                } else {
                    com.yunke.rpa.model.KSWebSocketInfo v2_2 = new Object[0];
                    timber.log.Timber.a.p("cookie empty", v2_2);
                    return 0;
                }
            } else {
                if (v2_7 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_0 = ((String) this.L$0);
                    kotlin.e.b(p18);
                    v2_0 = p18;
                }
            }
        } catch (String v0_8) {
            timber.log.Timber.a.s(v0_8);
            return 0;
        }
        com.yunke.rpa.model.KSWebSocketInfo v2_3 = ((com.yunke.rpa.model.KSWebSocketInfo) v2_0);
        if (v2_3 != null) {
            this.this$0.getClass();
            String v0_6 = com.yunke.rpa.data.h.n();
            int v6_1 = new StringBuilder();
            v6_1.append("pageId:");
            v6_1.append(v0_6);
            String v4_0 = new Object[0];
            timber.log.Timber.a.a(v6_1.toString(), v4_0);
            String v4_3 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.d0(v2_3.getWebsocketUrls()));
            if (v4_3 != null) {
                return new com.yunke.api.rpa.model.KSWssInfo(v4_3, v2_3.getToken(), v0_6, v1_0);
            } else {
                return 0;
            }
        } else {
            com.yunke.rpa.model.KSWebSocketInfo v2_6 = new Object[0];
            timber.log.Timber.a.r("ksWebSocketInfo:empty", v2_6);
            return 0;
        }
    }
}
