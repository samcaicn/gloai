package android.hardware.display;

import android.view.DisplayInfo;
import com.oplus.dynamicframerate.DynamicFrameRateManagerImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DisplayManagerGlobalExtImpl implements IDisplayManagerGlobalExt {
    public DisplayManagerGlobalExtImpl(Object base) {
    }

    public void onHandleDisplayEvent(int displayId, int event, DisplayInfo info) {
        if (DynamicFrameRateManagerImpl.hasInstance()) {
            DynamicFrameRateManagerImpl.getInstance().onHandleDisplayEvent(displayId, event, info);
        }
    }
}
