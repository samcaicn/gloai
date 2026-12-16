package com.oplus.cust;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusCfgFilePolicyExt {
    public static final int DEFAULT_SLOT = -2;

    default List<File> getCfgFileList(String fileName, String pathPrefix, int slotId) {
        return new ArrayList(0);
    }

    default File getCfgTopPriorityFile(String fileName, String pathPrefix, int slotId) {
        return null;
    }

    default List<String> getCfgLevelList(String pathPrefix, int slotId) {
        return new ArrayList(0);
    }

    default String getCarrierId(int slotId) {
        return null;
    }
}
