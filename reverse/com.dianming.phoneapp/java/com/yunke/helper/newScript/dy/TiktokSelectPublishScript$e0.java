package com.yunke.helper.newScript.dy;
final class TiktokSelectPublishScript$e0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    TiktokSelectPublishScript$e0(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.newScript.dy.TiktokSelectPublishScript$e0(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.dy.TiktokSelectPublishScript$e0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p11);
            try {
                String v11_9;
                StringBuilder v0_4 = new java.net.URI(kotlin.text.StringsKt.trim(this.b).toString());
                String v11_7 = v0_4.getScheme();
            } catch (Exception) {
                StringBuilder v0_6 = new StringBuilder();
                v0_6.append("URL格式非法：");
                v0_6.append(v11_7);
                return v0_6.toString();
            }
            if (v11_7 == null) {
                v11_9 = 0;
            } else {
                v11_9 = v11_7.toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v11_9, "http")) || (kotlin.jvm.internal.Intrinsics.areEqual(v11_9, "https"))) {
                String v11_12 = v0_4.getHost();
                if ((v11_12 != null) && (v11_12.length() != 0)) {
                    if (!kotlin.text.StringsKt.equals(v11_12, "localhost", 1)) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_12, "host");
                        if (!kotlin.text.StringsKt.endsWith(v11_12, ".localhost", 1)) {
                            try {
                                StringBuilder v0_14 = java.net.InetAddress.getAllByName(v11_12);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "addresses");
                                int v3_1 = v0_14.length;
                                int v5 = 0;
                            } catch (Exception) {
                                StringBuilder v0_16 = new StringBuilder();
                                v0_16.append("主机无法解析：");
                                v0_16.append(v11_12);
                                return v0_16.toString();
                            }
                            while (v5 < v3_1) {
                                int v7_2;
                                boolean v6_1 = v0_14[v5];
                                int v7_0 = v6_1.getHostAddress();
                                if ((v7_0 == 0) || ((!kotlin.text.StringsKt.startsWith$default(v7_0, "fc", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v7_0, "fd", 0, 2, 0)))) {
                                    v7_2 = 0;
                                } else {
                                    v7_2 = 1;
                                }
                                if ((!v6_1.isLoopbackAddress()) && ((!v6_1.isSiteLocalAddress()) && ((!v6_1.isAnyLocalAddress()) && ((!v6_1.isLinkLocalAddress()) && ((!v6_1.isMulticastAddress()) && (v7_2 == 0)))))) {
                                    v5++;
                                } else {
                                    StringBuilder v0_2 = new StringBuilder();
                                    v0_2.append("禁止使用内网/保留地址：");
                                    v0_2.append(v11_12);
                                    return v0_2.toString();
                                }
                            }
                            return 0;
                        }
                    }
                    return "禁止使用本机地址";
                } else {
                    return "URL缺少主机地址";
                }
            } else {
                return "仅允许 http/https 链接";
            }
        }
    }
}
