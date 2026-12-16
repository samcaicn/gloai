package android.content.pm;

import android.content.pm.PackagePartitions;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPackagePartitionsWrapper {
    default IPackagePartitionsExt getExtImpl() {
        return new IPackagePartitionsExt() { // from class: android.content.pm.IPackagePartitionsWrapper.1
        };
    }

    default PackagePartitions.SystemPartition newSystemPartitionInstance(File folder, int type, String name, boolean containsPrivApp, boolean containsOverlay) {
        return null;
    }
}
