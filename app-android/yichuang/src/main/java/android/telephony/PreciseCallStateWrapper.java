package android.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PreciseCallStateWrapper {
    public static final int PRECISE_CALL_STATE_ACTIVE = 1;
    public static final int PRECISE_CALL_STATE_ALERTING = 4;
    public static final int PRECISE_CALL_STATE_DIALING = 3;
    public static final int PRECISE_CALL_STATE_DISCONNECTED = 7;
    public static final int PRECISE_CALL_STATE_DISCONNECTING = 8;
    public static final int PRECISE_CALL_STATE_HOLDING = 2;
    public static final int PRECISE_CALL_STATE_IDLE = 0;
    public static final int PRECISE_CALL_STATE_INCOMING = 5;
    public static final int PRECISE_CALL_STATE_INCOMING_SETUP = 9;
    public static final int PRECISE_CALL_STATE_NOT_VALID = -1;
    public static final int PRECISE_CALL_STATE_WAITING = 6;
    private PreciseCallState mPreciseCallState;

    public PreciseCallStateWrapper(PreciseCallState callstate) {
        this.mPreciseCallState = callstate;
    }

    public int getRingingCallState() {
        if (this.mPreciseCallState != null) {
            return this.mPreciseCallState.getRingingCallState();
        }
        return -1;
    }

    public int getForegroundCallState() {
        if (this.mPreciseCallState != null) {
            return this.mPreciseCallState.getForegroundCallState();
        }
        return -1;
    }

    public int getBackgroundCallState() {
        if (this.mPreciseCallState != null) {
            return this.mPreciseCallState.getBackgroundCallState();
        }
        return -1;
    }
}
