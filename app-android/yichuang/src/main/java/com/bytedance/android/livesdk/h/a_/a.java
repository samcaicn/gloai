package com.bytedance.android.livesdk.LiveDialogFragment.a;

import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.chatroom.api.RoomSwitchApi;
import com.bytedance.ies.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: BanUserCardPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends b<InterfaceC0145a> {

    /* compiled from: BanUserCardPresenter.java */
    /* renamed from: com.bytedance.android.livesdk.LiveDialogFragment.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0145a extends com.bytedance.ies.a.a {
        void a();

        void a(Throwable th);
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((InterfaceC0145a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), InterfaceC0145a.class, "com.byted.broadcast.lite"));
    }

    public void a(InterfaceC0145a interfaceC0145a) {
        super.attachView((InterfaceC0145a) ZeusTransformUtils.wrapperContextForParams(interfaceC0145a, InterfaceC0145a.class, "com.byted.broadcast.lite"));
    }

    public void a(long j, final boolean z) {
        ((RoomSwitchApi) ZeusTransformUtils.preCheckCast(h.k().b().a(RoomSwitchApi.class), RoomSwitchApi.class, "com.byted.broadcast.lite")).updateSwitch(j, 1L, z).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.LiveDialogFragment.a.-$$Lambda$a$neiV0t9oIV5_aXrjv5cg6bpr8IM
            public final void accept(Object obj) {
                a.this.a(z, (d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.LiveDialogFragment.a.-$$Lambda$a$dqC4Br5kCbFoo26ABfzuhO11Pnk
            public final void accept(Object obj) {
                a.this.a(z, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, d dVar) throws Exception {
        if (getViewInterface() == null || dVar == null) {
            return;
        }
        ((InterfaceC0145a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0145a.class, "com.byted.broadcast.lite")).a();
        com.bytedance.android.livesdk.ao.b.dI.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Throwable th) throws Exception {
        if (getViewInterface() != null) {
            ((InterfaceC0145a) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0145a.class, "com.byted.broadcast.lite")).a(th);
            com.bytedance.android.livesdk.ao.b.dI.setValue(Boolean.valueOf(!z));
        }
    }
}
