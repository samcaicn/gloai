package com.yunke.base.utils;
final class WorkPhonePermissionsUtil$grantAllPermissionOnMoto$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.content.Context $context;
    int label;

    public WorkPhonePermissionsUtil$grantAllPermissionOnMoto$1(android.content.Context p1, kotlin.coroutines.c p2)
    {
        this.$context = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.base.utils.WorkPhonePermissionsUtil$grantAllPermissionOnMoto$1(this.$context, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.base.utils.WorkPhonePermissionsUtil$grantAllPermissionOnMoto$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        android.content.Context v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p12);
            android.content.Context v1_1 = this.$context;
            String v5 = "android.permission.READ_MEDIA_IMAGES";
            String v7 = "android.permission.READ_MEDIA_VIDEO";
            java.util.List v3_2 = kotlin.collections.o.m(new String[] {"android.permission.CAMERA", "android.permission.SYSTEM_ALERT_WINDOW"}));
            this.label = 1;
            if (com.yunke.base.utils.WorkPhonePermissionsUtil.a.e(v1_1, v3_2, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v11_2 = new IllegalStateException;
                v11_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_2;
            } else {
                kotlin.e.b(p12);
            }
        }
        return kotlin.l.a;
    }
}
