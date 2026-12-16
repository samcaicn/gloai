package java.security;

import javax.security.auth.Subject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface Principal {
    boolean equals(Object obj);

    String getName();

    int hashCode();

    String toString();

    default boolean implies(Subject subject) {
        if (subject == null) {
            return false;
        }
        return subject.getPrincipals().contains(this);
    }
}
