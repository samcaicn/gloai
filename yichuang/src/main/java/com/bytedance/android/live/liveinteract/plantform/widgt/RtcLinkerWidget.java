package com.bytedance.android.live.liveinteract.plantform.widgt;

import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.plantform.base.IRtcLinkerService;
import com.bytedance.android.live.liveinteract.plantform.core.AnchorRtcManager;
import com.bytedance.android.live.liveinteract.plantform.core.IRtcInvocation;
import com.bytedance.android.live.liveinteract.videotalk.RtcLinkerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContext;
import com.bytedance.live.datacontext.h;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Metadata;
import kotlin.c.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;
import kotlin.n;

/* compiled from: RtcLinkerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/widgt/RtcLinkerWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/RoomWidget;", "Lcom/bytedance/android/live/liveinteract/plantform/core/IRtcInvocation;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IRtcLinkerService;", "()V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "isAnchor", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "rtcManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/AnchorRtcManager;", "beforeEndEngine", "", "beforeStartEngine", "getRtcManager", "onCreate", "onDestroy", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RtcLinkerWidget extends RoomWidget implements IRtcLinkerService, IRtcInvocation {
    private AnchorRtcManager b;
    private Room c;
    private boolean d;
    private CompositeDisposable e = new CompositeDisposable();

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcInvocation
    public void beforeEndEngine() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.core.IRtcInvocation
    public void beforeStartEngine() {
    }

    public void onCreate() {
        w<Room> a2;
        super.onCreate();
        RoomContext roomContext = getDataContext();
        this.c = (roomContext == null || (a2 = roomContext.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        Object b = this.dataCenter.b("data_is_anchor", false);
        l.b(b, "dataCenter.get(WidgetCon…nt.DATA_IS_ANCHOR, false)");
        this.d = ((Boolean) ZeusTransformUtils.preCheckCast(b, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Room room = this.c;
        if (room != null) {
            c h = c.h();
            l.b(h, "LinkCrossRoomDataHolder.inst()");
            this.b = new AnchorRtcManager(room, (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(h, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite"), (IRtcInvocation) ZeusTransformUtils.preCheckCast(this, IRtcInvocation.class, "com.byted.broadcast.lite"), this.d);
        }
        n a3 = j.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));
        ((RtcLinkerContext) ZeusTransformUtils.preCheckCast(a3.a(), RtcLinkerContext.class, "com.byted.broadcast.lite")).getService().b(this);
        h.a((g) ZeusTransformUtils.preCheckCast(a3.a(), g.class, "com.byted.broadcast.lite"), "rtc_linker_service");
        this.e.add((Disposable) ZeusTransformUtils.preCheckCast(a3.b(), Disposable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: RtcLinkerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/liveinteract/videotalk/RtcLinkerContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class a extends kotlin.jvm.internal.j implements Function0<RtcLinkerContext> {
        public static final a a = new a();

        a() {
            super(0);
        }

        public final String getName() {
            return "<init>";
        }

        public final d getOwner() {
            return x.b(RtcLinkerContext.class);
        }

        public final String getSignature() {
            return "<init>()V";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RtcLinkerContext invoke() {
            return new RtcLinkerContext();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.e.dispose();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.base.IRtcLinkerService
    /* renamed from: a, reason: from getter */
    public AnchorRtcManager getB() {
        return this.b;
    }
}
