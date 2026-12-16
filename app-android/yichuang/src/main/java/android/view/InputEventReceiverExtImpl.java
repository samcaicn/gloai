package android.view;

import android.common.OplusFeatureCache;
import android.view.debug.IOplusViewDebugManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InputEventReceiverExtImpl implements IInputEventReceiverExt {
    InputEventReceiver mBase;

    public InputEventReceiverExtImpl(Object base) {
        this.mBase = (InputEventReceiver) base;
    }

    public void markOnInputEvent(InputEvent event) {
        getViewDebugManager().markOnInputEvent(event);
    }

    public IOplusViewDebugManager getViewDebugManager() {
        return (IOplusViewDebugManager) OplusFeatureCache.getOrCreate(IOplusViewDebugManager.mDefault, new Object[0]);
    }
}
