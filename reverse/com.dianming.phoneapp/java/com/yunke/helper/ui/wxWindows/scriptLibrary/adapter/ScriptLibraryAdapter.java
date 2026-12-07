package com.yunke.helper.ui.wxWindows.scriptLibrary.adapter;
public final class ScriptLibraryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static ScriptLibraryAdapter()
    {
        return;
    }

    public ScriptLibraryAdapter()
    {
        super(2131559699, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p11, com.yunke.common.net.entity.ScriptLibraryEntity p12)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter$convert$2 v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "item");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p12.getCompanyCode(), "personal")) {
            v0_1 = 2131231571;
        } else {
            v0_1 = 2131231570;
        }
        com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v3_13;
        p11.setImageResource(2131363770, v0_1);
        String v2_8 = ((android.widget.TextView) p11.getView(2131365278));
        int v4 = 0;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p12.getCompanyCode(), "personal")) || (p12.isWindow())) {
            v3_13 = 0;
        } else {
            v3_13 = 1;
        }
        ((android.widget.TextView) p11.getView(2131365296)).setSelected(v3_13);
        v2_8.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(p12.getCompanyCode(), "personal"));
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter$convert$2 v0_20 = ((android.widget.LinearLayout) p11.getView(2131363967));
        v0_20.removeAllViews();
        android.widget.TextView v1_3 = p12.getMsgs();
        if ((v1_3 != null) && (!v1_3.isEmpty())) {
            android.widget.TextView v1_5 = p12.getMsgs();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "item.msgs");
            android.widget.TextView v1_6 = v1_5.iterator();
            while (v1_6.hasNext()) {
                String v2_12 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_6.next());
                com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v3_14 = v2_12.getType();
                if (v3_14 != null) {
                    String v9 = "";
                    switch (v3_14.hashCode()) {
                        case 49:
                            if (v3_14.equals("1")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v3_8 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                String v2_4 = v2_12.getContent();
                                if (v2_4 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "it.content ?: \"\"");
                                } else {
                                    v2_4 = "";
                                }
                                v3_8.updateView("", v2_4);
                                v0_20.addView(v3_8);
                            }
                            break;
                        case 50:
                            if (v3_14.equals("2")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v3_5 = new com.yunke.helper.ui.materialHome.view.MaterialNewsPicRightGroupView(this.getContext(), 1);
                                String v2_3 = v2_12.getContent();
                                if (v2_3 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "it.content ?: \"\"");
                                } else {
                                    v2_3 = "";
                                }
                                v3_5.updateView("", v2_3);
                                v0_20.addView(v3_5);
                            }
                            break;
                        case 51:
                            if (v3_14.equals("3")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v3_2 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVideoRightGroupView(this.getContext(), 1);
                                String v2_1 = v2_12.getContent();
                                if (v2_1 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "it.content ?: \"\"");
                                } else {
                                    v2_1 = "";
                                }
                                v3_2.updateView("", v2_1);
                                v0_20.addView(v3_2);
                            }
                            break;
                        case 52:
                        default:
                            break;
                        case 53:
                            if (v3_14.equals("5")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v3_20 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView(this.getContext());
                                android.content.Context v6_11 = v2_12.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_11, "it.content");
                                String v2_0 = v2_12.getDesc();
                                if (v2_0 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "it.desc ?: \"\"");
                                    v9 = v2_0;
                                }
                                v3_20.setNetworkFiles(v6_11, v9);
                                v0_20.addView(v3_20);
                            }
                            break;
                        case 54:
                            if (v3_14.equals("6")) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v3_17 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView(this.getContext());
                                String v2_13 = v2_12.getDesc();
                                if (v2_13 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_13, "it.desc ?: \"\"");
                                    v9 = v2_13;
                                }
                                v3_17.setVoiceView(v9);
                                v0_20.addView(v3_17);
                            }
                            break;
                    }
                }
            }
        }
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter$convert$2 v0_3 = p12.getKeywords();
        if ((v0_3 == null) || (v0_3.isEmpty())) {
            v4 = 1;
        }
        p11.setGone(2131362441, v4);
        android.widget.TextView v1_2 = ((android.widget.TextView) p11.getView(2131365294));
        String v2_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a;
        ((android.widget.TextView) p11.getView(2131365222)).setSelected(v2_5.i(p12));
        v1_2.setSelected(v2_5.j(p12));
        ((androidx.compose.ui.platform.ComposeView) p11.getView(2131362824)).setContent(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(549030348, 1, new com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryAdapter$convert$2(p12)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.ScriptLibraryEntity) p2));
        return;
    }
}
