package com.bytedance.android.livesdkapi.depend.live;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.util.LiveSdkApiBundleOptUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveRoomIntentBuilder {
    public static Bundle buildBundle(Context context, long j, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, j);
        bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE, str);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        if (bundle != null) {
            bundle2.putBundle(ILiveRoomPlayFragment.EXTRA_BACK_PRE_ROOM_EXTRA, bundle.getBundle(ILiveRoomPlayFragment.EXTRA_BACK_PRE_ROOM_EXTRA));
        }
        return bundle2;
    }

    public static Bundle buildBundle(Bundle bundle, long j, String str, Bundle bundle2) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong(ILiveRoomPlayFragment.EXTRA_ROOM_ID, j);
        bundle.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE, str);
        Bundle bundleBinderData = LiveSdkApiBundleOptUtils.getBundleBinderData(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (bundleBinderData != null) {
            bundleBinderData.putAll(bundle2);
            bundle2 = bundleBinderData;
        }
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
        return bundle;
    }

    public static Bundle buildBundle(Context context, Room room, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE, str);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        bundle2.putBundle(ILiveRoomPlayFragment.EXTRA_ROOM_ARGS, ArgumentsBuilder.buildRoomArgs(room));
        return bundle2;
    }

    public static Bundle buildBundle(OpenRoom openRoom, String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE, str);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        bundle2.putBundle(ILiveRoomPlayFragment.EXTRA_ROOM_ARGS, ArgumentsBuilder.buildRoomArgs(openRoom));
        return bundle2;
    }

    public static Bundle buildBundle(Context context, h hVar, String str, Bundle bundle) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle.getBundle(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_EXTRA_V1);
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.putLong("value", hVar2.getLiveRoomId());
        bundle.putBundle(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_EXTRA_V1, bundle2);
        Bundle bundle3 = new Bundle();
        bundle3.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE, str);
        bundle3.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        bundle3.putBundle(ILiveRoomPlayFragment.EXTRA_ROOM_ARGS, ArgumentsBuilder.buildRoomArgs(hVar2));
        return bundle3;
    }

    public static Bundle buildMultiIntent(Context context, int i, String str, String str2, int i2, boolean z, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(ILiveRoomPlayFragment.EXTRA_IS_MULTI, true);
        bundle2.putInt(ILiveRoomPlayFragment.EXTRA_POSITION, i);
        bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_SOURCE, str);
        bundle2.putString(ILiveRoomPlayFragment.EXTRA_ENTER_FEED_STYLE, str2);
        bundle2.putInt(ILiveRoomPlayFragment.EXTRA_SWIPE_SWITCH_MASK, i2);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        bundle2.putBoolean(ILiveRoomPlayFragment.EXTRA_DISLIKE_ENABLED, z);
        return bundle2;
    }
}
