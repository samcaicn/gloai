package com.bytedance.sdk.component.log.impl.a.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MyDBCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements com.bytedance.sdk.component.log.impl.a.e {
    public static final e a = new e();
    private volatile SQLiteDatabase b;

    @Override // com.bytedance.sdk.component.log.impl.a.e
    public String a() {
        return "loghighpriority";
    }

    @Override // com.bytedance.sdk.component.log.impl.a.e
    public String b() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.log.impl.a.e
    public String c() {
        return null;
    }

    @Override // com.bytedance.sdk.component.log.impl.a.e
    public String d() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.log.impl.a.e
    public String e() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.log.impl.a.e
    public String f() {
        return null;
    }

    @Override // com.bytedance.sdk.component.log.impl.a.e
    public SQLiteDatabase a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = new d(context2).getWritableDatabase();
                    com.bytedance.sdk.component.log.impl.b.c.a("---------------DB CREATE  SUCCESS------------");
                }
            }
        }
        return this.b;
    }
}
