package com.yunke.helper.utils;
public final class JiKeDataUtils {
    public static final com.yunke.helper.utils.JiKeDataUtils a = None;
    public static final String b = "JIKE";
    private static final String c = "zkstarry://starry.zeekrlife.com";
    private static final String d;
    private static final String e;
    public static final int f;

    static JiKeDataUtils()
    {
        com.yunke.helper.utils.JiKeDataUtils.a = new com.yunke.helper.utils.JiKeDataUtils();
        com.yunke.helper.utils.JiKeDataUtils.d = "https://starry-m.zeekrlife.com";
        com.yunke.helper.utils.JiKeDataUtils.e = "https://zeekr-starry-m-uat.lkhaowu.com";
        return;
    }

    private JiKeDataUtils()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.utils.JiKeDataUtils p0, kotlin.coroutines.Continuation p1)
    {
        return p0.e(p1);
    }

    public static final synthetic Object b(com.yunke.helper.utils.JiKeDataUtils p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.utils.JiKeDataUtils p0, com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.g(p1, p2, p3);
    }

    public static final synthetic Object d(com.yunke.helper.utils.JiKeDataUtils p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.j(p1, p2);
    }

    private final Object e(kotlin.coroutines.Continuation p4)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.utils.JiKeDataUtils$a(0), p4);
    }

    private final Object f(java.util.List p6, kotlin.coroutines.Continuation p7)
    {
        if (!p6.isEmpty()) {
            Object v0_3 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p7), 1);
            v0_3.initCancellability();
            com.yunke.helper.ui.task.TaskDataUtils.a.P(0, new java.util.ArrayList(p6), new com.yunke.helper.utils.JiKeDataUtils$b(v0_3), new com.yunke.helper.utils.JiKeDataUtils$c(v0_3));
            Object v6_3 = v0_3.getResult();
            if (v6_3 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p7);
            }
            return v6_3;
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object g(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p4, String p5, kotlin.coroutines.Continuation p6)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.utils.JiKeDataUtils$d(p4, p5, 0), p6);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    private final Object j(String p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.utils.JiKeDataUtils$g(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public final java.util.List h(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "materials");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            String v1_1 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v6_1.next());
            com.yunke.common.net.entity.DownloadModel v2_0 = v1_1.h();
            String v3_0 = v2_0.hashCode();
            if (v3_0 == 3143036) {
                if (v2_0.equals("file")) {
                    v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_1.f(), "file", v1_1.g()));
                }
            } else {
                if (v3_0 == 100313435) {
                    if (!v2_0.equals("image")) {
                    }
                } else {
                    if ((v3_0 == 112202875) && (v2_0.equals("video"))) {
                    }
                }
                v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_1.f(), v1_1.h()));
            }
        }
        return v0_2;
    }

    public final Object i(String p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.utils.JiKeDataUtils$e v0_2;
        if (!(p9 instanceof com.yunke.helper.utils.JiKeDataUtils$e)) {
            v0_2 = new com.yunke.helper.utils.JiKeDataUtils$e(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.utils.JiKeDataUtils$e) p9);
            Object v1_2 = ((com.yunke.helper.utils.JiKeDataUtils$e) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.utils.JiKeDataUtils$e) p9).e = (v1_2 - -2147483648);
            }
        }
        Object v9_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.utils.JiKeDataUtils$getJikeInfo$3$1 v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_3 = new StringBuilder();
            v9_3.append("--getJikeInfo---cus_id--");
            v9_3.append(p8);
            com.yunke.util.j.c("getJikeInfo", v9_3.toString());
            Object v9_6 = com.blankj.utilcode.util.n0.w(p8, "customerId");
            com.yunke.helper.utils.JiKeDataUtils$getJikeInfo$3$1 v2_3 = "";
            if (v9_6 == null) {
                v9_6 = "";
            }
            Object v8_1 = com.blankj.utilcode.util.n0.w(p8, "followAdminId");
            if (v8_1 != null) {
                v2_3 = v8_1;
            }
            if ((v9_6.length() != 0) && (v2_3.length() != 0)) {
                v0_2.a = v9_6;
                v0_2.b = v2_3;
                v0_2.e = 2;
                Object v8_5 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(v0_2), 1);
                v8_5.initCancellability();
                com.yunke.common.net.d.H().j(new com.yunke.common.net.request.JiKeInfoBody().setCustomerId(v9_6).setFollowAdminId(v2_3)).enqueue(new com.yunke.helper.utils.JiKeDataUtils$getJikeInfo$3$1(v8_5));
                Object v8_6 = v8_5.getResult();
                if (v8_6 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(v0_2);
                }
                if (v8_6 != v1_1) {
                    return v8_6;
                }
            } else {
                Object v8_7 = kotlinx.coroutines.Dispatchers.getMain();
                Object v9_12 = new com.yunke.helper.utils.JiKeDataUtils$f(0);
                v0_2.e = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v8_7, v9_12, v0_2) != v1_1) {
                    return 0;
                }
            }
            return v1_1;
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p8 = ((String) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    return v9_1;
                }
            }
        }
        return 0;
    }

    public final void k(com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "result");
        if (com.yunke.helper.util.g.P()) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.utils.JiKeDataUtils$i(0), 3, 0);
            return;
        } else {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.utils.JiKeDataUtils$h(0), 3, 0);
            return;
        }
    }

    public final void l(android.content.Context p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        try {
            String v1_7 = com.yunke.helper.utils.JiKeDataUtils.d;
            String v2_7 = new StringBuilder();
            v2_7.append("startJiKeActivity---url--");
            v2_7.append(v1_7);
            v2_7.append(p7);
            com.yunke.util.j.c("JIKE", v2_7.toString());
            String v2_3 = android.net.Uri.parse("zkstarry://starry.zeekrlife.com").buildUpon();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append(v1_7);
            v4_1.append(p7);
            StringBuilder v7_3 = v2_3.appendQueryParameter("routeUrl", v4_1.toString()).build();
            String v1_3 = new StringBuilder();
            v1_3.append("打印结果验证--");
            v1_3.append(v7_3);
            com.yunke.util.j.c("JIKE", v1_3.toString());
            String v1_6 = new android.content.Intent("android.intent.action.VIEW", v7_3);
            v1_6.addFlags(268435456);
            p6.startActivity(v1_6);
            return;
        } catch (String v6_1) {
            String v6_2 = v6_1.getMessage();
            StringBuilder v7_6 = new StringBuilder();
            v7_6.append("startJiKeActivity---error--");
            v7_6.append(v6_2);
            com.yunke.util.j.c("JIKE", v7_6.toString());
            return;
        }
    }

    public final void m(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "result");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.utils.JiKeDataUtils$j(p8, 0), 3, 0);
        return;
    }
}
