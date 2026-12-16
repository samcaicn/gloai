package androidx.camera.core;

import androidx.annotation.NonNull;
import java.util.List;

@ExperimentalCameraFilter
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface CameraFilter {
    @NonNull
    List<CameraInfo> filter(@NonNull List<CameraInfo> list);
}
