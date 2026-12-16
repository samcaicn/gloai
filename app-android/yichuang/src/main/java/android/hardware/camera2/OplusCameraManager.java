package android.hardware.camera2;

import android.app.OplusExSystemServiceHelper;
import android.content.ContentProviderClient;
import android.content.Context;
import android.hardware.IAONHECallbacks;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.IOplusCameraManager;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.hardware.camera2.marshal.MarshalRegistry;
import android.media.Image;
import android.media.ImageReader;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;
import com.oplus.hardware.camera2.OplusCameraDeviceCallback;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class OplusCameraManager implements IOplusCameraManager {
    private static final String PERMISSION_SAFE_CAMERA = "com.oplus.permission.safe.CAMERA";
    private static final String PERMISSION_SATELLITE_COMMUNICATION = "com.oplus.permission.safe.SATELLITE_COMMUNICATION";
    public static final int READ_CAMERA_SERVER_MEMORY_INFO = 1;
    public static final int READ_HAL_MEMORY_INFO = 0;
    public static final int STATELLITE_CALL_STATUS_CALLING = 1;
    public static final int STATELLITE_CALL_STATUS_IDLE = 0;
    private static final String TAG = "OplusCameraManager";
    private static final String SYSTEM_CAMERA_PACKNAME = SystemProperties.get("ro.oplus.system.camera.name");
    private static final CaptureRequest.Key<byte[]> KEY_OPLUS_PACKAGE = new CaptureRequest.Key<>("com.oplus.is.sdk.camera.package", byte[].class);
    private static OplusCameraManager mInstance = new OplusCameraManager();
    private static String[] SET_PACKAGE_BLACK_LIST = {"com.oplus.battery", "com.oplus.onetrace", "com.android.systemui", "com.oplus.obrain", OplusExSystemServiceHelper.EX_SYSTEM_SERVICE_PKGNAME};
    private String mOpPackageName = "";
    private boolean mIsCameraUnitSession = false;
    private boolean mbLoad = false;

    public native int nativeSendToAttachHWBufToBufQEvent(long j);

    public native int nativeSendToBufQAllocEnableEvent(long j);

    public native int nativeSendToExchgHWBufBtwBufQEvent(long j);

    public native void nativtSendToProcessHeif(long j);

    private OplusCameraManager() {
    }

    private void checkLoadLibrary() {
        Log.i(TAG, "checkLoadHeifLibbrary, mbLoad: " + this.mbLoad);
        if (this.mbLoad) {
            return;
        }
        try {
            System.loadLibrary("HeifWinBufExchg-jni");
            this.mbLoad = true;
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "checkLoadHeifLibbrary, error");
        }
    }

    public void sendToProcessHeif(long ptr) {
        checkLoadLibrary();
        nativtSendToProcessHeif(ptr);
    }

    public int sendToBufQAllocEnableEvent(long ptr) {
        checkLoadLibrary();
        return nativeSendToBufQAllocEnableEvent(ptr);
    }

    public int sendToExchgHWBufBtwBufQEvent(long ptr) {
        checkLoadLibrary();
        return nativeSendToExchgHWBufBtwBufQEvent(ptr);
    }

    public int sendToAttachHWBufToBufQEvent(long ptr) {
        checkLoadLibrary();
        return nativeSendToAttachHWBufToBufQEvent(ptr);
    }

    public static synchronized OplusCameraManager getInstance() {
        OplusCameraManager oplusCameraManager;
        synchronized (OplusCameraManager.class) {
            oplusCameraManager = mInstance;
        }
        return oplusCameraManager;
    }

    public static Object getEmptyCameraMetadataNative(long[] metadataPtr) {
        CameraMetadataNative meta = new CameraMetadataNative();
        if (metadataPtr != null && metadataPtr.length > 0) {
            metadataPtr[0] = meta.getMetadataPtr();
        }
        return meta;
    }

    public static <T> T metaDataValueConvert(CaptureResult.Key<T> key, int i, byte[] bArr) {
        if (key != null && bArr != null) {
            return (T) MarshalRegistry.getMarshaler(key.getNativeKey().getTypeReference(), i).unmarshal(ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder()));
        }
        return null;
    }

    public static int getMetadataTag(CaptureResult.Key key) {
        if (key != null) {
            return key.getNativeKey().getTag();
        }
        return -1;
    }

    public static TotalCaptureResult generateTotalCaptureResult(Object meta, long frameId) {
        if (meta == null || !(meta instanceof CameraMetadataNative)) {
            return null;
        }
        TotalCaptureResult r = new TotalCaptureResult((CameraMetadataNative) meta, 0);
        try {
            Field numField = CaptureResult.class.getDeclaredField("mFrameNumber");
            numField.setAccessible(true);
            numField.setLong(r, frameId);
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
        }
        return r;
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public void addAuthResultInfo(Context context, int uid, int pid, int permBits, String packageName) {
        context.enforceCallingOrSelfPermission(PERMISSION_SAFE_CAMERA, TAG);
        if (uid == 0) {
            throw new IllegalArgumentException("uid was 0, which is illegal.");
        }
        if (pid == 0) {
            throw new IllegalArgumentException("pid was 0, which is illegal.");
        }
        if (packageName == null) {
            throw new IllegalArgumentException("packageName was null, which is illegal.");
        }
        try {
            OplusCameraManagerGlobal.get().addAuthResultInfo(uid, pid, permBits, packageName);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public void setDeathRecipient(IBinder client) {
        if (client == null) {
            throw new IllegalArgumentException("client was null");
        }
        try {
            OplusCameraManagerGlobal.get().setDeathRecipient(client);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public boolean isAuthedClient(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context was null");
        }
        try {
            return OplusCameraManagerGlobal.get().isAuthedClient(context.getOpPackageName());
        } catch (CameraAccessException e) {
            e.printStackTrace();
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public void preOpenCamera(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context was null");
        }
        context.enforceCallingOrSelfPermission(PERMISSION_SAFE_CAMERA, TAG);
        try {
            OplusCameraManagerGlobal.get().preOpenCamera(context.getOpPackageName());
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public void sendOplusExtCamCmd(Context context, IOplusCameraManager.Cmd cmd, int[] param) {
        if (context == null) {
            throw new IllegalArgumentException("context was null");
        }
        context.enforceCallingOrSelfPermission(PERMISSION_SAFE_CAMERA, TAG);
        try {
            OplusCameraManagerGlobal.get().sendOplusExtCamCmd(context.getOpPackageName(), cmd, param);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
        if (IOplusCameraManager.Cmd.CMD_PRE_OPEN == cmd && !SYSTEM_CAMERA_PACKNAME.equals(context.getOpPackageName())) {
            Uri uri = Uri.parse("content://com.oplus.camera.entry");
            ContentProviderClient client = null;
            try {
                try {
                    client = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                    if (client != null) {
                        client.call("launchPreOpen", null, null);
                    } else {
                        Log.e(TAG, "launchPreOpen, client is null");
                    }
                    if (client == null) {
                        return;
                    }
                } catch (RemoteException | NullPointerException e3) {
                    Log.e(TAG, "launchPreOpen, error: " + e3.getMessage());
                    if (0 == 0) {
                        return;
                    }
                }
                client.close();
            } catch (Throwable th) {
                if (0 != 0) {
                    client.close();
                }
                throw th;
            }
        }
    }

    public void readMemoryInfo(IOplusCameraManager.Cmd cmd, StringBuilder result, int model) {
        try {
            OplusCameraManagerGlobal.get().readMemoryInfo(cmd, result, model);
        } catch (CameraAccessException e) {
            Log.e(TAG, "readOplusMemory, CameraAccessException: " + e);
        } catch (RemoteException e2) {
            Log.e(TAG, "readOplusMemory, RemoteException: " + e2);
        }
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public void setCallInfo() {
        try {
            OplusCameraManagerGlobal.get().setCallInfo();
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public void saveOpPackageName(String packageName) {
        this.mOpPackageName = packageName;
        Log.i(TAG, "saveOpPackageName, mOpPackageName: " + this.mOpPackageName);
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public void setPackageName() {
        for (String packageName : SET_PACKAGE_BLACK_LIST) {
            if (packageName.equals(this.mOpPackageName)) {
                return;
            }
        }
        try {
            OplusCameraManagerGlobal.get().setClientInfo(this.mOpPackageName, Binder.getCallingUid(), Binder.getCallingPid());
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public String getClientPackage() {
        try {
            String clientPackage = OplusCameraManagerGlobal.get().getClientPackage();
            return clientPackage;
        } catch (CameraAccessException e) {
            e.printStackTrace();
            return "";
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public void setRIOClientInfo() throws CameraAccessException {
        Log.i(TAG, "uid = " + Binder.getCallingUid() + ", pid = " + Binder.getCallingPid());
        try {
            OplusCameraManagerGlobal.get().setRIOClientInfo(Binder.getCallingUid(), Binder.getCallingPid());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void registerCameraDeviceCallback(Context context, OplusCameraDeviceCallback callback) throws CameraAccessException {
        if (context == null) {
            throw new IllegalArgumentException("context was null");
        }
        Log.i(TAG, "registerCameraDeviceCallback, packageName = " + context.getOpPackageName() + ", callback = " + callback);
        try {
            OplusCameraManagerGlobal.get().registerCameraDeviceCallback(context.getOpPackageName(), callback);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void unRegisterCameraDeviceCallback(Context context) throws CameraAccessException {
        if (context == null) {
            throw new IllegalArgumentException("context was null");
        }
        Log.i(TAG, "unRegisterCameraDeviceCallback, packageName = " + context.getOpPackageName());
        try {
            OplusCameraManagerGlobal.get().unRegisterCameraDeviceCallback(context.getOpPackageName());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void setDeathRecipient(Context context, IBinder client) {
        if (context == null) {
            throw new IllegalArgumentException("context was null");
        }
        if (client == null) {
            throw new IllegalArgumentException("client was null");
        }
        try {
            OplusCameraManagerGlobal.get().setDeathRecipient(context.getOpPackageName(), client);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void setSatelliteCallStatus(Context context, int status) throws CameraAccessException {
        if (context == null) {
            throw new IllegalArgumentException("context was null");
        }
        try {
            OplusCameraManagerGlobal.get().setSatelliteCallStatus(context.getOpPackageName(), status);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public boolean isPrivilegedApp(String packageName) {
        if (packageName == null || SYSTEM_CAMERA_PACKNAME == null || !SYSTEM_CAMERA_PACKNAME.equals(packageName)) {
            return false;
        }
        return true;
    }

    public void setTorchIntensity(int torchIntensity) {
        if (torchIntensity < 0) {
            throw new IllegalArgumentException("torchIntensity was less than 0, which is illegal.");
        }
        try {
            OplusCameraManagerGlobal.get().setTorchIntensity(torchIntensity);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void disconnectClients() {
        try {
            OplusCameraManagerGlobal.get().disconnectClients();
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public boolean isClientConnected() {
        try {
            return OplusCameraManagerGlobal.get().isClientConnected();
        } catch (CameraAccessException e) {
            e.printStackTrace();
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public boolean isCameraUnitSession() {
        return this.mIsCameraUnitSession;
    }

    @Override // android.hardware.camera2.IOplusCameraManager
    public void parseSessionParameters(CaptureRequest sessionParams) {
        if (sessionParams == null) {
            setIsCameraUnitSession(false);
            return;
        }
        byte[] result = null;
        try {
            result = (byte[]) sessionParams.get(KEY_OPLUS_PACKAGE);
        } catch (Exception e) {
            e.printStackTrace();
            Log.i(TAG, "parseSessionParameters get tag error");
        }
        Log.i(TAG, "parseSessionParameters result: " + result);
        if (result == null || result.length == 0) {
            setIsCameraUnitSession(false);
            return;
        }
        if (1 == result[0]) {
            setIsCameraUnitSession(true);
        }
        Log.i(TAG, "parseSessionParameters mIsCameraUnitSession: " + this.mIsCameraUnitSession);
    }

    public void oplusDetachImage(Image image, ImageReader imgreader) {
        try {
            Method method = ImageReader.class.getDeclaredMethod("detachImage", Image.class);
            method.setAccessible(true);
            method.invoke(imgreader, image);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
        }
        Log.i(TAG, "using reflection to visit detachImage method in ImageReader");
    }

    public static void setOmojiJson(String jsonInfo) {
        Log.i(TAG, "setOmojiJson called.");
        if (jsonInfo == null || "".equals(jsonInfo)) {
            Log.i(TAG, "jsonInfo is null");
            return;
        }
        try {
            OplusCameraManagerGlobal.get().setOmojiJson(jsonInfo);
        } catch (CameraAccessException e) {
            Log.i(TAG, "setOmojiJson :" + e.getMessage());
        } catch (RemoteException e2) {
            Log.i(TAG, "setOmojiJson :" + e2.getMessage());
        }
    }

    public void closeAON() throws CameraAccessException {
        Log.i(TAG, "uid = " + Binder.getCallingUid() + ", pid = " + Binder.getCallingPid());
        try {
            OplusCameraManagerGlobal.get().closeAON();
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    public void openAON(IAONHECallbacks callback) throws CameraAccessException {
        Log.i(TAG, "uid = " + Binder.getCallingUid() + ", pid = " + Binder.getCallingPid());
        try {
            OplusCameraManagerGlobal.get().openAON(callback);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    private void setIsCameraUnitSession(boolean isCameraUnitSession) {
        this.mIsCameraUnitSession = isCameraUnitSession;
        try {
            OplusCameraManagerGlobal.get().setIsCameraUnitSession(this.mIsCameraUnitSession);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void reportAppFreeze(int uid, boolean isFrozen) {
        try {
            OplusCameraManagerGlobal.get().reportAppFreeze(uid, isFrozen);
        } catch (CameraAccessException e) {
            e.printStackTrace();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class OplusCameraManagerGlobal implements IBinder.DeathRecipient {
        private static final int ADD_AUTH_RESULT = 10001;
        private static final String CAMERA_SERVICE_BINDER_NAME = "media.camera";
        private static final int CLIENT_IS_AUTHED = 10004;
        private static final int CLOSE_AON = 10013;
        private static final int CONNECT_STATUS = 10011;
        private static final String DESCRIPTOR = "android.hardware.camera";
        private static final int DISCONNECT_CLIENTS = 10009;
        private static final int GET_CLIENT_PACKAGE_NAME = 10025;
        private static final int OPEN_AON = 10012;
        private static final int OPLUS_CAMERA_FIRST_CALL_TRANSACTION = 10000;
        private static final int OPLUS_REPORT_APP_FREEZE = 10020;
        private static final int PRE_OPEN_CAMERA = 10014;
        private static final int READ_OPLUS_CAMERA_SERVER_MEMORY = 10018;
        private static final int READ_OPLUS_HAL_MEMORY = 10017;
        private static final int REGISTER_CAMERA_DEVICE_CALLBACK = 10021;
        private static final int SEND_OPLUS_EXT_CAM_CMD = 10015;
        private static final int SET_CALL_INFO = 10006;
        private static final int SET_CLIENT_INFO = 10005;
        private static final int SET_DEATH_RECIPIENT = 10002;
        private static final int SET_DEATH_RECIPIENT_FOR_NAME = 10024;
        private static final int SET_IS_CAMERA_UNIT_SESSION = 10016;
        private static final int SET_OMOJI_JSON = 10010;
        private static final int SET_PACKAGE_NAME = 10003;
        private static final int SET_RIO_CLIENT_INFO = 10007;
        private static final int SET_SATELLITE_CALL_STATE = 10023;
        private static final int SET_TORCH_INTENSITY = 10008;
        private static final String TAG = "OplusCameraManagerGlobal";
        private static final int UNREGISTER_CAMERA_DEVICE_CALLBACK = 10022;
        private static final OplusCameraManagerGlobal gCameraManager = new OplusCameraManagerGlobal();
        public static final boolean sCameraServiceDisabled = SystemProperties.getBoolean("config.disable_cameraservice", false);
        private final boolean DEBUG = false;
        private final Object mLock = new Object();
        private IBinder mRemote = null;

        private OplusCameraManagerGlobal() {
        }

        public static OplusCameraManagerGlobal get() {
            return gCameraManager;
        }

        private void connectCameraServiceLocked() {
            if (this.mRemote != null || sCameraServiceDisabled) {
                return;
            }
            Log.i(TAG, "Connecting to camera service");
            this.mRemote = ServiceManager.getService(CAMERA_SERVICE_BINDER_NAME);
            if (this.mRemote == null) {
                return;
            }
            try {
                this.mRemote.linkToDeath(this, 0);
            } catch (RemoteException e) {
            }
        }

        public IBinder getCameraServiceRemote() {
            IBinder iBinder;
            synchronized (this.mLock) {
                connectCameraServiceLocked();
                if (this.mRemote == null && !sCameraServiceDisabled) {
                    Log.e(TAG, "Camera service is unavailable");
                }
                iBinder = this.mRemote;
            }
            return iBinder;
        }

        public void addAuthResultInfo(int uid, int pid, int permBits, String packageName) throws CameraAccessException, RemoteException {
            Log.e(TAG, "addAuthResultInfo");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeInt(uid);
                data.writeInt(pid);
                data.writeInt(permBits);
                data.writeString(packageName);
                this.mRemote.transact(10001, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void setDeathRecipient(IBinder client) throws CameraAccessException, RemoteException {
            Log.e(TAG, "setDeathRecipient");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeStrongBinder(client);
                this.mRemote.transact(10002, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public boolean isAuthedClient(String packageName) throws CameraAccessException, RemoteException {
            Log.e(TAG, "isAuthedClient, need check packageName: " + packageName);
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(packageName);
                this.mRemote.transact(10004, data, reply, 0);
                reply.readException();
                boolean isAuthed = reply.readBoolean();
                data.recycle();
                reply.recycle();
                Log.e(TAG, "isAuthedClient, the " + packageName + " is Authed " + isAuthed);
                return isAuthed;
            } catch (Throwable th) {
                data.recycle();
                reply.recycle();
                throw th;
            }
        }

        public void preOpenCamera(String packageName) throws CameraAccessException, RemoteException {
            Log.e(TAG, "preOpenCamera, need check packageName: " + packageName);
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeInt(1);
                this.mRemote.transact(10014, data, reply, 0);
                reply.readException();
                data.recycle();
                reply.recycle();
                Log.e(TAG, "preOpenCamera, the " + packageName + " preOpenSend ");
            } catch (Throwable th) {
                data.recycle();
                reply.recycle();
                throw th;
            }
        }

        public void sendOplusExtCamCmd(String packageName, IOplusCameraManager.Cmd cmd, int[] param) throws CameraAccessException, RemoteException {
            Log.e(TAG, "sendOplusExtCamCmd, packageName: " + packageName + ", cmd: " + cmd);
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeInt(cmd.ordinal());
                data.writeIntArray(param);
                this.mRemote.transact(10015, data, reply, 0);
                reply.readException();
                data.recycle();
                reply.recycle();
                Log.e(TAG, "sendOplusExtCamCmd complete ");
            } catch (Throwable th) {
                data.recycle();
                reply.recycle();
                throw th;
            }
        }

        public void readMemoryInfo(IOplusCameraManager.Cmd cmd, StringBuilder result, int model) throws CameraAccessException, RemoteException {
            Log.i(TAG, "readMemoryInfo, cmd: " + cmd);
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInt(cmd.ordinal());
                this.mRemote.transact(model == 0 ? 10017 : 10018, data, reply, 0);
                byte[] byteArray = reply.createByteArray();
                String res = new String(byteArray);
                result.append(res);
                data.recycle();
                reply.recycle();
                Log.i(TAG, "readMemoryInfo complete");
            } catch (Throwable th) {
                data.recycle();
                reply.recycle();
                throw th;
            }
        }

        public void setCallInfo() throws CameraAccessException, RemoteException {
            Log.e(TAG, "setCallInfo");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                this.mRemote.transact(10006, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void setPackageName(String packageName) throws CameraAccessException, RemoteException {
            Log.i(TAG, "setPackageName");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(packageName);
                remote.transact(10003, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void setClientInfo(String packageName, int uid, int pid) throws CameraAccessException, RemoteException {
            Log.i(TAG, "setClientInfo, packageName: " + packageName + ", uid: " + uid + ", pid: " + pid);
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(packageName);
                data.writeInt(uid);
                data.writeInt(pid);
                remote.transact(10005, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public String getClientPackage() throws CameraAccessException, RemoteException {
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                remote.transact(10025, data, reply, 0);
                reply.readException();
                String clientPackage = reply.readString();
                data.recycle();
                reply.recycle();
                Log.i(TAG, "getClientPackage: " + clientPackage);
                return clientPackage;
            } catch (Throwable th) {
                data.recycle();
                reply.recycle();
                throw th;
            }
        }

        public void setRIOClientInfo(int uid, int pid) throws CameraAccessException, RemoteException {
            Log.i(TAG, "uid: " + uid + ", pid: " + pid);
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeInt(uid);
                data.writeInt(pid);
                remote.transact(10007, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void registerCameraDeviceCallback(String packageName, OplusCameraDeviceCallback callback) throws CameraAccessException, RemoteException {
            Log.i(TAG, "registerCameraDeviceCallback E");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(packageName);
                data.writeStrongBinder(callback.asBinder());
                remote.transact(10021, data, reply, 0);
                reply.readException();
                data.recycle();
                reply.recycle();
                Log.i(TAG, "registerCameraDeviceCallback X");
            } catch (Throwable th) {
                data.recycle();
                reply.recycle();
                throw th;
            }
        }

        public void unRegisterCameraDeviceCallback(String packageName) throws CameraAccessException, RemoteException {
            Log.i(TAG, "unRegisterCameraDeviceCallback");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(packageName);
                this.mRemote.transact(10022, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void setDeathRecipient(String packageName, IBinder client) throws CameraAccessException, RemoteException {
            Log.i(TAG, "setDeathRecipient");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(packageName);
                data.writeStrongBinder(client);
                this.mRemote.transact(10024, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void setSatelliteCallStatus(String packageName, int status) throws CameraAccessException, RemoteException {
            Log.i(TAG, "setSatelliteCallStatus, status: " + status);
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(packageName);
                data.writeInt(status);
                remote.transact(10023, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void setOmojiJson(String atavatarInfo) throws CameraAccessException, RemoteException {
            Log.i(TAG, "setOmojiJson E");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeString(atavatarInfo);
                Log.i(TAG, "setOmojiJson process E");
                this.mRemote.transact(10010, data, reply, 0);
                Log.i(TAG, "setOmojiJson process X");
                reply.readException();
                data.recycle();
                reply.recycle();
                Log.i(TAG, "setOmojiJson X");
            } catch (Throwable th) {
                data.recycle();
                reply.recycle();
                throw th;
            }
        }

        public void setTorchIntensity(int torchIntensity) throws CameraAccessException, RemoteException {
            Log.d(TAG, "setTorchIntensity: " + torchIntensity);
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeInt(torchIntensity);
                remote.transact(10008, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void disconnectClients() throws CameraAccessException, RemoteException {
            Log.e(TAG, "disconnectClients");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                this.mRemote.transact(10009, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public boolean isClientConnected() throws CameraAccessException, RemoteException {
            Log.e(TAG, "isClientConnected");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                this.mRemote.transact(10011, data, reply, 0);
                reply.readException();
                boolean isConnected = reply.readBoolean();
                data.recycle();
                reply.recycle();
                Log.e(TAG, "isClientConnected: " + isConnected);
                return isConnected;
            } catch (Throwable th) {
                data.recycle();
                reply.recycle();
                throw th;
            }
        }

        public void openAON(IAONHECallbacks callback) throws CameraAccessException, RemoteException {
            Log.i(TAG, "openAON E");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeStrongBinder(callback.asBinder());
                remote.transact(10012, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void closeAON() throws CameraAccessException, RemoteException {
            Log.i(TAG, "closeAON E");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                remote.transact(10013, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void setIsCameraUnitSession(boolean isCameraUnitSession) throws CameraAccessException, RemoteException {
            Log.i(TAG, "setIsCameraUnitSession E");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeBoolean(isCameraUnitSession);
                remote.transact(10016, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        public void reportAppFreeze(int uid, boolean isFrozen) throws CameraAccessException, RemoteException {
            Log.i(TAG, "reportAppFreeze E");
            IBinder remote = getCameraServiceRemote();
            if (remote == null) {
                throw new CameraAccessException(2, "Camera service is currently unavailable");
            }
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            try {
                data.writeInterfaceToken(DESCRIPTOR);
                data.writeInt(uid);
                data.writeBoolean(isFrozen);
                remote.transact(10020, data, reply, 0);
                reply.readException();
            } finally {
                data.recycle();
                reply.recycle();
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            this.mRemote = null;
        }
    }
}
