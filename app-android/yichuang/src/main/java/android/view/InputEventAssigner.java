package android.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class InputEventAssigner {
    private static final String TAG = "InputEventAssigner";
    private boolean mHasUnprocessedDown = false;
    private int mDownEventId = 0;

    public void notifyFrameProcessed() {
        this.mHasUnprocessedDown = false;
    }

    public int processEvent(InputEvent event) {
        if (event instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) event;
            if (motionEvent.isFromSource(InputDevice.SOURCE_TOUCHSCREEN)) {
                int action = motionEvent.getActionMasked();
                if (action == 0) {
                    this.mHasUnprocessedDown = true;
                    this.mDownEventId = event.getId();
                }
                if (this.mHasUnprocessedDown && action == 2) {
                    return this.mDownEventId;
                }
                if (action == 3 || action == 1) {
                    this.mHasUnprocessedDown = false;
                }
            }
        }
        return event.getId();
    }
}
