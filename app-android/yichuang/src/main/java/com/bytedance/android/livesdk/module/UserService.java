package com.bytedance.android.livesdk.module;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.AuthorizeResultWithSource;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.VcdAuthorizationSource;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.authorize.AuthorizeGuideService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: UserService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016JR\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u001bH\u0016J(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0016J(\u0010!\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010\"\u001a\u00020#H\u0016¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/module/UserService;", "Lcom/bytedance/android/live/user/IUserService;", "()V", "ensureVcdAuthorized", "Lio/reactivex/Single;", "", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "source", "Lcom/bytedance/android/live/user/VcdAuthorizationSource;", "resumeShowAuthorizeGuideDialogAfterSwitchedToPortrait", "Lcom/bytedance/android/live/user/AuthorizeResultWithSource;", "showAuthorizeGuideDialogAfterSwitchToPortrait", "showLynxProfileDialog", "Landroidx/fragment/app/DialogFragment;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterLiveSource", "", "event", "Lcom/bytedance/android/livesdk/chatroom/event/UserProfileEvent;", "orientation", "", "isAnchor", "queryParams", "", "showVcdContentGrant", "", "content", "callback", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$AuthorizeCallback;", "showVcdRelationshipGrant", "user", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UserService implements IUserService {
    @Override // com.bytedance.android.live.user.IUserService
    public f user() {
        f g = TTLiveSDKContext.getHostService().g();
        l.b(g, "TTLiveSDKContext.getHostService().user()");
        return g;
    }

    @Override // com.bytedance.android.live.user.IUserService
    public Single<Boolean> ensureVcdAuthorized(FragmentActivity fragmentActivity, VcdAuthorizationSource vcdAuthorizationSource) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity2, "fragmentActivity");
        l.d(vcdAuthorizationSource, "source");
        return AuthorizeGuideService.a.a(fragmentActivity2, vcdAuthorizationSource);
    }

    public boolean showAuthorizeGuideDialogAfterSwitchToPortrait(FragmentActivity fragmentActivity, VcdAuthorizationSource vcdAuthorizationSource) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity2, "fragmentActivity");
        l.d(vcdAuthorizationSource, "source");
        return AuthorizeGuideService.a.b(fragmentActivity2, vcdAuthorizationSource);
    }

    public Single<AuthorizeResultWithSource> resumeShowAuthorizeGuideDialogAfterSwitchedToPortrait(FragmentActivity fragmentActivity) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity2, "fragmentActivity");
        return AuthorizeGuideService.a.a(fragmentActivity2);
    }

    @Override // com.bytedance.android.live.user.IUserService
    public void showVcdContentGrant(FragmentActivity context, String content, String source, IHostBusiness.AuthorizeCallback callback) {
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(context, FragmentActivity.class, "com.byted.broadcast.lite");
        IHostBusiness.AuthorizeCallback authorizeCallback = (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.wrapperContextForParams(callback, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity, "context");
        l.d(content, "content");
        l.d(source, "source");
        l.d(authorizeCallback, "callback");
        ((IHostBusiness) ZeusTransformUtils.preCheckCast(e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).showVcdContentGrant(fragmentActivity, content, source, (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.preCheckCast(new a(this, authorizeCallback), IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: UserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/module/UserService$showVcdContentGrant$1", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$AuthorizeCallback;", "onAuthorized", "", "onDisauthorized", "onInterrupted", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IHostBusiness.AuthorizeCallback {
        final /* synthetic */ UserService a;
        final /* synthetic */ IHostBusiness.AuthorizeCallback b;

        a(UserService userService, IHostBusiness.AuthorizeCallback authorizeCallback) {
            IHostBusiness.AuthorizeCallback authorizeCallback2 = (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.wrapperContextForParams(authorizeCallback, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite");
            this.a = userService;
            this.b = authorizeCallback2;
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onAuthorized() {
            h a = this.a.user().a();
            a.setVcdAdversaryAuthorizeState(true, a.isVcdAdversaryRelationAuthorized());
            this.b.onAuthorized();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onDisauthorized() {
            this.b.onDisauthorized();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onInterrupted() {
            this.b.onInterrupted();
        }
    }

    @Override // com.bytedance.android.live.user.IUserService
    public void showVcdRelationshipGrant(FragmentActivity context, String content, String source, IHostBusiness.AuthorizeCallback callback) {
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(context, FragmentActivity.class, "com.byted.broadcast.lite");
        IHostBusiness.AuthorizeCallback authorizeCallback = (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.wrapperContextForParams(callback, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite");
        l.d(fragmentActivity, "context");
        l.d(content, "content");
        l.d(source, "source");
        l.d(authorizeCallback, "callback");
        ((IHostBusiness) ZeusTransformUtils.preCheckCast(e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite")).showVcdRelationshipGrant(fragmentActivity, content, source, (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.preCheckCast(new b(this, authorizeCallback), IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: UserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/module/UserService$showVcdRelationshipGrant$1", "Lcom/bytedance/android/livehostapi/business/IHostBusiness$AuthorizeCallback;", "onAuthorized", "", "onDisauthorized", "onInterrupted", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements IHostBusiness.AuthorizeCallback {
        final /* synthetic */ UserService a;
        final /* synthetic */ IHostBusiness.AuthorizeCallback b;

        b(UserService userService, IHostBusiness.AuthorizeCallback authorizeCallback) {
            IHostBusiness.AuthorizeCallback authorizeCallback2 = (IHostBusiness.AuthorizeCallback) ZeusTransformUtils.wrapperContextForParams(authorizeCallback, IHostBusiness.AuthorizeCallback.class, "com.byted.broadcast.lite");
            this.a = userService;
            this.b = authorizeCallback2;
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onAuthorized() {
            h a = this.a.user().a();
            a.setVcdAdversaryAuthorizeState(a.isVcdAdversaryContentAuthorized(), true);
            this.b.onAuthorized();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onDisauthorized() {
            this.b.onDisauthorized();
        }

        @Override // com.bytedance.android.livehostapi.business.IHostBusiness.AuthorizeCallback
        public void onInterrupted() {
            this.b.onInterrupted();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0331 A[Catch: Exception -> 0x0451, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02ef A[Catch: Exception -> 0x0451, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x025f A[Catch: Exception -> 0x0451, TRY_ENTER, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x009e A[Catch: Exception -> 0x0456, TRY_ENTER, TryCatch #1 {Exception -> 0x0456, blocks: (B:17:0x0077, B:22:0x00aa, B:129:0x009e), top: B:16:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009b A[Catch: Exception -> 0x0458, TRY_LEAVE, TryCatch #0 {Exception -> 0x0458, blocks: (B:131:0x008f, B:21:0x009b), top: B:130:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01c7 A[Catch: Exception -> 0x0451, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0202 A[Catch: Exception -> 0x0451, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x020b A[Catch: Exception -> 0x0451, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x022c A[Catch: Exception -> 0x0451, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b1 A[Catch: Exception -> 0x0451, LOOP:0: B:61:0x02ab->B:63:0x02b1, LOOP_END, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0384 A[Catch: Exception -> 0x0451, TryCatch #3 {Exception -> 0x0451, blocks: (B:32:0x0154, B:34:0x0170, B:37:0x0179, B:39:0x01c7, B:41:0x01da, B:43:0x01ef, B:44:0x01fe, B:46:0x0202, B:47:0x0207, B:49:0x020b, B:50:0x0210, B:52:0x022c, B:53:0x0231, B:57:0x027e, B:60:0x02a0, B:61:0x02ab, B:63:0x02b1, B:65:0x02d1, B:68:0x030e, B:71:0x034f, B:74:0x035b, B:75:0x037e, B:77:0x0384, B:79:0x0398, B:82:0x039e, B:84:0x03a6, B:86:0x03aa, B:89:0x03b6, B:92:0x040f, B:95:0x0426, B:98:0x0440, B:105:0x0331, B:109:0x02ef, B:114:0x025f), top: B:31:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x043d  */
    @Override // com.bytedance.android.live.user.IUserService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.fragment.app.DialogFragment showLynxProfileDialog(android.content.Context r30, com.bytedance.android.livesdkapi.depend.model.live.Room r31, java.lang.String r32, com.bytedance.android.livesdk.chatroom.event.UserProfileEvent r33, int r34, boolean r35, java.util.Map<java.lang.String, java.lang.String> r36) {
        /*
            Method dump skipped, instructions count: 1150
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.module.UserService.showLynxProfileDialog(android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.Room, java.lang.String, com.bytedance.android.livesdk.chatroom.event.UserProfileEvent, int, boolean, java.util.Map):androidx.fragment.app.DialogFragment");
    }
}
