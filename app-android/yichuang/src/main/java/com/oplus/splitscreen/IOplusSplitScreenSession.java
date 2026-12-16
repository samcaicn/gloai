package com.oplus.splitscreen;

import android.content.Intent;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.RemoteAnimationDefinition;
import android.view.SurfaceControl;
import com.oplus.app.SplitScreenParams;
import com.oplus.splitscreen.IOplusSplitScreenSession;
import com.oplus.splitscreen.IOplusStackDividerConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusSplitScreenSession extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.splitscreen.IOplusSplitScreenSession";

    Map<String, Rect> calculateReplaceLayoutRects(int i, Intent intent, int i2, boolean z) throws RemoteException;

    Map<String, Rect> calculateThreeLayoutRects(int i, Intent intent, int i2) throws RemoteException;

    Map<String, Rect> getCurrentEmbeddedRects(int i) throws RemoteException;

    Rect getCurrentRectForTask(int i, int i2) throws RemoteException;

    int getLastLayerForTask(int i) throws RemoteException;

    List<String> getRecentUsedApp(int i, long j, boolean z, List<String> list) throws RemoteException;

    List<String> getRecentUsedAppWithMultiApp(int i, long j, boolean z, List<String> list) throws RemoteException;

    SurfaceControl getWallpaperDisplayAreaSurface() throws RemoteException;

    void hideTargetSplashScreen(int i) throws RemoteException;

    boolean isTopActivityFinishDraw(int i) throws RemoteException;

    void maintainSplitToZoomTaskState(int i, boolean z) throws RemoteException;

    boolean moveChildrenTaskToBack(int i) throws RemoteException;

    void notifyFoldUpdatingComplete() throws RemoteException;

    void notifySplitRootTaskId(int i, int i2, int i3) throws RemoteException;

    void registerActivityMultiWindowAllowanceObserver(IBinder iBinder, IBinder iBinder2) throws RemoteException;

    void registerStackDivider(IOplusStackDividerConnection iOplusStackDividerConnection) throws RemoteException;

    void removeSelfSplitTaskIfNeed(int i, int i2) throws RemoteException;

    boolean requestSwitchToFullScreen(IBinder iBinder) throws RemoteException;

    boolean requestSwitchToSplitScreen(IBinder iBinder, SplitScreenParams splitScreenParams) throws RemoteException;

    void setOverrideRemoteAnimations(RemoteAnimationDefinition remoteAnimationDefinition) throws RemoteException;

    void setSplitControlBarRegion(Rect rect, boolean z) throws RemoteException;

    void setSplitRequestedOrientation(int i) throws RemoteException;

    void setSplitRootTaskAlwaysOnTop(boolean z) throws RemoteException;

    void setSplitTasksState(int i, int i2, boolean z) throws RemoteException;

    void setWallpaperVisible(boolean z) throws RemoteException;

    void startReplaceSplitWhenNormal(int i, Intent intent, int i2, int i3) throws RemoteException;

    void startThreeSplitFromNormal(int i, Intent intent, int i2) throws RemoteException;

    void startZoomWindowFromSplit(int i, Rect rect, float f) throws RemoteException;

    void unregisterActivityMultiWindowAllowanceObserver(IBinder iBinder, IBinder iBinder2) throws RemoteException;

    void updateEnterNormalType(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IOplusSplitScreenSession {
        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void registerStackDivider(IOplusStackDividerConnection conn) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void setSplitControlBarRegion(Rect region, boolean isPrimary) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void notifySplitRootTaskId(int root, int primary, int secondary) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void startZoomWindowFromSplit(int taskId, Rect bounds, float scale) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void setWallpaperVisible(boolean show) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void setSplitRootTaskAlwaysOnTop(boolean onTop) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public boolean moveChildrenTaskToBack(int rootTaskId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public List<String> getRecentUsedApp(int maxNum, long period, boolean supportSplitScreen, List<String> exclude) throws RemoteException {
            return null;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public List<String> getRecentUsedAppWithMultiApp(int maxNum, long period, boolean supportSplitScreen, List<String> exclude) throws RemoteException {
            return null;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void setSplitRequestedOrientation(int requestedOrientation) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void maintainSplitToZoomTaskState(int taskId, boolean maintain) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public boolean requestSwitchToSplitScreen(IBinder activityToken, SplitScreenParams params) throws RemoteException {
            return false;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public boolean requestSwitchToFullScreen(IBinder activityToken) throws RemoteException {
            return false;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void registerActivityMultiWindowAllowanceObserver(IBinder activityToken, IBinder observer) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void unregisterActivityMultiWindowAllowanceObserver(IBinder activityToken, IBinder observer) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void removeSelfSplitTaskIfNeed(int toTopTaskId, int toBottomTaskId) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void setOverrideRemoteAnimations(RemoteAnimationDefinition definition) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void notifyFoldUpdatingComplete() throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public SurfaceControl getWallpaperDisplayAreaSurface() throws RemoteException {
            return null;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void setSplitTasksState(int taskIdf, int taskIds, boolean addSplitPair) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public Map<String, Rect> getCurrentEmbeddedRects(int displayId) throws RemoteException {
            return null;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public Map<String, Rect> calculateThreeLayoutRects(int displayId, Intent intent, int userId) throws RemoteException {
            return null;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public Map<String, Rect> calculateReplaceLayoutRects(int displayId, Intent intent, int userId, boolean isleftOrTop) throws RemoteException {
            return null;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public Rect getCurrentRectForTask(int taskId, int display) throws RemoteException {
            return null;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void startThreeSplitFromNormal(int taskId, Intent intent, int userId) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void startReplaceSplitWhenNormal(int taskId, Intent intent, int userId, int index) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public boolean isTopActivityFinishDraw(int taskId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public int getLastLayerForTask(int taskId) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void hideTargetSplashScreen(int taskId) throws RemoteException {
        }

        @Override // com.oplus.splitscreen.IOplusSplitScreenSession
        public void updateEnterNormalType(int type) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IOplusSplitScreenSession {
        static final int TRANSACTION_calculateReplaceLayoutRects = 23;
        static final int TRANSACTION_calculateThreeLayoutRects = 22;
        static final int TRANSACTION_getCurrentEmbeddedRects = 21;
        static final int TRANSACTION_getCurrentRectForTask = 24;
        static final int TRANSACTION_getLastLayerForTask = 28;
        static final int TRANSACTION_getRecentUsedApp = 8;
        static final int TRANSACTION_getRecentUsedAppWithMultiApp = 9;
        static final int TRANSACTION_getWallpaperDisplayAreaSurface = 19;
        static final int TRANSACTION_hideTargetSplashScreen = 29;
        static final int TRANSACTION_isTopActivityFinishDraw = 27;
        static final int TRANSACTION_maintainSplitToZoomTaskState = 11;
        static final int TRANSACTION_moveChildrenTaskToBack = 7;
        static final int TRANSACTION_notifyFoldUpdatingComplete = 18;
        static final int TRANSACTION_notifySplitRootTaskId = 3;
        static final int TRANSACTION_registerActivityMultiWindowAllowanceObserver = 14;
        static final int TRANSACTION_registerStackDivider = 1;
        static final int TRANSACTION_removeSelfSplitTaskIfNeed = 16;
        static final int TRANSACTION_requestSwitchToFullScreen = 13;
        static final int TRANSACTION_requestSwitchToSplitScreen = 12;
        static final int TRANSACTION_setOverrideRemoteAnimations = 17;
        static final int TRANSACTION_setSplitControlBarRegion = 2;
        static final int TRANSACTION_setSplitRequestedOrientation = 10;
        static final int TRANSACTION_setSplitRootTaskAlwaysOnTop = 6;
        static final int TRANSACTION_setSplitTasksState = 20;
        static final int TRANSACTION_setWallpaperVisible = 5;
        static final int TRANSACTION_startReplaceSplitWhenNormal = 26;
        static final int TRANSACTION_startThreeSplitFromNormal = 25;
        static final int TRANSACTION_startZoomWindowFromSplit = 4;
        static final int TRANSACTION_unregisterActivityMultiWindowAllowanceObserver = 15;
        static final int TRANSACTION_updateEnterNormalType = 30;

        public Stub() {
            attachInterface(this, IOplusSplitScreenSession.DESCRIPTOR);
        }

        public static IOplusSplitScreenSession asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusSplitScreenSession.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusSplitScreenSession)) {
                return (IOplusSplitScreenSession) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "registerStackDivider";
                case 2:
                    return "setSplitControlBarRegion";
                case 3:
                    return "notifySplitRootTaskId";
                case 4:
                    return "startZoomWindowFromSplit";
                case 5:
                    return "setWallpaperVisible";
                case 6:
                    return "setSplitRootTaskAlwaysOnTop";
                case 7:
                    return "moveChildrenTaskToBack";
                case 8:
                    return "getRecentUsedApp";
                case 9:
                    return "getRecentUsedAppWithMultiApp";
                case 10:
                    return "setSplitRequestedOrientation";
                case 11:
                    return "maintainSplitToZoomTaskState";
                case 12:
                    return "requestSwitchToSplitScreen";
                case 13:
                    return "requestSwitchToFullScreen";
                case 14:
                    return "registerActivityMultiWindowAllowanceObserver";
                case 15:
                    return "unregisterActivityMultiWindowAllowanceObserver";
                case 16:
                    return "removeSelfSplitTaskIfNeed";
                case 17:
                    return "setOverrideRemoteAnimations";
                case 18:
                    return "notifyFoldUpdatingComplete";
                case 19:
                    return "getWallpaperDisplayAreaSurface";
                case 20:
                    return "setSplitTasksState";
                case 21:
                    return "getCurrentEmbeddedRects";
                case 22:
                    return "calculateThreeLayoutRects";
                case 23:
                    return "calculateReplaceLayoutRects";
                case 24:
                    return "getCurrentRectForTask";
                case 25:
                    return "startThreeSplitFromNormal";
                case 26:
                    return "startReplaceSplitWhenNormal";
                case 27:
                    return "isTopActivityFinishDraw";
                case 28:
                    return "getLastLayerForTask";
                case 29:
                    return "hideTargetSplashScreen";
                case 30:
                    return "updateEnterNormalType";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, final Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOplusSplitScreenSession.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusSplitScreenSession.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IOplusStackDividerConnection _arg0 = IOplusStackDividerConnection.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerStackDivider(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    Rect _arg02 = (Rect) data.readTypedObject(Rect.CREATOR);
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSplitControlBarRegion(_arg02, _arg1);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg12 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    notifySplitRootTaskId(_arg03, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    Rect _arg13 = (Rect) data.readTypedObject(Rect.CREATOR);
                    float _arg22 = data.readFloat();
                    data.enforceNoDataAvail();
                    startZoomWindowFromSplit(_arg04, _arg13, _arg22);
                    reply.writeNoException();
                    return true;
                case 5:
                    boolean _arg05 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setWallpaperVisible(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    boolean _arg06 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSplitRootTaskAlwaysOnTop(_arg06);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result = moveChildrenTaskToBack(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    long _arg14 = data.readLong();
                    boolean _arg23 = data.readBoolean();
                    List<String> _arg3 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    List<String> _result2 = getRecentUsedApp(_arg08, _arg14, _arg23, _arg3);
                    reply.writeNoException();
                    reply.writeStringList(_result2);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    long _arg15 = data.readLong();
                    boolean _arg24 = data.readBoolean();
                    List<String> _arg32 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    List<String> _result3 = getRecentUsedAppWithMultiApp(_arg09, _arg15, _arg24, _arg32);
                    reply.writeNoException();
                    reply.writeStringList(_result3);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    setSplitRequestedOrientation(_arg010);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    boolean _arg16 = data.readBoolean();
                    data.enforceNoDataAvail();
                    maintainSplitToZoomTaskState(_arg011, _arg16);
                    reply.writeNoException();
                    return true;
                case 12:
                    IBinder _arg012 = data.readStrongBinder();
                    SplitScreenParams _arg17 = (SplitScreenParams) data.readTypedObject(SplitScreenParams.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result4 = requestSwitchToSplitScreen(_arg012, _arg17);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 13:
                    IBinder _arg013 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result5 = requestSwitchToFullScreen(_arg013);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 14:
                    IBinder _arg014 = data.readStrongBinder();
                    IBinder _arg18 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    registerActivityMultiWindowAllowanceObserver(_arg014, _arg18);
                    reply.writeNoException();
                    return true;
                case 15:
                    IBinder _arg015 = data.readStrongBinder();
                    IBinder _arg19 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    unregisterActivityMultiWindowAllowanceObserver(_arg015, _arg19);
                    reply.writeNoException();
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    int _arg110 = data.readInt();
                    data.enforceNoDataAvail();
                    removeSelfSplitTaskIfNeed(_arg016, _arg110);
                    reply.writeNoException();
                    return true;
                case 17:
                    RemoteAnimationDefinition _arg017 = (RemoteAnimationDefinition) data.readTypedObject(RemoteAnimationDefinition.CREATOR);
                    data.enforceNoDataAvail();
                    setOverrideRemoteAnimations(_arg017);
                    reply.writeNoException();
                    return true;
                case 18:
                    notifyFoldUpdatingComplete();
                    return true;
                case 19:
                    SurfaceControl _result6 = getWallpaperDisplayAreaSurface();
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 20:
                    int _arg018 = data.readInt();
                    int _arg111 = data.readInt();
                    boolean _arg25 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSplitTasksState(_arg018, _arg111, _arg25);
                    reply.writeNoException();
                    return true;
                case 21:
                    int _arg019 = data.readInt();
                    data.enforceNoDataAvail();
                    Map<String, Rect> _result7 = getCurrentEmbeddedRects(_arg019);
                    reply.writeNoException();
                    if (_result7 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result7.size());
                        _result7.forEach(new BiConsumer() { // from class: com.oplus.splitscreen.IOplusSplitScreenSession$Stub$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusSplitScreenSession.Stub.lambda$onTransact$0(reply, (String) obj, (Rect) obj2);
                            }
                        });
                    }
                    return true;
                case 22:
                    int _arg020 = data.readInt();
                    Intent _arg112 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    Map<String, Rect> _result8 = calculateThreeLayoutRects(_arg020, _arg112, _arg26);
                    reply.writeNoException();
                    if (_result8 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result8.size());
                        _result8.forEach(new BiConsumer() { // from class: com.oplus.splitscreen.IOplusSplitScreenSession$Stub$$ExternalSyntheticLambda1
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusSplitScreenSession.Stub.lambda$onTransact$1(reply, (String) obj, (Rect) obj2);
                            }
                        });
                    }
                    return true;
                case 23:
                    int _arg021 = data.readInt();
                    Intent _arg113 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg27 = data.readInt();
                    boolean _arg33 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Map<String, Rect> _result9 = calculateReplaceLayoutRects(_arg021, _arg113, _arg27, _arg33);
                    reply.writeNoException();
                    if (_result9 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result9.size());
                        _result9.forEach(new BiConsumer() { // from class: com.oplus.splitscreen.IOplusSplitScreenSession$Stub$$ExternalSyntheticLambda2
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusSplitScreenSession.Stub.lambda$onTransact$2(reply, (String) obj, (Rect) obj2);
                            }
                        });
                    }
                    return true;
                case 24:
                    int _arg022 = data.readInt();
                    int _arg114 = data.readInt();
                    data.enforceNoDataAvail();
                    Rect _result10 = getCurrentRectForTask(_arg022, _arg114);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 25:
                    int _arg023 = data.readInt();
                    Intent _arg115 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg28 = data.readInt();
                    data.enforceNoDataAvail();
                    startThreeSplitFromNormal(_arg023, _arg115, _arg28);
                    reply.writeNoException();
                    return true;
                case 26:
                    int _arg024 = data.readInt();
                    Intent _arg116 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg29 = data.readInt();
                    int _arg34 = data.readInt();
                    data.enforceNoDataAvail();
                    startReplaceSplitWhenNormal(_arg024, _arg116, _arg29, _arg34);
                    reply.writeNoException();
                    return true;
                case 27:
                    int _arg025 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result11 = isTopActivityFinishDraw(_arg025);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 28:
                    int _arg026 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result12 = getLastLayerForTask(_arg026);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 29:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    hideTargetSplashScreen(_arg027);
                    reply.writeNoException();
                    return true;
                case 30:
                    int _arg028 = data.readInt();
                    data.enforceNoDataAvail();
                    updateEnterNormalType(_arg028);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$0(Parcel reply, String k, Rect v) {
            reply.writeString(k);
            reply.writeTypedObject(v, 1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$1(Parcel reply, String k, Rect v) {
            reply.writeString(k);
            reply.writeTypedObject(v, 1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$2(Parcel reply, String k, Rect v) {
            reply.writeString(k);
            reply.writeTypedObject(v, 1);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IOplusSplitScreenSession {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusSplitScreenSession.DESCRIPTOR;
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void registerStackDivider(IOplusStackDividerConnection conn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeStrongInterface(conn);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void setSplitControlBarRegion(Rect region, boolean isPrimary) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeTypedObject(region, 0);
                    _data.writeBoolean(isPrimary);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void notifySplitRootTaskId(int root, int primary, int secondary) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(root);
                    _data.writeInt(primary);
                    _data.writeInt(secondary);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void startZoomWindowFromSplit(int taskId, Rect bounds, float scale) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(bounds, 0);
                    _data.writeFloat(scale);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void setWallpaperVisible(boolean show) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeBoolean(show);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void setSplitRootTaskAlwaysOnTop(boolean onTop) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeBoolean(onTop);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public boolean moveChildrenTaskToBack(int rootTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(rootTaskId);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public List<String> getRecentUsedApp(int maxNum, long period, boolean supportSplitScreen, List<String> exclude) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    _data.writeLong(period);
                    _data.writeBoolean(supportSplitScreen);
                    _data.writeStringList(exclude);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public List<String> getRecentUsedAppWithMultiApp(int maxNum, long period, boolean supportSplitScreen, List<String> exclude) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(maxNum);
                    _data.writeLong(period);
                    _data.writeBoolean(supportSplitScreen);
                    _data.writeStringList(exclude);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void setSplitRequestedOrientation(int requestedOrientation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(requestedOrientation);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void maintainSplitToZoomTaskState(int taskId, boolean maintain) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeBoolean(maintain);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public boolean requestSwitchToSplitScreen(IBinder activityToken, SplitScreenParams params) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    _data.writeTypedObject(params, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public boolean requestSwitchToFullScreen(IBinder activityToken) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void registerActivityMultiWindowAllowanceObserver(IBinder activityToken, IBinder observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    _data.writeStrongBinder(observer);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void unregisterActivityMultiWindowAllowanceObserver(IBinder activityToken, IBinder observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeStrongBinder(activityToken);
                    _data.writeStrongBinder(observer);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void removeSelfSplitTaskIfNeed(int toTopTaskId, int toBottomTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(toTopTaskId);
                    _data.writeInt(toBottomTaskId);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void setOverrideRemoteAnimations(RemoteAnimationDefinition definition) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeTypedObject(definition, 0);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void notifyFoldUpdatingComplete() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    this.mRemote.transact(18, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public SurfaceControl getWallpaperDisplayAreaSurface() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    SurfaceControl _result = (SurfaceControl) _reply.readTypedObject(SurfaceControl.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void setSplitTasksState(int taskIdf, int taskIds, boolean addSplitPair) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskIdf);
                    _data.writeInt(taskIds);
                    _data.writeBoolean(addSplitPair);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public Map<String, Rect> getCurrentEmbeddedRects(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, Rect> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: com.oplus.splitscreen.IOplusSplitScreenSession$Stub$Proxy$$ExternalSyntheticLambda1
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusSplitScreenSession.Stub.Proxy.lambda$getCurrentEmbeddedRects$0(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getCurrentEmbeddedRects$0(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                Rect v = (Rect) _reply.readTypedObject(Rect.CREATOR);
                _result.put(k, v);
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public Map<String, Rect> calculateThreeLayoutRects(int displayId, Intent intent, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, Rect> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: com.oplus.splitscreen.IOplusSplitScreenSession$Stub$Proxy$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusSplitScreenSession.Stub.Proxy.lambda$calculateThreeLayoutRects$1(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$calculateThreeLayoutRects$1(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                Rect v = (Rect) _reply.readTypedObject(Rect.CREATOR);
                _result.put(k, v);
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public Map<String, Rect> calculateReplaceLayoutRects(int displayId, Intent intent, int userId, boolean isleftOrTop) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(userId);
                    _data.writeBoolean(isleftOrTop);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, Rect> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: com.oplus.splitscreen.IOplusSplitScreenSession$Stub$Proxy$$ExternalSyntheticLambda2
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusSplitScreenSession.Stub.Proxy.lambda$calculateReplaceLayoutRects$2(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$calculateReplaceLayoutRects$2(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                Rect v = (Rect) _reply.readTypedObject(Rect.CREATOR);
                _result.put(k, v);
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public Rect getCurrentRectForTask(int taskId, int display) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeInt(display);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void startThreeSplitFromNormal(int taskId, Intent intent, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void startReplaceSplitWhenNormal(int taskId, Intent intent, int userId, int index) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(userId);
                    _data.writeInt(index);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public boolean isTopActivityFinishDraw(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public int getLastLayerForTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void hideTargetSplashScreen(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.splitscreen.IOplusSplitScreenSession
            public void updateEnterNormalType(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusSplitScreenSession.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 29;
        }
    }
}
