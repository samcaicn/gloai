package com.yunke.base.model;
public final class OssUploadManager {
    public static final com.yunke.base.model.OssUploadManager INSTANCE;

    static OssUploadManager()
    {
        com.yunke.base.model.OssUploadManager.INSTANCE = new com.yunke.base.model.OssUploadManager();
        return;
    }

    private OssUploadManager()
    {
        return;
    }

    public final Object uploadAudioFile(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.base.model.OssUploadManager$uploadAudioFile$2(p3, 0), p4);
    }

    public final Object uploadFile(String p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.base.model.OssUploadManager$uploadFile$2(p3, 0), p4);
    }
}
