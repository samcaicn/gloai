package androidx.media;

import android.media.VolumeProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class VolumeProviderCompatApi21 {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface Delegate {
        void onAdjustVolume(int i);

        void onSetVolumeTo(int i);
    }

    public static Object createVolumeProvider(int i, int i2, int i3, Delegate delegate) {
        return new VolumeProvider(i, i2, i3, (Delegate) ZeusTransformUtils.wrapperContextForParams(delegate, Delegate.class, "com.byted.broadcast.lite")) { // from class: androidx.media.VolumeProviderCompatApi21.1
            final /* synthetic */ Delegate val$delegate;

            {
                this.val$delegate = (Delegate) ZeusTransformUtils.wrapperContextForParams(r6, Delegate.class, "com.byted.broadcast.lite");
            }

            @Override // android.media.VolumeProvider
            public void onSetVolumeTo(int i4) {
                this.val$delegate.onSetVolumeTo(i4);
            }

            @Override // android.media.VolumeProvider
            public void onAdjustVolume(int i4) {
                this.val$delegate.onAdjustVolume(i4);
            }
        };
    }

    public static void setCurrentVolume(Object obj, int i) {
        ((VolumeProvider) ZeusTransformUtils.preCheckCast(obj, VolumeProvider.class, "com.byted.broadcast.lite")).setCurrentVolume(i);
    }

    private VolumeProviderCompatApi21() {
    }
}
