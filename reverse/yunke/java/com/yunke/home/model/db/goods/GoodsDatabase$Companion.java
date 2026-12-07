package com.yunke.home.model.db.goods;
public final class GoodsDatabase$Companion {

    private GoodsDatabase$Companion()
    {
        return;
    }

    public synthetic GoodsDatabase$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.model.db.goods.GoodsDatabase get(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        return this.getInstance();
    }

    public final com.yunke.home.model.db.goods.GoodsDatabase getInstance()
    {
        com.yunke.home.model.db.goods.GoodsDatabase v0_0 = com.yunke.home.model.db.goods.GoodsDatabase.access$getInstance$cp();
        if (v0_0 != null) {
            return v0_0;
        } else {
            try {
                com.yunke.home.model.db.goods.GoodsDatabase v0_5 = com.yunke.home.model.db.goods.GoodsDatabase.access$getInstance$cp();
            } catch (com.yunke.home.model.db.goods.GoodsDatabase v0_6) {
                throw v0_6;
            }
            if (v0_5 == null) {
                com.yunke.home.model.db.goods.GoodsDatabase v0_4 = androidx.room.Room.databaseBuilder(com.yunke.base.YKAppContext.Companion.getContext(), com.yunke.home.model.db.goods.GoodsDatabase, "yk_goods.db").allowMainThreadQueries().build();
                com.yunke.home.model.db.goods.GoodsDatabase.access$setInstance$cp(((com.yunke.home.model.db.goods.GoodsDatabase) v0_4));
                v0_5 = ((com.yunke.home.model.db.goods.GoodsDatabase) v0_4);
            }
            return v0_5;
        }
    }
}
