package com.yunke.helper.utils;
public final class AudioManagerUtil {
    public static final com.yunke.helper.utils.AudioManagerUtil a;
    public static final int b;

    static AudioManagerUtil()
    {
        com.yunke.helper.utils.AudioManagerUtil.a = new com.yunke.helper.utils.AudioManagerUtil();
        return;
    }

    private AudioManagerUtil()
    {
        return;
    }

    public static synthetic boolean e(com.yunke.helper.utils.AudioManagerUtil p0, android.content.Context p1, boolean p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.d(p1, p2, p3);
    }

    public static synthetic boolean h(com.yunke.helper.utils.AudioManagerUtil p0, android.content.Context p1, boolean p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.g(p1, p2, p3);
    }

    public final int a(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            int v3_6 = p3.getSystemService("audio");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6, "null cannot be cast to non-null type android.media.AudioManager");
            return ((android.media.AudioManager) v3_6).getStreamVolume(3);
        } catch (int v3_2) {
            int v3_3 = v3_2.getMessage();
            String v0_2 = new StringBuilder();
            v0_2.append("获取媒体音量失败: ");
            v0_2.append(v3_3);
            com.yunke.util.j.c("AudioManagerUtil", v0_2.toString());
            return -1;
        }
    }

    public final int b(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            int v3_6 = p3.getSystemService("audio");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6, "null cannot be cast to non-null type android.media.AudioManager");
            return ((android.media.AudioManager) v3_6).getStreamMaxVolume(3);
        } catch (int v3_2) {
            int v3_3 = v3_2.getMessage();
            String v0_2 = new StringBuilder();
            v0_2.append("获取最大媒体音量失败: ");
            v0_2.append(v3_3);
            com.yunke.util.j.c("AudioManagerUtil", v0_2.toString());
            return -1;
        }
    }

    public final Boolean c(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            Boolean v3_2;
            Boolean v3_8 = p3.getSystemService("audio");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_8, "null cannot be cast to non-null type android.media.AudioManager");
        } catch (Boolean v3_3) {
            Boolean v3_4 = v3_3.getMessage();
            String v0_2 = new StringBuilder();
            v0_2.append("检查媒体静音状态失败: ");
            v0_2.append(v3_4);
            com.yunke.util.j.c("AudioManagerUtil", v0_2.toString());
            return 0;
        }
        if (((android.media.AudioManager) v3_8).getStreamVolume(3) != 0) {
            v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        return Boolean.valueOf(v3_2);
    }

    public final boolean d(android.content.Context p3, boolean p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        String v3_7 = p3.getSystemService("audio");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_7, "null cannot be cast to non-null type android.media.AudioManager");
        String v3_8 = ((android.media.AudioManager) v3_7);
        if (p4 != 0) {
            v3_8.setStreamMute(3, 1);
            com.yunke.util.j.a("AudioManagerUtil", "媒体音量已静音");
        }
        if (p5 != null) {
            v3_8.setStreamMute(2, 1);
            com.yunke.util.j.a("AudioManagerUtil", "铃声音量已静音");
        }
        com.yunke.util.j.a("AudioManagerUtil", "设备静音操作完成");
        return 1;
    }

    public final boolean f(android.content.Context p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        try {
            String v6_7 = p6.getSystemService("audio");
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_7, "null cannot be cast to non-null type android.media.AudioManager");
            String v6_8 = ((android.media.AudioManager) v6_7);
            int v3 = v6_8.getStreamMaxVolume(3);
            StringBuilder v7_1 = kotlin.ranges.RangesKt.coerceIn(p7, 0, v3);
            v6_8.setStreamVolume(3, v7_1, 1);
            String v6_2 = new StringBuilder();
            v6_2.append("媒体音量已设置为: ");
            v6_2.append(v7_1);
            v6_2.append("/");
            v6_2.append(v3);
            com.yunke.util.j.a("AudioManagerUtil", v6_2.toString());
            return 1;
        } catch (String v6_4) {
            String v6_5 = v6_4.getMessage();
            StringBuilder v7_4 = new StringBuilder();
            v7_4.append("设置媒体音量失败: ");
            v7_4.append(v6_5);
            com.yunke.util.j.c("AudioManagerUtil", v7_4.toString());
            return 0;
        }
    }

    public final boolean g(android.content.Context p4, boolean p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        int v4_7 = p4.getSystemService("audio");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7, "null cannot be cast to non-null type android.media.AudioManager");
        int v4_8 = ((android.media.AudioManager) v4_7);
        if (p5 != 0) {
            v4_8.setStreamMute(3, 0);
            com.yunke.util.j.a("AudioManagerUtil", "媒体音量已取消静音");
        }
        if (p6 != null) {
            v4_8.setStreamMute(2, 0);
            com.yunke.util.j.a("AudioManagerUtil", "铃声音量已取消静音");
        }
        com.yunke.util.j.a("AudioManagerUtil", "设备取消静音操作完成");
        return 1;
    }
}
