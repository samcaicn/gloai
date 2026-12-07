package com.yunke.rpa.windows;
final class KsFloatWindow$setupWebView$3$shouldInterceptRequest$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.webkit.WebResourceRequest $request;
    final synthetic String $url;
    int label;

    public KsFloatWindow$setupWebView$3$shouldInterceptRequest$1(String p1, android.webkit.WebResourceRequest p2, kotlin.coroutines.c p3)
    {
        this.$url = p1;
        this.$request = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1(this.$url, this.$request, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.l v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3 v1_11 = this.label;
        try {
            if (v1_11 == null) {
                kotlin.e.b(p10);
                com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3 v1_9 = new okhttp3.i$a().n(this.$url);
                int v4_2 = this.$request.getRequestHeaders();
                if (v4_2 != 0) {
                    int v4_4 = v4_2.entrySet().iterator();
                    while (v4_4.hasNext()) {
                        String v5_1 = ((java.util.Map$Entry) v4_4.next());
                        android.content.Intent v6_3 = ((String) v5_1.getKey());
                        String v5_3 = ((String) v5_1.getValue());
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3);
                        String v7_3 = v6_3.toLowerCase(java.util.Locale.ROOT);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "toLowerCase(...)");
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_3, "user-agent")) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                            v1_9.a(v6_3, v5_3);
                        }
                    }
                }
                v1_9.a("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36");
                v1_9.a("Accept", "application/json, text/plain, */*");
                v1_9.a("Referer", "https://live.kuaishou.com/");
                int v4_9 = android.webkit.CookieManager.getInstance().getCookie("https://live.kuaishou.com");
                if (v4_9 != 0) {
                    if (v4_9.length() != 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_9);
                        v1_9.a("Cookie", v4_9);
                    } else {
                    }
                }
                com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3 v1_14;
                kotlinx.coroutines.a2 v10_12 = ((okhttp3.OkHttpClient) com.yunke.rpa.windows.r.d.getValue()).a(v1_9.b()).execute();
                com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3 v1_13 = v10_12.h();
                if (v1_13 == null) {
                    v1_14 = 0;
                } else {
                    v1_14 = v1_13.string();
                }
                if (kotlin.text.t.F(this.$url, "https://live.kuaishou.com/live_api/liveroom/websocketinfo", 0, 2, 0)) {
                    String v5_15 = android.net.Uri.parse(this.$url).getQueryParameter("liveStreamId");
                    if ((v10_12.H() != 200) || (v1_14 == null)) {
                        try {
                            com.yunke.rpa.windows.r.f = 0;
                        } catch (kotlinx.coroutines.a2 v10_10) {
                            throw v10_10;
                        }
                    } else {
                        kotlinx.coroutines.a2 v10_17 = ((com.yunke.rpa.model.KSResult) com.yunke.base.utils.JsonUtils.a.a(v1_14, com.yunke.rpa.model.KSResult));
                        if ((v10_17 == null) || ((v10_17.getData().getResult() != 1) || ((v10_17.getData().getToken().length() <= 0) || (v10_17.getData().getWebsocketUrls().isEmpty())))) {
                        } else {
                            v10_17.getData().setLiveStreamId(v5_15);
                            com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3 v1_4 = com.yunke.base.YKAppContext.Companion.getContext();
                            android.content.Intent v6_1 = new android.content.Intent("com.yunke.ks.wss");
                            v6_1.putExtra("data", v10_17.getData());
                            v1_4.sendBroadcast(v6_1);
                            kotlinx.coroutines.a2 v10_3 = kotlinx.coroutines.x0.c();
                            com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3 v1_8 = new com.yunke.rpa.windows.KsFloatWindow$setupWebView$3$shouldInterceptRequest$1$3(v5_15, 0);
                            this.label = 1;
                            if (kotlinx.coroutines.g.e(v10_3, v1_8, this) != v0_0) {
                            } else {
                                return v0_0;
                            }
                        }
                    }
                } else {
                    try {
                        com.yunke.rpa.windows.r.f = 0;
                        return kotlin.l.a;
                    } catch (Object v9_3) {
                        throw v9_3;
                    }
                }
            } else {
                if (v1_11 != 1) {
                    Object v9_4 = new IllegalStateException;
                    v9_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_4;
                } else {
                    kotlin.e.b(p10);
                }
            }
        } catch (Object v9_5) {
            timber.log.Timber.a.v("KsFloatWindow").s(v9_5);
        } catch (Object v9_7) {
            try {
                com.yunke.rpa.windows.r.f = 0;
                throw v9_7;
            } catch (Object v9_8) {
                throw v9_8;
            }
        }
        return kotlin.l.a;
    }
}
