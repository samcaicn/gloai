package com.oplus.wrapper.service.wallpaper;

import android.app.WallpaperColors;
import android.app.WallpaperInfo;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.service.wallpaper.IWallpaperConnection;
import android.service.wallpaper.IWallpaperEngine;
import android.service.wallpaper.IWallpaperService;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import com.oplus.wrapper.service.wallpaper.IWallpaperEngine;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IWallpaperService {
    @Deprecated
    void attach(IWallpaperConnection iWallpaperConnection, IBinder iBinder, int i, boolean z, int i2, int i3, Rect rect, int i4, int i5) throws RemoteException;

    void attach(IWallpaperConnection iWallpaperConnection, IBinder iBinder, int i, boolean z, int i2, int i3, Rect rect, int i4, int i5, WallpaperInfo wallpaperInfo) throws RemoteException;

    void detach(IBinder iBinder) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IWallpaperService {
        private final android.service.wallpaper.IWallpaperService mTarget = new IWallpaperService.Stub() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperService.Stub.1
            public void attach(final android.service.wallpaper.IWallpaperConnection connection, IBinder windowToken, int windowType, boolean isPreview, int reqWidth, int reqHeight, Rect padding, int displayId, int which, WallpaperInfo info) throws RemoteException {
                IWallpaperConnection wallpaperConnectionWrapper = connection != null ? new IWallpaperConnection() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperService.Stub.1.1
                    @Override // com.oplus.wrapper.service.wallpaper.IWallpaperConnection
                    public void attachEngine(final IWallpaperEngine engine, int displayId2) throws RemoteException {
                        android.service.wallpaper.IWallpaperEngine wallpaperEngine = null;
                        if (engine != null) {
                            wallpaperEngine = new IWallpaperEngine.Stub() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperService.Stub.1.1.1
                                public void setDesiredSize(int width, int height) throws RemoteException {
                                }

                                public void setDisplayPadding(Rect padding2) throws RemoteException {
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

                                public void setWallpaperFlags(int which2) throws RemoteException {
                                }
                            };
                        }
                        connection.attachEngine(wallpaperEngine, displayId2);
                    }

                    @Override // com.oplus.wrapper.service.wallpaper.IWallpaperConnection
                    public void onWallpaperColorsChanged(WallpaperColors colors, int displayId2) throws RemoteException {
                        connection.onWallpaperColorsChanged(colors, displayId2);
                    }

                    @Override // com.oplus.wrapper.service.wallpaper.IWallpaperConnection
                    public void onLocalWallpaperColorsChanged(RectF area, WallpaperColors colors, int displayId2) throws RemoteException {
                        connection.onLocalWallpaperColorsChanged(area, colors, displayId2);
                    }
                } : null;
                Stub.this.attach(wallpaperConnectionWrapper, windowToken, windowType, isPreview, reqWidth, reqHeight, padding, displayId, which, info);
            }

            public void detach(IBinder windowToken) throws RemoteException {
                Stub.this.detach(windowToken);
            }
        };

        public static IWallpaperService asInterface(IBinder obj) {
            return new Proxy(IWallpaperService.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IWallpaperService {
            private final android.service.wallpaper.IWallpaperService mTarget;

            public Proxy(android.service.wallpaper.IWallpaperService target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperService
            public void attach(IWallpaperConnection connection, IBinder windowToken, int windowType, boolean isPreview, int reqWidth, int reqHeight, Rect padding, int displayId, int which) throws RemoteException {
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperService
            public void attach(final IWallpaperConnection connection, IBinder windowToken, int windowType, boolean isPreview, int reqWidth, int reqHeight, Rect padding, int displayId, int which, WallpaperInfo info) throws RemoteException {
                this.mTarget.attach(connection != null ? new IWallpaperConnection.Stub() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperService.Stub.Proxy.1
                    public void attachEngine(final android.service.wallpaper.IWallpaperEngine engine, int displayId2) throws RemoteException {
                        IWallpaperEngine wallpaperEngineWrapper = null;
                        if (engine != null) {
                            wallpaperEngineWrapper = new IWallpaperEngine.Stub() { // from class: com.oplus.wrapper.service.wallpaper.IWallpaperService.Stub.Proxy.1.1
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
                        }
                        connection.attachEngine(wallpaperEngineWrapper, displayId2);
                    }

                    public void onWallpaperColorsChanged(WallpaperColors colors, int displayId2) throws RemoteException {
                        connection.onWallpaperColorsChanged(colors, displayId2);
                    }

                    public void onLocalWallpaperColorsChanged(RectF area, WallpaperColors colors, int displayId2) throws RemoteException {
                        connection.onLocalWallpaperColorsChanged(area, colors, displayId2);
                    }

                    public void engineShown(android.service.wallpaper.IWallpaperEngine engine) {
                    }

                    public ParcelFileDescriptor setWallpaper(String name) {
                        return null;
                    }
                } : null, windowToken, windowType, isPreview, reqWidth, reqHeight, padding, displayId, which, info);
            }

            @Override // com.oplus.wrapper.service.wallpaper.IWallpaperService
            public void detach(IBinder windowToken) throws RemoteException {
                this.mTarget.detach(windowToken);
            }
        }
    }
}
