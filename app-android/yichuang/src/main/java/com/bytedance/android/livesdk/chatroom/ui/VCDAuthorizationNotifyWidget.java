package com.bytedance.android.livesdk.chatroom.ui;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.authorize.AuthorizeApi;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.AuthorizationNotifyDialogFragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.f;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: VCDAuthorizationNotifyWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 62\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u000256B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u000bH\u0002J \u0010#\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000bH\u0002J\u000e\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'J\u0012\u0010)\u001a\u00020\u001b2\b\u0010*\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010+\u001a\u00020\u001bH\u0016J\b\u0010,\u001a\u00020\u001bH\u0016J\b\u0010-\u001a\u00020\u001bH\u0016J\u0010\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020\u0006H\u0016J\u0010\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\tH\u0002J\u0018\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u00020\u00182\b\u0010\u001f\u001a\u0004\u0018\u000104R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/VCDAuthorizationNotifyWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/bytedance/android/livesdk/chatroom/ui/AuthorizationNotifyDialogFragment$DialogCallback;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "isScreenPortrait", "", "(Z)V", "anchorId", "", "authorizationNotifyMsg", "Lcom/bytedance/android/livesdk/message/model/AuthorizationNotifyMessage;", "contentAuthorizeCallback", "Lcom/bytedance/android/livesdk/chatroom/ui/VCDAuthorizationNotifyWidget$AuthorizeCallback;", "dialogFragment", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "getDialogFragment", "()Lcom/bytedance/android/livesdk/LiveDialogFragment;", "setDialogFragment", "(Lcom/bytedance/android/livesdk/LiveDialogFragment;)V", "isAuthorizing", "()Z", "mMessageCache", "mRoomCache", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "relationAuthorizeCallback", "authorizeRelation", "", "authorizeMsg", "finishMsg", "handleMsg", "message", "Lcom/bytedance/android/livesdk/message/model/BaseLiveMessage;", "logGuidShow", "authorizationNotifyMessage", "logGuideClick", "isAgree", "onAuthorizeFail", "type", "", "onAuthorizeSuccess", "onChanged", "t", "onCreate", "onDestroy", "onDialogClickAuthorize", "onDialogDismiss", "isClick", "reportTipDismissed", "from", "showNotifyDialog", "room", "Lcom/bytedance/android/livesdkapi/message/BaseMessage;", "AuthorizeCallback", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VCDAuthorizationNotifyWidget extends LiveWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, AuthorizationNotifyDialogFragment.b {
    public static final b a = new b(null);
    private LiveDialogFragment b;
    private com.bytedance.android.livesdk.message.model.f c;
    private a d;
    private a e;
    private Room f;
    private com.bytedance.android.livesdk.message.model.f g;
    private String h;
    private final boolean i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VCDAuthorizationNotifyWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        public static final c a = new c();

        c() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VCDAuthorizationNotifyWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "e", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b_.a.b("VCDAuthorizationNotifyWidget", "reportTipDismissed fail", th);
        }
    }

    public VCDAuthorizationNotifyWidget(boolean z) {
        this.i = z;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    private final boolean b() {
        return (this.b == null && this.d == null && this.e == null) ? false : true;
    }

    /* compiled from: VCDAuthorizationNotifyWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/VCDAuthorizationNotifyWidget$Companion;", "", "()V", "CONTENT_CALLBACK", "", "FRAGMENT_TAG", "", "RELATION_CALLBACK", "TAG", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (kotlin.jvm.internal.l.a(dVar != null ? dVar.a() : null, "cmd_start_count_authorization")) {
            Room room = this.f;
            if (room != null && this.g != null) {
                if (room == null) {
                    kotlin.jvm.internal.l.a();
                }
                com.bytedance.android.livesdk.message.model.f fVar = this.g;
                if (fVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                a(room, (BaseMessage) ZeusTransformUtils.preCheckCast(fVar, BaseMessage.class, "com.byted.broadcast.lite"));
            }
            this.f = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
            this.g = (com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite");
        }
    }

    public void onCreate() {
        super.onCreate();
        this.dataCenter.a("cmd_start_count_authorization", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public void onDestroy() {
        super.onDestroy();
        this.c = (com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite");
        a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
        a aVar2 = this.e;
        if (aVar2 != null) {
            aVar2.a();
        }
        LiveDialogFragment liveDialogFragment = this.b;
        if (liveDialogFragment != null) {
            liveDialogFragment.dismiss();
            this.b = (LiveDialogFragment) ZeusTransformUtils.preCheckCast((Object) null, LiveDialogFragment.class, "com.byted.broadcast.lite");
        }
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public final void a(Room room, BaseMessage baseMessage) {
        kotlin.jvm.internal.l.d(room, "room");
        if (b() || !ZeusTransformUtils.instanceOf(baseMessage, com.bytedance.android.livesdk.message.model.f.class)) {
            c();
            return;
        }
        this.h = room.getOwnerUserId();
        glide.b bVar = ((com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite")).d;
        boolean z = true;
        boolean z2 = (bVar == null || !bVar.a || bVar.b) ? false : true;
        glide.c cVar = ((com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite")).e;
        if (cVar != null) {
            if (!z2 && (!cVar.a || cVar.b)) {
                z = false;
            }
            z2 = z;
        }
        if (z2 && !com.bytedance.android.livesdk.slideuptip.b.a()) {
            com.bytedance.android.livesdk.c a2 = com.bytedance.android.livesdk.c_.a();
            kotlin.jvm.internal.l.b(a2, "DialogManager.getInstance()");
            if (!a2.d()) {
                this.c = (com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite");
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite")).c, CharSequence.class, "com.byted.broadcast.lite"))) {
                    AuthorizationNotifyDialogFragment.a aVar = AuthorizationNotifyDialogFragment.c;
                    AuthorizationNotifyDialogFragment.b bVar2 = (AuthorizationNotifyDialogFragment.b) ZeusTransformUtils.preCheckCast(this, AuthorizationNotifyDialogFragment.b.class, "com.byted.broadcast.lite");
                    String str = ((com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite")).b;
                    if (str == null) {
                        str = "";
                    }
                    AuthorizationNotifyDialogFragment a3 = aVar.a(bVar2, str);
                    Widget.a aVar2 = this.widgetCallback;
                    kotlin.jvm.internal.l.b(aVar2, "widgetCallback");
                    com.bytedance.ies.sdk.widgets.h a4 = aVar2.a();
                    kotlin.jvm.internal.l.b(a4, "widgetCallback.widgetManager");
                    a3.showNow(a4.getChildFragmentManager(), "vcd_authorization_notify");
                    this.b = (LiveDialogFragment) ZeusTransformUtils.preCheckCast(a3, LiveDialogFragment.class, "com.byted.broadcast.lite");
                } else if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite")).c, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("large", CharSequence.class, "com.byted.broadcast.lite"))) {
                    a();
                }
                a(String.valueOf(this.h), (com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        c();
        this.f = room;
        this.g = (com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(baseMessage, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite");
    }

    public final boolean a(com.bytedance.android.livesdk.message.model.i iVar) {
        kotlin.jvm.internal.l.d(iVar, "message");
        if (ZeusTransformUtils.instanceOf(iVar, com.bytedance.android.livesdk.message.model.f.class) && this.i) {
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast(iVar, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite")).b, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || kotlin.e.n.a(charSequence))) {
                IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
                kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IHostContext::class.java)");
                if (!((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).isNeedProtectUnderage() && ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void c() {
        this.c = (com.bytedance.android.livesdk.message.model.f) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.livesdk.message.model.f.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
    }

    private final void a(com.bytedance.android.livesdk.message.model.f fVar) {
        glide.c cVar;
        this.e = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
        if (fVar != null && (cVar = fVar.e) != null) {
            if ((!cVar.b && cVar.a ? cVar : null) != null) {
                a aVar = new a(this, 2);
                IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
                Context context = this.context;
                if (context == null) {
                    throw new kotlin.u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                }
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite");
                String str = cVar.e;
                if (str == null) {
                    str = "";
                }
                String str2 = fVar.a;
                iUserService.showVcdRelationshipGrant(fragmentActivity, str, str2 != null ? str2 : "", (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.preCheckCast(aVar, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite"));
                this.e = aVar;
            }
        }
        if (this.e != null) {
            return;
        }
        c();
        kotlin.ab abVar = kotlin.ab.a;
    }

    public final void a(int i) {
        if (i == 1) {
            a(this.c);
        } else if (i == 2) {
            c();
        } else {
            c();
        }
    }

    public final void b(int i) {
        com.bytedance.android.livesdk.message.model.f fVar = this.c;
        if (fVar != null) {
            String str = fVar.a;
            kotlin.jvm.internal.l.b(str, "it.from");
            a(str);
        }
        c();
    }

    private final void a(String str) {
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(((AuthorizeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(AuthorizeApi.class), AuthorizeApi.class, "com.byted.broadcast.lite")).reportAuthorizationTipDismissed(str).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AuthorizationNotifyDialogFragment.b
    public void a() {
        this.b = (LiveDialogFragment) ZeusTransformUtils.preCheckCast((Object) null, LiveDialogFragment.class, "com.byted.broadcast.lite");
        this.d = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.message.model.f fVar = this.c;
        if (fVar != null) {
            glide.b bVar = fVar.d;
            if (bVar != null) {
                glide.b bVar2 = !bVar.b && bVar.a ? bVar : null;
                if (bVar2 != null) {
                    a aVar = new a(this, 1);
                    IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
                    Context context = this.context;
                    if (context == null) {
                        throw new kotlin.u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                    }
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite");
                    String str = bVar2.e;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = fVar.a;
                    iUserService.showVcdContentGrant(fragmentActivity, str, str2 != null ? str2 : "", (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.preCheckCast(aVar, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite"));
                    this.d = aVar;
                }
            }
            a(String.valueOf(this.h), true, fVar);
        }
        if (this.d != null) {
            return;
        }
        a(this.c);
        kotlin.ab abVar = kotlin.ab.a;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.AuthorizationNotifyDialogFragment.b
    public void a(boolean z) {
        com.bytedance.android.livesdk.message.model.f fVar = this.c;
        if (fVar != null) {
            String str = fVar.a;
            kotlin.jvm.internal.l.b(str, "it.from");
            a(str);
            a(String.valueOf(this.h), false, fVar);
        }
        this.b = (LiveDialogFragment) ZeusTransformUtils.preCheckCast((Object) null, LiveDialogFragment.class, "com.byted.broadcast.lite");
        c();
    }

    private final void a(String str, com.bytedance.android.livesdk.message.model.f fVar) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", str);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str2 = fVar.a;
        if (str2 == null) {
            str2 = "";
        }
        map.put("scene_type", str2);
        com.bytedance.android.livesdk.log.h.a().a("vcd_auth_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    private final void a(String str, boolean z, com.bytedance.android.livesdk.message.model.f fVar) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", str);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str2 = fVar.a;
        if (str2 == null) {
            str2 = "";
        }
        map.put("scene_type", str2);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_agree", z ? "yes" : "no");
        com.bytedance.android.livesdk.log.h.a().a("vcd_auth_guide_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: VCDAuthorizationNotifyWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0016J\u0006\u0010\u0011\u001a\u00020\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/VCDAuthorizationNotifyWidget$AuthorizeCallback;", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$AuthorizeCallback;", "widget", "Lcom/bytedance/android/livesdk/chatroom/ui/VCDAuthorizationNotifyWidget;", "type", "", "(Lcom/bytedance/android/livesdk/chatroom/ui/VCDAuthorizationNotifyWidget;I)V", "getType", "()I", "getWidget", "()Lcom/bytedance/android/livesdk/chatroom/ui/VCDAuthorizationNotifyWidget;", "setWidget", "(Lcom/bytedance/android/livesdk/chatroom/ui/VCDAuthorizationNotifyWidget;)V", "onAuthorized", "", "onDisauthorized", "onInterrupted", "release", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IHostBusiness.AuthorizeCallback {
        private VCDAuthorizationNotifyWidget a;
        private final int b;

        public a(VCDAuthorizationNotifyWidget vCDAuthorizationNotifyWidget, int i) {
            this.a = vCDAuthorizationNotifyWidget;
            this.b = i;
        }

        /* renamed from: getType, reason: from getter */
        public final int getB() {
            return this.b;
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onAuthorized() {
            VCDAuthorizationNotifyWidget vCDAuthorizationNotifyWidget = this.a;
            if (vCDAuthorizationNotifyWidget != null) {
                vCDAuthorizationNotifyWidget.a(this.b);
            }
            a();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onDisauthorized() {
            VCDAuthorizationNotifyWidget vCDAuthorizationNotifyWidget = this.a;
            if (vCDAuthorizationNotifyWidget != null) {
                vCDAuthorizationNotifyWidget.b(this.b);
            }
            a();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onInterrupted() {
            VCDAuthorizationNotifyWidget vCDAuthorizationNotifyWidget = this.a;
            if (vCDAuthorizationNotifyWidget != null) {
                vCDAuthorizationNotifyWidget.b(this.b);
            }
            a();
        }

        public final void a() {
            VCDAuthorizationNotifyWidget vCDAuthorizationNotifyWidget = this.a;
            if (vCDAuthorizationNotifyWidget != null) {
                int i = this.b;
                if (i == 1) {
                    vCDAuthorizationNotifyWidget.d = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
                } else if (i == 2) {
                    vCDAuthorizationNotifyWidget.e = (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite");
                }
            }
            this.a = (VCDAuthorizationNotifyWidget) ZeusTransformUtils.preCheckCast((Object) null, VCDAuthorizationNotifyWidget.class, "com.byted.broadcast.lite");
        }
    }
}
