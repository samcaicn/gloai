package com.lynx.tasm.behavior.shadow.text;

import android.text.style.BackgroundColorSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BackgroundColorSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends BackgroundColorSpan {
    public b(int i) {
        super(i);
    }

    public boolean equals(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, b.class)) {
            return getBackgroundColor() == ((b) ZeusTransformUtils.preCheckCast(obj, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBackgroundColor();
        }
        return false;
    }

    public int hashCode() {
        return getBackgroundColor() + 31;
    }
}
