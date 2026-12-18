package com.bytedance.android.livesdk.gift.platform.airdropgift;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.chatroom.wgamex.CheckPermissionResponse;
import com.bytedance.android.livesdk.chatroom.wgamex.PermissionItem;
import com.bytedance.android.livesdk.chatroom.wgamex.WGameCommonRetrofitApi;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.ToolbarAirdropGiftBehavior;
import com.bytedance.android.livesdk.gift.platform.core.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.z;

/* compiled from: AirdropGiftController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 F2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001FB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aJ&\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\"H\u0002JC\u0010#\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010$\u001a\u00020\n2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0004\u0012\u00020\u001c0&H\u0002J\u0010\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020 H\u0002J\u0006\u0010,\u001a\u00020\u001cJM\u0010-\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\u000e2#\u00100\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u000101¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(2\u0012\u0004\u0012\u00020\u001c0&H\u0002J\u0012\u00103\u001a\u00020\u001c2\b\u00104\u001a\u0004\u0018\u00010\u0003H\u0002J\u0010\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u000207H\u0002J\"\u00108\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\b\u00102\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020 H\u0002J\u0012\u0010;\u001a\u00020\u001c2\b\u0010<\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010=\u001a\u00020\u001c2\b\u00106\u001a\u0004\u0018\u00010>H\u0016J\u001c\u0010?\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010@\u001a\u0004\u0018\u000101H\u0002J\u0010\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\nH\u0002J\b\u0010C\u001a\u00020\u001cH\u0002J\f\u0010D\u001a\u00020\n*\u00020EH\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftController;", "Lcom/ss/ugc/live/sdk/message/interfaces/OnMessageListener;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "airdropConfig", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftConfig;", "enable", "", "getEnable", "()Z", "gameId", "", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "permissionDialog", "Landroid/app/Dialog;", "roomId", "roundID", "tasks", "Lio/reactivex/disposables/CompositeDisposable;", "toolbarBehavior", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/ToolbarAirdropGiftBehavior;", "view", "Lcom/bytedance/android/livesdk/gift/platform/core/GiftPresenter$IView;", "attachView", "", "iView", "authorize", "authKind", "", "successAction", "Lkotlin/Function0;", "checkPermission", "showErrorTip", "func", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "authorized", "convertPresentType", "msgType", "detachView", "fetchConfigExtra", "playKind", "switchID", "callback", "", "config", "handleAuthorization", "kvData", "handleMessage", "message", "Lcom/bytedance/android/livesdk/message/model/WGameXStatusUpdateMessage;", "init", "isSupportGameKind", "gameKind", "onChanged", "t", "onMessage", "Lcom/ss/ugc/live/sdk/message/data/IMessage;", "parseConfig", "configExtra", "reset", "resetStatus", "showAuthorizationDialog", "bindWidget", "Lio/reactivex/disposables/Disposable;", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AirdropGiftController implements Observer<com.bytedance.ies.sdk.widgets.d>, com.ss.ugc.live.b.a.c_.g {
    public static final a a = new a(null);
    private com.ss.ugc.live.b.a.c_.d b;
    private com.bytedance.android.livesdk.gift.platform.airdropgift.a c;
    private long d;
    private CompositeDisposable e;
    private e.a f;
    private ToolbarAirdropGiftBehavior g;
    private Dialog h;
    private long i;
    private final com.bytedance.ies.sdk.widgets.a j;

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AirdropGiftController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements DialogInterface.OnClickListener {
        h() {
        }

        /* compiled from: AirdropGiftController.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$h$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class AnonymousClass1 extends m implements Function0<ab> {
            public static final AnonymousClass1 a = new AnonymousClass1();

            AnonymousClass1() {
                super(0);
            }

            public final void a() {
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            l.d(dialogInterface2, "dialog");
            AirdropGiftController airdropGiftController = AirdropGiftController.this;
            AirdropGiftController.a(airdropGiftController, airdropGiftController.d, 1, (Function0) ZeusTransformUtils.preCheckCast(AnonymousClass1.a, Function0.class, "com.byted.broadcast.lite"));
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AirdropGiftController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u000b\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u0001H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<Object>> {
        final /* synthetic */ AirdropGiftController a;
        final /* synthetic */ Function0 b;
        final /* synthetic */ long c;

        b(AirdropGiftController airdropGiftController, Function0 function0, long j) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
            this.a = airdropGiftController;
            this.b = function02;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Object> dVar) {
            this.a.j.a("data_airdrop_gift_name_is_authorized", true);
            this.b.invoke();
            AirdropMonitor airdropMonitor = AirdropMonitor.a;
            long j = this.c;
            long j2 = this.a.i;
            com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar = this.a.c;
            airdropMonitor.a(true, j, j2, aVar != null ? Long.valueOf(aVar.c) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AirdropGiftController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        final /* synthetic */ long b;

        c(long j) {
            this.b = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_load_status_network_error, "string", "ttlive_core_load_status_network_error"));
            AirdropMonitor airdropMonitor = AirdropMonitor.a;
            long j = this.b;
            long j2 = AirdropGiftController.this.i;
            com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar = AirdropGiftController.this.c;
            airdropMonitor.a(false, j, j2, aVar != null ? Long.valueOf(aVar.c) : null);
            AirdropMonitor airdropMonitor2 = AirdropMonitor.a;
            long j3 = this.b;
            long j4 = AirdropGiftController.this.i;
            com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar2 = AirdropGiftController.this.c;
            airdropMonitor2.a(j3, j4, aVar2 != null ? Long.valueOf(aVar2.c) : null, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AirdropGiftController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/wgamex/CheckPermissionResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<com.bytedance.android.live.network.response.d<CheckPermissionResponse>> {
        final /* synthetic */ int a;
        final /* synthetic */ Function1 b;

        d(int i, Function1 function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = i;
            this.b = function12;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<CheckPermissionResponse> dVar) {
            List<PermissionItem> permissions;
            CheckPermissionResponse checkPermissionResponse = (CheckPermissionResponse) ZeusTransformUtils.preCheckCast(dVar.data, CheckPermissionResponse.class, "com.byted.broadcast.lite");
            if (checkPermissionResponse == null || (permissions = checkPermissionResponse.getPermissions()) == null) {
                return;
            }
            Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(permissions, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                PermissionItem permissionItem = (PermissionItem) ZeusTransformUtils.preCheckCast(it.next(), PermissionItem.class, "com.byted.broadcast.lite");
                if (permissionItem.getAuthKind() == this.a) {
                    this.b.invoke(Boolean.valueOf(permissionItem.getStatus() == 1));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AirdropGiftController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Throwable> {
        final /* synthetic */ boolean a;
        final /* synthetic */ Function1 b;

        e(boolean z, Function1 function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.a = z;
            this.b = function12;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            if (this.a) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_load_status_network_error, "string", "ttlive_core_load_status_network_error"));
            }
            this.b.invoke(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AirdropGiftController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "authorized", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends m implements Function1<Boolean, ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return ab.a;
        }

        public final void a(boolean z) {
            AirdropGiftController.this.j.a("data_airdrop_gift_name_is_authorized", Boolean.valueOf(z));
            if (z) {
                return;
            }
            AirdropGiftController.this.b();
        }
    }

    public static final /* synthetic */ void a(AirdropGiftController airdropGiftController, long j, int i, Function0 function0) {
        airdropGiftController.a(j, i, (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AirdropGiftController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/AirdropGiftController$Companion;", "", "()V", "TAG", "", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a() {
        com.ss.ugc.live.b.a.c_.d dVar = this.b;
        if (dVar != null) {
            dVar.a((com.ss.ugc.live.b.a.c_.g) ZeusTransformUtils.preCheckCast(this, com.ss.ugc.live.b.a.c_.g.class, "com.byted.broadcast.lite"));
        }
        this.j.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        Dialog dialog = this.h;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.e.clear();
        this.g = (ToolbarAirdropGiftBehavior) ZeusTransformUtils.preCheckCast((Object) null, ToolbarAirdropGiftBehavior.class, "com.byted.broadcast.lite");
        this.f = (e.a) ZeusTransformUtils.preCheckCast((Object) null, e.a.class, "com.byted.broadcast.lite");
    }

    private final void a(long j, int i, boolean z, Function1<? super Boolean, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Disposable subscribe = ((WGameCommonRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(WGameCommonRetrofitApi.class), WGameCommonRetrofitApi.class, "com.byted.broadcast.lite")).checkPermission(j, i).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(i, function12), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new e(z, function12), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…false)\n                })");
        a(subscribe);
    }

    private final void a(long j, int i, Function0<ab> function0) {
        Disposable subscribe = ((WGameCommonRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(WGameCommonRetrofitApi.class), WGameCommonRetrofitApi.class, "com.byted.broadcast.lite")).authorize(i, j).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(this, (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"), j), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(j), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…d, it)\n                })");
        a(subscribe);
    }

    private final void b(com.bytedance.ies.sdk.widgets.d dVar) {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.j.e("data_airdrop_gift_name_is_authorized"), Boolean.class, "com.byted.broadcast.lite");
        if (bool == null) {
            a(this.d, 1, true, (Function1<? super Boolean, ab>) ZeusTransformUtils.preCheckCast(new f(), Function1.class, "com.byted.broadcast.lite"));
        } else if (l.a(bool, false)) {
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        e.a aVar;
        com.bytedance.android.livesdk.gift.platform.airdropgift.a aVar2 = this.c;
        if (aVar2 == null || (aVar = this.f) == null) {
            return;
        }
        String str = aVar2.g;
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_douyin, "string", "ttlive_wgame_douyin"));
        l.b(a2, "ResUtil.getString(R.string.ttlive_wgame_douyin)");
        z zVar = z.a;
        String string = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_authorization_tip_text, "string", "ttlive_wgame_authorization_tip_text"));
        l.b(string, "ResUtil.getContext().get…e_authorization_tip_text)");
        String format = String.format(string, Arrays.copyOf(new Object[]{str, a2}, 2));
        l.c(format, "java.lang.String.format(format, *args)");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "iView.context");
        glide.a aVar3 = new glide.a(context);
        String a3 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_text_cancel, "string", "ttlive_text_cancel"));
        l.b(a3, "ResUtil.getString(R.string.ttlive_text_cancel)");
        aVar3.b(a3, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(g.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_text_ensure, "string", "ttlive_text_ensure"));
        l.b(a4, "ResUtil.getString(R.string.ttlive_text_ensure)");
        aVar3.a(a4, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite"));
        this.h = (Dialog) ZeusTransformUtils.preCheckCast(aVar3.d(format).f(), Dialog.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AirdropGiftController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements DialogInterface.OnClickListener {
        public static final g a = new g();

        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            l.d(dialogInterface2, "dialog");
            dialogInterface2.dismiss();
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (l.a(dVar != null ? dVar.a() : null, "cmd_airdrop_gift_check_name_permission")) {
            b(dVar);
        }
    }

    private final boolean a(Disposable disposable) {
        return this.e.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }
}
