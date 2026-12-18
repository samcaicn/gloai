package com.bytedance.android.openbroadcast.broadcast;

import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import com.bytedance.android.live.base.api.Callback;
import com.bytedance.android.live.base.api.IOuterBroadcastDialog;
import com.bytedance.android.live.base.api.IOuterBroadcastDialogCallback;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.openbroadcast.broadcast.util.EventReport;
import com.bytedance.android.openbroadcast.broadcast.util.JumpDouyinUtils;
import com.bytedance.android.openbroadcast.broadcast.util.RoomPingAnchor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.TTLogger;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastInterceptWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.AccountInfoRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.BaseResponseWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CamTypeWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.CreateInfoResp;
import com.bytedance.android.openbroadcast.wrapper.model.LiveAngleWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.ResumeLiveRespWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.StartLiveRespWrapper;
import com.bytedance.android.openlive.OpenLiveBackdoor;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.geckox.Constants;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.w;
import org.json.JSONObject;

/* compiled from: LiveDialogManager.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004JJ\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/LiveDialogManager;", "", "()V", "TAG", "", "currentFloatWindow", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/live/base/api/IOuterBroadcastDialog;", "currentOpenRoomId", "closeBroadcast", "", "openRoomId", "startBroadcast", "activity", "Landroid/app/Activity;", "isGame", "", "hostConfigInfo", "", "liveAngle", "Lcom/bytedance/android/openbroadcast/wrapper/model/LiveAngleWrapper;", "camType", "Lcom/bytedance/android/openbroadcast/wrapper/model/CamTypeWrapper;", "broadcastCallback", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastDialogCallbackWrapper;", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveDialogManager {
    public static final LiveDialogManager a = new LiveDialogManager();
    private static String b;
    private static WeakReference<IOuterBroadcastDialog> c;

    private LiveDialogManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
        iBroadcastDialogCallbackWrapper.onError(-1, "网络请求失败");
        au.b("网络请求失败");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, BaseResponseWrapper baseResponseWrapper) {
        iBroadcastDialogCallbackWrapper.onError(baseResponseWrapper.getStatusCode(), baseResponseWrapper.getPrompts());
        au.b(baseResponseWrapper.getPrompts());
    }

    public final void a(Activity activity, boolean z, final Map<String, String> map, LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, final IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
        kotlin.jvm.internal.l.e(activity, "activity");
        kotlin.jvm.internal.l.e(iBroadcastDialogCallbackWrapper, "broadcastCallback");
        SharedPreferences sharedPreferences = activity.getSharedPreferences("douyin_light_broadcast", 0);
        final w.d dVar = new w.d();
        final w.d dVar2 = new w.d();
        dVar2.a = "";
        w.d dVar3 = new w.d();
        final w.d dVar4 = new w.d();
        w.a aVar = new w.a();
        RoomPingAnchor roomPingAnchor = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPauseWhenAppBackground() ? new RoomPingAnchor() : null;
        dVar.a = OpenLiveBackdoor.getOuterBroadcastService().getBroadcastDialog(activity, z, new c(aVar, liveAngleWrapper, camTypeWrapper, z, iBroadcastDialogCallbackWrapper, dVar2, dVar, sharedPreferences, map, dVar4, dVar3, roomPingAnchor, activity));
        com.bytedance.android.openbroadcast.broadcast.util.e.a(new b(sharedPreferences, map, dVar, new Runnable() { // from class: com.bytedance.android.openbroadcast.a.-$$Lambda$d$D-Yq1yU8au9Hl48y7gMiPWZ8utM
            @Override // java.lang.Runnable
            public final void run() {
                LiveDialogManager.a(dVar2, map, iBroadcastDialogCallbackWrapper, dVar4, dVar);
            }
        }, iBroadcastDialogCallbackWrapper, dVar3, roomPingAnchor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Runnable b(final boolean z, final LiveAngleWrapper liveAngleWrapper, final CamTypeWrapper camTypeWrapper, final w.d<IOuterBroadcastDialog> dVar, final SharedPreferences sharedPreferences, final Map<String, String> map, final w.d<Dialog> dVar2, final IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, final w.d<String> dVar3, final RoomPingAnchor roomPingAnchor, final w.a aVar, final Activity activity, final boolean z2, final Map<String, String> map2, final Map<String, String> map3) {
        return new Runnable() { // from class: com.bytedance.android.openbroadcast.a.-$$Lambda$d$UdjGVbfmyeyeF73VcEzYeqNtG8s
            @Override // java.lang.Runnable
            public final void run() {
                LiveDialogManager.a(z, z2, map2, map3, liveAngleWrapper, camTypeWrapper, dVar, sharedPreferences, map, dVar2, iBroadcastDialogCallbackWrapper, dVar3, roomPingAnchor, aVar, activity);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(boolean z, boolean z2, Map map, Map map2, LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, w.d dVar, SharedPreferences sharedPreferences, Map map3, w.d dVar2, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, w.d dVar3, RoomPingAnchor roomPingAnchor, w.a aVar, Activity activity) {
        StartLiveRespWrapper a2;
        w.a aVar2;
        kotlin.jvm.internal.l.e(map, "$queryExtra");
        kotlin.jvm.internal.l.e(map2, "$createConfig");
        kotlin.jvm.internal.l.e(dVar, "$broadcastDialog");
        kotlin.jvm.internal.l.e(dVar2, "$preSettingDialog");
        kotlin.jvm.internal.l.e(iBroadcastDialogCallbackWrapper, "$broadcastCallback");
        kotlin.jvm.internal.l.e(dVar3, "$openRoomId");
        kotlin.jvm.internal.l.e(aVar, "$isCreatingRoom");
        kotlin.jvm.internal.l.e(activity, "$activity");
        if (z) {
            a2 = LiveRequestManager.a.a(z2, (Map<String, String>) map, (Map<String, String>) map2);
        } else {
            a2 = LiveRequestManager.a.a(liveAngleWrapper, camTypeWrapper, z2, (Map<String, String>) map, (Map<String, String>) map2);
        }
        StartLiveRespWrapper startLiveRespWrapper = a2;
        if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
            if (startLiveRespWrapper == null) {
                b(iBroadcastDialogCallbackWrapper);
                aVar2 = aVar;
            } else {
                if (startLiveRespWrapper.getStatusCode() == 20054) {
                    Object obj = dVar.a;
                    kotlin.jvm.internal.l.a(obj);
                    ((IOuterBroadcastDialog) obj).showPrePrivacyDialog(new e(aVar, map, map2, iBroadcastDialogCallbackWrapper, z, liveAngleWrapper, camTypeWrapper, dVar, sharedPreferences, map3, dVar2, dVar3, roomPingAnchor, activity));
                } else {
                    if (startLiveRespWrapper.getStatusCode() == 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("open_room_id", startLiveRespWrapper.getOpenRoomId());
                        jSONObject.put("rtmpPushUrl", startLiveRespWrapper.getRtmpPushUrl());
                        jSONObject.put(IPerformanceManager.Params.room_id, startLiveRespWrapper.getRoomId());
                        jSONObject.put("statusCode", startLiveRespWrapper.getStatusCode());
                        jSONObject.put("prompts", startLiveRespWrapper.getPrompts());
                        jSONObject.put("createExtra", startLiveRespWrapper.getCreateExtra());
                        jSONObject.put("extraParams", startLiveRespWrapper.getExtraParams());
                        JSONObject createExtra = startLiveRespWrapper.getCreateExtra();
                        if (createExtra != null) {
                            jSONObject.put("hide_switch", createExtra.optBoolean("minimize"));
                            jSONObject.put("more_switch", createExtra.optBoolean("more"));
                        }
                        sharedPreferences.edit().putString("room_config_" + startLiveRespWrapper.getRoomId(), jSONObject.toString()).apply();
                        if (map3 != null && !map3.isEmpty()) {
                            r5 = 0;
                        }
                        if (r5 == 0) {
                            jSONObject.put("hostConfigInfo", new JSONObject(map3));
                        }
                        Dialog dialog = (Dialog) dVar2.a;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        dVar2.a = null;
                        iBroadcastDialogCallbackWrapper.onCreateResult(startLiveRespWrapper);
                        Object obj2 = dVar.a;
                        kotlin.jvm.internal.l.a(obj2);
                        ((IOuterBroadcastDialog) obj2).beginBroadcast(jSONObject);
                        dVar3.a = startLiveRespWrapper.getOpenRoomId();
                        b = (String) dVar3.a;
                        Object obj3 = dVar.a;
                        kotlin.jvm.internal.l.a(obj3);
                        c = new WeakReference(obj3);
                        if (roomPingAnchor != null) {
                            roomPingAnchor.a((String) dVar3.a);
                        }
                    } else {
                        int statusCode = startLiveRespWrapper.getStatusCode();
                        r5 = statusCode != -10004 ? statusCode != 4003033 ? statusCode != 4019007 ? -1 : 2 : 3 : 1;
                        if (r5 <= 0) {
                            b(iBroadcastDialogCallbackWrapper, startLiveRespWrapper);
                        } else {
                            Object obj4 = dVar.a;
                            kotlin.jvm.internal.l.a(obj4);
                            ((IOuterBroadcastDialog) obj4).showJumpDouyinDialog(r5, new f(activity, z, iBroadcastDialogCallbackWrapper, startLiveRespWrapper));
                        }
                    }
                }
                aVar2 = aVar;
            }
            aVar2.a = false;
            return;
        }
        com.bytedance.android.openbroadcast.broadcast.util.e.b(new g(startLiveRespWrapper, dVar, sharedPreferences, map3, dVar2, iBroadcastDialogCallbackWrapper, dVar3, roomPingAnchor, aVar, map, map2, z, liveAngleWrapper, camTypeWrapper, activity));
    }

    /* compiled from: LiveDialogManager.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\u001e\u0010\n\u001a\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0016J\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0010H\u0016J\u001a\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0016J\u001e\u0010\u0015\u001a\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0002¨\u0006\u0016"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/LiveDialogManager$startBroadcast$1", "Lcom/bytedance/android/live/base/api/IOuterBroadcastDialogCallback;", "canAttach", "", "activity", "Landroid/app/Activity;", "clickMore", "", "onCancel", "onClose", "onCreate", MetadataParser.ParserState.START_CONFIG, "", "", LynxVideoManagerLite.EVENT_ON_ERROR, LynxMonitorModule.ERROR_CODE, "", "errorMsg", "onEvent", "code", "onInternalError", "onRealCreate", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements IOuterBroadcastDialogCallback {
        final /* synthetic */ w.a a;
        final /* synthetic */ LiveAngleWrapper b;
        final /* synthetic */ CamTypeWrapper c;
        final /* synthetic */ boolean d;
        final /* synthetic */ IBroadcastDialogCallbackWrapper e;
        final /* synthetic */ w.d<String> f;
        final /* synthetic */ w.d<IOuterBroadcastDialog> g;
        final /* synthetic */ SharedPreferences h;
        final /* synthetic */ Map<String, String> i;
        final /* synthetic */ w.d<Dialog> j;
        final /* synthetic */ w.d<String> k;
        final /* synthetic */ RoomPingAnchor l;
        final /* synthetic */ Activity m;

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.d$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ boolean b;
            final /* synthetic */ SharedPreferences c;

            public a(String str, boolean z, SharedPreferences sharedPreferences) {
                this.a = str;
                this.b = z;
                this.c = sharedPreferences;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (LiveRequestManager.a.a(this.a, this.b) != null) {
                    if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
                        this.c.edit().clear().apply();
                    } else {
                        com.bytedance.android.openbroadcast.broadcast.util.e.b(new b(this.c));
                    }
                }
            }
        }

        /* compiled from: ThreadUtils.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.d$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class b implements Runnable {
            final /* synthetic */ SharedPreferences a;

            public b(SharedPreferences sharedPreferences) {
                this.a = sharedPreferences;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.edit().clear().apply();
            }
        }

        c(w.a aVar, LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, boolean z, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, w.d<String> dVar, w.d<IOuterBroadcastDialog> dVar2, SharedPreferences sharedPreferences, Map<String, String> map, w.d<Dialog> dVar3, w.d<String> dVar4, RoomPingAnchor roomPingAnchor, Activity activity) {
            this.a = aVar;
            this.b = liveAngleWrapper;
            this.c = camTypeWrapper;
            this.d = z;
            this.e = iBroadcastDialogCallbackWrapper;
            this.f = dVar;
            this.g = dVar2;
            this.h = sharedPreferences;
            this.i = map;
            this.j = dVar3;
            this.k = dVar4;
            this.l = roomPingAnchor;
            this.m = activity;
        }

        public void onCreate(Map<String, String> config) {
            kotlin.jvm.internal.l.e(config, MetadataParser.ParserState.START_CONFIG);
            if (this.a.a) {
                return;
            }
            this.a.a = true;
            EventReport.a.a(this.b, this.c, this.d, config);
            IBroadcastInterceptWrapper broadcastIntercept = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getBroadcastIntercept();
            if (broadcastIntercept != null) {
                broadcastIntercept.onStartBroadcast(new C0029c(config, this.a, this.e));
            } else {
                a(config);
            }
        }

        /* compiled from: LiveDialogManager.kt */
        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/openbroadcast/broadcast/LiveDialogManager$startBroadcast$1$onCreate$1", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastInterceptWrapper$IInterceptResultWrapper;", "onInterceptResult", "", "canBroadcast", "", "message", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
        /* renamed from: com.bytedance.android.openbroadcast.a.d$c$c, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class C0029c implements IBroadcastInterceptWrapper.IInterceptResultWrapper {
            final /* synthetic */ Map<String, String> b;
            final /* synthetic */ w.a c;
            final /* synthetic */ IBroadcastDialogCallbackWrapper d;

            C0029c(Map<String, String> map, w.a aVar, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
                this.b = map;
                this.c = aVar;
                this.d = iBroadcastDialogCallbackWrapper;
            }

            @Override // com.bytedance.android.openbroadcast.wrapper.IBroadcastInterceptWrapper.IInterceptResultWrapper
            public void onInterceptResult(boolean canBroadcast, String message) {
                com.bytedance.android.openbroadcast.broadcast.util.e.a("onInterceptResult");
                if (canBroadcast) {
                    c.this.a(this.b);
                    return;
                }
                this.c.a = false;
                this.d.onError(-10005, message);
                String str = message;
                if (str == null || str.length() == 0) {
                    au.b("开播人数已满，请稍后再试");
                } else {
                    au.b(message);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Map<String, String> map) {
            HashMap hashMap = new HashMap();
            String str = map.get(LynxVideoManagerLite.COVER);
            String str2 = map.get(AppConstants.BUNDLE_TITLE);
            String str3 = str;
            if (!(str3 == null || str3.length() == 0)) {
                hashMap.put("cover_uri", str);
            } else {
                CharSequence charSequence = (CharSequence) this.f.a_;
                if (!(charSequence == null || charSequence.length() == 0)) {
                    hashMap.put("cover_uri", this.f.a);
                }
            }
            HashMap hashMap2 = hashMap;
            hashMap2.put(AppConstants.BUNDLE_TITLE, str2);
            com.bytedance.android.openbroadcast.broadcast.util.e.a(LiveDialogManager.b(this.d, this.b, this.c, this.g, this.h, this.i, this.j, this.e, this.k, this.l, this.a, this.m, false, hashMap2, map));
        }

        public void onCancel() {
            this.j.a = null;
            this.e.onCancel();
        }

        public void onError(int errorCode, String errorMsg) {
            this.e.onError(errorCode, errorMsg);
        }

        public void onInternalError(int errorCode, String errorMsg) {
            com.bytedance.android.live.core.b_.a.e("LiveDialogManager", "onInternalError[code:" + errorCode + ", msg:" + errorMsg + ']');
            TTLogger.w("LiveDialogManager", "onError[code:" + errorCode + ", msg:" + errorMsg + ']');
        }

        public void onEvent(int code) {
            this.k.a = null;
            LiveDialogManager liveDialogManager = LiveDialogManager.a;
            LiveDialogManager.b = null;
            LiveDialogManager liveDialogManager2 = LiveDialogManager.a;
            LiveDialogManager.c = null;
            RoomPingAnchor roomPingAnchor = this.l;
            if (roomPingAnchor != null) {
                roomPingAnchor.c();
            }
            this.e.onEvent(code);
        }

        public void onClose() {
            String str = (String) this.k.a;
            this.k.a = null;
            LiveDialogManager liveDialogManager = LiveDialogManager.a;
            LiveDialogManager.b = null;
            LiveDialogManager liveDialogManager2 = LiveDialogManager.a;
            LiveDialogManager.c = null;
            RoomPingAnchor roomPingAnchor = this.l;
            if (roomPingAnchor != null) {
                roomPingAnchor.c();
            }
            com.bytedance.android.openbroadcast.broadcast.util.e.a(new a(str, this.d, this.h));
            this.e.onClose();
        }

        public void clickMore() {
            this.e.onMoreClick();
        }

        public boolean canAttach(Activity activity) {
            kotlin.jvm.internal.l.e(activity, "activity");
            return this.e.canAttach(com.bytedance.android.openbroadcast.broadcast.util.f.a(activity));
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ IOuterBroadcastDialog a;

        public a(IOuterBroadcastDialog iOuterBroadcastDialog) {
            this.a = iOuterBroadcastDialog;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.destroy();
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$runInBackground$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        final /* synthetic */ SharedPreferences a;
        final /* synthetic */ Map b;
        final /* synthetic */ w.d c;
        final /* synthetic */ Runnable d;
        final /* synthetic */ IBroadcastDialogCallbackWrapper e;
        final /* synthetic */ w.d f;
        final /* synthetic */ RoomPingAnchor g;

        public b(SharedPreferences sharedPreferences, Map map, w.d dVar, Runnable runnable, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, w.d dVar2, RoomPingAnchor roomPingAnchor) {
            this.a = sharedPreferences;
            this.b = map;
            this.c = dVar;
            this.d = runnable;
            this.e = iBroadcastDialogCallbackWrapper;
            this.f = dVar2;
            this.g = roomPingAnchor;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ResumeLiveRespWrapper a = LiveRequestManager.a.a();
            if (!com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
                com.bytedance.android.openbroadcast.broadcast.util.e.b(new h(a, this.a, this.b, this.c, this.d, this.e, this.f, this.g));
                return;
            }
            if (a == null) {
                LiveDialogManager.b(this.e);
                return;
            }
            if (a.getRoomId() > 0) {
                String pushUrl = a.getPushUrl();
                if (!(pushUrl == null || pushUrl.length() == 0)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IPerformanceManager.Params.room_id, a.getRoomId());
                    jSONObject.put("rtmpPushUrl", a.getPushUrl());
                    jSONObject.put("statusCode", a.getStatusCode());
                    jSONObject.put("prompts", a.getPrompts());
                    jSONObject.put("resume_room", true);
                    String string = this.a.getString("room_config_" + a.getRoomId(), "");
                    String str = string;
                    if (!(str == null || str.length() == 0)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(string);
                            String optString = jSONObject2.optString("open_room_id");
                            a.setOpenRoomId(optString);
                            a.setExtraParams(jSONObject2.optString("extraParams"));
                            jSONObject.put("open_room_id", optString);
                            jSONObject.put("createExtra", jSONObject2.optJSONObject("createExtra"));
                            jSONObject.put("hide_switch", jSONObject2.optBoolean("hide_switch"));
                            jSONObject.put("more_switch", jSONObject2.optBoolean("hide_switch"));
                            Map map = this.b;
                            if (!(map == null || map.isEmpty())) {
                                jSONObject.put("hostConfigInfo", new JSONObject(this.b));
                            }
                            ((IOuterBroadcastDialog) this.c.a).showContinueBroadcastDialog(new d(this.e, a, this.c, jSONObject, this.f, this.g, this.d));
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
            com.bytedance.android.openbroadcast.broadcast.util.e.a(this.d);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements Runnable {
        final /* synthetic */ StartLiveRespWrapper a;
        final /* synthetic */ w.d b;
        final /* synthetic */ SharedPreferences c;
        final /* synthetic */ Map d;
        final /* synthetic */ w.d e;
        final /* synthetic */ IBroadcastDialogCallbackWrapper f;
        final /* synthetic */ w.d g;
        final /* synthetic */ RoomPingAnchor h;
        final /* synthetic */ w.a i;
        final /* synthetic */ Map j;
        final /* synthetic */ Map k;
        final /* synthetic */ boolean l;
        final /* synthetic */ LiveAngleWrapper m;
        final /* synthetic */ CamTypeWrapper n;
        final /* synthetic */ Activity o;

        public g(StartLiveRespWrapper startLiveRespWrapper, w.d dVar, SharedPreferences sharedPreferences, Map map, w.d dVar2, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, w.d dVar3, RoomPingAnchor roomPingAnchor, w.a aVar, Map map2, Map map3, boolean z, LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, Activity activity) {
            this.a = startLiveRespWrapper;
            this.b = dVar;
            this.c = sharedPreferences;
            this.d = map;
            this.e = dVar2;
            this.f = iBroadcastDialogCallbackWrapper;
            this.g = dVar3;
            this.h = roomPingAnchor;
            this.i = aVar;
            this.j = map2;
            this.k = map3;
            this.l = z;
            this.m = liveAngleWrapper;
            this.n = camTypeWrapper;
            this.o = activity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            StartLiveRespWrapper startLiveRespWrapper = this.a;
            if (startLiveRespWrapper == null) {
                LiveDialogManager.b(this.f);
            } else if (startLiveRespWrapper.getStatusCode() == 20054) {
                Object obj = this.b.a;
                kotlin.jvm.internal.l.a(obj);
                ((IOuterBroadcastDialog) obj).showPrePrivacyDialog(new e(this.i, this.j, this.k, this.f, this.l, this.m, this.n, this.b, this.c, this.d, this.e, this.g, this.h, this.o));
            } else {
                if (this.a.getStatusCode() == 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("open_room_id", this.a.getOpenRoomId());
                    jSONObject.put("rtmpPushUrl", this.a.getRtmpPushUrl());
                    jSONObject.put(IPerformanceManager.Params.room_id, this.a.getRoomId());
                    jSONObject.put("statusCode", this.a.getStatusCode());
                    jSONObject.put("prompts", this.a.getPrompts());
                    jSONObject.put("createExtra", this.a.getCreateExtra());
                    jSONObject.put("extraParams", this.a.getExtraParams());
                    JSONObject createExtra = this.a.getCreateExtra();
                    if (createExtra != null) {
                        jSONObject.put("hide_switch", createExtra.optBoolean("minimize"));
                        jSONObject.put("more_switch", createExtra.optBoolean("more"));
                    }
                    this.c.edit().putString("room_config_" + this.a.getRoomId(), jSONObject.toString()).apply();
                    Map map = this.d;
                    if (map != null && !map.isEmpty()) {
                        r2 = 0;
                    }
                    if (r2 == 0) {
                        jSONObject.put("hostConfigInfo", new JSONObject(this.d));
                    }
                    Dialog dialog = (Dialog) this.e.a;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    this.e.a = null;
                    this.f.onCreateResult(this.a);
                    Object obj2 = this.b.a;
                    kotlin.jvm.internal.l.a(obj2);
                    ((IOuterBroadcastDialog) obj2).beginBroadcast(jSONObject);
                    this.g.a = this.a.getOpenRoomId();
                    LiveDialogManager liveDialogManager = LiveDialogManager.a;
                    LiveDialogManager.b = (String) this.g.a;
                    LiveDialogManager liveDialogManager2 = LiveDialogManager.a;
                    Object obj3 = this.b.a;
                    kotlin.jvm.internal.l.a(obj3);
                    LiveDialogManager.c = new WeakReference(obj3);
                    RoomPingAnchor roomPingAnchor = this.h;
                    if (roomPingAnchor != null) {
                        roomPingAnchor.a((String) this.g.a);
                    }
                } else {
                    int statusCode = this.a.getStatusCode();
                    r2 = statusCode != -10004 ? statusCode != 4003033 ? statusCode != 4019007 ? -1 : 2 : 3 : 1;
                    if (r2 <= 0) {
                        LiveDialogManager.b(this.f, this.a);
                    } else {
                        Object obj4 = this.b.a;
                        kotlin.jvm.internal.l.a(obj4);
                        ((IOuterBroadcastDialog) obj4).showJumpDouyinDialog(r2, new f(this.o, this.l, this.f, this.a));
                    }
                }
            }
            this.i.a = false;
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements Runnable {
        final /* synthetic */ ResumeLiveRespWrapper a;
        final /* synthetic */ SharedPreferences b;
        final /* synthetic */ Map c;
        final /* synthetic */ w.d d;
        final /* synthetic */ Runnable e;
        final /* synthetic */ IBroadcastDialogCallbackWrapper f;
        final /* synthetic */ w.d g;
        final /* synthetic */ RoomPingAnchor h;

        public h(ResumeLiveRespWrapper resumeLiveRespWrapper, SharedPreferences sharedPreferences, Map map, w.d dVar, Runnable runnable, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, w.d dVar2, RoomPingAnchor roomPingAnchor) {
            this.a = resumeLiveRespWrapper;
            this.b = sharedPreferences;
            this.c = map;
            this.d = dVar;
            this.e = runnable;
            this.f = iBroadcastDialogCallbackWrapper;
            this.g = dVar2;
            this.h = roomPingAnchor;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ResumeLiveRespWrapper resumeLiveRespWrapper = this.a;
            if (resumeLiveRespWrapper == null) {
                LiveDialogManager.b(this.f);
                return;
            }
            if (resumeLiveRespWrapper.getRoomId() > 0) {
                String pushUrl = this.a.getPushUrl();
                if (!(pushUrl == null || pushUrl.length() == 0)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IPerformanceManager.Params.room_id, this.a.getRoomId());
                    jSONObject.put("rtmpPushUrl", this.a.getPushUrl());
                    jSONObject.put("statusCode", this.a.getStatusCode());
                    jSONObject.put("prompts", this.a.getPrompts());
                    jSONObject.put("resume_room", true);
                    String string = this.b.getString("room_config_" + this.a.getRoomId(), "");
                    String str = string;
                    if (!(str == null || str.length() == 0)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(string);
                            String optString = jSONObject2.optString("open_room_id");
                            this.a.setOpenRoomId(optString);
                            this.a.setExtraParams(jSONObject2.optString("extraParams"));
                            jSONObject.put("open_room_id", optString);
                            jSONObject.put("createExtra", jSONObject2.optJSONObject("createExtra"));
                            jSONObject.put("hide_switch", jSONObject2.optBoolean("hide_switch"));
                            jSONObject.put("more_switch", jSONObject2.optBoolean("hide_switch"));
                            Map map = this.c;
                            if (!(map == null || map.isEmpty())) {
                                jSONObject.put("hostConfigInfo", new JSONObject(this.c));
                            }
                            ((IOuterBroadcastDialog) this.d.a).showContinueBroadcastDialog(new d(this.f, this.a, this.d, jSONObject, this.g, this.h, this.e));
                            return;
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            }
            com.bytedance.android.openbroadcast.broadcast.util.e.a(this.e);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements Runnable {
        final /* synthetic */ IBroadcastDialogCallbackWrapper a;

        public i(IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
            this.a = iBroadcastDialogCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveDialogManager.b(this.a);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j implements Runnable {
        final /* synthetic */ CreateInfoResp a;
        final /* synthetic */ IBroadcastDialogCallbackWrapper b;

        public j(CreateInfoResp createInfoResp, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
            this.a = createInfoResp;
            this.b = iBroadcastDialogCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveDialogManager.b(this.b, this.a);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k implements Runnable {
        final /* synthetic */ IBroadcastDialogCallbackWrapper a;

        public k(IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
            this.a = iBroadcastDialogCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveDialogManager.b(this.a);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class l implements Runnable {
        final /* synthetic */ AccountInfoRespWrapper a;
        final /* synthetic */ IBroadcastDialogCallbackWrapper b;

        public l(AccountInfoRespWrapper accountInfoRespWrapper, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper) {
            this.a = accountInfoRespWrapper;
            this.b = iBroadcastDialogCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveDialogManager.b(this.b, this.a);
        }
    }

    /* compiled from: ThreadUtils.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/openbroadcast/broadcast/util/ThreadUtilsKt$postRunInMainThread$1"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class m implements Runnable {
        final /* synthetic */ w.d a;
        final /* synthetic */ w.d b;
        final /* synthetic */ JSONObject c;

        public m(w.d dVar, w.d dVar2, JSONObject jSONObject) {
            this.a = dVar;
            this.b = dVar2;
            this.c = jSONObject;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a = ((IOuterBroadcastDialog) this.b.a).showPreSettingsDialog(this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDialogManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e<T, R> implements Callback {
        final /* synthetic */ w.a a;
        final /* synthetic */ Map<String, String> b;
        final /* synthetic */ Map<String, String> c;
        final /* synthetic */ IBroadcastDialogCallbackWrapper d;
        final /* synthetic */ boolean e;
        final /* synthetic */ LiveAngleWrapper f;
        final /* synthetic */ CamTypeWrapper g;
        final /* synthetic */ w.d<IOuterBroadcastDialog> h;
        final /* synthetic */ SharedPreferences i;
        final /* synthetic */ Map<String, String> j;
        final /* synthetic */ w.d<Dialog> k;
        final /* synthetic */ w.d<String> l;
        final /* synthetic */ RoomPingAnchor m;
        final /* synthetic */ Activity n;

        e(w.a aVar, Map<String, String> map, Map<String, String> map2, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, boolean z, LiveAngleWrapper liveAngleWrapper, CamTypeWrapper camTypeWrapper, w.d<IOuterBroadcastDialog> dVar, SharedPreferences sharedPreferences, Map<String, String> map3, w.d<Dialog> dVar2, w.d<String> dVar3, RoomPingAnchor roomPingAnchor, Activity activity) {
            this.a = aVar;
            this.b = map;
            this.c = map2;
            this.d = iBroadcastDialogCallbackWrapper;
            this.e = z;
            this.f = liveAngleWrapper;
            this.g = camTypeWrapper;
            this.h = dVar;
            this.i = sharedPreferences;
            this.j = map3;
            this.k = dVar2;
            this.l = dVar3;
            this.m = roomPingAnchor;
            this.n = activity;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Boolean) obj);
            return ab.a;
        }

        public final void a(Boolean bool) {
            kotlin.jvm.internal.l.c(bool, "it");
            if (bool.booleanValue()) {
                this.a.a = true;
                com.bytedance.android.openbroadcast.broadcast.util.e.a(LiveDialogManager.b(this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.d, this.l, this.m, this.a, this.n, true, this.b, this.c));
            } else {
                this.d.onCancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveDialogManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f<T, R> implements Callback {
        final /* synthetic */ Activity a;
        final /* synthetic */ boolean b;
        final /* synthetic */ IBroadcastDialogCallbackWrapper c;
        final /* synthetic */ StartLiveRespWrapper d;

        f(Activity activity, boolean z, IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, StartLiveRespWrapper startLiveRespWrapper) {
            this.a = activity;
            this.b = z;
            this.c = iBroadcastDialogCallbackWrapper;
            this.d = startLiveRespWrapper;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Boolean) obj);
            return ab.a;
        }

        public final void a(Boolean bool) {
            kotlin.jvm.internal.l.c(bool, "it");
            if (bool.booleanValue()) {
                if (!JumpDouyinUtils.a.a(this.a, this.b)) {
                    au.b("未安装抖音 APP");
                }
                this.c.onError(this.d.getStatusCode(), this.d.getPrompts());
                return;
            }
            this.c.onCancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        if ((r5 == null || r5.length() == 0) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(kotlin.jvm.internal.w.d r7, java.util.Map r8, com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper r9, kotlin.jvm.internal.w.d r10, kotlin.jvm.internal.w.d r11) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.openbroadcast.broadcast.LiveDialogManager.a(kotlin.jvm.internal.w$d, java.util.Map, com.bytedance.android.openbroadcast.wrapper.IBroadcastDialogCallbackWrapper, kotlin.jvm.internal.w$d, kotlin.jvm.internal.w$d):void");
    }

    /* compiled from: LiveDialogManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "", "invoke", "(Ljava/lang/Boolean;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* renamed from: com.bytedance.android.openbroadcast.a.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d<T, R> implements Callback {
        final /* synthetic */ IBroadcastDialogCallbackWrapper a;
        final /* synthetic */ ResumeLiveRespWrapper b;
        final /* synthetic */ w.d<IOuterBroadcastDialog> c;
        final /* synthetic */ JSONObject d;
        final /* synthetic */ w.d<String> e;
        final /* synthetic */ RoomPingAnchor f;
        final /* synthetic */ Runnable g;

        d(IBroadcastDialogCallbackWrapper iBroadcastDialogCallbackWrapper, ResumeLiveRespWrapper resumeLiveRespWrapper, w.d<IOuterBroadcastDialog> dVar, JSONObject jSONObject, w.d<String> dVar2, RoomPingAnchor roomPingAnchor, Runnable runnable) {
            this.a = iBroadcastDialogCallbackWrapper;
            this.b = resumeLiveRespWrapper;
            this.c = dVar;
            this.d = jSONObject;
            this.e = dVar2;
            this.f = roomPingAnchor;
            this.g = runnable;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Boolean bool) {
            kotlin.jvm.internal.l.c(bool, "it");
            if (bool.booleanValue()) {
                this.a.onContinueResult(this.b);
                ((IOuterBroadcastDialog) this.c.a).beginBroadcast(this.d);
                this.e.a = this.b.getOpenRoomId();
                LiveDialogManager liveDialogManager = LiveDialogManager.a;
                LiveDialogManager.b = (String) this.e.a;
                LiveDialogManager liveDialogManager2 = LiveDialogManager.a;
                LiveDialogManager.c = new WeakReference(this.c.a);
                RoomPingAnchor roomPingAnchor = this.f;
                if (roomPingAnchor == null) {
                    return null;
                }
                roomPingAnchor.a((String) this.e.a);
                return ab.a;
            }
            com.bytedance.android.openbroadcast.broadcast.util.e.a(this.g);
            return ab.a;
        }
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.e(str, "openRoomId");
        if (kotlin.jvm.internal.l.a(str, b)) {
            WeakReference<IOuterBroadcastDialog> weakReference = c;
            IOuterBroadcastDialog iOuterBroadcastDialog = weakReference != null ? weakReference.get() : null;
            b = null;
            c = null;
            if (iOuterBroadcastDialog != null) {
                if (com.bytedance.android.openbroadcast.broadcast.util.e.a()) {
                    iOuterBroadcastDialog.destroy();
                } else {
                    com.bytedance.android.openbroadcast.broadcast.util.e.b(new a(iOuterBroadcastDialog));
                }
            }
        }
    }
}
