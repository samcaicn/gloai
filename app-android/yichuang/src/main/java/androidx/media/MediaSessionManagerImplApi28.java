package androidx.media;

import android.media.session.MediaSessionManager;
import androidx.core.util.ObjectsCompat;
import androidx.media.MediaSessionManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {
    android.media.session.MediaSessionManager mObject;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MediaSessionManagerImplApi28(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            java.lang.String r0 = "media_session"
            java.lang.Object r3 = r3.getSystemService(r0)
            java.lang.Class<android.media.session.MediaSessionManager> r0 = android.media.session.MediaSessionManager.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r0, r1)
            android.media.session.MediaSessionManager r3 = (android.media.session.MediaSessionManager) r3
            r2.mObject = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media.MediaSessionManagerImplApi28.<init>(android.content.Context):void");
    }

    @Override // androidx.media.MediaSessionManagerImplApi21, androidx.media.MediaSessionManagerImplBase, androidx.media.MediaSessionManager.MediaSessionManagerImpl
    public boolean isTrustedForMediaControl(MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl) {
        MediaSessionManager.RemoteUserInfoImpl remoteUserInfoImpl2 = (MediaSessionManager.RemoteUserInfoImpl) ZeusTransformUtils.wrapperContextForParams(remoteUserInfoImpl, MediaSessionManager.RemoteUserInfoImpl.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(remoteUserInfoImpl2, RemoteUserInfoImplApi28.class)) {
            return this.mObject.isTrustedForMediaControl(((RemoteUserInfoImplApi28) ZeusTransformUtils.preCheckCast(remoteUserInfoImpl2, RemoteUserInfoImplApi28.class, "com.byted.broadcast.lite")).mObject);
        }
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class RemoteUserInfoImplApi28 implements MediaSessionManager.RemoteUserInfoImpl {
        final MediaSessionManager.RemoteUserInfo mObject;

        /* JADX INFO: Access modifiers changed from: package-private */
        public RemoteUserInfoImplApi28(String str, int i, int i2) {
            this.mObject = new MediaSessionManager.RemoteUserInfo(str, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public RemoteUserInfoImplApi28(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.mObject = remoteUserInfo;
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public String getPackageName() {
            return this.mObject.getPackageName();
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public int getPid() {
            return this.mObject.getPid();
        }

        @Override // androidx.media.MediaSessionManager.RemoteUserInfoImpl
        public int getUid() {
            return this.mObject.getUid();
        }

        public int hashCode() {
            return ObjectsCompat.hash(this.mObject);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(obj, RemoteUserInfoImplApi28.class)) {
                return false;
            }
            return this.mObject.equals(((RemoteUserInfoImplApi28) ZeusTransformUtils.preCheckCast(obj, RemoteUserInfoImplApi28.class, "com.byted.broadcast.lite")).mObject);
        }
    }
}
