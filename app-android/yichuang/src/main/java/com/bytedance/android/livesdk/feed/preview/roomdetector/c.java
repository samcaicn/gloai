package com.bytedance.android.livesdk.feed.preview.roomdetector;

import com.bytedance.android.livesdk.feed.preview.roomdetector.a;
import com.bytedance.android.livesdk.feed.preview.roomdetector.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RoomDetector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c implements a, b.a {
    private b a;
    private a.InterfaceC0107a b;

    public c(long j, long j2, boolean z, a.InterfaceC0107a interfaceC0107a) {
        a.InterfaceC0107a interfaceC0107a2 = (a.InterfaceC0107a) ZeusTransformUtils.wrapperContextForParams(interfaceC0107a, a.InterfaceC0107a.class, "com.byted.broadcast.lite");
        this.a = new b(j, j2, "", z, this);
        this.b = interfaceC0107a2;
    }

    @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a
    public void a() {
        this.a.a();
    }

    @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.a
    public void b() {
        this.a.b();
    }

    @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.b.a
    public void a(int i) {
        a.InterfaceC0107a interfaceC0107a = this.b;
        if (interfaceC0107a != null) {
            interfaceC0107a.a(i);
        }
    }

    @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.b.a
    public boolean c() {
        a.InterfaceC0107a interfaceC0107a = this.b;
        return interfaceC0107a != null && interfaceC0107a.a();
    }

    @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.b.a
    public void d() {
        a.InterfaceC0107a interfaceC0107a = this.b;
        if (interfaceC0107a != null) {
            interfaceC0107a.b();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.b.a
    public void e() {
        a.InterfaceC0107a interfaceC0107a = this.b;
        if (interfaceC0107a != null) {
            interfaceC0107a.c();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.preview.roomdetector.b.a
    public void a(long j, long j2) {
        a.InterfaceC0107a interfaceC0107a = this.b;
        if (interfaceC0107a != null) {
            interfaceC0107a.a(j, j2);
        }
    }
}
