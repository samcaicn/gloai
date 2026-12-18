package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.api.AppointmentApi;
import com.bytedance.android.livesdk.chatroom.event.u;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.model.AppointmentStatusData;
import com.bytedance.android.livesdk.chatroom.presenter.l;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: StickerWrapperWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 f2\u00020\u00012\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003:\u0002efB\u0005¢\u0006\u0002\u0010\u0005J\u0018\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0010H\u0016J\"\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020\u00102\u0006\u0010@\u001a\u00020\u0010H\u0004J\u0018\u0010A\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010@\u001a\u00020\u0010H\u0016J\u0012\u0010B\u001a\u00020<2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010C\u001a\u00020DH\u0016J\b\u0010E\u001a\u00020$H\u0016J\b\u0010F\u001a\u00020 H\u0016J\u0010\u0010G\u001a\u00020D2\u0006\u0010H\u001a\u00020DH\u0016J\u0010\u0010I\u001a\u00020<2\u0006\u0010J\u001a\u00020\u0004H\u0016J\u0016\u0010K\u001a\u00020<2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020>0MH\u0016J\b\u0010N\u001a\u00020<H\u0002J\u0012\u0010O\u001a\u00020<2\b\u0010J\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010P\u001a\u00020<H\u0017J\b\u0010Q\u001a\u00020<H\u0016J\b\u0010R\u001a\u00020<H\u0016J\u0010\u0010S\u001a\u00020<2\u0006\u0010T\u001a\u00020UH\u0002J\u0012\u0010V\u001a\u00020<2\b\u0010T\u001a\u0004\u0018\u00010WH\u0002J,\u0010X\u001a\u00020<\"\u0004\b\u0000\u0010Y2\f\u0010Z\u001a\b\u0012\u0004\u0012\u0002HY0[2\u000e\u0010\\u001a\n\u0012\u0006\b\u0000\u0012\u0002HY0]H\u0004J\u001a\u0010^\u001a\u00020<2\u0006\u0010_\u001a\u00020>2\b\b\u0002\u0010@\u001a\u00020\u0010H\u0016J\u0010\u0010`\u001a\u00020<2\u0006\u0010_\u001a\u00020>H\u0016J \u0010a\u001a\u00020<2\u0006\u0010b\u001a\u00020 2\u0006\u0010c\u001a\u00020D2\u0006\u0010d\u001a\u00020DH\u0002R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020$X\u0094.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u00105\u001a\u00020 X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0010\u0010:\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Lcom/bytedance/android/livesdk/chatroom/presenter/StickerPresenter$IView;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "callback", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget$Callback;", "getCallback", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget$Callback;", "setCallback", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget$Callback;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "imageDisposable", "isScreenPortrait", "", "()Z", "setScreenPortrait", "(Z)V", "mAnchorId", "", "getMAnchorId", "()Ljava/lang/String;", "setMAnchorId", "(Ljava/lang/String;)V", "mDecorationViews", "", "Lcom/bytedance/android/livesdk/chatroom/widget/DecorationView;", "getMDecorationViews", "()Ljava/util/List;", "mDefaultValidArea", "", "mHasInitValidArea", "mIsAnchor", "mPresenter", "Lcom/bytedance/android/livesdk/chatroom/presenter/StickerPresenter;", "getMPresenter", "()Lcom/bytedance/android/livesdk/chatroom/presenter/StickerPresenter;", "setMPresenter", "(Lcom/bytedance/android/livesdk/chatroom/presenter/StickerPresenter;)V", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mScheduledInfo", "Lcom/bytedance/android/live/broadcast/api/model/ScheduledSettingInfo;", "getMScheduledInfo", "()Lcom/bytedance/android/live/broadcast/api/model/ScheduledSettingInfo;", "setMScheduledInfo", "(Lcom/bytedance/android/live/broadcast/api/model/ScheduledSettingInfo;)V", "mValidArea", "getMValidArea", "()[I", "setMValidArea", "([I)V", "textDisposable", "addDecoration", "", "roomDecoration", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "refreshReserve", "record", "addDecorationInternal", "disposeDecoration", "getLayoutId", "", "getPresenter", "getScreenSize", "getStickerInitAreaBottom", "defaultBottom", "handleChangedKvData", "kvData", "initDecoration", "decorationList", "", "initValidArea", "onChanged", "onCreate", "onDecorationUpdate", "onDestroy", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "onPkStateChanged", "Lcom/bytedance/android/livesdk/chatroom/event/LinkCrossRoomEvent;", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "consumer", "Lio/reactivex/functions/Consumer;", "removeExistDecoration", "decoration", "reportLogger", "setValidArea", "validArea", "bottom", "right", "Callback", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class StickerWrapperWidget extends LiveWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, l.a {
    public static final b c = new b(null);
    private a a;
    protected com.bytedance.android.livesdk.chatroom.presenter.l b;
    private boolean g;
    private Disposable k;
    private q l;
    private int[] d = new int[4];
    private final int[] e = new int[4];
    private final List<DecorationView> f = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private boolean h = true;
    private String i = "";
    private Room j = new Room();

    /* compiled from: StickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget$Callback;", "", "hideTitleLayout", "", "isHide", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void g(boolean z);
    }

    @JvmStatic
    public static final StickerWrapperWidget d(boolean z) {
        return c.a(z);
    }

    public int a(int i) {
        return i;
    }

    public void a(RoomDecoration roomDecoration, boolean z) {
        kotlin.jvm.internal.l.d(roomDecoration, "roomDecoration");
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        kotlin.jvm.internal.l.d(dVar, "kvData");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    public void b(RoomDecoration roomDecoration) {
        kotlin.jvm.internal.l.d(roomDecoration, "decoration");
    }

    public void e() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    /* compiled from: StickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/AppointmentStatusData;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<AppointmentStatusData>> {
        final /* synthetic */ RoomDecoration b;
        final /* synthetic */ boolean c;

        c(RoomDecoration roomDecoration, boolean z) {
            this.b = roomDecoration;
            this.c = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<AppointmentStatusData> dVar) {
            kotlin.jvm.internal.l.d(dVar, "response");
            this.b.getReservation().isReserved = ((AppointmentStatusData) ZeusTransformUtils.preCheckCast(dVar.data, AppointmentStatusData.class, "com.byted.broadcast.lite")).getHasSubscribe();
            StickerWrapperWidget.this.a(this.b, this.c);
        }
    }

    /* compiled from: StickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        final /* synthetic */ RoomDecoration b;
        final /* synthetic */ boolean c;

        d(RoomDecoration roomDecoration, boolean z) {
            this.b = roomDecoration;
            this.c = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            StickerWrapperWidget.this.a(this.b, this.c);
        }
    }

    /* compiled from: StickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<y> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite"));
        }

        public final void a(y yVar) {
            StickerWrapperWidget stickerWrapperWidget = StickerWrapperWidget.this;
            kotlin.jvm.internal.l.b(yVar, "it");
            stickerWrapperWidget.a(yVar);
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        b((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public final void a(a aVar) {
        this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    /* renamed from: k */
    public final a getA() {
        return this.a;
    }

    /* renamed from: l */
    public final int[] getD() {
        return this.d;
    }

    public final List<DecorationView> m() {
        return this.f;
    }

    public final void c(boolean z) {
        this.h = z;
    }

    public void a(com.bytedance.android.livesdk.chatroom.presenter.l lVar) {
        kotlin.jvm.internal.l.d(lVar, "<set-?>");
        this.b = lVar;
    }

    public com.bytedance.android.livesdk.chatroom.presenter.l n() {
        com.bytedance.android.livesdk.chatroom.presenter.l lVar = this.b;
        if (lVar == null) {
            kotlin.jvm.internal.l.c("mPresenter");
        }
        return lVar;
    }

    public final void c(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.i = str;
    }

    /* renamed from: o */
    public final String getI() {
        return this.i;
    }

    public final void a(Room room) {
        kotlin.jvm.internal.l.d(room, "<set-?>");
        this.j = room;
    }

    /* renamed from: p */
    public final Room getJ() {
        return this.j;
    }

    public final void a(q qVar) {
        this.l = qVar;
    }

    /* renamed from: q */
    public final q getL() {
        return this.l;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_decoration_wrapper, "layout", "ttlive_widget_decoration_wrapper");
    }

    public void onCreate() {
        String str;
        super.onCreate();
        Object b2 = this.dataCenter.b("data_room", (Object) null);
        if (b2 == null) {
            kotlin.jvm.internal.l.a();
        }
        this.j = (Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite");
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        this.h = com.bytedance.android.live.core.utils.l.a(aVar, false, 1, (Object) null);
        User owner = this.j.getOwner();
        if (owner == null || (str = owner.getId()) == null) {
            str = "";
        }
        this.i = str;
        this.l = (q) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_live_scheduled_info", (Object) null), q.class, "com.byted.broadcast.lite");
        a(y.class, (Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
        this.dataCenter.b("cmd_pk_state_change", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).b("data_keyboard_status_douyin", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public void onDestroy() {
        super.onDestroy();
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        n().detachView();
        a(this.k);
    }

    public void b(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite")) || dVar.b() == null) {
            return;
        }
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode == -1540323875) {
            if (a2.equals("cmd_pk_state_change")) {
                a((u) ZeusTransformUtils.preCheckCast(dVar.b(), u.class, "com.byted.broadcast.lite"));
                return;
            }
        } else if (hashCode == 294674590 && a2.equals("data_keyboard_status_douyin")) {
            Object b2 = dVar.b();
            if (b2 == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(b2, "kvData.getData<Boolean>()!!");
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
            return;
        }
        a(dVar);
    }

    /* compiled from: StickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements Runnable {
        final /* synthetic */ StickerWrapperWidget a;
        final /* synthetic */ List b;

        e(StickerWrapperWidget stickerWrapperWidget, List list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = stickerWrapperWidget;
            this.b = list2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                RoomDecoration roomDecoration = (RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite");
                this.a.c(roomDecoration, true);
                this.a.b(roomDecoration);
            }
            this.a.e();
        }
    }

    public void b(List<? extends RoomDecoration> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "decorationList");
        this.contentView.post((Runnable) ZeusTransformUtils.preCheckCast(new e(this, list2), Runnable.class, "com.byted.broadcast.lite"));
    }

    public void c(RoomDecoration roomDecoration, boolean z) {
        kotlin.jvm.internal.l.d(roomDecoration, "roomDecoration");
        a(roomDecoration, z, true);
    }

    public final void a(RoomDecoration roomDecoration, boolean z, boolean z2) {
        if (!isViewValid() || roomDecoration == null) {
            return;
        }
        a(this, roomDecoration, false, 2, null);
        a();
        boolean d2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
        if (roomDecoration.isReserveDecoration() && z && d2) {
            Disposable disposable = this.k;
            if (disposable != null) {
                Disposable disposable2 = disposable.isDisposed() ^ true ? disposable : null;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            }
            this.k = ((AppointmentApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(AppointmentApi.class), AppointmentApi.class, "com.byted.broadcast.lite")).getAppointmentStatus(roomDecoration.getReservation().appointmentId).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(getAutoUnbindTransformer(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(roomDecoration, z2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(roomDecoration, z2), Consumer.class, "com.byted.broadcast.lite"));
            return;
        }
        a(roomDecoration, z2);
    }

    public static /* synthetic */ void a(StickerWrapperWidget stickerWrapperWidget, RoomDecoration roomDecoration, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeExistDecoration");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        stickerWrapperWidget.b(roomDecoration, z);
    }

    public void b(RoomDecoration roomDecoration, boolean z) {
        kotlin.jvm.internal.l.d(roomDecoration, "decoration");
        if (isViewValid()) {
            Iterator<DecorationView> it = this.f.iterator();
            while (it.hasNext()) {
                DecorationView decorationView = (DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite");
                if (decorationView.getType() == roomDecoration.getType()) {
                    View view = this.contentView;
                    if (view == null) {
                        throw new kotlin.u("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                    ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).removeView((View) ZeusTransformUtils.preCheckCast(decorationView, View.class, "com.byted.broadcast.lite"));
                    it.remove();
                }
            }
            if (1 == roomDecoration.getType() && z) {
                n().f();
            }
        }
    }

    private final void a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        if (disposable2 == null || disposable2.isDisposed()) {
            return;
        }
        disposable2.dispose();
    }

    private final void a(u uVar) {
        if (uVar == null) {
            kotlin.jvm.internal.l.a();
        }
        if (uVar.a == 0) {
            com.bytedance.android.live.liveinteract.api.f linkCrossRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).linkCrossRoomWidget();
            if (linkCrossRoomWidget != null) {
                this.d[1] = linkCrossRoomWidget.c() + linkCrossRoomWidget.b();
            }
        } else if (uVar.a != 1) {
            return;
        } else {
            this.d = this.e;
        }
        Iterator<DecorationView> it = this.f.iterator();
        while (it.hasNext()) {
            ((DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite")).a(this.d);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.l.a
    public int[] d() {
        return new int[]{UIUtils.getScreenWidth(this.context), UIUtils.getScreenHeight(this.context)};
    }

    private final void a() {
        if (!isViewValid() || this.context == null || this.g) {
            return;
        }
        int[] iArr = new int[2];
        this.contentView.getLocationInWindow(iArr);
        int i = iArr[1];
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        int height = (i + view.getHeight()) - an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_decoration_valid_bottom, "dimen", "ttlive_decoration_valid_bottom"));
        int screenWidth = UIUtils.getScreenWidth(this.context);
        a(this.e, height, screenWidth);
        a(this.d, a(height), screenWidth);
        this.g = true;
    }

    private final void a(int[] iArr, int i, int i2) {
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = 0;
        iArr[3] = i2;
    }

    public final <T> void a(Class<T> cls, Consumer<? super T> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(cls, "clazz");
        kotlin.jvm.internal.l.d(consumer2, "consumer");
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a(consumer2);
    }

    public final void a(y yVar) {
        int b2 = yVar.b();
        if (b2 == 30) {
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setVisibility(8);
        } else {
            if (b2 != 31) {
                return;
            }
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            view2.setVisibility(0);
        }
    }

    /* compiled from: StickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget$Companion;", "", "()V", "VALID_BOTTOM", "", "VALID_LEFT", "VALID_RIGHT", "VALID_TOP", "create", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget;", "isAnchor", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final StickerWrapperWidget a(boolean z) {
            return (StickerWrapperWidget) ZeusTransformUtils.preCheckCast(z ? new AnchorStickerWrapperWidget() : new AudienceStickerWrapperWidget(), StickerWrapperWidget.class, "com.byted.broadcast.lite");
        }
    }
}
