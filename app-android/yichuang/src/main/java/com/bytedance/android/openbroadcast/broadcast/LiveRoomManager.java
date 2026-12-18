package com.bytedance.android.openbroadcast.broadcast;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.base.api.IBroadcastPageCallbackWrapper;
import com.bytedance.android.live.base.api.IOuterBroadcastServiceWrapper;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.broadcast.util.EventReport;
import com.bytedance.android.openbroadcast.broadcast.util.e;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastRoomCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.AccountInfoRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.EndLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.android.openlive.OpenLiveBackdoor;
import com.bytedance.geckox.Constants;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveRoomManager.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u0015\u0010\u0003\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/LiveRoomManager;", "", "()V", "liveBroadcastService", "Lcom/bytedance/android/live/base/api/IOuterBroadcastServiceWrapper;", "getLiveBroadcastService", "()Lcom/bytedance/android/live/base/api/IOuterBroadcastServiceWrapper;", "startBroadcastPage", "", "activity", "Landroid/app/Activity;", "liveAngle", "Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "camType", "Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "broadcastCallback", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastRoomCallbackWrapper;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveRoomManager {
    public static final LiveRoomManager a = new LiveRoomManager();

    private LiveRoomManager() {
    }

    public final void a(Activity activity, final LiveAngleWrapper liveAngleWrapper, final CamTypeWrapper camTypeWrapper, final IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper) {
        l.e(activity, "activity");
        l.e(iBroadcastRoomCallbackWrapper, "broadcastCallback");
        if (!BroadcastAuth.a.isAuthorized()) {
            iBroadcastRoomCallbackWrapper.onResult(StartLiveRespWrapper.INSTANCE.createUnAuthResp());
            return;
        }
        final w.d dVar = new w.d();
        final w.d dVar2 = new w.d();
        final SharedPreferences sharedPreferences = activity.getSharedPreferences("douyin_light_broadcast", 0);
        final w.d dVar3 = new w.d();
        b bVar = new b(iBroadcastRoomCallbackWrapper, dVar3, dVar, dVar2, sharedPreferences);
        Runnable runnable = new Runnable() { // from class: com.bytedance.android.openbroadcast.a.-$$Lambda$f$0_bWK8CH_gHNN0iHhGypDDzB1F0
            @Override // java.lang.Runnable
            public final void run() {
                LiveRoomManager.a(LiveAngleWrapper.this, camTypeWrapper, iBroadcastRoomCallbackWrapper, dVar, dVar2, dVar3, sharedPreferences);
            }
        };
        IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
        l.c(outerBroadcastService, "getOuterBroadcastService()");
        outerBroadcastService.startBroadcast(activity, bVar);
        e.a(new a(runnable, sharedPreferences, dVar, dVar2, iBroadcastRoomCallbackWrapper));
    }

    /* compiled from: LiveRoomManager.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016¨\u0006\u0014"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/LiveRoomManager$startBroadcastPage$innerCallback$1", "Lcom/bytedance/android/live/base/api/IBroadcastPageCallbackWrapper;", "onActivityCreated", "", "bundle", "Landroid/os/Bundle;", "onAttach", "onCloseClick", "onCreate", "onCreatePushView", "Landroid/view/View;", "onDestroyView", "onDetach", "onHideClick", "onMoreClick", "context", "Landroid/content/Context;", "onResume", "onStart", "onStop", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements IBroadcastPageCallbackWrapper {
        final /* synthetic */ IBroadcastRoomCallbackWrapper a;
        final /* synthetic */ w.d<WeakReference<View>> b;
        final /* synthetic */ w.d<String> c;
        final /* synthetic */ w.d<String> d;
        final /* synthetic */ SharedPreferences e;

        b(IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper, w.d<WeakReference<View>> dVar, w.d<String> dVar2, w.d<String> dVar3, SharedPreferences sharedPreferences) {
            this.a = iBroadcastRoomCallbackWrapper;
            this.b = dVar;
            this.c = dVar2;
            this.d = dVar3;
            this.e = sharedPreferences;
        }

        public View onCreatePushView() {
            View onCreatePushView = this.a.onCreatePushView();
            this.b.a = new WeakReference(onCreatePushView);
            if (onCreatePushView != null) {
                CharSequence charSequence = (CharSequence) this.c.a;
                if (!(charSequence == null || charSequence.length() == 0)) {
                    EventReport.a.d((String) this.c.a);
                }
            }
            return onCreatePushView;
        }

        public void onAttach() {
            this.a.onAttach();
        }

        public void onCreate() {
            this.a.onCreate();
        }

        public void onDestroyView() {
            this.a.onDestroyView();
        }

        public void onDetach() {
            this.a.onDetach();
        }

        public void onStart() {
            this.a.onStart();
        }

        public void onResume() {
            this.a.onResume();
        }

        public void onStop() {
            this.a.onStop();
        }

        public void onActivityCreated(Bundle bundle) {
            this.a.onActivityCreated(bundle);
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.f$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ SharedPreferences b;
            final /* synthetic */ IBroadcastRoomCallbackWrapper c;

            public a(String str, SharedPreferences sharedPreferences, IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper) {
                this.a = str;
                this.b = sharedPreferences;
                this.c = iBroadcastRoomCallbackWrapper;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z = false;
                EndLiveRespWrapper a = LiveRequestManager.a(LiveRequestManager.a, this.a, false, 2, (Object) null);
                if (e.a()) {
                    if (a != null) {
                        this.b.edit().clear().apply();
                    }
                    IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper = this.c;
                    if (a != null && a.getStatusCode() == 0) {
                        z = true;
                    }
                    iBroadcastRoomCallbackWrapper.onTurnOffResult(Boolean.valueOf(z));
                    return;
                }
                e.b(new RunnableC0030b(a, this.b, this.c));
            }
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.f$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class RunnableC0030b implements Runnable {
            final /* synthetic */ EndLiveRespWrapper a;
            final /* synthetic */ SharedPreferences b;
            final /* synthetic */ IBroadcastRoomCallbackWrapper c;

            public RunnableC0030b(EndLiveRespWrapper endLiveRespWrapper, SharedPreferences sharedPreferences, IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper) {
                this.a = endLiveRespWrapper;
                this.b = sharedPreferences;
                this.c = iBroadcastRoomCallbackWrapper;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a != null) {
                    this.b.edit().clear().apply();
                }
                IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper = this.c;
                EndLiveRespWrapper endLiveRespWrapper = this.a;
                boolean z = false;
                if (endLiveRespWrapper != null && endLiveRespWrapper.getStatusCode() == 0) {
                    z = true;
                }
                iBroadcastRoomCallbackWrapper.onTurnOffResult(Boolean.valueOf(z));
            }
        }

        public void onHideClick() {
            EventReport.a.b((String) this.c.a);
            this.a.onHideClick();
        }

        public void onMoreClick(Context context) {
            l.e(context, "context");
            EventReport.a.c((String) this.c.a);
            this.a.onMoreClick(context);
        }

        public void onCloseClick() {
            this.a.onCloseClick();
            String str = (String) this.d.a_;
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            e.a(new a(str, this.e, this.a));
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ SharedPreferences b;
        final /* synthetic */ w.d c;
        final /* synthetic */ w.d d;
        final /* synthetic */ IBroadcastRoomCallbackWrapper e;

        public a(Runnable runnable, SharedPreferences sharedPreferences, w.d dVar, w.d dVar2, IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper) {
            this.a = runnable;
            this.b = sharedPreferences;
            this.c = dVar;
            this.d = dVar2;
            this.e = iBroadcastRoomCallbackWrapper;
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
                            LiveRoomManager liveRoomManager = LiveRoomManager.a;
                            IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
                            l.c(outerBroadcastService, "getOuterBroadcastService()");
                            outerBroadcastService.onCreateConfig(jSONObject);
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
    /* renamed from: com.bytedance.android.openbroadcast.a.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Runnable {
        final /* synthetic */ SharedPreferences a;
        final /* synthetic */ ResumeLiveRespWrapper b;
        final /* synthetic */ w.d c;
        final /* synthetic */ w.d d;
        final /* synthetic */ IBroadcastRoomCallbackWrapper e;
        final /* synthetic */ Runnable f;

        public d(SharedPreferences sharedPreferences, ResumeLiveRespWrapper resumeLiveRespWrapper, w.d dVar, w.d dVar2, IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper, Runnable runnable) {
            this.a = sharedPreferences;
            this.b = resumeLiveRespWrapper;
            this.c = dVar;
            this.d = dVar2;
            this.e = iBroadcastRoomCallbackWrapper;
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
                    LiveRoomManager liveRoomManager = LiveRoomManager.a;
                    IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
                    l.c(outerBroadcastService, "getOuterBroadcastService()");
                    outerBroadcastService.onCreateConfig(jSONObject);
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
    /* renamed from: com.bytedance.android.openbroadcast.a.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ IBroadcastRoomCallbackWrapper a;
        final /* synthetic */ StartLiveRespWrapper b;
        final /* synthetic */ AccountInfoRespWrapper c;
        final /* synthetic */ CamTypeWrapper d;
        final /* synthetic */ w.d e;
        final /* synthetic */ w.d f;
        final /* synthetic */ w.d g;
        final /* synthetic */ SharedPreferences h;

        public c(IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper, StartLiveRespWrapper startLiveRespWrapper, AccountInfoRespWrapper accountInfoRespWrapper, CamTypeWrapper camTypeWrapper, w.d dVar, w.d dVar2, w.d dVar3, SharedPreferences sharedPreferences) {
            this.a = iBroadcastRoomCallbackWrapper;
            this.b = startLiveRespWrapper;
            this.c = accountInfoRespWrapper;
            this.d = camTypeWrapper;
            this.e = dVar;
            this.f = dVar2;
            this.g = dVar3;
            this.h = sharedPreferences;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper = this.a;
                StartLiveRespWrapper startLiveRespWrapper = this.b;
                iBroadcastRoomCallbackWrapper.onGetPushUrl(startLiveRespWrapper != null ? startLiveRespWrapper.getRtmpPushUrl() : null);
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
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            WeakReference weakReference = (WeakReference) this.g.a;
            if ((weakReference != null ? (View) weakReference.get() : null) != null) {
                CharSequence charSequence = (CharSequence) this.e.a;
                if (!(charSequence == null || charSequence.length() == 0)) {
                    EventReport.a.d((String) this.e.a);
                }
            }
            this.h.edit().putString("room_config_" + this.b.getRoomId(), jSONObject.toString()).apply();
            LiveRoomManager liveRoomManager = LiveRoomManager.a;
            IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
            l.c(outerBroadcastService, "getOuterBroadcastService()");
            outerBroadcastService.onCreateConfig(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, IBroadcastRoomCallbackWrapper iBroadcastRoomCallbackWrapper, w.d dVar, w.d dVar2, w.d dVar3, SharedPreferences sharedPreferences) {
        String rtmpPushUrl;
        l.e(iBroadcastRoomCallbackWrapper, "$broadcastCallback");
        l.e(dVar, "$currentRoomId");
        l.e(dVar2, "$currentOpenRoomId");
        l.e(dVar3, "$pushViewRef");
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
            iBroadcastRoomCallbackWrapper.onGetPushUrl(rtmpPushUrl);
            iBroadcastRoomCallbackWrapper.onResult(a2);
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
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            WeakReference weakReference = (WeakReference) dVar3.a;
            if ((weakReference != null ? (View) weakReference.get() : null) != null) {
                CharSequence charSequence = (CharSequence) dVar.a;
                if (!(charSequence == null || charSequence.length() == 0)) {
                    EventReport.a.d((String) dVar.a);
                }
            }
            sharedPreferences.edit().putString("room_config_" + a2.getRoomId(), jSONObject.toString()).apply();
            IOuterBroadcastServiceWrapper outerBroadcastService = OpenLiveBackdoor.getOuterBroadcastService();
            l.c(outerBroadcastService, "getOuterBroadcastService()");
            outerBroadcastService.onCreateConfig(jSONObject);
            return;
        }
        e.b(new c(iBroadcastRoomCallbackWrapper, a2, c2, camTypeWrapper, dVar, dVar2, dVar3, sharedPreferences));
    }
}
