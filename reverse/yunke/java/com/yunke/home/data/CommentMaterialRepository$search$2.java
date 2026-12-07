package com.yunke.home.data;
final class CommentMaterialRepository$search$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $offset;
    final synthetic int $pageSize;
    int label;

    public CommentMaterialRepository$search$2(String p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.$name = p1;
        this.$pageSize = p2;
        this.$offset = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.CommentMaterialRepository$search$2(this.$name, this.$pageSize, this.$offset, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.CommentMaterialRepository$search$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_3 = new IllegalStateException;
            v3_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_3;
        } else {
            kotlin.e.b(p4);
            String v4_2 = com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().commentMaterialDao();
            String v0_1 = this.$name;
            int v1_1 = new StringBuilder();
            v1_1.append("%");
            v1_1.append(v0_1);
            v1_1.append("%");
            return v4_2.search(v1_1.toString(), this.$pageSize, this.$offset);
        }
    }
}
