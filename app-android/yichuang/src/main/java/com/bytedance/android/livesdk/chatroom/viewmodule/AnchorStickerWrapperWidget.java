package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.event.aq;
import com.bytedance.android.livesdk.chatroom.event.aw;
import com.bytedance.android.livesdk.chatroom.model.RoomDecorationList;
import com.bytedance.android.livesdk.chatroom.presenter.b;
import com.bytedance.android.livesdk.chatroom.ui.ap;
import com.bytedance.android.livesdk.chatroom.ui.decoration.StickerPickerDialogFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.widget.DecorationView;
import com.bytedance.android.livesdk.config.ak;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.JvmStatic;
import kotlin.u;
import org.json.JSONArray;

/* compiled from: AnchorStickerWrapperWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u00032\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004:\u0003QRSB\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000fH\u0016J\u001a\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010\"\u001a\u00020\u000fH\u0002J\b\u0010#\u001a\u00020\u001dH\u0016J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u000bH\u0002J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\b\u0010'\u001a\u00020\u001dH\u0002J\u0012\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020-H\u0002J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\b\u0010/\u001a\u00020\u0015H\u0016J\b\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u0005H\u0016J\b\u00104\u001a\u00020\u001dH\u0016J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\u000fH\u0016J\u0016\u00107\u001a\u00020\u001d2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016J\u0012\u00109\u001a\u00020\u001d2\b\u00108\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010:\u001a\u00020\u001dH\u0017J\b\u0010;\u001a\u00020\u001dH\u0016J\u0010\u0010<\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020\u000fH\u0002J\b\u0010>\u001a\u00020\u001dH\u0016J\u0010\u0010?\u001a\u00020\u001d2\b\u0010@\u001a\u0004\u0018\u00010AJ\u0010\u0010B\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002J\u0018\u0010C\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000fH\u0016J\u0012\u0010D\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010E\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u000bH\u0016J\b\u0010F\u001a\u00020\u001dH\u0002J\b\u0010G\u001a\u00020\u001dH\u0016J\b\u0010H\u001a\u00020\u001dH\u0002J\u0018\u0010I\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016J\u0010\u0010K\u001a\u00020\u001d2\u0006\u0010L\u001a\u00020\rH\u0016J\u0012\u0010M\u001a\u00020\u001d2\b\u0010@\u001a\u0004\u0018\u00010NH\u0002J\b\u0010O\u001a\u00020\u001dH\u0002J\u0010\u0010P\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020\rH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00060\u001bR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/AnchorStickerWrapperWidget;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/StickerWrapperWidget;", "Lcom/bytedance/android/livesdk/chatroom/presenter/AnchorStickerPresenter$IView;", "Lcom/bytedance/android/livesdk/chatroom/widget/DecorationView$Callback;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "imageDisposable", "Lio/reactivex/disposables/Disposable;", "mAllRoomDecorationList", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/RoomDecoration;", "mDefaultText", "", "mImagePropUse", "", "mInputDialogFragment", "Lcom/bytedance/android/livesdk/chatroom/ui/SimpleInputDialogFragment;", "mInputListener", "Lcom/bytedance/android/livesdk/chatroom/ui/SimpleInputDialogFragment$InputListener;", "mMaxTextLength", "", "mRoomDecorationList", "Lcom/bytedance/android/livesdk/chatroom/model/RoomDecorationList;", "mTextPropUse", "textDisposable", "toolbarDecorationBehavior", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/AnchorStickerWrapperWidget$ToolbarDecorationBehavior;", "addDecorationInternal", "", "roomDecoration", "record", "auditCustomInputContentWithCheck", "input", "isTimeContent", "clearStickerTextInput", "delayReportDecorationUsed", "decoration", "deleteDecoration", "dismissInputDialog", "disposeDecoration", "disposable", "findActivity", "Landroidx/fragment/app/FragmentActivity;", "context", "Landroid/content/Context;", "getCurrentShowingDecorations", "getLayoutId", "getPresenter", "Lcom/bytedance/android/livesdk/chatroom/presenter/AnchorStickerPresenter;", "handleChangedKvData", "kvData", "hideKeyboard", "hideTitleLayout", "isHide", "initDecoration", "decorationList", "loadDecorationList", "onCreate", "onDecorationUpdate", "onDecorationVisibleChanged", "visible", "onDestroy", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/SelectDecorationEvent;", "openForenoticeDialog", "removeExistDecoration", "reportEffectiveUseLogger", "reportLogger", "reportPropUseLogger", "resetTextStickerContent", "sendToServer", "showKeyboard", "text", "showToast", "toast", "updateAnchorStickerValidArea", "Lcom/bytedance/android/livesdk/chatroom/event/StickerValidAreaEvent;", "updateRemoteDecoration", "updateTextStickerContent", "Callback", "Companion", "ToolbarDecorationBehavior", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AnchorStickerWrapperWidget extends StickerWrapperWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, b.a, DecorationView.a {
    public static final a a = new a(null);
    private static final String o = AnchorStickerWrapperWidget.class.getSimpleName();
    private static long p;
    private static long q;
    private static boolean r;
    private boolean d;
    private boolean e;
    private int g;
    private RoomDecorationList h;
    private Disposable i;
    private Disposable j;
    private ap m;
    private String f = "";
    private List<? extends RoomDecoration> k = s.a();
    private final b l = new b();
    private final ap.a n = (ap.a) ZeusTransformUtils.preCheckCast(new e(), ap.a.class, "com.byted.broadcast.lite");

    @JvmStatic
    public static final long i() {
        return a.a();
    }

    @JvmStatic
    public static final long j() {
        return a.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorStickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Long> {
        final /* synthetic */ RoomDecoration b;

        c(RoomDecoration roomDecoration) {
            this.b = roomDecoration;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            AnchorStickerWrapperWidget.this.d(this.b);
        }
    }

    /* compiled from: AnchorStickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/SelectDecorationEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<aq> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((aq) ZeusTransformUtils.preCheckCast(obj, aq.class, "com.byted.broadcast.lite"));
        }

        public final void a(aq aqVar) {
            AnchorStickerWrapperWidget.this.a(aqVar);
        }
    }

    /* compiled from: AnchorStickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/AnchorStickerWrapperWidget$mInputListener$1", "Lcom/bytedance/android/livesdk/chatroom/ui/SimpleInputDialogFragment$InputListener;", "onConfirm", "", "input", "", "onDismiss", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements ap.a {
        e() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.ap.a
        public void a(String str) {
            kotlin.jvm.internal.l.d(str, "input");
            AnchorStickerWrapperWidget.this.a(str, false);
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.ap.a
        public void b(String str) {
            kotlin.jvm.internal.l.d(str, "input");
            AnchorStickerWrapperWidget.this.m = (ap) ZeusTransformUtils.preCheckCast((Object) null, ap.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_decoration_wrapper, "layout", "ttlive_widget_decoration_wrapper");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public void onCreate() {
        super.onCreate();
        Object b2 = this.dataCenter.b("data_room", (Object) null);
        if (b2 == null) {
            kotlin.jvm.internal.l.a();
        }
        a((Room) ZeusTransformUtils.preCheckCast(b2, Room.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        kotlin.jvm.internal.l.b(aVar, "dataCenter");
        c(com.bytedance.android.live.core.utils.l.a(aVar, false, 1, (Object) null));
        if (getJ().getOwner() != null) {
            User owner = getJ().getOwner();
            kotlin.jvm.internal.l.b(owner, "mRoom.owner");
            String id = owner.getId();
            kotlin.jvm.internal.l.b(id, "mRoom.owner.id");
            c(id);
        }
        a((q) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_live_scheduled_info", (Object) null), q.class, "com.byted.broadcast.lite"));
        long id2 = getJ().getId();
        User owner2 = getJ().getOwner();
        kotlin.jvm.internal.l.b(owner2, "mRoom.owner");
        a((com.bytedance.android.livesdk.chatroom.presenter.l) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.presenter.b(id2, owner2.getId()), com.bytedance.android.livesdk.chatroom.presenter.l.class, "com.byted.broadcast.lite"));
        n().a(getL());
        n().a((com.bytedance.android.livesdk.chatroom.presenter.l) ZeusTransformUtils.preCheckCast(this, j.class, "com.byted.broadcast.lite"));
        al.b().a(ToolbarButton.DECORATION.extended(), (n.b) ZeusTransformUtils.preCheckCast(this.l, n.b.class, "com.byted.broadcast.lite"));
        a(aq.class, (Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("cmd_update_sticker_position", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"), true).a("cmd_update_sticker_visible", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public void onDestroy() {
        v();
        q = 0L;
        p = 0L;
        a(this.i);
        a(this.j);
        super.onDestroy();
        t();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        kotlin.jvm.internal.l.d(dVar, "kvData");
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode != -929264481) {
            if (hashCode == 421233308 && a2.equals("cmd_update_sticker_position")) {
                a((aw) ZeusTransformUtils.preCheckCast(dVar.b(), aw.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        if (a2.equals("cmd_update_sticker_visible")) {
            Object b2 = dVar.b();
            if (b2 == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(b2, "kvData.getData<Boolean>()!!");
            e(((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        }
    }

    /* compiled from: AnchorStickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements Runnable {
        final /* synthetic */ AnchorStickerWrapperWidget a;
        final /* synthetic */ List b;

        d(AnchorStickerWrapperWidget anchorStickerWrapperWidget, List list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.a = anchorStickerWrapperWidget;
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

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget, com.bytedance.android.livesdk.chatroom.presenter.l.a
    public void b(List<? extends RoomDecoration> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(list2, "decorationList");
        this.contentView.post((Runnable) ZeusTransformUtils.preCheckCast(new d(this, list2), Runnable.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.b.a
    public void a(RoomDecorationList roomDecorationList) {
        this.h = roomDecorationList;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.DecorationView.a
    public void a(RoomDecoration roomDecoration) {
        kotlin.jvm.internal.l.d(roomDecoration, "roomDecoration");
        if (isViewValid()) {
            a(roomDecoration.isTextSticker() ? this.i : this.j);
            StickerWrapperWidget.a(this, roomDecoration, false, 2, null);
            if (roomDecoration.isTextSticker()) {
                f().h();
                RoomDecoration a2 = f().a(m());
                if (a2 != null) {
                    a2.selectedComposeOption = (RoomDecoration.TextComposeOption) ZeusTransformUtils.preCheckCast((Object) null, RoomDecoration.TextComposeOption.class, "com.byted.broadcast.lite");
                }
            }
        }
    }

    public final void a(aq aqVar) {
        RoomDecoration a2;
        if (!isViewValid() || aqVar == null || (a2 = aqVar.a()) == null) {
            return;
        }
        RoomDecoration.TextComposeOption textComposeOption = a2.selectedComposeOption;
        if (textComposeOption != null && (textComposeOption.isCustomEdit() || textComposeOption.isTimeText())) {
            this.g = com.bytedance.android.livesdk.chatroom.presenter.b.c(a2);
            a(textComposeOption.customText, textComposeOption.isTimeText());
        } else if (r && CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(a2.textComposeOptions, Collection.class, "com.byted.broadcast.lite"))) {
            f().j();
        }
        c(a2, false);
        b(a2);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.b.a
    public void b(String str) {
        kotlin.jvm.internal.l.d(str, "text");
        if (isViewValid()) {
            Iterator<DecorationView> it = m().iterator();
            while (it.hasNext()) {
                DecorationView decorationView = (DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite");
                if (decorationView.getType() == 1) {
                    decorationView.setText(str);
                }
            }
            e();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.b.a
    public void b() {
        if (isViewValid()) {
            Iterator<DecorationView> it = m().iterator();
            while (it.hasNext()) {
                DecorationView decorationView = (DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite");
                if (decorationView.getType() == 1) {
                    decorationView.a();
                }
            }
            e();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.b.a
    public void c() {
        ap apVar = this.m;
        if (apVar != null) {
            if (apVar == null) {
                kotlin.jvm.internal.l.a();
            }
            apVar.c();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.DecorationView.a
    public void a(String str, RoomDecoration roomDecoration) {
        kotlin.jvm.internal.l.d(str, "text");
        kotlin.jvm.internal.l.d(roomDecoration, "roomDecoration");
        if (isViewValid()) {
            if (e(roomDecoration)) {
                this.g = com.bytedance.android.livesdk.chatroom.presenter.b.c(roomDecoration);
                return;
            }
            if (!f().d()) {
                com.bytedance.android.live.uikit.c.a.a(this.context, f().e());
                return;
            }
            this.g = com.bytedance.android.livesdk.chatroom.presenter.b.c(roomDecoration);
            this.dataCenter.a("data_pre_show_keyboard", true);
            ap apVar = this.m;
            if (apVar != null) {
                if (apVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                apVar.a(str);
                return;
            }
            Context context = this.context;
            kotlin.jvm.internal.l.b(context, "context");
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(context), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                ap a2 = ap.a(str, this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_text_hint, "string", "ttlive_decoration_text_hint"), Integer.valueOf(this.g)), this.g, false, true);
                this.m = a2;
                if (a2 != null) {
                    a2.a(this.n);
                }
                try {
                    ap apVar2 = this.m;
                    if (apVar2 != null) {
                        apVar2.show(fragmentActivity.getSupportFragmentManager(), o);
                    }
                } catch (IllegalStateException unused) {
                    this.m = (ap) ZeusTransformUtils.preCheckCast((Object) null, ap.class, "com.byted.broadcast.lite");
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.DecorationView.a
    public void a(boolean z) {
        if (getA() != null) {
            StickerWrapperWidget.a k = getA();
            if (k == null) {
                kotlin.jvm.internal.l.a();
            }
            k.g(z);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.b.a
    public void a() {
        if (isViewValid()) {
            v();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.b.a
    public void a(String str) {
        kotlin.jvm.internal.l.d(str, "toast");
        if (isViewValid()) {
            com.bytedance.android.live.uikit.c.a.a(this.context, str);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public void a(RoomDecoration roomDecoration, boolean z) {
        kotlin.jvm.internal.l.d(roomDecoration, "roomDecoration");
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            DecorationView decorationView = new DecorationView(viewGroup, roomDecoration, true, false, getD(), (DecorationView.a) ZeusTransformUtils.preCheckCast(this, DecorationView.a.class, "com.byted.broadcast.lite"));
            if (roomDecoration.getType() == 1) {
                if (z) {
                    n().a(roomDecoration);
                }
                decorationView.setText(f().b(roomDecoration));
                String content = roomDecoration.getContent();
                kotlin.jvm.internal.l.b(content, "roomDecoration.content");
                this.f = content;
            }
            m().add(decorationView);
            View view = this.contentView;
            if (view == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(decorationView, View.class, "com.byted.broadcast.lite"));
            if (1 == roomDecoration.getType()) {
                p = roomDecoration.getId();
                return;
            } else {
                if (2 == roomDecoration.getType()) {
                    q = roomDecoration.getId();
                    return;
                }
                return;
            }
        }
        throw new u("null cannot be cast to non-null type android.view.ViewGroup");
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public void b(RoomDecoration roomDecoration, boolean z) {
        kotlin.jvm.internal.l.d(roomDecoration, "decoration");
        super.b(roomDecoration, z);
        if (1 == roomDecoration.getType()) {
            p = 0L;
        } else if (2 == roomDecoration.getType()) {
            q = 0L;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget
    public void b(RoomDecoration roomDecoration) {
        kotlin.jvm.internal.l.d(roomDecoration, "decoration");
        boolean z = roomDecoration.getType() == 1;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(getJ().getId()));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("prop_id", String.valueOf(roomDecoration.getId()));
        if (z) {
            String b2 = f().b(roomDecoration);
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(b2, "decorationText");
            map.put("words", b2);
            if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.live.core.b_.a.d(o, "sticker show text sticker usage, empty content, aborting");
                return;
            }
        }
        com.bytedance.android.livesdk.log.h.a().a(z ? "live_character_prop_show" : "live_picture_prop_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new com.bytedance.android.livesdk.log.model.s().a("live_take_detail").f("other").b("live_take"), new v()});
        c(roomDecoration);
    }

    private final void c(RoomDecoration roomDecoration) {
        boolean z = roomDecoration.getType() == 1;
        a(z ? this.i : this.j);
        Disposable subscribe = Observable.timer(30, TimeUnit.SECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(roomDecoration), Consumer.class, "com.byted.broadcast.lite"));
        if (z) {
            this.i = subscribe;
        } else {
            this.j = subscribe;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(RoomDecoration roomDecoration) {
        if (roomDecoration != null) {
            boolean z = roomDecoration.getType() == 1;
            long id = getJ().getId();
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(id));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("prop_id", String.valueOf(roomDecoration.getId()));
            if (z) {
                String b2 = f().b(roomDecoration);
                kotlin.jvm.internal.l.b(b2, "text");
                if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, "com.byted.broadcast.lite"))) {
                    com.bytedance.android.live.core.b_.a.d(o, "reportEffectiveUseLogger text sticker empty content, aborting");
                    return;
                }
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("words", b2);
            }
            if (getJ().getOwner() != null) {
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                User owner = getJ().getOwner();
                kotlin.jvm.internal.l.b(owner, "mRoom.owner");
                String id2 = owner.getId();
                kotlin.jvm.internal.l.b(id2, "mRoom.owner.id");
                map.put("anchor_id", id2);
            }
            com.bytedance.android.livesdk.log.h.a().a(z ? "live_character_prop_effective_use" : "live_picture_prop_effective_use", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new com.bytedance.android.livesdk.log.model.s().a("live_take_detail").f("other").b("live_take"), new v()});
            if (z) {
                this.e = true;
            } else {
                this.d = true;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.StickerWrapperWidget, com.bytedance.android.livesdk.chatroom.widget.DecorationView.a
    public void e() {
        r();
    }

    private final void r() {
        List<RoomDecoration> s = s();
        u();
        String json = GsonHelper.get().toJson(s);
        com.bytedance.android.livesdk.ao.c<String> cVar = com.bytedance.android.livesdk.ao.b.aZ;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.DECORATION_ANCHOR_ID");
        cVar.setValue(getI());
        com.bytedance.android.livesdk.ao.c<String> cVar2 = com.bytedance.android.livesdk.ao.b.ba;
        kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.DECORATION_LIST");
        cVar2.setValue(json);
    }

    private final List<RoomDecoration> s() {
        if (!isViewValid()) {
            return s.a();
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(m(), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(((DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite")).getRoomDecoration());
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    private final boolean e(RoomDecoration roomDecoration) {
        boolean z;
        if (!roomDecoration.isTimeDecoration()) {
            return false;
        }
        if (getL() != null) {
            q q2 = getL();
            if (q2 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(q2.g(), CharSequence.class, "com.byted.broadcast.lite"))) {
                z = true;
                ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).openForenoticeDialog(this.context, false, z, getL(), (com.bytedance.android.live.broadcast.api.e) ZeusTransformUtils.preCheckCast(new g(roomDecoration), com.bytedance.android.live.broadcast.api.e.class, "com.byted.broadcast.lite"), 0, "room_sticker");
                return true;
            }
        }
        z = false;
        ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).openForenoticeDialog(this.context, false, z, getL(), (com.bytedance.android.live.broadcast.api.e) ZeusTransformUtils.preCheckCast(new g(roomDecoration), com.bytedance.android.live.broadcast.api.e.class, "com.byted.broadcast.lite"), 0, "room_sticker");
        return true;
    }

    /* compiled from: AnchorStickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/AnchorStickerWrapperWidget$openForenoticeDialog$1", "Lcom/bytedance/android/live/broadcast/api/InnerForenoticeCallback;", "onCancel", "", "onConfigChange", "scheduledInfo", "Lcom/bytedance/android/live/broadcast/api/model/ScheduledSettingInfo;", "onSuccess", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements com.bytedance.android.live.broadcast.api.e {
        final /* synthetic */ RoomDecoration b;

        g(RoomDecoration roomDecoration) {
            this.b = roomDecoration;
        }
    }

    private final void e(boolean z) {
        com.bytedance.android.live.core.b_.a.e(o, "onDecorationVisibleChanged visible: " + z + ", mIsAnchor: true");
        if (isViewValid()) {
            if (z) {
                Iterator<? extends RoomDecoration> it = this.k.iterator();
                while (it.hasNext()) {
                    c((RoomDecoration) ZeusTransformUtils.preCheckCast(it.next(), RoomDecoration.class, "com.byted.broadcast.lite"), false);
                }
                e();
                this.k = s.a();
                return;
            }
            if (m().isEmpty()) {
                return;
            }
            this.k = s();
            Iterator<DecorationView> it2 = m().iterator();
            while (it2.hasNext()) {
                DecorationView decorationView = (DecorationView) ZeusTransformUtils.preCheckCast(it2.next(), DecorationView.class, "com.byted.broadcast.lite");
                View view = this.contentView;
                if (view == null) {
                    throw new u("null cannot be cast to non-null type android.view.ViewGroup");
                }
                ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).removeView((View) ZeusTransformUtils.preCheckCast(decorationView, View.class, "com.byted.broadcast.lite"));
                it2.remove();
            }
            u();
        }
    }

    private final void a(aw awVar) {
        if (!isViewValid() || this.context == null) {
            return;
        }
        this.contentView.post((Runnable) ZeusTransformUtils.preCheckCast(new h(awVar), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorStickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements Runnable {
        final /* synthetic */ aw b;

        h(aw awVar) {
            this.b = awVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int[] l = AnchorStickerWrapperWidget.this.getD();
            int screenHeight = UIUtils.getScreenHeight(AnchorStickerWrapperWidget.this.context);
            aw awVar = this.b;
            if (awVar == null) {
                kotlin.jvm.internal.l.a();
            }
            l[1] = screenHeight - awVar.a;
            Iterator<DecorationView> it = AnchorStickerWrapperWidget.this.m().iterator();
            while (it.hasNext()) {
                ((DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite")).a(AnchorStickerWrapperWidget.this.getD());
            }
        }
    }

    private final void t() {
        String str = this.e ? "use" : "unused";
        String str2 = this.d ? "use" : "unused";
        long id = getJ().getId();
        HashMap hashMap = new HashMap();
        if (getJ().getOwner() != null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            User owner = getJ().getOwner();
            kotlin.jvm.internal.l.b(owner, "mRoom.owner");
            String id2 = owner.getId();
            kotlin.jvm.internal.l.b(id2, "mRoom.owner.id");
            map.put("anchor_id", id2);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(id));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("use_status", str2);
        com.bytedance.android.livesdk.log.h.a().a("live_picture_prop_use", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new com.bytedance.android.livesdk.log.model.s().a("live_take_detail").f("other").b("live_take"), new v()});
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("use_status", str);
        com.bytedance.android.livesdk.log.h.a().a("live_character_prop_use", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new com.bytedance.android.livesdk.log.model.s().a("live_take_detail").f("other").b("live_take"), new v()});
    }

    public com.bytedance.android.livesdk.chatroom.presenter.b f() {
        com.bytedance.android.livesdk.chatroom.presenter.l n = n();
        if (n != null) {
            return (com.bytedance.android.livesdk.chatroom.presenter.b) ZeusTransformUtils.preCheckCast(n, com.bytedance.android.livesdk.chatroom.presenter.b.class, "com.byted.broadcast.lite");
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.presenter.AnchorStickerPresenter");
    }

    private final void u() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(m(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            jSONArray.put(((DecorationView) ZeusTransformUtils.preCheckCast(it.next(), DecorationView.class, "com.byted.broadcast.lite")).getDecorationInfo());
        }
        f().b(jSONArray.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, boolean z) {
        if (f().g()) {
            return;
        }
        f().a(!z);
        if (z || f().c()) {
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                str = this.f;
            }
            if (!z) {
                if (str == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (str.length() > this.g) {
                    com.bytedance.android.live.uikit.c.a.a(this.context, this.context.getString(ZeusTransformUtils.mapRes(R.string.ttlive_decoration_text_hint, "string", "ttlive_decoration_text_hint"), Integer.valueOf(this.g)));
                    return;
                }
            }
            f().a(str);
            return;
        }
        Context context = this.context;
        Context context2 = this.context;
        int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_modify_decoration_text, "string", "ttlive_modify_decoration_text");
        SettingKey<Integer> settingKey = ak.L;
        kotlin.jvm.internal.l.b(settingKey, "LiveOtherSettingKeys.DECO_TEXT_MODIFY_TIME");
        com.bytedance.android.live.uikit.c.a.a(context, context2.getString(mapRes, settingKey.getValue()));
    }

    private final void v() {
        ap apVar = this.m;
        if (apVar != null) {
            if (apVar == null) {
                kotlin.jvm.internal.l.a();
            }
            apVar.b();
        }
    }

    private final void a(Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        if (disposable2 == null || disposable2.isDisposed()) {
            return;
        }
        disposable2.dispose();
    }

    private final FragmentActivity a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            return (FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite");
        }
        if (!ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
            return null;
        }
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context3, "context.baseContext");
        return (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(context3), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AnchorStickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0002¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/AnchorStickerWrapperWidget$ToolbarDecorationBehavior;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/AnchorStickerWrapperWidget;)V", "onClick", "", com.bytedance.android.livesdk.chatroom.ui.v.a, "Landroid/view/View;", "showStickerPanel", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private final class b implements n.b {
        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            n.b.CC.$default$a(this, view, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
            n.b.CC.$default$a(this, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
            n.b.CC.$default$a(this, newToolbarModel);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(View view, com.bytedance.ies.sdk.widgets.a aVar) {
            n.b.CC.$default$b(this, view, aVar);
        }

        @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
        public /* synthetic */ void b(boolean z) {
            n.b.CC.$default$b(this, z);
        }

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            kotlin.jvm.internal.l.d(v, com.bytedance.android.livesdk.chatroom.ui.v.a);
            if (com.bytedance.android.live.linkpk.c.h().b) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_cannot_decoration_while_interacting, "string", "ttlive_live_cannot_decoration_while_interacting"));
                return;
            }
            if (AnchorStickerWrapperWidget.this.dataCenter != null) {
                Integer num = (Integer) ZeusTransformUtils.preCheckCast(AnchorStickerWrapperWidget.this.dataCenter.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(num, "currentMode");
                if (com.bytedance.android.live.liveinteract.api.l.b(num.intValue(), 64)) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_cannot_decoration_while_interacting, "string", "ttlive_live_cannot_decoration_while_interacting"));
                    return;
                }
            }
            IService a = com.bytedance.android.live.m.e.a(IBroadcastService.class);
            kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…dcastService::class.java)");
            if (((IBroadcastService) ZeusTransformUtils.preCheckCast(a, IBroadcastService.class, "com.byted.broadcast.lite")).isInDrawGuessGame()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_cannot_decoration_while_drawing, "string", "ttlive_live_cannot_decoration_while_drawing"));
            } else {
                a();
            }
        }

        private final void a() {
            Object obj;
            int i;
            String str;
            if (com.bytedance.android.live.core.utils.l.c(AnchorStickerWrapperWidget.this.dataCenter) || com.bytedance.android.live.core.utils.l.d(AnchorStickerWrapperWidget.this.dataCenter)) {
                com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_prop_click", new Object[]{Room.class});
            }
            RoomDecorationList roomDecorationList = AnchorStickerWrapperWidget.this.h;
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(roomDecorationList != null ? roomDecorationList.c() : null, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                AnchorStickerWrapperWidget.r = false;
                com.bytedance.ies.sdk.widgets.a aVar = AnchorStickerWrapperWidget.this.dataCenter;
                kotlin.jvm.internal.l.b(aVar, "dataCenter");
                if (com.bytedance.android.live.core.utils.l.a(aVar, false, 1, (Object) null)) {
                    i = R.style.ttlive_decorate_dialog;
                    str = "ttlive_decorate_dialog";
                } else {
                    i = R.style.ttlive_decorate_dialog_land;
                    str = "ttlive_decorate_dialog_land";
                }
                new com.bytedance.android.livesdk.chatroom.ui.decoration.a_.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnchorStickerWrapperWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(i, "style", str), AnchorStickerWrapperWidget.this.h).show();
                return;
            }
            if (ZeusTransformUtils.instanceOf(AnchorStickerWrapperWidget.this.context, FragmentActivity.class)) {
                AnchorStickerWrapperWidget.r = true;
                Bundle bundle = new Bundle();
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(AnchorStickerWrapperWidget.this.m(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (((DecorationView) ZeusTransformUtils.preCheckCast(obj, DecorationView.class, "com.byted.broadcast.lite")).getRoomDecoration().isComposeSticker()) {
                            break;
                        }
                    }
                }
                DecorationView decorationView = (DecorationView) ZeusTransformUtils.preCheckCast(obj, DecorationView.class, "com.byted.broadcast.lite");
                RoomDecoration roomDecoration = decorationView != null ? decorationView.getRoomDecoration() : null;
                if (roomDecoration != null) {
                    RoomDecoration.TextComposeOption textComposeOption = roomDecoration.selectedComposeOption;
                    bundle.putString("extra_compose_title", textComposeOption != null ? textComposeOption.getTitle() : null);
                    bundle.putString("extra_compose_content", AnchorStickerWrapperWidget.this.f().b(roomDecoration));
                }
                StickerPickerDialogFragment.a aVar2 = StickerPickerDialogFragment.a;
                Context context = AnchorStickerWrapperWidget.this.context;
                if (context == null) {
                    throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
                }
                FragmentManager supportFragmentManager = ((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager();
                kotlin.jvm.internal.l.b(supportFragmentManager, "(context as FragmentActi…y).supportFragmentManager");
                com.bytedance.ies.sdk.widgets.a aVar3 = AnchorStickerWrapperWidget.this.dataCenter;
                kotlin.jvm.internal.l.b(aVar3, "dataCenter");
                aVar2.a(supportFragmentManager, aVar3, AnchorStickerWrapperWidget.this.h, bundle);
            }
        }
    }

    /* compiled from: AnchorStickerWrapperWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000bH\u0007J\b\u0010\u000e\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/AnchorStickerWrapperWidget$Companion;", "", "()V", "DECORATION_DELAY_DURATION_SECOND", "", "TAG", "", "kotlin.jvm.PlatformType", "newStickerPanel", "", "sSelectedImageDecoration", "", "sSelectedTextDecoration", "selectedImageDecoration", "selectedTextDecoration", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final long a() {
            return AnchorStickerWrapperWidget.p;
        }

        @JvmStatic
        public final long b() {
            return AnchorStickerWrapperWidget.q;
        }
    }
}
