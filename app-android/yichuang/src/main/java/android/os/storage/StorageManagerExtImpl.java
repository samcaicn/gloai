package android.os.storage;

import com.oplus.content.OplusFeatureConfigManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StorageManagerExtImpl implements IStorageManagerExt {
    public StorageManagerExtImpl(Object obj) {
    }

    public boolean isCustomerSdcardWIPData() {
        return OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.sdcard_wipedata");
    }
}
