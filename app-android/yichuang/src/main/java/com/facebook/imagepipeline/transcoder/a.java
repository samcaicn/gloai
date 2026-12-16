package com.facebook.imagepipeline.transcoder;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* compiled from: ImageTranscodeResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private final int a;

    public a(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public String toString() {
        return String.format((Locale) ZeusTransformUtils.preCheckCast((Object) null, Locale.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "Status: %d", Integer.valueOf(this.a));
    }
}
