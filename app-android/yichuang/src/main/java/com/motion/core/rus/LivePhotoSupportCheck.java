package com.motion.core.rus;

import android.app.ActivityThread;
import android.os.SystemProperties;
import com.oplus.atlas.OplusAtlasManager;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LivePhotoSupportCheck {
    private static final String DEVICE_MODEL_NUMBER = "ro.separate.soft";
    private static final String TAG = "LivePhotoSupportCheck";
    private boolean sIsDeviceSupport = false;

    public boolean isDeviceSupport() {
        String value;
        String deviceModel = SystemProperties.get("ro.separate.soft", "default");
        String packageName = ActivityThread.currentOpPackageName();
        if (packageName != null && packageName.length() > 0 && (value = OplusAtlasManager.getInstance().getAttributeByAppName("wechat-livephoto", packageName)) != null) {
            if (value.equals("all")) {
                this.sIsDeviceSupport = true;
            } else {
                String[] platforms = value.split(",");
                this.sIsDeviceSupport = Arrays.asList(platforms).contains(deviceModel);
            }
        }
        return this.sIsDeviceSupport;
    }
}
