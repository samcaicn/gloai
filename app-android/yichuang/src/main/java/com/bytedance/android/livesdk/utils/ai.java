package com.bytedance.android.livesdk.utils;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.base.sp.TTOpenLiveSettingUtil;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.preview.LiveAdHelper;
import com.bytedance.android.livesdkapi.AppLifeCycleMonitor;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.AppLog;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: LiveBackgroundHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ai {
    private static volatile ai a;
    private boolean b = false;
    private Bundle c = null;

    public void a(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (this.b && !bool.booleanValue() && AppLifeCycleMonitor.INSTANCE.isScreenDisplayOn((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            d();
        }
        this.b = bool.booleanValue();
        e();
        c();
        Log.i("live", "isBackground: " + this.b);
    }

    private void c() {
        if (((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h() != 2) {
            return;
        }
        try {
            if (this.b) {
                AppLog.start();
                Log.i("LiveBackgroundHelper", "handlerAppLog: pause");
            } else {
                AppLog.stop();
                Log.i("LiveBackgroundHelper", "handlerAppLog: resume");
            }
        } catch (Throwable th) {
            th.printStackTrace();
            Log.i("LiveBackgroundHelper", "handlerAppLog: " + th.getMessage());
        }
    }

    private void d() {
        if (((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()) {
            f();
        }
    }

    private void e() {
        if (((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g()) {
            try {
                if (this.b) {
                    MSManagerUtils.pause();
                    Log.i("test_sec", "handlerSec: pause");
                } else {
                    MSManagerUtils.resume();
                    Log.i("test_sec", "handlerSec: resume");
                }
            } catch (Throwable th) {
                th.printStackTrace();
                Log.i("test_sec", "handlerSec: " + th.getMessage());
            }
        }
    }

    public void b(Boolean bool) {
        if (bool != null && bool.booleanValue() && AppLifeCycleMonitor.INSTANCE.isScreenDisplayOn((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            f();
        }
    }

    private void f() {
        if (this.c != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            long j = this.c.getLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID);
            if (context != null && j > 0) {
                com.bytedance.android.livesdk.provider.a.a().a(1000, (Object) true);
                TTLiveSDK.hostService().action().startLive(context, j, this.c);
            }
        }
        this.c = null;
    }

    private ai() {
    }

    public void a() {
        AppLifeCycleMonitor.INSTANCE.getAppEnterBackgroundOb().observeForever(new Observer() { // from class: com.bytedance.android.livesdk.utils.-$$Lambda$ai$1y2ikvWfK0x4xPknF-GSlvk3Xds
            public final void onChanged(Object obj) {
                ai.this.a((Boolean) obj);
            }
        });
        AppLifeCycleMonitor.INSTANCE.getAppOnResumeOb().observeForever(new $$Lambda$ai$NRnXIU3QB16hA_hux4elaL7yM(this));
        AppLifeCycleMonitor.INSTANCE.setFixFirstActCheckEnable(((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).i());
        if (((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b() && ((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c()) {
            return;
        }
        TTOpenLiveSettingUtil.settingUpdateFinish.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.utils.-$$Lambda$ai$PFjq5LVZfvGkM_wvjSfAExE4oCM
            public final void accept(Object obj) {
                ai.this.c((Boolean) obj);
            }
        });
    }

    public /* synthetic */ void c(Boolean bool) throws Exception {
        AppLifeCycleMonitor.INSTANCE.setFixFirstActCheckEnable(((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).i());
        if (!((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c()) {
            AppLifeCycleMonitor.INSTANCE.getAppOnResumeOb().removeObserver(new $$Lambda$ai$NRnXIU3QB16hA_hux4elaL7yM(this));
        }
        com.bytedance.android.livesdk.ao.b.gS.setValue(Boolean.valueOf(((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d()));
        com.bytedance.android.livesdk.ao.b.gT.setValue(Boolean.valueOf(((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e()));
        if (((Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gU.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != -1) {
            com.bytedance.android.livesdk.ao.b.gU.setValue(Integer.valueOf(((com.bytedance.android.livesdk.config.LiveToBFeatureConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH.getValue(), com.bytedance.android.livesdk.config.LiveToBFeatureConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f() ? 1 : 0));
        }
    }

    public static ai b() {
        if (a == null) {
            synchronized (ai.class) {
                if (a == null) {
                    a = new ai();
                }
            }
        }
        return a;
    }

    public void a(Bundle bundle, Bundle bundle2, Room room) {
        if (bundle == null || bundle2 == null || room == null) {
            this.c = null;
            return;
        }
        Bundle bundle3 = new Bundle();
        String string = bundle2.containsKey(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID) ? bundle2.getString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, "") : "";
        if (TextUtils.isEmpty(string)) {
            string = room.getRequestId();
        }
        LiveAdHelper.a.a(bundle3, room);
        bundle3.putString("anchor_id", room.getOwnerUserId());
        String string2 = bundle.getString("enter_from_merge", "");
        if (TextUtils.isEmpty(string2)) {
            string2 = bundle2.getString("enter_from_merge", "");
        }
        String string3 = bundle.getString("enter_method", "");
        if (TextUtils.isEmpty(string3)) {
            string3 = bundle2.getString("enter_method", "");
        }
        Bundle bundle4 = new Bundle();
        bundle4.putString("enter_from_merge", string2);
        bundle4.putString("enter_method", string3);
        bundle4.putString("anchor_id", room.getOwnerUserId());
        bundle4.putString(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, string);
        bundle4.putBoolean(ILiveRoomPlayFragment.EXTRA_LIVE_ENTER_NEED_LOG_SHOW, true);
        bundle3.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle4);
        bundle3.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, room.getRoomId());
        String a2 = LiveActivityHelper.a.a();
        if (!TextUtils.isEmpty(a2)) {
            bundle3.putString(ILiveRoomPlayFragment.EXTRA_ENTER_ROOM_ENTER_FROM_TOB, a2);
        }
        this.c = bundle3;
        if (k.a()) {
            Log.i("LiveBackgroundHelper", String.format("playArguments: enter_from_merge=%s; enter_method=%s, roomId=%s, anchor_id=%s, request_id=%s", string2, string3, room.getRoomId() + "", room.getOwnerUserId(), string));
            Log.i("LiveBackgroundHelper", "playArguments: " + bundle2);
            Log.i("LiveBackgroundHelper", "room.adRawString: " + room.adRawString);
            Log.i("LiveBackgroundHelper", "nextArguments: " + this.c);
        }
    }
}
