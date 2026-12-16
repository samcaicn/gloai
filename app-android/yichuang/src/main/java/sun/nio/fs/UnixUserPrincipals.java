package sun.nio.fs;

import java.io.IOException;
import java.nio.file.attribute.GroupPrincipal;
import java.nio.file.attribute.UserPrincipal;
import java.nio.file.attribute.UserPrincipalNotFoundException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class UnixUserPrincipals {
    static final User SPECIAL_OWNER = createSpecial("OWNER@");
    static final User SPECIAL_GROUP = createSpecial("GROUP@");
    static final User SPECIAL_EVERYONE = createSpecial("EVERYONE@");

    UnixUserPrincipals() {
    }

    private static User createSpecial(String name) {
        return new User(-1, name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class User implements UserPrincipal {
        private final int id;
        private final boolean isGroup;
        private final String name;

        private User(int id, boolean isGroup, String name) {
            this.id = id;
            this.isGroup = isGroup;
            this.name = name;
        }

        User(int id, String name) {
            this(id, false, name);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int uid() {
            if (this.isGroup) {
                throw new AssertionError();
            }
            return this.id;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int gid() {
            if (this.isGroup) {
                return this.id;
            }
            throw new AssertionError();
        }

        boolean isSpecial() {
            return this.id == -1;
        }

        @Override // java.security.Principal
        public String getName() {
            return this.name;
        }

        @Override // java.security.Principal
        public String toString() {
            return this.name;
        }

        @Override // java.security.Principal
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof User)) {
                return false;
            }
            User other = (User) obj;
            if (this.id != other.id || this.isGroup != other.isGroup) {
                return false;
            }
            if (this.id != -1 || other.id != -1) {
                return true;
            }
            return this.name.equals(other.name);
        }

        @Override // java.security.Principal
        public int hashCode() {
            return this.id != -1 ? this.id : this.name.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Group extends User implements GroupPrincipal {
        Group(int id, String name) {
            super(id, true, name);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static User fromUid(int uid) {
        String name;
        try {
            name = Util.toString(UnixNativeDispatcher.getpwuid(uid));
        } catch (UnixException e) {
            name = Integer.toString(uid);
        }
        return new User(uid, name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Group fromGid(int gid) {
        String name;
        try {
            name = Util.toString(UnixNativeDispatcher.getgrgid(gid));
        } catch (UnixException e) {
            name = Integer.toString(gid);
        }
        return new Group(gid, name);
    }

    private static int lookupName(String name, boolean isGroup) throws IOException {
        SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(new RuntimePermission("lookupUserInformation"));
        }
        try {
            int id = isGroup ? UnixNativeDispatcher.getgrnam(name) : UnixNativeDispatcher.getpwnam(name);
            if (id == -1) {
                try {
                    return Integer.parseInt(name);
                } catch (NumberFormatException e) {
                    throw new UserPrincipalNotFoundException(name);
                }
            }
            return id;
        } catch (UnixException x) {
            throw new IOException(name + ": " + x.errorString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static UserPrincipal lookupUser(String name) throws IOException {
        if (name.equals(SPECIAL_OWNER.getName())) {
            return SPECIAL_OWNER;
        }
        if (name.equals(SPECIAL_GROUP.getName())) {
            return SPECIAL_GROUP;
        }
        if (name.equals(SPECIAL_EVERYONE.getName())) {
            return SPECIAL_EVERYONE;
        }
        int uid = lookupName(name, false);
        return new User(uid, name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static GroupPrincipal lookupGroup(String group) throws IOException {
        int gid = lookupName(group, true);
        return new Group(gid, group);
    }
}
