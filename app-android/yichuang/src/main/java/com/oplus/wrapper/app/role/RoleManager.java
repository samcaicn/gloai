package com.oplus.wrapper.app.role;

import android.os.UserHandle;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RoleManager {
    private final android.app.role.RoleManager mRoleManager;

    public RoleManager(android.app.role.RoleManager roleManager) {
        this.mRoleManager = roleManager;
    }

    public List<String> getRoleHoldersAsUser(String roleName, UserHandle user) {
        return this.mRoleManager.getRoleHoldersAsUser(roleName, user);
    }
}
