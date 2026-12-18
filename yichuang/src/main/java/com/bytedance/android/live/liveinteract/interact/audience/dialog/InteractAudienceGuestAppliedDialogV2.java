package com.bytedance.android.live.liveinteract.interact.audience.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.core.utils.z;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.AudienceEditReasonFragment;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.AudienceInputReasonFragment;
import com.bytedance.android.live.liveinteract.interact.audience.log.InteractAudienceGuestLog;
import com.bytedance.android.live.liveinteract.interact.audience.ui.AudienceInteractWaitingView;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceGuestAppliedDialogV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010 \u001a\u00020\u0003H\u0016J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003J\u0017\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010'J\u0012\u0010(\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020%H\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestAppliedDialogV2;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "Lcom/bytedance/android/livesdkapi/base/Observer;", "", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "currentUser", "Lcom/bytedance/android/live/base/model/user/IUser;", "getCurrentUser", "()Lcom/bytedance/android/live/base/model/user/IUser;", "setCurrentUser", "(Lcom/bytedance/android/live/base/model/user/IUser;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "getLayoutId", "getWaitingCount", "", "size", "onChanged", "", "t", "(Ljava/lang/Integer;)V", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceGuestAppliedDialogV2 extends com.bytedance.android.livesdk.widget.CommonBottomDialog implements Observer<Integer> {

    /* renamed from: a, reason: collision with root package name */
    private Room f5421a;

    /* renamed from: b, reason: collision with root package name */
    private h f5422b;

    /* renamed from: c, reason: collision with root package name */
    private CompositeDisposable f5423c;
    private com.bytedance.ies.sdk.widgets.a d;

    /* compiled from: InteractAudienceGuestAppliedDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "respose", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/GetUserWaitingRankResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.d>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.chatroom.model.interact.d> dVar) {
            User owner;
            if (dVar != null) {
                SimpleDraweeView simpleDraweeView = (HSImageView) ZeusTransformUtils.preCheckCast(InteractAudienceGuestAppliedDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_avatar, "id", "anchor_avatar")), HSImageView.class, "com.byted.broadcast.lite");
                Room f5421a = InteractAudienceGuestAppliedDialogV2.this.getF5421a();
                z.a((ImageView) simpleDraweeView, (f5421a == null || (owner = f5421a.getOwner()) == null) ? null : owner.getAvatarThumb());
                AudienceInteractWaitingView audienceInteractWaitingView = (AudienceInteractWaitingView) ZeusTransformUtils.preCheckCast(InteractAudienceGuestAppliedDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.waiting_view, "id", "waiting_view")), AudienceInteractWaitingView.class, "com.byted.broadcast.lite");
                if (audienceInteractWaitingView != null) {
                    audienceInteractWaitingView.a(((com.bytedance.android.livesdk.chatroom.model.interact.d) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.d.class, "com.byted.broadcast.lite")).c(), InteractAudienceGuestAppliedDialogV2.this.getF5422b());
                }
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(InteractAudienceGuestAppliedDialogV2.this.findViewById(ZeusTransformUtils.mapRes(R.id.waiting_count, "id", "waiting_count")), TextView.class, "com.byted.broadcast.lite");
                if (textView != null) {
                    InteractAudienceGuestAppliedDialogV2 interactAudienceGuestAppliedDialogV2 = InteractAudienceGuestAppliedDialogV2.this;
                    com.bytedance.android.livesdk.chatroom.model.interact.d dVar2 = (com.bytedance.android.livesdk.chatroom.model.interact.d) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.interact.d.class, "com.byted.broadcast.lite");
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(interactAudienceGuestAppliedDialogV2.a(dVar2 != null ? (int) dVar2.b() : 0), CharSequence.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* compiled from: InteractAudienceGuestAppliedDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            InteractAudienceGuestAppliedDialogV2.this.dismiss();
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestAppliedDialogV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InteractAudienceGuestAppliedDialogV2(android.content.Context r3, com.bytedance.ies.sdk.widgets.a r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.d = r4
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = new com.bytedance.android.livesdkapi.depend.model.live.Room
            r3.<init>()
            java.lang.String r0 = "data_room"
            java.lang.Object r3 = r4.b(r0, r3)
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r4 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r3
            r2.f5421a = r3
            java.lang.Class<com.bytedance.android.live.user.IUserService> r3 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.m.e.a(r3)
            java.lang.Class<com.bytedance.android.live.user.IUserService> r4 = com.bytedance.android.live.user.IUserService.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            com.bytedance.android.live.user.IUserService r3 = (com.bytedance.android.live.user.IUserService) r3
            com.bytedance.android.livesdk.user.f r3 = r3.user()
            com.bytedance.android.live.base.model.user.h r3 = r3.a()
            java.lang.String r4 = "ServiceManager.getServic….java).user().currentUser"
            kotlin.jvm.internal.l.b(r3, r4)
            r2.f5422b = r3
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.f5423c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestAppliedDialogV2.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a):void");
    }

    /* renamed from: c, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getD() {
        return this.d;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final Room getF5421a() {
        return this.f5421a;
    }

    /* renamed from: b, reason: from getter */
    public final h getF5422b() {
        return this.f5422b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkAudienceApi.class), LinkAudienceApi.class, "com.byted.broadcast.lite");
        Room room = this.f5421a;
        long id = room != null ? room.getId() : 0L;
        Room room2 = this.f5421a;
        Disposable subscribe = linkAudienceApi.getUserWaitingRankPosition(id, room2 != null ? room2.getId() : 0L, 4, 2).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        if (subscribe != null) {
            this.f5423c.add(subscribe);
        }
        ((TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().b((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(h.m(), CharSequence.class, "com.byted.broadcast.lite"))) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.reason_container, "id", "reason_container")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            Button button = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btn_reason, "id", "btn_reason")), Button.class, "com.byted.broadcast.lite");
            if (button != null) {
                button.setVisibility(0);
            }
        } else {
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.reason_container, "id", "reason_container")), LinearLayout.class, "com.byted.broadcast.lite");
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            Button button2 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btn_reason, "id", "btn_reason")), Button.class, "com.byted.broadcast.lite");
            if (button2 != null) {
                button2.setVisibility(8);
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.apply_reason, "id", "apply_reason")), TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
                l.b(h2, "LinkInRoomDataHolder.inst()");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(h2.m(), CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.apply_lottie, "id", "apply_lottie")), LottieAnimationView.class, "com.byted.broadcast.lite")).setAnimation("link_apply_waiting.json");
        InteractAudienceGuestLog.f5494a.b();
        ((Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btn_reason, "id", "btn_reason")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.reason_container, "id", "reason_container")), LinearLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        Room room3 = this.f5421a;
        if (room3 == null || !room3.isThirdParty) {
            return;
        }
        Button button3 = (Button) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.btn_reason, "id", "btn_reason")), Button.class, "com.byted.broadcast.lite");
        l.b(button3, "btn_reason");
        button3.setVisibility(8);
    }

    /* compiled from: InteractAudienceGuestAppliedDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.live.liveinteract.plantform.a.e a2;
            com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a a3 = com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a();
            l.b(a3, "LinkPlayerState.inst()");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(a3.q(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 1 && (a2 = com.bytedance.android.live.liveinteract.plantform.a.e.b.a()) != null) {
                a2.d();
            }
            InteractAudienceGuestAppliedDialogV2.this.dismiss();
        }
    }

    /* compiled from: InteractAudienceGuestAppliedDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (InteractAudienceGuestAppliedDialogV2.this.getF5421a() == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestAppliedDialogV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            InteractAudienceGuestAppliedDialogV2.this.dismiss();
            InteractAudienceGuestLog.f5494a.c();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestAppliedDialogV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            com.bytedance.ies.sdk.widgets.a d = InteractAudienceGuestAppliedDialogV2.this.getD();
            Room f5421a = InteractAudienceGuestAppliedDialogV2.this.getF5421a();
            l.b(f5421a, "room");
            new AudienceInputReasonFragment(context, d, f5421a).show();
        }
    }

    /* compiled from: InteractAudienceGuestAppliedDialogV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InteractAudienceGuestAppliedDialogV2.this.dismiss();
            InteractAudienceGuestLog.f5494a.c();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(InteractAudienceGuestAppliedDialogV2.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            com.bytedance.ies.sdk.widgets.a d = InteractAudienceGuestAppliedDialogV2.this.getD();
            Room f5421a = InteractAudienceGuestAppliedDialogV2.this.getF5421a();
            l.b(f5421a, "room");
            new AudienceEditReasonFragment(context, d, f5421a).show();
        }
    }

    public final String a(int i) {
        if (i == 0 || i == 1) {
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_waiting_anchor_pass, "string", "ttlive_interact_waiting_anchor_pass"));
            l.b(a2, "ResUtil.getString(R.stri…ract_waiting_anchor_pass)");
            return a2;
        }
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_pending_title_with_waiting_count, "string", "ttlive_interact_pending_title_with_waiting_count"), String.valueOf(i - 1));
        l.b(a3, "ResUtil.getString(R.stri…t, (size - 1).toString())");
        return a3;
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5423c.dispose();
        com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().a((Observer<Integer>) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_inroom_guest_applied_v2, "layout", "ttlive_dialog_interact_inroom_guest_applied_v2");
    }

    public void a(Integer num) {
        if ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 0)) {
            dismiss();
        }
    }
}
