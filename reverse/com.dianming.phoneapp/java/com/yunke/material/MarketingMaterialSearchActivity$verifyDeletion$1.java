package com.yunke.material;
public final class MarketingMaterialSearchActivity$verifyDeletion$1 extends com.yunke.net.a {
    final synthetic int a;
    final synthetic com.yunke.material.MarketingMaterialSearchActivity b;
    final synthetic com.yunke.common.net.entity.material.MaterialEntity c;

    MarketingMaterialSearchActivity$verifyDeletion$1(int p1, com.yunke.material.MarketingMaterialSearchActivity p2, com.yunke.common.net.entity.material.MaterialEntity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        if ((p3 == null) || ((!p3.getMessage().equals("success")) || (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000")))) {
            com.yunke.helper.util.f.a("素材异常，请稍后重试！");
            return;
        } else {
            com.yunke.helper.util.f.a("素材已被删除！");
            this.b.refresh();
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.LogUtils.a.c("网络异常！");
        com.yunke.helper.util.f.a("网络异常！");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        com.yunke.util.LogUtils.a.c(com.yunke.util.GsonUtils.a.d(p5));
        if ((p5 != null) && (p5.getData() != null)) {
            if (((com.yunke.common.net.entity.material.MaterialEntity) p5.getData()).getIsDel() != null) {
                java.util.ArrayList v5_7 = ((com.yunke.common.net.entity.material.MaterialEntity) p5.getData()).getIsDel();
                if ((v5_7 == null) || (v5_7.intValue() != 1)) {
                    com.yunke.helper.util.f.a("素材已被删除！");
                    this.b.refresh();
                    return;
                }
            }
            if (this.a != 0) {
                java.util.ArrayList v5_11 = new java.util.ArrayList();
                int v0_13 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK;
                if ((v0_13 != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.c.getType())) && (!android.text.TextUtils.isEmpty(this.c.getContent()))) {
                    int v1_17 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                    v1_17.setContent(this.c.getContent());
                    v1_17.setType(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType());
                    v5_11.add(v1_17);
                }
                int v1_18 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO;
                if ((v1_18 != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.c.getType())) || (android.text.TextUtils.isEmpty(this.c.getVideoUrl()))) {
                    if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.c.getType())) || (this.c.getPics() == null)) {
                        if (v0_13 == com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(this.c.getType())) {
                            int v1_26 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                            v1_26.setImagePath(this.c.getImagePath());
                            v1_26.setContent(this.c.getLinkUrl());
                            v1_26.setTitle(this.c.getTitle());
                            v1_26.setRemark(this.c.getRemark());
                            v1_26.setType(v0_13.getType());
                            v5_11.add(v1_26);
                        }
                    } else {
                        int v0_5 = this.c.getPics().iterator();
                        while (v0_5.hasNext()) {
                            int v1_3 = ((String) v0_5.next());
                            com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean v2_1 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                            v2_1.setContent(v1_3);
                            v2_1.setType(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType());
                            v5_11.add(v2_1);
                        }
                    }
                } else {
                    int v0_8 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                    v0_8.setContent(this.c.getVideoUrl());
                    v0_8.setType(v1_18.getType());
                    v5_11.add(v0_8);
                }
                new com.yunke.material.a1(this.b, v5_11, 0, this.c.getId()).show();
                return;
            } else {
                new com.yunke.material.d1(this.b, this.c, 1).show();
                return;
            }
        }
        com.yunke.helper.util.f.a("素材已被删除！");
        this.b.refresh();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
