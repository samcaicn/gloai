package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$checkQx$1$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment b;

    HomeMaterialFragment$checkQx$1$2(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$2(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        androidx.fragment.app.FragmentActivity v1_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = this.a;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(10000, this) == v1_0) {
                return v1_0;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
            }
        }
        if (this.b.isAdded()) {
            if (this.b.getActivity() != null) {
                if (!com.yunke.helper.utils.k.d(this.b.requireActivity())) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    if (com.hjq.permissions.g0.j(this.b.requireActivity(), new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) {
                        com.yunke.util.j.a("当前工作手机-----", "白名单保活了");
                        return kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.util.j.a("当前工作手机-----", "开始请求白名单保活");
                        androidx.fragment.app.FragmentActivity v1_4 = this.b.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireActivity()");
                        com.yunke.util.WorkPhonePermissionsUtil.a.a(v1_4);
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
            }
        }
        com.yunke.util.j.a("当前工作手机-----", "Fragment已分离，跳过白名单保活检查");
        return kotlin.Unit.INSTANCE;
    }
}
