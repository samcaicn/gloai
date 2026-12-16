package android.hardware.camera2.extension;

import android.annotation.SystemApi;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.impl.CameraMetadataNative;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class CharacteristicsMap {
    private final HashMap<String, CameraCharacteristics> mCharMap = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharacteristicsMap(Map<String, CameraMetadataNative> charsMap) {
        for (Map.Entry<String, CameraMetadataNative> entry : charsMap.entrySet()) {
            this.mCharMap.put(entry.getKey(), new CameraCharacteristics(entry.getValue()));
        }
    }

    public Set<String> getCameraIds() {
        return this.mCharMap.keySet();
    }

    public CameraCharacteristics get(String cameraId) {
        return this.mCharMap.get(cameraId);
    }
}
