package com.yunke.home.ui.group;
final class ManageGroupViewModel$createNewGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupName;
    int label;
    final synthetic com.yunke.home.ui.group.ManageGroupViewModel this$0;

    public ManageGroupViewModel$createNewGroup$1(com.yunke.home.ui.group.ManageGroupViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupName = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.group.ManageGroupViewModel$createNewGroup$1(this.this$0, this.$groupName, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.ManageGroupViewModel$createNewGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            com.android.lib.base.data.Resource v5_10 = this.this$0;
            String v1_3 = this.$groupName;
            this.label = 1;
            p5 = v5_10.i(v1_3, this);
            if (p5 != v0_0) {
                if (!((Boolean) p5).booleanValue()) {
                    com.android.lib.base.data.Resource v5_3 = this.this$0;
                    String v1_1 = this.$groupName;
                    this.label = 2;
                    if (v5_3.a(v1_1, this) != v0_0) {
                        this.this$0.g().setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
                    } else {
                        return v0_0;
                    }
                } else {
                    this.this$0.g().setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("分组名称重复")));
                }
            }
        } else {
            if (v1_0 == 1) {
                kotlin.e.b(p5);
            } else {
                if (v1_0 != 2) {
                    kotlin.l v4_3 = new IllegalStateException;
                    v4_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_3;
                } else {
                    kotlin.e.b(p5);
                }
            }
        }
        return kotlin.l.a;
    }
}
