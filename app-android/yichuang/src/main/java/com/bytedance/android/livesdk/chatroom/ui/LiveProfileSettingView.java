package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.ba;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.RoomPermissionContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarMoreSecondRedDotManager;
import com.bytedance.android.livesdk.LiveDialogFragment.a.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: LiveProfileSettingView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u0000 \\2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001\\B1\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\b\u00104\u001a\u000205H\u0002J \u00106\u001a\u0002052\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u00109\u001a\u00020\rH\u0002J\u0014\u0010:\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020<0;H\u0002J\u0006\u0010=\u001a\u000205J\b\u0010>\u001a\u00020\rH\u0002J\b\u0010?\u001a\u00020\rH\u0002J\u001c\u0010@\u001a\u0002052\u0006\u0010A\u001a\u00020\r2\n\u0010B\u001a\u00060Cj\u0002`DH\u0016J\u001c\u0010E\u001a\u0002052\u0006\u0010F\u001a\u00020G2\n\u0010B\u001a\u00060Cj\u0002`DH\u0016J\u0018\u0010H\u001a\u0002052\u0006\u0010A\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u000bH\u0016J\b\u0010J\u001a\u000205H\u0014J\u001c\u0010K\u001a\u0002052\u0006\u0010L\u001a\u00020\r2\n\u0010M\u001a\u00060Cj\u0002`DH\u0016J\u0010\u0010N\u001a\u0002052\u0006\u0010L\u001a\u00020\rH\u0016J\u0010\u0010O\u001a\u0002052\u0006\u0010P\u001a\u00020QH\u0016J\b\u0010R\u001a\u000205H\u0014J\u000e\u0010S\u001a\u0002052\u0006\u0010T\u001a\u00020\rJ\u0012\u0010U\u001a\u0002052\b\u0010M\u001a\u0004\u0018\u00010VH\u0016J\u0012\u0010W\u001a\u0002052\b\u0010M\u001a\u0004\u0018\u00010VH\u0016J\b\u0010X\u001a\u000205H\u0016J\b\u0010Y\u001a\u000205H\u0016J\u0010\u0010Z\u001a\u0002052\u0006\u0010[\u001a\u00020\rH\u0016R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010*\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b,\u0010-R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u0006]"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileSettingView;", "Landroid/widget/FrameLayout;", "Landroid/view/View$OnClickListener;", "Lcom/bytedance/android/livesdk/ban/BanTalkView;", "Lcom/bytedance/android/livesdk/admin/view/IAdminView;", "Lcom/bytedance/android/livesdk/ban/userprofile/BanUserCardPresenter$IView;", "context", "Landroid/content/Context;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mUser", "Lcom/bytedance/android/live/base/model/user/User;", "mShowManageList", "", "mShowAdminAction", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Lcom/bytedance/android/live/base/model/user/User;ZZ)V", "appleFloatWindowPermissionDisposable", "Lio/reactivex/disposables/Disposable;", "blockWordController", "Lcom/bytedance/android/livesdk/roommanage/blockword/IBlockWordController;", "<set-?>", "Lcom/bytedance/android/livesdk/roommanage/BlockControllerFactory;", "blockWordControllerFactory", "getBlockWordControllerFactory", "()Lcom/bytedance/android/livesdk/roommanage/BlockControllerFactory;", "setBlockWordControllerFactory", "(Lcom/bytedance/android/livesdk/roommanage/BlockControllerFactory;)V", "clickCallback", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "getClickCallback", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;", "setClickCallback", "(Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileManageDialogV2$ManageClickCallback;)V", "mAdminPresenter", "Lcom/bytedance/android/livesdk/admin/presenter/AdminPresenter;", "mBanTalkPresenter", "Lcom/bytedance/android/livesdk/ban/BanTalkPresenter;", "mBanUserCardPresenter", "Lcom/bytedance/android/livesdk/ban/userprofile/BanUserCardPresenter;", "mFansGroup", "mIsViewValid", "mKeyboardShown", "mPermissionView", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSettingPermissionView;", "getMPermissionView", "()Lcom/bytedance/android/livesdk/chatroom/ui/LiveSettingPermissionView;", "mPermissionView$delegate", "Lkotlin/Lazy;", "preFloatWindowSwitch", "useNewRoomManageStyle", "getUseNewRoomManageStyle", "()Z", "bindPermissionView", "", "broadcastWindowLogSend", "isClick", "isCheck", "hasPermission", "getCommonLogPara", "", "", "initView", "isAnchor", "isPortrait", "onAdminFailed", "admin", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onAdminListResponse", "userBean", "Lcom/bytedance/android/livesdk/admin/model/AdminUserBean;", "onAdminSuccess", "user", "onAttachedToWindow", "onBanFail", "ban", "e", "onBanSuccess", "onClick", v.a, "Landroid/view/View;", "onDetachedFromWindow", "onKeyBoardStateChange", "isShow", "onUpdateFail", "", "onUpdateReplayFail", "onUpdateReplaySuccess", "onUpdateSuccess", "onWindowFocusChanged", "hasWindowFocus", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveProfileSettingView extends FrameLayout implements View.OnClickListener, com.bytedance.android.livesdk.admin.e.a, a.InterfaceC0145a, com.bytedance.android.livesdk.LiveDialogFragment.b {
    public static final a a = new a(null);
    private Disposable b;
    private final kotlin.g c;
    private boolean d;
    private boolean e;
    private final com.bytedance.android.livesdk.LiveDialogFragment.a f;
    private final com.bytedance.android.livesdk.admin.c.a g;
    private final com.bytedance.android.livesdk.LiveDialogFragment.a.a h;
    private LiveProfileManageDialogV2.b i;
    private boolean j;
    private boolean k;
    private com.bytedance.android.livesdk.roommanage.a.a l;
    private com.bytedance.android.livesdk.roommanage.a m;
    private final Room n;
    private final User o;
    private final boolean p;
    private final boolean q;
    private HashMap r;

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveSettingPermissionView getMPermissionView() {
        return (LiveSettingPermissionView) ZeusTransformUtils.preCheckCast(this.c.a(), LiveSettingPermissionView.class, "com.byted.broadcast.lite");
    }

    public View a(int i) {
        if (this.r == null) {
            this.r = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.r.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.r.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(com.bytedance.android.livesdk.admin.b.c cVar, Exception exc) {
        kotlin.jvm.internal.l.d(cVar, "userBean");
        kotlin.jvm.internal.l.d(exc, "exception");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveProfileSettingView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        /* compiled from: LiveProfileSettingView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Boolean;)V", "com/bytedance/android/livesdk/chatroom/ui/LiveProfileSettingView$initView$4$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa$d$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a extends kotlin.jvm.internal.m implements Function1<Boolean, kotlin.ab> {
            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
                return kotlin.ab.a;
            }

            public final void a(Boolean bool) {
                if (kotlin.jvm.internal.l.a(bool, true)) {
                    IBroadcastService iBroadcastService = (IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite");
                    Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveProfileSettingView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
                    if (!ZeusTransformUtils.instanceOf(activity, FragmentActivity.class)) {
                        activity = null;
                    }
                    iBroadcastService.openPrivilegeDetailSettingDialog((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(activity, FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                    return;
                }
                au.a("请在开播时打开特权弹幕开关");
            }
        }

        /* compiled from: LiveProfileSettingView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa$d$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class b extends kotlin.jvm.internal.m implements Function1<Throwable, kotlin.ab> {
            public static final b a = new b();

            b() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
                return kotlin.ab.a;
            }

            public final void a(Throwable th) {
                kotlin.jvm.internal.l.d(th, "it");
                au.a("网络错误");
            }
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.dt;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_PRIVILEGE_SETTING_DOT");
            cVar.setValue(true);
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ba.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveProfileSettingView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(activity, FragmentActivity.class)) {
                activity = null;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(activity, FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                com.bytedance.android.live.broadcast.api.f.a_.a(fragmentActivity, (Function1) ZeusTransformUtils.preCheckCast(new a(), Function1.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(b.a, Function1.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveProfileSettingView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSwitchButton;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends kotlin.jvm.internal.m implements Function1<LiveSwitchButton, kotlin.ab> {
        b() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((LiveSwitchButton) ZeusTransformUtils.preCheckCast(obj, LiveSwitchButton.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(LiveSwitchButton liveSwitchButton) {
            kotlin.jvm.internal.l.d(liveSwitchButton, "it");
            boolean z = !liveSwitchButton.isChecked();
            LiveProfileSettingView.this.getMPermissionView().a();
            Room room = LiveProfileSettingView.this.n;
            if (room != null) {
                LiveProfileSettingView.this.h.a(room.getId(), z);
                if (z) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_pre_record_start, "string", "ttlive_live_pre_record_start"));
                }
            }
            com.bytedance.android.livesdk.log.h a = com.bytedance.android.livesdk.log.h.a();
            HashMap hashMap = new HashMap();
            hashMap.put("is_open", z ? "open" : "close");
            hashMap.put("request_page", "live_room");
            a.a("livesdk_live_record_status", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveProfileSettingView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "switch", "", "<anonymous parameter 1>", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends kotlin.jvm.internal.m implements Function2<Boolean, Boolean, kotlin.ab> {
        c() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(obj2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return kotlin.ab.a;
        }

        public final void a(boolean z, boolean z2) {
            com.bytedance.android.livesdk.utils.b.a(z);
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.a().a(ToolbarButton.MORE, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(false), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.utils.b.b(z);
            com.bytedance.android.livesdk.utils.b.c(false);
            User user = LiveProfileSettingView.this.o;
            String id = user != null ? user.getId() : null;
            Room room = LiveProfileSettingView.this.n;
            String valueOf = String.valueOf(room != null ? Long.valueOf(room.getId()) : null);
            Room room2 = LiveProfileSettingView.this.n;
            com.bytedance.android.livesdk.chatroom.backtrack.c.a(z, false, id, valueOf, room2 != null ? room2.getStreamType() : null);
        }
    }

    /* compiled from: LiveProfileSettingView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function1<Long, kotlin.ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            return kotlin.ab.a;
        }

        public final void a(Long l) {
            com.bytedance.android.live.broadcast.api.d.a broadcastFloatWindowManager = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).broadcastFloatWindowManager();
            if (broadcastFloatWindowManager != null) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LiveProfileSettingView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context");
                broadcastFloatWindowManager.a(context);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveProfileSettingView(android.content.Context r3, com.bytedance.android.livesdkapi.depend.model.live.Room r4, com.bytedance.android.live.base.model.user.User r5, boolean r6, boolean r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            r2.n = r4
            r2.o = r5
            r2.p = r6
            r2.q = r7
            com.bytedance.android.livesdk.chatroom.ui.aa$e r4 = new com.bytedance.android.livesdk.chatroom.ui.aa$e
            r4.<init>(r2, r3)
            java.lang.Class<kotlin.jvm.functions.Function0> r3 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.c = r3
            com.bytedance.android.livesdk.LiveDialogFragment.a r3 = new com.bytedance.android.livesdk.LiveDialogFragment.a
            r3.<init>()
            r2.f = r3
            com.bytedance.android.livesdk.LiveDialogFragment.a.a r4 = new com.bytedance.android.livesdk.LiveDialogFragment.a.a
            r4.<init>()
            r2.h = r4
            com.bytedance.android.livesdk.di.k r4 = com.bytedance.android.livesdk.di.b.a()
            r4.a(r2)
            java.lang.Class<com.bytedance.android.livesdk.LiveDialogFragment.b> r4 = com.bytedance.android.livesdk.LiveDialogFragment.b.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            com.bytedance.android.livesdk.LiveDialogFragment.b r4 = (com.bytedance.android.livesdk.LiveDialogFragment.b) r4
            r3.a(r4)
            com.bytedance.android.livesdk.admin.c.a r3 = new com.bytedance.android.livesdk.admin.c.a
            java.lang.Class<com.bytedance.android.livesdk.admin.e.a> r4 = com.bytedance.android.livesdk.admin.e.a.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            com.bytedance.android.livesdk.admin.e.a r4 = (com.bytedance.android.livesdk.admin.e.a) r4
            r3.<init>(r4)
            r2.g = r3
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingView.<init>(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.live.base.model.user.User, boolean, boolean):void");
    }

    /* compiled from: LiveProfileSettingView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/LiveProfileSettingView$Companion;", "", "()V", "permissionHasChanged", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getUseNewRoomManageStyle() {
        if (c()) {
            return true;
        }
        c();
        return false;
    }

    /* compiled from: LiveProfileSettingView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/ui/LiveSettingPermissionView;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.aa$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<LiveSettingPermissionView> {
        final /* synthetic */ LiveProfileSettingView a;
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(LiveProfileSettingView liveProfileSettingView, Context context) {
            super(0);
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = liveProfileSettingView;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveSettingPermissionView invoke() {
            return new LiveSettingPermissionView(this.b, null, 0, this.a.getUseNewRoomManageStyle(), 6, null);
        }
    }

    /* renamed from: getClickCallback, reason: from getter */
    public final LiveProfileManageDialogV2.b getI() {
        return this.i;
    }

    public final void setClickCallback(LiveProfileManageDialogV2.b bVar) {
        this.i = (LiveProfileManageDialogV2.b) ZeusTransformUtils.wrapperContextForParams(bVar, LiveProfileManageDialogV2.b.class, "com.byted.broadcast.lite");
    }

    /* renamed from: getBlockWordControllerFactory, reason: from getter */
    public final com.bytedance.android.livesdk.roommanage.a getM() {
        return this.m;
    }

    @Inject
    public final void setBlockWordControllerFactory(com.bytedance.android.livesdk.roommanage.a aVar) {
        this.m = (com.bytedance.android.livesdk.roommanage.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.roommanage.a.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05d7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0640  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 1788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.LiveProfileSettingView.b():void");
    }

    private final boolean c() {
        com.bytedance.live.datacontext.IConstantNonNull<Boolean> h;
        Boolean bool;
        RoomContext a2 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        if (a2 == null || (h = a2.h()) == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        super.onWindowFocusChanged(hasWindowFocus);
    }

    private final void d() {
        User owner;
        Room room = this.n;
        String id = (room == null || (owner = room.getOwner()) == null) ? null : owner.getId();
        if (!kotlin.jvm.internal.l.a(id, this.o != null ? r2.getId() : null)) {
            return;
        }
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.dG;
        kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_GEN_PLAY_SHOW");
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite");
        boolean b2 = com.bytedance.android.livesdk.utils.b.b();
        kotlin.jvm.internal.l.b(bool, "replayItemEnabled");
        if (bool.booleanValue() || b2) {
            if (!getUseNewRoomManageStyle()) {
                View view = new View((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, com.bytedance.android.live.core.utils.an.a(0.5f));
                view.setBackgroundColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_s9, "color", "ttlive_core_hs_s9")));
                layoutParams.leftMargin = com.bytedance.android.live.core.utils.an.a(16.0f);
                layoutParams.rightMargin = com.bytedance.android.live.core.utils.an.a(19.0f);
                ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, "com.byted.broadcast.lite")).addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.leftMargin = com.bytedance.android.live.core.utils.an.a(16.0f);
            layoutParams2.rightMargin = com.bytedance.android.live.core.utils.an.a(19.0f);
            ((LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(getMPermissionView(), View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            getMPermissionView().setVisibility(0);
            getMPermissionView().setFromLiveRoom(true);
            LiveSettingPermissionView mPermissionView = getMPermissionView();
            com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.dI;
            kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_GEN_PLAY_OPEN");
            Boolean value = cVar2.getValue();
            kotlin.jvm.internal.l.b(value, "LivePluginProperties.LIVE_GEN_PLAY_OPEN.value");
            mPermissionView.setReplayChecked(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            LiveSettingPermissionView mPermissionView2 = getMPermissionView();
            com.bytedance.android.livesdk.ao.c<Boolean> cVar3 = com.bytedance.android.livesdk.ao.b.dG;
            kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LIVE_GEN_PLAY_SHOW");
            Boolean value2 = cVar3.getValue();
            kotlin.jvm.internal.l.b(value2, "LivePluginProperties.LIVE_GEN_PLAY_SHOW.value");
            mPermissionView2.setReplaySwitchShowable(((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            getMPermissionView().setRecordSwitchShowable(false);
            if (com.bytedance.android.livesdk.utils.b.b()) {
                getMPermissionView().a(true, String.valueOf(com.bytedance.android.livesdk.utils.b.e()));
                getMPermissionView().setBacktrackChecked(com.bytedance.android.livesdk.utils.b.c());
                if (com.bytedance.android.livesdk.utils.b.f()) {
                    getMPermissionView().setBacktrackSwitchDotShowable(true);
                    com.bytedance.android.livesdk.utils.b.j();
                    com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al.a().a(ToolbarButton.MORE, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(false), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
                }
            } else {
                getMPermissionView().a(false, "");
            }
            getMPermissionView().setPlayToggleAction((Function1) ZeusTransformUtils.preCheckCast(new b(), Function1.class, "com.byted.broadcast.lite"));
            getMPermissionView().setBacktrackAction((Function2) ZeusTransformUtils.preCheckCast(new c(), Function2.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Disposable disposable;
        String str;
        User owner;
        kotlin.jvm.internal.l.d(v, v.a);
        int id = v.getId();
        boolean z = true;
        if (id == ZeusTransformUtils.mapRes(R.id.manager, "id", "manager")) {
            User user = this.o;
            if (user == null) {
                kotlin.jvm.internal.l.a();
            }
            if (user.getUserAttr() != null) {
                com.bytedance.android.live.base.model.user.k userAttr = this.o.getUserAttr();
                kotlin.jvm.internal.l.b(userAttr, "mUser.userAttr");
                if (userAttr.b()) {
                    z = false;
                }
            }
            com.bytedance.android.livesdk.admin.c.a aVar = this.g;
            String id2 = this.o.getId();
            String unionId = this.o.getUnionId();
            Room room = this.n;
            if (room == null || (owner = room.getOwner()) == null || (str = owner.getId()) == null) {
                str = "";
            }
            String str2 = str;
            Room room2 = this.n;
            aVar.a(z, id2, unionId, str2, room2 != null ? room2.getId() : 0L);
            boolean c2 = c();
            String id3 = this.o.getId();
            kotlin.jvm.internal.l.b(id3, "mUser.id");
            com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.c(c2, id3, z ? "set" : "cancel");
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.kick_out, "id", "kick_out")) {
            LiveProfileManageDialogV2.b bVar = this.i;
            if (bVar != null) {
                bVar.a();
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            Room room3 = this.n;
            if (room3 == null) {
                kotlin.jvm.internal.l.a();
            }
            long id4 = room3.getId();
            Room room4 = this.n;
            if (room4 == null) {
                kotlin.jvm.internal.l.a();
            }
            String ownerUserId = room4.getOwnerUserId();
            User user2 = this.o;
            if (user2 == null) {
                kotlin.jvm.internal.l.a();
            }
            String id5 = user2.getId();
            User user3 = this.o;
            if (user3 == null) {
                kotlin.jvm.internal.l.a();
            }
            new com.bytedance.android.livesdk.ag.a(context, id4, ownerUserId, id5, user3.getUnionId()).show();
            boolean c3 = c();
            String id6 = this.o.getId();
            kotlin.jvm.internal.l.b(id6, "mUser.id");
            com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.a(c3, id6);
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.mute, "id", "mute")) {
            User user4 = this.o;
            if (user4 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (user4.getUserAttr() != null) {
                com.bytedance.android.live.base.model.user.k userAttr2 = this.o.getUserAttr();
                kotlin.jvm.internal.l.b(userAttr2, "mUser.userAttr");
                if (userAttr2.a()) {
                    z = false;
                }
            }
            com.bytedance.android.livesdk.LiveDialogFragment.a aVar2 = this.f;
            Room room5 = this.n;
            if (room5 == null) {
                kotlin.jvm.internal.l.a();
            }
            aVar2.a(z, room5.getId(), this.o.getId());
            boolean c4 = c();
            String id7 = this.o.getId();
            kotlin.jvm.internal.l.b(id7, "mUser.id");
            com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.d(c4, id7, z ? "set" : "cancel");
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.fans_group_list, "id", "fans_group_list")) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.fans_group_red_dot, "id", "fans_group_red_dot")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView, "fans_group_red_dot");
            imageView.setVisibility(8);
            ToolbarMoreSecondRedDotManager.a.a().b(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ap.FansGroup.name());
            LiveProfileManageDialogV2.b bVar2 = this.i;
            if (bVar2 != null) {
                bVar2.a(4);
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_fan_group_item_click", getCommonLogPara(), new Object[0]);
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.manager_list, "id", "manager_list")) {
            com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.a();
            if (getUseNewRoomManageStyle()) {
                LiveProfileManageDialogV2.b bVar3 = this.i;
                if (bVar3 != null) {
                    bVar3.a(5);
                }
            } else {
                LiveProfileManageDialogV2.b bVar4 = this.i;
                if (bVar4 != null) {
                    bVar4.a(0);
                }
            }
            if (RoomPermissionContext.b.a()) {
                new com.bytedance.android.livesdk.ao.c("hint_refine_permission_ever_click", false).setValue(true);
                new com.bytedance.android.livesdk.ao.c("live_privilege_barrage_hint", false).setValue(true);
                return;
            } else {
                new com.bytedance.android.livesdk.ao.c("anchor_room_manage_ever_click", false).setValue(true);
                return;
            }
        }
        if (id == ZeusTransformUtils.mapRes(R.id.live_room_manage, "id", "live_room_manage")) {
            com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.c(c());
            LiveProfileManageDialogV2.b bVar5 = this.i;
            if (bVar5 != null) {
                bVar5.a(6);
                return;
            }
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.mute_list, "id", "mute_list")) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_mute_list_click", getCommonLogPara(), new Object[0]);
            LiveProfileManageDialogV2.b bVar6 = this.i;
            if (bVar6 != null) {
                bVar6.a(1);
                return;
            }
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.kick_out_list, "id", "kick_out_list")) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_blacklist_click", getCommonLogPara(), new Object[0]);
            LiveProfileManageDialogV2.b bVar7 = this.i;
            if (bVar7 != null) {
                bVar7.a(2);
                return;
            }
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")) {
            LiveProfileManageDialogV2.b bVar8 = this.i;
            if (bVar8 != null) {
                bVar8.a();
                return;
            }
            return;
        }
        if (id != ZeusTransformUtils.mapRes(R.id.switch_ban_user_profile, "id", "switch_ban_user_profile") && id == ZeusTransformUtils.mapRes(R.id.broadcast_window_switch, "id", "broadcast_window_switch")) {
            LiveSwitchButton liveSwitchButton = (LiveSwitchButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.broadcast_window_switch, "id", "broadcast_window_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(liveSwitchButton, "broadcast_window_switch");
            boolean isChecked = liveSwitchButton.isChecked();
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.broadcast_window_red_dot, "id", "broadcast_window_red_dot")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView2, "broadcast_window_red_dot");
            imageView2.setVisibility(8);
            com.bytedance.android.live.broadcast.api.d.a broadcastFloatWindowManager = ((IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).broadcastFloatWindowManager();
            boolean a2 = broadcastFloatWindowManager != null ? broadcastFloatWindowManager.a() : false;
            a(true, isChecked, a2);
            if (isChecked) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.fu;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK");
                cVar.setValue(false);
                LiveSwitchButton liveSwitchButton2 = (LiveSwitchButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.broadcast_window_switch, "id", "broadcast_window_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(liveSwitchButton2, "broadcast_window_switch");
                liveSwitchButton2.setChecked(false);
                this.k = false;
                a(false, false, a2);
                return;
            }
            com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.fu;
            kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK");
            cVar2.setValue(true);
            com.bytedance.android.livesdk.ao.c<Long> cVar3 = com.bytedance.android.livesdk.ao.b.fv;
            kotlin.jvm.internal.l.b(cVar3, "LivePluginProperties.LIV…ADCAST_WINDOW_ENABLE_TIME");
            cVar3.setValue(Long.valueOf(System.currentTimeMillis()));
            this.k = false;
            if (!a2) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_broadcast_float_permission_toast, "string", "ttlive_broadcast_float_permission_toast"));
                Disposable disposable2 = this.b;
                if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                    disposable.dispose();
                }
                Observable subscribeOn = Observable.timer(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
                kotlin.jvm.internal.l.b(subscribeOn, "Observable.timer(2, Time…scribeOn(Schedulers.io())");
                this.b = com.bytedance.android.live.core.rxutils.k.a(subscribeOn, (Function1) ZeusTransformUtils.preCheckCast(new f(), Function1.class, "com.byted.broadcast.lite"));
                return;
            }
            LiveSwitchButton liveSwitchButton3 = (LiveSwitchButton) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.broadcast_window_switch, "id", "broadcast_window_switch")), LiveSwitchButton.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(liveSwitchButton3, "broadcast_window_switch");
            liveSwitchButton3.setChecked(true);
            a(false, true, a2);
        }
    }

    private final void a(boolean z, boolean z2, boolean z3) {
        kotlin.n[] nVarArr = new kotlin.n[7];
        Room room = this.n;
        nVarArr[0] = kotlin.t.a(DefaultLivePlayerActivity.ROOM_ID, room != null ? room.getIdStr() : null);
        Room room2 = this.n;
        nVarArr[1] = kotlin.t.a("anchor_id", room2 != null ? room2.getOwnerUserId() : null);
        com.bytedance.android.livesdk.utils.LiveTypeUtils arVar = com.bytedance.android.livesdk.utils.LiveTypeUtils.a;
        Room room3 = this.n;
        nVarArr[2] = kotlin.t.a("live_type", arVar.a(room3 != null ? room3.getStreamType() : null));
        Room room4 = this.n;
        nVarArr[3] = kotlin.t.a("room_layout", (room4 == null || !room4.isMediaRoom()) ? "normal" : "media");
        nVarArr[4] = kotlin.t.a("action_type", z ? "click" : "modify");
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        nVarArr[5] = kotlin.t.a("live_mini_window_switch_status", z2 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (!z3) {
            str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        }
        nVarArr[6] = kotlin.t.a("live_mini_window_status_os", str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_mini_window_live_switch", kotlin.collections.ak.a(nVarArr), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.a.a.InterfaceC0145a
    public void a() {
        Logger.d("replay switch success");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.a.a.InterfaceC0145a
    public void a(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            if (((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 10001 || ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b() == 400001) {
                au.a(((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
                getMPermissionView().a();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.b
    public void a(boolean z) {
        int i;
        String str;
        if (this.e) {
            User user = this.o;
            if (user == null) {
                kotlin.jvm.internal.l.a();
            }
            if (user.getUserAttr() == null) {
                this.o.setUserAttr(new com.bytedance.android.live.base.model.user.k());
            }
            com.bytedance.android.live.base.model.user.k userAttr = this.o.getUserAttr();
            kotlin.jvm.internal.l.b(userAttr, "mUser.userAttr");
            userAttr.a(z);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.mute, "id", "mute")), TextView.class, "com.byted.broadcast.lite");
            if (z) {
                i = R.string.ttlive_live_profile_manage_cancel_mute;
                str = "ttlive_live_profile_manage_cancel_mute";
            } else {
                i = R.string.ttlive_live_profile_manage_mute;
                str = "ttlive_live_profile_manage_mute";
            }
            textView.setText(ZeusTransformUtils.mapRes(i, "string", str));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.b
    public void b(boolean z, Exception exc) {
        kotlin.jvm.internal.l.d(exc, "e");
        if (this.e) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
        }
    }

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(boolean z, User user) {
        int i;
        String str;
        kotlin.jvm.internal.l.d(user, "user");
        if (this.e) {
            User user2 = this.o;
            if (user2 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (user2.getUserAttr() == null) {
                this.o.setUserAttr(new com.bytedance.android.live.base.model.user.k());
            }
            com.bytedance.android.live.base.model.user.k userAttr = this.o.getUserAttr();
            kotlin.jvm.internal.l.b(userAttr, "mUser.userAttr");
            userAttr.b(z);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.manager, "id", "manager")), TextView.class, "com.byted.broadcast.lite");
            if (z) {
                i = R.string.ttlive_live_profile_manage_cancel_manager;
                str = "ttlive_live_profile_manage_cancel_manager";
            } else {
                i = R.string.ttlive_live_profile_manage_set_manager;
                str = "ttlive_live_profile_manage_set_manager";
            }
            textView.setText(ZeusTransformUtils.mapRes(i, "string", str));
        }
    }

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(boolean z, Exception exc) {
        kotlin.jvm.internal.l.d(exc, "exception");
        if (this.e) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (Throwable) ZeusTransformUtils.preCheckCast(exc, Throwable.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        com.bytedance.android.livesdk.roommanage.a.a aVar = this.l;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.e = false;
        this.f.a((com.bytedance.android.livesdk.LiveDialogFragment.b) null);
        super.onDetachedFromWindow();
        com.bytedance.android.livesdk.roommanage.a.a aVar = this.l;
        if (aVar != null) {
            aVar.c();
        }
    }

    public final void b(boolean z) {
        this.d = z;
        com.bytedance.android.livesdk.roommanage.a.a aVar = this.l;
        if (aVar != null) {
            aVar.a(z);
        }
        if (this.d) {
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "action_container");
            linearLayout.setVisibility(8);
        } else {
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.action_container, "id", "action_container")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout2, "action_container");
            linearLayout2.setVisibility(0);
        }
    }

    private final Map<String, String> getCommonLogPara() {
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        Room room = this.n;
        if (room == null) {
            kotlin.jvm.internal.l.a();
        }
        String ownerUserId = room.getOwnerUserId();
        kotlin.jvm.internal.l.b(ownerUserId, "mRoom!!.ownerUserId");
        map.put("anchor_id", ownerUserId);
        String idStr = this.n.getIdStr();
        kotlin.jvm.internal.l.b(idStr, "mRoom.idStr");
        map.put(DefaultLivePlayerActivity.ROOM_ID, idStr);
        return map;
    }

    private final boolean e() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context, "context");
        if (ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite") == null) {
            return false;
        }
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context2, "context");
        Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(resources, "context.resources");
        if (resources.getConfiguration() == null) {
            return false;
        }
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(context3, "context");
        Resources resources2 = ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(resources2, "context.resources");
        return resources2.getConfiguration().orientation == 1;
    }
}
