package com.yunke.home.ui.interactionbank.local;
final class LocalInteractionTabViewModel$getAllGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel this$0;

    public LocalInteractionTabViewModel$getAllGroup$1(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel$getAllGroup$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel$getAllGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_1;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_2 = this.label;
        try {
            if (v1_2 == 0) {
                kotlin.e.b(p9);
                timber.log.Timber$a v9_8 = new java.util.ArrayList();
                int v1_0 = com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel.a(this.this$0);
                this.L$0 = v9_8;
                this.label = 1;
                int v1_1 = v1_0.d(this);
                if (v1_1 != v0_0) {
                    v0_1 = v9_8;
                    p9 = v1_1;
                    if (!((java.util.List) p9).isEmpty()) {
                        timber.log.Timber$a v9_3 = ((java.util.List) p9).iterator();
                        while (v9_3.hasNext()) {
                            int v1_12 = ((com.yunke.home.model.db.table.InteractionMaterialGroupEntity) v9_3.next());
                            v0_1.add(new com.yunke.home.model.vo.GroupVO(v1_12.getGroupName(), String.valueOf(v1_12.getId()), 0, 4, 0));
                        }
                    }
                    com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_1));
                    int v1_8 = new StringBuilder();
                    v1_8.append("groupList: ");
                    v1_8.append(v0_1);
                    int v1_10 = new Object[0];
                    timber.log.Timber.a.a(v1_8.toString(), v1_10);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    kotlin.l v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    v0_1 = ((java.util.List) this.L$0);
                    kotlin.e.b(p9);
                }
            }
        } catch (String v0_4) {
            timber.log.Timber$a v9_9 = v0_4;
            timber.log.Timber.a.s(v9_9);
            com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v9_9));
        }
        return kotlin.l.a;
    }
}
