package com.yunke.helper.ui.materialHome.adapter.provider;
public final class HomeMaterialSnsProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static HomeMaterialSnsProvider()
    {
        return;
    }

    public HomeMaterialSnsProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.MaterialPageListEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        com.yunke.util.LogUtils.a.c("---HomeMaterialSnsProvider");
        java.util.List v0_16 = p6.getMsgs();
        android.widget.LinearLayout v1_1 = ((android.widget.LinearLayout) p5.getView(2131363967));
        p5.setText(2131365770, p6.getDesc());
        if (com.yunke.helper.u0.a(0)) {
            p5.setGone(2131362621, 1);
        }
        v1_1.removeAllViews();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "msgsList");
        java.util.Iterator v5_2 = v0_16.iterator();
        while (v5_2.hasNext()) {
            java.util.List v0_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v5_2.next());
            com.yunke.helper.ui.materialHome.view.MaterialTextGroupView v2_8 = v0_5.getType();
            if (v2_8 != null) {
                switch (v2_8.hashCode()) {
                    case 49:
                        if ((v2_8.equals("1")) && (p6.getType() != 2)) {
                            com.yunke.util.LogUtils.a.c("---HomeMaterialSnsProvider---文本");
                            com.yunke.helper.ui.materialHome.view.MaterialTextGroupView v2_3 = new com.yunke.helper.ui.materialHome.view.MaterialTextGroupView(this.getContext());
                            java.util.List v0_1 = v0_5.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "it.content");
                            v2_3.b(v0_1);
                            v1_1.addView(v2_3);
                        }
                        break;
                    case 50:
                        if (v2_8.equals("2")) {
                            com.yunke.util.LogUtils.a.c("---HomeMaterialSnsProvider---图片");
                            com.yunke.helper.ui.materialHome.view.MaterialTextGroupView v2_18 = new com.yunke.helper.ui.materialHome.view.MaterialImageGroupView(this.getContext());
                            if (v0_5.getPics() != null) {
                                java.util.List v0_17 = v0_5.getPics();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "it.pics");
                                v2_18.c(v0_17);
                            }
                            v1_1.addView(v2_18);
                        }
                        break;
                    case 51:
                        if (v2_8.equals("3")) {
                            com.yunke.util.LogUtils.a.c("---HomeMaterialSnsProvider---视频");
                            com.yunke.helper.ui.materialHome.view.MaterialTextGroupView v2_14 = new com.yunke.helper.ui.materialHome.view.MaterialVideoGroupView(this.getContext());
                            java.util.List v0_15 = v0_5.getFirstVideoUrl();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "it.firstVideoUrl");
                            v2_14.updateView(v0_15);
                            v1_1.addView(v2_14);
                        }
                        break;
                    case 52:
                        if (v2_8.equals("4")) {
                            v1_1.addView(new com.yunke.helper.ui.materialHome.view.MaterialLinkGroupView(this.getContext()));
                        }
                        break;
                    case 53:
                        if (v2_8.equals("5")) {
                            v1_1.addView(new com.yunke.helper.ui.materialHome.view.MaterialFileGroupView(this.getContext()));
                        }
                        break;
                    default:
                }
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.MaterialPageListEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559610;
    }
}
