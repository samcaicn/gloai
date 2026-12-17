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
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.z;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.NewMessageCommand;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.e;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.ITobTaskMgrProxy.b;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.g;
import com.bytedance.android.livesdk.popup.c;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.ab;
import com.bytedance.android.livesdk.utils.e;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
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
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: PortraitToolbarMoreBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e extends a {
    private View i;
    private LottieAnimationView j;
    private c k;
    private float l;
    private float m;
    private Disposable n;
    private Disposable o;
    private Observer<Integer> p;

    static /* synthetic */ Disposable a(e eVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        eVar.o = disposable2;
        return disposable2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a
    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public e(Context context, a aVar) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), aVar);
        this.l = 2.0f;
        this.m = 5.0f;
        this.p = new Observer<Integer>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.e.1
            public /* synthetic */ void onChanged(Object obj) {
                a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
            }

            public void a(Integer num) {
                ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (e.this.j == null) {
                    return;
                }
                e.this.a(num);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        super.a(view, aVar);
        c();
        this.i = view;
        this.j = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.more_toolbar_icon, "id", "more_toolbar_icon")), LottieAnimationView.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b(this.p);
        this.c.a("cmd_apply_tips", this);
        this.c.a("cmd_dismiss_apply_popup", this);
        this.c.a("data_more_dialog_is_show_interact_more", this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        super.b(view, aVar);
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a(this.p);
        this.c.a(this);
        Disposable disposable = this.n;
        if (disposable != null && !disposable.isDisposed()) {
            this.n.dispose();
        }
        Disposable disposable2 = this.o;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.d = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Integer num) {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_more_dialog_is_show_interact_more", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.j.setBackgroundResource(0);
            this.j.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_more_broadcast, "drawable", "ttlive_ic_more_broadcast"));
            return;
        }
        if (num.intValue() == 1) {
            long j = ((b) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue(), b.class, "com.byted.broadcast.lite")).e;
            LottieAnimationView lottieAnimationView = this.j;
            a(j, lottieAnimationView, (FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lottieAnimationView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
            this.j.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
            return;
        }
        if (num.intValue() == 2) {
            long j2 = ((b) ZeusTransformUtils.preCheckCast(LiveSettingKeys.ASSET_ANIM_ID_MAP.getValue(), b.class, "com.byted.broadcast.lite")).b;
            LottieAnimationView lottieAnimationView2 = this.j;
            a(j2, lottieAnimationView2, (FragmentActivity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lottieAnimationView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"));
            this.j.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_toolbar_audience_interact, "drawable", "ttlive_bg_toolbar_audience_interact"));
            return;
        }
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j.clearAnimation();
        this.j.setBackgroundResource(0);
        this.j.setImageResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_more_broadcast, "drawable", "ttlive_ic_more_broadcast"));
    }

    private void c() {
        LiveMode liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(this.c.b("data_live_mode", LiveMode.VIDEO), LiveMode.class, "com.byted.broadcast.lite");
        this.d = new z(this.h, this.a, this.b, null, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_more_dialog_title, "string", "ttlive_broadcast_more_dialog_title")), false, ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), liveMode);
        ((ab) ZeusTransformUtils.preCheckCast(this.d, ab.class, "com.byted.broadcast.lite")).a(this.c);
        this.d.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$e$7hRxWCY_1koB7dc1XxbgS6ntTtU
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                e.this.a(dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface) {
        this.d = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a, android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.d == null) {
            c();
        }
        super.onClick(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PortraitToolbarMoreBehavior.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.d.e$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class AnonymousClass2 extends g {
        final /* synthetic */ LifecycleOwner a;
        final /* synthetic */ LottieAnimationView b;
        final /* synthetic */ e c;

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
        public void a(Throwable th) {
        }

        AnonymousClass2(e eVar, LifecycleOwner lifecycleOwner, LottieAnimationView lottieAnimationView) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            this.c = eVar;
            this.a = lifecycleOwner2;
            this.b = lottieAnimationView;
        }

        @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.g, com.bytedance.android.livesdk.gift.platform.business.effect.assets.e
        public void a(long j, final String str) {
            e eVar = this.c;
            ac acVar = (ac) ZeusTransformUtils.preCheckCast(Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$e$2$w5M-xOup-vBLSnWMAm_urQadlgE
                public final void subscribe(SingleEmitter singleEmitter) {
                    e.AnonymousClass2.a(str, singleEmitter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.a)), ac.class, "com.byted.broadcast.lite");
            final LottieAnimationView lottieAnimationView = this.b;
            e.a(eVar, acVar.a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.-$$Lambda$e$2$VM7FyJPjNYVrk4KRoQoKIC1KdXg
                public final void accept(Object obj) {
                    e.AnonymousClass2.a(lottieAnimationView, (JSONObject) obj);
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(String str, SingleEmitter singleEmitter) throws Exception {
            SingleEmitter singleEmitter2 = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, "com.byted.broadcast.lite");
            e.b a = com.bytedance.android.livesdk.utils.e.a(str);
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

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        super.a(aVar);
        if (ZeusTransformUtils.instanceOf(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j.class)) {
            if (((com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j.class, "com.byted.broadcast.lite")).a() == 0) {
                this.f = true;
                a(0);
                return;
            } else {
                b();
                return;
            }
        }
        if (!ZeusTransformUtils.instanceOf(aVar, NewMessageCommand.class) || this.e == null) {
            return;
        }
        this.g = ((NewMessageCommand) ZeusTransformUtils.preCheckCast(aVar, NewMessageCommand.class, "com.byted.broadcast.lite")).a() == 0;
        b();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.a
    public void a(d dVar) {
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
                this.n = Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.e.3
                    public /* synthetic */ void accept(Object obj) throws Exception {
                        a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                    }

                    public void a(Long l) throws Exception {
                        e.this.e();
                    }
                });
                return;
            default:
                return;
        }
    }

    private void d() {
        h.a().a("livesdk_guest_connection_guide_show", new HashMap(), new Object[]{s.class, Room.class});
        e();
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.j.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_popup_interact_apply, "layout", "ttlive_view_popup_interact_apply"), (ViewGroup) null, "com.byted.broadcast.lite");
        ((TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.apply_tv, "id", "apply_tv")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.d.e.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.android.live.linkpk.d.h().r = "guide_show";
                e.this.e();
                if (com.bytedance.android.live.m.e.a(IInteractService.class) != null) {
                    ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).handleInteractClick();
                }
            }
        });
        c cVar = (c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(((c) ZeusTransformUtils.preCheckCast(c.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.j.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b(inflate), c.class, "com.byted.broadcast.lite")).d(true), c.class, "com.byted.broadcast.lite")).c(), c.class, "com.byted.broadcast.lite");
        this.k = cVar;
        cVar.a(this.i, 1, 0, an.a(this.l), an.a(this.m));
        this.c.a("cmd_send_show_apply_popup_success", true);
        this.c.a("data_can_period_popup_show", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        c cVar = this.k;
        if (cVar == null || !cVar.i()) {
            return;
        }
        this.k.j();
        this.c.a("data_can_period_popup_show", true);
    }
}
