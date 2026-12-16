package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextIndent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class t {
    private final int a;
    private final float b;

    public t(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (float) readableArray2.getDouble(0);
        this.a = readableArray2.getInt(1);
    }

    public float a(float f) {
        return this.a == 0 ? this.b : f * this.b;
    }
}
