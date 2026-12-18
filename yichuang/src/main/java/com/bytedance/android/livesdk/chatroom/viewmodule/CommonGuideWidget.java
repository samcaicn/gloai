package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.content.DialogInterface;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.action.ActionManager;
import com.bytedance.android.livesdk.chatroom.widget.CommonGuideDialog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.w;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.viewmodel.CommonGuideViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: CommonGuideWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J'\u0010\u000e\u001a\u0002H\u000f\"\n\b\u0000\u0010\u000f*\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0012H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/CommonGuideWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "()V", "commonGuideDialog", "Lcom/bytedance/android/livesdk/chatroom/widget/CommonGuideDialog;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "message", "Lcom/bytedance/android/livesdk/message/model/CommonGuideMessage;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "viewModel", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel;", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroid/arch/lifecycle/ViewModel;", "dismissDialog", "", "getLogParam", "", "", "onCreate", "onDestroy", "onMessage", "onStateChanged", "from", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;", "to", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonGuideWidget extends LiveWidget implements ViewModelProvider.Factory {
    private CommonGuideDialog a;
    private CommonGuideViewModel b;
    private Room c;
    private w d;
    private final CompositeDisposable e = new CompositeDisposable();

    /* compiled from: CommonGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004 \u0005*\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdk/viewmodel/CommonGuideViewModel$ICommonGuideState;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/chatroom/viewmodule/CommonGuideWidget$onCreate$2$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<kotlin.n<? extends CommonGuideViewModel.i, ? extends CommonGuideViewModel.i>> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((kotlin.n) ZeusTransformUtils.preCheckCast(obj, kotlin.n.class, "com.byted.broadcast.lite"));
        }

        public final void a(kotlin.n<? extends CommonGuideViewModel.i, ? extends CommonGuideViewModel.i> nVar) {
            CommonGuideWidget.a(CommonGuideWidget.this, (CommonGuideViewModel.i) ZeusTransformUtils.preCheckCast(nVar.c(), CommonGuideViewModel.i.class, "com.byted.broadcast.lite"), (CommonGuideViewModel.i) ZeusTransformUtils.preCheckCast(nVar.d(), CommonGuideViewModel.i.class, "com.byted.broadcast.lite"));
        }
    }

    public static final /* synthetic */ void a(CommonGuideWidget commonGuideWidget, CommonGuideViewModel.i iVar, CommonGuideViewModel.i iVar2) {
        commonGuideWidget.a((CommonGuideViewModel.i) ZeusTransformUtils.wrapperContextForParams(iVar, CommonGuideViewModel.i.class, "com.byted.broadcast.lite"), (CommonGuideViewModel.i) ZeusTransformUtils.wrapperContextForParams(iVar2, CommonGuideViewModel.i.class, "com.byted.broadcast.lite"));
    }

    public void onCreate() {
        super.onCreate();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            this.c = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        }
        CommonGuideViewModel commonGuideViewModel = (CommonGuideViewModel) ZeusTransformUtils.preCheckCast(getViewModel(CommonGuideViewModel.class, (ViewModelProvider.Factory) ZeusTransformUtils.preCheckCast(this, ViewModelProvider.Factory.class, "com.byted.broadcast.lite")), CommonGuideViewModel.class, "com.byted.broadcast.lite");
        this.b = commonGuideViewModel;
        if (commonGuideViewModel != null) {
            this.e.add(com.bytedance.android.live.core.rxutils.k.a(commonGuideViewModel.getA().b()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    private final void a(CommonGuideViewModel.i iVar, CommonGuideViewModel.i iVar2) {
        CommonGuideViewModel.i iVar3 = (CommonGuideViewModel.i) ZeusTransformUtils.wrapperContextForParams(iVar2, CommonGuideViewModel.i.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iVar3, CommonGuideViewModel.CommonGuideStateShow.class)) {
            a();
            CommonGuideDialog commonGuideDialog = new CommonGuideDialog(this.context, this.b);
            this.a = commonGuideDialog;
            if (commonGuideDialog != null) {
                commonGuideDialog.show();
            }
            com.bytedance.android.livesdk.c_.a().b();
            CommonGuideDialog commonGuideDialog2 = this.a;
            if (commonGuideDialog2 != null) {
                commonGuideDialog2.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(b.a, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.livesdk.log.h.a().a("commonguide_show", b(), new Object[]{Room.class, s.class});
            return;
        }
        if (ZeusTransformUtils.instanceOf(iVar3, CommonGuideViewModel.CommonGuideStateHandleSchema.class)) {
            a();
            ActionManager.getInstance().action(((CommonGuideViewModel.CommonGuideStateHandleSchema) ZeusTransformUtils.preCheckCast(iVar3, CommonGuideViewModel.CommonGuideStateHandleSchema.class, "com.byted.broadcast.lite")).getSchema());
            com.bytedance.android.livesdk.log.h.a().a("commonguide_click", b(), new Object[]{Room.class, s.class});
        } else if (ZeusTransformUtils.instanceOf(iVar3, CommonGuideViewModel.e.class)) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnDismissListener {
        public static final b a = new b();

        b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            com.bytedance.android.livesdk.c_.a().c();
        }
    }

    private final void a() {
        CommonGuideDialog commonGuideDialog = this.a;
        if (commonGuideDialog != null && commonGuideDialog.isShowing()) {
            commonGuideDialog.dismiss();
        }
        this.a = (CommonGuideDialog) ZeusTransformUtils.preCheckCast((Object) null, CommonGuideDialog.class, "com.byted.broadcast.lite");
    }

    private final Map<String, String> b() {
        String str;
        String ownerUserId;
        com.bytedance.android.livesdk.user.f user;
        kotlin.n[] nVarArr = new kotlin.n[4];
        Room room = this.c;
        nVarArr[0] = t.a(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room != null ? Long.valueOf(room.getId()) : null));
        IUserService iUserService = (IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite");
        String str2 = "";
        if (iUserService == null || (user = iUserService.user()) == null || (str = user.b()) == null) {
            str = "";
        }
        nVarArr[1] = t.a("user_id", str);
        Room room2 = this.c;
        if (room2 != null && (ownerUserId = room2.getOwnerUserId()) != null) {
            str2 = ownerUserId;
        }
        nVarArr[2] = t.a("anchor_id", str2);
        w wVar = this.d;
        nVarArr[3] = t.a("message_type", String.valueOf(wVar != null ? Integer.valueOf(wVar.a) : null));
        return ak.a(nVarArr);
    }

    public void onDestroy() {
        super.onDestroy();
        CommonGuideDialog commonGuideDialog = this.a;
        if (commonGuideDialog != null && commonGuideDialog.isShowing()) {
            commonGuideDialog.dismiss();
        }
        if (!this.e.isDisposed()) {
            this.e.dispose();
        }
        this.a = (CommonGuideDialog) ZeusTransformUtils.preCheckCast((Object) null, CommonGuideDialog.class, "com.byted.broadcast.lite");
        this.b = (CommonGuideViewModel) ZeusTransformUtils.preCheckCast((Object) null, CommonGuideViewModel.class, "com.byted.broadcast.lite");
    }

    public final void a(w wVar) {
        kotlin.jvm.internal.l.d(wVar, "message");
        this.d = wVar;
        CommonGuideViewModel commonGuideViewModel = this.b;
        if (commonGuideViewModel != null) {
            commonGuideViewModel.getA().a((CommonGuideViewModel.h) ZeusTransformUtils.preCheckCast(new CommonGuideViewModel.c(wVar), CommonGuideViewModel.h.class, "com.byted.broadcast.lite"));
        }
    }

    public <T extends ViewModel> T create(Class<T> cls) {
        kotlin.jvm.internal.l.d(cls, "modelClass");
        return (T) ZeusTransformUtils.preCheckCast(new CommonGuideViewModel(), ViewModel.class, "com.byted.broadcast.lite");
    }
}
