package com.yunke.helper.utils;
public final class PlatformMessageTypeUtil {
    public static final com.yunke.helper.utils.PlatformMessageTypeUtil a;
    private static final java.util.Set b;
    private static final java.util.Set c;
    private static final java.util.Set d;
    private static final java.util.Set e;
    public static final int f;

    static PlatformMessageTypeUtil()
    {
        com.yunke.helper.utils.PlatformMessageTypeUtil.a = new com.yunke.helper.utils.PlatformMessageTypeUtil();
        String v3 = "message_reply_ajkm";
        String v5 = "message_reply_tiktok";
        String v7 = "message_reply_tiktok_international";
        com.yunke.helper.utils.PlatformMessageTypeUtil.b = kotlin.collections.SetsKt.setOf(new String[] {"message_reply_wechat", "message_reply_kuaishou"}));
        com.yunke.helper.utils.PlatformMessageTypeUtil.c = kotlin.collections.SetsKt.setOf(new String[] {"message_reply_wechat", "message_reply_wechat_video", "message_reply_wechat_video_comment"}));
        com.yunke.helper.utils.PlatformMessageTypeUtil.d = kotlin.collections.SetsKt.setOf(new String[] {"message_reply_tiktok", "message_reply_tiktok_international"}));
        com.yunke.helper.utils.PlatformMessageTypeUtil.e = kotlin.collections.SetsKt.setOf(new String[] {"message_reply_qw", "message_reply_ajkm", "message_reply_whatsapp"}));
        com.yunke.helper.utils.PlatformMessageTypeUtil.f = 8;
        return;
    }

    private PlatformMessageTypeUtil()
    {
        return;
    }

    public final java.util.Set a()
    {
        return kotlin.collections.CollectionsKt.toSet(com.yunke.helper.utils.PlatformMessageTypeUtil.b);
    }

    public final String b(String p2)
    {
        if (p2 != null) {
            switch (p2.hashCode()) {
                case -1816285702:
                    if (p2.equals("message_reply_kuaishou")) {
                        return "快手";
                    }
                case -1413100249:
                    if (p2.equals("message_reply_tiktok")) {
                        return "抖音";
                    }
                case -1331157165:
                    if (p2.equals("message_reply_wechat")) {
                        return "微信";
                    }
                case -1019892097:
                    if (p2.equals("message_reply_whatsapp")) {
                        return "WhatsApp";
                    }
                case -538411658:
                    if (p2.equals("message_reply_tiktok_international")) {
                        return "国际版抖音";
                    }
                case -332761416:
                    if (p2.equals("message_reply_ajkm")) {
                        return "安居客移动经纪人";
                    }
                case -287806858:
                    if (p2.equals("message_reply_xhs")) {
                        return "小红书";
                    }
                case 960547027:
                    if (p2.equals("message_reply_qw")) {
                        return "企业微信";
                    }
                case 1965069455:
                    if (p2.equals("message_reply_wechat_video")) {
                        return "微信视频号";
                    }
                default:
            }
        }
        return "未知平台";
    }

    public final boolean c(String p2)
    {
        if ((p2 == 0) || (!com.yunke.helper.utils.PlatformMessageTypeUtil.e.contains(p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean d(String p2)
    {
        if ((p2 == 0) || (!com.yunke.helper.utils.PlatformMessageTypeUtil.b.contains(p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean e(String p2)
    {
        if ((p2 == 0) || (!com.yunke.helper.utils.PlatformMessageTypeUtil.d.contains(p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean f(String p2)
    {
        if ((p2 == 0) || (!com.yunke.helper.utils.PlatformMessageTypeUtil.c.contains(p2))) {
            return 0;
        } else {
            return 1;
        }
    }
}
