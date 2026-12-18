package com.monitor.cloudmessage.d.a_;

import android.content.Context;
import android.text.TextUtils;
import com.monitor.cloudmessage.a_.d;
import com.monitor.cloudmessage.c.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: TemplateMessageHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b extends com.monitor.cloudmessage.d.a implements com.monitor.cloudmessage.g.a_.a {
    public d b;
    private File c = null;

    @Override // com.monitor.cloudmessage.d.a
    public final String a() {
        return SchedulerSupport.CUSTOM;
    }

    @Override // com.monitor.cloudmessage.g.a_.a
    public final List<String> b() {
        ArrayList arrayList = new ArrayList(1);
        File file = this.c;
        if (file != null) {
            arrayList.add(file.getAbsolutePath());
        }
        return arrayList;
    }

    @Override // com.monitor.cloudmessage.d.a
    public final boolean b(com.monitor.cloudmessage.c.a aVar) {
        String str = aVar.a;
        if (this.b == null) {
            return false;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (a(jSONObject, aVar)) {
            return true;
        }
        if (jSONObject.optJSONObject("template") == null) {
            a("template字段异常", aVar);
            return true;
        }
        jSONObject.put("cloud_command_id", aVar.c);
        String b = this.b.b();
        c a = this.b.a();
        if (a.a) {
            if (TextUtils.isEmpty(b)) {
                b = "{\"result\" : \"no one handle it.\"}";
            }
            File a2 = com.monitor.cloudmessage.e.a.a.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.monitor.cloudmessage.f.b_.a(this.a).c.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), b);
            if (a2 == null) {
                a("template文件生成异常", aVar);
                return true;
            }
            this.c = a2;
            com.monitor.cloudmessage.g.a_.a(new com.monitor.cloudmessage.g.b.a(this.a, jSONObject.optString("fileContentType", "template_file_type"), aVar.c, this, a.c));
        } else {
            a(a.b, a.c, aVar);
        }
        return true;
    }
}
