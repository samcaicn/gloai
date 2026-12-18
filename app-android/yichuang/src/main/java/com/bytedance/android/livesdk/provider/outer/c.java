package com.bytedance.android.livesdk.provider.outer;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.outer.ILiveStatusListenerWrapper;
import com.bytedance.android.live.base.api.outer.ILiveViewWrapper;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.al.h;
import com.bytedance.android.livesdk.live.api.DislikeApi;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.preview.LiveAdHelper;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;

/* compiled from: LivePreviewView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c implements ILiveViewWrapper {
    private final PreviewerView a;
    private long b;
    private String c;
    private String d;
    private String e;
    private Disposable f;
    private String g;
    private String h;
    private String i;
    private boolean j;
    private Room k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private long r;
    private boolean s;
    private boolean t;
    private ILiveStatusListenerWrapper u;
    private final Runnable v;

    public c(Context context, Bundle bundle, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = 0L;
        this.c = "homepage_hot";
        this.d = "live_3rd";
        this.e = Room.USER_FROM_TIMELINE;
        this.f = null;
        this.g = "";
        this.h = null;
        this.i = null;
        this.j = false;
        this.k = null;
        this.l = true;
        this.m = false;
        this.n = false;
        this.o = false;
        this.p = false;
        this.q = false;
        this.r = 0L;
        this.s = false;
        this.t = false;
        this.u = null;
        this.v = new Runnable() { // from class: com.bytedance.android.livesdk.provider.outer.c.1
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.k == null || TextUtils.isEmpty(c.this.g)) {
                    Toast.makeText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "进房失败", 0).show();
                } else {
                    c cVar = c.this;
                    cVar.a(cVar.k);
                }
            }
        };
        if (bundle != null) {
            this.c = bundle.getString("enter_from_merge", this.c);
            this.d = bundle.getString("enter_method", this.d);
            this.e = bundle.getString("open_room_id", this.e);
            this.b = bundle.getLong("scene", this.b);
            this.g = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, this.g);
            this.s = bundle.getBoolean("smooth_enter", false);
            this.h = bundle.getString(ILiveRoomPlayFragment.DATA_LIVE_EFFECT_AD_LOG_EXTRA_STRING, null);
            this.i = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB);
        }
        this.a = new PreviewerView(context2, z);
        a();
    }

    private void a() {
        if (this.j) {
            return;
        }
        this.j = true;
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            this.f.dispose();
        }
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_no_network, "string", "ttlive_live_no_network"));
        } else {
            this.f = ((LiveOpenApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LiveOpenApi.class), LiveOpenApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRoomByOpenRoomId(this.e, "pre_enter").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.provider.outer.-$$Lambda$c$45SZ8ZkFyRNN-79PCJGSFQUHmNk
                public final void accept(Object obj) {
                    c.this.b((com.bytedance.android.live.network.response.d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.provider.outer.-$$Lambda$c$cgui8K0ockoL6f-Qvlj9HN8oLuE
                public final void accept(Object obj) {
                    c.this.b((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.j = false;
        if (dVar.data != null) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.k = room;
            if (TextUtils.isEmpty(room.adRawString) && !TextUtils.isEmpty(this.h)) {
                this.k.adRawString = this.h;
            }
            this.l = true;
            b();
            return;
        }
        if (this.q) {
            this.v.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        this.j = false;
        this.q = false;
        if (this.u == null || th == null) {
            return;
        }
        b a = b.a(th, "ILiveView:fetchRoom", "fetch_room");
        if (a.a == 30003 || a.a == 10011) {
            this.l = false;
            this.u.onRoomInvalid();
        }
        this.u.onError(a.toString());
    }

    private void b() {
        if (this.p) {
            reportShow();
        }
        if (this.q) {
            this.v.run();
            return;
        }
        if (this.n) {
            stream();
        }
        if (this.o) {
            show();
        }
    }

    public View getView() {
        return this.a;
    }

    public void stream() {
        if (!this.l) {
            ILiveStatusListenerWrapper iLiveStatusListenerWrapper = this.u;
            if (iLiveStatusListenerWrapper != null) {
                iLiveStatusListenerWrapper.onRoomInvalid();
                return;
            }
            return;
        }
        if (this.k != null) {
            this.n = false;
            this.r = System.currentTimeMillis();
            this.a.a(this.k, this.s);
        } else {
            this.n = true;
            if (this.j) {
                return;
            }
            a();
        }
    }

    public void show() {
        this.m = false;
        if (this.k != null) {
            this.o = false;
            this.a.a();
        } else {
            this.o = true;
        }
    }

    public void reportShow() {
        if (this.k != null) {
            this.p = false;
            d();
        } else {
            this.p = true;
        }
    }

    public void release() {
        this.n = false;
        this.o = false;
        this.q = false;
        this.a.a(this.m && this.s);
        if (this.r > 0) {
            f();
        }
        this.r = 0L;
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            this.f.dispose();
        }
        this.f = null;
        this.j = false;
    }

    public void setMute(boolean z) {
        this.a.setMute(z);
    }

    public void openLive() {
        if (this.k != null) {
            this.q = false;
            this.v.run();
        } else {
            this.q = true;
            if (this.j) {
                return;
            }
            a();
        }
    }

    public void onDislike() {
        if (this.k == null) {
            return;
        }
        g();
        ((y) ZeusTransformUtils.preCheckCast(((DislikeApi) ZeusTransformUtils.preCheckCast(h.k().b().a(DislikeApi.class), DislikeApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).dislikeRoomForDouyin(this.k.getId(), this.k.getOwner().getId(), this.g, "", this.c, this.d, "", "", "", "", 1).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.a)), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.provider.outer.-$$Lambda$c$QKqelJMQeHED645XkPXEOpTaxfM
            public final void accept(Object obj) {
                c.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.provider.outer.-$$Lambda$c$ML4wrhaZSywpTlE9c0iRjq52Ytc
            public final void accept(Object obj) {
                c.this.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_dislike_preview_success_douyin, "string", "ttlive_dislike_preview_success_douyin"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        PreviewerView previewerView = this.a;
        if (previewerView == null || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(previewerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return;
        }
        o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), th);
    }

    public void setLiveStatusListener(ILiveStatusListenerWrapper iLiveStatusListenerWrapper) {
        ILiveStatusListenerWrapper iLiveStatusListenerWrapper2 = (ILiveStatusListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveStatusListenerWrapper, ILiveStatusListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.u = iLiveStatusListenerWrapper2;
        this.a.setLiveStatusListener(iLiveStatusListenerWrapper2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Room room) {
        Bundle bundle = new Bundle();
        bundle.putString("anchor_id", room.getOwnerUserId());
        Bundle bundle2 = new Bundle();
        if (this.s) {
            this.a.setShouldDestroy(false);
            bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_SHARE_URL, room.getMultiStreamData());
            bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_ENTER_PREVIEW_SMOOTH, true);
        }
        bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_STREAM_URL, room.buildPullUrl());
        bundle.putString(ILiveRoomPlayFragment.EXTRA_PULL_SDK_PARAMS, room.getSdkParams());
        bundle.putInt(ILiveRoomPlayFragment.EXTRA_STREAM_TYPE, room.getStreamType().ordinal());
        bundle2.putString("enter_from_merge", this.c);
        bundle2.putString("enter_method", this.d);
        bundle2.putString("anchor_id", room.getOwnerUserId());
        bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, this.g);
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && !NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_no_network, "string", "ttlive_live_no_network"));
            return;
        }
        if (!TextUtils.isEmpty(this.h)) {
            room.adRawString = this.h;
        }
        LiveAdHelper.a.a(bundle, room);
        if (!TextUtils.isEmpty(this.i)) {
            bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB, this.i);
        }
        TTLiveSDK.hostService().action().startLive((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), room.getRoomId(), bundle);
        if (this.s && ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class)) {
            ((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).overridePendingTransition(0, 0);
        }
        this.m = true;
        LiveAdHelper.a.b(this.k, -1);
        if (this.t) {
            return;
        }
        e();
    }

    private HashMap<String, String> c() {
        if (this.k != null) {
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put(IPerformanceManager.Params.room_id, this.k.getIdStr());
            hashMap.put(IPerformanceManager.Params.room_type, this.k.isMediaRoom() ? "media" : "normal");
            hashMap.put("action_type", "click");
            hashMap.put("enter_from_merge", this.c);
            hashMap.put("enter_method", this.d);
            hashMap.put("anchor_id", this.k.getOwnerUserId());
            hashMap.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, this.g);
            LiveAdHelper.a.a(hashMap, this.k);
            return hashMap;
        }
        return new HashMap<>();
    }

    private void d() {
        this.t = true;
        if (this.k != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_show", c(), LiveShareLog.class, new s());
            LiveAdHelper.a.a(this.k, (Integer) (-1));
        }
    }

    private void e() {
        if (this.k != null) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_view_enter_without_show", c(), LiveShareLog.class, new s());
        }
    }

    private void f() {
        if (this.k != null) {
            HashMap<String, String> c = c();
            c.put(Api.KEY_DURATION, (System.currentTimeMillis() - this.r) + "");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_live_window_duration_v2", c, LiveShareLog.class, new s());
        }
    }

    private void g() {
        if (this.k != null) {
            HashMap<String, String> c = c();
            c.put(ILiveRoomPlayFragment.EXTRA_ENTER_LOG_PB, this.k.getLog_pb());
            c.put("room_in_or_out", "out");
            c.put("is_ad", TextUtils.isEmpty(this.k.adRawString) ? "no_ad" : "yes_ad");
            if (this.k.extra != null && this.k.extra.xiguaUid != 0) {
                c.put(ILiveRoomPlayFragment.EXTRA_XIGUA_UID, this.k.extra.xiguaUid + "");
            }
            if (this.k.appId != 0) {
                c.put(ILiveRoomPlayFragment.EXTRA_APP_ID, this.k.appId + "");
            }
            com.bytedance.android.livesdk.log.h.a().a("livesdk_dislike", c, new Object[0]);
        }
    }
}
