package com.bytedance.android.live.a_.a.a;

/* compiled from: ResponseNoDataException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c extends a {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.live.network.response.b f2142a;

    public c() {
        super(-2);
    }

    public c(com.bytedance.android.live.network.response.b bVar) {
        super(-2);
        this.f2142a = bVar;
    }

    public com.bytedance.android.live.network.response.b a() {
        return this.f2142a;
    }

    @Override // com.bytedance.android.live.a_.a.a.a, com.bytedance.android.live.base.c_.a, java.lang.Throwable
    public String getMessage() {
        return " TYPE = ResponseNoDataException " + super.getMessage();
    }
}
