package com.yunke.helper.ui.materialHome;
public final class MaterialShareUtil {
    public static final com.yunke.helper.ui.materialHome.MaterialShareUtil a;
    public static final int b;

    static MaterialShareUtil()
    {
        com.yunke.helper.ui.materialHome.MaterialShareUtil.a = new com.yunke.helper.ui.materialHome.MaterialShareUtil();
        return;
    }

    private MaterialShareUtil()
    {
        return;
    }

    public final java.util.List a(com.yunke.common.net.entity.material.MaterialEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mEntity");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        int v1_0 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK;
        if ((v1_0 != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType())) && (!android.text.TextUtils.isEmpty(p5.getContent()))) {
            com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean v2_3 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
            v2_3.setContent(p5.getContent());
            v2_3.setType(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType());
            v0_2.add(v2_3);
        }
        com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean v2_4 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO;
        if ((v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType())) || (android.text.TextUtils.isEmpty(p5.getVideoUrl()))) {
            if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType())) || (p5.getPics() == null)) {
                if (v1_0 == com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType())) {
                    com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean v2_10 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                    v2_10.setImagePath(p5.getImagePath());
                    v2_10.setContent(p5.getLinkUrl());
                    v2_10.setTitle(p5.getTitle());
                    v2_10.setRemark(p5.getRemark());
                    v2_10.setType(v1_0.getType());
                    v0_2.add(v2_10);
                }
            } else {
                int v5_4 = p5.getPics().iterator();
                while (v5_4.hasNext()) {
                    int v1_3 = ((String) v5_4.next());
                    com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean v2_14 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                    v2_14.setContent(v1_3);
                    v2_14.setType(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType());
                    v0_2.add(v2_14);
                }
            }
            return v0_2;
        } else {
            int v1_7 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
            v1_7.setContent(p5.getVideoUrl());
            v1_7.setType(v2_4.getType());
            v0_2.add(v1_7);
            return v0_2;
        }
    }

    public final java.util.ArrayList b(com.yunke.common.net.entity.material.MaterialEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mEntity");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType())) {
            android.text.TextUtils.isEmpty(p5.getContent());
        }
        if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType())) || (android.text.TextUtils.isEmpty(p5.getVideoUrl()))) {
            if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType())) || (p5.getPics() == null)) {
                com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType());
                return v0_2;
            } else {
                java.util.Iterator v5_3 = p5.getPics().iterator();
                while (v5_3.hasNext()) {
                    v0_2.add(new com.yunke.common.net.entity.DownloadModel(((String) v5_3.next()), "image"));
                }
                return v0_2;
            }
        } else {
            v0_2.add(new com.yunke.common.net.entity.DownloadModel(p5.getVideoUrl(), "video"));
            return v0_2;
        }
    }

    public final void c(android.app.Activity p4, com.yunke.common.net.entity.material.MaterialEntity p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mEntity");
        java.util.ArrayList v0_2 = this.b(p5);
        if (!v0_2.isEmpty()) {
            com.yunke.service.DownloadResourcesService.e.e(p4, v0_2, new com.yunke.helper.ui.materialHome.MaterialShareUtil$getDownStartShare$1(p5, p6));
        }
        return;
    }
}
