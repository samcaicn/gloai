package android.view;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.IInputFilter;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public abstract class InputFilter extends IInputFilter.Stub {
    private static final String CLOSE_UX = "0";
    private static final int MSG_INPUT_EVENT = 3;
    private static final int MSG_INSTALL = 1;
    private static final int MSG_UNINSTALL = 2;
    private static final String SET_UX = "1";
    private final H mH;
    private IInputFilterHost mHost;
    private final InputEventConsistencyVerifier mInboundInputEventConsistencyVerifier;
    private final InputEventConsistencyVerifier mOutboundInputEventConsistencyVerifier;
    private IInputFilterExt mInputFilterExt = (IInputFilterExt) ExtLoader.type(IInputFilterExt.class).create();
    private int mThreadId = 0;
    private int mProcessId = 0;

    public InputFilter(Looper looper) {
        InputEventConsistencyVerifier inputEventConsistencyVerifier;
        if (InputEventConsistencyVerifier.isInstrumentationEnabled()) {
            inputEventConsistencyVerifier = new InputEventConsistencyVerifier(this, 1, "InputFilter#InboundInputEventConsistencyVerifier");
        } else {
            inputEventConsistencyVerifier = null;
        }
        this.mInboundInputEventConsistencyVerifier = inputEventConsistencyVerifier;
        this.mOutboundInputEventConsistencyVerifier = InputEventConsistencyVerifier.isInstrumentationEnabled() ? new InputEventConsistencyVerifier(this, 1, "InputFilter#OutboundInputEventConsistencyVerifier") : null;
        this.mH = new H(looper);
        this.mH.post(new Runnable() { // from class: android.view.InputFilter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InputFilter.this.lambda$new$0();
            }
        });
    }

    @Override // android.view.IInputFilter
    public final void install(IInputFilterHost host) {
        this.mH.obtainMessage(1, host).sendToTarget();
    }

    @Override // android.view.IInputFilter
    public final void uninstall() {
        this.mH.obtainMessage(2).sendToTarget();
    }

    @Override // android.view.IInputFilter
    public final void filterInputEvent(InputEvent event, int policyFlags) {
        setUxThreadValue(event, SET_UX);
        Message msg = this.mH.obtainMessage(3, policyFlags, 0, event);
        if (this.mH.hasMessages(3) || this.mH.hasMessages(1) || this.mH.hasMessages(2)) {
            this.mH.sendMessage(msg);
        } else {
            this.mH.sendMessageAtFrontOfQueue(msg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getInputFilterThreadId, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0() {
        String mThreadName;
        this.mThreadId = Process.myTid();
        this.mProcessId = Process.myPid();
        if (this.mThreadId == this.mProcessId) {
            mThreadName = Process.myProcessName();
        } else {
            mThreadName = Thread.currentThread().getName();
        }
        Log.d("InputFilter", " getInputFilterThreadId = " + Process.myTid() + " mThreadName=" + mThreadName);
        this.mInputFilterExt.reportKeyThread(this.mProcessId, this.mThreadId, mThreadName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUxThreadValue(InputEvent event, String value) {
        if (!(event instanceof MotionEvent)) {
            return;
        }
        MotionEvent motionEvent = (MotionEvent) event;
        int action = motionEvent.getActionMasked();
        switch (action) {
            case 0:
            case 9:
                if (value.equals(SET_UX) && this.mThreadId != 0) {
                    this.mInputFilterExt.hooksetUxThreadValue(this.mProcessId, this.mThreadId, value);
                    return;
                }
                return;
            case 1:
            case 3:
            case 10:
                if (value.equals(CLOSE_UX) && this.mThreadId != 0) {
                    this.mInputFilterExt.hooksetUxThreadValue(this.mProcessId, this.mThreadId, value);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public void sendInputEvent(InputEvent event, int policyFlags) {
        if (event == null) {
            throw new IllegalArgumentException("event must not be null");
        }
        if (this.mHost == null) {
            throw new IllegalStateException("Cannot send input event because the input filter is not installed.");
        }
        if (this.mOutboundInputEventConsistencyVerifier != null) {
            this.mOutboundInputEventConsistencyVerifier.onInputEvent(event, 0);
        }
        try {
            this.mHost.sendInputEvent(event, policyFlags);
        } catch (RemoteException e) {
        }
    }

    public void onInputEvent(InputEvent event, int policyFlags) {
        sendInputEvent(event, policyFlags);
    }

    public void onInstalled() {
    }

    public void onUninstalled() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    private final class H extends Handler {
        public H(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    InputFilter.this.mHost = (IInputFilterHost) msg.obj;
                    if (InputFilter.this.mInboundInputEventConsistencyVerifier != null) {
                        InputFilter.this.mInboundInputEventConsistencyVerifier.reset();
                    }
                    if (InputFilter.this.mOutboundInputEventConsistencyVerifier != null) {
                        InputFilter.this.mOutboundInputEventConsistencyVerifier.reset();
                    }
                    InputFilter.this.onInstalled();
                    return;
                case 2:
                    try {
                        InputFilter.this.onUninstalled();
                        return;
                    } finally {
                        InputFilter.this.mHost = null;
                    }
                case 3:
                    InputEvent event = (InputEvent) msg.obj;
                    try {
                        if (InputFilter.this.mInboundInputEventConsistencyVerifier != null) {
                            InputFilter.this.mInboundInputEventConsistencyVerifier.onInputEvent(event, 0);
                        }
                        InputFilter.this.onInputEvent(event, msg.arg1);
                        return;
                    } finally {
                        InputFilter.this.setUxThreadValue(event, InputFilter.CLOSE_UX);
                        event.recycle();
                    }
                default:
                    return;
            }
        }
    }
}
