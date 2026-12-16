package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: RoomError.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0013\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0013\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'(¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "", "()V", "AUDIENCE_BAN", "BACKGROUND_TIMEOUT", "EMPTY_URL", "ENTER_FAILED", "FETCH_FAILED", "FINAL_CLEANUP", "HOST_INTERCEPTED", "JUMP_TO_OTHER", "JUMP_TO_OTHER_MIX_ROOM", "LIVE_END", "LIVE_END_NO_INTERCEPT", "MEDIA_END", "PING_KICK_OUT", "PING_LOST_FOCUS", "PLAYER_ERROR", "STOP_WITHOUT_RELEASE_PLAYER", "USER_CLOSE", "USER_KICK_OUT", "WATCHER_KIT_OUT", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$ENTER_FAILED;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$EMPTY_URL;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$PING_KICK_OUT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$PING_LOST_FOCUS;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$BACKGROUND_TIMEOUT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$AUDIENCE_BAN;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$MEDIA_END;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$USER_CLOSE;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$USER_KICK_OUT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$WATCHER_KIT_OUT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$JUMP_TO_OTHER;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$PLAYER_ERROR;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$JUMP_TO_OTHER_MIX_ROOM;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$STOP_WITHOUT_RELEASE_PLAYER;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$FINAL_CLEANUP;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$FETCH_FAILED;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$LIVE_END;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$LIVE_END_NO_INTERCEPT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$HOST_INTERCEPTED;", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class EndReason {

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$ENTER_FAILED;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ENTER_FAILED extends EndReason {
        public static final ENTER_FAILED INSTANCE = new ENTER_FAILED();

        private ENTER_FAILED() {
            super(null);
        }
    }

    private EndReason() {
    }

    public /* synthetic */ EndReason(g gVar) {
        this();
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$EMPTY_URL;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class EMPTY_URL extends EndReason {
        public static final EMPTY_URL INSTANCE = new EMPTY_URL();

        private EMPTY_URL() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$PING_KICK_OUT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class PING_KICK_OUT extends EndReason {
        public static final PING_KICK_OUT INSTANCE = new PING_KICK_OUT();

        private PING_KICK_OUT() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$PING_LOST_FOCUS;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class PING_LOST_FOCUS extends EndReason {
        public static final PING_LOST_FOCUS INSTANCE = new PING_LOST_FOCUS();

        private PING_LOST_FOCUS() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$BACKGROUND_TIMEOUT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class BACKGROUND_TIMEOUT extends EndReason {
        public static final BACKGROUND_TIMEOUT INSTANCE = new BACKGROUND_TIMEOUT();

        private BACKGROUND_TIMEOUT() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$AUDIENCE_BAN;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class AUDIENCE_BAN extends EndReason {
        public static final AUDIENCE_BAN INSTANCE = new AUDIENCE_BAN();

        private AUDIENCE_BAN() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$MEDIA_END;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class MEDIA_END extends EndReason {
        public static final MEDIA_END INSTANCE = new MEDIA_END();

        private MEDIA_END() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$USER_CLOSE;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class USER_CLOSE extends EndReason {
        public static final USER_CLOSE INSTANCE = new USER_CLOSE();

        private USER_CLOSE() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$USER_KICK_OUT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class USER_KICK_OUT extends EndReason {
        public static final USER_KICK_OUT INSTANCE = new USER_KICK_OUT();

        private USER_KICK_OUT() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$WATCHER_KIT_OUT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class WATCHER_KIT_OUT extends EndReason {
        public static final WATCHER_KIT_OUT INSTANCE = new WATCHER_KIT_OUT();

        private WATCHER_KIT_OUT() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$JUMP_TO_OTHER;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class JUMP_TO_OTHER extends EndReason {
        public static final JUMP_TO_OTHER INSTANCE = new JUMP_TO_OTHER();

        private JUMP_TO_OTHER() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$PLAYER_ERROR;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class PLAYER_ERROR extends EndReason {
        public static final PLAYER_ERROR INSTANCE = new PLAYER_ERROR();

        private PLAYER_ERROR() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$JUMP_TO_OTHER_MIX_ROOM;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class JUMP_TO_OTHER_MIX_ROOM extends EndReason {
        public static final JUMP_TO_OTHER_MIX_ROOM INSTANCE = new JUMP_TO_OTHER_MIX_ROOM();

        private JUMP_TO_OTHER_MIX_ROOM() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$STOP_WITHOUT_RELEASE_PLAYER;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class STOP_WITHOUT_RELEASE_PLAYER extends EndReason {
        public static final STOP_WITHOUT_RELEASE_PLAYER INSTANCE = new STOP_WITHOUT_RELEASE_PLAYER();

        private STOP_WITHOUT_RELEASE_PLAYER() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$FINAL_CLEANUP;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class FINAL_CLEANUP extends EndReason {
        public static final FINAL_CLEANUP INSTANCE = new FINAL_CLEANUP();

        private FINAL_CLEANUP() {
            super(null);
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$FETCH_FAILED;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", LynxMonitorModule.ERROR_CODE, "", "(I)V", "getErrorCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class FETCH_FAILED extends EndReason {
        private final int errorCode;

        public static /* synthetic */ FETCH_FAILED copy$default(FETCH_FAILED fetch_failed, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = fetch_failed.errorCode;
            }
            return fetch_failed.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getErrorCode() {
            return this.errorCode;
        }

        public final FETCH_FAILED copy(int errorCode) {
            return new FETCH_FAILED(errorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, FETCH_FAILED.class)) {
                return this.errorCode == ((FETCH_FAILED) ZeusTransformUtils.preCheckCast(other, FETCH_FAILED.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).errorCode;
            }
            return false;
        }

        public int hashCode() {
            return this.errorCode;
        }

        public String toString() {
            return "FETCH_FAILED(errorCode=" + this.errorCode + ")";
        }

        public FETCH_FAILED(int i) {
            super(null);
            this.errorCode = i;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$LIVE_END;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "showEndPage", "", "(Z)V", "getShowEndPage", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class LIVE_END extends EndReason {
        private final boolean showEndPage;

        public LIVE_END() {
            this(false, 1, null);
        }

        public static /* synthetic */ LIVE_END copy$default(LIVE_END live_end, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = live_end.showEndPage;
            }
            return live_end.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowEndPage() {
            return this.showEndPage;
        }

        public final LIVE_END copy(boolean showEndPage) {
            return new LIVE_END(showEndPage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, LIVE_END.class)) {
                return this.showEndPage == ((LIVE_END) ZeusTransformUtils.preCheckCast(other, LIVE_END.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showEndPage;
            }
            return false;
        }

        public int hashCode() {
            boolean z = this.showEndPage;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "LIVE_END(showEndPage=" + this.showEndPage + ")";
        }

        public LIVE_END(boolean z) {
            super(null);
            this.showEndPage = z;
        }

        public /* synthetic */ LIVE_END(boolean z, int i, g gVar) {
            this((i & 1) != 0 ? true : z);
        }

        public final boolean getShowEndPage() {
            return this.showEndPage;
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$LIVE_END_NO_INTERCEPT;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "showEndPage", "", "(Z)V", "getShowEndPage", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class LIVE_END_NO_INTERCEPT extends EndReason {
        private final boolean showEndPage;

        public LIVE_END_NO_INTERCEPT() {
            this(false, 1, null);
        }

        public static /* synthetic */ LIVE_END_NO_INTERCEPT copy$default(LIVE_END_NO_INTERCEPT live_end_no_intercept, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = live_end_no_intercept.showEndPage;
            }
            return live_end_no_intercept.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowEndPage() {
            return this.showEndPage;
        }

        public final LIVE_END_NO_INTERCEPT copy(boolean showEndPage) {
            return new LIVE_END_NO_INTERCEPT(showEndPage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, LIVE_END_NO_INTERCEPT.class)) {
                return this.showEndPage == ((LIVE_END_NO_INTERCEPT) ZeusTransformUtils.preCheckCast(other, LIVE_END_NO_INTERCEPT.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showEndPage;
            }
            return false;
        }

        public int hashCode() {
            boolean z = this.showEndPage;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "LIVE_END_NO_INTERCEPT(showEndPage=" + this.showEndPage + ")";
        }

        public LIVE_END_NO_INTERCEPT(boolean z) {
            super(null);
            this.showEndPage = z;
        }

        public /* synthetic */ LIVE_END_NO_INTERCEPT(boolean z, int i, g gVar) {
            this((i & 1) != 0 ? true : z);
        }

        public final boolean getShowEndPage() {
            return this.showEndPage;
        }
    }

    /* compiled from: RoomError.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/EndReason$HOST_INTERCEPTED;", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "()V", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class HOST_INTERCEPTED extends EndReason {
        public static final HOST_INTERCEPTED INSTANCE = new HOST_INTERCEPTED();

        private HOST_INTERCEPTED() {
            super(null);
        }
    }
}
