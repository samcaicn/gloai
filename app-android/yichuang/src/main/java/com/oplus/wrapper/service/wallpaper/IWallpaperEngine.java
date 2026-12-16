package com.oplus.wrapper.service.wallpaper;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.service.wallpaper.IWallpaperEngine;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IWallpaperEngine {
    void destroy() throws RemoteException;

    void dispatchPointer(MotionEvent motionEvent) throws RemoteException;

    void dispatchWallpaperCommand(String str, int i, int i2, int i3, Bundle bundle) throws RemoteException;

    void requestWallpaperColors() throws RemoteException;

    void setVisibility(boolean z) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IWallpaperEngine {
        private final android.service.wallpaper.IWallpaperEngine mTarget = new IWallpaperEngine.Stub() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperEngine.Stub.1
            public void setDesiredSize(int width, int height) throws RemoteException {
            }

            public void setDisplayPadding(Rect padding) throws RemoteException {
            }

            public void setVisibility(boolean visible) throws RemoteException {
                Stub.this.setVisibility(visible);
            }

            public void onScreenTurningOn() throws RemoteException {
            }

            public void onScreenTurnedOn() throws RemoteException {
            }

            public void setInAmbientMode(boolean inAmbientDisplay, long animationDuration) throws RemoteException {
            }

            public void dispatchPointer(MotionEvent event) throws RemoteException {
                Stub.this.dispatchPointer(event);
            }

            public void dispatchWallpaperCommand(String action, int x, int y, int z, Bundle extras) throws RemoteException {
                Stub.this.dispatchWallpaperCommand(action, x, y, z, extras);
            }

            public void requestWallpaperColors() throws RemoteException {
                Stub.this.requestWallpaperColors();
            }

            public void destroy() throws RemoteException {
                Stub.this.destroy();
            }

            public void setZoomOut(float scale) throws RemoteException {
            }

            public void resizePreview(Rect positionInWindow) throws RemoteException {
            }

            public void removeLocalColorsAreas(List<RectF> regions) throws RemoteException {
            }

            public void addLocalColorsAreas(List<RectF> regions) throws RemoteException {
            }

            public SurfaceControl mirrorSurfaceControl() throws RemoteException {
                return null;
            }

            public void applyDimming(float dimAmount) throws RemoteException {
            }

            public void setWallpaperFlags(int which) throws RemoteException {
            }
        };

        public static IWallpaperEngine asInterface(IBinder obj) {
            return new Proxy(IWallpaperEngine.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IWallpaperEngine {
            private final android.service.wallpaper.IWallpaperEngine mTarget;

            public Proxy(android.service.wallpaper.IWallpaperEngine target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
            public void setVisibility(boolean visible) throws RemoteException {
                this.mTarget.setVisibility(visible);
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
            public void dispatchPointer(MotionEvent event) throws RemoteException {
                this.mTarget.dispatchPointer(event);
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
            public void dispatchWallpaperCommand(String action, int x, int y, int z, Bundle extras) throws RemoteException {
                this.mTarget.dispatchWallpaperCommand(action, x, y, z, extras);
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
            public void requestWallpaperColors() throws RemoteException {
                this.mTarget.requestWallpaperColors();
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
            public void destroy() throws RemoteException {
                this.mTarget.destroy();
            }
        }
    }
}
