package com.yunke.material.frag;
public final class IndividualMaterialFragment$onItemChildClickListener$1 implements com.chad.library.adapter.base.listener.OnItemChildClickListener {
    final synthetic com.yunke.material.frag.IndividualMaterialFragment a;

    IndividualMaterialFragment$onItemChildClickListener$1(com.yunke.material.frag.IndividualMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p7, android.view.View p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.common.net.entity.material.MaterialEntity v7_17 = p8.getId();
        com.yunke.material.frag.IndividualMaterialFragment v4 = 0;
        if (v7_17 != com.yunke.material.R$id.image) {
            if (v7_17 != com.yunke.material.R$id.image_video) {
                if (v7_17 != com.yunke.material.R$id.send_group) {
                    if (v7_17 != com.yunke.material.R$id.ll_share) {
                        if (v7_17 == com.yunke.material.R$id.more) {
                            com.yunke.common.net.entity.material.MaterialEntity v7_13 = new com.lxj.xpopup.XPopup$Builder(this.a.getContext()).Z(1).n0(10).F(p8);
                            com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2 v0_18 = this.a.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "requireContext()");
                            v7_13.r(new com.yunke.material.dialog.IndividualMaterialMoreDialog(v0_18, 0, 2, 0).d0(new com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2(this.a, p9))).P();
                        }
                    } else {
                        com.yunke.common.net.entity.material.MaterialEntity v7_16 = new com.google.gson.Gson();
                        com.yunke.material.d1 v8_11 = com.yunke.material.frag.IndividualMaterialFragment.A(this.a);
                        if (v8_11 != null) {
                            v4 = v8_11;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        new com.yunke.material.d1(this.a.requireActivity(), ((com.yunke.common.net.entity.material.MaterialEntity) v7_16.fromJson(v7_16.toJson(v4.getData().get(p9)), com.yunke.common.net.entity.material.MaterialEntity)), 0).show();
                        return;
                    }
                } else {
                    com.yunke.common.net.entity.material.MaterialEntity v7_21 = new java.util.ArrayList();
                    com.yunke.material.d1 v8_18 = new com.google.gson.Gson();
                    com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2 v0_23 = com.yunke.material.frag.IndividualMaterialFragment.A(this.a);
                    if (v0_23 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_23 = 0;
                    }
                    com.yunke.material.d1 v8_20 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v8_18.fromJson(v8_18.toJson(v0_23.getData().get(p9)), com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean));
                    if (v8_20 != null) {
                        v7_21.add(v8_20);
                        com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2 v0_28 = this.a.requireActivity();
                        java.util.List v1_1 = com.yunke.material.frag.IndividualMaterialFragment.A(this.a);
                        if (v1_1 != null) {
                            v4 = v1_1;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        new com.yunke.material.a1(v0_28, v7_21, 2, ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v4.getData().get(p9)).getId()).show();
                        return;
                    }
                }
                return;
            } else {
                com.yunke.common.net.entity.material.MaterialEntity v7_1 = this.a;
                com.yunke.material.d1 v8_3 = new android.content.Intent();
                com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2 v0_1 = this.a;
                java.util.List v1_3 = com.yunke.material.frag.IndividualMaterialFragment.A(v0_1);
                if (v1_3 != null) {
                    v4 = v1_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v8_3.putExtra("url", ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v4.getData().get(p9)).getContent());
                v8_3.setClass(v0_1.requireContext(), com.yunke.material.PlayVideoActivity);
                v7_1.startActivity(v8_3);
                return;
            }
        } else {
            com.yunke.common.net.entity.material.MaterialEntity v7_4 = new com.lxj.xpopup.XPopup$Builder(this.a.getContext()).e0(1);
            com.yunke.material.frag.IndividualMaterialFragment$onItemChildClickListener$1$onItemChildClick$2 v0_8 = com.yunke.material.frag.IndividualMaterialFragment.A(this.a);
            if (v0_8 != null) {
                v4 = v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v7_4.u(((android.widget.ImageView) p8), ((com.yunke.common.net.entity.MyIndividualMaterialEntity) v4.getData().get(p9)).getContent(), new com.lxj.xpopup.util.e(com.yunke.material.R$drawable.default_image)).b0(0).d0(android.graphics.Color.parseColor("#000000")).P();
            return;
        }
    }
}
