package java.nio.file;

import java.io.IOException;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.AccessController;
import java.security.SecureRandom;
import java.util.EnumSet;
import java.util.Set;
import sun.security.action.GetPropertyAction;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class TempFileHelper {
    private static final Path tmpdir = Paths.get((String) AccessController.doPrivileged(new GetPropertyAction("java.io.tmpdir")), new String[0]);
    private static final boolean isPosix = FileSystems.getDefault().supportedFileAttributeViews().contains("posix");
    private static final SecureRandom random = new SecureRandom();

    private TempFileHelper() {
    }

    private static Path generatePath(String prefix, String suffix, Path dir) {
        long n = random.nextLong();
        Path name = dir.getFileSystem().getPath(prefix + Long.toString(n == Long.MIN_VALUE ? 0L : Math.abs(n)) + suffix, new String[0]);
        if (name.getParent() != null) {
            throw new IllegalArgumentException("Invalid prefix or suffix");
        }
        return dir.resolve(name);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class PosixPermissions {
        static final FileAttribute<Set<PosixFilePermission>> filePermissions = PosixFilePermissions.asFileAttribute(EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE));
        static final FileAttribute<Set<PosixFilePermission>> dirPermissions = PosixFilePermissions.asFileAttribute(EnumSet.of(PosixFilePermission.OWNER_READ, PosixFilePermission.OWNER_WRITE, PosixFilePermission.OWNER_EXECUTE));

        private PosixPermissions() {
        }
    }

    private static Path create(Path dir, String prefix, String suffix, boolean createDirectory, FileAttribute<?>[] attrs) throws IOException {
        FileAttribute<Set<PosixFilePermission>> fileAttribute;
        if (prefix == null) {
            prefix = String.EMPTY;
        }
        if (suffix == null) {
            suffix = createDirectory ? String.EMPTY : ".tmp";
        }
        if (dir == null) {
            dir = tmpdir;
        }
        if (isPosix && dir.getFileSystem() == FileSystems.getDefault()) {
            if (attrs.length == 0) {
                attrs = new FileAttribute[1];
                attrs[0] = createDirectory ? PosixPermissions.dirPermissions : PosixPermissions.filePermissions;
            } else {
                boolean hasPermissions = false;
                int i = 0;
                while (true) {
                    if (i >= attrs.length) {
                        break;
                    }
                    if (!attrs[i].name().equals("posix:permissions")) {
                        i++;
                    } else {
                        hasPermissions = true;
                        break;
                    }
                }
                if (!hasPermissions) {
                    FileAttribute<?>[] copy = new FileAttribute[attrs.length + 1];
                    System.arraycopy(attrs, 0, copy, 0, attrs.length);
                    attrs = copy;
                    int length = attrs.length - 1;
                    if (createDirectory) {
                        fileAttribute = PosixPermissions.dirPermissions;
                    } else {
                        fileAttribute = PosixPermissions.filePermissions;
                    }
                    attrs[length] = fileAttribute;
                }
            }
        }
        SecurityManager sm = System.getSecurityManager();
        while (true) {
            try {
                Path f = generatePath(prefix, suffix, dir);
                try {
                    if (createDirectory) {
                        return Files.createDirectory(f, attrs);
                    }
                    return Files.createFile(f, attrs);
                } catch (SecurityException e) {
                    if (dir == tmpdir && sm != null) {
                        throw new SecurityException("Unable to create temporary file or directory");
                    }
                    throw e;
                } catch (FileAlreadyExistsException e2) {
                }
            } catch (InvalidPathException e3) {
                if (sm != null) {
                    throw new IllegalArgumentException("Invalid prefix or suffix");
                }
                throw e3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Path createTempFile(Path dir, String prefix, String suffix, FileAttribute<?>[] attrs) throws IOException {
        return create(dir, prefix, suffix, false, attrs);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Path createTempDirectory(Path dir, String prefix, FileAttribute<?>[] attrs) throws IOException {
        return create(dir, prefix, null, true, attrs);
    }
}
