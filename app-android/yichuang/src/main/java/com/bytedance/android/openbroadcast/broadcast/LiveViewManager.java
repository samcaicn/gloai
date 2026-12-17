package com.bytedance.android.openbroadcast.broadcast;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.live.base.api.IBroadcastCallbackWrapper;
import com.bytedance.android.live.base.api.ILiveOuterBroadcastViewWrapper;
import com.bytedance.android.live.base.api.IOuterBroadcastServiceWrapper;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.broadcast.util.EventReport;
import com.bytedance.android.openbroadcast.broadcast.util.e;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastViewCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.AccountInfoRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.EndLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.android.openlive.OpenLiveBackdoor;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveViewManager.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0015\u0010\u0003\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/LiveViewManager;", "", "()V", "liveBroadcastService", "Lcom/bytedance/android/live/base/api/IOuterBroadcastServiceWrapper;", "getLiveBroadcastService", "()Lcom/bytedance/android/live/base/api/IOuterBroadcastServiceWrapper;", "createBroadcastView", "Lcom/bytedance/android/live/base/api/ILiveOuterBroadcastViewWrapper;", "activity", "Landroid/app/Activity;", "liveAngle", "Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "camType", "Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "broadcastCallback", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastViewCallbackWrapper;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveViewManager {
    public static final LiveViewManager a = new LiveViewManager();

    private LiveViewManager() {
    }

    public final ILiveOuterBroadcastViewWrapper a(Activity activity, final LiveAngleWrapper liveAngleWrapper, final CamTypeWrapper camTypeWrapper, final IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper) {
        l.e(activity, "activity");
        l.e(iBroadcastViewCallbackWrapper, "broadcastCallback");
        if (!BroadcastAuth.a.isAuthorized()) {
            iBroadcastViewCallbackWrapper.onResult(StartLiveRespWrapper.INSTANCE.createUnAuthResp());
            return null;
        }
        final w.d dVar = new w.d();
        final w.d dVar2 = new w.d();
        final SharedPreferences sharedPreferences = activity.getSharedPreferences("douyin_light_broadcast", 0);
        b bVar = new b(dVar, iBroadcastViewCallbackWrapper, dVar2, sharedPreferences);
        Runnable runnable = new Runnable() { // from class: com.bytedance.android.openbroadcast.a.-$$Lambda$g$g-avQ4f_tul5sYuilX_Kwrj6Qxo
            @Override // java.lang.Runnable
            public final void run() {
                LiveViewManager.a(LiveAngleWrapper.this, camTypeWrapper, iBroadcastViewCallbackWrapper, dVar, dVar2, sharedPreferences);
            }
        };
        IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
        l.c(outerBroadcastService, "getOuterBroadcastService()");
        ILiveOuterBroadcastViewWrapper createBroadcastView = outerBroadcastService.createBroadcastView(activity, bVar);
        e.a(new a(runnable, sharedPreferences, dVar, dVar2, iBroadcastViewCallbackWrapper));
        return createBroadcastView;
    }

    /* compiled from: LiveViewManager.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/LiveViewManager$createBroadcastView$innerCallback$1", "Lcom/bytedance/android/live/base/api/IBroadcastCallbackWrapper;", "onCloseClick", "", "onEvent", Api.KEY_V1, "", "onHideClick", "onMoreClick", "context", "Landroid/content/Context;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements IBroadcastCallbackWrapper {
        final /* synthetic */ w.d<String> a;
        final /* synthetic */ IBroadcastViewCallbackWrapper b;
        final /* synthetic */ w.d<String> c;
        final /* synthetic */ SharedPreferences d;

        b(w.d<String> dVar, IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper, w.d<String> dVar2, SharedPreferences sharedPreferences) {
            this.a = dVar;
            this.b = iBroadcastViewCallbackWrapper;
            this.c = dVar2;
            this.d = sharedPreferences;
        }

        public void onHideClick() {
            EventReport.a.b((String) this.a.a);
            this.b.onHideClick();
        }

        public void onMoreClick(Context context) {
            l.e(context, "context");
            EventReport.a.c((String) this.a.a);
            this.b.onMoreClick(context);
        }

        public void onCloseClick() {
            this.b.onCloseClick();
            String str = (String) this.c.a;
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            e.a(new a(str, this.d, this.b));
        }

        public void onEvent(int event) {
            this.b.onEvent(event);
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.g$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ SharedPreferences b;
            final /* synthetic */ IBroadcastViewCallbackWrapper c;

            public a(String str, SharedPreferences sharedPreferences, IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper) {
                this.a = str;
                this.b = sharedPreferences;
                this.c = iBroadcastViewCallbackWrapper;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z = false;
                EndLiveRespWrapper a = LiveRequestManager.a(LiveRequestManager.a, this.a, false, 2, (Object) null);
                if (e.a()) {
                    if (a != null) {
                        this.b.edit().clear().apply();
                    }
                    IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper = this.c;
                    if (a != null && a.getStatusCode() == 0) {
                        z = true;
                    }
                    iBroadcastViewCallbackWrapper.onTurnOffResult(Boolean.valueOf(z));
                    return;
                }
                e.b(new RunnableC0031b(a, this.b, this.c));
            }
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.g$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class RunnableC0031b implements Runnable {
            final /* synthetic */ EndLiveRespWrapper a;
            final /* synthetic */ SharedPreferences b;
            final /* synthetic */ IBroadcastViewCallbackWrapper c;

            public RunnableC0031b(EndLiveRespWrapper endLiveRespWrapper, SharedPreferences sharedPreferences, IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper) {
                this.a = endLiveRespWrapper;
                this.b = sharedPreferences;
                this.c = iBroadcastViewCallbackWrapper;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a != null) {
                    this.b.edit().clear().apply();
                }
                IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper = this.c;
                EndLiveRespWrapper endLiveRespWrapper = this.a;
                boolean z = false;
                if (endLiveRespWrapper != null && endLiveRespWrapper.getStatusCode() == 0) {
                    z = true;
                }
                iBroadcastViewCallbackWrapper.onTurnOffResult(Boolean.valueOf(z));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper, w.d dVar, w.d dVar2, SharedPreferences sharedPreferences) {
        String rtmpPushUrl;
        l.e(iBroadcastViewCallbackWrapper, "$broadcastCallback");
        l.e(dVar, "$currentRoomId");
        l.e(dVar2, "$currentOpenRoomId");
        StartLiveRespWrapper a2 = LiveRequestManager.a.a(liveAngleWrapper, camTypeWrapper);
        AccountInfoRespWrapper c2 = LiveRequestManager.a.c();
        if (e.a()) {
            if (a2 != null) {
                try {
                    rtmpPushUrl = a2.getRtmpPushUrl();
                } catch (Exception unused) {
                }
            } else {
                rtmpPushUrl = null;
            }
            iBroadcastViewCallbackWrapper.onGetPushUrl(rtmpPushUrl);
            iBroadcastViewCallbackWrapper.onResult(a2);
            if (a2 == null || c2 == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("camtype", camTypeWrapper == CamTypeWrapper.CAM ? "cam" : HotsoonAd.AdType.TYPE_APP);
            jSONObject.put(IPerformanceManager.Params.room_id, a2.getRoomId());
            jSONObject.put("open_room_id", a2.getOpenRoomId());
            jSONObject.put("avatar_url", c2.getAvatarThumb());
            jSONObject.put("extraParams", a2.getExtraParams());
            dVar.a = String.valueOf(a2.getRoomId());
            dVar2.a = a2.getOpenRoomId();
            com.bytedance.android.dy.saas.auth.Token a3 = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a();
            if (a3 != null) {
                jSONObject.put("openid", a3.b());
            }
            JSONObject createExtra = a2.getCreateExtra();
            String optString = createExtra != null ? createExtra.optString("func_switch") : null;
            String str = optString;
            if (!(str == null || n.a(str))) {
                try {
                    JSONObject jSONObject2 = new JSONObject(optString);
                    jSONObject.put("hide_switch", jSONObject2.optBoolean("minimize"));
                    jSONObject.put("more_switch", jSONObject2.optBoolean("more"));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            CharSequence charSequence = (CharSequence) dVar.a;
            if (!(charSequence == null || charSequence.length() == 0)) {
                EventReport.a.d((String) dVar.a);
            }
            sharedPreferences.edit().putString("room_config_" + a2.getRoomId(), jSONObject.toString()).apply();
            IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
            l.c(outerBroadcastService, "getOuterBroadcastService()");
            outerBroadcastService.onCreateViewConfig(jSONObject);
            return;
        }
        e.b(new c(iBroadcastViewCallbackWrapper, a2, c2, camTypeWrapper, dVar, dVar2, sharedPreferences));
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ SharedPreferences b;
        final /* synthetic */ w.d c;
        final /* synthetic */ w.d d;
        final /* synthetic */ IBroadcastViewCallbackWrapper e;

        public a(Runnable runnable, SharedPreferences sharedPreferences, w.d dVar, w.d dVar2, IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper) {
            this.a = runnable;
            this.b = sharedPreferences;
            this.c = dVar;
            this.d = dVar2;
            this.e = iBroadcastViewCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ResumeLiveRespWrapper a = LiveRequestManager.a.a();
            if (a != null && a.getRoomId() > 0) {
                if (e.a()) {
                    String string = this.b.getString("room_config_" + a.getRoomId(), "");
                    String str = string;
                    if (!(str == null || str.length() == 0)) {
                        try {
                            JSONObject jSONObject = new JSONObject(string);
                            String optString = jSONObject.optString("open_room_id");
                            a.setOpenRoomId(optString);
                            a.setExtraParams(jSONObject.optString("extraParams"));
                            this.c.a = String.valueOf(a.getRoomId());
                            this.d.a = optString;
                            LiveViewManager liveViewManager = LiveViewManager.a;
                            IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
                            l.c(outerBroadcastService, "getOuterBroadcastService()");
                            outerBroadcastService.onCreateViewConfig(jSONObject);
                            this.e.onContinueResult(a);
                            return;
                        } catch (JSONException e) {
                            e.printStackTrace();
                            e.a(this.a);
                            return;
                        }
                    }
                    e.a(this.a);
                    return;
                }
                e.b(new d(this.b, a, this.c, this.d, this.e, this.a));
                return;
            }
            this.a.run();
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Runnable {
        final /* synthetic */ SharedPreferences a;
        final /* synthetic */ ResumeLiveRespWrapper b;
        final /* synthetic */ w.d c;
        final /* synthetic */ w.d d;
        final /* synthetic */ IBroadcastViewCallbackWrapper e;
        final /* synthetic */ Runnable f;

        public d(SharedPreferences sharedPreferences, ResumeLiveRespWrapper resumeLiveRespWrapper, w.d dVar, w.d dVar2, IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper, Runnable runnable) {
            this.a = sharedPreferences;
            this.b = resumeLiveRespWrapper;
            this.c = dVar;
            this.d = dVar2;
            this.e = iBroadcastViewCallbackWrapper;
            this.f = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String string = this.a.getString("room_config_" + this.b.getRoomId(), "");
            String str = string;
            if (!(str == null || str.length() == 0)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    String optString = jSONObject.optString("open_room_id");
                    this.b.setOpenRoomId(optString);
                    this.b.setExtraParams(jSONObject.optString("extraParams"));
                    this.c.a = String.valueOf(this.b.getRoomId());
                    this.d.a = optString;
                    LiveViewManager liveViewManager = LiveViewManager.a;
                    IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
                    l.c(outerBroadcastService, "getOuterBroadcastService()");
                    outerBroadcastService.onCreateViewConfig(jSONObject);
                    this.e.onContinueResult(this.b);
                    return;
                } catch (JSONException e) {
                    e.printStackTrace();
                    e.a(this.f);
                    return;
                }
            }
            e.a(this.f);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ IBroadcastViewCallbackWrapper a;
        final /* synthetic */ StartLiveRespWrapper b;
        final /* synthetic */ AccountInfoRespWrapper c;
        final /* synthetic */ CamTypeWrapper d;
        final /* synthetic */ w.d e;
        final /* synthetic */ w.d f;
        final /* synthetic */ SharedPreferences g;

        public c(IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper, StartLiveRespWrapper startLiveRespWrapper, AccountInfoRespWrapper accountInfoRespWrapper, CamTypeWrapper camTypeWrapper, w.d dVar, w.d dVar2, SharedPreferences sharedPreferences) {
            this.a = iBroadcastViewCallbackWrapper;
            this.b = startLiveRespWrapper;
            this.c = accountInfoRespWrapper;
            this.d = camTypeWrapper;
            this.e = dVar;
            this.f = dVar2;
            this.g = sharedPreferences;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                IBroadcastViewCallbackWrapper iBroadcastViewCallbackWrapper = this.a;
                StartLiveRespWrapper startLiveRespWrapper = this.b;
                iBroadcastViewCallbackWrapper.onGetPushUrl(startLiveRespWrapper != null ? startLiveRespWrapper.getRtmpPushUrl() : null);
            } catch (Exception unused) {
            }
            this.a.onResult(this.b);
            if (this.b == null || this.c == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("camtype", this.d == CamTypeWrapper.CAM ? "cam" : HotsoonAd.AdType.TYPE_APP);
            jSONObject.put(IPerformanceManager.Params.room_id, this.b.getRoomId());
            jSONObject.put("open_room_id", this.b.getOpenRoomId());
            jSONObject.put("avatar_url", this.c.getAvatarThumb());
            jSONObject.put("extraParams", this.b.getExtraParams());
            this.e.a = String.valueOf(this.b.getRoomId());
            this.f.a = this.b.getOpenRoomId();
            com.bytedance.android.dy.saas.auth.Token a = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a.a();
            if (a != null) {
                jSONObject.put("openid", a.b());
            }
            JSONObject createExtra = this.b.getCreateExtra();
            String optString = createExtra != null ? createExtra.optString("func_switch") : null;
            String str = optString;
            if (!(str == null || n.a(str))) {
                try {
                    JSONObject jSONObject2 = new JSONObject(optString);
                    jSONObject.put("hide_switch", jSONObject2.optBoolean("minimize"));
                    jSONObject.put("more_switch", jSONObject2.optBoolean("more"));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            CharSequence charSequence = (CharSequence) this.e.a;
            if (!(charSequence == null || charSequence.length() == 0)) {
                EventReport.a.d((String) this.e.a);
            }
            this.g.edit().putString("room_config_" + this.b.getRoomId(), jSONObject.toString()).apply();
            LiveViewManager liveViewManager = LiveViewManager.a;
            IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
            l.c(outerBroadcastService, "getOuterBroadcastService()");
            outerBroadcastService.onCreateViewConfig(jSONObject);
        }
    }
}
