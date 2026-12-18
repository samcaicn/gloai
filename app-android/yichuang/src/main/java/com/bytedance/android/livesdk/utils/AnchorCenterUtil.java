package com.bytedance.android.livesdk.utils;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.service.ILiveAnchorCenter;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;

/* compiled from: AnchorCenterUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nJ\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/utils/AnchorCenterUtil;", "", "()V", "checkAndVerify", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "enterFrom", "", "listener", "Lcom/bytedance/android/livesdkapi/service/ILiveAnchorCenter;", "openAnchorCenter", "openAnchorCenterReal", "Landroid/app/Activity;", "enterForm", "realNameVerify", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AnchorCenterUtil {
    public static final AnchorCenterUtil a = new AnchorCenterUtil();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorCenterUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "objectResponse", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/verify/CertificationStatus;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.f_.a>> {
        final /* synthetic */ FragmentActivity a;
        final /* synthetic */ String b;
        final /* synthetic */ ILiveAnchorCenter c;

        a(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
            FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ILiveAnchorCenter iLiveAnchorCenter2 = (ILiveAnchorCenter) ZeusTransformUtils.wrapperContextForParams(iLiveAnchorCenter, ILiveAnchorCenter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = fragmentActivity2;
            this.b = str;
            this.c = iLiveAnchorCenter2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.live.base.model.f_.a> dVar) {
            if (((com.bytedance.android.live.base.model.f_.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.live.base.model.f_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()) {
                AnchorCenterUtil.a(AnchorCenterUtil.a, (Activity) ZeusTransformUtils.preCheckCast(this.a, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.b);
                return;
            }
            ILiveAnchorCenter iLiveAnchorCenter = this.c;
            if (iLiveAnchorCenter == null) {
                com.bytedance.android.live.core.utils.au.a("绑定抖音未实名，请先到抖音app实名");
            } else {
                iLiveAnchorCenter.onNotVerify();
            }
        }
    }

    private AnchorCenterUtil() {
    }

    public static final /* synthetic */ void a(AnchorCenterUtil anchorCenterUtil, Activity activity, String str) {
        anchorCenterUtil.a((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
    }

    public static final /* synthetic */ void a(AnchorCenterUtil anchorCenterUtil, FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
        anchorCenterUtil.b((FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ILiveAnchorCenter) ZeusTransformUtils.wrapperContextForParams(iLiveAnchorCenter, ILiveAnchorCenter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void a(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveAnchorCenter iLiveAnchorCenter2 = (ILiveAnchorCenter) ZeusTransformUtils.wrapperContextForParams(iLiveAnchorCenter, ILiveAnchorCenter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(fragmentActivity2, "activity");
        kotlin.jvm.internal.l.d(str, "enterFrom");
        com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
        kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
        if (!g.d()) {
            TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(fragmentActivity2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), LoginParams.a().build()).observeOn(AndroidSchedulers.mainThread()).subscribe((Observer) ZeusTransformUtils.preCheckCast(new b(fragmentActivity2, str, iLiveAnchorCenter2), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            b(fragmentActivity2, str, iLiveAnchorCenter2);
        }
    }

    /* compiled from: AnchorCenterUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/utils/AnchorCenterUtil$openAnchorCenter$1", "Lcom/bytedance/android/livesdk/user/LiveEmptyObserver;", "", "onNext", "", "o", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.utils.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends com.bytedance.android.livesdk.user.g<Object> {
        final /* synthetic */ FragmentActivity a;
        final /* synthetic */ String b;
        final /* synthetic */ ILiveAnchorCenter c;

        b(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
            FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ILiveAnchorCenter iLiveAnchorCenter2 = (ILiveAnchorCenter) ZeusTransformUtils.wrapperContextForParams(iLiveAnchorCenter, ILiveAnchorCenter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = fragmentActivity2;
            this.b = str;
            this.c = iLiveAnchorCenter2;
        }

        @Override // com.bytedance.android.livesdk.user.g
        public void onNext(Object o) {
            kotlin.jvm.internal.l.d(o, "o");
            super.onNext(o);
            com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
            kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
            if (g.d()) {
                AnchorCenterUtil.a(AnchorCenterUtil.a, this.a, this.b, this.c);
            }
        }
    }

    private final void b(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter) {
        ZhimaVerifyApi.a.a((ZhimaVerifyApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(ZhimaVerifyApi.class), ZhimaVerifyApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0, (String) null, (String) null, 7, (Object) null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a((FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (ILiveAnchorCenter) ZeusTransformUtils.wrapperContextForParams(iLiveAnchorCenter, ILiveAnchorCenter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void a(Activity activity, String str) {
        ILiveService liveService;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SettingKey settingKey = LiveSettingKeys.LIVE_SCHEMA_ANCHOR_CENTER;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_SCHEMA_ANCHOR_CENTER");
        String str2 = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || (liveService = TTLiveService.getLiveService()) == null) {
            return;
        }
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int appId = iHostContext != null ? iHostContext.appId() : 0;
        String queryParameter = Uri.parse(str2).getQueryParameter("url");
        if (queryParameter != null) {
            String build = new UrlBuilder(queryParameter).addParam("enter_from", str).addParam("webcast_app_id", String.valueOf(appId)).addParam("enable_broadcast", 0).build();
            kotlin.jvm.internal.l.b(str2, ILiveRoomPlayFragment.ENTER_ROOM_SCHEME);
            String encode = Uri.encode(queryParameter);
            kotlin.jvm.internal.l.b(encode, "Uri.encode(url)");
            String encode2 = Uri.encode(build);
            kotlin.jvm.internal.l.b(encode2, "Uri.encode(newUrl)");
            liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Uri.parse(kotlin.e.n.a(str2, encode, encode2, false, 4, (Object) null)));
        }
    }
}
