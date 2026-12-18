package com.bytedance.android.livesdk.authorize;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.TypeDelegationPrefs;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IOneKeyAuth;
import com.bytedance.android.livesdk.chatroom.model.GuideBarResponseItem;
import com.bytedance.android.livesdk.chatroom.model.GuideBarThresholdConfig;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.auth.IAuthDialogCallback;
import com.bytedance.android.livesdkapi.auth.IAuthGuideService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.functions.Consumer;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.x;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: NewAuthGuideManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u000e\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:J\u001e\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050<2\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0002J\"\u0010>\u001a\u0002082\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010DJ,\u0010E\u001a\u0002082\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010D2\b\b\u0002\u0010F\u001a\u000208J\"\u0010G\u001a\u0002082\u0006\u0010?\u001a\u00020@2\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010H\u001a\u0004\u0018\u00010:J\"\u0010I\u001a\u0002082\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010B2\b\u0010H\u001a\u0004\u0018\u00010:J\u0006\u0010J\u001a\u00020KJ\u0018\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0005H\u0002J\u001c\u0010P\u001a\u00020K2\b\u0010Q\u001a\u0004\u0018\u00010R2\b\u0010S\u001a\u0004\u0018\u00010TH\u0002J\u0018\u0010U\u001a\u0002082\u0006\u0010M\u001a\u00020N2\u0006\u0010V\u001a\u00020WH\u0002J$\u0010X\u001a\u00020K2\u0006\u0010M\u001a\u00020N2\b\u0010Y\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010:H\u0002J*\u0010Z\u001a\u00020[2\u0006\u0010M\u001a\u00020N2\b\u0010\\u001a\u0004\u0018\u00010\u00052\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u000208H\u0016J\u001a\u0010`\u001a\u00020K2\u0006\u0010M\u001a\u00020N2\b\u0010H\u001a\u0004\u0018\u00010:H\u0002J\u001a\u0010a\u001a\u0002082\u0006\u0010M\u001a\u00020N2\b\u0010H\u001a\u0004\u0018\u00010:H\u0002J\"\u0010b\u001a\u00020K2\u0006\u0010M\u001a\u00020N2\b\u0010H\u001a\u0004\u0018\u00010:2\u0006\u0010c\u001a\u00020\u0005H\u0002J\u0014\u0010d\u001a\u0004\u0018\u00010e2\b\u0010=\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u0014R+\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\fR+\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0016\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R+\u0010#\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u000e\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u0014R+\u0010'\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0016\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010\u0014R+\u0010+\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u000e\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u0014R+\u0010/\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010\u0016\u001a\u0004\b0\u0010\u0012\"\u0004\b1\u0010\u0014R+\u00103\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010\u000e\u001a\u0004\b4\u0010\u0012\"\u0004\b5\u0010\u0014¨\u0006f"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/NewAuthGuideManager;", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "Lcom/bytedance/android/livesdkapi/auth/IAuthGuideService;", "()V", "TAG", "", "<set-?>", "", "firstInTime", "getFirstInTime", "()J", "setFirstInTime", "(J)V", "firstInTime$delegate", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefKey;", "", "jumpDyBuyDialogTodayShowCnt", "getJumpDyBuyDialogTodayShowCnt", "()I", "setJumpDyBuyDialogTodayShowCnt", "(I)V", "jumpDyBuyDialogTodayShowCnt$delegate", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefDailyKey;", "jumpDyBuyDialogTotalShowCnt", "getJumpDyBuyDialogTotalShowCnt", "setJumpDyBuyDialogTotalShowCnt", "jumpDyBuyDialogTotalShowCnt$delegate", "lastShowTs", "getLastShowTs", "setLastShowTs", "lastShowTs$delegate", "silentAuthDialogTodayShowCnt", "getSilentAuthDialogTodayShowCnt", "setSilentAuthDialogTodayShowCnt", "silentAuthDialogTodayShowCnt$delegate", "silentAuthDialogTotalShowCnt", "getSilentAuthDialogTotalShowCnt", "setSilentAuthDialogTotalShowCnt", "silentAuthDialogTotalShowCnt$delegate", "todayShowCnt", "getTodayShowCnt", "setTodayShowCnt", "todayShowCnt$delegate", "totalShowCnt", "getTotalShowCnt", "setTotalShowCnt", "totalShowCnt$delegate", "trustAuthDialogTodayShowCnt", "getTrustAuthDialogTodayShowCnt", "setTrustAuthDialogTodayShowCnt", "trustAuthDialogTodayShowCnt$delegate", "trustAuthDialogTotalShowCnt", "getTrustAuthDialogTotalShowCnt", "setTrustAuthDialogTotalShowCnt", "trustAuthDialogTotalShowCnt$delegate", "canShowTrustAuthDialog", "", "config", "Lcom/bytedance/android/livesdk/chatroom/model/GuideBarThresholdConfig;", "getUrlParams", "", IHostAction.BUNDLE_URL, "handleCouponOauthGuideConfig", "widget", "Lcom/bytedance/ies/sdk/widgets/LiveWidget;", "guideItem", "Lcom/bytedance/android/livesdk/chatroom/model/GuideBarResponseItem;", "enterRequestJson", "Lorg/json/JSONObject;", "handleCouponSilentOauthGuideConfig", "hasGoldCount", "handleGuideBarConfig", "jumpDyDialogConfig", "handleSilentOauthGuideBarConfig", "increaseTrustAuthDialogShowCount", "", "jumpToDy", "context", "Landroid/content/Context;", "deepLinkUrl", "listenForAuthDialogLife", "dialog", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "queryIsInstalledByScheme", "intent", "Landroid/content/Intent;", "requestLogin", "toastText", "showAuthGuideDialog", "Landroid/app/Dialog;", "encryptedPhoneNumber", "callback", "Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "needHint", "showDefaultAuthDialog", "showGuideDialog", "showJumpDyDialog", "from", "stringToURL", "Ljava/net/URL;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewAuthGuideManager extends av implements IAuthGuideService {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "todayShowCnt", "getTodayShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "totalShowCnt", "getTotalShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "lastShowTs", "getLastShowTs()J")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "firstInTime", "getFirstInTime()J")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "trustAuthDialogTodayShowCnt", "getTrustAuthDialogTodayShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "trustAuthDialogTotalShowCnt", "getTrustAuthDialogTotalShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "jumpDyBuyDialogTodayShowCnt", "getJumpDyBuyDialogTodayShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "jumpDyBuyDialogTotalShowCnt", "getJumpDyBuyDialogTotalShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "silentAuthDialogTodayShowCnt", "getSilentAuthDialogTodayShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite"), (kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new kotlin.jvm.internal.p(x.b(NewAuthGuideManager.class), "silentAuthDialogTotalShowCnt", "getSilentAuthDialogTotalShowCnt()I")), kotlin.c.h.class, "com.byted.broadcast.lite")};
    public static final NewAuthGuideManager b;
    private static final av.a c;
    private static final av.b d;
    private static final av.b e;
    private static final av.b f;
    private static final av.a g;
    private static final av.b h;
    private static final av.a i;
    private static final av.b j;
    private static final av.a k;
    private static final av.b l;

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        c.a(this, a[0], Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j2) {
        e.a(this, a[2], Long.valueOf(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i2) {
        d.a(this, a[1], Integer.valueOf(i2));
    }

    private final void b(long j2) {
        glide.a(this, a[3], Long.valueOf(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int c() {
        return ((Number) ZeusTransformUtils.preCheckCast(c.a(this, a[0]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final void c(int i2) {
        g.a(this, a[4], Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int d() {
        return ((Number) ZeusTransformUtils.preCheckCast(d.a(this, a[1]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final void d(int i2) {
        h.a(this, a[5], Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long e() {
        return ((Number) ZeusTransformUtils.preCheckCast(e.a(this, a[2]), Number.class, "com.byted.broadcast.lite")).longValue();
    }

    private final void e(int i2) {
        i.a(this, a[6], Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long f() {
        return ((Number) ZeusTransformUtils.preCheckCast(glide.a(this, a[3]), Number.class, "com.byted.broadcast.lite")).longValue();
    }

    private final void f(int i2) {
        j.a(this, a[7], Integer.valueOf(i2));
    }

    private final int g() {
        return ((Number) ZeusTransformUtils.preCheckCast(g.a(this, a[4]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(int i2) {
        k.a(this, a[8], Integer.valueOf(i2));
    }

    private final int h() {
        return ((Number) ZeusTransformUtils.preCheckCast(h.a(this, a[5]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(int i2) {
        l.a(this, a[9], Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int i() {
        return ((Number) ZeusTransformUtils.preCheckCast(i.a(this, a[6]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int j() {
        return ((Number) ZeusTransformUtils.preCheckCast(j.a(this, a[7]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int k() {
        return ((Number) ZeusTransformUtils.preCheckCast(k.a(this, a[8]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int l() {
        return ((Number) ZeusTransformUtils.preCheckCast(l.a(this, a[9]), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"checkCanShow", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends kotlin.jvm.internal.m implements Function0<Boolean> {
        final /* synthetic */ GuideBarThresholdConfig a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(GuideBarThresholdConfig guideBarThresholdConfig) {
            super(0);
            this.a = guideBarThresholdConfig;
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            return !((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() && this.a.getEnterRoomWaitSecond() > 0 && NewAuthGuideManager.b.c() < this.a.getDailyShowLimit() && NewAuthGuideManager.b.d() < this.a.getTotalShowLimit() && (System.currentTimeMillis() - NewAuthGuideManager.b.e()) / 1000 > this.a.getMinShowInterval() && (System.currentTimeMillis() - NewAuthGuideManager.b.f()) / 1000 > this.a.getNewUserProtectionSecond();
        }
    }

    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Boolean> {
        final /* synthetic */ a a;
        final /* synthetic */ LiveWidget b;
        final /* synthetic */ GuideBarThresholdConfig c;

        b(a aVar, LiveWidget liveWidget, GuideBarThresholdConfig guideBarThresholdConfig) {
            this.a = aVar;
            this.b = liveWidget;
            this.c = guideBarThresholdConfig;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (this.a.a()) {
                NewAuthGuideManager newAuthGuideManager = NewAuthGuideManager.b;
                Context context = this.b.context;
                kotlin.jvm.internal.l.b(context, "widget.context");
                if (NewAuthGuideManager.a(newAuthGuideManager, context, this.c)) {
                    NewAuthGuideManager newAuthGuideManager2 = NewAuthGuideManager.b;
                    newAuthGuideManager2.a(newAuthGuideManager2.c() + 1);
                    NewAuthGuideManager newAuthGuideManager3 = NewAuthGuideManager.b;
                    newAuthGuideManager3.b(newAuthGuideManager3.d() + 1);
                    NewAuthGuideManager.b.a(System.currentTimeMillis());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"checkCanShow", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends kotlin.jvm.internal.m implements Function0<Boolean> {
        final /* synthetic */ GuideBarThresholdConfig a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(GuideBarThresholdConfig guideBarThresholdConfig) {
            super(0);
            this.a = guideBarThresholdConfig;
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            return !((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() && NewAuthGuideManager.b.k() < this.a.getDailyShowLimit() && NewAuthGuideManager.b.l() < this.a.getTotalShowLimit() && this.a.getEnterRoomWaitSecond() >= 0;
        }
    }

    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Boolean> {
        final /* synthetic */ c a;
        final /* synthetic */ SilentAuthGuideDialog b;

        d(c cVar, SilentAuthGuideDialog silentAuthGuideDialog) {
            this.a = cVar;
            this.b = silentAuthGuideDialog;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (this.a.a()) {
                this.b.show();
                NewAuthGuideManager newAuthGuideManager = NewAuthGuideManager.b;
                newAuthGuideManager.g(newAuthGuideManager.k() + 1);
                NewAuthGuideManager newAuthGuideManager2 = NewAuthGuideManager.b;
                newAuthGuideManager2.h(newAuthGuideManager2.l() + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<com.bytedance.android.live.base.model.user.h> {
        public static final h a = new h();

        h() {
        }

        public final void a(com.bytedance.android.live.base.model.user.h hVar) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Throwable> {
        final /* synthetic */ Context a;
        final /* synthetic */ GuideBarThresholdConfig b;

        i(Context context, GuideBarThresholdConfig guideBarThresholdConfig) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.b = guideBarThresholdConfig;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            NewAuthGuideManager.a(NewAuthGuideManager.b, this.a, this.b, "cancel_authorization");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "hasConfirmDialog", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements CallbackWrapper<Boolean> {
        final /* synthetic */ Context a;

        k(Context context) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        public /* synthetic */ void invoke(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            com.bytedance.android.live.core.b_.a.c("NewAuthGuide", "showGuideDialog hasConfirm:" + bool);
            kotlin.jvm.internal.l.b(bool, "hasConfirmDialog");
            if (bool.booleanValue()) {
                NewAuthGuideManager.a(NewAuthGuideManager.b, this.a, (String) null, (GuideBarThresholdConfig) null);
            } else {
                NewAuthGuideManager.b(NewAuthGuideManager.b, this.a, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"checkCanShow", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends kotlin.jvm.internal.m implements Function0<Boolean> {
        final /* synthetic */ GuideBarThresholdConfig a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(GuideBarThresholdConfig guideBarThresholdConfig) {
            super(0);
            this.a = guideBarThresholdConfig;
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            return !((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() && NewAuthGuideManager.b.i() < this.a.getDailyShowLimit() && NewAuthGuideManager.b.j() < this.a.getTotalShowLimit();
        }
    }

    private NewAuthGuideManager() {
        super((String) null, (Function0) null, 2, (kotlin.jvm.internal.g) null);
    }

    public static final /* synthetic */ void a(NewAuthGuideManager newAuthGuideManager, Context context, GuideBarThresholdConfig guideBarThresholdConfig, String str) {
        newAuthGuideManager.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), guideBarThresholdConfig, str);
    }

    public static final /* synthetic */ void a(NewAuthGuideManager newAuthGuideManager, Context context, String str) {
        newAuthGuideManager.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str);
    }

    public static final /* synthetic */ void a(NewAuthGuideManager newAuthGuideManager, Context context, String str, GuideBarThresholdConfig guideBarThresholdConfig) {
        newAuthGuideManager.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, guideBarThresholdConfig);
    }

    public static final /* synthetic */ boolean a(NewAuthGuideManager newAuthGuideManager, Context context, GuideBarThresholdConfig guideBarThresholdConfig) {
        return newAuthGuideManager.a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), guideBarThresholdConfig);
    }

    public static final /* synthetic */ void b(NewAuthGuideManager newAuthGuideManager, Context context, GuideBarThresholdConfig guideBarThresholdConfig) {
        newAuthGuideManager.b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), guideBarThresholdConfig);
    }

    static {
        NewAuthGuideManager newAuthGuideManager = new NewAuthGuideManager();
        b = newAuthGuideManager;
        c = new av.a(newAuthGuideManager, "new_auth_guide_today_show_cnt", 0);
        d = new av.b(newAuthGuideManager, "new_auth_guide_total_show_cnt", 0);
        e = new av.b(newAuthGuideManager, "new_auth_guide_last_show_ts", 0L);
        f = new av.b(newAuthGuideManager, "new_auth_guide_first_app_in", 0L);
        g = new av.a(newAuthGuideManager, "trust_auth_guide_today_show_cnt", 0);
        h = new av.b(newAuthGuideManager, "trust_auth_guide_total_show_cnt", 0);
        i = new av.a(newAuthGuideManager, "jump_dy_buy_guide_today_show_cnt", 0);
        j = new av.b(newAuthGuideManager, "jump_dy_buy_guide_total_show_cnt", 0);
        k = new av.a(newAuthGuideManager, "silent_auth_guide_today_show_cnt", 0);
        l = new av.b(newAuthGuideManager, "silent_auth_total_show_cnt", 0);
        com.bytedance.android.live.m.e.a((Class<IService>) IAuthGuideService.class, (IService) ZeusTransformUtils.preCheckCast(newAuthGuideManager, IService.class, "com.byted.broadcast.lite"));
    }

    public final boolean a(LiveWidget liveWidget, GuideBarThresholdConfig guideBarThresholdConfig, GuideBarThresholdConfig guideBarThresholdConfig2) {
        kotlin.jvm.internal.l.d(liveWidget, "widget");
        com.bytedance.android.live.core.b_.a.c("NewAuthGuide", "handleGuideBar " + guideBarThresholdConfig);
        if (f() == 0) {
            b(System.currentTimeMillis());
        }
        com.bytedance.android.live.core.setting.n.a(LiveConfigSettingKeys.INTERNAL_AUTH_USE_NEW, String.valueOf(guideBarThresholdConfig != null));
        if (guideBarThresholdConfig == null) {
            return false;
        }
        a aVar = new a(guideBarThresholdConfig);
        if (!aVar.a()) {
            return true;
        }
        Observable delay = Observable.just(true).delay(guideBarThresholdConfig.getEnterRoomWaitSecond(), TimeUnit.SECONDS);
        kotlin.jvm.internal.l.b(delay, "Observable.just(true).de…Second, TimeUnit.SECONDS)");
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.k.b(delay).as((ObservableConverter) ZeusTransformUtils.preCheckCast(liveWidget.autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(aVar, liveWidget, guideBarThresholdConfig2), Consumer.class, "com.byted.broadcast.lite"));
        return true;
    }

    private final boolean a(Context context, GuideBarThresholdConfig guideBarThresholdConfig) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        boolean z = false;
        if (NewAuthConfirmDialog.a.a()) {
            return false;
        }
        IHostTokenInjectionAuthWrapper injectAccount = TTLiveSDK.hostService().injectAccount();
        try {
            z = ZeusTransformUtils.instanceOf(injectAccount, IOneKeyAuth.class);
        } catch (Throwable unused) {
        }
        if (!z) {
            b(context2, guideBarThresholdConfig);
            return true;
        }
        if (injectAccount == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livehostapi.platform.IOneKeyAuth");
        }
        ((IOneKeyAuth) ZeusTransformUtils.preCheckCast(injectAccount, IOneKeyAuth.class, "com.byted.broadcast.lite")).checkAuthFlowHasDialog((CallbackWrapper) ZeusTransformUtils.preCheckCast(new k(context2), CallbackWrapper.class, "com.byted.broadcast.lite"));
        return true;
    }

    private final void b(Context context, GuideBarThresholdConfig guideBarThresholdConfig) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.b_.a.c("NewAuthGuide", "showDefaultAuthDialog");
        LoginParams build = LoginParams.a().setSource("guide").build();
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(LoginParams.class);
        if (!ZeusTransformUtils.instanceOf(a2, s.class)) {
            a2 = null;
        }
        s sVar = (s) ZeusTransformUtils.preCheckCast(a2, s.class, "com.byted.broadcast.lite");
        if (sVar != null) {
            sVar.a(build);
        }
        showAuthGuideDialog(context2, null, (IAuthDialogCallback) ZeusTransformUtils.preCheckCast(new j(context2, guideBarThresholdConfig), IAuthDialogCallback.class, "com.byted.broadcast.lite"), false);
    }

    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/authorize/NewAuthGuideManager$showDefaultAuthDialog$1", "Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "onCancel", "", "onConfirm", "onExtraButtonClicked", "buttonTag", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements IAuthDialogCallback {
        final /* synthetic */ Context a;
        final /* synthetic */ GuideBarThresholdConfig b;

        public void onExtraButtonClicked(String buttonTag) {
            kotlin.jvm.internal.l.d(buttonTag, "buttonTag");
        }

        j(Context context, GuideBarThresholdConfig guideBarThresholdConfig) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.b = guideBarThresholdConfig;
        }

        public void onConfirm() {
            NewAuthGuideManager.a(NewAuthGuideManager.b, this.a, (String) null, this.b);
        }

        public void onCancel() {
            NewAuthGuideManager.a(NewAuthGuideManager.b, this.a, this.b, "close_guide");
        }
    }

    private final void a(Context context, String str, GuideBarThresholdConfig guideBarThresholdConfig) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (user.d()) {
            return;
        }
        user.a(context2, LoginParams.a().setFromType(-1).setSource("guide").build()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(h.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new i(context2, guideBarThresholdConfig), Consumer.class, "com.byted.broadcast.lite"));
    }

    public Dialog showAuthGuideDialog(Context context, String encryptedPhoneNumber, IAuthDialogCallback callback, boolean needHint) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IAuthDialogCallback iAuthDialogCallback = (IAuthDialogCallback) ZeusTransformUtils.wrapperContextForParams(callback, IAuthDialogCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(iAuthDialogCallback, "callback");
        NewAuthConfirmDialog newAuthConfirmDialog = new NewAuthConfirmDialog(context2, encryptedPhoneNumber, iAuthDialogCallback, needHint);
        newAuthConfirmDialog.show();
        return (Dialog) ZeusTransformUtils.preCheckCast(newAuthConfirmDialog, Dialog.class, "com.byted.broadcast.lite");
    }

    public final boolean a(GuideBarThresholdConfig guideBarThresholdConfig) {
        kotlin.jvm.internal.l.d(guideBarThresholdConfig, "config");
        return !((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d() && guideBarThresholdConfig.getEnterRoomWaitSecond() > 0 && g() < guideBarThresholdConfig.getDailyShowLimit() && h() < guideBarThresholdConfig.getTotalShowLimit();
    }

    public final void b() {
        c(g() + 1);
        d(h() + 1);
    }

    private final void a(Context context, GuideBarThresholdConfig guideBarThresholdConfig, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        IEnterConfigManager.a a3 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
        String j2 = a3 != null ? a3.j() : null;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(j2, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || charSequence.length() == 0) || guideBarThresholdConfig == null || !new l(guideBarThresholdConfig).a()) {
            return;
        }
        IService a4 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a4, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            kotlin.jvm.internal.l.b(currentRoom, "ServiceManager.getServic…va).currentRoom ?: return");
            if (kotlin.jvm.internal.l.a(String.valueOf(currentRoom.getId()), (kotlin.e.n.b(j2, "snssdk2329", false, 2, (Object) null) || kotlin.e.n.b(j2, "snssdk1128", false, 2, (Object) null)) ? String.valueOf(a(j2).get(DefaultLivePlayerActivity.ROOM_ID)) : "")) {
                al a5 = new al.a(context2, 2).c(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_center_notice_layout, "layout", "ttlive_dialog_room_center_notice_layout")).a(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_dialog_douyin_icon_top_view, "drawable", "ttlive_dialog_douyin_icon_top_view")), (View.OnClickListener) null).a(true).b(true).d(ZeusTransformUtils.mapRes(R.string.ttlive_trust_auth_dialog_title, "string", "ttlive_trust_auth_dialog_title")).e(ZeusTransformUtils.mapRes(R.string.ttlive_jump_dy_dialog_content, "string", "ttlive_jump_dy_dialog_content")).a(ZeusTransformUtils.mapRes(R.string.ttlive_jump_dy_dialog_buy_directly, "string", "ttlive_jump_dy_dialog_buy_directly"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new m(context2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b(ZeusTransformUtils.mapRes(R.string.ttlive_jump_dy_dialog_buy_to_dy, "string", "ttlive_jump_dy_dialog_buy_to_dy"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new n(context2, j2), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f(17).a();
                if (a5 != null) {
                    a5.show();
                }
                e(i() + 1);
                f(j() + 1);
                Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                map.put("show_reason", str);
                map.put("action_type", "show");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_goto_aweme_popup_show", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m implements DialogInterface.OnClickListener {
        final /* synthetic */ Context a;

        m(Context context) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            NewAuthGuideManager.a(NewAuthGuideManager.b, this.a, (String) null, (GuideBarThresholdConfig) null);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("button_type", "direct_buy");
            map.put("action_type", "click");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_goto_aweme_popup_click", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n implements DialogInterface.OnClickListener {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;

        n(Context context, String str) {
            this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            this.b = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            NewAuthGuideManager.a(NewAuthGuideManager.b, this.a, this.b);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("button_type", "goto_aweme");
            map.put("action_type", "click");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_goto_aweme_popup_click", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
            dialogInterface2.dismiss();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0101, code lost:
    
        r8 = r10.substring(0, r11);
        kotlin.jvm.internal.l.c(r8, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        r8 = java.net.URLDecoder.decode(r8, "UTF-8");
        kotlin.jvm.internal.l.b(r8, "URLDecoder.decode(pair.substring(0, idx), \"UTF-8\")");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0111, code lost:
    
        if (r10 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0113, code lost:
    
        r10 = r10.substring(r14);
        kotlin.jvm.internal.l.c(r10, "(this as java.lang.String).substring(startIndex)");
        r10 = java.net.URLDecoder.decode(r10, "UTF-8");
        kotlin.jvm.internal.l.b(r10, "URLDecoder.decode(pair.s…string(idx + 1), \"UTF-8\")");
        r1.put(r8, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x012c, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type java.lang.String");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.Map<java.lang.String, java.lang.String> a(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.NewAuthGuideManager.a(java.lang.String):java.util.Map");
    }

    private final URL b(String str) {
        if (str == null) {
            return null;
        }
        if ((((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) || !kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("://", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder("http");
            String substring = str.substring(kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "://", 0, false, 6, (Object) null));
            kotlin.jvm.internal.l.c(substring, "(this as java.lang.String).substring(startIndex)");
            sb.append(substring);
            return new URL(sb.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private final void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri parse = Uri.parse(str);
        kotlin.jvm.internal.l.b(parse, "Uri.parse(deepLinkUrl)");
        intent.setData(parse);
        intent.addFlags(268435456);
        if (a(context2, intent)) {
            try {
                ZeusTransformUtils.startActivity(context2, intent, "com.byted.broadcast.lite");
            } catch (Throwable unused) {
            }
        } else {
            com.bytedance.android.uicomponent.c.b.a.a(context2, "未安装抖音，暂无法支持调起", 0, true);
        }
    }

    private final boolean a(Context context, Intent intent) {
        try {
            PackageManager packageManager = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getPackageManager();
            kotlin.jvm.internal.l.b(packageManager, "context.packageManager");
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            kotlin.jvm.internal.l.b(queryIntentActivities, "m.queryIntentActivities(…nager.MATCH_DEFAULT_ONLY)");
            if (queryIntentActivities != null) {
                return ((Collection) ZeusTransformUtils.preCheckCast(queryIntentActivities, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        if (r8 == 1) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.bytedance.ies.sdk.widgets.LiveWidget r5, com.bytedance.android.livesdk.chatroom.model.GuideBarResponseItem r6, org.json.JSONObject r7, boolean r8) {
        /*
            r4 = this;
            java.lang.String r0 = "widget"
            kotlin.jvm.internal.l.d(r5, r0)
            r0 = 0
            if (r6 == 0) goto L7b
            if (r7 != 0) goto Lf
            if (r8 != 0) goto Lf
            goto L7b
        Lf:
            com.bytedance.android.live.saas.middleware.applog.IAppLog r8 = com.bytedance.android.live.saas.middleware.BDLiveSdk.appLog()
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 1
            if (r8 == 0) goto L20
            boolean r8 = r8.isTob()
            if (r8 != 0) goto L20
        L1e:
            r0 = 1
            goto L5b
        L20:
            java.lang.Class<com.bytedance.android.live.room.m> r8 = com.bytedance.android.live.room.m.class
            com.bytedance.android.live.base.IService r8 = com.bytedance.android.live.m.e.a(r8)
            java.lang.Class<com.bytedance.android.live.room.m> r3 = com.bytedance.android.live.room.m.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r3, r1)
            com.bytedance.android.live.room.m r8 = (com.bytedance.android.live.room.m) r8
            if (r8 == 0) goto L41
            com.bytedance.android.live.room.IEnterConfigManager r8 = r8.getEnterConfigManager()
            if (r8 == 0) goto L41
            com.bytedance.android.live.room.c$a r8 = r8.a()
            if (r8 == 0) goto L41
            int r8 = r8.getQ()
            goto L42
        L41:
            r8 = -1
        L42:
            if (r8 == 0) goto L58
            if (r8 != r2) goto L47
            goto L58
        L47:
            com.bytedance.android.livesdk.chatroom.model.u r6 = r6.getI()
            if (r6 == 0) goto L1e
            java.lang.Boolean r6 = r6.getTobAuthHasPrivacyPolicy()
            if (r6 == 0) goto L1e
            boolean r0 = r6.booleanValue()
            goto L5b
        L58:
            if (r8 != r2) goto L5b
            goto L1e
        L5b:
            com.bytedance.android.livesdk.authorize.f r6 = new com.bytedance.android.livesdk.authorize.f
            android.content.Context r8 = r5.context
            java.lang.String r3 = "widget.context"
            kotlin.jvm.internal.l.b(r8, r3)
            r6.<init>(r8, r7, r0)
            com.bytedance.android.livesdk.authorize.k r7 = com.bytedance.android.livesdk.authorize.NewAuthGuideManager.b
            java.lang.Class<com.bytedance.android.livesdk.widget.CommonBottomDialog> r8 = com.bytedance.android.livesdk.widget.CommonBottomDialog.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r8, r1)
            com.bytedance.android.livesdk.widget.CommonBottomDialog r8 = (com.bytedance.android.livesdk.widget.CommonBottomDialog) r8
            com.bytedance.ies.sdk.widgets.a r5 = r5.dataCenter
            r7.a(r8, r5)
            r6.show()
            return r2
        L7b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.NewAuthGuideManager.a(com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.android.livesdk.chatroom.model.t, org.json.JSONObject, boolean):boolean");
    }

    public final boolean a(LiveWidget liveWidget, GuideBarResponseItem guideBarResponseItem, JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(liveWidget, "widget");
        if (guideBarResponseItem == null || jSONObject == null) {
            return false;
        }
        Context context = liveWidget.context;
        kotlin.jvm.internal.l.b(context, "widget.context");
        CouponAuthGuideDialog couponAuthGuideDialog = new CouponAuthGuideDialog(context, jSONObject);
        b.a((com.bytedance.android.livesdk.widget.CommonBottomDialog) ZeusTransformUtils.preCheckCast(couponAuthGuideDialog, com.bytedance.android.livesdk.widget.CommonBottomDialog.class, "com.byted.broadcast.lite"), liveWidget.dataCenter);
        couponAuthGuideDialog.show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onShow"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements DialogInterface.OnShowListener {
        final /* synthetic */ com.bytedance.ies.sdk.widgets.a a;

        f(com.bytedance.ies.sdk.widgets.a aVar) {
            this.a = aVar;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            this.a.a("data_tob_auth_show", true);
        }
    }

    private final void a(com.bytedance.android.livesdk.widget.CommonBottomDialog cVar, com.bytedance.ies.sdk.widgets.a aVar) {
        if (cVar == null || aVar == null) {
            return;
        }
        cVar.setOnShowListener((DialogInterface.OnShowListener) ZeusTransformUtils.preCheckCast(new f(aVar), DialogInterface.OnShowListener.class, "com.byted.broadcast.lite"));
        cVar.setOnDismissListener((DialogInterface.OnDismissListener) ZeusTransformUtils.preCheckCast(new g(aVar), DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onDismiss"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements DialogInterface.OnDismissListener {
        final /* synthetic */ com.bytedance.ies.sdk.widgets.a a;

        g(com.bytedance.ies.sdk.widgets.a aVar) {
            this.a = aVar;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.a.a("data_tob_auth_show", false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        if (r3 == 1) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.bytedance.ies.sdk.widgets.LiveWidget r9, com.bytedance.android.livesdk.chatroom.model.GuideBarResponseItem r10, com.bytedance.android.livesdk.chatroom.model.GuideBarThresholdConfig r11) {
        /*
            r8 = this;
            java.lang.String r0 = "widget"
            kotlin.jvm.internal.l.d(r9, r0)
            r0 = 0
            if (r10 != 0) goto La
            return r0
        La:
            com.bytedance.android.livesdk.chatroom.model.u r1 = r10.getI()
            if (r1 == 0) goto Lf7
            com.bytedance.android.livesdk.authorize.k$c r2 = new com.bytedance.android.livesdk.authorize.k$c
            r2.<init>(r1)
            boolean r3 = r2.a()
            if (r3 != 0) goto L1c
            return r0
        L1c:
            com.bytedance.android.live.saas.middleware.applog.IAppLog r3 = com.bytedance.android.live.saas.middleware.BDLiveSdk.appLog()
            java.lang.String r4 = "com.byted.broadcast.lite"
            r5 = 1
            if (r3 == 0) goto L2d
            boolean r3 = r3.isTob()
            if (r3 != 0) goto L2d
        L2b:
            r0 = 1
            goto L68
        L2d:
            java.lang.Class<com.bytedance.android.live.room.m> r3 = com.bytedance.android.live.room.m.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.m.e.a(r3)
            java.lang.Class<com.bytedance.android.live.room.m> r6 = com.bytedance.android.live.room.m.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r6, r4)
            com.bytedance.android.live.room.m r3 = (com.bytedance.android.live.room.m) r3
            if (r3 == 0) goto L4e
            com.bytedance.android.live.room.IEnterConfigManager r3 = r3.getEnterConfigManager()
            if (r3 == 0) goto L4e
            com.bytedance.android.live.room.c$a r3 = r3.a()
            if (r3 == 0) goto L4e
            int r3 = r3.getQ()
            goto L4f
        L4e:
            r3 = -1
        L4f:
            if (r3 == 0) goto L65
            if (r3 != r5) goto L54
            goto L65
        L54:
            com.bytedance.android.livesdk.chatroom.model.u r0 = r10.getI()
            if (r0 == 0) goto L2b
            java.lang.Boolean r0 = r0.getTobAuthHasPrivacyPolicy()
            if (r0 == 0) goto L2b
            boolean r0 = r0.booleanValue()
            goto L68
        L65:
            if (r3 != r5) goto L68
            goto L2b
        L68:
            com.bytedance.android.livesdk.authorize.o r3 = new com.bytedance.android.livesdk.authorize.o
            android.content.Context r6 = r9.context
            java.lang.String r7 = "widget.context"
            kotlin.jvm.internal.l.b(r6, r7)
            com.bytedance.android.livesdk.authorize.k$e r7 = new com.bytedance.android.livesdk.authorize.k$e
            r7.<init>(r9, r11)
            java.lang.Class<com.bytedance.android.livesdkapi.auth.IAuthDialogCallback> r11 = com.bytedance.android.livesdkapi.auth.IAuthDialogCallback.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r11, r4)
            com.bytedance.android.livesdkapi.auth.IAuthDialogCallback r11 = (com.bytedance.android.livesdkapi.auth.IAuthDialogCallback) r11
            com.bytedance.android.livesdk.chatroom.model.g r10 = r10.getJ()
            r3.<init>(r6, r11, r10, r0)
            com.bytedance.android.livesdk.authorize.k r10 = com.bytedance.android.livesdk.authorize.NewAuthGuideManager.b
            java.lang.Class<com.bytedance.android.livesdk.widget.CommonBottomDialog> r11 = com.bytedance.android.livesdk.widget.CommonBottomDialog.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r11, r4)
            com.bytedance.android.livesdk.widget.CommonBottomDialog r11 = (com.bytedance.android.livesdk.widget.CommonBottomDialog) r11
            com.bytedance.ies.sdk.widgets.a r0 = r9.dataCenter
            r10.a(r11, r0)
            long r10 = r1.getEnterRoomWaitSecond()
            r6 = 0
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 != 0) goto Lb3
            r3.show()
            int r9 = r8.k()
            int r9 = r9 + r5
            r8.g(r9)
            int r9 = r8.l()
            int r9 = r9 + r5
            r8.h(r9)
            goto Lf6
        Lb3:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r5)
            io.reactivex.Observable r10 = io.reactivex.Observable.just(r10)
            long r0 = r1.getEnterRoomWaitSecond()
            java.util.concurrent.TimeUnit r11 = java.util.concurrent.TimeUnit.SECONDS
            io.reactivex.Observable r10 = r10.delay(r0, r11)
            java.lang.String r11 = "Observable.just(true).de…Second, TimeUnit.SECONDS)"
            kotlin.jvm.internal.l.b(r10, r11)
            io.reactivex.Observable r10 = com.bytedance.android.live.core.rxutils.k.b(r10)
            com.bytedance.android.live.core.rxutils.autodispose.f r9 = r9.autoDispose()
            java.lang.Class<io.reactivex.ObservableConverter> r11 = io.reactivex.ObservableConverter.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r11, r4)
            io.reactivex.ObservableConverter r9 = (io.reactivex.ObservableConverter) r9
            java.lang.Object r9 = r10.as(r9)
            java.lang.Class<com.bytedance.android.live.core.rxutils.autodispose.y> r10 = com.bytedance.android.live.core.rxutils.autodispose.y.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r10, r4)
            com.bytedance.android.live.core.rxutils.autodispose.y r9 = (com.bytedance.android.live.core.rxutils.autodispose.y) r9
            com.bytedance.android.livesdk.authorize.k$d r10 = new com.bytedance.android.livesdk.authorize.k$d
            r10.<init>(r2, r3)
            java.lang.Class<io.reactivex.functions.Consumer> r11 = io.reactivex.functions.Consumer.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r11, r4)
            io.reactivex.functions.Consumer r10 = (io.reactivex.functions.Consumer) r10
            r9.a(r10)
        Lf6:
            return r5
        Lf7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.authorize.NewAuthGuideManager.a(com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.android.livesdk.chatroom.model.t, com.bytedance.android.livesdk.chatroom.model.u):boolean");
    }

    /* compiled from: NewAuthGuideManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/authorize/NewAuthGuideManager$handleSilentOauthGuideBarConfig$silentAuthGuideDialog$1", "Lcom/bytedance/android/livesdkapi/auth/IAuthDialogCallback;", "onCancel", "", "onConfirm", "onExtraButtonClicked", "buttonTag", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.authorize.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements IAuthDialogCallback {
        final /* synthetic */ LiveWidget a;
        final /* synthetic */ GuideBarThresholdConfig b;

        public void onConfirm() {
        }

        public void onExtraButtonClicked(String buttonTag) {
            kotlin.jvm.internal.l.d(buttonTag, "buttonTag");
        }

        e(LiveWidget liveWidget, GuideBarThresholdConfig guideBarThresholdConfig) {
            this.a = liveWidget;
            this.b = guideBarThresholdConfig;
        }

        public void onCancel() {
            Context context = this.a.context;
            if (context != null) {
                NewAuthGuideManager.a(NewAuthGuideManager.b, context, this.b, "close_silent_auth_guide");
            }
        }
    }
}
