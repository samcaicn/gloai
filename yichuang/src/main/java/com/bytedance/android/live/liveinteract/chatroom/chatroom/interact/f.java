package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.n;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.presenter.v;
import com.bytedance.android.live.liveinteract.plantform.a.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: NormalGuestPresenterStore.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f extends h.d {

    /* renamed from: a, reason: collision with root package name */
    private Room f5031a;

    /* renamed from: b, reason: collision with root package name */
    private h<com.bytedance.android.live.liveinteract.plantform.model.d> f5032b;

    /* renamed from: c, reason: collision with root package name */
    private a f5033c;
    private List<n.a> d;

    /* compiled from: NormalGuestPresenterStore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
    }

    public f(Room room, h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar, a aVar) {
        h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.d = new ArrayList();
        this.f5031a = room;
        this.f5032b = hVar2;
        this.f5033c = aVar2;
    }

    public void a() {
        this.f5032b.a(this);
    }

    public void b() {
        this.f5032b.b(this);
    }

    public n.a a(String str, String str2) {
        com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(this.f5032b.b(str, str2), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
        if (dVar == null) {
            this.f5032b.a(false);
        }
        n.a b2 = b(str, str2);
        if (b2 == null) {
            return a(str, str2, dVar);
        }
        b2.a(dVar);
        return b2;
    }

    public n.a b(String str, String str2) {
        Iterator<n.a> it = this.d.iterator();
        while (it.hasNext()) {
            n.a aVar = (n.a) ZeusTransformUtils.preCheckCast(it.next(), n.a.class, "com.byted.broadcast.lite");
            if ((!TextUtils.isEmpty(str) && TextUtils.equals(aVar.b(), str)) || (!TextUtils.isEmpty(str2) && TextUtils.equals(aVar.c(), str2))) {
                return aVar;
            }
        }
        return null;
    }

    private n.a a(String str, String str2, com.bytedance.android.live.liveinteract.plantform.model.d dVar) {
        v vVar = new v(this.f5031a, str, str2, dVar);
        this.d.add(vVar);
        return vVar;
    }

    public void onOnlineListChanged(List<com.bytedance.android.live.liveinteract.plantform.model.d> list) {
        Iterator<n.a> it = this.d.iterator();
        while (it.hasNext()) {
            n.a aVar = (n.a) ZeusTransformUtils.preCheckCast(it.next(), n.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(this.f5032b.a(aVar.b(), aVar.c()), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                aVar.a(dVar);
            }
        }
    }

    public void onTicketUpdated(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator<n.a> it = this.d.iterator();
        while (it.hasNext()) {
            n.a aVar = (n.a) ZeusTransformUtils.preCheckCast(it.next(), n.a.class, "com.byted.broadcast.lite");
            if (TextUtils.equals(aVar.b(), str)) {
                aVar.a(j);
                return;
            }
        }
    }

    public void onUserStateChanged(String str, String str2, boolean z) {
        n.a b2 = b(str, str2);
        if (b2 != null) {
            b2.a(!z ? 1 : 0);
        }
    }

    public void onUserLeaved(String str, String str2) {
        Iterator<n.a> it = this.d.iterator();
        while (it.hasNext()) {
            n.a aVar = (n.a) ZeusTransformUtils.preCheckCast(it.next(), n.a.class, "com.byted.broadcast.lite");
            if ((!TextUtils.isEmpty(str) && TextUtils.equals(aVar.b(), str)) || (!TextUtils.isEmpty(str2) && TextUtils.equals(aVar.c(), str2))) {
                this.d.remove(aVar);
                return;
            }
        }
    }
}
