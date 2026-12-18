package com.bytedance.android.livesdk.player;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.player.room.IRoomPlayer;
import com.bytedance.android.livesdk.player.room.LiveRoomPlayer;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PrePullStreamController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ah {
    public static boolean a(long j, Bundle bundle) {
        Room a;
        ILivePlayerClient a2;
        if (j > 0 && bundle != null) {
            String string = bundle.getString("anchor_id", "");
            Bundle b = LiveBundleOptUtils.b(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
            if (TextUtils.isEmpty(string) && b != null) {
                string = b.getString("anchor_id");
            }
            if (TextUtils.isEmpty(string)) {
                return false;
            }
            LiveMode valueOf = LiveMode.valueOf(bundle.getInt(ILiveRoomPlayFragment.EXTRA_STREAM_TYPE, 0));
            String a3 = LiveBundleOptUtils.a(bundle, ILiveRoomPlayFragment.EXTRA_PULL_STREAM_DATA);
            String string2 = bundle.getString(ILiveRoomPlayFragment.EXTRA_PULL_SHARE_URL);
            String string3 = bundle.getString(ILiveRoomPlayFragment.EXTRA_PULL_DEFAULT_RESOLUTION);
            String string4 = bundle.getString(ILiveRoomPlayFragment.EXTRA_PULL_STREAM_URL);
            String string5 = bundle.getString(ILiveRoomPlayFragment.EXTRA_PULL_SDK_PARAMS);
            if (!TextUtils.isEmpty(string2)) {
                a3 = string2;
            }
            if (TextUtils.isEmpty(a3) || TextUtils.isEmpty(string3)) {
                boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_SCHEMA_ENTER_ROOM_PRE_PULL_SWITCH.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
                String string6 = bundle.getString(ILiveRoomPlayFragment.LIVE_ROOM_DATA);
                if (string6 == null || string6.isEmpty()) {
                    string6 = bundle.getString(ILiveRoomPlayFragment.PANGLE_LIVE_ROOM_DATA);
                    Log.d("PrePullStreamController", "start parse pangle liveRoomData");
                }
                if (!TextUtils.isEmpty(string6) && (a = a(string6)) != null) {
                    a3 = a.getMultiStreamData();
                    string3 = a.getMultiStreamDefaultQualitySdkKey();
                    Log.d("PrePullStreamController", "parse streamData from room");
                }
                if (TextUtils.isEmpty(a3) || TextUtils.isEmpty(string3) || !booleanValue) {
                    Log.d("PrePullStreamController", "clear streamData");
                    a3 = null;
                    string3 = null;
                }
            }
            if ((!TextUtils.isEmpty(a3) && !TextUtils.isEmpty(string3)) || (!TextUtils.isEmpty(string4) && !TextUtils.isEmpty(string5))) {
                String string7 = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_TYPE);
                if (string7 == null) {
                    string7 = a(bundle) ? "draw" : "click";
                }
                String string8 = bundle.getString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE);
                if (bundle.containsKey("enter_from")) {
                    string8 = bundle.getString("enter_from");
                }
                String str = string8 != null ? string8 : "";
                if (!TextUtils.isEmpty(string2)) {
                    return false;
                }
                bundle.putLong(ILiveRoomPlayFragment.EXTRA_START_PULL_STREAM, System.currentTimeMillis());
                bundle.putBoolean(ILiveRoomPlayFragment.EXTRA_LIVE_PRE_PULL_STREAM, true);
                IRoomPlayer curRoomPlayer = LiveRoomPlayer.curRoomPlayer(j, bundle.getBoolean(ILiveRoomPlayFragment.EXTRA_IS_PSEUDO_LIVING, false));
                if (curRoomPlayer.getA() == null) {
                    a2 = curRoomPlayer.createPlayer();
                } else {
                    a2 = curRoomPlayer.getA();
                }
                try {
                    if (!TextUtils.isEmpty(a3) && a2 != null) {
                        a2.stream(new LiveRequest.Builder().streamData(a3).resolution(string3).streamType(valueOf).enterLiveSource(str).enterType(string7).build(), null);
                        Log.d("PrePullStreamController", "start preStream!!!");
                        return true;
                    }
                    return false;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }

    private static Room a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return (Room) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, Room.class), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.b("RoomActionHandler", "parseRoomDataFromString failed");
                e.printStackTrace();
            }
        }
        return null;
    }

    private static boolean a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        if (bundle.getLong(ILiveRoomPlayFragment.EXTRA_LOAD_DURATION_EXTRA, 0L) > 0) {
            return true;
        }
        Bundle b = LiveBundleOptUtils.b(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
        return b != null && b.getLong(ILiveRoomPlayFragment.EXTRA_LOAD_DURATION_EXTRA, 0L) > 0;
    }
}
