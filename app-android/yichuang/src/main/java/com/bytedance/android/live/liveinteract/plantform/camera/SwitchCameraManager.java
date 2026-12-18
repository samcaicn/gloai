package com.bytedance.android.live.liveinteract.plantform.camera;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.liveinteract.plantform.api.LinkCameraApi;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.utils.OpenCameraFrequencyUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ch;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeApplyContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateLinkTypeReplyContent;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import kotlin.n;

/* compiled from: SwitchCameraManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u001e\u001a\u00020\u0018H\u0016J\u0006\u0010\u001f\u001a\u00020 J\u0012\u0010!\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0010\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020#H\u0002J\u0006\u0010&\u001a\u00020 J\u0012\u0010'\u001a\u00020 2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0018\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020-H\u0016J\u0006\u0010.\u001a\u00020 J\u0018\u0010/\u001a\u00020 2\u0006\u0010+\u001a\u00020#2\u0006\u00100\u001a\u00020\u0018H\u0016J2\u00101\u001a\u00020 2\u0006\u00100\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u00182\b\u00105\u001a\u0004\u0018\u000106H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/camera/SwitchCameraManager;", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCameraManager;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "mContext", "Landroid/content/Context;", "mDataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "mUserInfoCenter", "Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mSwitchCamera", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCamera;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/liveinteract/plantform/base/ILinkUserInfoCenter;Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCamera;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "dialog", "Landroid/app/Dialog;", "frequencyUtils", "Lcom/bytedance/android/live/liveinteract/videotalk/utils/OpenCameraFrequencyUtils;", "getFrequencyUtils", "()Lcom/bytedance/android/live/liveinteract/videotalk/utils/OpenCameraFrequencyUtils;", "setFrequencyUtils", "(Lcom/bytedance/android/live/liveinteract/videotalk/utils/OpenCameraFrequencyUtils;)V", "isCloseByServer", "", "mIsAnchor", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "canOpenCamera", "end", "", "isOpenCamera", "interactId", "", "logClick", "selection", "onJoinSuccess", "onMessage", "message", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "replyCamera", "targetUid", "replyType", "", "start", "switchOtherCamera", "openCamera", "switchSelfCamera", "switchCamera", "skipServer", "skipFrequncy", "callback", "Lcom/bytedance/android/live/liveinteract/plantform/camera/ISwitchCallback;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.b.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SwitchCameraManager implements ISwitchCameraManager, com.ss.ugc.live.b.a.c_.g {
    private final CompositeDisposable b;
    private com.ss.ugc.live.b.a.c_.d c;
    private Dialog d;
    private Room e;
    private boolean f;
    private boolean g;
    private OpenCameraFrequencyUtils h;
    private final Context i;
    private final com.bytedance.ies.sdk.widgets.a j;
    private final h<com.bytedance.android.live.liveinteract.plantform.model.d> k;
    private final ISwitchCamera l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/UpdateLinkTypeReplyResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<UpdateLinkTypeReplyResponse>> {
        final /* synthetic */ int b;

        c(int i) {
            this.b = i;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<UpdateLinkTypeReplyResponse> dVar) {
            if (this.b == dq.Agree.ordinal()) {
                ISwitchCameraManager.b.a(SwitchCameraManager.this, true, false, true, false, null, 24, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/interact/UpdateLinkTypeApplyResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<com.bytedance.android.live.network.response.d<UpdateLinkTypeApplyResponse>> {
        public static final f a = new f();

        f() {
        }

        public final void a(com.bytedance.android.live.network.response.d<UpdateLinkTypeApplyResponse> dVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), th);
        }
    }

    public SwitchCameraManager(Context context, com.bytedance.ies.sdk.widgets.a aVar, h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar, ISwitchCamera iSwitchCamera) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        ISwitchCamera iSwitchCamera2 = (ISwitchCamera) ZeusTransformUtils.wrapperContextForParams(iSwitchCamera, ISwitchCamera.class, "com.byted.broadcast.lite");
        l.d(context2, "mContext");
        l.d(aVar, "mDataCenter");
        l.d(iSwitchCamera2, "mSwitchCamera");
        this.i = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.j = aVar;
        this.k = hVar2;
        this.l = iSwitchCamera2;
        this.b = new CompositeDisposable();
        this.h = new OpenCameraFrequencyUtils();
    }

    public final void b() {
        this.e = (Room) ZeusTransformUtils.preCheckCast(this.j.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite");
        Object b2 = this.j.b("data_is_anchor", false);
        l.b(b2, "mDataCenter.get(WidgetCo…nt.DATA_IS_ANCHOR, false)");
        this.f = ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.j.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.c = dVar;
        if (dVar != null) {
            dVar.a(MessageType.LINKER.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        com.ss.ugc.live.b.a.c_.d dVar2 = this.c;
        if (dVar2 != null) {
            dVar2.a(MessageType.LINK_MIC.getIntType(), (com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        n a2 = j.a((Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, "com.byted.broadcast.lite"));
        ((SwitchCameraContext) ZeusTransformUtils.preCheckCast(a2.a(), SwitchCameraContext.class, "com.byted.broadcast.lite")).a().b(this);
        com.bytedance.live.datacontext.h.a((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast(a2.a(), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), "ISwitchCameraManager");
        this.b.add((Disposable) ZeusTransformUtils.preCheckCast(a2.b(), Disposable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/plantform/camera/SwitchCameraContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class e extends kotlin.jvm.internal.j implements Function0<SwitchCameraContext> {
        public static final e a = new e();

        e() {
            super(0);
        }

        public final String getName() {
            return "<init>";
        }

        public final kotlin.c.d getOwner() {
            return x.b(SwitchCameraContext.class);
        }

        public final String getSignature() {
            return "<init>()V";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SwitchCameraContext invoke() {
            return new SwitchCameraContext();
        }
    }

    public final void c() {
        this.g = false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager
    public boolean a(String str) {
        List<com.bytedance.android.live.liveinteract.plantform.model.d> c2;
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        if (l.a(str, h.b())) {
            return this.l.isCameraOn();
        }
        h<com.bytedance.android.live.liveinteract.plantform.model.d> hVar = this.k;
        if (hVar == null || (c2 = hVar.c()) == null) {
            return false;
        }
        Iterator<com.bytedance.android.live.liveinteract.plantform.model.d> it = c2.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.liveinteract.plantform.model.d dVar = (com.bytedance.android.live.liveinteract.plantform.model.d) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.liveinteract.plantform.model.d.class, "com.byted.broadcast.lite");
            l.b(dVar, "playInfo");
            if (l.a(dVar.d(), str)) {
                return dVar.g() == 1;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager
    public void a(boolean z, boolean z2, boolean z3, boolean z4, ISwitchCallback iSwitchCallback) {
        ISwitchCallback iSwitchCallback2 = (ISwitchCallback) ZeusTransformUtils.wrapperContextForParams(iSwitchCallback, ISwitchCallback.class, "com.byted.broadcast.lite");
        if (this.f) {
            if (iSwitchCallback2 != null) {
                iSwitchCallback2.onSuccess();
            }
        } else {
            if (!this.h.canOpenCamera() && !z3 && !z4) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_camera_toofast, "string", "ttlive_interact_camera_toofast"));
                if (iSwitchCallback2 != null) {
                    iSwitchCallback2.onSuccess();
                    return;
                }
                return;
            }
            this.l.switchCamera(z, z2, z3, z4, iSwitchCallback2);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager
    public void a(String str, boolean z) {
        l.d(str, "targetUid");
        if (!this.h.canOpenCamera()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_camera_toofast, "string", "ttlive_interact_camera_toofast"));
            return;
        }
        int i = z ? 1 : 2;
        LinkCameraApi linkCameraApi = (LinkCameraApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkCameraApi.class), LinkCameraApi.class, "com.byted.broadcast.lite");
        Room room = this.e;
        this.b.add(linkCameraApi.updateLinkTypeApply(room != null ? room.getId() : 0L, str, i, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(glide.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    public void a(String str, int i) {
        l.d(str, "targetUid");
        LinkCameraApi linkCameraApi = (LinkCameraApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkCameraApi.class), LinkCameraApi.class, "com.byted.broadcast.lite");
        Room room = this.e;
        this.b.add(linkCameraApi.updateLinkTypeReply(room != null ? room.getId() : 0L, str, i).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(i), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        LinkerUpdateLinkTypeReplyContent linkerUpdateLinkTypeReplyContent;
        String str;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a2;
        List<Integer> b2;
        r<IVideoTalkRoomSubScene> r2;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
        SwitchSceneWithPlayModeEvent a3;
        r<IVideoTalkRoomSubScene> r3;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene3;
        SwitchSceneWithPlayModeEvent a4;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && ZeusTransformUtils.instanceOf(bVar2, ch.class)) {
            int i = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).a;
            if (i != 18) {
                if (i != 19 || (linkerUpdateLinkTypeReplyContent = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).t) == null || (str = linkerUpdateLinkTypeReplyContent.prompts) == null) {
                    return;
                }
                au.a(str);
                return;
            }
            Dialog dialog = this.d;
            if (dialog == null || !dialog.isShowing()) {
                RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
                if (this.e != null) {
                    w.d dVar = new w.d();
                    dVar.a = ((ch) ZeusTransformUtils.preCheckCast(bVar2, ch.class, "com.byted.broadcast.lite")).s;
                    LinkerUpdateLinkTypeApplyContent linkerUpdateLinkTypeApplyContent = (LinkerUpdateLinkTypeApplyContent) ZeusTransformUtils.preCheckCast(dVar.a, LinkerUpdateLinkTypeApplyContent.class, "com.byted.broadcast.lite");
                    if (linkerUpdateLinkTypeApplyContent != null && linkerUpdateLinkTypeApplyContent.linkType == 1) {
                        this.g = false;
                        boolean z = this.f;
                        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
                        l.b(h, "LinkInRoomDataHolder.inst()");
                        if (com.bytedance.android.livesdk.config.link.b.a(z, h.j()) || !(roomContext == null || (r3 = roomContext.r()) == null || (iVideoTalkRoomSubScene3 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r3.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) == null || (a4 = iVideoTalkRoomSubScene3.a()) == null || a4.getA() != 12)) {
                            glide.a d2 = new glide.a(this.i).d(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_anchor_invite_camera, "string", "ttlive_interact_anchor_invite_camera")));
                            String a5 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_refuse, "string", "ttlive_live_interact_refuse"));
                            l.b(a5, "ResUtil.getString(R.stri…ive_live_interact_refuse)");
                            glide.a a6 = d2.a(a5, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new a(dVar, this, bVar2, roomContext), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
                            String a7 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_open_camera, "string", "ttlive_interact_open_camera"));
                            l.b(a7, "ResUtil.getString(R.stri…ive_interact_open_camera)");
                            this.d = (Dialog) ZeusTransformUtils.preCheckCast(a6.b(a7, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new b(dVar, this, bVar2, roomContext), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f(), Dialog.class, "com.byted.broadcast.lite");
                            HashMap hashMap = new HashMap();
                            if (roomContext != null && (r2 = roomContext.r()) != null && (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a3 = iVideoTalkRoomSubScene2.a()) != null) {
                                TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a3.getA()), (Integer) null, 4, (Object) null);
                            }
                            if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a2 = iVideoTalkRoomSubScene.a()) != null && (b2 = a2.b()) != null) {
                                if ((b2.contains(1) ? b2 : null) != null) {
                                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("play_type", "video_friend");
                                }
                            }
                            com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_open_popup_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
                            return;
                        }
                        return;
                    }
                    if (l.a(((LinkerUpdateLinkTypeApplyContent) ZeusTransformUtils.preCheckCast(dVar.a, LinkerUpdateLinkTypeApplyContent.class, "com.byted.broadcast.lite")).toOpenId, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                        ISwitchCameraManager.b.a(this, false, false, false, true, null, 16, null);
                        this.g = true;
                    }
                }
            }
        }
    }

    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/camera/SwitchCameraManager$onMessage$1$1", "Landroid/content/DialogInterface$OnClickListener;", "onClick", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements DialogInterface.OnClickListener {
        final /* synthetic */ w.d a;
        final /* synthetic */ SwitchCameraManager b;
        final /* synthetic */ com.ss.ugc.live.b.a.a_.b c;
        final /* synthetic */ RoomContext d;

        a(w.d dVar, SwitchCameraManager switchCameraManager, com.ss.ugc.live.b.a.a_.b bVar, RoomContext roomContext) {
            com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
            this.a = dVar;
            this.b = switchCameraManager;
            this.c = bVar2;
            this.d = roomContext;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite");
            SwitchCameraManager switchCameraManager = this.b;
            String str = ((LinkerUpdateLinkTypeApplyContent) ZeusTransformUtils.preCheckCast(this.a.a, LinkerUpdateLinkTypeApplyContent.class, "com.byted.broadcast.lite")).fromOpenId;
            l.b(str, "applyContent.fromOpenId");
            switchCameraManager.a(str, dq.Reject.ordinal());
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            this.b.b("reject");
        }
    }

    /* compiled from: SwitchCameraManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/liveinteract/plantform/camera/SwitchCameraManager$onMessage$1$2", "Landroid/content/DialogInterface$OnClickListener;", "onClick", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.plantform.b.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnClickListener {
        final /* synthetic */ w.d a;
        final /* synthetic */ SwitchCameraManager b;
        final /* synthetic */ com.ss.ugc.live.b.a.a_.b c;
        final /* synthetic */ RoomContext d;

        b(w.d dVar, SwitchCameraManager switchCameraManager, com.ss.ugc.live.b.a.a_.b bVar, RoomContext roomContext) {
            com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
            this.a = dVar;
            this.b = switchCameraManager;
            this.c = bVar2;
            this.d = roomContext;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite");
            SwitchCameraManager switchCameraManager = this.b;
            String str = ((LinkerUpdateLinkTypeApplyContent) ZeusTransformUtils.preCheckCast(this.a.a, LinkerUpdateLinkTypeApplyContent.class, "com.byted.broadcast.lite")).fromOpenId;
            l.b(str, "applyContent.fromOpenId");
            switchCameraManager.a(str, dq.Agree.ordinal());
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
            this.b.b("accept");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a2;
        List<Integer> b2;
        r<IVideoTalkRoomSubScene> r2;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
        SwitchSceneWithPlayModeEvent a3;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("selection", str);
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null && (r2 = roomContext.r()) != null && (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a3 = iVideoTalkRoomSubScene2.a()) != null) {
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a3.getA()), (Integer) null, 4, (Object) null);
        }
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a2 = iVideoTalkRoomSubScene.a()) != null && (b2 = a2.b()) != null) {
            if ((b2.contains(1) ? b2 : null) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("play_type", "video_friend");
            }
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_open_popup_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager
    public boolean a() {
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gf;
        l.b(cVar, "LivePluginProperties.LINK_MIC_SUPPORT_CAMERA");
        return ((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !this.g;
    }

    public final void d() {
        this.b.dispose();
        com.ss.ugc.live.b.a.c_.d dVar = this.c;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
    }
}
