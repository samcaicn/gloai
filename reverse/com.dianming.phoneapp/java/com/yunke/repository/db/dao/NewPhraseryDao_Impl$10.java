package com.yunke.repository.db.dao;
 class NewPhraseryDao_Impl$10 implements java.util.concurrent.Callable {
    final synthetic com.yunke.repository.db.dao.NewPhraseryDao_Impl this$0;
    final synthetic com.yunke.repository.db.table.NewPhraseryMaterialModel val$material;

    NewPhraseryDao_Impl$10(com.yunke.repository.db.dao.NewPhraseryDao_Impl p1, com.yunke.repository.db.table.NewPhraseryMaterialModel p2)
    {
        this.this$0 = p1;
        this.val$material = p2;
        return;
    }

    public bridge synthetic Object call()
    {
        return this.call();
    }

    public kotlin.Unit call()
    {
        com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).beginTransaction();
        try {
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.h(this.this$0).insert(this.val$material);
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).setTransactionSuccessful();
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).endTransaction();
            return kotlin.Unit.INSTANCE;
        } catch (Throwable v0_3) {
            com.yunke.repository.db.dao.NewPhraseryDao_Impl.e(this.this$0).endTransaction();
            throw v0_3;
        }
    }
}
