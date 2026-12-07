package com.yunke.repository.db.dao;
public final synthetic class f implements kotlin.jvm.functions.Function1 {
    public final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl a;
    public final synthetic com.yunke.repository.db.table.NewPhraseryMaterialModel b;
    public final synthetic java.util.List c;

    public synthetic f(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, com.yunke.repository.db.table.NewPhraseryMaterialModel p2, java.util.List p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final Object invoke(Object p4)
    {
        return com.yunke.repository.db.dao.NewPhraseryDao_Impl.c(this.a, this.b, this.c, ((kotlin.coroutines.Continuation) p4));
    }
}
