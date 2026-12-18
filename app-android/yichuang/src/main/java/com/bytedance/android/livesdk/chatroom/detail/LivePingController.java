package com.bytedance.android.livesdk.chatroom.detail;

import android.os.Handler;
import android.os.Message;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.ping.PingResult;
import com.bytedance.android.livesdkapi.roomplayer.IRoomPingController;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakHandler;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LivePingController implements IRoomPingController, WeakHandler.IHandler {
    private static final int NUM_1000 = 1000;
    private static final String TAG = "LivePingController";
    private Gson gson;
    private long interval;
    private final boolean mFromFeed;
    private final Handler mHandler;
    private final IRoomPingController.PingListener mListener;
    private final long mRoomId;
    private boolean mStarted;
    private final long mStreamId;

    public LivePingController(long j, long j2, boolean z, IRoomPingController.PingListener pingListener) {
        IRoomPingController.PingListener pingListener2 = (IRoomPingController.PingListener) ZeusTransformUtils.wrapperContextForParams(pingListener, IRoomPingController.PingListener.class, "com.byted.broadcast.lite");
        this.mHandler = new WeakHandler(this);
        this.mStarted = false;
        this.interval = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.AUDIENCE_PING_INTERVAL.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
        this.mRoomId = j;
        this.mStreamId = j2;
        this.mFromFeed = z;
        this.mListener = pingListener2;
        this.gson = GsonHelper.get();
    }

    public void start() {
        if (this.mStarted) {
            return;
        }
        this.mStarted = true;
        sendPing();
    }

    public void stop() {
        if (this.mStarted) {
            this.mStarted = false;
            this.mHandler.removeCallbacksAndMessages(null);
        }
    }

    public void handleMsg(Message message) {
        if (this.mStarted) {
            int i = message.what;
            if (i == 7) {
                recvPingReplay(message.obj);
            } else {
                if (i != 8) {
                    return;
                }
                sendPing();
            }
        }
    }

    private void sendPing() {
        if (!this.mStarted || !this.mListener.onPingCheck()) {
            stop();
            com.bytedance.android.livesdk.chatroom.helper.f.b(this.interval);
            return;
        }
        com.bytedance.android.livesdk.chatroom.bl.e.a().a(this.mHandler, this.mRoomId, this.mStreamId, this.mFromFeed, 7);
        long j = this.interval;
        if (j > 0 && j >= ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.AUDIENCE_PING_INTERVAL.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue()) {
            this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(8), this.interval * 1000);
        }
        com.bytedance.android.livesdk.chatroom.helper.f.a(this.interval);
    }

    private void recvPingReplay(Object obj) {
        if (this.mStarted) {
            com.bytedance.android.livesdk.chatroom.helper.f.a(this.interval, obj == null ? "" : obj.toString());
            if (ZeusTransformUtils.instanceOf(obj, com.bytedance.android.live.base.c_.b.class)) {
                int b = ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).b();
                Logger.d(TAG, "ping replay api exception, error code: " + b);
                if (30001 == b || 30003 == b || 30004 == b) {
                    this.mListener.onPingError(b);
                    return;
                } else {
                    if (50002 == b) {
                        this.mListener.onUserNotInRoom();
                        return;
                    }
                    return;
                }
            }
            if (ZeusTransformUtils.instanceOf(obj, PingResult.class)) {
                long currentTimeMillis = System.currentTimeMillis();
                com.bytedance.android.live.core.b_.a.a(2, "pingresult", this.gson.toJson(obj));
                com.bytedance.android.live.core.b_.a.a("pingresultCostTime", String.valueOf(System.currentTimeMillis() - currentTimeMillis));
                PingResult pingResult = (PingResult) ZeusTransformUtils.preCheckCast(obj, PingResult.class, "com.byted.broadcast.lite");
                this.interval = pingResult.getNextPingInterval();
                if (4 == pingResult.getRoomStatus() && pingResult.getRoomId() == this.mRoomId) {
                    this.mListener.onRoomFinished();
                } else if (pingResult.getMosaicStatus() != 0) {
                    this.mListener.onIllegal(pingResult.getRoomId(), pingResult.getMosaicStatus());
                }
            }
        }
    }
}
