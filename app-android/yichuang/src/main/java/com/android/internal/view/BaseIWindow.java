package com.android.internal.view;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.MergedConfiguration;
import android.view.DragEvent;
import android.view.IScrollCaptureResponseListener;
import android.view.IWindow;
import android.view.IWindowSession;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.KeyEvent;
import android.view.ScrollCaptureResponse;
import android.view.SurfaceControl;
import android.view.inputmethod.ImeTracker;
import android.window.ActivityWindowInfo;
import android.window.ClientWindowFrames;
import com.android.internal.os.IResultReceiver;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class BaseIWindow extends IWindow.Stub {
    private IWindowSession mSession;

    public void setSession(IWindowSession session) {
        this.mSession = session;
    }

    public void resized(ClientWindowFrames frames, boolean reportDraw, MergedConfiguration mergedConfiguration, InsetsState insetsState, boolean forceLayout, boolean alwaysConsumeSystemBars, int displayId, int seqId, boolean dragResizing, ActivityWindowInfo activityWindowInfo) {
        if (reportDraw) {
            try {
                this.mSession.finishDrawing(this, (SurfaceControl.Transaction) null, seqId);
            } catch (RemoteException e) {
            }
        }
    }

    public void insetsControlChanged(InsetsState insetsState, InsetsSourceControl.Array activeControls) {
    }

    public void showInsets(int types, boolean fromIme, ImeTracker.Token statsToken) {
    }

    public void hideInsets(int types, boolean fromIme, ImeTracker.Token statsToken) {
    }

    public void moved(int newX, int newY) {
    }

    public void dispatchAppVisibility(boolean visible) {
    }

    public void dispatchGetNewSurface() {
    }

    public void dispatchCachedSurfaceRemoved(int id) {
    }

    public void executeCommand(String command, String parameters, ParcelFileDescriptor out) {
        if (out != null) {
            try {
                out.closeWithError("Unsupported command " + command);
            } catch (IOException e) {
            }
        }
    }

    public void closeSystemDialogs(String reason) {
    }

    public void dispatchWallpaperOffsets(float x, float y, float xStep, float yStep, float zoom, boolean sync) {
        if (sync) {
            try {
                this.mSession.wallpaperOffsetsComplete(asBinder());
            } catch (RemoteException e) {
            }
        }
    }

    public void dispatchDragEvent(DragEvent event) {
        if (event.getAction() == 3) {
            try {
                this.mSession.reportDropResult(this, false);
            } catch (RemoteException e) {
            }
        }
    }

    public void dispatchBlackScreenKeyEvent(KeyEvent event) {
    }

    public void dispatchWallpaperCommand(String action, int x, int y, int z, Bundle extras, boolean sync) {
        if (sync) {
            try {
                this.mSession.wallpaperCommandComplete(asBinder(), (Bundle) null);
            } catch (RemoteException e) {
            }
        }
    }

    public void dispatchWindowShown() {
    }

    public void requestAppKeyboardShortcuts(IResultReceiver receiver, int deviceId) {
    }

    public void requestScrollCapture(IScrollCaptureResponseListener listener) {
        try {
            listener.onScrollCaptureResponse(new ScrollCaptureResponse.Builder().setDescription("Not Implemented").build());
        } catch (RemoteException e) {
        }
    }

    public void dumpWindow(ParcelFileDescriptor pfd) {
    }

    public void dispatchFlexibleTaskFrameChange(Bundle bundle) {
    }
}
