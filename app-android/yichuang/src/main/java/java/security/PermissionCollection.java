package java.security;

import java.io.Serializable;
import java.util.Enumeration;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class PermissionCollection implements Serializable {
    public abstract void add(Permission permission);

    public abstract Enumeration<Permission> elements();

    public abstract boolean implies(Permission permission);

    public void setReadOnly() {
    }

    public boolean isReadOnly() {
        return true;
    }

    public Stream<Permission> elementsAsStream() {
        return Stream.empty();
    }
}
