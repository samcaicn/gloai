package com.oplus.module.services;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IModuleInfo {
    default Set<String> getInstalledModules() {
        return Collections.emptySet();
    }

    default Set<String> getFailedModules() {
        return Collections.emptySet();
    }

    default String getFailVersion(String moduleName) {
        return "";
    }

    default String getFailReson(String moduleName) {
        return "";
    }

    default String getModulePath(String moduleName) {
        return "";
    }

    default String getModuelVersion(String moduleName) {
        return "";
    }

    default List<String> getModuleFullInstallInfo(String moduleName) {
        return Collections.emptyList();
    }
}
