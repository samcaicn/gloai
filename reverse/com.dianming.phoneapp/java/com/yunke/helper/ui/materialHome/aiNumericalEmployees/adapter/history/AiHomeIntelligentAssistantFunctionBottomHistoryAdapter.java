package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionBottomHistoryAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiHomeIntelligentAssistantFunctionBottomHistoryAdapter()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionBottomHistoryAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionSendTaskProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionExtensionGuestProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionImgAnalysisProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionMomentsInteractionProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionSayAutomaticallyProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionWechatManagementProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionSendPrivateMsgProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionEmptyProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionWakeUpProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionVideoCommentProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionSocialMediaProvider());
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p7)
    {
        int v2_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        int v0_3 = p6.getBindingAdapterPosition();
        if (v0_3 <= 0) {
            v2_3 = 0;
        } else {
            v2_3 = com.yunke.helper.utils.DateTimeFormatterUtil.a.a(p7.getCreateTime(), ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) this.getItem((v0_3 - 1))).getCreateTime());
        }
        if (v0_3 != 0) {
            p6.setGone(2131362721, v2_3);
            if (v2_3 == 0) {
                p6.setGone(2131366255, 0);
            } else {
                p6.setVisible(2131366255, 0);
            }
        } else {
            p6.setGone(2131362721, 0);
            p6.setGone(2131366255, 1);
        }
        super.convert(p6, p7);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2));
        return;
    }

    public final int getCount(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        int v8_22 = p8.getType();
        switch (v8_22.hashCode()) {
            case -2044275130:
                if (v8_22.equals("moments_interaction")) {
                    return 2;
                } else {
                }
            case -1816285702:
                if (v8_22.equals("message_reply_kuaishou")) {
                    return 7;
                } else {
                }
            case -1687302653:
                if (v8_22.equals("task_water_army_xhs")) {
                    return 10;
                } else {
                }
            case -1413100249:
                if (v8_22.equals("message_reply_tiktok")) {
                    return 7;
                } else {
                }
            case -1331157165:
                if (v8_22.equals("message_reply_wechat")) {
                    return 7;
                } else {
                }
            case -1159509614:
                if (v8_22.equals("wxz_wx_video_interact")) {
                    return 9;
                } else {
                }
            case -1019892097:
                if (v8_22.equals("message_reply_whatsapp")) {
                    return 7;
                } else {
                }
            case -863197006:
                if (!v8_22.equals("profile_analysis")) {
                } else {
                    return 1;
                }
            case -538411658:
                if (v8_22.equals("message_reply_tiktok_international")) {
                    return 7;
                } else {
                }
            case -332761416:
                if (v8_22.equals("message_reply_ajkm")) {
                    return 7;
                } else {
                }
            case -287806858:
                if (v8_22.equals("message_reply_xhs")) {
                    return 7;
                } else {
                }
            case -162298535:
                if (v8_22.equals("wxz_tiktok_video_interact")) {
                    return 9;
                } else {
                }
            case -51130247:
                if (v8_22.equals("auto_greet")) {
                    return 3;
                } else {
                }
            case 146575037:
                if (v8_22.equals("wxyh_browse_channel")) {
                    return 5;
                } else {
                }
            case 185490554:
                if (v8_22.equals("expansion_tiktok")) {
                    return 6;
                } else {
                }
            case 277678805:
                if (v8_22.equals("publish_wx_channel")) {
                    return 4;
                } else {
                }
            case 421822717:
                if (v8_22.equals("task_water_army_gongzhonghao")) {
                    return 10;
                } else {
                }
            case 500934750:
                if (v8_22.equals("publish_xhs_note")) {
                    return 4;
                } else {
                }
            case 642895917:
                if (v8_22.equals("wxyh_browse_moments")) {
                    return 5;
                } else {
                }
            case 773999685:
                if (v8_22.equals("publish_wx_moments")) {
                    return 4;
                } else {
                }
            case 960547027:
                if (v8_22.equals("message_reply_qw")) {
                    return 7;
                } else {
                }
            case 1045915092:
                if (v8_22.equals("wxyh_send_tag_msg")) {
                    return 5;
                } else {
                }
            case 1048269827:
                if (v8_22.equals("expansion_xhs")) {
                    return 6;
                } else {
                }
            case 1185292445:
                if (v8_22.equals("task_water_army_dazhong")) {
                    return 10;
                } else {
                }
            case 1303492488:
                if (v8_22.equals("task_water_army_bilibili")) {
                    return 10;
                } else {
                }
            case 1305393158:
                if (v8_22.equals("publish_tiktok_work")) {
                    return 4;
                } else {
                }
            case 1632652992:
                if (v8_22.equals("customer_wakeup")) {
                    return 8;
                } else {
                }
            case 1750180474:
                if (v8_22.equals("task_water_army_tiktok")) {
                    return 10;
                } else {
                }
            case 1832123558:
                if (v8_22.equals("task_water_army_wechat")) {
                    return 10;
                } else {
                }
            case 1965069455:
                if (v8_22.equals("message_reply_wechat_video")) {
                    return 7;
                } else {
                }
            case 2120423932:
                if (v8_22.equals("wxz_xhs_video_interact")) {
                    return 9;
                } else {
                }
            default:
        }
        return 0;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        return this.getCount(((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2.get(p3)));
    }
}
