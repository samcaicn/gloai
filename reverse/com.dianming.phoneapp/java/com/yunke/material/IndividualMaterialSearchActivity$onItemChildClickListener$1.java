package com.yunke.material;
public final class IndividualMaterialSearchActivity$onItemChildClickListener$1 implements com.chad.library.adapter.base.listener.OnItemChildClickListener {
    final synthetic com.yunke.material.IndividualMaterialSearchActivity a;

    IndividualMaterialSearchActivity$onItemChildClickListener$1(com.yunke.material.IndividualMaterialSearchActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        com.yunke.common.net.entity.material.MaterialEntity v6_17 = p7.getId();
        com.yunke.material.IndividualMaterialSearchActivity v3 = 0;
        if (v6_17 != com.yunke.material.R$id.image) {
            if (v6_17 != com.yunke.material.R$id.image_video) {
                if (v6_17 != com.yunke.material.R$id.send_group) {
                    if (v6_17 != com.yunke.material.R$id.ll_share) {
                        if (v6_17 == com.yunke.material.R$id.more) {
                            new com.lxj.xpopup.XPopup$Builder(this.a).Z(1).n0(10).F(p7).r(new com.yunke.material.dialog.IndividualMaterialMoreDialog(this.a, 0).d0(new com.yunke.material.IndividualMaterialSearchActivity$onItemChildClickListener$1$onItemChildClick$2(this.a, p8))).P();
                        }
                    } else {
                        com.yunke.common.net.entity.material.MaterialEntity v6_16 = new com.google.gson.Gson();
                        com.yunke.material.d1 v7_11 = com.yunke.material.IndividualMaterialSearchActivity.N(this.a);
                        if (v7_11 != null) {
                            v3 = v7_11;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        new com.yunke.material.d1(this.a, ((com.yunke.common.net.entity.material.MaterialEntity) v6_16.fromJson(v6_16.toJson(v3.getData().get(p8)), com.yunke.common.net.entity.material.MaterialEntity)), 0).show();
                        return;
                    }
                } else {
                    com.yunke.common.net.entity.material.MaterialEntity v6_21 = new java.util.ArrayList();
                    com.yunke.material.d1 v7_18 = new com.google.gson.Gson();
                    com.yunke.material.IndividualMaterialSearchActivity$onItemChildClickListener$1$onItemChildClick$2 v0_19 = com.yunke.material.IndividualMaterialSearchActivity.N(this.a);
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_19 = 0;
                    }
                    com.yunke.material.d1 v7_20 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v7_18.fromJson(v7_18.toJson(v0_19.getData().get(p8)), com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean));
                    if (v7_20 != null) {
                        v6_21.add(v7_20);
                        com.yunke.material.IndividualMaterialSearchActivity$onItemChildClickListener$1$onItemChildClick$2 v0_23 = this.a;
                        int v1_8 = com.yunke.material.IndividualMaterialSearchActivity.N(v0_23);
                        if (v1_8 != 0) {
                            v3 = v1_8;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        new com.yunke.material.a1(v0_23, v6_21, 2, ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v3.getData().get(p8)).getId()).show();
                        return;
                    }
                }
                return;
            } else {
                com.yunke.common.net.entity.material.MaterialEntity v6_1 = this.a;
                com.yunke.material.d1 v7_3 = new android.content.Intent();
                com.yunke.material.IndividualMaterialSearchActivity$onItemChildClickListener$1$onItemChildClick$2 v0_1 = this.a;
                int v1_1 = com.yunke.material.IndividualMaterialSearchActivity.N(v0_1);
                if (v1_1 != 0) {
                    v3 = v1_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v7_3.putExtra("url", ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v3.getData().get(p8)).getContent());
                v7_3.setClass(v0_1, com.yunke.material.PlayVideoActivity);
                v6_1.startActivity(v7_3);
                return;
            }
        } else {
            com.yunke.common.net.entity.material.MaterialEntity v6_4 = new com.lxj.xpopup.XPopup$Builder(this.a).e0(1);
            com.yunke.material.IndividualMaterialSearchActivity$onItemChildClickListener$1$onItemChildClick$2 v0_5 = com.yunke.material.IndividualMaterialSearchActivity.N(this.a);
            if (v0_5 != null) {
                v3 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v6_4.u(((android.widget.ImageView) p7), ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v3.getData().get(p8)).getContent(), new com.lxj.xpopup.util.e(com.yunke.material.R$drawable.default_image)).b0(0).d0(android.graphics.Color.parseColor("#000000")).P();
            return;
        }
    }
}
