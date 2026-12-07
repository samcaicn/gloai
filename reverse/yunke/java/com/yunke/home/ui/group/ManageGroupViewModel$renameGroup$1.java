package com.yunke.home.ui.group;
final class ManageGroupViewModel$renameGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic String $newName;
    int label;
    final synthetic com.yunke.home.ui.group.ManageGroupViewModel this$0;

    public ManageGroupViewModel$renameGroup$1(com.yunke.home.ui.group.ManageGroupViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$newName = p2;
        this.$groupId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.ManageGroupViewModel$renameGroup$1(this.this$0, this.$newName, this.$groupId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.ManageGroupViewModel$renameGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            com.android.lib.base.data.Resource v4_9 = this.this$0;
            String v1_3 = this.$newName;
            this.label = 1;
            p4 = v4_9.i(v1_3, this);
            if (p4 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        if (!((Boolean) p4).booleanValue()) {
            this.this$0.k(this.$groupId, this.$newName);
            this.this$0.g().setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
        } else {
            this.this$0.g().setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("分组已存在")));
        }
        return kotlin.l.a;
    }
}
