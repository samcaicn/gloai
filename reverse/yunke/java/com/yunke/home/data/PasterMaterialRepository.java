package com.yunke.home.data;
public final class PasterMaterialRepository {

    public PasterMaterialRepository()
    {
        return;
    }

    public final Object a(long p3, kotlin.coroutines.c p5)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$deleteGroup$2(p3, 0), p5);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object b(long p3, String p5, kotlin.coroutines.c p6)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$deleteVideo$2(p3, p5, 0), p6);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object c(kotlin.coroutines.c p3)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$getAllGroup$2(0), p3);
    }

    public final Object d(int p3, int p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$getAllPasterMaterialGroup$2(p3, p4, 0), p5);
    }

    public final Object e(long p3, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$getListByGroupId$2(p3, 0), p5);
    }

    public final Object f(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$isGroupExist$2(p3, 0), p4);
    }

    public final Object g(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$newGroup$2(p3, 0), p4);
    }

    public final Object h(long p3, String p5, kotlin.coroutines.c p6)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$renameGroup$2(p5, p3, 0), p6);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object i(long p3, String p5, kotlin.coroutines.c p6)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$renameVideo$2(p5, p3, 0), p6);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object j(long p3, int p5, kotlin.coroutines.c p6)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.PasterMaterialRepository$updateOrder$2(p3, p5, 0), p6);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }
}
