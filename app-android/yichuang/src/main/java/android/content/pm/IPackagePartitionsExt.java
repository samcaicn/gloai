package android.content.pm;

import android.content.pm.PackagePartitions;
import java.util.ArrayList;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPackagePartitionsExt {
    default <T> void adjustGetOrderedPartitions(Function<PackagePartitions.SystemPartition, T> producer, ArrayList<T> originList) {
    }
}
