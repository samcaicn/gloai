package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.g;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InteractDialogPKSettingPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h extends g.a {

    /* renamed from: a, reason: collision with root package name */
    private int f5063a;

    /* renamed from: b, reason: collision with root package name */
    private int f5064b;

    /* renamed from: c, reason: collision with root package name */
    private String f5065c;

    public h(g.b bVar) {
        super(bVar);
        this.f5063a = ((Integer) ZeusTransformUtils.preCheckCast(b.bj.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.f5064b = ((Integer) ZeusTransformUtils.preCheckCast(b.bk.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.g.a
    public void a(int i, int i2) {
        this.f5063a = i;
        this.f5064b = i2;
        b.bj.setValue(Integer.valueOf(this.f5063a));
        b.bk.setValue(Integer.valueOf(i2));
        ((g.b) ZeusTransformUtils.preCheckCast(this.mView, g.b.class, "com.byted.broadcast.lite")).a(this.f5063a);
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.g.a
    public int a() {
        return this.f5063a;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.g.a
    public int b() {
        return this.f5064b;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.g.a
    public void a(String str) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        this.f5065c = str;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.g.a
    public String c() {
        return this.f5065c;
    }
}
