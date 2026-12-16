package com.oplus.feature;

import com.oplus.module.loader.Module;
import java.util.Map;
import system.ext.module.loader.ModuleLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Permission {
    private static volatile Permission sInstance;

    private Permission() {
    }

    public static Permission getInstance() {
        if (sInstance == null) {
            synchronized (Permission.class) {
                if (sInstance == null) {
                    sInstance = new Permission();
                }
            }
        }
        return sInstance;
    }

    public boolean isPermit(String feature) {
        IPermission permission = (IPermission) ModuleLoader.type(IPermission.class).module(Module.MODULE_CRYPTO).base(this).registerDummy(new Permission$$ExternalSyntheticLambda0()).create();
        return permission.isPermit(feature);
    }

    public void permissionsFilter(Map<String, ? extends Object> permissions) {
        IPermission permission = (IPermission) ModuleLoader.type(IPermission.class).module(Module.MODULE_CRYPTO).base(this).registerDummy(new Permission$$ExternalSyntheticLambda0()).create();
        permission.permissionsFilter(permissions);
    }
}
