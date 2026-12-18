package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.app.Activity;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ba;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.depend.ICaptchaCallback;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ev;
import com.bytedance.android.livesdk.verify.VerificationCodeApi;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: VerifyCodeWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\u001f\u0010\u000b\u001a\u00020\u00072\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00072\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0007H\u0016J\"\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\tH\u0002J\u001a\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/VerifyCodeWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mobVerifyClose", "", "code", "", "mobVerifyShow", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "onUnload", "reportVerifyResult", "Lcom/bytedance/android/livesdk/message/model/VerificationCodeMessage;", "data", "Lcom/bytedance/android/livesdk/verify/VerifyCodeData;", "status", "showVerifyCodeDialog", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VerifyCodeWidget extends LiveRecyclableWidget implements com.ss.ugc.live.b.a.c_.g {
    public static final a a = new a(null);
    private final CompositeDisposable b = new CompositeDisposable();

    public void a(Object[] objArr) {
    }

    /* compiled from: VerifyCodeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/verify/VerifyCodeData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.verify.a>> {
        final /* synthetic */ VerifyCodeWidget a;
        final /* synthetic */ com.ss.ugc.live.b.a.a_.b b;

        b(VerifyCodeWidget verifyCodeWidget, com.ss.ugc.live.b.a.a_.b bVar) {
            com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
            this.a = verifyCodeWidget;
            this.b = bVar2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.verify.a> dVar) {
            this.a.a((ev) ZeusTransformUtils.preCheckCast(this.b, ev.class, "com.byted.broadcast.lite"), dVar != null ? (com.bytedance.android.livesdk.verify.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.verify.a.class, "com.byted.broadcast.lite") : null);
        }
    }

    /* compiled from: VerifyCodeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerifyCodeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {
        public static final d a = new d();

        d() {
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerifyCodeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerifyCodeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Long> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            TTLiveSDK.hostService().verify().dismissCaptcha();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VerifyCodeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<Throwable> {
        public static final h a = new h();

        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    public void b(Object[] objArr) {
        com.ss.ugc.live.b.a.c_.d dVar;
        if (this.dataCenter == null || (dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        dVar.a(MessageType.VERIFY_CODE_MESSAGE.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        CompositeDisposable compositeDisposable = this.b;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        String str;
        User owner;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && bVar2.getIntType() == MessageType.VERIFY_CODE_MESSAGE.getIntType() && ZeusTransformUtils.instanceOf(bVar2, ev.class)) {
            String str2 = null;
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            long id = room != null ? room.getId() : 0L;
            if (room == null || (str = room.getOwnerUserId()) == null) {
                str = "";
            }
            if (room != null && (owner = room.getOwner()) != null) {
                str2 = owner.getId();
            }
            this.b.add(((VerificationCodeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(VerificationCodeApi.class), VerificationCodeApi.class, "com.byted.broadcast.lite")).requestVerificationCode(str, str2, id).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(this, bVar2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ev evVar, com.bytedance.android.livesdk.verify.a aVar) {
        if (evVar == null) {
            return;
        }
        TTLiveSDK.hostService().verify().showCaptcha((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a(this.context), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), aVar != null ? (int) aVar.a : 0, (ICaptchaCallback) ZeusTransformUtils.preCheckCast(new f(evVar, aVar), ICaptchaCallback.class, "com.byted.broadcast.lite"));
        this.b.add(Observable.timer(evVar.b, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(h.a, Consumer.class, "com.byted.broadcast.lite")));
        b();
    }

    /* compiled from: VerifyCodeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/VerifyCodeWidget$showVerifyCodeDialog$1", "Lcom/bytedance/android/livehostapi/business/depend/ICaptchaCallback;", "onFailure", "", "code", "", "onSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements ICaptchaCallback {
        final /* synthetic */ ev b;
        final /* synthetic */ com.bytedance.android.livesdk.verify.a c;

        f(ev evVar, com.bytedance.android.livesdk.verify.a aVar) {
            this.b = evVar;
            this.c = aVar;
        }

        @Override // com.bytedance.android.livehostapi.business.depend.ICaptchaCallback
        public void onSuccess() {
            VerifyCodeWidget.this.a(this.b, this.c, 1);
            VerifyCodeWidget.this.a(0);
        }

        @Override // com.bytedance.android.livehostapi.business.depend.ICaptchaCallback
        public void onFailure(int code) {
            VerifyCodeWidget.this.a(this.b, this.c, 0);
            VerifyCodeWidget.this.a(code);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i) {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("_param_live_platform", "live");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String ownerUserId = room.getOwnerUserId();
            kotlin.jvm.internal.l.b(ownerUserId, "room.ownerUserId");
            map.put("anchor_id", ownerUserId);
            switch (i) {
                case 0:
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("type", "pass");
                    break;
                case 1:
                case 2:
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("type", "notpass");
                    break;
                case 3:
                case 4:
                case 5:
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("type", "shutdown");
                    break;
                case 6:
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("type", "timeout");
                    break;
                default:
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("type", "shutdown");
                    break;
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_verification_code_close", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        }
    }

    private final void b() {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("_param_live_platform", "live");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String ownerUserId = room.getOwnerUserId();
            kotlin.jvm.internal.l.b(ownerUserId, "room.ownerUserId");
            map.put("anchor_id", ownerUserId);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_verification_code_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ev evVar, com.bytedance.android.livesdk.verify.a aVar, int i) {
        this.b.add(((VerificationCodeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(VerificationCodeApi.class), VerificationCodeApi.class, "com.byted.broadcast.lite")).reportVerificationResult(evVar.a, evVar.getMessageId(), i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(e.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    /* compiled from: VerifyCodeWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/VerifyCodeWidget$Companion;", "", "()V", "FAILURE", "", "SUCCESS", "VERIFY_FAIL", "VERIFY_FAIL_CLOSE", "VERIFY_FAIL_CLOSE_APP", "VERIFY_FAIL_CLOSE_BACK", "VERIFY_FAIL_CLOSE_MASK", "VERIFY_FAIL_NETWORK", "VERIFY_SUCCESS", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
