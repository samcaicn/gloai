package com.yunke.home.ui.interactionbank.detail;
final class InteractionViewModel$getInteractionDetailList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    final synthetic int $pageNo;
    final synthetic int $type;
    final synthetic String $typeName;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.detail.InteractionViewModel this$0;

    public InteractionViewModel$getInteractionDetailList$1(com.yunke.home.ui.interactionbank.detail.InteractionViewModel p1, int p2, int p3, int p4, String p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$type = p3;
        this.$pageNo = p4;
        this.$typeName = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$getInteractionDetailList$1(this.this$0, this.$groupId, this.$type, this.$pageNo, this.$typeName, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.detail.InteractionViewModel$getInteractionDetailList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        com.yunke.home.ui.interactionbank.detail.InteractionViewModel v7_1;
        String v6_1;
        com.yunke.home.ui.interactionbank.detail.InteractionViewModel v9;
        java.util.List v5_1;
        StringBuilder v3_1;
        String v4_2;
        java.util.List v1_4;
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p13);
            String v4_6 = com.yunke.home.ui.interactionbank.detail.InteractionViewModel.a(this.this$0);
            java.util.List v5_0 = this.$groupId;
            String v6_0 = this.$type;
            com.yunke.home.ui.interactionbank.detail.InteractionViewModel v7_0 = (this.$pageNo * com.yunke.home.ui.interactionbank.detail.InteractionViewModel.b(this.this$0));
            int v8 = com.yunke.home.ui.interactionbank.detail.InteractionViewModel.b(this.this$0);
            this.label = 1;
            v9 = this;
            p13 = v4_6.g(v5_0, v6_0, v7_0, v8, this);
            if (p13 != v0_0) {
                v7_1 = v9.this$0;
                v4_2 = ((Iterable) p13).iterator();
                v6_1 = v9.$typeName;
                v1_4 = new java.util.ArrayList(kotlin.collections.p.t(((Iterable) p13), 10));
                if (!v4_2.hasNext()) {
                    java.util.List v1_6 = ((java.util.List) v1_4);
                    com.android.lib.base.data.Resource v13_8 = v9.$type;
                    Object[] v0_1 = v9.$pageNo;
                    int v2_1 = v9.$groupId;
                    StringBuilder v3_7 = new StringBuilder();
                    v3_7.append("list=");
                    v3_7.append(v1_6);
                    v3_7.append(", type:");
                    v3_7.append(v13_8);
                    v3_7.append(", page:");
                    v3_7.append(v0_1);
                    v3_7.append(", groupId:");
                    v3_7.append(v2_1);
                    Object[] v0_3 = new Object[0];
                    timber.log.Timber.a.a(v3_7.toString(), v0_3);
                    com.yunke.home.ui.interactionbank.detail.InteractionViewModel.c(v9.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v1_6));
                    return kotlin.l.a;
                } else {
                    v3_1 = ((com.yunke.home.model.db.table.InteractionMaterialEntity) v4_2.next());
                    kotlin.l v12_3 = com.yunke.home.ui.interactionbank.detail.InteractionViewModel.a(v7_1);
                    long v10 = v3_1.getId();
                    v9.L$0 = v7_1;
                    v9.L$1 = v6_1;
                    v9.L$2 = v1_4;
                    v9.L$3 = v4_2;
                    v9.L$4 = v3_1;
                    v9.L$5 = v1_4;
                    v9.label = 2;
                    p13 = v12_3.h(v10, v9);
                    if (p13 != v0_0) {
                        v5_1 = v1_4;
                        kotlin.l v12_6 = new com.yunke.home.model.vo.InteractionDetailVO;
                        v12_6(v6_1, v3_1, ((java.util.List) p13));
                        v1_4.add(v12_6);
                        v1_4 = v5_1;
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p13);
                v9 = this;
            } else {
                if (v1_2 != 2) {
                    kotlin.l v12_5 = new IllegalStateException;
                    v12_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_5;
                } else {
                    v1_4 = ((java.util.Collection) this.L$5);
                    v3_1 = ((com.yunke.home.model.db.table.InteractionMaterialEntity) this.L$4);
                    v4_2 = ((java.util.Iterator) this.L$3);
                    v5_1 = ((java.util.Collection) this.L$2);
                    v6_1 = ((String) this.L$1);
                    v7_1 = ((com.yunke.home.ui.interactionbank.detail.InteractionViewModel) this.L$0);
                    kotlin.e.b(p13);
                    v9 = this;
                }
            }
        }
        return v0_0;
    }
}
