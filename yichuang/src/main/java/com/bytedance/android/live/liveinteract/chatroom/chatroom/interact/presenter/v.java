package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.n;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.common.e;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PlayerWindowPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class v extends n.a {

    /* renamed from: a, reason: collision with root package name */
    private Room f5114a;

    /* renamed from: b, reason: collision with root package name */
    private String f5115b;

    /* renamed from: c, reason: collision with root package name */
    private String f5116c;
    private d d;
    private long e;

    public /* synthetic */ void attach(e eVar) {
        a((n.b) ZeusTransformUtils.preCheckCast((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"), n.b.class, "com.byted.broadcast.lite"));
    }

    public v(Room room, String str, String str2, d dVar) {
        this.f5114a = room;
        this.f5115b = str;
        this.f5116c = str2;
        d dVar2 = this.d;
        if (dVar2 != null) {
            dVar2.update(dVar);
        } else {
            this.d = dVar;
        }
        d dVar3 = this.d;
        if (dVar3 != null) {
            this.f5116c = dVar3.d();
            if (this.d.a() != null) {
                this.f5115b = this.d.a().getId();
            }
        }
    }

    public void a(n.b bVar) {
        super.attach((n.b) ZeusTransformUtils.wrapperContextForParams(bVar, n.b.class, "com.byted.broadcast.lite"));
        f();
    }

    public void detach() {
        super.detach();
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a
    public void a(int i) {
        d dVar = this.d;
        if (dVar != null) {
            dVar.d(i);
        }
        if (this.mView != null) {
            ((n.b) ZeusTransformUtils.preCheckCast(this.mView, n.b.class, "com.byted.broadcast.lite")).a(i == 0);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a
    public void a(d dVar) {
        d dVar2 = this.d;
        if (dVar2 != null) {
            dVar2.update(dVar);
        } else {
            this.d = dVar;
        }
        d dVar3 = this.d;
        if (dVar3 != null) {
            this.f5116c = dVar3.d();
            if (this.d.a() != null) {
                this.f5115b = this.d.a().getId();
            }
        }
        f();
    }

    private void f() {
        if (this.mView == null) {
            return;
        }
        if (this.d == null) {
            ((n.b) ZeusTransformUtils.preCheckCast(this.mView, n.b.class, "com.byted.broadcast.lite")).setVisibility(false);
            return;
        }
        ((n.b) ZeusTransformUtils.preCheckCast(this.mView, n.b.class, "com.byted.broadcast.lite")).setVisibility(true);
        if (this.d.a() != null) {
            ((n.b) ZeusTransformUtils.preCheckCast(this.mView, n.b.class, "com.byted.broadcast.lite")).a(this.d);
        }
        a(this.d.c());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a
    public void a(long j) {
        if (j < this.e) {
            return;
        }
        this.e = j;
        if (this.mView != null) {
            ((n.b) ZeusTransformUtils.preCheckCast(this.mView, n.b.class, "com.byted.broadcast.lite")).a(this.e);
        }
        if (d()) {
            a.a().a(this.e);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a
    public String b() {
        return this.f5115b;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a
    public String c() {
        return this.f5116c;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a
    public User a() {
        d dVar = this.d;
        if (dVar != null) {
            return dVar.a();
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a
    public boolean d() {
        return TextUtils.equals(this.f5115b, ((b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(b.class), b.class, "com.byted.broadcast.lite")).user().b());
    }

    @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.b.n.a
    public d e() {
        return this.d;
    }
}
