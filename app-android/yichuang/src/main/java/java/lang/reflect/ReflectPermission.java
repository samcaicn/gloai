package java.lang.reflect;

import java.security.BasicPermission;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class ReflectPermission extends BasicPermission {
    public ReflectPermission(String name) {
        super(name);
    }

    public ReflectPermission(String name, String actions) {
        super(String.EMPTY, String.EMPTY);
    }
}
