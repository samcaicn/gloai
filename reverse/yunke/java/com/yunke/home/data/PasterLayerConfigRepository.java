package com.yunke.home.data;
public final class PasterLayerConfigRepository {
    public final kotlin.c a;
    public final kotlin.c b;

    public PasterLayerConfigRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.PasterLayerConfigRepository$dao$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.data.PasterLayerConfigRepository$groupDao$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.model.db.dao.PasterLayerConfigDao a(com.yunke.home.data.PasterLayerConfigRepository p0)
    {
        return p0.h();
    }

    public static final synthetic com.yunke.home.model.db.dao.PasterLayerGroupDao b(com.yunke.home.data.PasterLayerConfigRepository p0)
    {
        return p0.i();
    }

    public final Object c(long p4, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$deleteByGroupId$2(this, p4, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object d(long p4, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$deleteById$2(this, p4, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object e(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$getAllGroup$2(this, 0), p4);
    }

    public final Object f(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$getConfigByName$2(this, p4, 0), p5);
    }

    public final Object g(long p4, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$getConfigsByGroupId$2(this, p4, 0), p6);
    }

    public final com.yunke.home.model.db.dao.PasterLayerConfigDao h()
    {
        return ((com.yunke.home.model.db.dao.PasterLayerConfigDao) this.a.getValue());
    }

    public final com.yunke.home.model.db.dao.PasterLayerGroupDao i()
    {
        return ((com.yunke.home.model.db.dao.PasterLayerGroupDao) this.b.getValue());
    }

    public final Object j(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$hasConfigByName$2(this, p4, 0), p5);
    }

    public final Object k(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$isGroupExist$2(this, p4, 0), p5);
    }

    public final Object l(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$newGroup$2(p4, this, 0), p5);
    }

    public final Object m(long p8, String p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$rename$2(this, p8, p10, 0), p11);
    }

    public final Object n(long p8, String p10, kotlin.coroutines.c p11)
    {
        kotlin.l v7_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$renameGroup$2(this, p10, p8, 0), p11);
        if (v7_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v7_2;
        }
    }

    public final Object o(com.yunke.home.model.db.table.PasterLayerConfigEntity p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$saveLayerConfig$2(p4, this, 0), p5);
    }

    public final Object p(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$searchGroup$2(this, p4, 0), p5);
    }

    public final Object q(com.yunke.home.model.db.table.PasterLayerConfigEntity p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterLayerConfigRepository$updateLayerConfig$2(p4, this, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }
}
