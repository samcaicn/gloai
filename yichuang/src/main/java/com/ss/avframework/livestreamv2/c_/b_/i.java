package com.ss.avframework.livestreamv2.c_.b_;

import com.ss.avframework.livestreamv2.c_.j;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractVideoClientFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i implements com.ss.avframework.livestreamv2.c_.b_.h_.e, j.c {
    private String a = "InteractVideoClientFactory";
    private final ArrayList<j.c> b = new ArrayList<>();
    private List<Object> c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.c_.b_.c_.a f686d;

    public i(com.ss.avframework.livestreamv2.c_.b_.c_.a aVar) {
        this.f686d = aVar;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.h_.e
    public com.ss.avframework.livestreamv2.c_.b_.h_.d a() {
        h hVar;
        AVLog.b(this.a, "Create video client ");
        synchronized (this.b) {
            if (this.b.isEmpty()) {
                this.f686d.a(this);
            }
            hVar = new h();
            hVar.a(this.f686d.a().d());
            this.b.add(hVar);
        }
        return hVar;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.h_.e
    public void a(com.ss.avframework.livestreamv2.c_.b_.h_.d dVar) {
        com.ss.avframework.livestreamv2.c_.b_.h_.d dVar2 = (com.ss.avframework.livestreamv2.c_.b_.h_.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.avframework.livestreamv2.c_.b_.h_.d.class, "com.byted.broadcast.lite");
        AVLog.b(this.a, "Destroy video client ");
        synchronized (this.b) {
            this.b.remove((h) ZeusTransformUtils.preCheckCast((h) ZeusTransformUtils.preCheckCast(dVar2, h.class, "com.byted.broadcast.lite"), h.class, "com.byted.broadcast.lite"));
            if (this.b.isEmpty()) {
                this.f686d.a(this);
                this.f686d.b(this);
            }
        }
    }

    public void a(String str, Object obj) {
        int size;
        synchronized (this.b) {
            size = this.b.size();
        }
        if (size > 0 && ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(str, (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
                a(jSONObject.toString());
                return;
            } catch (JSONException e2) {
                e2.printStackTrace();
                AVLog.a(this.a, "Saving sei failed. ", e2);
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(obj, ByteBuffer.class) && com.ss.avframework.livestreamv2.k_.f.a((ByteBuffer) ZeusTransformUtils.preCheckCast(obj, ByteBuffer.class, "com.byted.broadcast.lite"))) {
            a(obj);
            return;
        }
        AVLog.a(6, this.a, "Ignore sei size " + size + " is json " + ZeusTransformUtils.instanceOf(obj, JSONObject.class), null, "sei-json", 1000);
    }

    private void a(Object obj) {
        boolean z;
        synchronized (this.c) {
            if (ZeusTransformUtils.instanceOf(obj, ByteBuffer.class) && com.ss.avframework.livestreamv2.k_.f.a((ByteBuffer) ZeusTransformUtils.preCheckCast(obj, ByteBuffer.class, "com.byted.broadcast.lite"))) {
                for (int i = 0; i < this.c.size(); i++) {
                    Object obj2 = this.c.get(i);
                    if (ZeusTransformUtils.instanceOf(obj2, ByteBuffer.class) && com.ss.avframework.livestreamv2.k_.f.a((ByteBuffer) ZeusTransformUtils.preCheckCast(obj2, ByteBuffer.class, "com.byted.broadcast.lite"))) {
                        this.c.set(i, obj);
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (!z) {
                this.c.add(obj);
            }
            if (this.c.size() > 30) {
                AVLog.d(this.a, "SEI buffer overflow with drop old sei...");
                this.c.remove(0);
            }
        }
    }
}
