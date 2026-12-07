package com.yunke.home.data;
public final class VideoMaterialRepository {

    public VideoMaterialRepository()
    {
        return;
    }

    public final Object a(int p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$deleteGroup$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object b(int p3, String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$deleteVideo$2(p4, p3, 0), p5);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object c(kotlin.coroutines.c p3)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$getAllGroup$2(0), p3);
    }

    public final Object d(int p3, int p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$getAllVideoMaterialGroup$2(p3, p4, 0), p5);
    }

    public final Object e(int p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$getVideoByGroupId$2(p3, 0), p4);
    }

    public final Object f(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$isGroupExist$2(p3, 0), p4);
    }

    public final Object g(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$newGroup$2(p3, 0), p4);
    }

    public final Object h(com.yunke.home.model.db.table.VideoMaterialEntity p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$newVideoMaterial$2(p3, 0), p4);
    }

    public final Object i(int p3, String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$renameGroup$2(p4, p3, 0), p5);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object j(int p3, String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$renameVideo$2(p4, p3, 0), p5);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }

    public final Object k(int p3, int p4, kotlin.coroutines.c p5)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.VideoMaterialRepository$updateOrder$2(p3, p4, 0), p5);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }
}
