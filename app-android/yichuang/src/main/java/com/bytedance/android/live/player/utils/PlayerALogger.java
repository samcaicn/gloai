package com.bytedance.android.live.player.utils;

import android.util.Log;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: PlayerALogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/player/utils/PlayerALogger;", "", "()V", "TAG", "", "d", "", "msg", "tag", "e", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PlayerALogger {
    public static final PlayerALogger INSTANCE = new PlayerALogger();
    private static final String TAG = "live_player_middle";

    private PlayerALogger() {
    }

    @JvmStatic
    public static final void d(String msg) {
        ILivePlayerALogger alog;
        l.e(msg, "msg");
        ILivePlayerHostService hostService = LivePlayer.playerService().hostService();
        if (hostService == null || (alog = hostService.alog()) == null) {
            Log.d(TAG, msg);
        } else {
            alog.d(TAG, msg);
        }
    }

    @JvmStatic
    public static final void e(String msg) {
        ILivePlayerALogger alog;
        l.e(msg, "msg");
        ILivePlayerHostService hostService = LivePlayer.playerService().hostService();
        if (hostService == null || (alog = hostService.alog()) == null) {
            Log.d(TAG, msg);
        } else {
            alog.e(TAG, msg);
        }
    }

    @JvmStatic
    public static final void d(String tag, String msg) {
        ILivePlayerALogger alog;
        l.e(tag, "tag");
        l.e(msg, "msg");
        ILivePlayerHostService hostService = LivePlayer.playerService().hostService();
        if (hostService == null || (alog = hostService.alog()) == null) {
            Log.d(TAG, msg);
        } else {
            alog.d(tag, msg);
        }
    }
}
