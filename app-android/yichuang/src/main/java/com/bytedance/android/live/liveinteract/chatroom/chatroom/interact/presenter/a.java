package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.a;
import com.bytedance.android.livesdk.ao.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnchorInteractSettingPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends a.AbstractC0118a {

    /* renamed from: a, reason: collision with root package name */
    private int f5040a;

    /* renamed from: b, reason: collision with root package name */
    private int f5041b;

    public a(a.b bVar) {
        super(bVar);
        this.f5040a = ((Integer) ZeusTransformUtils.preCheckCast(b.bj.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f5041b = ((Integer) ZeusTransformUtils.preCheckCast(b.bk.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.a.AbstractC0118a
    public void a(int i, int i2) {
        this.f5040a = i;
        this.f5041b = i2;
        b.bj.setValue(Integer.valueOf(this.f5040a));
        b.bk.setValue(Integer.valueOf(i2));
        ((a.b) ZeusTransformUtils.preCheckCast(this.mView, a.b.class, "com.byted.broadcast.lite")).a(this.f5040a);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.a.AbstractC0118a
    public int a() {
        return this.f5040a;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.a.AbstractC0118a
    public int b() {
        return this.f5041b;
    }
}
