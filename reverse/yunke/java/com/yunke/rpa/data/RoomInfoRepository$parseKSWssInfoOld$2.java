package com.yunke.rpa.data;
final class RoomInfoRepository$parseKSWssInfoOld$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomUrl;
    int label;
    final synthetic com.yunke.rpa.data.h this$0;

    public RoomInfoRepository$parseKSWssInfoOld$2(String p1, com.yunke.rpa.data.h p2, kotlin.coroutines.c p3)
    {
        this.$roomUrl = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.data.RoomInfoRepository$parseKSWssInfoOld$2(this.$roomUrl, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.RoomInfoRepository$parseKSWssInfoOld$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            String v12_4 = new IllegalStateException;
            v12_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v12_4;
        } else {
            kotlin.e.b(p13);
            com.yunke.api.rpa.model.KSWssInfo v2_16;
            com.yunke.api.rpa.model.KSWssInfo v2_14 = com.android.sdk.net.NetContext.Companion.get().httpClient().a(new okhttp3.i$a().h("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7").h("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36").h("Connection", "close").h("Accept-Language", "zh-CN,zh;q=0.9").n(this.$roomUrl).f().b()).execute();
            if (!v2_14.P()) {
                v2_16 = 0;
            } else {
                com.yunke.api.rpa.model.KSWssInfo v2_15 = v2_14.h();
                if (v2_15 == null) {
                } else {
                    v2_16 = v2_15.string();
                }
            }
            timber.log.Timber$a v3_10 = timber.log.Timber.a;
            String v4_6 = new StringBuilder();
            v4_6.append("httpResult:");
            v4_6.append(v2_16);
            String v6_2 = new Object[0];
            v3_10.p(v4_6.toString(), v6_2);
            if (v2_16 != null) {
                if (v2_16.length() != 0) {
                    String v4_12;
                    String v4_10 = java.util.regex.Pattern.compile("\"liveStream\":\\{\"id\":\"([\\w\\d-_]+)\"");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "compile(...)");
                    String v4_11 = v4_10.matcher(v2_16);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "matcher(...)");
                    if (!v4_11.find()) {
                        v4_12 = 0;
                    } else {
                        v4_12 = v4_11.group(1);
                    }
                    String v6_5 = new StringBuilder();
                    v6_5.append("liveStreamId:");
                    v6_5.append(v4_12);
                    String v8_2 = new Object[0];
                    v3_10.a(v6_5.toString(), v8_2);
                    if (v4_12 != null) {
                        if (v4_12.length() != 0) {
                            String v0_2;
                            String v6_9 = java.util.regex.Pattern.compile("\"websocketInfo\"\\s*:\\s*(\\{[^}]*\\})");
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "compile(...)");
                            String v1_1 = v6_9.matcher(v2_16);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "matcher(...)");
                            if (!v1_1.find()) {
                                v0_2 = 0;
                            } else {
                                v0_2 = v1_1.group(1);
                            }
                            if (v0_2 != null) {
                                if (v0_2.length() != 0) {
                                    String v1_4 = new StringBuilder();
                                    v1_4.append("wssInfo:");
                                    v1_4.append(v0_2);
                                    com.yunke.api.rpa.model.KSWssInfo v2_2 = new Object[0];
                                    v3_10.a(v1_4.toString(), v2_2);
                                    String v1_7 = new org.json.JSONObject(v0_2);
                                    String v0_4 = v1_7.getJSONArray("webSocketAddresses");
                                    if (v0_4.length() != 0) {
                                        String v0_6 = kotlin.text.t.B(v0_4.get(0).toString(), "\/", "/", 0, 4, 0);
                                        String v1_8 = v1_7.getString("token");
                                        this.this$0.getClass();
                                        String v12_2 = com.yunke.rpa.data.h.n();
                                        com.yunke.api.rpa.model.KSWssInfo v2_7 = new StringBuilder();
                                        v2_7.append("pageId:");
                                        v2_7.append(v12_2);
                                        Object[] v5_0 = new Object[0];
                                        v3_10.a(v2_7.toString(), v5_0);
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                                        return new com.yunke.api.rpa.model.KSWssInfo(v0_6, v1_8, v12_2, v4_12);
                                    } else {
                                        return 0;
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                }
            }
            return 0;
        }
    }
}
