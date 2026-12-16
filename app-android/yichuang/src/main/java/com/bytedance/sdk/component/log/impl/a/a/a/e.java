package com.bytedance.sdk.component.log.impl.a.a.a;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.log.impl.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: StatsBatchLogEventRepoImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends f {
    @Override // com.bytedance.sdk.component.log.impl.a.a.a.f
    public byte a() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.log.impl.a.a.a.f
    public byte b() {
        return (byte) 3;
    }

    public e(Context context, com.bytedance.sdk.component.log.impl.c.b.a aVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aVar);
    }

    @Override // com.bytedance.sdk.component.log.impl.a.a.a.f
    public String c() {
        return i.d().b().e();
    }

    public static String d() {
        return "CREATE TABLE IF NOT EXISTS " + i.d().b().e() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
