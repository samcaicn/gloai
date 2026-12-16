package java.security.acl;

import java.security.Principal;
import java.util.Enumeration;

@Deprecated(forRemoval = true, since = "9")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface Group extends Principal {
    boolean addMember(Principal principal);

    boolean isMember(Principal principal);

    Enumeration<? extends Principal> members();

    boolean removeMember(Principal principal);
}
