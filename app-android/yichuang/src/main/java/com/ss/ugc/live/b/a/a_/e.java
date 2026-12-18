package com.ss.ugc.live.b.a.a_;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: ProtoApiResult.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    public String a;
    public long b;
    public long c;

    /* renamed from: d, reason: collision with root package name */
    public List<b> f1227d;

    /* renamed from: e, reason: collision with root package name */
    public long f1228e;

    /* renamed from: f, reason: collision with root package name */
    public int f1229f;

    /* renamed from: g, reason: collision with root package name */
    public Map<String, String> f1230g;
    public long h;
    public boolean i;
    public String j;
    public String k;
    public long l;

    public String a() {
        if (this.f1230g == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, String>> it = this.f1230g.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            if (entry != null) {
                arrayList.add(((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + "=" + ((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
            }
        }
        return TextUtils.join("&", arrayList);
    }

    public String b() {
        return "log id is " + this.l + ", internal ext is " + this.j;
    }
}
