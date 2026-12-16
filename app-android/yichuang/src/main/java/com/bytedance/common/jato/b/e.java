package com.bytedance.common.jato.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SpUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    public static SharedPreferences a() {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(Jato.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences("start_up_fdio", 0);
    }
}
