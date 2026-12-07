package com.yunke.material.adapter;
public final class MarketingMaterialAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    private boolean mMyMaterial;
    private final boolean showCopyAndDownloadActions;

    public MarketingMaterialAdapter()
    {
        this(0, 0, 3, 0);
        return;
    }

    public MarketingMaterialAdapter(boolean p3, boolean p4)
    {
        super(0, 1, 0);
        super.showCopyAndDownloadActions = p4;
        super.mMyMaterial = p3;
        super.addItemProvider(new com.yunke.material.adapter.provider.MarketingMaterialTextProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.MarketingMaterialImageProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.MarketingMaterialVideoProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.MarketingMaterialLinkProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.MarketingMaterialFileProvider());
        super.addItemProvider(new com.yunke.material.adapter.provider.MarketingMaterialEmptyProvider());
        return;
    }

    public synthetic MarketingMaterialAdapter(boolean p2, boolean p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    private final boolean canCopyContent(com.yunke.common.net.entity.material.MaterialEntity p4)
    {
        if (android.text.TextUtils.isEmpty(p4.getContent())) {
            if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p4.getType())) || (android.text.TextUtils.isEmpty(p4.getLinkUrl()))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean canDownloadMedia(com.yunke.common.net.entity.material.MaterialEntity p5)
    {
        String v0_5;
        String v0_3 = com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType());
        if (v0_3 != null) {
            v0_5 = com.yunke.material.adapter.MarketingMaterialAdapter$WhenMappings.a[v0_3.ordinal()];
        } else {
            v0_5 = -1;
        }
        if (v0_5 == 1) {
            if (android.text.TextUtils.isEmpty(p5.getVideoUrl())) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if (v0_5 == 2) {
                if (p5.getPics() != null) {
                    boolean v5_3 = p5.getPics();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "item.pics");
                    if (!v5_3.isEmpty()) {
                        return 1;
                    }
                }
                return 0;
            } else {
                if (v0_5 == 3) {
                    if (android.text.TextUtils.isEmpty(p5.getImagePath())) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    return 0;
                }
            }
        }
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p8, com.yunke.common.net.entity.material.MaterialEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        super.convert(p8, p9);
        if (p8.getItemViewType() != -1) {
            int v0_1 = com.yunke.common.h.a();
            com.yunke.material.j0 v1_0 = this.getContext();
            int v2_0 = p9.getHeaderImg();
            com.yunke.material.j0 v3_5 = "";
            if (v2_0 == 0) {
                v2_0 = "";
            }
            v0_1.j(v1_0, com.yunke.material.tools.photo.a.a(v2_0), ((android.widget.ImageView) p8.getView(com.yunke.material.R$id.iv_avater)), com.yunke.material.R$mipmap.icon_material_item_head);
            com.yunke.material.j0 v1_14 = p9.getUserName();
            if (v1_14 == null) {
                v1_14 = "";
            }
            com.yunke.material.j0 v1_18;
            p8.setText(com.yunke.material.R$id.tv_name, v1_14);
            int v0_14 = ((com.yunke.material.ui.CollapsibleTextView) p8.getView(com.yunke.material.R$id.tv_content));
            v0_14.g(p9.getContent(), android.widget.TextView$BufferType.NORMAL);
            int v2_1 = 0;
            if (!android.text.TextUtils.isEmpty(p9.getContent())) {
                v1_18 = 0;
            } else {
                v1_18 = 8;
            }
            com.yunke.material.j0 v1_25;
            v0_14.setVisibility(v1_18);
            com.yunke.common.utils.v.k(this.getContext(), v0_14.getTextView());
            int v0_16 = com.yunke.material.R$id.tv_time_share;
            p8.setVisible(v0_16, (android.text.TextUtils.isEmpty(p9.getLastShareTimeSelf()) ^ 1));
            if (android.text.TextUtils.isEmpty(p9.getLastShareTimeSelf())) {
                v1_25 = "";
            } else {
                v1_25 = String.format("%s分享过", java.util.Arrays.copyOf(new Object[] {com.yunke.material.common.utils.a.F(com.yunke.material.common.utils.a.M(p9.getLastShareTimeSelf()))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "format(format, *args)");
            }
            p8.setText(v0_16, v1_25);
            com.yunke.material.j0 v1_31 = com.yunke.material.R$id.tv_lable;
            p8.setVisible(v1_31, (android.text.TextUtils.isEmpty(p9.getLabelsValue()) ^ 1));
            if (!android.text.TextUtils.isEmpty(p9.getLabelsValue())) {
                v3_5 = p9.getLabelsValue();
            }
            int v5_3;
            p8.setText(v1_31, v3_5);
            com.yunke.material.j0 v3_0 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC;
            if ((v3_0.getType() == p9.getType()) || (!android.text.TextUtils.isEmpty(p9.getLastShareTimeSelf()))) {
                v5_3 = 0;
            } else {
                v5_3 = 1;
            }
            int v0_5;
            p8.setGone(v0_16, v5_3);
            if ((v3_0.getType() == p9.getType()) || (!android.text.TextUtils.isEmpty(p9.getLabelsValue()))) {
                v0_5 = 0;
            } else {
                v0_5 = 1;
            }
            com.yunke.material.j0 v1_8;
            p8.setGone(v1_31, v0_5);
            p8.setGone(com.yunke.material.R$id.ll_edit_container, (this.mMyMaterial ^ 1));
            int v0_7 = com.yunke.material.R$id.tv_verify_status;
            p8.setGone(v0_7, (this.mMyMaterial ^ 1));
            p8.setGone(com.yunke.material.R$id.rl_share, this.mMyMaterial);
            if ((!this.showCopyAndDownloadActions) || (!this.canCopyContent(p9))) {
                v1_8 = 0;
            } else {
                v1_8 = 1;
            }
            if ((!this.showCopyAndDownloadActions) || (!this.canDownloadMedia(p9))) {
                com.yunke.material.j0 v3_6 = 0;
            } else {
                v3_6 = 1;
            }
            int v6_3;
            p8.setGone(com.yunke.material.R$id.btn_copy, (v1_8 ^ 1));
            p8.setGone(com.yunke.material.R$id.btn_download, (v3_6 ^ 1));
            if ((v1_8 != null) || (v3_6 != null)) {
                v6_3 = 0;
            } else {
                v6_3 = 1;
            }
            com.yunke.material.j0 v1_9;
            p8.setGone(com.yunke.material.R$id.group_copy_view, v6_3);
            if ((v1_8 != null) && (v3_6 != null)) {
                v1_9 = 0;
            } else {
                v1_9 = 1;
            }
            p8.setGone(com.yunke.material.R$id.copy_download_view, v1_9);
            p8.setText(v0_7, com.yunke.material.j0.d(p9.getStatus()).c());
            if (com.yunke.material.j0.f != com.yunke.material.j0.d(p9.getStatus())) {
                v2_1 = 1;
            }
            p8.setGone(com.yunke.material.R$id.tv_edit, v2_1);
            p8.setText(com.yunke.material.R$id.tv_create_time, p9.getCreateTime());
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.material.MaterialEntity) p2));
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        int v2_4 = ((com.yunke.common.net.entity.material.MaterialEntity) p2.get(p3)).getType();
        if ((v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType()) && ((v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType()) && ((v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO.getType()) && (v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK.getType())))) {
            if (v2_4 != com.yunke.common.net.entity.MaterialTypeEnum.TYPE_FILE.getType()) {
                return -1;
            } else {
                return v2_4;
            }
        } else {
            return v2_4;
        }
    }
}
