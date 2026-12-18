package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.util.f;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.SwitchScreenAndOpenRechargeEvent;
import com.bytedance.live.datacontext.DataContexts;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: GiftViewModelManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class r extends ViewModel implements b.a<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> {
    private com.bytedance.ies.sdk.widgets.a e;
    private WeakReference<Context> f;
    private Room g;
    private boolean h;
    private boolean i;
    private User j;
    private User k;
    private boolean l;
    private final f a = new f();
    private final e b = new e();
    private final MutableLiveData<e> c = new MutableLiveData<>();
    private final List<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a> d = new ArrayList();
    private boolean m = true;
    private g<h> n = new g<h>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.r.1
        public /* synthetic */ void onNext(Object obj) {
            a((h) ZeusTransformUtils.preCheckCast(obj, h.class, "com.byted.broadcast.lite"));
        }

        public void a(h hVar) {
            super.onNext((h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite"));
            IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
            if (iWalletService != null) {
                iWalletService.walletCenter().c();
            }
            r.this.b(new d(22, null));
            r.this.c.setValue(r.this.b);
        }
    };

    public int s() {
        return -1;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a
    public /* synthetic */ void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        a2((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.b.a
    public /* synthetic */ void b(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        b2((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: GiftViewModelManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum a {
        DIAMOND,
        GOLDEN_BEAN;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public boolean a(d dVar) {
        if (dVar == null) {
            return false;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_NEW_GIFT_STATE_MACHINE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return true;
        }
        b(dVar);
        if (d(dVar)) {
            return false;
        }
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a> it = this.d.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a.class, "com.byted.broadcast.lite")).b(dVar)) {
                z = true;
            }
        }
        boolean c = c(dVar);
        t();
        return z || c;
    }

    public boolean a(com.bytedance.android.live.core.utils.a.a<Boolean> aVar) {
        return a((com.bytedance.android.live.core.utils.a.a<Boolean>) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite"), 0);
    }

    public boolean a(com.bytedance.android.live.core.utils.a.a<Boolean> aVar, int i) {
        final com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.gift.util.a.b() == null) {
            return false;
        }
        final d dVar = new d(7, Integer.valueOf(i));
        Iterator<IGiftDialogInterceptor> it = com.bytedance.android.livesdk.gift.util.a.b().g().iterator();
        while (it.hasNext()) {
            IGiftDialogInterceptor iGiftDialogInterceptor = (IGiftDialogInterceptor) ZeusTransformUtils.preCheckCast(it.next(), IGiftDialogInterceptor.class, "com.byted.broadcast.lite");
            if (iGiftDialogInterceptor.e(this.b.b())) {
                b(dVar);
                iGiftDialogInterceptor.a(this.b.b(), new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$r$VRnJu9cK2L3Ir47G4wOwite8Rg0
                    public final void accept(Object obj) {
                        r.this.a(aVar2, dVar, (Boolean) obj);
                    }
                });
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.utils.a.a aVar, d dVar, Boolean bool) {
        com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        if (bool.booleanValue()) {
            aVar2.accept(false);
            return;
        }
        Iterator<com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a> it = this.d.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a.class, "com.byted.broadcast.lite")).b(dVar)) {
                z = true;
            }
        }
        boolean c = c(dVar);
        t();
        aVar2.accept(Boolean.valueOf(z || c));
    }

    public boolean b(com.bytedance.android.live.core.utils.a.a<Boolean> aVar, final int i) {
        final com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> d;
        final com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.gift.util.a.b() == null || (d = glide.d()) == null) {
            return false;
        }
        Iterator<IGiftDialogInterceptor> it = com.bytedance.android.livesdk.gift.util.a.b().g().iterator();
        while (it.hasNext()) {
            IGiftDialogInterceptor iGiftDialogInterceptor = (IGiftDialogInterceptor) ZeusTransformUtils.preCheckCast(it.next(), IGiftDialogInterceptor.class, "com.byted.broadcast.lite");
            if (iGiftDialogInterceptor.e(d)) {
                iGiftDialogInterceptor.a(d, new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$r$ftekxrDgxTIu4nNoT9FkeBo2kBo
                    public final void accept(Object obj) {
                        r.a(aVar2, d, i, (Boolean) obj);
                    }
                });
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.live.core.utils.a.a aVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar, int i, Boolean bool) {
        com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        if (bool.booleanValue()) {
            aVar2.accept(false);
        } else {
            com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.m(bVar, i, 4, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(d dVar) {
        this.a.a(this.b, dVar);
    }

    private boolean c(d dVar) {
        Object b = dVar.b();
        int a2 = dVar.a();
        if (a2 == 0 || a2 == 1) {
            return true;
        }
        if (a2 == 8) {
            if (ZeusTransformUtils.instanceOf(b, String.class)) {
                a((String) ZeusTransformUtils.preCheckCast(b, String.class, "com.byted.broadcast.lite"));
                return true;
            }
            a("click");
            return true;
        }
        if (a2 != 11) {
            if (a2 != 14) {
                return false;
            }
            z();
            return true;
        }
        if (ZeusTransformUtils.instanceOf(b, Integer.class)) {
            a(((Integer) ZeusTransformUtils.preCheckCast(b, Integer.class, "com.byted.broadcast.lite")).intValue());
            return true;
        }
        a(1001);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a() {
        /*
            r9 = this;
            com.bytedance.android.live.network.impl.c.f r0 = com.bytedance.android.live.network.impl.utils.f.a()
            boolean r0 = r0.c()
            r1 = 0
            if (r0 == 0) goto Lc
            return r1
        Lc:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.e r0 = r9.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r0 = r0.b()
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r2 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.LIVE_ENABLE_NEW_GIFT_STATE_MACHINE
            java.lang.Object r2 = r2.getValue()
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            java.lang.String r4 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r4)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L2c
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r0 = com.bytedance.android.livesdk.gift.util.f.d()
        L2c:
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a> r2 = com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r2)
            r3 = 0
            if (r2 == 0) goto L6a
            java.lang.Object r2 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.c> r5 = com.bytedance.android.livesdk.gift.model.c.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r5)
            if (r2 == 0) goto L51
            java.lang.Object r0 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.c> r2 = com.bytedance.android.livesdk.gift.model.c.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r4)
            com.bytedance.android.livesdk.gift.model.c r0 = (com.bytedance.android.livesdk.gift.model.c) r0
            r8 = r3
            r3 = r0
            r0 = r8
            goto L6b
        L51:
            java.lang.Object r2 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.Prop> r5 = com.bytedance.android.livesdk.gift.model.Prop.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r5)
            if (r2 == 0) goto L6a
            java.lang.Object r0 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.Prop> r2 = com.bytedance.android.livesdk.gift.model.Prop.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r4)
            com.bytedance.android.livesdk.gift.model.Prop r0 = (com.bytedance.android.livesdk.gift.model.Prop) r0
            goto L6b
        L6a:
            r0 = r3
        L6b:
            boolean r2 = r9.b()
            java.lang.String r4 = "string"
            if (r2 != 0) goto L9a
            boolean r2 = r9.b(r3, r0)
            if (r2 != 0) goto L7a
            return r1
        L7a:
            boolean r2 = r9.a(r3, r0)
            if (r2 != 0) goto L81
            return r1
        L81:
            boolean r2 = r9.u()
            if (r2 != 0) goto L9a
            boolean r2 = r9.m()
            if (r2 != 0) goto L9a
            int r0 = com.byted.broadcast.lite.R.string.ttlive_send_to_guest_disconnected
            java.lang.String r2 = "ttlive_send_to_guest_disconnected"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r4, r2)
            com.bytedance.android.live.core.utils.au.a(r0)
            return r1
        L9a:
            r2 = 1
            if (r0 == 0) goto Lce
            int r3 = com.bytedance.android.livesdk.gift.util.GiftOfflineUtils.a(r0)
            if (r3 == 0) goto Lce
            int r5 = com.byted.broadcast.lite.R.string.ttlive_live_prop_is_on_loading
            java.lang.String r6 = "ttlive_live_prop_is_on_loading"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r4, r6)
            com.bytedance.android.live.core.utils.au.a(r4)
            if (r3 == r2) goto Lbd
            r4 = 2
            if (r3 != r4) goto Lb4
            goto Lbd
        Lb4:
            r4 = 3
            if (r3 != r4) goto Lba
            java.lang.String r3 = "loading"
            goto Lbf
        Lba:
            java.lang.String r3 = "others(impossible)"
            goto Lbf
        Lbd:
            java.lang.String r3 = "offline"
        Lbf:
            com.bytedance.android.livesdk.gift.model.c r4 = r0.gift
            long r4 = r4.d()
            long r6 = r0.id
            com.bytedance.android.livesdk.gift.platform.core.utils.GiftLogUtils.a(r4, r6, r3)
            com.bytedance.android.livesdk.gift.util.GiftOfflineUtils.a(r0, r2)
            return r1
        Lce:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r.a():boolean");
    }

    private boolean a(c cVar, Prop prop) {
        if (b() || !m() || u()) {
            return true;
        }
        if (!GiftManager.inst().isAllowSendToGuest()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_to_guest_switch_off, "string", "ttlive_send_to_guest_switch_off"));
            return false;
        }
        if (!c()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_to_guest_disconnected, "string", "ttlive_send_to_guest_disconnected"));
            return false;
        }
        if (cVar != null && cVar.x()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fans_gift_send_to_guest, "string", "ttlive_live_fans_gift_send_to_guest"));
            return false;
        }
        if (prop == null) {
            return true;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_send_to_guest, "string", "ttlive_live_prop_send_to_guest"));
        return false;
    }

    private boolean b(c cVar, Prop prop) {
        if (b() || !u()) {
            return true;
        }
        if (!GiftManager.inst().getAllowSendToOtherAnchors()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_to_anchors_switch_off, "string", "ttlive_send_to_anchors_switch_off"));
            return false;
        }
        if (!d()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_to_anchors_disconnected, "string", "ttlive_send_to_anchors_disconnected"));
            return false;
        }
        if (cVar != null && cVar.x()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fans_gift_send_to_guest, "string", "ttlive_live_fans_gift_send_to_guest"));
            return false;
        }
        if (prop == null) {
            return true;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_prop_send_to_guest, "string", "ttlive_live_prop_send_to_guest"));
        return false;
    }

    public void a(boolean z) {
        this.m = z;
    }

    public boolean b() {
        return this.m;
    }

    public boolean c() {
        String id = this.j.getId();
        Iterator it = ((List) ZeusTransformUtils.preCheckCast(this.e.b("data_online_changed_list", new ArrayList()), List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(((d) ZeusTransformUtils.preCheckCast(it.next(), d.class, "com.byted.broadcast.lite")).a().getId(), id)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (com.bytedance.android.live.linkpk.c.h().e == r0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d() {
        /*
            r7 = this;
            com.bytedance.android.live.base.model.user.User r0 = r7.j
            java.lang.String r0 = r0.getId()
            boolean r1 = r7.w()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L4a
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r1 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.m.e.a(r1)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r4 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r4, r5)
            com.bytedance.android.live.liveinteract.api.IInteractService r1 = (com.bytedance.android.live.liveinteract.api.IInteractService) r1
            java.util.List r1 = r1.getMultiAnchorLink()
            java.util.Iterator r1 = r1.iterator()
        L26:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L47
            java.lang.Object r4 = r1.next()
            java.lang.Class<com.bytedance.android.live.liveinteract.multianchor.g.e> r6 = com.bytedance.android.live.liveinteract.multianchor.g.e.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r6, r5)
            com.bytedance.android.live.liveinteract.multianchor.g.e r4 = (com.bytedance.android.live.liveinteract.multianchor.g.e) r4
            com.bytedance.android.live.base.model.user.User r4 = r4.a()
            java.lang.String r4 = r4.getId()
            boolean r4 = android.text.TextUtils.equals(r4, r0)
            if (r4 == 0) goto L26
            goto L48
        L47:
            r2 = 0
        L48:
            r3 = r2
            goto L59
        L4a:
            boolean r1 = r7.v()
            if (r1 == 0) goto L59
            com.bytedance.android.live.linkpk.c r1 = com.bytedance.android.live.linkpk.c.h()
            java.lang.String r1 = r1.e
            if (r1 != r0) goto L47
            goto L48
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r.d():boolean");
    }

    private void a(String str) {
        IWalletService iWalletService;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            c(new d(11, 1002));
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.f)) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("need_change_direction_when_show_recharge", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            a(new d(1, null));
            com.bytedance.android.livesdk.ak.a.a().a(new SwitchScreenAndOpenRechargeEvent(true));
        } else if (intValue == 1) {
            b(str);
        } else {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(context, Activity.class) && (iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")) != null) {
                iWalletService.openWallet((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"));
            }
        }
        this.b.a(true);
    }

    private void b(String str) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        FragmentActivity fragmentActivity = ZeusTransformUtils.instanceOf(context, FragmentActivity.class) ? (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite") : null;
        if (fragmentActivity == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_bundle_is_anchor", this.h);
        bundle.putString("KEY_CHARGE_REASON", str);
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            if (iWalletService.getRechargeType() != 3) {
                iWalletService.showRechargeDialog(fragmentActivity, bundle, this.e, new com.bytedance.android.live.wallet.c() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$r$ryX0Qk_DnTXev_Hw-2lmC5I2Gik
                    public final void onDismiss(DialogInterface dialogInterface) {
                        r.this.a(dialogInterface);
                    }
                });
                a(new d(1, null));
                return;
            } else {
                iWalletService.showRechargeDialog(fragmentActivity, bundle, this.e, null);
                return;
            }
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pay_not_supported, "string", "ttlive_pay_not_supported"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        y();
    }

    private void y() {
        if (this.g == null || e.a(IGiftCoreService.class) == null) {
            return;
        }
        ((IGiftCoreService) ZeusTransformUtils.preCheckCast(e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog(this.g.getOwner());
    }

    private void z() {
        if (!((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            this.b.a(0L);
            this.c.setValue(this.b);
        } else {
            GiftManager.inst().syncXgCoin(new GiftManager.a() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.-$$Lambda$r$NoaonNKywjLXr2F_mGBLYhOsGMA
                @Override // com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager.a
                public final void onSuccess(long j) {
                    r.this.b(j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(long j) {
        this.b.a(j);
        this.c.setValue(this.b);
    }

    private void a(int i) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return;
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(context, LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_gift, "string", "ttlive_login_dialog_2_1_live_gift"))).setFromType(i).setEnterFrom("live_detail").setActionType("gift_send").setSource("gift").build()).subscribe(this.n);
    }

    public void a(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.a aVar) {
        aVar.a(this);
        if (this.d.contains(aVar)) {
            return;
        }
        this.d.add(aVar);
    }

    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.e = aVar;
    }

    public void a(LifecycleOwner lifecycleOwner, Observer<e> observer) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_NEW_GIFT_STATE_MACHINE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        this.c.observe(lifecycleOwner2, observer2);
    }

    public void a(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_NEW_GIFT_STATE_MACHINE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        this.c.removeObservers(lifecycleOwner2);
    }

    public void a(Context context, com.bytedance.ies.sdk.widgets.a aVar, User user, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || aVar == null || user == null) {
            return;
        }
        this.e = aVar;
        this.g = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.h = ((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.i = ((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.j = user;
        this.k = user;
        this.l = z;
        this.f = new WeakReference<>(context2);
    }

    public com.bytedance.ies.sdk.widgets.a e() {
        return this.e;
    }

    public Context getContext() {
        WeakReference<Context> weakReference = this.f;
        if (weakReference != null) {
            return (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public User f() {
        return this.j;
    }

    public e g() {
        return this.b;
    }

    public Room h() {
        return this.g;
    }

    public boolean i() {
        return this.h;
    }

    public boolean j() {
        return this.i;
    }

    public boolean k() {
        return this.l;
    }

    public int l() {
        return this.b.i();
    }

    private boolean A() {
        com.bytedance.ies.sdk.widgets.a aVar = this.e;
        return (aVar == null || ((List) ZeusTransformUtils.preCheckCast(aVar.b("data_online_changed_list", new ArrayList()), List.class, "com.byted.broadcast.lite")).isEmpty()) ? false : true;
    }

    public boolean m() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getInteractAudienceService().a()) {
            return true;
        }
        return A() && !l.b(intValue, 2);
    }

    public int n() {
        if (p()) {
            return 4;
        }
        return m() ? 2 : 1;
    }

    public void a(long j) {
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(Integer.valueOf(this.e.hashCode())), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null) {
            roomContext.f().a(Long.valueOf(j));
        }
    }

    public long o() {
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(Integer.valueOf(this.e.hashCode())), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null) {
            return ((Long) ZeusTransformUtils.preCheckCast(roomContext.f().a(), Long.class, "com.byted.broadcast.lite")).longValue();
        }
        return 0L;
    }

    public boolean p() {
        Room room;
        return (f() == null || (room = this.g) == null || room.getOwner() == null || !u() || TextUtils.equals(f().getId(), this.g.getOwner().getId())) ? false : true;
    }

    public boolean q() {
        if (m() && GiftManager.inst().isAllowSendToGuest()) {
            return true;
        }
        return u() && GiftManager.inst().getAllowSendToOtherAnchors();
    }

    public void a(User user) {
        this.k = this.j;
        this.j = user;
        a(TextUtils.equals(this.g.getOwner().getId(), this.j.getId()));
    }

    public boolean r() {
        return this.k == this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t() {
        this.c.setValue(this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[EDGE_INSN: B:26:0x0086->B:27:0x0086 BREAK  A[LOOP:0: B:6:0x0018->B:29:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:6:0x0018->B:29:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean d(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.d r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L87
            com.bytedance.android.livesdk.gift.platform.business.f r1 = com.bytedance.android.livesdk.gift.util.a.b()
            if (r1 != 0) goto Lb
            goto L87
        Lb:
            r1 = 0
            com.bytedance.android.livesdk.gift.platform.business.f r2 = com.bytedance.android.livesdk.gift.util.a.b()
            java.util.List r2 = r2.g()
            java.util.Iterator r2 = r2.iterator()
        L18:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L86
            java.lang.Object r3 = r2.next()
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.e> r4 = com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor.class
            java.lang.String r5 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r5)
            com.bytedance.android.livesdk.gift.platform.business.e r3 = (com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor) r3
            int r4 = r7.a()
            if (r4 == 0) goto L7b
            if (r4 == r0) goto L76
            r5 = 5
            if (r4 == r5) goto L6b
            r5 = 6
            if (r4 == r5) goto L6b
            r5 = 7
            if (r4 == r5) goto L60
            r5 = 12
            if (r4 == r5) goto L55
            r5 = 16
            if (r4 == r5) goto L4a
            r5 = 20
            if (r4 == r5) goto L7e
            goto L84
        L4a:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.e r1 = r6.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r1 = r1.b()
            boolean r1 = r3.d(r1)
            goto L84
        L55:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.e r1 = r6.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r1 = r1.b()
            boolean r1 = r3.c(r1)
            goto L84
        L60:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.e r1 = r6.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r1 = r1.b()
            boolean r1 = r3.b(r1)
            goto L84
        L6b:
            com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.e r1 = r6.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r1 = r1.b()
            boolean r1 = r3.a(r1)
            goto L84
        L76:
            boolean r1 = r3.a()
            goto L84
        L7b:
            r3.h()
        L7e:
            com.bytedance.android.live.base.model.user.User r1 = r6.j
            boolean r1 = r3.a(r1)
        L84:
            if (r1 == 0) goto L18
        L86:
            return r1
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.r.d(com.bytedance.android.livesdk.gift.platform.business.dialog.v2.a.d):boolean");
    }

    public boolean u() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        return l.b(intValue, 64) || l.b(intValue, 4);
    }

    public boolean v() {
        return l.b(((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 4);
    }

    public boolean w() {
        return l.b(((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 64);
    }

    public void x() {
        this.b.v();
    }

    public void onCleared() {
        WeakReference<Context> weakReference = this.f;
        if (weakReference != null) {
            weakReference.clear();
            this.f = null;
        }
        this.e = null;
        this.d.clear();
        x();
        super.onCleared();
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.l(bVar, b.a.NORMAL_SELECTED));
    }

    /* renamed from: b, reason: avoid collision after fix types in other method */
    public void b2(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        com.bytedance.android.livesdk.gift.util.a.a(new GiftStateMachineConfig.b.m(bVar, 1, 0));
    }
}
