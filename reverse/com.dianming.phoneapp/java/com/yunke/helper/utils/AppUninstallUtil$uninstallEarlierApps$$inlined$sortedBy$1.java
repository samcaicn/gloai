package com.yunke.helper.utils;
public final class AppUninstallUtil$uninstallEarlierApps$$inlined$sortedBy$1 implements java.util.Comparator {

    public AppUninstallUtil$uninstallEarlierApps$$inlined$sortedBy$1()
    {
        return;
    }

    public final int compare(Object p3, Object p4)
    {
        return kotlin.comparisons.ComparisonsKt.compareValues(Long.valueOf(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) p3).g()), Long.valueOf(((com.yunke.helper.utils.AppUninstallUtil$AppInstallInfo) p4).g()));
    }
}
