package android.os.renderacc;

import android.content.Context;
import android.os.RemoteException;
import android.os.SharedMemory;
import android.os.renderacc.IRenderAcceleratingStateListener;
import android.os.renderacc.RenderAcceleratingManager;
import android.util.Log;
import android.util.Slog;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class RenderAcceleratingManager {
    private static final String TAG = "RAManager";
    private final Context mContext;
    private final HashMap<RenderAcceleratingStateListener, RenderAcceleratingStateListenerDelegate> mDelegates = new HashMap<>();
    private final IRenderAcceleratingService mRenderAcceleratingService;

    public RenderAcceleratingManager(Context context, IRenderAcceleratingService service) {
        this.mContext = context;
        this.mRenderAcceleratingService = service;
    }

    public int getDeviceCapability() {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.getDeviceCapability();
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int getDeviceType() {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.getDeviceType();
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int getDeviceWorkMode() {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.getDeviceWorkMode();
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public void setDeviceCommand(String cmd) {
        if (this.mRenderAcceleratingService != null) {
            try {
                this.mRenderAcceleratingService.setDeviceCommand(cmd);
                return;
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
    }

    public void setPqEnhanceListMode(int values) {
        if (this.mRenderAcceleratingService != null) {
            try {
                this.mRenderAcceleratingService.setPqEnhanceListMode(values);
                return;
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
    }

    public void updatePqEnhanceList(String type, List<String> values) {
        if (this.mRenderAcceleratingService != null) {
            try {
                this.mRenderAcceleratingService.updatePqEnhanceList(type, values);
                return;
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
    }

    public int isSupportGameFrc() {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.isSupportGameFrc();
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int isGameInPqEnhanceList(String game) {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.isGameInPqEnhanceList(game);
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int setGameFps(int fps) {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.setGameFps(fps);
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int turnOnGameFrc(int mode, int fps) {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.turnOnGameFrc(mode, fps);
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int turnOffGameFrc() {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.turnOffGameFrc();
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int isSupportSuperResolution() {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.isSupportSuperResolution();
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int turnOnSuperResolution() {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.turnOnSuperResolution();
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public int turnOffSuperResolution() {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.turnOffSuperResolution();
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }

    public void addStateListener(ExecutorService executorService, RenderAcceleratingStateListener listener) {
        RenderAcceleratingStateListenerDelegate delegate;
        if (this.mContext == null) {
            Log.w(TAG, "Failed to render accelerating state listener; no service context.");
            return;
        }
        if (this.mRenderAcceleratingService != null) {
            synchronized (this.mDelegates) {
                if (this.mDelegates.containsKey(listener)) {
                    Log.w(TAG, "Listener already registered.");
                    return;
                }
                try {
                    delegate = new RenderAcceleratingStateListenerDelegate(executorService, listener);
                } catch (RemoteException e) {
                    Slog.e(TAG, "failed by RemoteException", e);
                }
                if (this.mRenderAcceleratingService.registerListener(delegate) < 0) {
                    Log.w(TAG, "Failed to register render accelerating state listener");
                    return;
                } else {
                    this.mDelegates.put(listener, delegate);
                    return;
                }
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
    }

    public void removeStateListener(RenderAcceleratingStateListener listener) {
        if (this.mContext == null) {
            Log.w(TAG, "Failed to render accelerating state listener; no service context.");
            return;
        }
        if (this.mRenderAcceleratingService != null) {
            synchronized (this.mDelegates) {
                if (this.mDelegates.containsKey(listener)) {
                    RenderAcceleratingStateListenerDelegate delegate = this.mDelegates.get(listener);
                    try {
                        if (this.mRenderAcceleratingService.unregisterListener(delegate) < 0) {
                            Log.w(TAG, "Failed to unregister render accelerating state listener");
                            return;
                        }
                        this.mDelegates.remove(listener);
                    } catch (RemoteException e) {
                        Slog.e(TAG, "failed by RemoteException", e);
                    }
                }
                return;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public class RenderAcceleratingStateListenerDelegate extends IRenderAcceleratingStateListener.Stub {
        private final ExecutorService mExecutor;
        private final RenderAcceleratingStateListener mListener;

        public RenderAcceleratingStateListenerDelegate(ExecutorService executorService, RenderAcceleratingStateListener listener) {
            this.mListener = listener;
            this.mExecutor = executorService;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStateReport$0(int state) {
            this.mListener.onStateReport(state);
        }

        @Override // android.os.renderacc.IRenderAcceleratingStateListener
        public void onStateReport(final int state) {
            this.mExecutor.execute(new Runnable() { // from class: android.os.renderacc.RenderAcceleratingManager$RenderAcceleratingStateListenerDelegate$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RenderAcceleratingManager.RenderAcceleratingStateListenerDelegate.this.lambda$onStateReport$0(state);
                }
            });
        }
    }

    public String getDeviceCommand(String cmd) {
        if (this.mRenderAcceleratingService != null) {
            try {
                String rep = this.mRenderAcceleratingService.getDeviceCommand(cmd);
                return rep;
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return "";
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return "";
    }

    public int setDeviceBuffer(String cmd, SharedMemory memory) {
        if (this.mRenderAcceleratingService != null) {
            try {
                return this.mRenderAcceleratingService.setDeviceBuffer(cmd, memory);
            } catch (RemoteException e) {
                Slog.e(TAG, "failed by RemoteException", e);
                return -1;
            }
        }
        Log.w(TAG, "RenderAcceleratingService disconnected");
        return -1;
    }
}
