package com.bytedance.android.livesdk.chatroom.bl;

import android.os.Message;
import com.bytedance.android.livesdkapi.IRoomCreator;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.WeakHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class RoomCreator implements IRoomCreator, WeakHandler.IHandler {
    private static final int MSG_CREATE_ROOM = 1;
    private static final int ROOM_CREATE_ANCHOR_AVATAR_TOO_SMALL = 30011;
    private static final int ROOM_CREATE_ANCHOR_BLOCKED = 30012;
    private static final int ROOM_CREATE_USER_NOT_VERIFIED = 30010;
    private final IRoomCreator.Callback mCallback;
    private final WeakHandler mWeakHandler = new WeakHandler(this);

    public RoomCreator(IRoomCreator.Callback callback) {
        this.mCallback = (IRoomCreator.Callback) ZeusTransformUtils.wrapperContextForParams(callback, IRoomCreator.Callback.class, "com.byted.broadcast.lite");
    }

    public void createRoom(String str, String str2, boolean z) {
        e.a().a(this.mWeakHandler, str, str2, z ? LiveMode.AUDIO : LiveMode.VIDEO, -1, 0L, false, 1);
    }

    public void handleMsg(Message message) {
        if (message.what != 1 || this.mCallback == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(message.obj, Exception.class)) {
            Exception exc = (Exception) ZeusTransformUtils.preCheckCast(message.obj, Exception.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(exc, com.bytedance.android.live.base.c.b.class)) {
                switch (((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(exc, com.bytedance.android.live.base.c.b.class, "com.byted.broadcast.lite")).b()) {
                    case ROOM_CREATE_USER_NOT_VERIFIED /* 30010 */:
                        this.mCallback.onUserNotVerify();
                        return;
                    case ROOM_CREATE_ANCHOR_AVATAR_TOO_SMALL /* 30011 */:
                        this.mCallback.onAvatarTooSmall();
                        return;
                    case ROOM_CREATE_ANCHOR_BLOCKED /* 30012 */:
                        this.mCallback.onAnchorBlocked();
                        return;
                    default:
                        this.mCallback.onFailed(exc);
                        return;
                }
            }
            this.mCallback.onFailed(exc);
            return;
        }
        if (ZeusTransformUtils.instanceOf(message.obj, Room.class)) {
            this.mCallback.onSuccess((Room) ZeusTransformUtils.preCheckCast(message.obj, Room.class, "com.byted.broadcast.lite"));
        }
    }
}
