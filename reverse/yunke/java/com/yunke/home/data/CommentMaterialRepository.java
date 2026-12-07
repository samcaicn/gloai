package com.yunke.home.data;
public final class CommentMaterialRepository {

    public CommentMaterialRepository()
    {
        return;
    }

    public final Object a(int p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.CommentMaterialRepository$delete$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object b(int p3, int p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.CommentMaterialRepository$getList$2(p4, p3, 0), p5);
    }

    public final Object c(int p3, String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.CommentMaterialRepository$rename$2(p3, p4, 0), p5);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object d(com.yunke.home.model.db.table.CommentMaterialEntity p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.CommentMaterialRepository$saveInteraction$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object e(String p3, int p4, int p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.CommentMaterialRepository$search$2(p3, p5, p4, 0), p6);
    }
}
