package com.ss.avframework.livestreamv2.c_.b_;

import com.ss.avframework.livestreamv2.c_.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: InteractVideoClient.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class h implements com.ss.avframework.livestreamv2.c_.b_.h_.d, j.c {
    private static int i;
    private static int j;
    private static int k;
    private com.ss.avframework.livestreamv2.c_.b_.h_.c b;
    private boolean c;
    private String a = "InteractVideoClient";

    /* renamed from: d, reason: collision with root package name */
    private boolean f672d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f673e = false;

    /* renamed from: f, reason: collision with root package name */
    private int f674f = 0;

    /* renamed from: g, reason: collision with root package name */
    private int f675g = 0;
    private int h = 0;
    private com.ss.avframework.livestreamv2.c_.b_.f_.i l = new com.ss.avframework.livestreamv2.c_.b_.f_.i(1000);

    private void d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.h_.d
    public void a(com.ss.avframework.livestreamv2.c_.b_.h_.c cVar) {
        this.b = (com.ss.avframework.livestreamv2.c_.b_.h_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.avframework.livestreamv2.c_.b_.h_.c.class, "com.byted.broadcast.lite");
        this.c = false;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.h_.d
    public void a() {
        this.c = false;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.h_.d
    public void b() {
        this.b = null;
        d();
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.h_.d
    public com.ss.avframework.livestreamv2.c_.b_.f_.i c() {
        return this.l;
    }
}
