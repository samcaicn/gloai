package androidx.media;

import android.content.Context;
import androidx.media.MediaSessionManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaSessionManagerImplApi21 extends MediaSessionManagerImplBase {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MediaSessionManagerImplApi21(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.mContext = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media.MediaSessionManagerImplApi21.<init>(android.content.Context):void");
    }

    @Override // androidx.media.MediaSessionManagerImplBase, androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl) {
        MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl2 = (MediaSessionManager.RemoteUserInfoImpl) ZeusTransformUtils.wrapperContextForParams(remoteUserInfoImpl, MediaSessionManager.RemoteUserInfoImpl.class, "com.byted.broadcast.lite");
        return hasMediaControlPermission(remoteUserInfoImpl2) || super.isTrustedForMediaControl(remoteUserInfoImpl2);
    }

    private boolean hasMediaControlPermission(MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl) {
        MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl2 = (MediaSessionManager.RemoteUserInfoImpl) ZeusTransformUtils.wrapperContextForParams(remoteUserInfoImpl, MediaSessionManager.RemoteUserInfoImpl.class, "com.byted.broadcast.lite");
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).checkPermission("android.permission.MEDIA_CONTENT_CONTROL", remoteUserInfoImpl2.getPid(), remoteUserInfoImpl2.getUid()) == 0;
    }
}
