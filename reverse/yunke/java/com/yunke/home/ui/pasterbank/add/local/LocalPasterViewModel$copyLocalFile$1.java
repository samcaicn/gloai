package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterViewModel$copyLocalFile$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $data;
    final synthetic Long $groupId;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel this$0;

    public LocalPasterViewModel$copyLocalFile$1(java.util.List p1, Long p2, com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p3, kotlin.coroutines.c p4)
    {
        this.$data = p1;
        this.$groupId = p2;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$copyLocalFile$1(this.$data, this.$groupId, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$copyLocalFile$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v3_4 = new IllegalStateException;
            v3_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_4;
        } else {
            kotlin.e.b(p4);
            com.android.lib.base.data.Resource v4_1 = this.$data.iterator();
            while (v4_1.hasNext()) {
                Boolean v0_5 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v4_1.next());
                com.yunke.home.model.db.dao.PasterMaterialDao v1_0 = this.$groupId;
                if (v1_0 != null) {
                    v0_5.setGroupId(v1_0.longValue());
                }
                com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).pasterMaterialDao().addVoiceMaterial(v0_5);
            }
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(d4.a.a(1)));
            return kotlin.l.a;
        }
    }
}
