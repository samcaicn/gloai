package com.oplus.display;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class OplusSurfaceComposerClient {
    private static final String PERMISSION_SAFE_MEDIA = "com.oplus.permission.safe.MEDIA";
    private static final String TAG = "OplusSurfaceComposerClient";
    private final SFClient mSFClient = new SFClient();
    private static final boolean DBG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final boolean DEBUG = DBG | false;
    private static volatile OplusSurfaceComposerClient sIns = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private final class SFClient implements IBinder.DeathRecipient {
        private static final int OPLUS_NOTIFY_AUTH_INFO = 24001;
        private static final int OPLUS_SURFACEFLINGER_PERF_INFO = 22022;
        private IBinder mClient;

        public SFClient() {
            this.mClient = null;
            try {
                this.mClient = ServiceManager.getService("SurfaceFlinger");
            } catch (Exception e) {
                Log.e(OplusSurfaceComposerClient.TAG, "get sf fail!");
                this.mClient = null;
            }
        }

        public boolean notifyAuthInfo(int uid, int pid, int permBits, String packageName) {
            boolean result;
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            Log.i(OplusSurfaceComposerClient.TAG, String.format("notifyAuthInfo uid=%d pid=%d permBits=0x%x packageName=%s", Integer.valueOf(uid), Integer.valueOf(pid), Integer.valueOf(permBits), packageName));
            try {
                try {
                    if (this.mClient == null) {
                        this.mClient = ServiceManager.getService("SurfaceFlinger");
                    }
                    data.writeInterfaceToken("android.ui.ISurfaceComposer");
                    data.writeInt(uid);
                    data.writeInt(pid);
                    data.writeInt(permBits);
                    data.writeString(packageName);
                    this.mClient.transact(OPLUS_NOTIFY_AUTH_INFO, data, reply, 0);
                    reply.readException();
                    result = reply.readInt() == 0;
                } catch (Exception e) {
                    result = false;
                    Log.e(OplusSurfaceComposerClient.TAG, "notifyAuthInfo to sf fail!");
                }
                return result;
            } finally {
                reply.recycle();
                data.recycle();
            }
        }

        public int[] getSurfaceFlingerPerfInfo() {
            Parcel data = Parcel.obtain();
            Parcel reply = Parcel.obtain();
            int[] result = new int[3];
            try {
                try {
                    if (this.mClient == null) {
                        this.mClient = ServiceManager.getService("SurfaceFlinger");
                    }
                    data.writeInterfaceToken("android.ui.ISurfaceComposer");
                    this.mClient.transact(OPLUS_SURFACEFLINGER_PERF_INFO, data, reply, 0);
                    result[0] = reply.readInt();
                    result[1] = reply.readInt();
                    result[2] = reply.readInt();
                } catch (Exception e) {
                    Log.e(OplusSurfaceComposerClient.TAG, "getSurfaceFlingerPerfInfo fail!");
                }
                return result;
            } finally {
                reply.recycle();
                data.recycle();
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            Log.e(OplusSurfaceComposerClient.TAG, "sf binderDied");
            this.mClient = null;
        }
    }

    private OplusSurfaceComposerClient() {
    }

    public static OplusSurfaceComposerClient get() {
        if (sIns == null) {
            synchronized (OplusSurfaceComposerClient.class) {
                if (sIns == null) {
                    sIns = new OplusSurfaceComposerClient();
                }
            }
        }
        return sIns;
    }

    public boolean notifyAuthInfo(int uid, int pid, int permBits, String packageName) {
        if (uid <= 0) {
            Log.e(TAG, "illegal uid " + uid);
            return false;
        }
        if (pid <= 0) {
            Log.e(TAG, "illegal pid " + pid);
            return false;
        }
        return this.mSFClient.notifyAuthInfo(uid, pid, permBits, packageName);
    }

    public int[] getSurfaceFlingerPerfInfo() {
        return this.mSFClient.getSurfaceFlingerPerfInfo();
    }
}
