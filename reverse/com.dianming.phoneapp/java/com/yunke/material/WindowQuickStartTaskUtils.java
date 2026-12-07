package com.yunke.material;
public final class WindowQuickStartTaskUtils {
    public static final com.yunke.material.WindowQuickStartTaskUtils a;

    static WindowQuickStartTaskUtils()
    {
        com.yunke.material.WindowQuickStartTaskUtils.a = new com.yunke.material.WindowQuickStartTaskUtils();
        return;
    }

    private WindowQuickStartTaskUtils()
    {
        return;
    }

    public final void a(android.app.Activity p8, com.yunke.common.net.entity.material.MaterialEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "materialEntity");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p9.getType())) {
            if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p9.getType())) {
                if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p9.getType())) {
                    if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p9.getType())) {
                        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE == com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p9.getType())) {
                            com.yunke.common.utils.f.b();
                            v5_1.add(new com.yunke.common.net.entity.DownloadModel(p9.getFileUrl(), "file", p9.getRemark()));
                            com.yunke.service.DownloadResourcesService.e.h(p8, 0, 0, v5_1, new com.yunke.material.WindowQuickStartTaskUtils$startTask$4(p9, p8));
                        }
                    } else {
                        com.yunke.common.net.entity.DownloadModel v8_5 = p9.getVideoUrl();
                        if (!android.text.TextUtils.isEmpty(v8_5)) {
                            String v0_23 = new StringBuilder();
                            v0_23.append("---当前下载的链接TYPE_VIDEO");
                            v0_23.append(v8_5);
                            com.yunke.util.j.c("wxz", v0_23.toString());
                            com.yunke.common.utils.f.b();
                            v5_1.add(new com.yunke.common.net.entity.DownloadModel(p9.getVideoUrl(), "video"));
                            com.yunke.service.DownloadResourcesService.e.h(p8, 0, 0, v5_1, new com.yunke.material.WindowQuickStartTaskUtils$startTask$3(p9, p8));
                            return;
                        } else {
                            com.yunke.helper.a0.n().p().c0("视频下载地址为空！");
                            return;
                        }
                    }
                } else {
                    String v0_26 = p9.getPics().get(0);
                    com.yunke.service.DownloadResourcesService$Companion v1_22 = new StringBuilder();
                    v1_22.append("---当前下载的链接TYPE_PIC");
                    v1_22.append(v0_26);
                    com.yunke.util.j.c("wxz", v1_22.toString());
                    v5_1.add(new com.yunke.common.net.entity.DownloadModel(((String) p9.getPics().get(0)), "image"));
                    com.yunke.common.utils.f.b();
                    com.yunke.service.DownloadResourcesService.e.h(p8, 0, 0, v5_1, new com.yunke.material.WindowQuickStartTaskUtils$startTask$2(p9, p8));
                    return;
                }
            } else {
                if (android.text.TextUtils.isEmpty(p9.getImagePath())) {
                    if (com.yunke.helper.task.m4.E4(p9.getImagePath(), p9.getTitle(), p9.getRemark(), p9.getLinkUrl())) {
                        p8.finish();
                        return;
                    }
                } else {
                    String v0_7 = p9.getImagePath();
                    com.yunke.service.DownloadResourcesService$Companion v1_7 = new StringBuilder();
                    v1_7.append("---当前下载的链接TYPE_LINK");
                    v1_7.append(v0_7);
                    com.yunke.util.j.c("wxz", v1_7.toString());
                    v5_1.add(new com.yunke.common.net.entity.DownloadModel(p9.getImagePath(), "thumbnails"));
                    com.yunke.service.DownloadResourcesService.e.f(p8, 0, v5_1, new com.yunke.material.WindowQuickStartTaskUtils$startTask$1(p9, p8));
                    return;
                }
            }
        } else {
            if (com.yunke.helper.task.m4.f4(p9.getType(), p9.getContent())) {
                p8.finish();
                return;
            }
        }
        return;
    }
}
