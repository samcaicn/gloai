package com.yunke.api.live.model;
public final class LivePlatformKt {

    public static final String getLivePlatformAppDisplayName(com.yunke.api.live.model.LivePlatform p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        switch (com.yunke.api.live.model.LivePlatformKt$WhenMappings.$EnumSwitchMapping$0[p3.ordinal()]) {
            case 1:
                boolean v3_11 = com.yunke.base.YKAppContext.Companion;
                if (!v3_11.getContext().isMainProcess()) {
                    if (com.yunke.api.live.LiveConfig.a.B()) {
                        return "抖音直播伴侣";
                    } else {
                        return "抖音";
                    }
                } else {
                    if (v3_11.getContext().getLiveService().useDyLivePro()) {
                        return "抖音直播伴侣";
                    } else {
                        return "抖音";
                    }
                }
            case 2:
                return "快手";
            case 3:
                return "淘宝";
            case 4:
                return "美团直播助手";
            case 5:
                return "小红书";
            case 6:
                return "视频号";
            case 7:
                return "拼多多";
            case 8:
                return "Shopee";
            case 9:
                return "自定义";
            case 10:
                return "Tiktok(国际版)";
            case 11:
                return "Lazada";
            case 12:
                return "Facebook";
            case 13:
                return "测试";
            default:
                return "";
        }
    }

    public static final String getLivePlatformDisplayName(com.yunke.api.live.model.LivePlatform p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "livePlatform");
        switch (com.yunke.api.live.model.LivePlatformKt$WhenMappings.$EnumSwitchMapping$0[p1.ordinal()]) {
            case 1:
                return "抖音";
            case 2:
                return "快手";
            case 3:
                return "淘宝";
            case 4:
                return "美团";
            case 5:
                return "小红书";
            case 6:
                return "视频号";
            case 7:
                return "拼多多";
            case 8:
                return "Shopee";
            case 9:
                return "自定义";
            case 10:
                return "Tiktok";
            case 11:
                return "Lazada";
            case 12:
                return "Facebook";
            case 13:
                return "测试";
            default:
                return "";
        }
    }

    public static final String getLivePlatformPackage(com.yunke.api.live.model.LivePlatform p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        boolean v3_15 = com.yunke.api.live.model.LivePlatformKt$WhenMappings.$EnumSwitchMapping$0[p3.ordinal()];
        if (v3_15 == 11) {
            return "com.lazada.android";
        } else {
            if (v3_15 == 12) {
                return "com.facebook.katana";
            } else {
                switch (v3_15) {
                    case 1:
                        boolean v3_8 = com.yunke.base.YKAppContext.Companion;
                        if (!v3_8.getContext().isMainProcess()) {
                            if (com.yunke.api.live.LiveConfig.a.B()) {
                                return "com.ss.android.ugc.livepro";
                            } else {
                                return "com.ss.android.ugc.aweme";
                            }
                        } else {
                            if (v3_8.getContext().getLiveService().useDyLivePro()) {
                                return "com.ss.android.ugc.livepro";
                            } else {
                                return "com.ss.android.ugc.aweme";
                            }
                        }
                    case 2:
                        return "com.smile.gifmaker";
                    case 3:
                        return "com.taobao.live4anchor";
                    case 4:
                        return "com.meituan.mliveanchor";
                    case 5:
                        return "com.xingin.xhs";
                    case 6:
                        return "com.tencent.mm";
                    case 7:
                        return "com.xunmeng.pinduoduo";
                    default:
                        return "";
                }
            }
        }
    }

    public static final com.yunke.api.live.model.LivePlatform intToLivePlatform(int p3)
    {
        java.util.Iterator v0_1 = com.yunke.api.live.model.LivePlatform.getEntries().iterator();
        while (v0_1.hasNext()) {
            com.yunke.api.live.model.LivePlatform v1_2 = v0_1.next();
            if (((com.yunke.api.live.model.LivePlatform) v1_2).getValue() == p3) {
            }
            com.yunke.api.live.model.LivePlatform v1_0 = ((com.yunke.api.live.model.LivePlatform) v1_2);
            if (v1_0 != null) {
                return v1_0;
            } else {
                return com.yunke.api.live.model.LivePlatform.CUSTOM;
            }
        }
        v1_2 = 0;
    }

    public static final com.yunke.api.live.model.LivePlatform packageToLivePlatform(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "appPackage");
        if (!kotlin.text.t.F(p4, "com.shopee.", 0, 2, 0)) {
            switch (p4.hashCode()) {
                case -1583919310:
                    if (p4.equals("com.meituan.mliveanchor")) {
                        return com.yunke.api.live.model.LivePlatform.MT;
                    } else {
                    }
                case -1031558479:
                    if (p4.equals("com.xingin.xhs")) {
                        return com.yunke.api.live.model.LivePlatform.XHS;
                    } else {
                    }
                case -973170826:
                    if (p4.equals("com.tencent.mm")) {
                        return com.yunke.api.live.model.LivePlatform.WX_VIDEO;
                    } else {
                    }
                case -69877540:
                    if (p4.equals("com.xunmeng.pinduoduo")) {
                        return com.yunke.api.live.model.LivePlatform.PDD;
                    } else {
                    }
                case -19015065:
                    if (p4.equals("com.lazada.android")) {
                        return com.yunke.api.live.model.LivePlatform.LAZADA;
                    } else {
                    }
                case 160256586:
                    if (p4.equals("com.taobao.live4anchor")) {
                        return com.yunke.api.live.model.LivePlatform.TB;
                    } else {
                    }
                case 313184810:
                    if (p4.equals("com.ss.android.ugc.aweme")) {
                        return com.yunke.api.live.model.LivePlatform.DY;
                    } else {
                    }
                case 330586574:
                    if (p4.equals("com.ss.android.ugc.trill")) {
                        return com.yunke.api.live.model.LivePlatform.TIKTOK;
                    } else {
                    }
                case 543597367:
                    if (p4.equals("com.zhiliaoapp.musically")) {
                        return com.yunke.api.live.model.LivePlatform.TIKTOK;
                    } else {
                    }
                case 714499313:
                    if (p4.equals("com.facebook.katana")) {
                        return com.yunke.api.live.model.LivePlatform.FACEBOOK;
                    } else {
                    }
                case 1110165220:
                    if (p4.equals("com.ss.android.ugc.livepro")) {
                        return com.yunke.api.live.model.LivePlatform.DY;
                    } else {
                    }
                case 1613569990:
                    if (p4.equals("com.shopee.id")) {
                        return com.yunke.api.live.model.LivePlatform.SHOPEE;
                    } else {
                    }
                case 1659293491:
                    if (p4.equals("com.smile.gifmaker")) {
                        return com.yunke.api.live.model.LivePlatform.KS;
                    } else {
                    }
                default:
            }
            return 0;
        } else {
            return com.yunke.api.live.model.LivePlatform.SHOPEE;
        }
    }

    public static final com.yunke.api.live.model.LivePlatform stringToLivePlatform(String p3)
    {
        java.util.Iterator v0_1 = com.yunke.api.live.model.LivePlatform.getEntries().iterator();
        while (v0_1.hasNext()) {
            com.yunke.api.live.model.LivePlatform v1_2 = v0_1.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.live.model.LivePlatform) v1_2).getNameStr(), p3)) {
            }
            com.yunke.api.live.model.LivePlatform v1_0 = ((com.yunke.api.live.model.LivePlatform) v1_2);
            if (v1_0 != null) {
                return v1_0;
            } else {
                return com.yunke.api.live.model.LivePlatform.CUSTOM;
            }
        }
        v1_2 = 0;
    }
}
