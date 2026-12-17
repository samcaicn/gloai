package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.q;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.j;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.chatroom.ui.LandscapeTopMoreDialog;
import com.bytedance.android.livesdk.chatroom.ui.event.LandscapeSideDialogOnDismissEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.am;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.d;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.ITobTaskMgrProxy.b;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.g;
import com.bytedance.android.livesdk.popup.c;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.ab;
import com.bytedance.android.livesdk.utils.e;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: LandscapeToolbarMoreBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends a {
    private View.OnClickListener i;
    private View j;
    private LottieAnimationView k;
    private c l;
    private float m;
    private float n;
    private Disposable o;
    private Disposable p;
    private Observer<Integer> q;

    static /* synthetic */ Disposable a(d dVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        dVar.p = disposable2;
        return disposable2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a
    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Integer num) {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_more_dialog_is_show_interact_more", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.k.setBackgroundResource(0);
            this.k.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_more, "drawable", "ttlive_ic_more"));
            return;
        }
        if (num.intValue() == 1) {
            long j = ((b) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue(), b.class, "com.byted.broadcast.lite")).e;
            LottieAnimationView lottieAnimationView = this.k;
            a(j, lottieAnimationView, (FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lottieAnimationView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
            this.k.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
            return;
        }
        if (num.intValue() == 2) {
            long j2 = ((b) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue(), b.class, "com.byted.broadcast.lite")).b;
            LottieAnimationView lottieAnimationView2 = this.k;
            a(j2, lottieAnimationView2, (FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lottieAnimationView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
            this.k.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
            return;
        }
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k.clearAnimation();
        this.k.setBackgroundResource(0);
        this.k.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_more, "drawable", "ttlive_ic_more"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LandscapeToolbarMoreBehavior.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.d$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass2 extends g {
        final /* synthetic */ LifecycleOwner a;
        final /* synthetic */ LottieAnimationView b;
        final /* synthetic */ d c;

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
        public void a(Throwable th) {
        }

        AnonymousClass2(d dVar, LifecycleOwner lifecycleOwner, LottieAnimationView lottieAnimationView) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            this.c = dVar;
            this.a = lifecycleOwner2;
            this.b = lottieAnimationView;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
        public void a(long j, final String str) {
            d dVar = this.c;
            ac acVar = (ac) ZeusTransformUtils.preCheckCast(Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$d$2$eFTWmtpcG0w4CdBvvxT-Y3v2Ayo
                public final void subscribe(SingleEmitter singleEmitter) {
                    d.AnonymousClass2.a(str, singleEmitter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.a)), ac.class, "com.byted.broadcast.lite");
            final LottieAnimationView lottieAnimationView = this.b;
            d.a(dVar, acVar.a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$d$2$RtnAJKbo58xF6bAZNJOl08u6SMw
                public final void accept(Object obj) {
                    d.AnonymousClass2.a(lottieAnimationView, (JSONObject) obj);
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(String str, SingleEmitter singleEmitter) throws Exception {
            SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, "com.byted.broadcast.lite");
            e.b a = e.a(str);
            singleEmitter2.onSuccess(new JSONObject(q.b(new File(a != null ? a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : null))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(LottieAnimationView lottieAnimationView, JSONObject jSONObject) throws Exception {
            j lottiePlayService = ((ILiveSDKService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveSDKService.class), ILiveSDKService.class, "com.byted.broadcast.lite")).getLottiePlayService();
            if (lottiePlayService != null) {
                lottiePlayService.startLotteryAnimation(jSONObject, lottieAnimationView);
            }
        }
    }

    private void a(long j, LottieAnimationView lottieAnimationView, LifecycleOwner lifecycleOwner) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this, (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite"), lottieAnimationView);
        if (com.bytedance.android.live.m.e.a(IGiftService.class) == null) {
            return;
        }
        ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).getAssetsManager().a(j, anonymousClass2, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4, android.view.View.OnClickListener r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.view.View$OnClickListener> r0 = android.view.View.OnClickListener.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.view.View$OnClickListener r5 = (android.view.View.OnClickListener) r5
            r2.<init>(r3, r4)
            r3 = 1073741824(0x40000000, float:2.0)
            r2.m = r3
            r3 = 1084227584(0x40a00000, float:5.0)
            r2.n = r3
            com.bytedance.android.livesdk.chatroom.viewmodule.d.d$1 r3 = new com.bytedance.android.livesdk.chatroom.viewmodule.d.d$1
            r3.<init>()
            r2.q = r3
            r2.i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.d.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, android.view.View$OnClickListener):void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        super.a(view, aVar);
        c();
        this.j = view;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.more_toolbar_icon, "id", "more_toolbar_icon")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.k = lottieAnimationView;
        lottieAnimationView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_more_landscape, "drawable", "ttlive_ic_more_landscape"));
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.q);
        this.c.a("cmd_apply_tips", this);
        this.c.a("cmd_dismiss_apply_popup", this);
        this.c.a("data_more_dialog_is_show_interact_more", this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        super.b(view, aVar);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.q);
        this.c.a(this);
        Disposable disposable = this.o;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.o.dispose();
    }

    private void c() {
        this.d = new LandscapeTopMoreDialog(this.h, this.a, this.c);
        this.d.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$d$3DYIo5b3NwzUeRlhtLabAXy8v90
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                d.this.a(dialogInterface);
            }
        });
        ((ab) ZeusTransformUtils.preCheckCast(this.d, ab.class, "com.byted.broadcast.lite")).a(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        com.bytedance.android.livesdk.ak.a.a().a(new LandscapeSideDialogOnDismissEvent());
        this.d = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a, android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.d == null) {
            c();
        }
        View.OnClickListener onClickListener = this.i;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        super.onClick(view);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        super.a(aVar);
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j.class)) {
            b();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a
    public void b() {
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Iterator<ToolbarButton> it = a().iterator();
        while (it.hasNext()) {
            if (am.a().a(ExtendedToolbarButton.a((ToolbarButton) ZeusTransformUtils.preCheckCast(it.next(), ToolbarButton.class, "com.byted.broadcast.lite")), this.c, booleanValue)) {
                a(0);
                return;
            }
        }
        a(8);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a
    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        super.a(dVar);
        if (dVar == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        char c = 65535;
        switch (a.hashCode()) {
            case 170235087:
                if (a.equals("data_more_dialog_is_show_interact_more")) {
                    c = 0;
                    break;
                }
                break;
            case 220810209:
                if (a.equals("cmd_dismiss_apply_popup")) {
                    c = 1;
                    break;
                }
                break;
            case 774252942:
                if (a.equals("cmd_apply_tips")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                a((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().q(), Integer.class, "com.byted.broadcast.lite"));
                return;
            case 1:
                e();
                return;
            case 2:
                d();
                this.o = Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$d$b3oH0N6z9FlsGaI7l4eFBrhYiLc
                    public final void accept(Object obj) {
                        d.this.a((Long) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                    public final void accept(Object obj) {
                        ((Throwable) obj).printStackTrace();
                    }
                });
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) throws Exception {
        e();
    }

    private void d() {
        h.a().a("livesdk_guest_connection_guide_show", new HashMap(), new Object[]{s.class, Room.class});
        e();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.k.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_interact_apply, "layout", "ttlive_view_popup_interact_apply"), (ViewGroup) null, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.apply_tv, "id", "apply_tv")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.d.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.android.live.linkpk.d.h().r = "guide_show";
                d.this.e();
                ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).handleInteractClick();
            }
        });
        c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.k.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
        this.l = cVar;
        cVar.a(this.j, 1, 0, an.a(this.m), an.a(this.n));
        this.c.a("cmd_send_show_apply_popup_success", true);
        this.c.a("data_can_period_popup_show", false);
        this.c.a("cmd_dismiss_period_popup", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        c cVar = this.l;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.l.j();
        this.c.a("data_can_period_popup_show", true);
    }
}
