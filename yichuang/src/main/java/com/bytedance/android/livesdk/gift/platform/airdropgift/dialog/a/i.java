package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a;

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
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.l;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.airdropgift.core.AirdropGiftManager;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.g;
import com.bytedance.android.livesdk.gift.platform.business.IGiftDialogInterceptor;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AirdropGiftViewModelManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i extends ViewModel implements g.a<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?>> {
    private final d a = new d();
    private final c b;
    private final MutableLiveData<c> c;
    private final List<a> d;
    private com.bytedance.ies.sdk.widgets.a e;
    private WeakReference<Context> f;
    private Room g;
    private boolean h;
    private boolean i;
    private User j;
    private boolean k;
    private LottieAnimationView l;
    private Disposable m;
    private com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h> n;

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.g.a
    public /* synthetic */ void a(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b<?> bVar) {
        a2((com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b) ZeusTransformUtils.preCheckCast(bVar, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b.class, "com.byted.broadcast.lite"));
    }

    public i() {
        c cVar = new c();
        this.b = cVar;
        MutableLiveData<c> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = new ArrayList();
        this.k = true;
        this.l = null;
        this.n = new com.bytedance.android.livesdk.user.g<com.bytedance.android.live.base.model.user.h>() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i.1
            public /* synthetic */ void onNext(Object obj) {
                a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
            }

            public void a(com.bytedance.android.live.base.model.user.h hVar) {
                super.onNext((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.wrapperContextForParams(hVar, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
                IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
                if (iWalletService != null) {
                    iWalletService.walletCenter().c();
                }
                i.this.c(new b(22, null));
                i.this.c.setValue(i.this.b);
            }
        };
        mutableLiveData.setValue(cVar);
    }

    public boolean a(b bVar) {
        if (bVar == null) {
            return false;
        }
        c(bVar);
        if (e(bVar)) {
            return false;
        }
        Iterator<a> it = this.d.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).b(bVar)) {
                z = true;
            }
        }
        boolean d = d(bVar);
        q();
        return z || d;
    }

    public boolean a(com.bytedance.android.live.core.utils.a.a<Boolean> aVar, int i) {
        final com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        if (com.bytedance.android.livesdk.gift.util.a.b() == null) {
            return false;
        }
        final b bVar = new b(7, Integer.valueOf(i));
        Iterator<IGiftDialogInterceptor> it = com.bytedance.android.livesdk.gift.util.a.b().g().iterator();
        while (it.hasNext()) {
            IGiftDialogInterceptor iGiftDialogInterceptor = (IGiftDialogInterceptor) ZeusTransformUtils.preCheckCast(it.next(), IGiftDialogInterceptor.class, "com.byted.broadcast.lite");
            if (iGiftDialogInterceptor.e(this.b.b())) {
                c(bVar);
                iGiftDialogInterceptor.a(this.b.b(), new com.bytedance.android.live.core.utils.a.a() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$i$1F6QOIP53BYm-4UNWv01hqRumuA
                    public final void accept(Object obj) {
                        i.this.a(aVar2, bVar, (Boolean) obj);
                    }
                });
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.utils.a.a aVar, b bVar, Boolean bool) {
        com.bytedance.android.live.core.utils.a.a aVar2 = (com.bytedance.android.live.core.utils.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.utils.a.a.class, "com.byted.broadcast.lite");
        if (bool.booleanValue()) {
            aVar2.accept(false);
            return;
        }
        Iterator<a> it = this.d.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).b(bVar)) {
                z = true;
            }
        }
        boolean d = d(bVar);
        q();
        aVar2.accept(Boolean.valueOf(z || d));
    }

    public void b(b bVar) {
        if (bVar == null) {
            return;
        }
        c(bVar);
        if (!e(bVar)) {
            d(bVar);
            q();
        } else {
            q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(b bVar) {
        this.a.a(this.b, bVar);
    }

    private boolean d(b bVar) {
        Object b = bVar.b();
        int a = bVar.a();
        if (a == 0 || a == 1) {
            return true;
        }
        if (a == 8) {
            if (ZeusTransformUtils.instanceOf(b, String.class)) {
                a((String) ZeusTransformUtils.preCheckCast(b, String.class, "com.byted.broadcast.lite"));
                return true;
            }
            a("click");
            return true;
        }
        if (a != 11) {
            return false;
        }
        if (ZeusTransformUtils.instanceOf(b, Integer.class)) {
            a(((Integer) ZeusTransformUtils.preCheckCast(b, Integer.class, "com.byted.broadcast.lite")).intValue());
            return true;
        }
        a(1001);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a() {
        /*
            r7 = this;
            com.bytedance.android.live.network.impl.c.f r0 = com.bytedance.android.live.network.impl.utils.f.a()
            boolean r0 = r0.c()
            r1 = 0
            if (r0 == 0) goto Lc
            return r1
        Lc:
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c r0 = r7.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r0 = r0.b()
            java.lang.Class<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a> r2 = com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.a.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r0, r2)
            r3 = 0
            if (r2 == 0) goto L52
            java.lang.Object r2 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.c> r4 = com.bytedance.android.livesdk.gift.model.c.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r4)
            java.lang.String r4 = "com.byted.broadcast.lite"
            if (r2 == 0) goto L39
            java.lang.Object r0 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.c> r2 = com.bytedance.android.livesdk.gift.model.c.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r4)
            com.bytedance.android.livesdk.gift.model.c r0 = (com.bytedance.android.livesdk.gift.model.c) r0
            r6 = r3
            r3 = r0
            r0 = r6
            goto L53
        L39:
            java.lang.Object r2 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.Prop> r5 = com.bytedance.android.livesdk.gift.model.Prop.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r5)
            if (r2 == 0) goto L52
            java.lang.Object r0 = r0.y()
            java.lang.Class<com.bytedance.android.livesdk.gift.model.Prop> r2 = com.bytedance.android.livesdk.gift.model.Prop.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r4)
            com.bytedance.android.livesdk.gift.model.Prop r0 = (com.bytedance.android.livesdk.gift.model.Prop) r0
            goto L53
        L52:
            r0 = r3
        L53:
            boolean r2 = r7.b()
            if (r2 != 0) goto L82
            boolean r2 = r7.b(r3, r0)
            if (r2 != 0) goto L60
            return r1
        L60:
            boolean r0 = r7.a(r3, r0)
            if (r0 != 0) goto L67
            return r1
        L67:
            boolean r0 = r7.r()
            if (r0 != 0) goto L82
            boolean r0 = r7.l()
            if (r0 != 0) goto L82
            int r0 = com.byted.broadcast.lite.R.string.ttlive_send_to_guest_disconnected
            java.lang.String r2 = "string"
            java.lang.String r3 = "ttlive_send_to_guest_disconnected"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            com.bytedance.android.live.core.utils.au.a(r0)
            return r1
        L82:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i.a():boolean");
    }

    private boolean a(com.bytedance.android.livesdk.gift.model.c cVar, Prop prop) {
        if (b() || !l() || r()) {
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

    private boolean b(com.bytedance.android.livesdk.gift.model.c cVar, Prop prop) {
        if (b() || !r()) {
            return true;
        }
        if (!AirdropGiftManager.inst().getAllowSendToOtherAnchors()) {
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

    public boolean b() {
        return this.k;
    }

    public boolean c() {
        String id = this.j.getId();
        Iterator it = ((List) ZeusTransformUtils.preCheckCast(this.e.b("data_online_changed_list", new ArrayList()), List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(((com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite")).a().getId(), id)) {
                return true;
            }
        }
        return false;
    }

    public boolean d() {
        String id = this.j.getId();
        if (t()) {
            Iterator it = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getMultiAnchorLink().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).a().getId(), id)) {
                    return true;
                }
            }
            return false;
        }
        if (s()) {
            return TextUtils.equals(com.bytedance.android.live.linkpk.c.h().e, id);
        }
        return false;
    }

    private void a(String str) {
        IWalletService iWalletService;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            d(new b(11, 1002));
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(com.bytedance.android.livesdk.user.h.f)) {
            return;
        }
        if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_ROOM_CHARGE_TYPE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 1) {
            b(str);
        } else {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(context, Activity.class) && (iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite")) != null) {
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
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            if (iWalletService.getRechargeType() != 3) {
                iWalletService.showRechargeDialog(fragmentActivity, bundle, this.e, new com.bytedance.android.live.wallet.c() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.-$$Lambda$i$Tyn3Iz2ga_JRXfEVDf-6znOX3LI
                    public final void onDismiss(DialogInterface dialogInterface) {
                        i.this.a(dialogInterface);
                    }
                });
                a(new b(1, null));
            } else {
                iWalletService.showRechargeDialog(fragmentActivity, bundle, this.e, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        v();
    }

    private void v() {
        if (this.g != null) {
            ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, "com.byted.broadcast.lite")).openGiftDialog(100, this.g.getOwner());
        }
    }

    private void a(int i) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_login_dialog_2_1_live_gift, "string", "ttlive_login_dialog_2_1_live_gift"))).setFromType(i).setEnterFrom("live_detail").setActionType("gift_send").setSource("gift").build()).subscribe(this.n);
    }

    public void a(a aVar) {
        aVar.a(this);
        if (this.d.contains(aVar)) {
            return;
        }
        this.d.add(aVar);
    }

    public void a(LifecycleOwner lifecycleOwner, Observer<c> observer) {
        this.c.observe((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite"));
    }

    public void a(LifecycleOwner lifecycleOwner) {
        this.c.removeObservers((LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"));
    }

    public void a(Context context, com.bytedance.ies.sdk.widgets.a aVar, User user) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || aVar == null || user == null) {
            return;
        }
        this.e = aVar;
        this.g = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        this.h = ((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.i = ((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.j = user;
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

    public c g() {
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

    public int k() {
        return this.b.g();
    }

    private boolean w() {
        if (this.e == null) {
            return false;
        }
        return !((List) ZeusTransformUtils.preCheckCast(r0.b("data_online_changed_list", new ArrayList()), List.class, "com.byted.broadcast.lite")).isEmpty();
    }

    public boolean l() {
        return w();
    }

    public int m() {
        if (n()) {
            return 4;
        }
        return l() ? 2 : 1;
    }

    public boolean n() {
        return (f() == null || this.g.getOwner() == null || !r() || TextUtils.equals(f().getId(), this.g.getOwner().getId())) ? false : true;
    }

    public boolean o() {
        if (w() && GiftManager.inst().isAllowSendToGuest()) {
            return true;
        }
        return r() && GiftManager.inst().getAllowSendToOtherAnchors();
    }

    public void p() {
        Disposable disposable = this.m;
        if (disposable != null && !disposable.isDisposed()) {
            this.m.dispose();
            this.m = null;
        }
        LottieAnimationView lottieAnimationView = this.l;
        if (lottieAnimationView == null || !lottieAnimationView.isAnimating()) {
            return;
        }
        this.l.cancelAnimation();
        this.l.setVisibility(8);
        this.l = null;
    }

    public void a(LottieAnimationView lottieAnimationView, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        this.l = lottieAnimationView;
        this.m = disposable2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        this.c.setValue(this.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[EDGE_INSN: B:26:0x0086->B:27:0x0086 BREAK  A[LOOP:0: B:6:0x0018->B:29:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:6:0x0018->B:29:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean e(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b r7) {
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
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c r1 = r6.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r1 = r1.b()
            boolean r1 = r3.d(r1)
            goto L84
        L55:
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c r1 = r6.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r1 = r1.b()
            boolean r1 = r3.c(r1)
            goto L84
        L60:
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c r1 = r6.b
            com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b r1 = r1.b()
            boolean r1 = r3.b(r1)
            goto L84
        L6b:
            com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c r1 = r6.b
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i.e(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b):boolean");
    }

    public boolean r() {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue();
        return l.b(intValue, 64) || l.b(intValue, 4);
    }

    public boolean s() {
        return l.b(((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 4);
    }

    public boolean t() {
        return l.b(((Integer) ZeusTransformUtils.preCheckCast(this.e.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue(), 64);
    }

    public void u() {
        this.b.q();
    }

    public void onCleared() {
        WeakReference<Context> weakReference = this.f;
        if (weakReference != null) {
            weakReference.clear();
            this.f = null;
        }
        this.e = null;
        this.d.clear();
        u();
        super.onCleared();
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b bVar) {
        a(new b(6, bVar));
    }
}
