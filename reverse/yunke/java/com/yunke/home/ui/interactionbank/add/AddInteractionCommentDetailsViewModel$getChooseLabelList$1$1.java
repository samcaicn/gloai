package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$getChooseLabelList$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $localList;
    final synthetic java.util.List $selectedList;
    int label;

    public AddInteractionCommentDetailsViewModel$getChooseLabelList$1$1(java.util.List p1, java.util.List p2, kotlin.coroutines.c p3)
    {
        this.$selectedList = p1;
        this.$localList = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getChooseLabelList$1$1(this.$selectedList, this.$localList, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getChooseLabelList$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v10_3 = new IllegalStateException;
            v10_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v10_3;
        } else {
            kotlin.e.b(p11);
            java.util.List v0_1 = this.$selectedList;
            kotlin.l v10_1 = this.$localList;
            String v11_4 = com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().keywordDao().getAll().iterator();
            while (v11_4.hasNext()) {
                com.yunke.home.model.db.table.KeywordEntity v1_2 = ((com.yunke.home.model.db.table.KeywordEntity) v11_4.next());
                int v2 = 1;
                if ((v0_1 != null) && (((v0_1.isEmpty() ^ v2) == 1) && (v0_1.contains(v1_2.getName())))) {
                    v2 = 0;
                }
                v10_1.add(new com.yunke.home.model.vo.ChooseLabelVO(v1_2.getName(), 0, 0, v2, 6, 0));
            }
            return kotlin.l.a;
        }
    }
}
