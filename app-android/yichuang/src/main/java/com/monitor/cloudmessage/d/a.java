package com.monitor.cloudmessage.d;

import android.content.Context;
import com.monitor.cloudmessage.h.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: BaseMessageHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class a implements b {
    private static ConcurrentHashMap<String, Long> b = new ConcurrentHashMap<>();
    protected String a;

    public abstract String a();

    public abstract boolean b(com.monitor.cloudmessage.c.a aVar);

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a A[Catch: Exception -> 0x00e1, b -> 0x00f5, all -> 0x00ff, TryCatch #3 {b -> 0x00f5, Exception -> 0x00e1, blocks: (B:11:0x0011, B:13:0x001b, B:17:0x005a, B:21:0x0071, B:23:0x0093, B:25:0x009f, B:27:0x00ad, B:28:0x00c0, B:33:0x00c6, B:35:0x00d4, B:38:0x003c, B:40:0x004a), top: B:10:0x0011, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4 A[Catch: Exception -> 0x00e1, b -> 0x00f5, all -> 0x00ff, TRY_LEAVE, TryCatch #3 {b -> 0x00f5, Exception -> 0x00e1, blocks: (B:11:0x0011, B:13:0x001b, B:17:0x005a, B:21:0x0071, B:23:0x0093, B:25:0x009f, B:27:0x00ad, B:28:0x00c0, B:33:0x00c6, B:35:0x00d4, B:38:0x003c, B:40:0x004a), top: B:10:0x0011, outer: #2 }] */
    @Override // com.monitor.cloudmessage.d.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean a(com.monitor.cloudmessage.c.a r9) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.monitor.cloudmessage.d.a_.a(com.monitor.cloudmessage.c.a):boolean");
    }

    public final boolean a(JSONObject jSONObject, com.monitor.cloudmessage.c.a aVar) {
        if (!jSONObject.optBoolean("wifiOnly", false) || e.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.monitor.cloudmessage.f.b_.a(this.a).c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        com.monitor.cloudmessage.g.b.b bVar = new com.monitor.cloudmessage.g.b.b(this.a, aVar.c, null);
        bVar.a(0);
        bVar.a("4G环境下不执行指令");
        com.monitor.cloudmessage.g.a_.a(bVar);
        return true;
    }

    public final void a(String str, com.monitor.cloudmessage.c.a aVar) {
        com.monitor.cloudmessage.g.b.b bVar = new com.monitor.cloudmessage.g.b.b(this.a, aVar.c, null);
        bVar.a(3);
        bVar.a(str);
        com.monitor.cloudmessage.g.a_.a(bVar);
    }

    public final void a(String str, HashMap<String, String> hashMap, com.monitor.cloudmessage.c.a aVar) {
        com.monitor.cloudmessage.g.b.b bVar = new com.monitor.cloudmessage.g.b.b(this.a, aVar.c, hashMap);
        bVar.a(3);
        bVar.a(str);
        com.monitor.cloudmessage.g.a_.a(bVar);
    }

    public final void a(String str) {
        this.a = str;
    }
}
