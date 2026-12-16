package com.bytedance.android.livesdk.chatroom.helper;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: RoomNotFirstFrameHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/helper/RoomNotFirstFrameHelper;", "", "()V", "CODE_LIVE_END", "", "CODE_OTHER", "SCENE_CODE_ACQUAINTANCE_MODE", "SCENE_CODE_AUDIENCE_BANNED", "SCENE_CODE_EMPTY_URL", "SCENE_CODE_JUMP_TO_OTHER", "SCENE_CODE_KICK_OUT_BY_ANCHOR", "SCENE_CODE_PLAYER_ERROR", "SCENE_CODE_ROOM_ENTER_FAILED", "SCENE_CODE_SECRET_USER", "SCENE_CODE_SELF_IN_FRIEND_ROOM", "SCENE_CODE_SELF_IS_ANCHOR", "SCENE_CODE_SLIDE_TO_NEXT", "SCENE_CODE_TEEN_USER", "SCENE_CODE_USER_CANCEL", "SCENE_CODE_USER_CLOSE", "SCENE_CODE_USER_KICK_OUT", "SCENE_CODE_WATCHER_KIT_OUT", "putErrorDetail", "roomError", "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.f.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomNotFirstFrameHelper {
    public static final RoomNotFirstFrameHelper a = new RoomNotFirstFrameHelper();

    private RoomNotFirstFrameHelper() {
    }

    @JvmStatic
    public static final String a(RoomError roomError) {
        l.d(roomError, "roomError");
        EndReason reason = roomError.getReason();
        if (!l.a(reason, EndReason.PLAYER_ERROR.INSTANCE)) {
            if (l.a(reason, EndReason.ENTER_FAILED.INSTANCE)) {
                int errorCode = roomError.getErrorCode();
                if (errorCode == 208) {
                    return "1005";
                }
                if (errorCode == 4003063) {
                    return "3002";
                }
                if (errorCode == 30005) {
                    return "3001";
                }
                if (errorCode != 30006) {
                    switch (errorCode) {
                        case 127:
                            break;
                        case 128:
                            return "2006";
                        case 129:
                            return "2007";
                        default:
                            return "4001";
                    }
                } else if (!n.c((CharSequence) ZeusTransformUtils.preCheckCast(roomError.getErrPrompt(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("私密", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    return "2001";
                }
                return "2005";
            }
            if (ZeusTransformUtils.instanceOf(reason, EndReason.LIVE_END.class) || ZeusTransformUtils.instanceOf(reason, EndReason.LIVE_END_NO_INTERCEPT.class)) {
                return "5001";
            }
            if (!ZeusTransformUtils.instanceOf(reason, EndReason.FETCH_FAILED.class)) {
                return l.a(reason, EndReason.EMPTY_URL.INSTANCE) ? "4002" : l.a(reason, EndReason.PING_KICK_OUT.INSTANCE) ? "2001" : l.a(reason, EndReason.AUDIENCE_BAN.INSTANCE) ? "2003" : l.a(reason, EndReason.WATCHER_KIT_OUT.INSTANCE) ? "2004" : (l.a(reason, EndReason.JUMP_TO_OTHER.INSTANCE) || l.a(reason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) ? "1004" : l.a(reason, EndReason.USER_CLOSE.INSTANCE) ? "1001" : l.a(reason, EndReason.USER_KICK_OUT.INSTANCE) ? "2002" : l.a(reason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE) ? "1003" : "9999";
            }
        }
        return "4003";
    }
}
