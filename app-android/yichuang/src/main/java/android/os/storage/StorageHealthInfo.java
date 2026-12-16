package android.os.storage;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class StorageHealthInfo {
    private List<StorageHealthInfoItem> mHealthInfoItems = null;
    private final String mHealthInfoName;

    public StorageHealthInfo(String name) {
        this.mHealthInfoName = name;
    }

    public String getHealthInfoName() {
        return this.mHealthInfoName;
    }

    public void setHealthInfoItems(List<StorageHealthInfoItem> healthInfoItems) {
        this.mHealthInfoItems = healthInfoItems;
    }

    public List<StorageHealthInfoItem> getHealthInfoItems() {
        return this.mHealthInfoItems;
    }
}
