package com.yunke.helper.utils;
public final class AddMaterialNewsUtil {
    public static final com.yunke.helper.utils.AddMaterialNewsUtil a;
    public static final int b;

    static AddMaterialNewsUtil()
    {
        com.yunke.helper.utils.AddMaterialNewsUtil.a = new com.yunke.helper.utils.AddMaterialNewsUtil();
        return;
    }

    private AddMaterialNewsUtil()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.utils.AddMaterialNewsUtil p0, android.app.Activity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.e(p1, p2);
    }

    public static synthetic com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener d(com.yunke.helper.utils.AddMaterialNewsUtil p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        return p1.c(p2, p3, p4, p5, p6, p7);
    }

    private final Object e(android.app.Activity p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getMain(), new com.yunke.helper.utils.AddMaterialNewsUtil$requestMediaPermissions$2(p4, 0), p5);
    }

    public static synthetic void g(com.yunke.helper.utils.AddMaterialNewsUtil p1, android.app.Activity p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function0 p7, kotlin.jvm.functions.Function0 p8, boolean p9, int p10, Object p11)
    {
        if ((p10 & 2) != 0) {
            p3 = 0;
        }
        if ((p10 & 4) != 0) {
            p4 = 0;
        }
        if ((p10 & 8) != 0) {
            p5 = 0;
        }
        if ((p10 & 16) != 0) {
            p6 = 0;
        }
        if ((p10 & 32) != 0) {
            p7 = 0;
        }
        if ((p10 & 64) != 0) {
            p8 = 0;
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        p1.f(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public final Object b(android.app.Activity p6, int p7, boolean p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.utils.AddMaterialNewsUtil$a v0_2;
        if (!(p9 instanceof com.yunke.helper.utils.AddMaterialNewsUtil$a)) {
            v0_2 = new com.yunke.helper.utils.AddMaterialNewsUtil$a(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.utils.AddMaterialNewsUtil$a) p9);
            Object v1_2 = ((com.yunke.helper.utils.AddMaterialNewsUtil$a) p9).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.utils.AddMaterialNewsUtil$a) p9).f = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.MainCoroutineDispatcher v9_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.utils.AddMaterialNewsUtil$choosePhoto$2 v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v0_2.a = p6;
            v0_2.b = p7;
            v0_2.c = p8;
            v0_2.f = 1;
            v9_1 = this.e(p6, v0_2);
            if (v9_1 != v1_1) {
                if (((Boolean) v9_1).booleanValue()) {
                    kotlinx.coroutines.MainCoroutineDispatcher v9_4 = kotlinx.coroutines.Dispatchers.getMain();
                    com.yunke.helper.utils.AddMaterialNewsUtil$choosePhoto$2 v2_2 = new com.yunke.helper.utils.AddMaterialNewsUtil$choosePhoto$2(p6, p7, p8, 0);
                    v0_2.a = 0;
                    v0_2.f = 2;
                    Object v6_2 = kotlinx.coroutines.BuildersKt.withContext(v9_4, v2_2, v0_2);
                    if (v6_2 != v1_1) {
                        return v6_2;
                    }
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            }
        } else {
            if (v2_0 == 1) {
                p8 = v0_2.c;
                p7 = v0_2.b;
                p6 = ((android.app.Activity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                    return v9_1;
                }
            }
        }
        return v1_1;
    }

    public final com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener c(kotlin.jvm.functions.Function0 p8, kotlin.jvm.functions.Function0 p9, kotlin.jvm.functions.Function0 p10, kotlin.jvm.functions.Function0 p11, kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function0 p13)
    {
        return new com.yunke.helper.utils.AddMaterialNewsUtil$createListener$1(p8, p9, p10, p11, p12, p13);
    }

    public final void f(android.app.Activity p9, kotlin.jvm.functions.Function0 p10, kotlin.jvm.functions.Function0 p11, kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function0 p13, kotlin.jvm.functions.Function0 p14, kotlin.jvm.functions.Function0 p15, boolean p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "activity");
        com.yunke.helper.dialog.AddScriptLibraryTypeDialog v12_1 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(p9).M(v12_1).N(v12_1).r(new com.yunke.helper.dialog.AddScriptLibraryTypeDialog(p9, p16).j0(this.c(p10, p11, p12, p13, p14, p15))).P();
        return;
    }

    public final void h(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "message");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), kotlinx.coroutines.Dispatchers.getMain(), 0, new com.yunke.helper.utils.AddMaterialNewsUtil$b(p8, 0), 2, 0);
        return;
    }

    public final Object i(java.util.List p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.utils.AddMaterialNewsUtil$upDateFile$2(p4, 0), p5);
    }
}
