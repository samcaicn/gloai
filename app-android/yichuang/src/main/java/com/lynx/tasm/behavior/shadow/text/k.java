package com.lynx.tasm.behavior.shadow.text;

import android.text.Layout;
import android.text.style.AlignmentSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LynxStandardAlignmentSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k extends AlignmentSpan.Standard {
    public k(Layout.Alignment alignment) {
        super(alignment);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        k kVar = (k) ZeusTransformUtils.preCheckCast(obj, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return getAlignment() == kVar.getAlignment() && getSpanTypeId() == kVar.getSpanTypeId();
    }

    public int hashCode() {
        return (getSpanTypeId() * 31) + (getAlignment() == null ? 0 : getAlignment().hashCode());
    }
}
