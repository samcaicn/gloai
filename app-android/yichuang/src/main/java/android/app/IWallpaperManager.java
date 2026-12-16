package android.app;

import android.app.ILocalWallpaperColorConsumer;
import android.app.IWallpaperManagerCallback;
import android.content.ComponentName;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IWallpaperManager extends IInterface {
    void addOnLocalColorsChangedListener(ILocalWallpaperColorConsumer iLocalWallpaperColorConsumer, List<RectF> list, int i, int i2, int i3) throws RemoteException;

    void clearWallpaper(String str, int i, int i2) throws RemoteException;

    Rect getBitmapCrop(Point point, int[] iArr, List<Rect> list) throws RemoteException;

    List getBitmapCrops(List<Point> list, int i, boolean z, int i2) throws RemoteException;

    List getFutureBitmapCrops(Point point, List<Point> list, int[] iArr, List<Rect> list2) throws RemoteException;

    int getHeightHint(int i) throws RemoteException;

    String getName() throws RemoteException;

    @Deprecated
    ParcelFileDescriptor getWallpaper(String str, IWallpaperManagerCallback iWallpaperManagerCallback, int i, Bundle bundle, int i2) throws RemoteException;

    WallpaperColors getWallpaperColors(int i, int i2, int i3) throws RemoteException;

    float getWallpaperDimAmount() throws RemoteException;

    int getWallpaperIdForUser(int i, int i2) throws RemoteException;

    WallpaperInfo getWallpaperInfo(int i) throws RemoteException;

    ParcelFileDescriptor getWallpaperInfoFile(int i) throws RemoteException;

    WallpaperInfo getWallpaperInfoWithFlags(int i, int i2) throws RemoteException;

    ParcelFileDescriptor getWallpaperWithFeature(String str, String str2, IWallpaperManagerCallback iWallpaperManagerCallback, int i, Bundle bundle, int i2, boolean z) throws RemoteException;

    int getWidthHint(int i) throws RemoteException;

    boolean hasNamedWallpaper(String str) throws RemoteException;

    boolean isSetWallpaperAllowed(String str) throws RemoteException;

    boolean isStaticWallpaper(int i) throws RemoteException;

    boolean isWallpaperBackupEligible(int i, int i2) throws RemoteException;

    boolean isWallpaperSupported(String str) throws RemoteException;

    boolean lockScreenWallpaperExists() throws RemoteException;

    void notifyGoingToSleep(int i, int i2, Bundle bundle) throws RemoteException;

    void notifyWakingUp(int i, int i2, Bundle bundle) throws RemoteException;

    void registerWallpaperColorsCallback(IWallpaperManagerCallback iWallpaperManagerCallback, int i, int i2) throws RemoteException;

    void removeOnLocalColorsChangedListener(ILocalWallpaperColorConsumer iLocalWallpaperColorConsumer, List<RectF> list, int i, int i2, int i3) throws RemoteException;

    void setDimensionHints(int i, int i2, String str, int i3) throws RemoteException;

    void setDisplayPadding(Rect rect, String str, int i) throws RemoteException;

    void setInAmbientMode(boolean z, long j) throws RemoteException;

    ParcelFileDescriptor setWallpaper(String str, String str2, int[] iArr, List<Rect> list, boolean z, Bundle bundle, int i, IWallpaperManagerCallback iWallpaperManagerCallback, int i2) throws RemoteException;

    void setWallpaperComponent(ComponentName componentName) throws RemoteException;

    void setWallpaperComponentChecked(ComponentName componentName, String str, int i, int i2) throws RemoteException;

    void setWallpaperDimAmount(float f) throws RemoteException;

    void settingsRestored() throws RemoteException;

    void unregisterWallpaperColorsCallback(IWallpaperManagerCallback iWallpaperManagerCallback, int i, int i2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IWallpaperManager {
        @Override // android.app.IWallpaperManager
        public ParcelFileDescriptor setWallpaper(String name, String callingPackage, int[] screenOrientations, List<Rect> crops, boolean allowBackup, Bundle extras, int which, IWallpaperManagerCallback completion, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public void setWallpaperComponentChecked(ComponentName name, String callingPackage, int which, int userId) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public void setWallpaperComponent(ComponentName name) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public ParcelFileDescriptor getWallpaper(String callingPkg, IWallpaperManagerCallback cb, int which, Bundle outParams, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public ParcelFileDescriptor getWallpaperWithFeature(String callingPkg, String callingFeatureId, IWallpaperManagerCallback cb, int which, Bundle outParams, int userId, boolean getCropped) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public List getBitmapCrops(List<Point> displaySizes, int which, boolean originalBitmap, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public List getFutureBitmapCrops(Point bitmapSize, List<Point> displaySizes, int[] screenOrientations, List<Rect> crops) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public Rect getBitmapCrop(Point bitmapSize, int[] screenOrientations, List<Rect> crops) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public int getWallpaperIdForUser(int which, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IWallpaperManager
        public WallpaperInfo getWallpaperInfo(int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public WallpaperInfo getWallpaperInfoWithFlags(int which, int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public ParcelFileDescriptor getWallpaperInfoFile(int userId) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public void clearWallpaper(String callingPackage, int which, int userId) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public boolean hasNamedWallpaper(String name) throws RemoteException {
            return false;
        }

        @Override // android.app.IWallpaperManager
        public void setDimensionHints(int width, int height, String callingPackage, int displayId) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public int getWidthHint(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IWallpaperManager
        public int getHeightHint(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.app.IWallpaperManager
        public void setDisplayPadding(Rect padding, String callingPackage, int displayId) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public String getName() throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public void settingsRestored() throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public boolean isWallpaperSupported(String callingPackage) throws RemoteException {
            return false;
        }

        @Override // android.app.IWallpaperManager
        public boolean isSetWallpaperAllowed(String callingPackage) throws RemoteException {
            return false;
        }

        @Override // android.app.IWallpaperManager
        public boolean isWallpaperBackupEligible(int which, int userId) throws RemoteException {
            return false;
        }

        @Override // android.app.IWallpaperManager
        public WallpaperColors getWallpaperColors(int which, int userId, int displayId) throws RemoteException {
            return null;
        }

        @Override // android.app.IWallpaperManager
        public void removeOnLocalColorsChangedListener(ILocalWallpaperColorConsumer callback, List<RectF> area, int which, int userId, int displayId) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public void addOnLocalColorsChangedListener(ILocalWallpaperColorConsumer callback, List<RectF> regions, int which, int userId, int displayId) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public void registerWallpaperColorsCallback(IWallpaperManagerCallback cb, int userId, int displayId) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public void unregisterWallpaperColorsCallback(IWallpaperManagerCallback cb, int userId, int displayId) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public void setInAmbientMode(boolean inAmbientMode, long animationDuration) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public void notifyWakingUp(int x, int y, Bundle extras) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public void notifyGoingToSleep(int x, int y, Bundle extras) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public void setWallpaperDimAmount(float dimAmount) throws RemoteException {
        }

        @Override // android.app.IWallpaperManager
        public float getWallpaperDimAmount() throws RemoteException {
            return 0.0f;
        }

        @Override // android.app.IWallpaperManager
        public boolean lockScreenWallpaperExists() throws RemoteException {
            return false;
        }

        @Override // android.app.IWallpaperManager
        public boolean isStaticWallpaper(int which) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IWallpaperManager {
        public static final String DESCRIPTOR = "android.app.IWallpaperManager";
        static final int TRANSACTION_addOnLocalColorsChangedListener = 26;
        static final int TRANSACTION_clearWallpaper = 13;
        static final int TRANSACTION_getBitmapCrop = 8;
        static final int TRANSACTION_getBitmapCrops = 6;
        static final int TRANSACTION_getFutureBitmapCrops = 7;
        static final int TRANSACTION_getHeightHint = 17;
        static final int TRANSACTION_getName = 19;
        static final int TRANSACTION_getWallpaper = 4;
        static final int TRANSACTION_getWallpaperColors = 24;
        static final int TRANSACTION_getWallpaperDimAmount = 33;
        static final int TRANSACTION_getWallpaperIdForUser = 9;
        static final int TRANSACTION_getWallpaperInfo = 10;
        static final int TRANSACTION_getWallpaperInfoFile = 12;
        static final int TRANSACTION_getWallpaperInfoWithFlags = 11;
        static final int TRANSACTION_getWallpaperWithFeature = 5;
        static final int TRANSACTION_getWidthHint = 16;
        static final int TRANSACTION_hasNamedWallpaper = 14;
        static final int TRANSACTION_isSetWallpaperAllowed = 22;
        static final int TRANSACTION_isStaticWallpaper = 35;
        static final int TRANSACTION_isWallpaperBackupEligible = 23;
        static final int TRANSACTION_isWallpaperSupported = 21;
        static final int TRANSACTION_lockScreenWallpaperExists = 34;
        static final int TRANSACTION_notifyGoingToSleep = 31;
        static final int TRANSACTION_notifyWakingUp = 30;
        static final int TRANSACTION_registerWallpaperColorsCallback = 27;
        static final int TRANSACTION_removeOnLocalColorsChangedListener = 25;
        static final int TRANSACTION_setDimensionHints = 15;
        static final int TRANSACTION_setDisplayPadding = 18;
        static final int TRANSACTION_setInAmbientMode = 29;
        static final int TRANSACTION_setWallpaper = 1;
        static final int TRANSACTION_setWallpaperComponent = 3;
        static final int TRANSACTION_setWallpaperComponentChecked = 2;
        static final int TRANSACTION_setWallpaperDimAmount = 32;
        static final int TRANSACTION_settingsRestored = 20;
        static final int TRANSACTION_unregisterWallpaperColorsCallback = 28;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IWallpaperManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IWallpaperManager)) {
                return (IWallpaperManager) iin;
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
                    return "setWallpaper";
                case 2:
                    return "setWallpaperComponentChecked";
                case 3:
                    return "setWallpaperComponent";
                case 4:
                    return "getWallpaper";
                case 5:
                    return "getWallpaperWithFeature";
                case 6:
                    return "getBitmapCrops";
                case 7:
                    return "getFutureBitmapCrops";
                case 8:
                    return "getBitmapCrop";
                case 9:
                    return "getWallpaperIdForUser";
                case 10:
                    return "getWallpaperInfo";
                case 11:
                    return "getWallpaperInfoWithFlags";
                case 12:
                    return "getWallpaperInfoFile";
                case 13:
                    return "clearWallpaper";
                case 14:
                    return "hasNamedWallpaper";
                case 15:
                    return "setDimensionHints";
                case 16:
                    return "getWidthHint";
                case 17:
                    return "getHeightHint";
                case 18:
                    return "setDisplayPadding";
                case 19:
                    return "getName";
                case 20:
                    return "settingsRestored";
                case 21:
                    return "isWallpaperSupported";
                case 22:
                    return "isSetWallpaperAllowed";
                case 23:
                    return "isWallpaperBackupEligible";
                case 24:
                    return "getWallpaperColors";
                case 25:
                    return "removeOnLocalColorsChangedListener";
                case 26:
                    return "addOnLocalColorsChangedListener";
                case 27:
                    return "registerWallpaperColorsCallback";
                case 28:
                    return "unregisterWallpaperColorsCallback";
                case 29:
                    return "setInAmbientMode";
                case 30:
                    return "notifyWakingUp";
                case 31:
                    return "notifyGoingToSleep";
                case 32:
                    return "setWallpaperDimAmount";
                case 33:
                    return "getWallpaperDimAmount";
                case 34:
                    return "lockScreenWallpaperExists";
                case 35:
                    return "isStaticWallpaper";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    String _arg1 = data.readString();
                    int[] _arg2 = data.createIntArray();
                    List<Rect> _arg3 = data.createTypedArrayList(Rect.CREATOR);
                    boolean _arg4 = data.readBoolean();
                    Bundle _arg5 = new Bundle();
                    int _arg6 = data.readInt();
                    IWallpaperManagerCallback _arg7 = IWallpaperManagerCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg8 = data.readInt();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result = setWallpaper(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    reply.writeTypedObject(_arg5, 1);
                    return true;
                case 2:
                    ComponentName _arg02 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    String _arg12 = data.readString();
                    int _arg22 = data.readInt();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    setWallpaperComponentChecked(_arg02, _arg12, _arg22, _arg32);
                    reply.writeNoException();
                    return true;
                case 3:
                    ComponentName _arg03 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    setWallpaperComponent(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    IWallpaperManagerCallback _arg13 = IWallpaperManagerCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg23 = data.readInt();
                    Bundle _arg33 = new Bundle();
                    int _arg42 = data.readInt();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result2 = getWallpaper(_arg04, _arg13, _arg23, _arg33, _arg42);
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    reply.writeTypedObject(_arg33, 1);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    String _arg14 = data.readString();
                    IWallpaperManagerCallback _arg24 = IWallpaperManagerCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg34 = data.readInt();
                    Bundle _arg43 = new Bundle();
                    int _arg52 = data.readInt();
                    boolean _arg62 = data.readBoolean();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result3 = getWallpaperWithFeature(_arg05, _arg14, _arg24, _arg34, _arg43, _arg52, _arg62);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    reply.writeTypedObject(_arg43, 1);
                    return true;
                case 6:
                    List<Point> _arg06 = data.createTypedArrayList(Point.CREATOR);
                    int _arg15 = data.readInt();
                    boolean _arg25 = data.readBoolean();
                    int _arg35 = data.readInt();
                    data.enforceNoDataAvail();
                    List _result4 = getBitmapCrops(_arg06, _arg15, _arg25, _arg35);
                    reply.writeNoException();
                    reply.writeList(_result4);
                    return true;
                case 7:
                    Point _arg07 = (Point) data.readTypedObject(Point.CREATOR);
                    List<Point> _arg16 = data.createTypedArrayList(Point.CREATOR);
                    int[] _arg26 = data.createIntArray();
                    List<Rect> _arg36 = data.createTypedArrayList(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    List _result5 = getFutureBitmapCrops(_arg07, _arg16, _arg26, _arg36);
                    reply.writeNoException();
                    reply.writeList(_result5);
                    return true;
                case 8:
                    Point _arg08 = (Point) data.readTypedObject(Point.CREATOR);
                    int[] _arg17 = data.createIntArray();
                    List<Rect> _arg27 = data.createTypedArrayList(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    Rect _result6 = getBitmapCrop(_arg08, _arg17, _arg27);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    int _arg18 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result7 = getWallpaperIdForUser(_arg09, _arg18);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    WallpaperInfo _result8 = getWallpaperInfo(_arg010);
                    reply.writeNoException();
                    reply.writeTypedObject(_result8, 1);
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    WallpaperInfo _result9 = getWallpaperInfoWithFlags(_arg011, _arg19);
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result10 = getWallpaperInfoFile(_arg012);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 13:
                    String _arg013 = data.readString();
                    int _arg110 = data.readInt();
                    int _arg28 = data.readInt();
                    data.enforceNoDataAvail();
                    clearWallpaper(_arg013, _arg110, _arg28);
                    reply.writeNoException();
                    return true;
                case 14:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result11 = hasNamedWallpaper(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 15:
                    int _arg015 = data.readInt();
                    int _arg111 = data.readInt();
                    String _arg29 = data.readString();
                    int _arg37 = data.readInt();
                    data.enforceNoDataAvail();
                    setDimensionHints(_arg015, _arg111, _arg29, _arg37);
                    reply.writeNoException();
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result12 = getWidthHint(_arg016);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result13 = getHeightHint(_arg017);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 18:
                    Rect _arg018 = (Rect) data.readTypedObject(Rect.CREATOR);
                    String _arg112 = data.readString();
                    int _arg210 = data.readInt();
                    data.enforceNoDataAvail();
                    setDisplayPadding(_arg018, _arg112, _arg210);
                    reply.writeNoException();
                    return true;
                case 19:
                    String _result14 = getName();
                    reply.writeNoException();
                    reply.writeString(_result14);
                    return true;
                case 20:
                    settingsRestored();
                    reply.writeNoException();
                    return true;
                case 21:
                    String _arg019 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result15 = isWallpaperSupported(_arg019);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 22:
                    String _arg020 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result16 = isSetWallpaperAllowed(_arg020);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 23:
                    int _arg021 = data.readInt();
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result17 = isWallpaperBackupEligible(_arg021, _arg113);
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case 24:
                    int _arg022 = data.readInt();
                    int _arg114 = data.readInt();
                    int _arg211 = data.readInt();
                    data.enforceNoDataAvail();
                    WallpaperColors _result18 = getWallpaperColors(_arg022, _arg114, _arg211);
                    reply.writeNoException();
                    reply.writeTypedObject(_result18, 1);
                    return true;
                case 25:
                    ILocalWallpaperColorConsumer _arg023 = ILocalWallpaperColorConsumer.Stub.asInterface(data.readStrongBinder());
                    List<RectF> _arg115 = data.createTypedArrayList(RectF.CREATOR);
                    int _arg212 = data.readInt();
                    int _arg38 = data.readInt();
                    int _arg44 = data.readInt();
                    data.enforceNoDataAvail();
                    removeOnLocalColorsChangedListener(_arg023, _arg115, _arg212, _arg38, _arg44);
                    reply.writeNoException();
                    return true;
                case 26:
                    ILocalWallpaperColorConsumer _arg024 = ILocalWallpaperColorConsumer.Stub.asInterface(data.readStrongBinder());
                    List<RectF> _arg116 = data.createTypedArrayList(RectF.CREATOR);
                    int _arg213 = data.readInt();
                    int _arg39 = data.readInt();
                    int _arg45 = data.readInt();
                    data.enforceNoDataAvail();
                    addOnLocalColorsChangedListener(_arg024, _arg116, _arg213, _arg39, _arg45);
                    reply.writeNoException();
                    return true;
                case 27:
                    IWallpaperManagerCallback _arg025 = IWallpaperManagerCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg117 = data.readInt();
                    int _arg214 = data.readInt();
                    data.enforceNoDataAvail();
                    registerWallpaperColorsCallback(_arg025, _arg117, _arg214);
                    reply.writeNoException();
                    return true;
                case 28:
                    IWallpaperManagerCallback _arg026 = IWallpaperManagerCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg118 = data.readInt();
                    int _arg215 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterWallpaperColorsCallback(_arg026, _arg118, _arg215);
                    reply.writeNoException();
                    return true;
                case 29:
                    boolean _arg027 = data.readBoolean();
                    long _arg119 = data.readLong();
                    data.enforceNoDataAvail();
                    setInAmbientMode(_arg027, _arg119);
                    return true;
                case 30:
                    int _arg028 = data.readInt();
                    int _arg120 = data.readInt();
                    Bundle _arg216 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    notifyWakingUp(_arg028, _arg120, _arg216);
                    return true;
                case 31:
                    int _arg029 = data.readInt();
                    int _arg121 = data.readInt();
                    Bundle _arg217 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    notifyGoingToSleep(_arg029, _arg121, _arg217);
                    reply.writeNoException();
                    return true;
                case 32:
                    float _arg030 = data.readFloat();
                    data.enforceNoDataAvail();
                    setWallpaperDimAmount(_arg030);
                    return true;
                case 33:
                    float _result19 = getWallpaperDimAmount();
                    reply.writeNoException();
                    reply.writeFloat(_result19);
                    return true;
                case 34:
                    boolean _result20 = lockScreenWallpaperExists();
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 35:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result21 = isStaticWallpaper(_arg031);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        private static class Proxy implements IWallpaperManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.app.IWallpaperManager
            public ParcelFileDescriptor setWallpaper(String name, String callingPackage, int[] screenOrientations, List<Rect> crops, boolean allowBackup, Bundle extras, int which, IWallpaperManagerCallback completion, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(callingPackage);
                    _data.writeIntArray(screenOrientations);
                    _data.writeTypedList(crops, 0);
                    _data.writeBoolean(allowBackup);
                    _data.writeInt(which);
                    _data.writeStrongInterface(completion);
                    _data.writeInt(userId);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    if (_reply.readInt() != 0) {
                        extras.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void setWallpaperComponentChecked(ComponentName name, String callingPackage, int which, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(name, 0);
                    _data.writeString(callingPackage);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void setWallpaperComponent(ComponentName name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(name, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public ParcelFileDescriptor getWallpaper(String callingPkg, IWallpaperManagerCallback cb, int which, Bundle outParams, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeStrongInterface(cb);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    if (_reply.readInt() != 0) {
                        outParams.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public ParcelFileDescriptor getWallpaperWithFeature(String callingPkg, String callingFeatureId, IWallpaperManagerCallback cb, int which, Bundle outParams, int userId, boolean getCropped) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPkg);
                    _data.writeString(callingFeatureId);
                    _data.writeStrongInterface(cb);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    _data.writeBoolean(getCropped);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    if (_reply.readInt() != 0) {
                        outParams.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public List getBitmapCrops(List<Point> displaySizes, int which, boolean originalBitmap, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(displaySizes, 0);
                    _data.writeInt(which);
                    _data.writeBoolean(originalBitmap);
                    _data.writeInt(userId);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public List getFutureBitmapCrops(Point bitmapSize, List<Point> displaySizes, int[] screenOrientations, List<Rect> crops) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(bitmapSize, 0);
                    _data.writeTypedList(displaySizes, 0);
                    _data.writeIntArray(screenOrientations);
                    _data.writeTypedList(crops, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public Rect getBitmapCrop(Point bitmapSize, int[] screenOrientations, List<Rect> crops) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(bitmapSize, 0);
                    _data.writeIntArray(screenOrientations);
                    _data.writeTypedList(crops, 0);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public int getWallpaperIdForUser(int which, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public WallpaperInfo getWallpaperInfo(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    WallpaperInfo _result = (WallpaperInfo) _reply.readTypedObject(WallpaperInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public WallpaperInfo getWallpaperInfoWithFlags(int which, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    WallpaperInfo _result = (WallpaperInfo) _reply.readTypedObject(WallpaperInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public ParcelFileDescriptor getWallpaperInfoFile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void clearWallpaper(String callingPackage, int which, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public boolean hasNamedWallpaper(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void setDimensionHints(int width, int height, String callingPackage, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(width);
                    _data.writeInt(height);
                    _data.writeString(callingPackage);
                    _data.writeInt(displayId);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public int getWidthHint(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public int getHeightHint(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void setDisplayPadding(Rect padding, String callingPackage, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(padding, 0);
                    _data.writeString(callingPackage);
                    _data.writeInt(displayId);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public String getName() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void settingsRestored() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public boolean isWallpaperSupported(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public boolean isSetWallpaperAllowed(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public boolean isWallpaperBackupEligible(int which, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public WallpaperColors getWallpaperColors(int which, int userId, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    _data.writeInt(displayId);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    WallpaperColors _result = (WallpaperColors) _reply.readTypedObject(WallpaperColors.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void removeOnLocalColorsChangedListener(ILocalWallpaperColorConsumer callback, List<RectF> area, int which, int userId, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedList(area, 0);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    _data.writeInt(displayId);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void addOnLocalColorsChangedListener(ILocalWallpaperColorConsumer callback, List<RectF> regions, int which, int userId, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedList(regions, 0);
                    _data.writeInt(which);
                    _data.writeInt(userId);
                    _data.writeInt(displayId);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void registerWallpaperColorsCallback(IWallpaperManagerCallback cb, int userId, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    _data.writeInt(userId);
                    _data.writeInt(displayId);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void unregisterWallpaperColorsCallback(IWallpaperManagerCallback cb, int userId, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    _data.writeInt(userId);
                    _data.writeInt(displayId);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void setInAmbientMode(boolean inAmbientMode, long animationDuration) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(inAmbientMode);
                    _data.writeLong(animationDuration);
                    this.mRemote.transact(29, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void notifyWakingUp(int x, int y, Bundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(30, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void notifyGoingToSleep(int x, int y, Bundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public void setWallpaperDimAmount(float dimAmount) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(dimAmount);
                    this.mRemote.transact(32, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public float getWallpaperDimAmount() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public boolean lockScreenWallpaperExists() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IWallpaperManager
            public boolean isStaticWallpaper(int which) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(which);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 34;
        }
    }
}
