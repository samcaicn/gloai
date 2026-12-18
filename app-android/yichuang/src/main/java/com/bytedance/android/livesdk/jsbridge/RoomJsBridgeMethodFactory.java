package com.bytedance.android.livesdk.jsbridge;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.livesdk.jsbridge.methods.ChooseCategoryMethod;
import com.bytedance.android.livesdk.jsbridge.methods.EndLiveLocationModuleMethod;
import com.bytedance.android.livesdk.jsbridge.methods.FansGroupChatMethod;
import com.bytedance.android.livesdk.jsbridge.methods.FetchClipBoardMethod;
import com.bytedance.android.livesdk.jsbridge.methods.FinishLottieAnimationMethod;
import com.bytedance.android.livesdk.jsbridge.methods.GetCSJLibraInfoMethod;
import com.bytedance.android.livesdk.jsbridge.methods.GetRetainConsultSizeMethod;
import com.bytedance.android.livesdk.jsbridge.methods.ImageToastMethod;
import com.bytedance.android.livesdk.jsbridge.methods.LiveCommerceSaveDraftMethod;
import com.bytedance.android.livesdk.jsbridge.methods.LottieAnimationMethod;
import com.bytedance.android.livesdk.jsbridge.methods.MagicGestureActivityMethod;
import com.bytedance.android.livesdk.jsbridge.methods.MessageBoxUpdateUnreadCountMethod;
import com.bytedance.android.livesdk.jsbridge.methods.OpenProductListMethod;
import com.bytedance.android.livesdk.jsbridge.methods.RefreshPromotionsMethod;
import com.bytedance.android.livesdk.jsbridge.methods.RetainConsultDestroyMethod;
import com.bytedance.android.livesdk.jsbridge.methods.RoomBannerAnimationMethod;
import com.bytedance.android.livesdk.jsbridge.methods.RoomBannerBarMethod;
import com.bytedance.android.livesdk.jsbridge.methods.SwitchFlashMethod;
import com.bytedance.android.livesdk.jsbridge.methods.TopRightBannerMethod;
import com.bytedance.android.livesdk.jsbridge.methods.VcdAuthorizeMethod;
import com.bytedance.android.livesdk.jsbridge.methods.VipAlertMethod;
import com.bytedance.android.livesdk.jsbridge.methods.VipOpenMethod;
import com.bytedance.android.livesdk.jsbridge.methods.profile.ReportUserMethod;
import com.bytedance.android.livesdk.jsbridge.methods.profile.ShowManagePoiDialogMethod;
import com.bytedance.android.livesdk.jsbridge.methods.profile.ShowPoiInfoDialogForAudienceMethod;
import com.bytedance.android.livesdk.jsbridge.methods.profile.ShowProfileManageDialogMethod;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: RoomJsBridgeMethodFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016J$\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/RoomJsBridgeMethodFactory;", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "()V", "provideLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "manager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "provideStatefulMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "provideStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomJsBridgeMethodFactory extends com.bytedance.android.live.browser.jsbridge.BaseJsBridgeMethodFactory {
    public static final RoomJsBridgeMethodFactory a = new RoomJsBridgeMethodFactory();

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/FetchPbMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements e.b {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.k a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.k();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class aa implements e.b {
        public static final aa a = new aa();

        aa() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("setNativeItem");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ab implements e.b {
        public static final ab a = new ab();

        ab() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("getNativeItem");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ac implements e.b {
        public static final ac a = new ac();

        ac() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("on");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ad implements e.b {
        public static final ad a = new ad();

        ad() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("accountLogout");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ae */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ae implements e.b {
        public static final ae a = new ae();

        ae() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("aweme_openH5");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/PublishVideoMethod;", "kotlin.jvm.PlatformType", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$af */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class af implements e.b {
        final /* synthetic */ com.bytedance.android.live.browser.jsbridge.IJsBridgeManager a;

        af(com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar) {
            this.a = (com.bytedance.android.live.browser.jsbridge.IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.IJsBridgeManager.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.z a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.z().a((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/SyncReplayStatusMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ag */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ag implements e.b {
        public static final ag a = new ag();

        ag() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.ah a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.ah();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/FinishLottieAnimationMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ah */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ah implements e.b {
        public static final ah a = new ah();

        ah() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final FinishLottieAnimationMethod a() {
            return new FinishLottieAnimationMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/OcrOpenLiveCertMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ai */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ai implements e.b {
        public static final ai a = new ai();

        ai() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.u a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.u();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/VipOpenMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$aj */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class aj implements e.b {
        public static final aj a = new aj();

        aj() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VipOpenMethod a() {
            return new VipOpenMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ak */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ak implements e.b {
        public static final ak a = new ak();

        ak() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VipAlertMethod a() {
            return new VipAlertMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/OcrUploadPhotoMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$al */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class al implements e.b {
        public static final al a = new al();

        al() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.v a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.v();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/SwitchFlashMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$am */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class am implements e.b {
        public static final am a = new am();

        am() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final SwitchFlashMethod a() {
            return new SwitchFlashMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/FetchClipBoardMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$an */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class an implements e.b {
        public static final an a = new an();

        an() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final FetchClipBoardMethod a() {
            return new FetchClipBoardMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/RefreshPromotionsMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ao */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ao implements e.b {
        public static final ao a = new ao();

        ao() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final RefreshPromotionsMethod a() {
            return new RefreshPromotionsMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ap */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ap implements e.b {
        public static final ap a = new ap();

        ap() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final FansGroupChatMethod a() {
            return new FansGroupChatMethod("createFansGroup");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$aq */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class aq implements e.b {
        public static final aq a = new aq();

        aq() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final FansGroupChatMethod a() {
            return new FansGroupChatMethod("enterFansGroupChat");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/FansGroupChatMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ar */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ar implements e.b {
        public static final ar a = new ar();

        ar() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final FansGroupChatMethod a() {
            return new FansGroupChatMethod("joinFansGroup");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/VcdAuthorizeMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$as */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class as implements e.b {
        public static final as a = new as();

        as() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VcdAuthorizeMethod a() {
            return new VcdAuthorizeMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/ChooseCategoryMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$at */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class at implements e.b {
        public static final at a = new at();

        at() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ChooseCategoryMethod a() {
            return new ChooseCategoryMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/RoomBannerAnimationMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$au */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class au implements e.b {
        public static final au a = new au();

        au() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final RoomBannerAnimationMethod a() {
            return new RoomBannerAnimationMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/RoomBannerBarMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$av */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class av implements e.b {
        public static final av a = new av();

        av() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final RoomBannerBarMethod a() {
            return new RoomBannerBarMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/OpenProductListMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$aw */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class aw implements e.b {
        public static final aw a = new aw();

        aw() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final OpenProductListMethod a() {
            return new OpenProductListMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/LiveCommerceSaveDraftMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ax */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ax implements e.b {
        final /* synthetic */ com.bytedance.android.live.browser.jsbridge.IJsBridgeManager a;

        ax(com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar) {
            this.a = (com.bytedance.android.live.browser.jsbridge.IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.IJsBridgeManager.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final LiveCommerceSaveDraftMethod a() {
            return new LiveCommerceSaveDraftMethod((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/LottieAnimationMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ay */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ay implements e.b {
        public static final ay a = new ay();

        ay() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final LottieAnimationMethod a() {
            return new LottieAnimationMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/LoginMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$az */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class az implements e.b {
        public static final az a = new az();

        az() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.q a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.q();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements e.b {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("aweme_broadcast");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/UserActionMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$ba */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class ba implements e.b {
        public static final ba a = new ba();

        ba() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.aj a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.aj();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/EndLiveLocationModuleMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$bb */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class bb implements e.b {
        public static final bb a = new bb();

        bb() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final EndLiveLocationModuleMethod a() {
            return new EndLiveLocationModuleMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements e.b {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("setNativeItem");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements e.b {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("getNativeItem");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements e.b {
        public static final e a = new e();

        e() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("on");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements e.b {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("accountLogout");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g implements e.b {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("aweme_openH5");
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/PublishVideoMethod;", "kotlin.jvm.PlatformType", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h implements e.b {
        final /* synthetic */ com.bytedance.android.live.browser.jsbridge.IJsBridgeManager a;

        h(com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar) {
            this.a = (com.bytedance.android.live.browser.jsbridge.IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.IJsBridgeManager.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.z a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.z().a((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/SyncReplayStatusMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i implements e.b {
        public static final i a = new i();

        i() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.ah a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.ah();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/OcrOpenLiveCertMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j implements e.b {
        public static final j a = new j();

        j() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.u a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.u();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/VipOpenMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k implements e.b {
        public static final k a = new k();

        k() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VipOpenMethod a() {
            return new VipOpenMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/UserInfoMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l implements e.b {
        public static final l a = new l();

        l() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.ak a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.ak();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/VipAlertMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class m implements e.b {
        public static final m a = new m();

        m() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VipAlertMethod a() {
            return new VipAlertMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/OcrUploadPhotoMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class n implements e.b {
        public static final n a = new n();

        n() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.v a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.v();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/FetchPbMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class o implements e.b {
        public static final o a = new o();

        o() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.k a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.k();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/ShowToolTipMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class p implements e.b {
        public static final p a = new p();

        p() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.af a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.af();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/FinishLottieAnimationMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class q implements e.b {
        public static final q a = new q();

        q() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final FinishLottieAnimationMethod a() {
            return new FinishLottieAnimationMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/VcdAuthorizeMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class r implements e.b {
        public static final r a = new r();

        r() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final VcdAuthorizeMethod a() {
            return new VcdAuthorizeMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/LottieAnimationMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class s implements e.b {
        public static final s a = new s();

        s() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final LottieAnimationMethod a() {
            return new LottieAnimationMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/LoginMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class t implements e.b {
        public static final t a = new t();

        t() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.q a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.q();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/PanlgeTaskCenterMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class u implements e.b {
        public static final u a = new u();

        u() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.y a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.y();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/ImageToastMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class v implements e.b {
        public static final v a = new v();

        v() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final ImageToastMethod a() {
            return new ImageToastMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/ShowToolTipMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class w implements e.b {
        public static final w a = new w();

        w() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.af a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.af();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/UserActionMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class x implements e.b {
        public static final x a = new x();

        x() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.aj a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.aj();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/EndLiveLocationModuleMethod;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class y implements e.b {
        public static final y a = new y();

        y() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final EndLiveLocationModuleMethod a() {
            return new EndLiveLocationModuleMethod();
        }
    }

    /* compiled from: RoomJsBridgeMethodFactory.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/jsbridge/methods/AwemeProxyMethods;", "provideMethod"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.jsbridge.a$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class z implements e.b {
        public static final z a = new z();

        z() {
        }

        public /* synthetic */ com.bytedance.ies.web.jsbridge2.e provideMethod() {
            return (com.bytedance.ies.web.jsbridge2.e) ZeusTransformUtils.preCheckCast(a(), com.bytedance.ies.web.jsbridge2.e.class, "com.byted.broadcast.lite");
        }

        public final com.bytedance.android.livesdk.jsbridge.methods.c a() {
            return new com.bytedance.android.livesdk.jsbridge.methods.c("aweme_broadcast");
        }
    }

    private RoomJsBridgeMethodFactory() {
    }

    public Map<String, com.bytedance.ies.web.a.d> a(com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar) {
        com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar2 = (com.bytedance.android.live.browser.jsbridge.IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.IJsBridgeManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(dVar2, "manager");
        return kotlin.collections.ak.b(new kotlin.n[]{kotlin.t.a("userStatusChange", new com.bytedance.android.livesdk.jsbridge.methods.al()), kotlin.t.a("openBindPhone", new com.bytedance.android.livesdk.jsbridge.methods.w(new WeakReference((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")))), kotlin.t.a("copyToClipboard", new com.bytedance.android.livesdk.jsbridge.methods.f((Context) ZeusTransformUtils.preCheckCast((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(dVar2.getActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")))});
    }

    public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> b(com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar) {
        kotlin.jvm.internal.l.d((com.bytedance.android.live.browser.jsbridge.IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.IJsBridgeManager.class, "com.byted.broadcast.lite"), "manager");
        return kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("baseInfo", new com.bytedance.android.livesdk.jsbridge.methods.d()), kotlin.t.a("updateUnreadCount", new MessageBoxUpdateUnreadCountMethod()), kotlin.t.a("showDouPlusDialog", new com.bytedance.android.livesdk.jsbridge.methods.ae()), kotlin.t.a("apiParam", new com.bytedance.android.livesdk.jsbridge.methods.a()), kotlin.t.a("showProfileManageDialog", new ShowProfileManageDialogMethod()), kotlin.t.a("reportUser", new ReportUserMethod()), kotlin.t.a("showManagePoiDialog", new ShowManagePoiDialogMethod()), kotlin.t.a("showPoiInfoDialogForAudience", new ShowPoiInfoDialogForAudienceMethod()), kotlin.t.a("atUser", new com.bytedance.android.livesdk.jsbridge.methods.profile.a()), kotlin.t.a("ecDirectSplash", new com.bytedance.android.livesdk.jsbridge.methods.profile.b()), kotlin.t.a("destroyShortTouch", new com.bytedance.android.livesdk.jsbridge.methods.g(0)), kotlin.t.a("shakeShortTouch", new com.bytedance.android.livesdk.jsbridge.methods.g(1)), kotlin.t.a("activityMagicGestureStatusChange", new MagicGestureActivityMethod()), kotlin.t.a("moveTopShortTouch", new com.bytedance.android.livesdk.jsbridge.methods.g(2)), kotlin.t.a("setTopRightBannerWidth", new TopRightBannerMethod()), kotlin.t.a("getCSJLibraInfo", new GetCSJLibraInfoMethod()), kotlin.t.a("destroyRetainConsultBanner", new RetainConsultDestroyMethod()), kotlin.t.a("setRetainConsultBannerSize", new GetRetainConsultSizeMethod())});
    }

    public Map<String, e.b> c(com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar) {
        com.bytedance.android.live.browser.jsbridge.IJsBridgeManager dVar2 = (com.bytedance.android.live.browser.jsbridge.IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.IJsBridgeManager.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(dVar2, "manager");
        return kotlin.collections.ak.a(new kotlin.n[]{kotlin.t.a("fetchPb", a.a), kotlin.t.a("userInfo", l.a), kotlin.t.a("showToolTip", w.a), kotlin.t.a("finishLottieAnimation", ah.a), kotlin.t.a("vcdAuthorize", as.a), kotlin.t.a("lottieAnimation", ay.a), kotlin.t.a("login", az.a), kotlin.t.a("userAction", ba.a), kotlin.t.a("endLiveLocationModule", bb.a), kotlin.t.a("aweme_broadcast", b.a), kotlin.t.a("setNativeItem", c.a), kotlin.t.a("getNativeItem", d.a), kotlin.t.a("on", e.a), kotlin.t.a("accountLogout", glide.a), kotlin.t.a("aweme_openH5", g.a), kotlin.t.a("publishVideo", new h(dVar2)), kotlin.t.a("syncReplayStatus", i.a), kotlin.t.a("openLiveCert", j.a), kotlin.t.a("vip_open_success", k.a), kotlin.t.a("showVIPNewModal", m.a), kotlin.t.a("ocrUploadPhoto", n.a), kotlin.t.a("fetchPb", o.a), kotlin.t.a("showToolTip", p.a), kotlin.t.a("finishLottieAnimation", q.a), kotlin.t.a("vcdAuthorize", r.a), kotlin.t.a("lottieAnimation", s.a), kotlin.t.a("login", t.a), kotlin.t.a("pangleTaskCenter", u.a), kotlin.t.a("imageToast", v.a), kotlin.t.a("userAction", x.a), kotlin.t.a("endLiveLocationModule", y.a), kotlin.t.a("aweme_broadcast", z.a), kotlin.t.a("setNativeItem", aa.a), kotlin.t.a("getNativeItem", ab.a), kotlin.t.a("on", ac.a), kotlin.t.a("accountLogout", ad.a), kotlin.t.a("aweme_openH5", ae.a), kotlin.t.a("publishVideo", new af(dVar2)), kotlin.t.a("syncReplayStatus", ag.a), kotlin.t.a("openLiveCert", ai.a), kotlin.t.a("vip_open_success", aj.a), kotlin.t.a("showVIPNewModal", ak.a), kotlin.t.a("ocrUploadPhoto", al.a), kotlin.t.a("switchFlashConfig", am.a), kotlin.t.a("fetchClipBoard", an.a), kotlin.t.a("refreshPromotions", ao.a), kotlin.t.a("createFansGroup", ap.a), kotlin.t.a("enterFansGroupChat", aq.a), kotlin.t.a("joinFansGroup", ar.a), kotlin.t.a("directFlashPurchaseCategories", at.a), kotlin.t.a("roomBannerAnimation", au.a), kotlin.t.a("activityNameBar", av.a), kotlin.t.a("openProductList", aw.a), kotlin.t.a("saveDraft", new ax(dVar2))});
    }
}
