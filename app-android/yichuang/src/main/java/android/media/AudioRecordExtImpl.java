package android.media;

import android.app.ActivityThread;
import android.content.AttributionSource;
import android.content.Context;
import android.content.pm.OplusPermissionManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.ISecurityPermissionService;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.util.Log;
import com.android.server.media.AudioRecordUtils;
import com.oplus.atlas.OplusAtlasManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AudioRecordExtImpl implements IAudioRecordExt {
    private static final String PARAMETER_PLAYBACK_CAPTURE_SIGNATURE_CHECK = "playback_capture_signature_check";
    private static final String TAG = "android.media.AudioRecord";
    private static final String THIRD_PARTY_PLAYBACK_CAPTURE_LIST = "third-party-playback-capture-support";

    public AudioRecordExtImpl(Object obj) {
    }

    public boolean permInterceptInStartRecording() {
        if (SystemProperties.getBoolean("persist.sys.permission.enable", false)) {
            try {
                IBinder binder = ServiceManager.getService(OplusPermissionManager.SERVICE_NAME);
                ISecurityPermissionService controller = ISecurityPermissionService.Stub.asInterface(binder);
                if (controller != null && !controller.checkOplusPermission("android.permission.RECORD_AUDIO", Process.myPid(), Process.myUid())) {
                    Log.d(TAG, "permission denied : RECORD_AUDIO");
                    return true;
                }
            } catch (RemoteException e) {
                Log.e(TAG, "check error.");
            }
        }
        return false;
    }

    public boolean permInterceptInStartRecordingWithEvent() {
        if (SystemProperties.getBoolean("persist.sys.permission.enable", false)) {
            try {
                IBinder binder = ServiceManager.getService(OplusPermissionManager.SERVICE_NAME);
                ISecurityPermissionService controller = ISecurityPermissionService.Stub.asInterface(binder);
                if (controller != null && !controller.checkOplusPermission("android.permission.RECORD_AUDIO", Process.myPid(), Process.myUid())) {
                    Log.d(TAG, "permission denied : RECORD_AUDIO");
                    return true;
                }
            } catch (RemoteException e) {
                Log.e(TAG, "check error.");
            }
        }
        return false;
    }

    public void checkSignatureAllowCapture(Context context) {
        AttributionSource attributionSource = context != null ? context.getAttributionSource() : AttributionSource.myAttributionSource();
        if (attributionSource == null || attributionSource.getPackageName() == null) {
            attributionSource = attributionSource.withPackageName("uid:" + Binder.getCallingUid());
        }
        if (attributionSource != null && attributionSource.getPackageName() != null && needToCheckSignature(attributionSource.getPackageName())) {
            AudioSystem.setParameters("playback_capture_signature_check=" + Binder.getCallingUid() + "|" + (AudioRecordUtils.checkAppSignature(context != null ? context : ActivityThread.currentApplication(), attributionSource.getPackageName()) ? 1 : 0));
        }
    }

    private boolean needToCheckSignature(String packageName) {
        boolean isInThirdPartyPlaybackCaptureList = OplusAtlasManager.getInstance().checkIsInDaemonlistByName(THIRD_PARTY_PLAYBACK_CAPTURE_LIST, packageName);
        Log.d(TAG, "isInThirdPartyPlaybackCaptureList: " + isInThirdPartyPlaybackCaptureList + ", packageName: " + packageName);
        return isInThirdPartyPlaybackCaptureList;
    }
}
