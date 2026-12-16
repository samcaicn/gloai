package com.lynx.tasm.behavior.shadow.text;

import android.text.style.StrikethroughSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LynxStrikethroughSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l extends StrikethroughSpan {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return getSpanTypeId() == ((l) ZeusTransformUtils.preCheckCast(obj, l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSpanTypeId();
    }

    public int hashCode() {
        return getSpanTypeId() * 31;
    }
}
