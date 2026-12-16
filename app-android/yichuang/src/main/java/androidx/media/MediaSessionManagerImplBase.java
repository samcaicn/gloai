package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.util.ObjectsCompat;
import androidx.media.MediaSessionManager;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class MediaSessionManagerImplBase implements MediaSessionManager.MediaSessionManagerImpl {
    private static final boolean DEBUG = MediaSessionManager.DEBUG;
    private static final String ENABLED_NOTIFICATION_LISTENERS = "enabled_notification_listeners";
    private static final String PERMISSION_MEDIA_CONTENT_CONTROL = "android.permission.MEDIA_CONTENT_CONTROL";
    private static final String PERMISSION_STATUS_BAR_SERVICE = "android.permission.STATUS_BAR_SERVICE";
    private static final String TAG = "MediaSessionManager";
    ContentResolver mContentResolver;
    Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSessionManagerImplBase(Context context) {
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.mContext = wrapperContext;
        this.mContentResolver = wrapperContext.getContentResolver();
    }

    @Override // androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public Context getContext() {
        return this.mContext;
    }

    @Override // androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl) {
        MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl2 = (MediaSessionManager.RemoteUserInfoImpl) ZeusTransformUtils.wrapperContextForParams(remoteUserInfoImpl, MediaSessionManager.RemoteUserInfoImpl.class, "com.byted.broadcast.lite");
        try {
            if (this.mContext.getPackageManager().getApplicationInfo(remoteUserInfoImpl2.getPackageName(), 0).uid == remoteUserInfoImpl2.getUid()) {
                return isPermissionGranted(remoteUserInfoImpl2, PERMISSION_STATUS_BAR_SERVICE) || isPermissionGranted(remoteUserInfoImpl2, PERMISSION_MEDIA_CONTENT_CONTROL) || remoteUserInfoImpl2.getUid() == 1000 || isEnabledNotificationListener(remoteUserInfoImpl2);
            }
            if (DEBUG) {
                Log.d(TAG, "Package name " + remoteUserInfoImpl2.getPackageName() + " doesn't match with the uid " + remoteUserInfoImpl2.getUid());
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            if (DEBUG) {
                Log.d(TAG, "Package " + remoteUserInfoImpl2.getPackageName() + " doesn't exist");
            }
            return false;
        }
    }

    private boolean isPermissionGranted(MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl, String str) {
        MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl2 = (MediaSessionManager.RemoteUserInfoImpl) ZeusTransformUtils.wrapperContextForParams(remoteUserInfoImpl, MediaSessionManager.RemoteUserInfoImpl.class, "com.byted.broadcast.lite");
        return remoteUserInfoImpl2.getPid() < 0 ? this.mContext.getPackageManager().checkPermission(str, remoteUserInfoImpl2.getPackageName()) == 0 : this.mContext.checkPermission(str, remoteUserInfoImpl2.getPid(), remoteUserInfoImpl2.getUid()) == 0;
    }

    boolean isEnabledNotificationListener(MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl) {
        MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl2 = (MediaSessionManager.RemoteUserInfoImpl) ZeusTransformUtils.wrapperContextForParams(remoteUserInfoImpl, MediaSessionManager.RemoteUserInfoImpl.class, "com.byted.broadcast.lite");
        String settingsSecureString = SystemHookUtils.getSettingsSecureString(this.mContentResolver, ENABLED_NOTIFICATION_LISTENERS, "com.byted.broadcast.lite");
        if (settingsSecureString != null) {
            for (String str : settingsSecureString.split(":")) {
                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(remoteUserInfoImpl2.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static class RemoteUserInfoImplBase implements MediaSessionManager.RemoteUserInfoImpl {
        private String mPackageName;
        private int mPid;
        private int mUid;

        /* JADX INFO: Access modifiers changed from: package-private */
        public RemoteUserInfoImplBase(String str, int i, int i2) {
            this.mPackageName = str;
            this.mPid = i;
            this.mUid = i2;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public String getPackageName() {
            return this.mPackageName;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public int getPid() {
            return this.mPid;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public int getUid() {
            return this.mUid;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(obj, RemoteUserInfoImplBase.class)) {
                return false;
            }
            RemoteUserInfoImplBase remoteUserInfoImplBase = (RemoteUserInfoImplBase) ZeusTransformUtils.preCheckCast(obj, RemoteUserInfoImplBase.class, "com.byted.broadcast.lite");
            return TextUtils.equals(this.mPackageName, remoteUserInfoImplBase.mPackageName) && this.mPid == remoteUserInfoImplBase.mPid && this.mUid == remoteUserInfoImplBase.mUid;
        }

        public int hashCode() {
            return ObjectsCompat.hash(this.mPackageName, Integer.valueOf(this.mPid), Integer.valueOf(this.mUid));
        }
    }
}
