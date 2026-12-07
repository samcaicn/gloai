package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioUIHelper$captureAndUploadThumbnail$thumbnailUrl$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.graphics.Bitmap $bitmap;
    Object L$0;
    int label;

    public StudioUIHelper$captureAndUploadThumbnail$thumbnailUrl$1(android.graphics.Bitmap p1, kotlin.coroutines.c p2)
    {
        this.$bitmap = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper$captureAndUploadThumbnail$thumbnailUrl$1(this.$bitmap, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper$captureAndUploadThumbnail$thumbnailUrl$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        Exception v0_2;
        Exception v0_0 = kotlin.coroutines.intrinsics.a.e();
        StringBuilder v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p9);
                String v9_1 = com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper.a(com.yunke.home.ui.liveStream.quicklive.studio.StudioUIHelper.a, this.$bitmap);
                if (v9_1 != null) {
                    try {
                        String v5 = v9_1.getAbsolutePath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "getAbsolutePath(...)");
                        this.L$0 = v9_1;
                        this.label = 1;
                        StringBuilder v1_2 = com.yunke.base.model.OssUploadManager.INSTANCE.uploadFile(v5, this);
                    } catch (Exception v0_1) {
                        v0_2 = v9_1;
                        String v9_2 = v0_1;
                    }
                    if (v1_2 != v0_0) {
                        v0_2 = v9_1;
                        p9 = v1_2;
                        v0_2.delete();
                        this.$bitmap.recycle();
                        if (((String) p9) == null) {
                            return 0;
                        } else {
                            StringBuilder v1_7 = new StringBuilder();
                            v1_7.append("https://yk-livem-cdn.yunkecn.com/");
                            v1_7.append(((String) p9));
                            return v1_7.toString();
                        }
                    } else {
                        return v0_0;
                    }
                } else {
                    StringBuilder v1_3 = new Object[0];
                    timber.log.Timber.a.r("保存截图文件失败", v1_3);
                    this.$bitmap.recycle();
                    return 0;
                }
            } else {
                if (v1_1 != 1) {
                    String v8_2 = new IllegalStateException;
                    v8_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_2;
                } else {
                    v0_2 = ((java.io.File) this.L$0);
                    kotlin.e.b(p9);
                }
            }
        } catch (String v9_2) {
        }
        Object[] v2_1 = new Object[0];
        timber.log.Timber.a.f(v9_2, "上传截图失败", v2_1);
        v0_2.delete();
        this.$bitmap.recycle();
        return 0;
    }
}
