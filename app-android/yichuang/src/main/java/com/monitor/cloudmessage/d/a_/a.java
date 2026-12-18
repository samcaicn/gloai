package com.monitor.cloudmessage.d.a_;

import com.monitor.cloudmessage.c.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* compiled from: AlogMessageHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a extends com.monitor.cloudmessage.d.a {
    public com.monitor.cloudmessage.a_.b b;
    private List<String> c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private volatile long f146d = 0;

    @Override // com.monitor.cloudmessage.d.a
    public final String a() {
        return "alog";
    }

    @Override // com.monitor.cloudmessage.d.a
    public final synchronized boolean b(com.monitor.cloudmessage.c.a aVar) {
        JSONObject jSONObject = new JSONObject(aVar.a);
        if (this.b == null) {
            com.monitor.cloudmessage.f.a_.a("未设置Log回捞处理组件", aVar, this.a);
            return false;
        }
        if (System.currentTimeMillis() - this.f146d < 180000) {
            com.monitor.cloudmessage.g.b.b bVar = new com.monitor.cloudmessage.g.b.b(this.a, aVar.c, null);
            bVar.a(0);
            bVar.a("3分钟内不重复执行log回捞");
            com.monitor.cloudmessage.g.a_.a(bVar);
            return false;
        }
        this.f146d = System.currentTimeMillis();
        List<String> a = this.b.a(jSONObject.optLong("fetch_start_time", (System.currentTimeMillis() / 1000) - 18000), jSONObject.optLong("fetch_end_time", System.currentTimeMillis() / 1000));
        c a2 = this.b.a();
        if ((a == null || a.size() == 0) && ZeusTransformUtils.instanceOf(this.b, com.monitor.cloudmessage.a_.a.class) && (a = ((com.monitor.cloudmessage.a_.a) ZeusTransformUtils.preCheckCast(this.b, com.monitor.cloudmessage.a_.a.class, "com.byted.broadcast.lite")).b()) != null && a.size() != 0) {
            a2 = c.a(true, "兜底策略数据", a2.c);
        }
        if (a != null && a.size() != 0 && a2.a) {
            this.c.clear();
            this.c.addAll(a);
            com.monitor.cloudmessage.f.b a3 = com.monitor.cloudmessage.f.b_.a(this.a);
            a3.b();
            File file = new File(a3.b, aVar.c + "temp");
            if (file.exists()) {
                file.delete();
            }
            file.mkdirs();
            File file2 = new File(file, aVar.c + "-cloudMsg.zip");
            if (file2.exists()) {
                file2.delete();
            }
            String[] strArr = (String[]) a.toArray(new String[a.size()]);
            com.monitor.cloudmessage.h.b.a(file2.getAbsolutePath(), strArr);
            com.monitor.cloudmessage.f.a_.a(this.a, aVar.c, "Alog回捞:" + Arrays.toString(strArr) + " ErrMsg=" + a2.b, 0, a2.c);
            com.monitor.cloudmessage.f.b_.a(this.a).a(aVar, file, "log_agile");
        } else if (!a2.a) {
            a(a2.b, a2.c, aVar);
        }
        return true;
    }
}
