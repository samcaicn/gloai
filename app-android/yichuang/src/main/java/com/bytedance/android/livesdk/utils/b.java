package com.bytedance.android.livesdk.utils;

import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorBacktrackHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static LiveMode a = null;
    private static boolean b = false;
    private static String c = "null";

    public static LiveMode a() {
        return a;
    }

    public static boolean b() {
        return (a() == LiveMode.VIDEO || a() == LiveMode.THIRD_PARTY) && ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ANCHOR_BACKTRACK_RECORD_OPEN.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() == 1;
    }

    public static boolean c() {
        return (a() == LiveMode.VIDEO || a() == LiveMode.THIRD_PARTY) && ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ANCHOR_BACKTRACK_RECORD_OPEN.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() == 1 && ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fd.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public static int d() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ANCHOR_BACKTRACK_RECORD_DURATION.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() * 60;
        if (intValue <= 0) {
            return 300;
        }
        return intValue;
    }

    public static int e() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ANCHOR_BACKTRACK_RECORD_DURATION.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        if (intValue <= 0) {
            return 5;
        }
        return intValue;
    }

    public static boolean f() {
        return b() && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eZ.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public static boolean g() {
        return b() && c() && !((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fa.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public static boolean h() {
        return (!b() || ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eZ.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() || ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fc.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) ? false : true;
    }

    public static void i() {
        com.bytedance.android.livesdk.ao.b.fc.setValue(true);
    }

    public static void j() {
        com.bytedance.android.livesdk.ao.b.eZ.setValue(true);
    }

    public static void k() {
        com.bytedance.android.livesdk.ao.b.fa.setValue(true);
    }

    public static void a(boolean z) {
        com.bytedance.android.livesdk.ao.b.fd.setValue(Boolean.valueOf(z));
    }

    public static void b(boolean z) {
        if (z) {
            b = true;
        }
    }

    public static void c(boolean z) {
        if (z) {
            c = "live_start";
        } else {
            c = "live_room";
        }
    }

    public static void l() {
        b = false;
        c = "null";
    }

    public static boolean m() {
        return b;
    }

    public static String n() {
        return c;
    }

    public static String a(LiveMode liveMode) {
        return liveMode == LiveMode.VIDEO ? "video_live" : liveMode == LiveMode.AUDIO ? "voice_live" : liveMode == LiveMode.SCREEN_RECORD ? LiveMode.SCENE_GAME : liveMode == LiveMode.THIRD_PARTY ? "third_party" : liveMode == LiveMode.OFFICIAL_ACTIVITY ? "official" : liveMode == LiveMode.MEDIA ? "media" : MagicNumber.UNKNOWN;
    }
}
