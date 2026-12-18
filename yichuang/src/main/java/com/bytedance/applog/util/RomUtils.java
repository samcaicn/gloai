package com.bytedance.applog.util;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.l_.r;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RomUtils {
    private static final String HARMONY_UI = "harmony";
    private static final r<Boolean> sIsHarmony = new r<Boolean>() { // from class: com.bytedance.applog.util.RomUtils.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.bdinstall.l_.r
        public Boolean create(Object... objArr) {
            try {
                Class forName = ZeusTransformUtils.forName("com.huawei.system.BuildEx", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return Boolean.valueOf(RomUtils.HARMONY_UI.equals(forName.getMethod("getOsBrand", new Class[0]).invoke(forName, new Object[0])));
            } catch (Throwable unused) {
                return false;
            }
        }
    };

    public static boolean isHarmonyUI() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(sIsHarmony.get(new Object[0]), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }
}
