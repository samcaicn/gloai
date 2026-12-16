package com.oplus.wrapper.service.wallpaper;

import android.app.WallpaperColors;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.service.wallpaper.IWallpaperConnection;
import android.service.wallpaper.IWallpaperEngine;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IWallpaperConnection {
    void attachEngine(IWallpaperEngine iWallpaperEngine, int i) throws RemoteException;

    void onLocalWallpaperColorsChanged(RectF rectF, WallpaperColors wallpaperColors, int i) throws RemoteException;

    void onWallpaperColorsChanged(WallpaperColors wallpaperColors, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IWallpaperConnection {
        private final android.service.wallpaper.IWallpaperConnection mTarget = new IWallpaperConnection.Stub() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperConnection.Stub.1
            public void attachEngine(final android.service.wallpaper.IWallpaperEngine engine, int displayId) throws RemoteException {
                if (engine != null) {
                    IWallpaperEngine wallpaperEngine = new IWallpaperEngine() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperConnection.Stub.1.1
                        @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
                        public void setVisibility(boolean visible) throws RemoteException {
                            engine.setVisibility(visible);
                        }

                        @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
                        public void dispatchPointer(MotionEvent event) throws RemoteException {
                            engine.dispatchPointer(event);
                        }

                        @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
                        public void dispatchWallpaperCommand(String action, int x, int y, int z, Bundle extras) throws RemoteException {
                            engine.dispatchWallpaperCommand(action, x, y, z, extras);
                        }

                        @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
                        public void requestWallpaperColors() throws RemoteException {
                            engine.requestWallpaperColors();
                        }

                        @Override // com.oplus.wrapper.service.wallpaper.IWallpaperEngine
                        public void destroy() throws RemoteException {
                            engine.destroy();
                        }
                    };
                    Stub.this.attachEngine(wallpaperEngine, displayId);
                }
            }

            public void engineShown(android.service.wallpaper.IWallpaperEngine engine) throws RemoteException {
            }

            public ParcelFileDescriptor setWallpaper(String name) throws RemoteException {
                return null;
            }

            public void onWallpaperColorsChanged(WallpaperColors colors, int displayId) throws RemoteException {
                Stub.this.onWallpaperColorsChanged(colors, displayId);
            }

            public void onLocalWallpaperColorsChanged(RectF area, WallpaperColors colors, int displayId) throws RemoteException {
                Stub.this.onLocalWallpaperColorsChanged(area, colors, displayId);
            }
        };

        public static IWallpaperConnection asInterface(IBinder obj) {
            return new Proxy(IWallpaperConnection.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IWallpaperConnection {
            private final android.service.wallpaper.IWallpaperConnection mTarget;

            public Proxy(android.service.wallpaper.IWallpaperConnection target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperConnection
            public void attachEngine(final IWallpaperEngine engine, int displayId) throws RemoteException {
                android.service.wallpaper.IWallpaperEngine wallpaperEngine = null;
                if (engine != null) {
                    wallpaperEngine = new IWallpaperEngine.Stub() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperConnection.Stub.Proxy.1
                        public void setDesiredSize(int width, int height) throws RemoteException {
                        }

                        public void setDisplayPadding(Rect padding) throws RemoteException {
                        }

                        public void setVisibility(boolean visible) throws RemoteException {
                            engine.setVisibility(visible);
                        }

                        public void onScreenTurningOn() throws RemoteException {
                        }

                        public void onScreenTurnedOn() throws RemoteException {
                        }

                        public void setInAmbientMode(boolean inAmbientDisplay, long animationDuration) throws RemoteException {
                        }

                        public void dispatchPointer(MotionEvent event) throws RemoteException {
                            engine.dispatchPointer(event);
                        }

                        public void dispatchWallpaperCommand(String action, int x, int y, int z, Bundle extras) throws RemoteException {
                            engine.dispatchWallpaperCommand(action, x, y, z, extras);
                        }

                        public void requestWallpaperColors() throws RemoteException {
                            engine.requestWallpaperColors();
                        }

                        public void destroy() throws RemoteException {
                            engine.destroy();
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
                }
                this.mTarget.attachEngine(wallpaperEngine, displayId);
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperConnection
            public void onWallpaperColorsChanged(WallpaperColors colors, int displayId) throws RemoteException {
                this.mTarget.onWallpaperColorsChanged(colors, displayId);
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperConnection
            public void onLocalWallpaperColorsChanged(RectF area, WallpaperColors colors, int displayId) throws RemoteException {
                this.mTarget.onLocalWallpaperColorsChanged(area, colors, displayId);
            }
        }
    }
}
