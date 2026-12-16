package com.lynx.tasm.behavior.shadow.text;

import android.text.style.AbsoluteSizeSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AbsoluteSizeSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends AbsoluteSizeSpan {
    public a(int i) {
        super(i);
    }

    public boolean equals(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, a.class)) {
            return false;
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return aVar.getDip() == getDip() && aVar.getSize() == getSize();
    }

    public int hashCode() {
        return ((getDip() ? 1 : 0) * 31) + getSize();
    }
}
